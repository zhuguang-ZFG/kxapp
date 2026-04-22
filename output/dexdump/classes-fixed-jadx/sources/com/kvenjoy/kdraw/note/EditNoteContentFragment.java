package com.kvenjoy.kdraw.note;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import com.kvenjoy.drawsoft.lib.data.LineAlign;
import com.kvenjoy.drawsoft.lib.data.Storage;
import com.kvenjoy.drawsoft.lib.data.WordContentFormat;
import com.kvenjoy.kdraw.BasicFragment;
import com.kvenjoy.kdraw.R;
import com.kvenjoy.kdraw.Utils;
import com.kvenjoy.kdraw.b0;
import com.kvenjoy.kdraw.data.NoteDataTemplate;
import com.kvenjoy.kdraw.t;
import com.kvenjoy.kdraw.virtual.GcodePreprocessorUtils;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class EditNoteContentFragment extends BasicFragment {
    public static final String KEY_WORD = "word";
    private CheckBox cbAutoPar;
    private EditText etIndent;
    private EditText etWord;
    private Spinner spinnerFirstLineAlign;
    private StringBuffer word;

    /* JADX INFO: Access modifiers changed from: private */
    public void clickClear(View view) {
        this.etWord.setText(GcodePreprocessorUtils.EMPTY);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clickSave(View view) {
        WordContentFormat wordContentFormat = ((NoteDataTemplate) Storage.getStore(NoteDataTemplate.class)).contentFormat;
        wordContentFormat.autoGp = this.cbAutoPar.isChecked();
        wordContentFormat.gpNum = Utils.getIntValue(this.etIndent);
        wordContentFormat.firstLineAlign = (LineAlign) this.spinnerFirstLineAlign.getSelectedItem();
        this.homeActivity.setContent(NoteFragment.newInstance(this.etWord.getText().toString()));
    }

    public static EditNoteContentFragment newInstance(String str) {
        Bundle bundle = new Bundle();
        bundle.putString(KEY_WORD, str);
        EditNoteContentFragment editNoteContentFragment = new EditNoteContentFragment();
        editNoteContentFragment.setArguments(bundle);
        return editNoteContentFragment;
    }

    @Override // com.kvenjoy.kdraw.BasicFragment
    public boolean onBack() {
        this.homeActivity.setContent(NoteFragment.newInstance(this.word.toString()));
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001a  */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0022  */
    @Override // androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onCreate(Bundle bundle) {
        String string;
        super.onCreate(bundle);
        if (getArguments() == null) {
            if (bundle == null) {
                string = null;
            }
            if (string == null) {
                this.word = new StringBuffer(string);
                return;
            } else {
                this.word = new StringBuffer();
                return;
            }
        }
        bundle = getArguments();
        string = bundle.getString(KEY_WORD);
        if (string == null) {
        }
    }

    @Override // com.kvenjoy.kdraw.BasicFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int i5 = 0;
        View viewInflate = layoutInflater.inflate(R.layout.fragment_edit_word, viewGroup, false);
        this.etWord = (EditText) viewInflate.findViewById(R.id.etWord);
        viewInflate.findViewById(R.id.btnSave).setOnClickListener(new b0(5, this));
        viewInflate.findViewById(R.id.btnClear).setOnClickListener(new t(7, this));
        this.cbAutoPar = (CheckBox) viewInflate.findViewById(R.id.cbAutoPar);
        this.etIndent = (EditText) viewInflate.findViewById(R.id.etIndent);
        this.spinnerFirstLineAlign = (Spinner) viewInflate.findViewById(R.id.spinnerFirstLineAlign);
        ArrayAdapter arrayAdapter = new ArrayAdapter(this.homeActivity, android.R.layout.simple_spinner_dropdown_item, LineAlign.valuesCustom());
        this.spinnerFirstLineAlign.setAdapter((SpinnerAdapter) arrayAdapter);
        WordContentFormat wordContentFormat = ((NoteDataTemplate) Storage.getStore(NoteDataTemplate.class)).contentFormat;
        this.cbAutoPar.setChecked(wordContentFormat.autoGp);
        this.etIndent.setText(String.valueOf(wordContentFormat.gpNum));
        while (true) {
            if (i5 >= arrayAdapter.getCount()) {
                break;
            }
            if (arrayAdapter.getItem(i5) == wordContentFormat.firstLineAlign) {
                this.spinnerFirstLineAlign.setSelection(i5);
                break;
            }
            i5++;
        }
        StringBuffer stringBuffer = this.word;
        if (stringBuffer != null) {
            this.etWord.setText(stringBuffer);
        }
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        bundle.putString(KEY_WORD, this.word.toString());
    }
}
