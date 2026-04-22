package com.kvenjoy.kdraw.teach;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TextView;
import com.kvenjoy.kdraw.R;
import com.kvenjoy.kdraw.Utils;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class ColWidthItem {
    private final EditText etWidth;
    private final View view;

    public ColWidthItem(Context context, ViewGroup viewGroup, int i5, int i6) {
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.layout_col_width, viewGroup, false);
        this.view = viewInflate;
        viewGroup.addView(viewInflate);
        ((TextView) viewInflate.findViewById(R.id.tvColName)).setText(context.getString(R.string.col_name, Integer.valueOf(i5 + 1)));
        EditText editText = (EditText) viewInflate.findViewById(R.id.etColWidth);
        this.etWidth = editText;
        editText.setText(String.valueOf(i6));
    }

    public int getColWidth() {
        return Utils.getIntValue(this.etWidth);
    }

    public View getView() {
        return this.view;
    }
}
