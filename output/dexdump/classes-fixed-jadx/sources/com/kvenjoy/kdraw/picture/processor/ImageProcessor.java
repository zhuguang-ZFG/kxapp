package com.kvenjoy.kdraw.picture.processor;

import android.app.Dialog;
import android.graphics.Bitmap;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.EditText;
import androidx.appcompat.widget.SwitchCompat;
import c.a;
import com.kvenjoy.drawsoft.lib.font.f;
import com.kvenjoy.drawsoft.lib.font.j;
import com.kvenjoy.kdraw.R;
import com.kvenjoy.kdraw.Utils;
import java.util.List;
import o2.i;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public abstract class ImageProcessor {
    private static int angle = 0;
    private static boolean flipX = false;
    private static boolean flipY = false;
    private static float height = 0.0f;
    private static boolean keepRatio = true;
    private static float ratio;
    private static float width;
    private CheckBox cbFlipX;
    private CheckBox cbFlipY;
    private EditText etAngle;
    private EditText etHeight;
    private EditText etWidth;
    private i pathsBounds;
    private SwitchCompat switchLockRatio;

    public void applyParams() {
        width = Utils.getFloatValue(this.etWidth);
        height = Utils.getFloatValue(this.etHeight);
        keepRatio = this.switchLockRatio.isChecked();
        flipX = this.cbFlipX.isChecked();
        flipY = this.cbFlipY.isChecked();
        angle = Integer.parseInt(this.etAngle.getText().toString());
    }

    public void createViewContent(Dialog dialog, ViewGroup viewGroup) {
        View viewInflate = dialog.getLayoutInflater().inflate(R.layout.layout_base_image_processor, viewGroup, false);
        this.etWidth = (EditText) viewInflate.findViewById(R.id.etWidth);
        this.etHeight = (EditText) viewInflate.findViewById(R.id.etHeight);
        this.switchLockRatio = (SwitchCompat) viewInflate.findViewById(R.id.switchLockRatio);
        this.cbFlipX = (CheckBox) viewInflate.findViewById(R.id.cbFlipX);
        this.cbFlipY = (CheckBox) viewInflate.findViewById(R.id.cbFlipY);
        this.etAngle = (EditText) viewInflate.findViewById(R.id.etAngle);
        this.cbFlipX.setChecked(flipX);
        this.cbFlipY.setChecked(flipY);
        this.etWidth.setText(String.valueOf(width));
        this.etHeight.setText(String.valueOf(height));
        this.switchLockRatio.setChecked(keepRatio);
        viewGroup.addView(viewInflate);
        this.etAngle.setText(String.valueOf(angle));
        this.etWidth.setText(String.valueOf(width));
        this.etHeight.setText(String.valueOf(height));
        this.etWidth.addTextChangedListener(new TextWatcher() { // from class: com.kvenjoy.kdraw.picture.processor.ImageProcessor.1
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i5, int i6, int i7) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i5, int i6, int i7) {
                if (ImageProcessor.this.switchLockRatio.isChecked() && ImageProcessor.this.etWidth.hasFocus()) {
                    ImageProcessor.this.etHeight.setText(String.valueOf(Utils.formatFloat(Utils.getFloatValue(ImageProcessor.this.etWidth) / ImageProcessor.ratio)));
                }
            }
        });
        this.etHeight.addTextChangedListener(new TextWatcher() { // from class: com.kvenjoy.kdraw.picture.processor.ImageProcessor.2
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i5, int i6, int i7) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i5, int i6, int i7) {
                if (ImageProcessor.this.switchLockRatio.isChecked() && ImageProcessor.this.etHeight.hasFocus()) {
                    ImageProcessor.this.etWidth.setText(String.valueOf(Utils.formatFloat(ImageProcessor.ratio * Utils.getFloatValue(ImageProcessor.this.etHeight))));
                }
            }
        });
    }

    public abstract List<j> process(Bitmap bitmap);

    public void reset() {
        width = 0.0f;
        height = 0.0f;
        flipX = false;
        flipY = false;
        keepRatio = true;
        angle = 0;
    }

    public float getHeight() {
        i iVar = this.pathsBounds;
        return Utils.formatFloat(f.p(iVar.f4113d - iVar.f4111b));
    }

    public float getWidth() {
        i iVar = this.pathsBounds;
        return Utils.formatFloat(f.p(iVar.f4112c - iVar.f4110a));
    }

    public void postProcess(List<j> list) {
        i iVarH = a.H(list);
        ratio = (iVarH.f4112c - iVarH.f4110a) / (iVarH.f4113d - iVarH.f4111b);
        float fM = f.m(width) / (iVarH.f4112c - iVarH.f4110a);
        float fM2 = f.m(height) / (iVarH.f4113d - iVarH.f4111b);
        if (fM == 0.0f) {
            if (fM2 == 0.0f) {
                fM = 1.0f;
            } else {
                fM = fM2;
            }
        }
        if (fM2 == 0.0f) {
            fM2 = fM;
        }
        if (flipX) {
            fM *= -1.0f;
        }
        if (flipY) {
            fM2 *= -1.0f;
        }
        a.k0(list, fM, fM2);
        int i5 = angle;
        if (i5 != 0) {
            a.j0(list, i5, 0.0f);
        }
        i iVarH2 = a.H(list);
        this.pathsBounds = iVarH2;
        a.q0(list, -iVarH2.f4110a, -iVarH2.f4111b);
        if (width == 0.0f && height == 0.0f) {
            width = getWidth();
            height = getHeight();
        }
    }
}
