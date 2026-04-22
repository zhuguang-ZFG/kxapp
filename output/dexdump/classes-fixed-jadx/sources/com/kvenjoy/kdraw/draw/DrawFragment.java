package com.kvenjoy.kdraw.draw;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.Toast;
import android.widget.ToggleButton;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.kvenjoy.drawsoft.lib.font.j;
import com.kvenjoy.kdraw.BasicFragment;
import com.kvenjoy.kdraw.HomeActivity;
import com.kvenjoy.kdraw.R;
import com.kvenjoy.kdraw.draw.DrawFragment;
import com.kvenjoy.kdraw.gcode.GcodeCreaterDialog;
import com.kvenjoy.kdraw.gcode.GcodeGeneratorFactory;
import com.kvenjoy.kdraw.t;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import s2.c;
import s2.d;
import s2.f;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class DrawFragment extends BasicFragment {
    private BottomSheetBehavior<View> bottomSheetBehavior;
    private Button btnClear;
    private ToggleButton btnMode;
    private Button btnUndo;
    private Button btnWrite;
    private FloatingActionButton floatingBtnEdit;
    private PaintView paintView;

    private void createPaths() {
        ArrayList arrayList = new ArrayList();
        List<j> gcodePaths = this.paintView.getGcodePaths();
        if (gcodePaths.isEmpty()) {
            Toast.makeText(getContext(), R.string.no_paths, 0).show();
        } else {
            arrayList.add(GcodeGeneratorFactory.createGcodeGenerator(this.homeActivity.getMachine(), gcodePaths));
            new GcodeCreaterDialog(arrayList, false, new d(this)).show(getParentFragmentManager(), "gcode creater");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$clickButton$3(HomeActivity homeActivity) {
        if (homeActivity.getMachine().isOfflinePrint() || homeActivity.getSender().isStreaming()) {
            Toast.makeText(getContext(), R.string.running, 0).show();
        } else {
            this.bottomSheetBehavior.C(5);
            createPaths();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$createPaths$4(List list) {
        if (list.isEmpty()) {
            return;
        }
        this.homeActivity.getBinder().print((List<File>) list, getParentFragmentManager());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreateView$0(EditText editText, DialogInterface dialogInterface, int i5) {
        int i6;
        if (i5 == -1) {
            try {
                i6 = Integer.parseInt(editText.getText().toString());
            } catch (NumberFormatException unused) {
                i6 = 0;
            }
            if (i6 > 0) {
                this.paintView.setPolygonEdgeNum(i6);
            } else {
                Toast.makeText(getContext(), R.string.input_valid_edge_num, 0).show();
            }
        }
        dialogInterface.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreateView$1(RadioGroup radioGroup, int i5) {
        PaintView paintView;
        int i6;
        int i7 = 0;
        if (i5 == 2131296781) {
            this.paintView.setDrawType(0);
            return;
        }
        if (i5 == 2131296777) {
            paintView = this.paintView;
            i6 = 7;
        } else if (i5 == 2131296766) {
            paintView = this.paintView;
            i6 = 2;
        } else if (i5 == 2131296782) {
            paintView = this.paintView;
            i6 = 1;
        } else if (i5 == 2131296783) {
            paintView = this.paintView;
            i6 = 5;
        } else {
            if (i5 != 2131296767) {
                if (i5 == 2131296769) {
                    this.paintView.setDrawType(4);
                    EditText editText = new EditText(getContext());
                    editText.setInputType(4096);
                    AlertDialog.Builder builder = new AlertDialog.Builder(getContext(), R.style.AlertDialogStyle);
                    builder.setView(editText);
                    builder.setTitle(R.string.input_edge_num);
                    f fVar = new f(i7, this, editText);
                    builder.setNegativeButton(R.string.cancel, fVar);
                    builder.setPositiveButton(R.string.ok, fVar);
                    builder.create().show();
                    return;
                }
                return;
            }
            paintView = this.paintView;
            i6 = 6;
        }
        paintView.setDrawType(i6);
    }

    @Override // com.kvenjoy.kdraw.BasicFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        final int i5 = 0;
        View viewInflate = layoutInflater.inflate(R.layout.fragment_draw, viewGroup, false);
        this.paintView = (PaintView) viewInflate.findViewById(R.id.paintView);
        RadioGroup radioGroup = (RadioGroup) viewInflate.findViewById(R.id.radioGroup);
        radioGroup.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() { // from class: s2.a
            @Override // android.widget.RadioGroup.OnCheckedChangeListener
            public final void onCheckedChanged(RadioGroup radioGroup2, int i6) {
                this.f4817a.lambda$onCreateView$1(radioGroup2, i6);
            }
        });
        Button button = (Button) viewInflate.findViewById(R.id.btnUndo);
        this.btnUndo = button;
        button.setOnClickListener(new View.OnClickListener(this) { // from class: s2.b

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ DrawFragment f4819c;

            {
                this.f4819c = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i6 = i5;
                DrawFragment drawFragment = this.f4819c;
                switch (i6) {
                    case 0:
                        drawFragment.clickButton(view);
                        break;
                    default:
                        drawFragment.clickButton(view);
                        break;
                }
            }
        });
        Button button2 = (Button) viewInflate.findViewById(R.id.btnClear);
        this.btnClear = button2;
        button2.setOnClickListener(new View.OnClickListener(this) { // from class: s2.b

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ DrawFragment f4819c;

            {
                this.f4819c = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i6 = i5;
                DrawFragment drawFragment = this.f4819c;
                switch (i6) {
                    case 0:
                        drawFragment.clickButton(view);
                        break;
                    default:
                        drawFragment.clickButton(view);
                        break;
                }
            }
        });
        BottomSheetBehavior<View> bottomSheetBehaviorX = BottomSheetBehavior.x(viewInflate.findViewById(R.id.design_bottom_sheet1));
        this.bottomSheetBehavior = bottomSheetBehaviorX;
        bottomSheetBehaviorX.C(5);
        FloatingActionButton floatingActionButton = (FloatingActionButton) viewInflate.findViewById(R.id.floatingBtnEdit);
        this.floatingBtnEdit = floatingActionButton;
        floatingActionButton.setOnClickListener(new t(4, this));
        ToggleButton toggleButton = (ToggleButton) viewInflate.findViewById(R.id.toggleButton);
        this.btnMode = toggleButton;
        final int i6 = 1;
        toggleButton.setOnClickListener(new View.OnClickListener(this) { // from class: s2.b

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ DrawFragment f4819c;

            {
                this.f4819c = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i62 = i6;
                DrawFragment drawFragment = this.f4819c;
                switch (i62) {
                    case 0:
                        drawFragment.clickButton(view);
                        break;
                    default:
                        drawFragment.clickButton(view);
                        break;
                }
            }
        });
        Button button3 = (Button) viewInflate.findViewById(R.id.btnWrite);
        this.btnWrite = button3;
        button3.setOnClickListener(new View.OnClickListener(this) { // from class: s2.b

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ DrawFragment f4819c;

            {
                this.f4819c = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i62 = i6;
                DrawFragment drawFragment = this.f4819c;
                switch (i62) {
                    case 0:
                        drawFragment.clickButton(view);
                        break;
                    default:
                        drawFragment.clickButton(view);
                        break;
                }
            }
        });
        this.paintView.setListener(new c(this, radioGroup));
        return viewInflate;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clickButton(View view) {
        BottomSheetBehavior<View> bottomSheetBehavior;
        if (view == this.floatingBtnEdit) {
            bottomSheetBehavior = this.bottomSheetBehavior;
            if (bottomSheetBehavior.F != 4) {
                bottomSheetBehavior.C(4);
                return;
            }
        } else {
            if (view == this.btnUndo) {
                this.paintView.undo();
                return;
            }
            if (view != this.btnClear) {
                if (view == this.btnWrite) {
                    this.homeActivity.requireMachine(new HomeActivity.WaitConnectedListener() { // from class: s2.e
                        @Override // com.kvenjoy.kdraw.HomeActivity.WaitConnectedListener
                        public final void onConnected(HomeActivity homeActivity) {
                            this.f4823a.lambda$clickButton$3(homeActivity);
                        }
                    });
                    return;
                }
                ToggleButton toggleButton = this.btnMode;
                if (view == toggleButton) {
                    this.paintView.setHandMode(toggleButton.isChecked());
                    return;
                }
                return;
            }
            this.paintView.clear();
            bottomSheetBehavior = this.bottomSheetBehavior;
        }
        bottomSheetBehavior.C(5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$onCreateView$2(RadioGroup radioGroup, boolean z5) {
        int i5;
        if (z5) {
            BottomSheetBehavior<View> bottomSheetBehavior = this.bottomSheetBehavior;
            if (bottomSheetBehavior.F != 5) {
                bottomSheetBehavior.C(5);
            }
            i5 = 8;
            radioGroup.setVisibility(8);
            this.floatingBtnEdit.h();
        } else {
            i5 = 0;
            radioGroup.setVisibility(0);
            this.floatingBtnEdit.o();
        }
        this.btnMode.setVisibility(i5);
    }
}
