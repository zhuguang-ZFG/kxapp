package com.kvenjoy.kdraw.gcode.sender;

import android.os.Handler;
import c4.d;
import com.kvenjoy.kdraw.events.MachineEvent;
import com.kvenjoy.kdraw.events.StreamSenderEvent;
import com.kvenjoy.kdraw.gcode.GcodeCommand;
import com.kvenjoy.kdraw.machine.machines.Machine;
import java.util.concurrent.BlockingDeque;
import java.util.concurrent.LinkedBlockingDeque;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class BufferedSender extends c4.b implements d {
    private static final int REQUEST_TIMEOUT_MS = 60000;
    private final boolean allowSendTimeout;
    private final Handler handler;
    private Machine machine;
    private long sentBufferSize;
    private final boolean singleStepModeEnabled;
    private final BlockingDeque<GcodeCommand> commands = new LinkedBlockingDeque();
    private final BlockingDeque<GcodeCommand> activeCommandList = new LinkedBlockingDeque();
    private final Runnable requestTimeoutRunnable = new Runnable() { // from class: com.kvenjoy.kdraw.gcode.sender.BufferedSender.1
        @Override // java.lang.Runnable
        public void run() {
            BufferedSender.this.machine.closeConnection();
        }
    };

    public BufferedSender(boolean z5, boolean z6, Machine machine) {
        this.singleStepModeEnabled = z5;
        this.allowSendTimeout = z6;
        this.machine = machine;
        machine.addEventListener(MachineEvent.RESPONSE_OK, this);
        machine.addEventListener(MachineEvent.RESEND, this);
        machine.addEventListener(MachineEvent.ERROR, this);
        this.handler = new Handler();
    }

    private boolean allowMoreCommands() {
        if (this.singleStepModeEnabled) {
            return this.activeCommandList.isEmpty();
        }
        return true;
    }

    private boolean checkBuffer(GcodeCommand gcodeCommand) {
        return gcodeCommand != null && (this.sentBufferSize + ((long) gcodeCommand.length())) + 1 < ((long) this.machine.firmwareBufferSize());
    }

    private void onResponseOk() {
        if (!this.activeCommandList.isEmpty()) {
            GcodeCommand gcodeCommandRemoveFirst = this.activeCommandList.removeFirst();
            if (gcodeCommandRemoveFirst.getCommandNumber() != -1) {
                StreamSenderEvent streamSenderEvent = new StreamSenderEvent(StreamSenderEvent.COMMAND_COMPLETE, this);
                streamSenderEvent.commandNumber = gcodeCommandRemoveFirst.getCommandNumber();
                dispatchEvent(streamSenderEvent);
            }
            this.sentBufferSize -= (long) (gcodeCommandRemoveFirst.length() + 1);
            if (this.allowSendTimeout) {
                this.handler.removeCallbacks(this.requestTimeoutRunnable);
            }
        }
        nextCommand();
    }

    public void destroy() {
        this.commands.clear();
        if (this.allowSendTimeout) {
            this.handler.removeCallbacks(this.requestTimeoutRunnable);
        }
        this.machine.removeEventListener(MachineEvent.RESPONSE_OK, this);
        this.machine.removeEventListener(MachineEvent.RESEND, this);
        this.machine.removeEventListener(MachineEvent.ERROR, this);
        this.machine = null;
    }

    public long getSentBufferSize() {
        return this.sentBufferSize;
    }

    public boolean isAllowSendTimeout() {
        return this.allowSendTimeout;
    }

    public boolean isComplete() {
        return this.commands.isEmpty() && this.activeCommandList.isEmpty();
    }

    public boolean isSingleStepModeEnabled() {
        return this.singleStepModeEnabled;
    }

    public void nextCommand() {
        boolean z5 = false;
        while (allowMoreCommands() && checkBuffer(this.commands.peek())) {
            GcodeCommand gcodeCommandPoll = this.commands.poll();
            if (gcodeCommandPoll != null) {
                this.sentBufferSize += (long) (gcodeCommandPoll.length() + 1);
                this.activeCommandList.add(gcodeCommandPoll);
                this.machine.sendCommand(gcodeCommandPoll.getCommandString());
                z5 = true;
            }
        }
        if (z5 && this.allowSendTimeout) {
            this.handler.removeCallbacks(this.requestTimeoutRunnable);
            this.handler.postDelayed(this.requestTimeoutRunnable, 60000L);
        }
    }

    @Override // c4.d
    public void onEvent(c4.a aVar) {
        if ((aVar instanceof MachineEvent) && this.machine.isConnected()) {
            String type = ((MachineEvent) aVar).getType();
            type.getClass();
            if (type.equals(MachineEvent.RESPONSE_OK)) {
                onResponseOk();
            } else if (type.equals(MachineEvent.ERROR)) {
                reset();
            }
        }
    }

    public void reset() {
        this.commands.clear();
        this.activeCommandList.clear();
        this.sentBufferSize = 0L;
    }

    public void send(GcodeCommand gcodeCommand) {
        this.commands.add(gcodeCommand);
        nextCommand();
    }
}
