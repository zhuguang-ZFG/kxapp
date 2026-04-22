package com.kvenjoy.kdraw.grid;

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
import com.kvenjoy.kdraw.data.GridTemplate;
import com.kvenjoy.kdraw.t;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class EditGridContentFragment extends BasicFragment {
    private static final String ARG_CONTENT = "content";
    private CheckBox cbAutoPar;
    private String content;
    private GridTemplate data;
    private EditText etIndent;
    private EditText etWord;
    private Spinner spinnerFirstLineAlign;

    /* JADX INFO: Access modifiers changed from: private */
    public void clickSave(View view) {
        WordContentFormat wordContentFormat = this.data.contentFormat;
        wordContentFormat.autoGp = this.cbAutoPar.isChecked();
        wordContentFormat.gpNum = Utils.getIntValue(this.etIndent);
        wordContentFormat.firstLineAlign = (LineAlign) this.spinnerFirstLineAlign.getSelectedItem();
        this.homeActivity.setContent(GridFragment.newInstance(this.etWord.getText().toString()));
    }

    public static EditGridContentFragment newInstance(String str) {
        EditGridContentFragment editGridContentFragment = new EditGridContentFragment();
        Bundle bundle = new Bundle();
        bundle.putString(ARG_CONTENT, str);
        editGridContentFragment.setArguments(bundle);
        return editGridContentFragment;
    }

    @Override // com.kvenjoy.kdraw.BasicFragment
    public boolean onBack() {
        this.homeActivity.setContent(GridFragment.newInstance(this.content));
        return false;
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (getArguments() != null) {
            this.content = getArguments().getString(ARG_CONTENT);
        }
    }

    @Override // com.kvenjoy.kdraw.BasicFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int i5 = 0;
        View viewInflate = layoutInflater.inflate(R.layout.fragment_edit_word, viewGroup, false);
        this.etWord = (EditText) viewInflate.findViewById(R.id.etWord);
        viewInflate.findViewById(R.id.btnSave).setOnClickListener(new t(5, this));
        this.cbAutoPar = (CheckBox) viewInflate.findViewById(R.id.cbAutoPar);
        this.etIndent = (EditText) viewInflate.findViewById(R.id.etIndent);
        this.spinnerFirstLineAlign = (Spinner) viewInflate.findViewById(R.id.spinnerFirstLineAlign);
        ArrayAdapter arrayAdapter = new ArrayAdapter(this.homeActivity, android.R.layout.simple_spinner_dropdown_item, LineAlign.valuesCustom());
        this.spinnerFirstLineAlign.setAdapter((SpinnerAdapter) arrayAdapter);
        GridTemplate gridTemplate = (GridTemplate) Storage.getStore(GridTemplate.class);
        this.data = gridTemplate;
        WordContentFormat wordContentFormat = gridTemplate.contentFormat;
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
        this.etWord.setText(this.content);
        return viewInflate;
    }
}
