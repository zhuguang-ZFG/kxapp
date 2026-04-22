package com.kvenjoy.kdraw.settings;

import android.content.Context;
import android.view.View;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.SeekBar;
import com.kvenjoy.drawsoft.lib.data.FontsSetData;
import com.kvenjoy.drawsoft.lib.data.Storage;
import com.kvenjoy.kdraw.R;
import com.kvenjoy.kdraw.Utils;
import com.kvenjoy.kdraw.machine.machines.Machine;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
class CharsHandler extends BasicSetHandler {
    private final CheckBox cbTail;
    private final EditText etFirstRand;
    private final EditText etMaxRFontSize;
    private final EditText etMaxRRotate;
    private final EditText etMaxRSpace;
    private final EditText etMaxRXS;
    private final EditText etMaxRYS;
    private final EditText etMinRFontSize;
    private final EditText etMinRRotate;
    private final EditText etMinRSpace;
    private final EditText etMinRXS;
    private final EditText etMinRYS;
    private final EditText etTailMax;
    private final EditText etTailMin;
    private FontsSetData fontsSetData;
    private final float pathDistortionMax;
    private final RuleBaselineView rulePreview;
    private final SeekBar sbAmpLength;
    private final SeekBar sbAmpStrength;
    private final SeekBar sbBaseline;
    private final SeekBar sbBaselineRandom;
    private final SeekBar sbPathDistortion;

