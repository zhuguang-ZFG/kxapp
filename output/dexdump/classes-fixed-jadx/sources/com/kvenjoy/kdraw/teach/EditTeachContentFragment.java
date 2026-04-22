package com.kvenjoy.kdraw.teach;

import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import com.kvenjoy.drawsoft.lib.data.LineAlign;
import com.kvenjoy.drawsoft.lib.data.Storage;
import com.kvenjoy.drawsoft.lib.data.WordContentFormat;
import com.kvenjoy.kdraw.BasicFragment;
import com.kvenjoy.kdraw.R;
import com.kvenjoy.kdraw.Utils;
import com.kvenjoy.kdraw.b0;
import com.kvenjoy.kdraw.data.NoteDataParcel;
import com.kvenjoy.kdraw.data.TeachData;
import com.kvenjoy.kdraw.font.h;
import com.kvenjoy.kdraw.t;
import com.kvenjoy.kdraw.virtual.GcodePreprocessorUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class EditTeachContentFragment extends BasicFragment {
    private static final String ARG_DATA = "data";
    private CheckBox cbAutoPar;
    private NoteDataParcel data;
    private EditText etIndent;
    private final List<RowItem> itemList = new ArrayList();
    private LinearLayout layoutContent;
    private Spinner spinnerFirstLineAlign;

    private void addRow(String[] strArr) {
        this.itemList.add(new RowItem(getContext(), this.layoutContent, strArr));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clickAdd(View view) {
        String[] strArr = new String[this.data.numCols()];
        Arrays.fill(strArr, GcodePreprocessorUtils.EMPTY);
        addRow(strArr);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clickClear(View view) {
        Iterator<RowItem> it = this.itemList.iterator();
        while (it.hasNext()) {
            it.next().clear();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clickSave(View view) {
        for (WordContentFormat wordContentFormat : this.data.format) {
            wordContentFormat.autoGp = this.cbAutoPar.isChecked();
            wordContentFormat.gpNum = Utils.getIntValue(this.etIndent);
            wordContentFormat.firstLineAlign = (LineAlign) this.spinnerFirstLineAlign.getSelectedItem();
        }
        this.data.data = new String[this.itemList.size()][];
        for (int i5 = 0; i5 < this.itemList.size(); i5++) {
            this.data.data[i5] = this.itemList.get(i5).getData();
        }
        TeachData.save(this.data, ((TeachData) Storage.getStore(TeachData.class)).selectedFile, Utils.getVersionCode(requireContext()));
        this.homeActivity.setContent(new TeachFragment());
    }

    public static EditTeachContentFragment newInstance(NoteDataParcel noteDataParcel) {
        EditTeachContentFragment editTeachContentFragment = new EditTeachContentFragment();
        Bundle bundle = new Bundle();
        bundle.putParcelable(ARG_DATA, noteDataParcel);
        editTeachContentFragment.setArguments(bundle);
        return editTeachContentFragment;
    }

    @Override // com.kvenjoy.kdraw.BasicFragment
    public boolean onBack() {
        this.homeActivity.setContent(new TeachFragment());
        return false;
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        Parcelable parcelable;
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            parcelable = arguments.getParcelable(ARG_DATA);
        } else if (bundle == null) {
            return;
        } else {
            parcelable = bundle.getParcelable(ARG_DATA);
        }
        this.data = (NoteDataParcel) parcelable;
    }

    @Override // com.kvenjoy.kdraw.BasicFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_edit_teach_content, viewGroup, false);
        viewInflate.findViewById(R.id.btnSave).setOnClickListener(new t(9, this));
        viewInflate.findViewById(R.id.btnAdd).setOnClickListener(new h(6, this));
        viewInflate.findViewById(R.id.btnClear).setOnClickListener(new b0(8, this));
        this.cbAutoPar = (CheckBox) viewInflate.findViewById(R.id.cbAutoPar);
        this.etIndent = (EditText) viewInflate.findViewById(R.id.etIndent);
        this.spinnerFirstLineAlign = (Spinner) viewInflate.findViewById(R.id.spinnerFirstLineAlign);
        ArrayAdapter arrayAdapter = new ArrayAdapter(this.homeActivity, android.R.layout.simple_spinner_dropdown_item, LineAlign.valuesCustom());
        this.spinnerFirstLineAlign.setAdapter((SpinnerAdapter) arrayAdapter);
        this.layoutContent = (LinearLayout) viewInflate.findViewById(R.id.layoutContent);
        for (String[] strArr : this.data.data) {
            addRow(strArr);
        }
        this.cbAutoPar.setChecked(this.data.format[0].autoGp);
        this.etIndent.setText(String.valueOf(this.data.format[0].gpNum));
        int i5 = 0;
        while (true) {
            if (i5 >= arrayAdapter.getCount()) {
                break;
            }
            if (arrayAdapter.getItem(i5) == this.data.format[0].firstLineAlign) {
                this.spinnerFirstLineAlign.setSelection(i5);
                break;
            }
            i5++;
        }
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putParcelable(ARG_DATA, this.data);
    }
}
