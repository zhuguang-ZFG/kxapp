package com.kvenjoy.kdraw.editor;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import android.widget.Toast;
import com.kvenjoy.kdraw.R;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Iterator;
import java.util.Locale;
import java.util.UUID;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class NewFontDialog extends androidx.appcompat.app.s implements View.OnClickListener {
    private final Button btnCancel;
    private final Button btnCreate;
    private final Callback callback;
    private final EditText etAuthor;
    private final EditText etDesc;
    private final EditText etName;
    private final EditText etPassword;
    private final Spinner spinnerType;

    public interface Callback {
        void create(com.kvenjoy.drawsoft.lib.font.c cVar);
    }

    public NewFontDialog(Context context, Callback callback) {
        super(context);
        this.callback = callback;
        setTitle(R.string.create_font);
        setContentView(R.layout.layout_create_font);
        Spinner spinner = (Spinner) findViewById(R.id.spinnerType);
        this.spinnerType = spinner;
        ArrayAdapter arrayAdapter = new ArrayAdapter(getContext(), android.R.layout.simple_spinner_dropdown_item);
        arrayAdapter.addAll(com.kvenjoy.drawsoft.lib.font.b.valuesCustom());
        spinner.setAdapter((SpinnerAdapter) arrayAdapter);
        this.etName = (EditText) findViewById(R.id.etFontName);
        this.etAuthor = (EditText) findViewById(R.id.etAuthor);
        this.etDesc = (EditText) findViewById(R.id.etDesc);
        this.etPassword = (EditText) findViewById(R.id.etPassword);
        Button button = (Button) findViewById(R.id.btnCancel);
        this.btnCancel = button;
        Button button2 = (Button) findViewById(R.id.btnCreate);
        this.btnCreate = button2;
        if (button != null) {
            button.setOnClickListener(this);
        }
        if (button2 != null) {
            button2.setOnClickListener(this);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view == this.btnCancel) {
            dismiss();
        } else if (view == this.btnCreate) {
            createFont();
        }
    }

    private void createFont() {
        String string = this.etName.getText().toString();
        String string2 = this.etAuthor.getText().toString();
        com.kvenjoy.drawsoft.lib.font.b bVar = (com.kvenjoy.drawsoft.lib.font.b) this.spinnerType.getSelectedItem();
        String string3 = this.etDesc.getText().toString();
        String string4 = this.etPassword.getText().toString();
        int dimensionPixelSize = getContext().getResources().getDimensionPixelSize(R.dimen.font_paint_size);
        int i5 = TextUtils.isEmpty(string) ? R.string.enter_name : TextUtils.isEmpty(string2) ? R.string.enter_author : -1;
        if (i5 != -1) {
            Toast.makeText(getContext(), i5, 0).show();
            return;
        }
        String strC = p.f.c(string, com.kvenjoy.drawsoft.lib.font.c.GCODE_FONT_EXP);
        Iterator<File> it = k2.b.f3558a.getLocalFonts().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            if (it.next().getName().equals(strC)) {
                strC = string + new SimpleDateFormat("yy-MM-dd", Locale.CHINESE).format(new Date()) + com.kvenjoy.drawsoft.lib.font.c.GCODE_FONT_EXP;
                break;
            }
        }
        String str = strC;
        com.kvenjoy.drawsoft.lib.font.c cVar = new com.kvenjoy.drawsoft.lib.font.c(bVar, string2, string, string3, dimensionPixelSize, 9, "kvenjoy", string4, UUID.randomUUID().toString());
        cVar.fileName = str;
        cVar.saveToFile(new File(k2.b.f3558a.getGcodeFontsPath(), str), null);
        this.callback.create(cVar);
        dismiss();
    }
}
