package com.kvenjoy.kdraw.teach;

import android.content.DialogInterface;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import android.widget.Toast;
import androidx.appcompat.app.AlertController;
import androidx.appcompat.app.h;
import com.kvenjoy.drawsoft.lib.data.NoteData;
import com.kvenjoy.drawsoft.lib.data.Storage;
import com.kvenjoy.kdraw.BasicFragment;
import com.kvenjoy.kdraw.R;
import com.kvenjoy.kdraw.SmoothScrollView;
import com.kvenjoy.kdraw.Utils;
import com.kvenjoy.kdraw.b0;
import com.kvenjoy.kdraw.data.NoteDataParcel;
import com.kvenjoy.kdraw.data.SelectedFont;
import com.kvenjoy.kdraw.data.Settings;
import com.kvenjoy.kdraw.data.TeachData;
import com.kvenjoy.kdraw.font.h;
import com.kvenjoy.kdraw.g0;
import com.kvenjoy.kdraw.t;
import com.kvenjoy.kdraw.teach.EditTeachFormatFragment;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import p.f;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class EditTeachFormatFragment extends BasicFragment {
    private Button btnDelete;
    private EditText etFontSize;
    private EditText etLines;
    private EditText etPageHeight;
    private EditText etPageWidth;
    private EditText etWordGap;
    private LinearLayout layoutColWidths;
    private final List<ColWidthItem> listColWidths = new ArrayList();
    private NoteData noteData;
    private String noteDataFile;
    private RadioButton rb0;
    private RadioButton rb180;
    private RadioButton rb270;
    private RadioButton rb90;
    private SmoothScrollView scrollView;
    private Spinner spinnerCols;
    private Spinner spinnerPage;
    private Spinner spinnerTemplate;
    private ArrayAdapter<String> templateAdapter;

    private void apply(NoteData noteData) {
        int intValue = Utils.getIntValue(this.etPageWidth);
        int intValue2 = Utils.getIntValue(this.etPageHeight);
        int intValue3 = Utils.getIntValue(this.etLines);
        float floatValue = Utils.getFloatValue(this.etFontSize);
        float floatValue2 = Utils.getFloatValue(this.etWordGap);
        if (intValue <= 0 || intValue2 <= 0 || intValue3 <= 0) {
            Toast.makeText(getContext(), R.string.param_error, 0).show();
            return;
        }
        noteData.setNumCols(Integer.parseInt((String) this.spinnerCols.getSelectedItem()));
        for (int i5 = 0; i5 < noteData.numCols(); i5++) {
            noteData.colWidths[i5] = this.listColWidths.get(i5).getColWidth();
        }
        noteData.height = intValue2;
        noteData.lines = intValue3;
        noteData.fontSize = floatValue;
        noteData.space = floatValue2;
        SelectedFont[] selectedFontArr = Settings.getInst().selectedFonts;
        noteData.fontPath = new String[selectedFontArr.length];
        noteData.fontChance = new int[selectedFontArr.length];
        for (int i6 = 0; i6 < selectedFontArr.length; i6++) {
            SelectedFont selectedFont = selectedFontArr[i6];
            noteData.fontPath[i6] = selectedFont.fileName;
            noteData.fontChance[i6] = selectedFont.level.ordinal();
        }
        noteData.rotation = this.rb90.isChecked() ? 90.0f : this.rb180.isChecked() ? 180.0f : this.rb270.isChecked() ? 270.0f : 0.0f;
        noteData.pageRotateType = this.spinnerPage.getSelectedItemPosition();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clickOk(View view) {
        apply(this.noteData);
        String str = this.noteDataFile;
        if (str != null) {
            TeachData.save(this.noteData, str, Utils.getVersionCode(requireContext()));
            ((TeachData) Storage.getStore(TeachData.class)).selectedFile = this.noteDataFile;
            Storage.flashStore(this.noteData);
        }
        this.homeActivity.setContent(new TeachFragment());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onClickDelete$2(DialogInterface dialogInterface, int i5) {
        String str;
        if (i5 == -1 && (str = this.noteDataFile) != null && TeachData.delete(str)) {
            loadTemplate();
        }
        dialogInterface.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onClickNew$1(EditText editText, DialogInterface dialogInterface, int i5) {
        if (i5 == -1) {
            String string = editText.getText().toString();
            if (TextUtils.isEmpty(string)) {
                Toast.makeText(this.homeActivity, R.string.input_template_name, 0).show();
                return;
            }
            String strC = f.c(string, TeachData.FILE_SUFFIX);
            for (int i6 = 0; i6 < this.templateAdapter.getCount(); i6++) {
                String item = this.templateAdapter.getItem(i6);
                Objects.requireNonNull(item);
                if (item.equals(strC)) {
                    Toast.makeText(this.homeActivity, R.string.error_name_exist, 0).show();
                    return;
                }
            }
            this.noteDataFile = strC;
            apply(this.noteData);
            saveTemplate();
            loadTemplate();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreateView$0() {
        this.scrollView.scrollTo(0, this.scrollView.getChildAt(0).getHeight() - ((this.scrollView.getHeight() - this.scrollView.getPaddingTop()) - this.scrollView.getPaddingBottom()));
        this.scrollView.setSmoothScrollTo(0, 0);
    }

    private void loadTemplate() {
        String selectedFile = ((TeachData) Storage.getStore(TeachData.class)).getSelectedFile(Utils.getVersionCode(requireContext()));
        String[] templates = TeachData.getTemplates();
        ArrayAdapter<String> arrayAdapter = new ArrayAdapter<>(this.homeActivity, android.R.layout.simple_spinner_dropdown_item, templates);
        this.templateAdapter = arrayAdapter;
        this.spinnerTemplate.setAdapter((SpinnerAdapter) arrayAdapter);
        int i5 = 0;
        int i6 = 0;
        while (true) {
            if (i6 >= templates.length) {
                break;
            }
            if (templates[i6].equals(selectedFile)) {
                i5 = i6;
                break;
            }
            i6++;
        }
        this.spinnerTemplate.setSelection(i5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onClickDelete(View view) {
        Utils.showChooseDialog(getContext(), R.string.delete_reconfirm, new com.kvenjoy.kdraw.font.a(this, 2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onSelectedTemplate(NoteData noteData) {
        RadioButton radioButton;
        this.noteData = noteData;
        this.etPageWidth.setText(String.valueOf(noteData.getWidth()));
        this.etPageHeight.setText(String.valueOf(noteData.height));
        this.etLines.setText(String.valueOf(noteData.lines));
        Button button = this.btnDelete;
        String str = this.noteDataFile;
        int i5 = 0;
        button.setEnabled((str == null || str.equals(getString(R.string.default_t))) ? false : true);
        this.etFontSize.setText(String.valueOf(noteData.fontSize));
        this.etWordGap.setText(String.valueOf(noteData.space));
        while (true) {
            if (i5 >= this.spinnerCols.getCount()) {
                break;
            }
            if (Integer.parseInt((String) this.spinnerCols.getItemAtPosition(i5)) == noteData.numCols()) {
                this.spinnerCols.setSelection(i5);
                break;
            }
            i5++;
        }
        float f = noteData.rotation;
        if (f == 90.0f) {
            radioButton = this.rb90;
        } else if (f == 180.0f) {
            radioButton = this.rb180;
        } else if (f == 270.0f) {
            radioButton = this.rb270;
        } else {
            noteData.rotation = 0.0f;
            radioButton = this.rb0;
        }
        radioButton.setChecked(true);
        this.spinnerPage.setSelection(noteData.pageRotateType);
    }

    private void saveTemplate() {
        if (!TeachData.save(this.noteData, this.noteDataFile, Utils.getVersionCode(requireContext()))) {
            Toast.makeText(requireContext(), R.string.save_failed, 0).show();
            return;
        }
        TeachData teachData = (TeachData) Storage.getStore(TeachData.class);
        teachData.selectedFile = this.noteDataFile;
        Storage.flashStore(teachData);
    }

    @Override // com.kvenjoy.kdraw.BasicFragment
    public boolean onBack() {
        this.homeActivity.setContent(new TeachFragment());
        return false;
    }

    @Override // com.kvenjoy.kdraw.BasicFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.edit_format_fragment, viewGroup, false);
        this.etPageWidth = (EditText) viewInflate.findViewById(R.id.etPageWidth);
        this.etPageHeight = (EditText) viewInflate.findViewById(R.id.etPageHeight);
        this.rb0 = (RadioButton) viewInflate.findViewById(R.id.rb0);
        this.rb90 = (RadioButton) viewInflate.findViewById(R.id.rb90);
        this.rb180 = (RadioButton) viewInflate.findViewById(R.id.rb180);
        this.rb270 = (RadioButton) viewInflate.findViewById(R.id.rb270);
        this.spinnerCols = (Spinner) viewInflate.findViewById(R.id.spinnerCols);
        this.layoutColWidths = (LinearLayout) viewInflate.findViewById(R.id.layoutColWidths);
        this.etLines = (EditText) viewInflate.findViewById(R.id.etLines);
        this.btnDelete = (Button) viewInflate.findViewById(R.id.btnAction);
        this.etFontSize = (EditText) viewInflate.findViewById(R.id.etFontSize);
        this.etWordGap = (EditText) viewInflate.findViewById(R.id.etWordGap);
        viewInflate.findViewById(R.id.btnNew).setOnClickListener(new t(10, this));
        this.btnDelete.setOnClickListener(new h(7, this));
        viewInflate.findViewById(R.id.btnOk).setOnClickListener(new b0(9, this));
        this.spinnerPage = (Spinner) viewInflate.findViewById(R.id.spinnerPage);
        Spinner spinner = (Spinner) viewInflate.findViewById(R.id.spinnerTemplate);
        this.spinnerTemplate = spinner;
        spinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() { // from class: com.kvenjoy.kdraw.teach.EditTeachFormatFragment.1
            @Override // android.widget.AdapterView.OnItemSelectedListener
            public void onItemSelected(AdapterView<?> adapterView, View view, int i5, long j5) {
                String str = (String) EditTeachFormatFragment.this.templateAdapter.getItem(i5);
                Objects.requireNonNull(str);
                NoteDataParcel noteDataParcelLoadData = TeachData.loadData(str);
                if (noteDataParcelLoadData != null) {
                    EditTeachFormatFragment.this.noteDataFile = str;
                    EditTeachFormatFragment.this.onSelectedTemplate(noteDataParcelLoadData);
                }
            }

            @Override // android.widget.AdapterView.OnItemSelectedListener
            public void onNothingSelected(AdapterView<?> adapterView) {
                EditTeachFormatFragment.this.noteDataFile = null;
            }
        });
        this.spinnerCols.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() { // from class: com.kvenjoy.kdraw.teach.EditTeachFormatFragment.2
            @Override // android.widget.AdapterView.OnItemSelectedListener
            public void onItemSelected(AdapterView<?> adapterView, View view, int i5, long j5) {
                int i6 = Integer.parseInt((String) EditTeachFormatFragment.this.spinnerCols.getSelectedItem());
                EditTeachFormatFragment.this.noteData.setNumCols(i6);
                EditTeachFormatFragment.this.layoutColWidths.removeAllViews();
                EditTeachFormatFragment.this.listColWidths.clear();
                for (int i7 = 0; i7 < i6; i7++) {
                    EditTeachFormatFragment.this.listColWidths.add(new ColWidthItem(EditTeachFormatFragment.this.getContext(), EditTeachFormatFragment.this.layoutColWidths, i7, EditTeachFormatFragment.this.noteData.colWidths[i7]));
                }
            }

            @Override // android.widget.AdapterView.OnItemSelectedListener
            public void onNothingSelected(AdapterView<?> adapterView) {
            }
        });
        loadTemplate();
        SmoothScrollView smoothScrollView = (SmoothScrollView) viewInflate.findViewById(R.id.scrollView);
        this.scrollView = smoothScrollView;
        final int i5 = 1;
        smoothScrollView.post(new Runnable() { // from class: com.kvenjoy.kdraw.f0
            @Override // java.lang.Runnable
            public final void run() {
                int i6 = i5;
                Object obj = this;
                switch (i6) {
                    case 0:
                        ((SplashActivity) obj).lambda$onCreate$2();
                        break;
                    default:
                        ((EditTeachFormatFragment) obj).lambda$onCreateView$0();
                        break;
                }
            }
        });
        return viewInflate;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onClickNew(View view) {
        EditText editText = new EditText(this.homeActivity);
        g0 g0Var = new g0(2, this, editText);
        h.a aVar = new h.a(this.homeActivity, R.style.AlertDialogStyle);
        aVar.f(R.string.input_template_name);
        AlertController.b bVar = aVar.f201a;
        bVar.f170c = R.drawable.ic_input;
        bVar.f184s = editText;
        aVar.e(R.string.ok, g0Var);
        aVar.c(R.string.cancel, g0Var);
        aVar.a().show();
    }
}
