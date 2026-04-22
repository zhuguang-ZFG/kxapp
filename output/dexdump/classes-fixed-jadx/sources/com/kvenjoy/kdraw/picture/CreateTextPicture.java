package com.kvenjoy.kdraw.picture;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import androidx.appcompat.app.s;
import com.kvenjoy.drawsoft.lib.data.Storage;
import com.kvenjoy.kdraw.R;
import com.kvenjoy.kdraw.Utils;
import com.kvenjoy.kdraw.data.CreateTextData;
import com.kvenjoy.kdraw.font.h;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class CreateTextPicture extends s {
    private androidx.activity.result.c<Intent> browseFontLauncher;
    private final EditText etText;
    private SpinnerAdapter fontAdapter;
    private File fontFolder;
    private final RadioButton rbBI;
    private final RadioButton rbBold;
    private final RadioButton rbItalic;
    private final RadioButton rbNormal;
    private final RadioButton rbUserFont;
    private Spinner spinnerFont;

    public interface Callback {
        void onCreateText(Bitmap bitmap);
    }

    public CreateTextPicture(Context context, final Callback callback) {
        RadioButton radioButton;
        super(context);
        setOwnerActivity((Activity) context);
        setContentView(R.layout.layout_create_text);
        this.spinnerFont = (Spinner) findViewById(R.id.spinnerFont);
        EditText editText = (EditText) findViewById(R.id.etText);
        this.etText = editText;
        RadioButton radioButton2 = (RadioButton) findViewById(R.id.rbNormal);
        this.rbNormal = radioButton2;
        RadioButton radioButton3 = (RadioButton) findViewById(R.id.rbBold);
        this.rbBold = radioButton3;
        RadioButton radioButton4 = (RadioButton) findViewById(R.id.rbItalic);
        this.rbItalic = radioButton4;
        RadioButton radioButton5 = (RadioButton) findViewById(R.id.rbBoldItalic);
        this.rbBI = radioButton5;
        RadioButton radioButton6 = (RadioButton) findViewById(R.id.rbSystemFont);
        RadioButton radioButton7 = (RadioButton) findViewById(R.id.rbUserFont);
        this.rbUserFont = radioButton7;
        final EditText editText2 = (EditText) findViewById(R.id.etFontSize);
        final EditText editText3 = (EditText) findViewById(R.id.etLineGap);
        final int i5 = 0;
        radioButton7.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener(this) { // from class: com.kvenjoy.kdraw.picture.b

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ CreateTextPicture f2761b;

            {
                this.f2761b = this;
            }

            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z5) {
                int i6 = i5;
                CreateTextPicture createTextPicture = this.f2761b;
                switch (i6) {
                    case 0:
                        createTextPicture.lambda$new$0(compoundButton, z5);
                        break;
                    default:
                        createTextPicture.lambda$new$3(compoundButton, z5);
                        break;
                }
            }
        });
        radioButton6.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener(this) { // from class: com.kvenjoy.kdraw.picture.c

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ CreateTextPicture f2763b;

            {
                this.f2763b = this;
            }

            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z5) {
                int i6 = i5;
                CreateTextPicture createTextPicture = this.f2763b;
                switch (i6) {
                    case 0:
                        createTextPicture.lambda$new$1(compoundButton, z5);
                        break;
                    default:
                        createTextPicture.lambda$new$4(compoundButton, z5);
                        break;
                }
            }
        });
        this.spinnerFont.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() { // from class: com.kvenjoy.kdraw.picture.CreateTextPicture.1
            @Override // android.widget.AdapterView.OnItemSelectedListener
            public void onItemSelected(AdapterView<?> adapterView, View view, int i6, long j5) {
                CreateTextPicture.this.updateTypeface();
            }

            @Override // android.widget.AdapterView.OnItemSelectedListener
            public void onNothingSelected(AdapterView<?> adapterView) {
            }
        });
        radioButton2.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener(this) { // from class: com.kvenjoy.kdraw.picture.d

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ CreateTextPicture f2765b;

            {
                this.f2765b = this;
            }

            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z5) {
                int i6 = i5;
                CreateTextPicture createTextPicture = this.f2765b;
                switch (i6) {
                    case 0:
                        createTextPicture.lambda$new$2(compoundButton, z5);
                        break;
                    default:
                        createTextPicture.lambda$new$5(compoundButton, z5);
                        break;
                }
            }
        });
        final int i6 = 1;
        radioButton3.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener(this) { // from class: com.kvenjoy.kdraw.picture.b

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ CreateTextPicture f2761b;

            {
                this.f2761b = this;
            }

            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z5) {
                int i62 = i6;
                CreateTextPicture createTextPicture = this.f2761b;
                switch (i62) {
                    case 0:
                        createTextPicture.lambda$new$0(compoundButton, z5);
                        break;
                    default:
                        createTextPicture.lambda$new$3(compoundButton, z5);
                        break;
                }
            }
        });
        radioButton4.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener(this) { // from class: com.kvenjoy.kdraw.picture.c

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ CreateTextPicture f2763b;

            {
                this.f2763b = this;
            }

            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z5) {
                int i62 = i6;
                CreateTextPicture createTextPicture = this.f2763b;
                switch (i62) {
                    case 0:
                        createTextPicture.lambda$new$1(compoundButton, z5);
                        break;
                    default:
                        createTextPicture.lambda$new$4(compoundButton, z5);
                        break;
                }
            }
        });
        radioButton5.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener(this) { // from class: com.kvenjoy.kdraw.picture.d

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ CreateTextPicture f2765b;

            {
                this.f2765b = this;
            }

            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z5) {
                int i62 = i6;
                CreateTextPicture createTextPicture = this.f2765b;
                switch (i62) {
                    case 0:
                        createTextPicture.lambda$new$2(compoundButton, z5);
                        break;
                    default:
                        createTextPicture.lambda$new$5(compoundButton, z5);
                        break;
                }
            }
        });
        final CreateTextData createTextData = (CreateTextData) Storage.getStore(CreateTextData.class);
        if (!TextUtils.isEmpty(createTextData.text)) {
            editText.setText(createTextData.text);
        }
        if (createTextData.isUserFontFolder) {
            radioButton7.setChecked(true);
        } else {
            radioButton6.setChecked(true);
        }
        while (true) {
            if (i5 >= this.fontAdapter.getCount()) {
                break;
            }
            if (((String) this.fontAdapter.getItem(i5)).equals(createTextData.selectedFont)) {
                this.spinnerFont.setSelection(i5);
                break;
            }
            i5++;
        }
        int i7 = createTextData.fontStyle;
        if (i7 == 0) {
            radioButton = this.rbNormal;
        } else if (i7 == 1) {
            radioButton = this.rbBold;
        } else {
            if (i7 != 2) {
                if (i7 == 3) {
                    radioButton = this.rbBI;
                }
                editText2.setText(String.valueOf(createTextData.fontSize));
                editText3.setText(String.valueOf(createTextData.lineGap));
                findViewById(R.id.btnCreate).setOnClickListener(new View.OnClickListener() { // from class: com.kvenjoy.kdraw.picture.e
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        this.f2766a.lambda$new$6(editText2, editText3, createTextData, callback, view);
                    }
                });
                findViewById(R.id.btnHelp).setOnClickListener(new h(5, context));
            }
            radioButton = this.rbItalic;
        }
        radioButton.setChecked(true);
        editText2.setText(String.valueOf(createTextData.fontSize));
        editText3.setText(String.valueOf(createTextData.lineGap));
        findViewById(R.id.btnCreate).setOnClickListener(new View.OnClickListener() { // from class: com.kvenjoy.kdraw.picture.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f2766a.lambda$new$6(editText2, editText3, createTextData, callback, view);
            }
        });
        findViewById(R.id.btnHelp).setOnClickListener(new h(5, context));
    }

    private Bitmap createBitmap(String str, float f, float f5, Typeface typeface) {
        Paint paint = new Paint();
        paint.setTypeface(typeface);
        paint.setTextSize(f);
        Paint.FontMetrics fontMetrics = paint.getFontMetrics();
        String[] strArrSplit = str.split("\n");
        int i5 = 0;
        for (String str2 : strArrSplit) {
            int iMeasureText = (int) paint.measureText(str2);
            if (iMeasureText > i5) {
                i5 = iMeasureText;
            }
        }
        float fM = com.kvenjoy.drawsoft.lib.font.f.m(f5);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i5 + 10, ((int) (((fontMetrics.descent - fontMetrics.ascent) + fM) * strArrSplit.length)) + 10, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        paint.setColor(-1);
        canvas.drawRect(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight(), paint);
        paint.setColor(-16777216);
        float f6 = 2.0f;
        for (String str3 : strArrSplit) {
            float f7 = f6 - fontMetrics.ascent;
            canvas.drawText(str3, 0.0f, f7, paint);
            f6 = f7 + fontMetrics.descent + fM;
        }
        return bitmapCreateBitmap;
    }

    private Typeface getTypeface() {
        String string = this.spinnerFont.getSelectedItem().toString();
        int i5 = 0;
        if (!this.rbNormal.isChecked()) {
            if (this.rbBold.isChecked()) {
                i5 = 1;
            } else if (this.rbItalic.isChecked()) {
                i5 = 2;
            } else if (this.rbBI.isChecked()) {
                i5 = 3;
            }
        }
        return Typeface.create(Typeface.createFromFile(this.fontFolder.getPath() + "/" + string), i5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$1(CompoundButton compoundButton, boolean z5) {
        if (z5) {
            loadFont("/system/fonts/");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$2(CompoundButton compoundButton, boolean z5) {
        updateTypeface();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$3(CompoundButton compoundButton, boolean z5) {
        updateTypeface();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$4(CompoundButton compoundButton, boolean z5) {
        updateTypeface();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$5(CompoundButton compoundButton, boolean z5) {
        updateTypeface();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$6(EditText editText, EditText editText2, CreateTextData createTextData, Callback callback, View view) {
        String strTrim = this.etText.getText().toString().trim();
        if (TextUtils.isEmpty(strTrim)) {
            return;
        }
        String string = this.spinnerFont.getSelectedItem().toString();
        int i5 = 0;
        if (!this.rbNormal.isChecked()) {
            if (this.rbBold.isChecked()) {
                i5 = 1;
            } else if (this.rbItalic.isChecked()) {
                i5 = 2;
            } else if (this.rbBI.isChecked()) {
                i5 = 3;
            }
        }
        float fMin = Math.min(1000.0f, Utils.getFloatValue(editText));
        float floatValue = Utils.getFloatValue(editText2);
        Bitmap bitmapCreateBitmap = createBitmap(strTrim, fMin, floatValue, getTypeface());
        createTextData.text = strTrim;
        createTextData.isUserFontFolder = this.rbUserFont.isChecked();
        createTextData.fontStyle = i5;
        createTextData.selectedFont = string;
        createTextData.fontSize = fMin;
        createTextData.lineGap = floatValue;
        Storage.flashStore(createTextData);
        callback.onCreateText(bitmapCreateBitmap);
        dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$new$8(Context context, View view) {
        Utils.showChooseDialog(context, R.string.ttf_paths, R.string.ok, -1, new DialogInterface.OnClickListener() { // from class: com.kvenjoy.kdraw.picture.a
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i5) {
                dialogInterface.dismiss();
            }
        });
    }

    private void loadFont(String str) {
        String[] list;
        this.fontFolder = new File(str);
        ArrayList arrayList = new ArrayList();
        if (this.fontFolder.exists() && (list = this.fontFolder.list()) != null) {
            arrayList.addAll(Arrays.asList(list));
        }
        ArrayAdapter arrayAdapter = new ArrayAdapter(getContext(), android.R.layout.simple_spinner_item, arrayList);
        this.fontAdapter = arrayAdapter;
        this.spinnerFont.setAdapter((SpinnerAdapter) arrayAdapter);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateTypeface() {
        this.etText.setTypeface(getTypeface());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$new$0(CompoundButton compoundButton, boolean z5) {
        if (z5) {
            File file = new File(k2.b.f3558a.getAppPath(), "fonts");
            if (!file.exists() && file.mkdirs()) {
                try {
                    for (String str : getOwnerActivity().getAssets().list("ttf")) {
                        a5.c.c(new File(file, str), getOwnerActivity().getAssets().open("ttf/" + str));
                    }
                } catch (IOException e5) {
                    throw new RuntimeException(e5);
                }
            }
            loadFont(file.getPath());
        }
    }
}
