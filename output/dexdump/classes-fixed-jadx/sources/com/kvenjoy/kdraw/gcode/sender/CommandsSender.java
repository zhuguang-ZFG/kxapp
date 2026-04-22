package com.kvenjoy.kdraw.gcode.sender;

import com.kvenjoy.kdraw.events.MachineEvent;
import com.kvenjoy.kdraw.events.StreamSenderEvent;
import com.kvenjoy.kdraw.gcode.GcodeCommand;
import com.kvenjoy.kdraw.machine.machines.Machine;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class CommandsSender extends c4.b {
    private final BufferedSender bufferedSender;
    private CommandsProvider commandsProvider;
    private boolean isStreaming;
    private final Machine machine;
    private long pauseTime;
    private boolean pausing;
    private boolean selfDestroy;
    private long startTime;
    private long totalPauseTime;

    public CommandsSender(boolean z5, boolean z6, Machine machine) {
        this.machine = machine;
        this.bufferedSender = new BufferedSender(z5, z6, machine);
        machine.addEventListener(MachineEvent.RESPONSE_OK, new c(0, this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$start$0(c4.a aVar) {
        start(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void provideNextCommand(c4.a aVar) {
        if (this.pausing || !this.isStreaming) {
            return;
        }
        dispatchEvent(new StreamSenderEvent(StreamSenderEvent.PROGRESS, this));
        long sentBufferSize = this.bufferedSender.getSentBufferSize();
        while (this.commandsProvider.hasCommands() && ((long) this.commandsProvider.peekNextCommand().length()) + sentBufferSize + 1 < this.machine.firmwareBufferSize()) {
            GcodeCommand gcodeCommandNextCommand = this.commandsProvider.nextCommand();
            this.bufferedSender.send(gcodeCommandNextCommand);
            sentBufferSize += (long) (gcodeCommandNextCommand.length() + 1);
            if (this.bufferedSender.isSingleStepModeEnabled()) {
                break;
            }
        }
        if (this.bufferedSender.isComplete()) {
            streamComplete();
        }
    }

    private void streamComplete() {
        this.isStreaming = false;
        this.commandsProvider.destroy();
        this.commandsProvider = null;
        if (this.selfDestroy) {
            destroy();
        }
        dispatchEvent(new StreamSenderEvent(StreamSenderEvent.COMPLETE, this));
    }

    public void destroy() {
        CommandsProvider commandsProvider = this.commandsProvider;
        if (commandsProvider != null) {
            commandsProvider.destroy();
        }
        this.bufferedSender.destroy();
        this.machine.removeEventListener(MachineEvent.RESPONSE_OK, new b(0, this));
    }

    public long getElapseTime() {
        return (System.currentTimeMillis() - this.startTime) - this.totalPauseTime;
    }

    public float getProgress() {
        CommandsProvider commandsProvider = this.commandsProvider;
        if (commandsProvider != null) {
            return commandsProvider.getProgress();
        }
        return 0.0f;
    }

    public long getTotalTime() {
        return Math.round(getElapseTime() / this.commandsProvider.getProgress());
    }

    public boolean isPaused() {
        return this.pausing;
    }

    public boolean isStreaming() {
        return this.isStreaming;
    }

    public void pause() {
        this.pausing = true;
        this.pauseTime = System.currentTimeMillis();
        this.bufferedSender.send(new GcodeCommand(this.machine.buildPenCommand(true)));
        dispatchEvent(new StreamSenderEvent(StreamSenderEvent.PAUSE, this));
    }

    public void reset() {
        this.bufferedSender.reset();
        this.totalPauseTime = 0L;
        this.isStreaming = false;
        this.pausing = false;
    }

    public void resume() {
        this.pausing = false;
        this.totalPauseTime = (System.currentTimeMillis() - this.pauseTime) + this.totalPauseTime;
        this.bufferedSender.send(new GcodeCommand(this.machine.buildPenCommand(false)));
        dispatchEvent(new StreamSenderEvent(StreamSenderEvent.RESUME, this));
    }

    public void setCommandsProvider(CommandsProvider commandsProvider) {
        this.commandsProvider = commandsProvider;
    }

    public void setSelfDestroy(boolean z5) {
        this.selfDestroy = z5;
    }

    public void start(boolean z5) {
        if (this.isStreaming || this.commandsProvider == null) {
            return;
        }
        if (z5) {
            CommandsSender commandsSender = new CommandsSender(this.bufferedSender.isSingleStepModeEnabled(), this.bufferedSender.isAllowSendTimeout(), this.machine);
            commandsSender.setSelfDestroy(true);
            commandsSender.addEventListener(StreamSenderEvent.COMPLETE, new a(0, this));
            commandsSender.setCommandsProvider(new ListCommandsProvider(this.machine.buildSetAsZeroCommand()));
            commandsSender.start(false);
            return;
        }
        reset();
        this.isStreaming = true;
        this.startTime = System.currentTimeMillis();
        provideNextCommand(null);
        dispatchEvent(new StreamSenderEvent(StreamSenderEvent.START, this));
    }

    public void stop(boolean z5) {
        this.isStreaming = false;
        if (z5) {
            this.bufferedSender.send(new GcodeCommand(this.machine.buildPenCommand(true)));
            this.bufferedSender.send(new GcodeCommand(this.machine.buildGoZeroCommand()));
        }
        dispatchEvent(new StreamSenderEvent(StreamSenderEvent.STOP, this));
    }

    public void togglePause() {
        if (this.pausing) {
            resume();
        } else {
            pause();
        }
    }
}
