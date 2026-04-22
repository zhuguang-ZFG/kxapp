package com.kvenjoy.kdraw.grid;

import android.content.DialogInterface;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import android.widget.Toast;
import androidx.appcompat.app.AlertController;
import androidx.appcompat.app.h;
import com.kvenjoy.drawsoft.lib.data.GridData;
import com.kvenjoy.drawsoft.lib.data.PageInfo;
import com.kvenjoy.drawsoft.lib.data.Storage;
import com.kvenjoy.kdraw.BasicFragment;
import com.kvenjoy.kdraw.R;
import com.kvenjoy.kdraw.SmoothScrollView;
import com.kvenjoy.kdraw.Utils;
import com.kvenjoy.kdraw.b0;
import com.kvenjoy.kdraw.data.GridTemplate;
import com.kvenjoy.kdraw.h;
import com.kvenjoy.kdraw.t;
import com.kvenjoy.kdraw.v;
import java.util.Objects;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class EditGridFormatFragment extends BasicFragment {
    private Button btnDelete;
    private EditText etCol;
    private EditText etColGap;
    private EditText etFontSize;
    private EditText etLeftGap;
    private EditText etPageHeight;
    private EditText etPageWidth;
    private EditText etRow;
    private EditText etRowGap;
    private EditText etTopGap;
    private EditText etWordGap;
    private RadioButton rb0;
    private RadioButton rb180;
    private RadioButton rb270;
    private RadioButton rb90;
    private RadioButton rbGrid;
    private RadioButton rbWrite;
    private SmoothScrollView scrollView;
    private GridData selectedGridData;
    private Spinner spinnerPage;
    private Spinner spinnerTemplate;
    private ArrayAdapter<String> templateAdapter;

    private void apply(GridData gridData) {
        gridData.contentWidth = Utils.getFloatValue(this.etPageWidth);
        gridData.contentHeight = Utils.getFloatValue(this.etPageHeight);
        gridData.leftGap = Utils.getFloatValue(this.etLeftGap);
        gridData.topGap = Utils.getFloatValue(this.etTopGap);
        gridData.cols = Utils.getIntValue(this.etCol);
        gridData.rows = Utils.getIntValue(this.etRow);
        gridData.colsGap = Utils.getFloatValue(this.etColGap);
        gridData.rowsGap = Utils.getFloatValue(this.etRowGap);
        gridData.type = !this.rbWrite.isChecked() ? 1 : 0;
        gridData.pageInfo.fontSize = Utils.getFloatValue(this.etFontSize);
        gridData.pageInfo.space = Utils.getFloatValue(this.etWordGap);
        PageInfo pageInfo = gridData.pageInfo;
        pageInfo.rotation = this.rb90.isChecked() ? 90.0f : this.rb180.isChecked() ? 180.0f : this.rb270.isChecked() ? 270.0f : 0.0f;
        pageInfo.pageRotateType = this.spinnerPage.getSelectedItemPosition();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onClickDelete$3(DialogInterface dialogInterface, int i5) {
        if (i5 == -1 && this.selectedGridData != null) {
            if (GridTemplate.delete(this.selectedGridData.name + GridTemplate.FILE_SUFFIX)) {
                loadTemplate();
            }
        }
        dialogInterface.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onClickNew$2(EditText editText, DialogInterface dialogInterface, int i5) {
        if (i5 == -1) {
            String string = editText.getText().toString();
            if (TextUtils.isEmpty(string)) {
                Toast.makeText(this.homeActivity, R.string.input_template_name, 0).show();
                return;
            }
            String strC = p.f.c(string, GridTemplate.FILE_SUFFIX);
            for (int i6 = 0; i6 < this.templateAdapter.getCount(); i6++) {
                String item = this.templateAdapter.getItem(i6);
                Objects.requireNonNull(item);
                if (item.equals(strC)) {
                    Toast.makeText(this.homeActivity, R.string.error_name_exist, 0).show();
                    return;
                }
            }
            GridData gridData = new GridData();
            gridData.pageInfo = new PageInfo();
            gridData.name = string;
            apply(gridData);
            saveTemplate();
            loadTemplate();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreateView$0(CompoundButton compoundButton, boolean z5) {
        this.etWordGap.setEnabled(z5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreateView$1() {
        this.scrollView.scrollTo(0, this.scrollView.getChildAt(0).getHeight() - ((this.scrollView.getHeight() - this.scrollView.getPaddingTop()) - this.scrollView.getPaddingBottom()));
        this.scrollView.setSmoothScrollTo(0, 0);
    }

    private void loadTemplate() {
        String selectedFile = ((GridTemplate) Storage.getStore(GridTemplate.class)).getSelectedFile();
        String[] templates = GridTemplate.getTemplates();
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
        Utils.showChooseDialog(getContext(), R.string.delete_reconfirm, new h(2, this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onSelectedTemplate(GridData gridData) {
        RadioButton radioButton;
        this.selectedGridData = gridData;
        this.etPageWidth.setText(String.valueOf(gridData.contentWidth));
        this.etPageHeight.setText(String.valueOf(gridData.contentHeight));
        this.etLeftGap.setText(String.valueOf(gridData.leftGap));
        this.etTopGap.setText(String.valueOf(gridData.topGap));
        this.etCol.setText(String.valueOf(gridData.cols));
        this.etRow.setText(String.valueOf(gridData.rows));
        this.etColGap.setText(String.valueOf(gridData.colsGap));
        this.etRowGap.setText(String.valueOf(gridData.rowsGap));
        this.btnDelete.setEnabled(!gridData.isDefault);
        (gridData.type == 0 ? this.rbWrite : this.rbGrid).setChecked(true);
        this.etFontSize.setText(String.valueOf(gridData.pageInfo.fontSize));
        this.etWordGap.setText(String.valueOf(gridData.pageInfo.space));
        PageInfo pageInfo = gridData.pageInfo;
        float f = pageInfo.rotation;
        if (f == 90.0f) {
            radioButton = this.rb90;
        } else if (f == 180.0f) {
            radioButton = this.rb180;
        } else if (f == 270.0f) {
            radioButton = this.rb270;
        } else {
            pageInfo.rotation = 0.0f;
            radioButton = this.rb0;
        }
        radioButton.setChecked(true);
        this.spinnerPage.setSelection(pageInfo.pageRotateType);
    }

    @Override // com.kvenjoy.kdraw.BasicFragment
    public boolean onBack() {
        this.homeActivity.setContent(new GridFragment());
        return false;
    }

    @Override // com.kvenjoy.kdraw.BasicFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_edit_grid_format, viewGroup, false);
        this.rb0 = (RadioButton) viewInflate.findViewById(R.id.rb0);
        this.rb90 = (RadioButton) viewInflate.findViewById(R.id.rb90);
        this.rb180 = (RadioButton) viewInflate.findViewById(R.id.rb180);
        this.rb270 = (RadioButton) viewInflate.findViewById(R.id.rb270);
        this.spinnerPage = (Spinner) viewInflate.findViewById(R.id.spinnerPage);
        this.etPageWidth = (EditText) viewInflate.findViewById(R.id.etPageWidth);
        this.etPageHeight = (EditText) viewInflate.findViewById(R.id.etPageHeight);
        this.etLeftGap = (EditText) viewInflate.findViewById(R.id.etLeftGap);
        this.etTopGap = (EditText) viewInflate.findViewById(R.id.etTopGap);
        this.etCol = (EditText) viewInflate.findViewById(R.id.etCol);
        this.etRow = (EditText) viewInflate.findViewById(R.id.etRow);
        this.etColGap = (EditText) viewInflate.findViewById(R.id.etColGap);
        this.etRowGap = (EditText) viewInflate.findViewById(R.id.etRowGap);
        this.rbWrite = (RadioButton) viewInflate.findViewById(R.id.rbWrite);
        this.rbGrid = (RadioButton) viewInflate.findViewById(R.id.rbGrid);
        this.btnDelete = (Button) viewInflate.findViewById(R.id.btnAction);
        this.etFontSize = (EditText) viewInflate.findViewById(R.id.etFontSize);
        this.etWordGap = (EditText) viewInflate.findViewById(R.id.etWordGap);
        viewInflate.findViewById(R.id.btnNew).setOnClickListener(new com.kvenjoy.kdraw.font.h(2, this));
        this.btnDelete.setOnClickListener(new b0(4, this));
        viewInflate.findViewById(R.id.btnOk).setOnClickListener(new t(6, this));
        Spinner spinner = (Spinner) viewInflate.findViewById(R.id.spinnerTemplate);
        this.spinnerTemplate = spinner;
        spinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() { // from class: com.kvenjoy.kdraw.grid.EditGridFormatFragment.1
            @Override // android.widget.AdapterView.OnItemSelectedListener
            public void onItemSelected(AdapterView<?> adapterView, View view, int i5, long j5) {
                String str = (String) EditGridFormatFragment.this.templateAdapter.getItem(i5);
                Objects.requireNonNull(str);
                GridData gridDataLoadData = GridTemplate.loadData(str);
                if (gridDataLoadData != null) {
                    EditGridFormatFragment.this.onSelectedTemplate(gridDataLoadData);
                }
            }

            @Override // android.widget.AdapterView.OnItemSelectedListener
            public void onNothingSelected(AdapterView<?> adapterView) {
            }
        });
        int i5 = 1;
        this.rbWrite.setOnCheckedChangeListener(new com.kvenjoy.kdraw.font.e(this, i5));
        loadTemplate();
        SmoothScrollView smoothScrollView = (SmoothScrollView) viewInflate.findViewById(R.id.scrollView);
        this.scrollView = smoothScrollView;
        smoothScrollView.post(new v(i5, this));
        return viewInflate;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clickOk(View view) {
        apply(this.selectedGridData);
        GridData gridData = this.selectedGridData;
        if (gridData != null) {
            GridTemplate.save(gridData);
            GridTemplate gridTemplate = (GridTemplate) Storage.getStore(GridTemplate.class);
            gridTemplate.selectedFile = androidx.activity.b.m(new StringBuilder(), this.selectedGridData.name, GridTemplate.FILE_SUFFIX);
            Storage.flashStore(gridTemplate);
        }
        this.homeActivity.setContent(new GridFragment());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onClickNew(View view) {
        EditText editText = new EditText(this.homeActivity);
        com.kvenjoy.kdraw.editor.f fVar = new com.kvenjoy.kdraw.editor.f(2, this, editText);
        h.a aVar = new h.a(this.homeActivity, R.style.AlertDialogStyle);
        aVar.f(R.string.input_template_name);
        AlertController.b bVar = aVar.f201a;
        bVar.f170c = R.drawable.ic_input;
        bVar.f184s = editText;
        aVar.e(R.string.ok, fVar);
        aVar.c(R.string.cancel, fVar);
        aVar.a().show();
    }

    private void saveTemplate() {
        if (!(GridTemplate.save(this.selectedGridData) != null)) {
            Toast.makeText(requireContext(), R.string.save_failed, 0).show();
            return;
        }
        GridTemplate gridTemplate = (GridTemplate) Storage.getStore(GridTemplate.class);
        gridTemplate.selectedFile = androidx.activity.b.m(new StringBuilder(), this.selectedGridData.name, GridTemplate.FILE_SUFFIX);
        Storage.flashStore(gridTemplate);
    }
}
