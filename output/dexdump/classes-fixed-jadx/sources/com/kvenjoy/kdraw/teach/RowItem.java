package com.kvenjoy.kdraw.teach;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.LinearLayout;
import com.kvenjoy.kdraw.virtual.GcodePreprocessorUtils;
import java.util.Arrays;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class RowItem {
    private final String[] data;
    private final EditText[] ets;

    public RowItem(Context context, ViewGroup viewGroup, String[] strArr) {
        this.data = strArr;
        LinearLayout linearLayout = new LinearLayout(context);
        viewGroup.addView(linearLayout);
        this.ets = new EditText[strArr.length];
        for (int i5 = 0; i5 < strArr.length; i5++) {
            EditText editText = new EditText(context);
            editText.setText(strArr[i5]);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -2);
            layoutParams.weight = 1.0f;
            linearLayout.addView(editText, layoutParams);
            this.ets[i5] = editText;
        }
    }

    public void clear() {
        Arrays.fill(this.data, GcodePreprocessorUtils.EMPTY);
        for (EditText editText : this.ets) {
            editText.setText(GcodePreprocessorUtils.EMPTY);
        }
    }

    public String[] getData() {
        int i5 = 0;
        while (true) {
            EditText[] editTextArr = this.ets;
            if (i5 >= editTextArr.length) {
                return this.data;
            }
            this.data[i5] = editTextArr[i5].getText().toString();
            i5++;
        }
    }
}
