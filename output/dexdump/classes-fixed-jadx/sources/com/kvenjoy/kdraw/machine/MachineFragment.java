package com.kvenjoy.kdraw.machine;

import android.app.AlertDialog;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.ProgressBar;
import android.widget.RadioButton;
import android.widget.TextView;
import android.widget.Toast;
import com.kvenjoy.kdraw.BasicFragment;
import com.kvenjoy.kdraw.HomeActivity;
import com.kvenjoy.kdraw.R;
import com.kvenjoy.kdraw.Utils;
import com.kvenjoy.kdraw.data.MachineSettings;
import com.kvenjoy.kdraw.data.Settings;
import com.kvenjoy.kdraw.editor.o;
import com.kvenjoy.kdraw.events.MainEvent;
import com.kvenjoy.kdraw.gcode.sender.CommandsSender;
import com.kvenjoy.kdraw.gcode.sender.ListCommandsProvider;
import com.kvenjoy.kdraw.machine.ControllerView;
import com.kvenjoy.kdraw.machine.connectFragment.ConnectFragment;
import com.kvenjoy.kdraw.machine.connection.Type;
import com.kvenjoy.kdraw.machine.machines.EspGrblMachine;
import com.kvenjoy.kdraw.machine.machines.GrblMachine;
import com.kvenjoy.kdraw.machine.machines.GrblStatus;
import com.kvenjoy.kdraw.machine.machines.Machine;
import com.kvenjoy.kdraw.q;
import com.kvenjoy.kdraw.virtual.GcodePreprocessorUtils;
import com.kvenjoy.kdraw.w;
import java.text.MessageFormat;
import java.util.Objects;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class MachineFragment extends BasicFragment {
    private Button btnConnect;
    private Button btnPauseOrResume;
    private Button btnPenDown;
    private Button btnPenUp;
    private Button btnStop;
    private ImageButton btnWarn;
    private ControllerView controllerView;
    private ProgressBar pbStreaming;
    private RadioButton rbJog1;
    private RadioButton rbJog2;
    private RadioButton rbJog3;
    private TextView tvTime;
    private final BroadcastReceiver receiver = new BroadcastReceiver() { // from class: com.kvenjoy.kdraw.machine.MachineFragment.1
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (!Objects.equals(intent.getAction(), CoreService.RECEIVER_ERROR)) {
                MachineFragment.this.onStatusUpdated();
            } else {
                Toast.makeText(MachineFragment.this.getContext(), MessageFormat.format(MachineFragment.this.getString(R.string.error_code), intent.getStringExtra("code")), 0).show();
            }
        }
    };
    private final c4.d eventListener = new com.kvenjoy.kdraw.gcode.sender.c(1, this);

    /* JADX INFO: renamed from: com.kvenjoy.kdraw.machine.MachineFragment$2, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass2 {
        static final /* synthetic */ int[] $SwitchMap$com$kvenjoy$kdraw$machine$ControllerView$Button;
        static final /* synthetic */ int[] $SwitchMap$com$kvenjoy$kdraw$machine$connection$Type;

        static {
            int[] iArr = new int[ControllerView.Button.values().length];
            $SwitchMap$com$kvenjoy$kdraw$machine$ControllerView$Button = iArr;
            try {
                iArr[ControllerView.Button.Top.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$kvenjoy$kdraw$machine$ControllerView$Button[ControllerView.Button.Bottom.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$kvenjoy$kdraw$machine$ControllerView$Button[ControllerView.Button.Left.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$kvenjoy$kdraw$machine$ControllerView$Button[ControllerView.Button.Right.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$kvenjoy$kdraw$machine$ControllerView$Button[ControllerView.Button.Center.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            int[] iArr2 = new int[Type.values().length];
            $SwitchMap$com$kvenjoy$kdraw$machine$connection$Type = iArr2;
            try {
                iArr2[Type.Net.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$kvenjoy$kdraw$machine$connection$Type[Type.Ble.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$com$kvenjoy$kdraw$machine$connection$Type[Type.Usb.ordinal()] = 3;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clickConnect(View view) {
        Machine machine = this.homeActivity.getMachine();
        if (machine == null || !machine.isConnected()) {
            this.homeActivity.setContent(new ConnectFragment());
            return;
        }
        AlertDialog.Builder builder = new AlertDialog.Builder(getContext(), R.style.AlertDialogStyle);
        builder.setMessage(R.string.alert_disconnected);
        builder.setIcon(android.R.drawable.ic_dialog_alert);
        int i5 = 1;
        builder.setPositiveButton(R.string.yes, new s2.f(i5, this, machine));
        builder.setNegativeButton(R.string.no, new o(i5));
        builder.create().show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clickController(ControllerView.Button button) {
        Machine machine = this.homeActivity.getMachine();
        if (machine == null) {
            return;
        }
        MachineSettings machineSettings = machine.getMachineSettings();
        int i5 = Settings.getInst().jogDistance;
        int i6 = machineSettings.jogSpeed;
        int i7 = AnonymousClass2.$SwitchMap$com$kvenjoy$kdraw$machine$ControllerView$Button[button.ordinal()];
        int i8 = 0;
        if (i7 == 1) {
            i8 = i5;
            i5 = 0;
        } else if (i7 == 2) {
            i5 = -i5;
            i8 = i5;
            i5 = 0;
        } else if (i7 == 3) {
            i5 = -i5;
        } else if (i7 != 4) {
            if (i7 == 5) {
                machine.sendCommand(machine.buildSetAsZeroCommand());
            }
            i5 = 0;
        }
        if (i5 == 0 && i8 == 0) {
            return;
        }
        machine.jog(i5, i8, 0.0f, i6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clickGoZero(View view) {
        this.homeActivity.requireMachine(new HomeActivity.WaitConnectedListener() { // from class: com.kvenjoy.kdraw.machine.c
            @Override // com.kvenjoy.kdraw.HomeActivity.WaitConnectedListener
            public final void onConnected(HomeActivity homeActivity) {
                MachineFragment.lambda$clickGoZero$4(homeActivity);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clickPauseOrResume(View view) {
        CommandsSender sender = this.homeActivity.getSender();
        Machine machine = this.homeActivity.getMachine();
        if (machine == null) {
            return;
        }
        if (sender.isStreaming()) {
            sender.togglePause();
        } else if (machine.isOfflinePrint()) {
            if (machine.isOfflinePrintPaused()) {
                machine.resumePrintFile();
            } else {
                machine.pausePrintFile();
            }
            machine.requestStatus();
        }
        onStatusUpdated();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clickPenDown(View view) {
        this.homeActivity.requireMachine(new HomeActivity.WaitConnectedListener() { // from class: com.kvenjoy.kdraw.machine.b
            @Override // com.kvenjoy.kdraw.HomeActivity.WaitConnectedListener
            public final void onConnected(HomeActivity homeActivity) {
                MachineFragment.lambda$clickPenDown$3(homeActivity);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clickPenUp(View view) {
        this.homeActivity.requireMachine(new HomeActivity.WaitConnectedListener() { // from class: com.kvenjoy.kdraw.machine.a
            @Override // com.kvenjoy.kdraw.HomeActivity.WaitConnectedListener
            public final void onConnected(HomeActivity homeActivity) {
                MachineFragment.lambda$clickPenUp$2(homeActivity);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clickPrintList(View view) {
        this.homeActivity.setContent(new PrintListFragment());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clickStop(View view) {
        CommandsSender sender = this.homeActivity.getSender();
        Machine machine = this.homeActivity.getMachine();
        if (machine == null) {
            return;
        }
        if (sender.isStreaming()) {
            sender.stop(true);
        } else if (machine.isConnected() && machine.isOfflinePrint()) {
            machine.getConnection().sendByteImmediately(GrblMachine.STOP_COMMAND);
            machine.getConnection().sendByteImmediately(EspGrblMachine.RESUME_COMMAND);
            sender.setCommandsProvider(new ListCommandsProvider(machine.buildPenCommand(true), machine.buildGoZeroCommand()));
            sender.start(false);
            machine.requestStatus();
        }
        onStatusUpdated();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clickWarn(View view) {
        this.homeActivity.getMachine().unlock();
        this.btnWarn.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$clickConnect$0(Machine machine, DialogInterface dialogInterface, int i5) {
        machine.closeConnection();
        dialogInterface.dismiss();
        this.homeActivity.setContent(new ConnectFragment());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$clickGoZero$4(HomeActivity homeActivity) {
        homeActivity.getMachine().sendCommand(homeActivity.getMachine().buildGoZeroCommand());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$clickPenDown$3(HomeActivity homeActivity) {
        Machine machine = homeActivity.getMachine();
        if (machine != null) {
            machine.penState(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$clickPenUp$2(HomeActivity homeActivity) {
        homeActivity.getMachine().penState(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$6(c4.a aVar) {
        if ((aVar instanceof MainEvent) && Objects.equals(((MainEvent) aVar).getType(), MainEvent.SERVICE_CONNECTED_TYPE)) {
            onStatusUpdated();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$onJogDistanceChange$5(Settings settings, EditText editText, DialogInterface dialogInterface, int i5) {
        if (i5 == -1) {
            int intValue = Utils.getIntValue(editText);
            o2.h hVar = o2.d.f4101a;
            if (intValue < 1) {
                intValue = 1;
            } else if (intValue > 1000) {
                intValue = 1000;
            }
            settings.jogDistance = intValue;
            settings.store();
        }
        updateJogDistView();
        dialogInterface.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onJogDistanceChange(CompoundButton compoundButton, boolean z5) {
        int i5;
        if (z5) {
            final Settings inst = Settings.getInst();
            if (compoundButton != this.rbJog3) {
                if (compoundButton == this.rbJog1) {
                    i5 = 1;
                } else if (compoundButton != this.rbJog2) {
                    return;
                } else {
                    i5 = 10;
                }
                inst.jogDistance = i5;
                inst.store();
                this.rbJog3.setText(R.string.custom);
                return;
            }
            final EditText editText = new EditText(getContext());
            editText.setText(String.valueOf(inst.jogDistance));
            editText.setInputType(4096);
            AlertDialog.Builder builder = new AlertDialog.Builder(getContext(), R.style.AlertDialogStyle);
            builder.setView(editText);
            builder.setTitle(R.string.jog_dist);
            DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() { // from class: com.kvenjoy.kdraw.machine.d
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i6) {
                    this.f2727a.lambda$onJogDistanceChange$5(inst, editText, dialogInterface, i6);
                }
            };
            builder.setNegativeButton(R.string.cancel, onClickListener);
            builder.setPositiveButton(R.string.ok, onClickListener);
            builder.create().show();
        }
    }

    private void updateJogDistView() {
        RadioButton radioButton;
        Settings inst = Settings.getInst();
        int i5 = inst.jogDistance;
        if (i5 == 1) {
            radioButton = this.rbJog1;
        } else {
            if (i5 != 10) {
                this.rbJog3.setChecked(true);
                this.rbJog3.setText(getString(R.string.custom) + inst.jogDistance + "mm");
                return;
            }
            radioButton = this.rbJog2;
        }
        radioButton.setChecked(true);
    }

    @Override // com.kvenjoy.kdraw.BasicFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        final int i5 = 0;
        View viewInflate = layoutInflater.inflate(R.layout.fragment_machine, viewGroup, false);
        Button button = (Button) viewInflate.findViewById(R.id.btnConnect);
        this.btnConnect = button;
        button.setOnClickListener(new View.OnClickListener(this) { // from class: com.kvenjoy.kdraw.machine.e

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ MachineFragment f2731c;

            {
                this.f2731c = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i6 = i5;
                MachineFragment machineFragment = this.f2731c;
                switch (i6) {
                    case 0:
                        machineFragment.clickConnect(view);
                        break;
                    case 1:
                        machineFragment.clickPenUp(view);
                        break;
                    default:
                        machineFragment.clickPrintList(view);
                        break;
                }
            }
        });
        ControllerView controllerView = (ControllerView) viewInflate.findViewById(R.id.controllerView);
        this.controllerView = controllerView;
        controllerView.setClickListener(new w(5, this));
        Button button2 = (Button) viewInflate.findViewById(R.id.btnStop);
        this.btnStop = button2;
        button2.setOnClickListener(new View.OnClickListener(this) { // from class: com.kvenjoy.kdraw.machine.g

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ MachineFragment f2735c;

            {
                this.f2735c = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i6 = i5;
                MachineFragment machineFragment = this.f2735c;
                switch (i6) {
                    case 0:
                        machineFragment.clickStop(view);
                        break;
                    case 1:
                        machineFragment.clickPenDown(view);
                        break;
                    default:
                        machineFragment.clickWarn(view);
                        break;
                }
            }
        });
        Button button3 = (Button) viewInflate.findViewById(R.id.btnPauseOrResume);
        this.btnPauseOrResume = button3;
        button3.setOnClickListener(new View.OnClickListener(this) { // from class: com.kvenjoy.kdraw.machine.h

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ MachineFragment f2737c;

            {
                this.f2737c = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i6 = i5;
                MachineFragment machineFragment = this.f2737c;
                switch (i6) {
                    case 0:
                        machineFragment.clickPauseOrResume(view);
                        break;
                    default:
                        machineFragment.clickGoZero(view);
                        break;
                }
            }
        });
        this.btnPenUp = (Button) viewInflate.findViewById(R.id.btnPenUp);
        this.btnPenDown = (Button) viewInflate.findViewById(R.id.btnPenDown);
        Button button4 = (Button) viewInflate.findViewById(R.id.btnGoZero);
        final int i6 = 1;
        this.btnPenUp.setOnClickListener(new View.OnClickListener(this) { // from class: com.kvenjoy.kdraw.machine.e

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ MachineFragment f2731c;

            {
                this.f2731c = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i62 = i6;
                MachineFragment machineFragment = this.f2731c;
                switch (i62) {
                    case 0:
                        machineFragment.clickConnect(view);
                        break;
                    case 1:
                        machineFragment.clickPenUp(view);
                        break;
                    default:
                        machineFragment.clickPrintList(view);
                        break;
                }
            }
        });
        this.btnPenDown.setOnClickListener(new View.OnClickListener(this) { // from class: com.kvenjoy.kdraw.machine.g

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ MachineFragment f2735c;

            {
                this.f2735c = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i62 = i6;
                MachineFragment machineFragment = this.f2735c;
                switch (i62) {
                    case 0:
                        machineFragment.clickStop(view);
                        break;
                    case 1:
                        machineFragment.clickPenDown(view);
                        break;
                    default:
                        machineFragment.clickWarn(view);
                        break;
                }
            }
        });
        button4.setOnClickListener(new View.OnClickListener(this) { // from class: com.kvenjoy.kdraw.machine.h

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ MachineFragment f2737c;

            {
                this.f2737c = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i62 = i6;
                MachineFragment machineFragment = this.f2737c;
                switch (i62) {
                    case 0:
                        machineFragment.clickPauseOrResume(view);
                        break;
                    default:
                        machineFragment.clickGoZero(view);
                        break;
                }
            }
        });
        this.pbStreaming = (ProgressBar) viewInflate.findViewById(R.id.progressBar2);
        this.tvTime = (TextView) viewInflate.findViewById(R.id.tvTime);
        final int i7 = 2;
        viewInflate.findViewById(R.id.ivPrintList).setOnClickListener(new View.OnClickListener(this) { // from class: com.kvenjoy.kdraw.machine.e

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ MachineFragment f2731c;

            {
                this.f2731c = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i62 = i7;
                MachineFragment machineFragment = this.f2731c;
                switch (i62) {
                    case 0:
                        machineFragment.clickConnect(view);
                        break;
                    case 1:
                        machineFragment.clickPenUp(view);
                        break;
                    default:
                        machineFragment.clickPrintList(view);
                        break;
                }
            }
        });
        ImageButton imageButton = (ImageButton) viewInflate.findViewById(R.id.btnWarn);
        this.btnWarn = imageButton;
        imageButton.setOnClickListener(new View.OnClickListener(this) { // from class: com.kvenjoy.kdraw.machine.g

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ MachineFragment f2735c;

            {
                this.f2735c = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i62 = i7;
                MachineFragment machineFragment = this.f2735c;
                switch (i62) {
                    case 0:
                        machineFragment.clickStop(view);
                        break;
                    case 1:
                        machineFragment.clickPenDown(view);
                        break;
                    default:
                        machineFragment.clickWarn(view);
                        break;
                }
            }
        });
        this.btnWarn.setVisibility(8);
        this.rbJog1 = (RadioButton) viewInflate.findViewById(R.id.rbJog1);
        this.rbJog2 = (RadioButton) viewInflate.findViewById(R.id.rbJog2);
        this.rbJog3 = (RadioButton) viewInflate.findViewById(R.id.rbJog3);
        updateJogDistView();
        this.rbJog1.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener(this) { // from class: com.kvenjoy.kdraw.machine.f

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ MachineFragment f2733b;

            {
                this.f2733b = this;
            }

            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z5) {
                int i8 = i6;
                MachineFragment machineFragment = this.f2733b;
                switch (i8) {
                    case 0:
                        machineFragment.onJogDistanceChange(compoundButton, z5);
                        break;
                    default:
                        machineFragment.onJogDistanceChange(compoundButton, z5);
                        break;
                }
            }
        });
        this.rbJog2.setOnCheckedChangeListener(new q(i6, this));
        this.rbJog3.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener(this) { // from class: com.kvenjoy.kdraw.machine.f

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ MachineFragment f2733b;

            {
                this.f2733b = this;
            }

            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z5) {
                int i8 = i5;
                MachineFragment machineFragment = this.f2733b;
                switch (i8) {
                    case 0:
                        machineFragment.onJogDistanceChange(compoundButton, z5);
                        break;
                    default:
                        machineFragment.onJogDistanceChange(compoundButton, z5);
                        break;
                }
            }
        });
        this.homeActivity.getEventDispatcher().addEventListener(MainEvent.SERVICE_CONNECTED_TYPE, this.eventListener);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        this.homeActivity.getEventDispatcher().removeEventListener(MainEvent.SERVICE_CONNECTED_TYPE, this.eventListener);
        this.controllerView.destroy();
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        q0.a.a(this.homeActivity).d(this.receiver);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        IntentFilter intentFilter = new IntentFilter(CoreService.RECEIVER_STREAM_PROGRESS);
        intentFilter.addAction(CoreService.RECEIVER_STREAM_COMPLETE);
        intentFilter.addAction(CoreService.RECEIVER_STREAM_STOP);
        intentFilter.addAction(CoreService.RECEIVER_DISCONNECTED);
        intentFilter.addAction(CoreService.RECEIVER_STATUS);
        intentFilter.addAction(CoreService.RECEIVER_ERROR);
        q0.a.a(this.homeActivity).b(this.receiver, intentFilter);
        onStatusUpdated();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x007b A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x008e A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x009d A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00aa A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00b6 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00c0 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:81:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onStatusUpdated() {
        Button button;
        int i5;
        boolean z5;
        Button button2;
        Resources resources;
        int i6;
        Resources resources2;
        int i7;
        Drawable drawable;
        Machine machine = this.homeActivity.getMachine();
        CommandsSender sender = this.homeActivity.getSender();
        boolean z6 = machine != null && machine.isConnected();
        if (z6) {
            int i8 = AnonymousClass2.$SwitchMap$com$kvenjoy$kdraw$machine$connection$Type[machine.getConnectionType().ordinal()];
            if (i8 == 1) {
                resources2 = getResources();
                i7 = R.drawable.ic_wifi;
            } else if (i8 == 2) {
                resources2 = getResources();
                i7 = R.drawable.ic_ble;
            } else {
                if (i8 != 3) {
                    drawable = null;
                    if (drawable != null) {
                        this.btnConnect.setCompoundDrawablesWithIntrinsicBounds(drawable, (Drawable) null, (Drawable) null, (Drawable) null);
                        button = this.btnConnect;
                        i5 = R.string.connected;
                    }
                    z5 = (sender != null && sender.isStreaming()) || (machine != null && machine.isOfflinePrint());
                    boolean z7 = (sender != null && sender.isPaused()) || (machine != null && machine.isOfflinePrintPaused());
                    this.controllerView.setDisable(!z6 || z5);
                    this.btnPenDown.setEnabled(z6 && !z5);
                    this.btnPenUp.setEnabled(z6 && !z5);
                    if (!z5 || machine == null) {
                        this.btnStop.setEnabled(false);
                        this.btnPauseOrResume.setEnabled(false);
                        this.tvTime.setText(GcodePreprocessorUtils.EMPTY);
                        this.pbStreaming.setProgress(0);
                    } else {
                        this.btnStop.setEnabled(true);
                        this.btnPauseOrResume.setEnabled(true);
                        this.pbStreaming.setProgress(Math.round((sender.isStreaming() ? sender.getProgress() : machine.getOfflinePrintProgress()) * this.pbStreaming.getMax()));
                        Button button3 = this.btnPauseOrResume;
                        if (z7) {
                            button3.setText(R.string.resume);
                            button2 = this.btnPauseOrResume;
                            resources = getResources();
                            i6 = R.drawable.selector_resume_button;
                        } else {
                            button3.setText(R.string.pause);
                            button2 = this.btnPauseOrResume;
                            resources = getResources();
                            i6 = R.drawable.selector_pause_button;
                        }
                        button2.setCompoundDrawablesWithIntrinsicBounds(resources.getDrawable(i6, null), (Drawable) null, (Drawable) null, (Drawable) null);
                        if (sender.isStreaming()) {
                            this.tvTime.setText(MessageFormat.format("{0} / {1}", Utils.formatTime(sender.getElapseTime() / 1000), Utils.formatTime(sender.getTotalTime() / 1000)));
                        } else {
                            this.tvTime.setText(R.string.offline_print_tips);
                        }
                    }
                    this.btnWarn.setVisibility(8);
                    if (machine instanceof GrblMachine) {
                        if ((machine.getStatus() != null ? GrblStatus.valueOf(machine.getStatus()) : null) == GrblStatus.Alarm) {
                            this.btnWarn.setVisibility(0);
                            return;
                        }
                        return;
                    }
                    return;
                }
                resources2 = getResources();
                i7 = R.drawable.ic_usb;
            }
            drawable = resources2.getDrawable(i7, null);
            if (drawable != null) {
            }
            if (sender != null) {
            }
            if (sender != null) {
            }
            this.controllerView.setDisable(!z6 || z5);
            this.btnPenDown.setEnabled(z6 && !z5);
            this.btnPenUp.setEnabled(z6 && !z5);
            if (z5) {
                this.btnStop.setEnabled(false);
                this.btnPauseOrResume.setEnabled(false);
                this.tvTime.setText(GcodePreprocessorUtils.EMPTY);
                this.pbStreaming.setProgress(0);
            }
            this.btnWarn.setVisibility(8);
            if (machine instanceof GrblMachine) {
            }
        } else {
            this.btnConnect.setCompoundDrawablesWithIntrinsicBounds(getResources().getDrawable(R.drawable.ic_disconnect, null), (Drawable) null, (Drawable) null, (Drawable) null);
            button = this.btnConnect;
            i5 = R.string.disconnected;
        }
        button.setText(i5);
        if (sender != null) {
        }
        if (sender != null) {
        }
        this.controllerView.setDisable(!z6 || z5);
        this.btnPenDown.setEnabled(z6 && !z5);
        this.btnPenUp.setEnabled(z6 && !z5);
        if (z5) {
        }
        this.btnWarn.setVisibility(8);
        if (machine instanceof GrblMachine) {
        }
    }
}