    public CharsHandler(Context context, View view, Machine machine) {
        super(context, view, machine);
        this.pathDistortionMax = 20.0f;
        this.sbBaseline = (SeekBar) view.findViewById(R.id.sbBaseline);
        this.sbBaselineRandom = (SeekBar) view.findViewById(R.id.sbBaselineRandom);
        SeekBar seekBar = (SeekBar) view.findViewById(R.id.sbAmpLength);
        this.sbAmpLength = seekBar;
        seekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() { // from class: com.kvenjoy.kdraw.settings.CharsHandler.1
            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onProgressChanged(SeekBar seekBar2, int i5, boolean z5) {
                CharsHandler.this.rulePreview.setValues(seekBar2.getProgress());
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStartTrackingTouch(SeekBar seekBar2) {
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStopTrackingTouch(SeekBar seekBar2) {
            }
        });
        this.sbAmpStrength = (SeekBar) view.findViewById(R.id.sbAmpStrength);
        this.rulePreview = (RuleBaselineView) view.findViewById(R.id.rulePreview);
        this.etFirstRand = (EditText) view.findViewById(R.id.etFirstRandom);
        CheckBox checkBox = (CheckBox) view.findViewById(R.id.cbTail);
        this.cbTail = checkBox;
        this.etTailMin = (EditText) view.findViewById(R.id.etTailMin);
        this.etTailMax = (EditText) view.findViewById(R.id.etTailMax);
        checkBox.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.kvenjoy.kdraw.settings.b
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z5) {
                this.f2777a.lambda$new$0(compoundButton, z5);
            }
        });
        this.etMinRFontSize = (EditText) view.findViewById(R.id.etMinRFontSize);
        this.etMaxRFontSize = (EditText) view.findViewById(R.id.etMaxRFontSize);
        this.etMinRSpace = (EditText) view.findViewById(R.id.etMinRSpace);
        this.etMaxRSpace = (EditText) view.findViewById(R.id.etMaxRSpace);
        this.etMinRRotate = (EditText) view.findViewById(R.id.etMinRRotate);
        this.etMaxRRotate = (EditText) view.findViewById(R.id.etMaxRRotate);
        this.etMinRYS = (EditText) view.findViewById(R.id.etMinRYS);
        this.etMaxRYS = (EditText) view.findViewById(R.id.etMaxRYS);
        this.etMinRXS = (EditText) view.findViewById(R.id.etMinRXS);
        this.etMaxRXS = (EditText) view.findViewById(R.id.etMaxRXS);
        view.findViewById(R.id.btnResetFontMatrix).setOnClickListener(new View.OnClickListener() { // from class: com.kvenjoy.kdraw.settings.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f2778a.clickResetFontMatrix(view2);
            }
        });
        view.findViewById(R.id.btnFontMatrixRecommend).setOnClickListener(new a(1, this));
        view.findViewById(R.id.btnReset).setOnClickListener(new View.OnClickListener() { // from class: com.kvenjoy.kdraw.settings.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f2779a.clickReset(view2);
            }
        });
        this.sbPathDistortion = (SeekBar) view.findViewById(R.id.sbPathDistortion);
        updateUI();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clickRecommendFontMatrix(View view) {
        FontsSetData fontsSetData = this.fontsSetData;
        fontsSetData.randomFontSize = new float[]{0.95f, 1.0f};
        fontsSetData.randomSpace = new float[]{0.95f, 1.0f};
        fontsSetData.randomRotate = new float[]{-5.0f, 5.0f};
        fontsSetData.randomXScale = new float[]{0.95f, 1.0f};
        fontsSetData.randomYScale = new float[]{0.95f, 1.0f};
        updateUI();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clickReset(View view) {
        FontsSetData fontsSetData = this.fontsSetData;
        fontsSetData.baseLine = 1.0f;
        fontsSetData.randomY = 0.0f;
        fontsSetData.ampLength[1] = 0.0f;
        fontsSetData.ampStrength[1] = 0.0f;
        fontsSetData.randomFirstPos = 0.0f;
        fontsSetData.enableTail = false;
        fontsSetData.minTail = 0;
        fontsSetData.maxTail = 0;
        fontsSetData.angleStrength = 0.0f;
        fontsSetData.lengthStrength = 0.0f;
        fontsSetData.skeletonStrength = 5.0f;
        updateUI();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clickResetFontMatrix(View view) {
        FontsSetData fontsSetData = this.fontsSetData;
        fontsSetData.randomFontSize = new float[]{1.0f, 1.0f};
        fontsSetData.randomSpace = new float[]{1.0f, 1.0f};
        fontsSetData.randomRotate = new float[]{0.0f, 0.0f};
        fontsSetData.randomXScale = new float[]{1.0f, 1.0f};
        fontsSetData.randomYScale = new float[]{1.0f, 1.0f};
        fontsSetData.angleStrength = 0.0f;
        updateUI();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0(CompoundButton compoundButton, boolean z5) {
        this.etTailMin.setEnabled(z5);
        this.etTailMax.setEnabled(z5);
    }

    private void updateUI() {
        FontsSetData fontsSetData = (FontsSetData) Storage.getStore(FontsSetData.class);
        this.fontsSetData = fontsSetData;
        this.sbBaseline.setProgress(Math.round(fontsSetData.baseLine * 100.0f));
        this.sbBaselineRandom.setProgress(Math.round(this.fontsSetData.randomY * 100.0f));
        this.sbAmpLength.setProgress((int) this.fontsSetData.ampLength[1]);
        this.sbAmpStrength.setProgress((int) this.fontsSetData.ampStrength[1]);
        this.etFirstRand.setText(String.valueOf(this.fontsSetData.randomFirstPos));
        this.cbTail.setChecked(this.fontsSetData.enableTail);
        this.etTailMin.setText(String.valueOf(this.fontsSetData.minTail));
        this.etTailMax.setText(String.valueOf(this.fontsSetData.maxTail));
        this.etMinRFontSize.setText(String.valueOf((int) (this.fontsSetData.randomFontSize[0] * 100.0f)));
        this.etMaxRFontSize.setText(String.valueOf((int) (this.fontsSetData.randomFontSize[1] * 100.0f)));
        this.etMinRSpace.setText(String.valueOf((int) (this.fontsSetData.randomSpace[0] * 100.0f)));
        this.etMaxRSpace.setText(String.valueOf((int) (this.fontsSetData.randomSpace[1] * 100.0f)));
        this.etMinRRotate.setText(String.valueOf((int) this.fontsSetData.randomRotate[0]));
        this.etMaxRRotate.setText(String.valueOf((int) this.fontsSetData.randomRotate[1]));
        this.etMinRYS.setText(String.valueOf((int) (this.fontsSetData.randomYScale[0] * 100.0f)));
        this.etMaxRYS.setText(String.valueOf((int) (this.fontsSetData.randomYScale[1] * 100.0f)));
        this.etMinRXS.setText(String.valueOf((int) (this.fontsSetData.randomXScale[0] * 100.0f)));
        this.etMaxRXS.setText(String.valueOf((int) (this.fontsSetData.randomXScale[1] * 100.0f)));
        float f = this.fontsSetData.angleStrength / 20.0f;
        this.sbPathDistortion.setProgress(Math.round(f * r1.getMax()));
    }

    @Override // com.kvenjoy.kdraw.settings.BasicSetHandler
    public void destroy() {
        super.destroy();
        this.fontsSetData.baseLine = this.sbBaseline.getProgress() / 100.0f;
        this.fontsSetData.randomY = this.sbBaselineRandom.getProgress() / 100.0f;
        this.fontsSetData.ampLength[1] = this.sbAmpLength.getProgress();
        this.fontsSetData.ampStrength[1] = this.sbAmpStrength.getProgress();
        this.fontsSetData.randomFirstPos = Utils.getFloatValue(this.etFirstRand);
        this.fontsSetData.enableTail = this.cbTail.isChecked();
        this.fontsSetData.minTail = Utils.getIntValue(this.etTailMin);
        this.fontsSetData.maxTail = Utils.getIntValue(this.etTailMax);
        this.fontsSetData.randomFontSize = new float[]{Utils.getIntValue(this.etMinRFontSize) / 100.0f, Utils.getIntValue(this.etMaxRFontSize) / 100.0f};
        this.fontsSetData.randomSpace = new float[]{Utils.getIntValue(this.etMinRSpace) / 100.0f, Utils.getIntValue(this.etMaxRSpace) / 100.0f};
        this.fontsSetData.randomRotate = new float[]{Utils.getIntValue(this.etMinRRotate), Utils.getIntValue(this.etMaxRRotate)};
        this.fontsSetData.randomXScale = new float[]{Utils.getIntValue(this.etMinRYS) / 100.0f, Utils.getIntValue(this.etMaxRYS) / 100.0f};
        this.fontsSetData.randomYScale = new float[]{Utils.getIntValue(this.etMinRXS) / 100.0f, Utils.getIntValue(this.etMaxRXS) / 100.0f};
        FontsSetData fontsSetData = this.fontsSetData;
        o2.h hVar = o2.d.f4101a;
        float progress = (20.0f * (this.sbPathDistortion.getProgress() / this.sbPathDistortion.getMax())) + 0.0f;
        fontsSetData.angleStrength = progress;
        fontsSetData.lengthStrength = progress / 10.0f;
        fontsSetData.skeletonStrength = 5.0f;
    }
}
