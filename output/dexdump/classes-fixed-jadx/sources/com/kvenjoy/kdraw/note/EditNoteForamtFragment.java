package com.kvenjoy.kdraw.note;

import android.content.DialogInterface;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import android.widget.Toast;
import androidx.appcompat.app.AlertController;
import androidx.appcompat.app.h;
import com.kvenjoy.drawsoft.lib.data.PageInfo;
import com.kvenjoy.drawsoft.lib.data.Storage;
import com.kvenjoy.kdraw.BasicFragment;
import com.kvenjoy.kdraw.HomeActivity;
import com.kvenjoy.kdraw.R;
import com.kvenjoy.kdraw.SmoothScrollView;
import com.kvenjoy.kdraw.Utils;
import com.kvenjoy.kdraw.b0;
import com.kvenjoy.kdraw.data.NoteDataTemplate;
import com.kvenjoy.kdraw.font.h;
import com.kvenjoy.kdraw.g0;
import com.kvenjoy.kdraw.q;
import com.kvenjoy.kdraw.t;
import java.util.Objects;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class EditNoteForamtFragment extends BasicFragment {
    private Button btnDelete;
    private CheckBox cbMixLines;
    private EditText etBottomGap;
    private EditText etDoubleLineGap;
    private EditText etFontSize;
    private EditText etLeftGap;
    private EditText etLines;
    private EditText etLines2;
    private EditText etPageHeight;
    private EditText etPageWidth;
    private EditText etPages;
    private EditText etPagesGap;
    private EditText etRightGap;
    private EditText etTopGap;
    private EditText etWordGap;
    private NoteDataTemplate noteData;
    private PageInfo pageInfo;
    private RadioButton rb0;
    private RadioButton rb180;
    private RadioButton rb270;
    private RadioButton rb90;
    private RadioButton rbHorizontal;
    private RadioButton rbVerticalL;
    private RadioButton rbVerticalR;
    private SmoothScrollView scrollView;
    private Spinner spinnerPage;
    private Spinner spinnerTemplate;
    private ArrayAdapter<PageInfo> templateAdapter;

    /* JADX WARN: Removed duplicated region for block: B:12:0x0022  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00bd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void apply(PageInfo pageInfo) {
        int i5;
        if (this.rbHorizontal.isChecked()) {
            i5 = 3;
        } else {
            if (this.rbVerticalL.isChecked()) {
                pageInfo.contentDir = 1;
                pageInfo.rotation = !this.rb90.isChecked() ? 90.0f : this.rb180.isChecked() ? 180.0f : this.rb270.isChecked() ? 270.0f : 0.0f;
                pageInfo.pageWidth = Utils.getFloatValue(this.etPageWidth);
                pageInfo.pageHeight = Utils.getFloatValue(this.etPageHeight);
                pageInfo.leftGap = Utils.getFloatValue(this.etLeftGap);
                pageInfo.rightGap = Utils.getFloatValue(this.etRightGap);
                pageInfo.topGap = Utils.getFloatValue(this.etTopGap);
                pageInfo.bottomGap = Utils.getFloatValue(this.etBottomGap);
                pageInfo.lineNum = Utils.getIntValue(this.etLines);
                pageInfo.lineGapOffset = Utils.getIntValue(this.etDoubleLineGap);
                pageInfo.numShowPage = c.a.t(Utils.getIntValue(this.etPages), 1, 10);
                pageInfo.showPageGap = Utils.getIntValue(this.etPagesGap);
                pageInfo.fontSize = Utils.getFloatValue(this.etFontSize);
                pageInfo.space = Utils.getFloatValue(this.etWordGap);
                pageInfo.pageRotateType = this.spinnerPage.getSelectedItemPosition();
                pageInfo.lineNum2 = !this.cbMixLines.isChecked() ? Utils.getIntValue(this.etLines2) : 0;
            }
            i5 = 2;
        }
        pageInfo.contentDir = i5;
        pageInfo.rotation = !this.rb90.isChecked() ? 90.0f : this.rb180.isChecked() ? 180.0f : this.rb270.isChecked() ? 270.0f : 0.0f;
        pageInfo.pageWidth = Utils.getFloatValue(this.etPageWidth);
        pageInfo.pageHeight = Utils.getFloatValue(this.etPageHeight);
        pageInfo.leftGap = Utils.getFloatValue(this.etLeftGap);
        pageInfo.rightGap = Utils.getFloatValue(this.etRightGap);
        pageInfo.topGap = Utils.getFloatValue(this.etTopGap);
        pageInfo.bottomGap = Utils.getFloatValue(this.etBottomGap);
        pageInfo.lineNum = Utils.getIntValue(this.etLines);
        pageInfo.lineGapOffset = Utils.getIntValue(this.etDoubleLineGap);
        pageInfo.numShowPage = c.a.t(Utils.getIntValue(this.etPages), 1, 10);
        pageInfo.showPageGap = Utils.getIntValue(this.etPagesGap);
        pageInfo.fontSize = Utils.getFloatValue(this.etFontSize);
        pageInfo.space = Utils.getFloatValue(this.etWordGap);
        pageInfo.pageRotateType = this.spinnerPage.getSelectedItemPosition();
        pageInfo.lineNum2 = !this.cbMixLines.isChecked() ? Utils.getIntValue(this.etLines2) : 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clickOk(View view) {
        if (Utils.getIntValue(this.etLines) <= 0) {
            Toast.makeText(getContext(), R.string.line_num_invalid, 0).show();
            return;
        }
        apply(this.pageInfo);
        this.noteData.selectedPageInfoIndex = this.spinnerTemplate.getSelectedItemPosition();
        Storage.flashStore(this.noteData);
        this.homeActivity.setContent(NoteFragment.newInstance(null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onClickDelete$2(DialogInterface dialogInterface, int i5) {
        if (i5 == -1) {
            this.noteData.delete(this.pageInfo);
            loadTemplate();
        }
        dialogInterface.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onClickNew$1(EditText editText, DialogInterface dialogInterface, int i5) {
        HomeActivity homeActivity;
        int i6;
        if (i5 == -1) {
            String string = editText.getText().toString();
            if (TextUtils.isEmpty(string)) {
                homeActivity = this.homeActivity;
                i6 = R.string.input_template_name;
            } else {
                PageInfo pageInfo = new PageInfo();
                pageInfo.name = string;
                apply(pageInfo);
                if (((NoteDataTemplate) Storage.getStore(NoteDataTemplate.class)).append(pageInfo)) {
                    loadTemplate();
                    return;
                } else {
                    homeActivity = this.homeActivity;
                    i6 = R.string.error_name_exist;
                }
            }
            Toast.makeText(homeActivity, i6, 0).show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreateView$0() {
        this.scrollView.scrollTo(0, this.scrollView.getChildAt(0).getHeight() - ((this.scrollView.getHeight() - this.scrollView.getPaddingTop()) - this.scrollView.getPaddingBottom()));
        this.scrollView.setSmoothScrollTo(0, 0);
    }

    private void loadTemplate() {
        this.noteData = (NoteDataTemplate) Storage.getStore(NoteDataTemplate.class);
        ArrayAdapter<PageInfo> arrayAdapter = new ArrayAdapter<>(this.homeActivity, android.R.layout.simple_spinner_dropdown_item, this.noteData.getPageInfos());
        this.templateAdapter = arrayAdapter;
        this.spinnerTemplate.setAdapter((SpinnerAdapter) arrayAdapter);
        this.spinnerTemplate.setSelection(this.noteData.selectedPageInfoIndex);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onClickDelete(View view) {
        Utils.showChooseDialog(getContext(), R.string.delete_reconfirm, new com.kvenjoy.kdraw.font.a(this, 1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onMixLinesChanged(CompoundButton compoundButton, boolean z5) {
        this.etLines2.setEnabled(z5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0021  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00e4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onSelectedPageInfo(PageInfo pageInfo) {
        RadioButton radioButton;
        float f;
        RadioButton radioButton2;
        this.pageInfo = pageInfo;
        int i5 = pageInfo.contentDir;
        if (i5 == 1) {
            radioButton = this.rbVerticalL;
        } else {
            if (i5 != 2) {
                if (i5 == 3) {
                    radioButton = this.rbHorizontal;
                }
                f = pageInfo.rotation;
                if (f != 90.0f) {
                    radioButton2 = this.rb90;
                } else if (f == 180.0f) {
                    radioButton2 = this.rb180;
                } else if (f == 270.0f) {
                    radioButton2 = this.rb270;
                } else {
                    pageInfo.rotation = 0.0f;
                    radioButton2 = this.rb0;
                }
                radioButton2.setChecked(true);
                this.etPageWidth.setText(String.valueOf(pageInfo.pageWidth));
                this.etPageHeight.setText(String.valueOf(pageInfo.pageHeight));
                this.etLeftGap.setText(String.valueOf(pageInfo.leftGap));
                this.etRightGap.setText(String.valueOf(pageInfo.rightGap));
                this.etTopGap.setText(String.valueOf(pageInfo.topGap));
                this.etBottomGap.setText(String.valueOf(pageInfo.bottomGap));
                this.etLines.setText(String.valueOf(pageInfo.lineNum));
                this.etDoubleLineGap.setText(String.valueOf(pageInfo.lineGapOffset));
                this.etPages.setText(String.valueOf(pageInfo.numShowPage));
                this.etPagesGap.setText(String.valueOf(pageInfo.showPageGap));
                this.btnDelete.setEnabled(!pageInfo.isDefault);
                this.etFontSize.setText(String.valueOf(pageInfo.fontSize));
                this.etWordGap.setText(String.valueOf(pageInfo.space));
                this.spinnerPage.setSelection(pageInfo.pageRotateType);
                this.etLines2.setText(String.valueOf(pageInfo.lineNum2));
                this.cbMixLines.setChecked(pageInfo.lineNum2 > 0);
            }
            radioButton = this.rbVerticalR;
        }
        radioButton.setChecked(true);
        f = pageInfo.rotation;
        if (f != 90.0f) {
        }
        radioButton2.setChecked(true);
        this.etPageWidth.setText(String.valueOf(pageInfo.pageWidth));
        this.etPageHeight.setText(String.valueOf(pageInfo.pageHeight));
        this.etLeftGap.setText(String.valueOf(pageInfo.leftGap));
        this.etRightGap.setText(String.valueOf(pageInfo.rightGap));
        this.etTopGap.setText(String.valueOf(pageInfo.topGap));
        this.etBottomGap.setText(String.valueOf(pageInfo.bottomGap));
        this.etLines.setText(String.valueOf(pageInfo.lineNum));
        this.etDoubleLineGap.setText(String.valueOf(pageInfo.lineGapOffset));
        this.etPages.setText(String.valueOf(pageInfo.numShowPage));
        this.etPagesGap.setText(String.valueOf(pageInfo.showPageGap));
        this.btnDelete.setEnabled(!pageInfo.isDefault);
        this.etFontSize.setText(String.valueOf(pageInfo.fontSize));
        this.etWordGap.setText(String.valueOf(pageInfo.space));
        this.spinnerPage.setSelection(pageInfo.pageRotateType);
        this.etLines2.setText(String.valueOf(pageInfo.lineNum2));
        this.cbMixLines.setChecked(pageInfo.lineNum2 > 0);
    }

    @Override // com.kvenjoy.kdraw.BasicFragment
    public boolean onBack() {
        this.homeActivity.setContent(new NoteFragment());
        return false;
    }

    @Override // com.kvenjoy.kdraw.BasicFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_edit_note, viewGroup, false);
        this.rbHorizontal = (RadioButton) viewInflate.findViewById(R.id.rbHorizontal);
        this.rbVerticalL = (RadioButton) viewInflate.findViewById(R.id.rbVerticalL);
        this.rbVerticalR = (RadioButton) viewInflate.findViewById(R.id.rbVerticalR);
        this.rb0 = (RadioButton) viewInflate.findViewById(R.id.rb0);
        this.rb90 = (RadioButton) viewInflate.findViewById(R.id.rb90);
        this.rb180 = (RadioButton) viewInflate.findViewById(R.id.rb180);
        this.rb270 = (RadioButton) viewInflate.findViewById(R.id.rb270);
        this.etPageWidth = (EditText) viewInflate.findViewById(R.id.etPageWidth);
        this.etPageHeight = (EditText) viewInflate.findViewById(R.id.etPageHeight);
        this.etLeftGap = (EditText) viewInflate.findViewById(R.id.etLeftGap);
        this.etRightGap = (EditText) viewInflate.findViewById(R.id.etRightGap);
        this.etTopGap = (EditText) viewInflate.findViewById(R.id.etTopGap);
        this.etBottomGap = (EditText) viewInflate.findViewById(R.id.etCol);
        this.etLines = (EditText) viewInflate.findViewById(R.id.etLines);
        this.etDoubleLineGap = (EditText) viewInflate.findViewById(R.id.etDoubleLineGap);
        this.etPages = (EditText) viewInflate.findViewById(R.id.etPages);
        this.etPagesGap = (EditText) viewInflate.findViewById(R.id.etPagesGap);
        this.btnDelete = (Button) viewInflate.findViewById(R.id.btnAction);
        this.etFontSize = (EditText) viewInflate.findViewById(R.id.etFontSize);
        this.etWordGap = (EditText) viewInflate.findViewById(R.id.etWordGap);
        EditText editText = (EditText) viewInflate.findViewById(R.id.etLines2);
        this.etLines2 = editText;
        editText.setEnabled(false);
        CheckBox checkBox = (CheckBox) viewInflate.findViewById(R.id.cbMixLines);
        this.cbMixLines = checkBox;
        checkBox.setOnCheckedChangeListener(new q(2, this));
        viewInflate.findViewById(R.id.btnNew).setOnClickListener(new h(4, this));
        this.btnDelete.setOnClickListener(new b0(6, this));
        viewInflate.findViewById(R.id.btnOk).setOnClickListener(new t(8, this));
        this.spinnerPage = (Spinner) viewInflate.findViewById(R.id.spinnerPage);
        Spinner spinner = (Spinner) viewInflate.findViewById(R.id.spinnerTemplate);
        this.spinnerTemplate = spinner;
        spinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() { // from class: com.kvenjoy.kdraw.note.EditNoteForamtFragment.1
            @Override // android.widget.AdapterView.OnItemSelectedListener
            public void onItemSelected(AdapterView<?> adapterView, View view, int i5, long j5) {
                EditNoteForamtFragment editNoteForamtFragment = EditNoteForamtFragment.this;
                PageInfo pageInfo = (PageInfo) editNoteForamtFragment.templateAdapter.getItem(i5);
                Objects.requireNonNull(pageInfo);
                editNoteForamtFragment.onSelectedPageInfo(pageInfo);
            }

            @Override // android.widget.AdapterView.OnItemSelectedListener
            public void onNothingSelected(AdapterView<?> adapterView) {
            }
        });
        loadTemplate();
        SmoothScrollView smoothScrollView = (SmoothScrollView) viewInflate.findViewById(R.id.scrollView);
        this.scrollView = smoothScrollView;
        smoothScrollView.post(new a(0, this));
        return viewInflate;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onClickNew(View view) {
        EditText editText = new EditText(this.homeActivity);
        g0 g0Var = new g0(1, this, editText);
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
