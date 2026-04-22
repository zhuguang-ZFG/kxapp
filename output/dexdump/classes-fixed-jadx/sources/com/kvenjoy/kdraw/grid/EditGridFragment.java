package com.kvenjoy.kdraw.grid;

import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.AdapterView;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.Toast;
import com.kvenjoy.kdraw.BasicFragment;
import com.kvenjoy.kdraw.R;
import com.kvenjoy.kdraw.virtual.GcodePreprocessorUtils;
import java.lang.reflect.Array;
import java.util.Arrays;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class EditGridFragment extends BasicFragment {
    private static final String ARG_COLS = "cols";
    private static final String ARG_CONTENT = "content";
    private static final String ARG_ROWS = "rows";
    private int cols;
    private String[][] content;
    private EditText etContent;
    private GridAdapter gridAdapter;
    private int rows;

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreateView$0(AdapterView adapterView, View view, int i5, long j5) {
        this.gridAdapter.setSelectedIndex(i5);
        view.setSelected(true);
        this.etContent.setText((String) this.gridAdapter.getItem(i5));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreateView$1(View view) {
        String string = this.etContent.getText().toString();
        int selectedIndex = this.gridAdapter.getSelectedIndex();
        if (selectedIndex == -1) {
            Toast.makeText(this.homeActivity, R.string.select_item_first, 0).show();
            return;
        }
        this.gridAdapter.setText(selectedIndex, string.trim());
        this.etContent.clearFocus();
        ((InputMethodManager) this.homeActivity.getSystemService("input_method")).hideSoftInputFromWindow(this.etContent.getWindowToken(), 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreateView$2(View view) {
        for (int i5 = 0; i5 < this.gridAdapter.getCount(); i5++) {
            int i6 = this.cols;
            this.content[i5 / i6][i5 % i6] = (String) this.gridAdapter.getItem(i5);
        }
        this.homeActivity.setContent(GridFragment.newInstance(this.content));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreateView$3(View view) {
        int selectedIndex = this.gridAdapter.getSelectedIndex();
        if (selectedIndex == -1) {
            Toast.makeText(this.homeActivity, R.string.select_item_first, 0).show();
            return;
        }
        String str = (String) this.gridAdapter.getItem(selectedIndex);
        int i5 = selectedIndex % this.cols;
        for (int i6 = 0; i6 < this.rows; i6++) {
            this.gridAdapter.setText((this.cols * i6) + i5, str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreateView$4(View view) {
        int selectedIndex = this.gridAdapter.getSelectedIndex();
        int i5 = 0;
        if (selectedIndex == -1) {
            Toast.makeText(this.homeActivity, R.string.select_item_first, 0).show();
            return;
        }
        String str = (String) this.gridAdapter.getItem(selectedIndex);
        int i6 = selectedIndex / this.cols;
        while (true) {
            int i7 = this.cols;
            if (i5 >= i7) {
                return;
            }
            this.gridAdapter.setText((i7 * i6) + i5, str);
            i5++;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreateView$5(View view) {
        for (int i5 = 0; i5 < this.gridAdapter.getCount(); i5++) {
            this.gridAdapter.setText(i5, GcodePreprocessorUtils.EMPTY);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreateView$6(View view) {
        int selectedIndex = this.gridAdapter.getSelectedIndex();
        if (selectedIndex == -1) {
            Toast.makeText(this.homeActivity, R.string.select_item_first, 0).show();
            return;
        }
        String str = (String) this.gridAdapter.getItem(selectedIndex);
        for (int i5 = 0; i5 < this.gridAdapter.getCount(); i5++) {
            this.gridAdapter.setText(i5, str);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static EditGridFragment newInstance(String[][] strArr, int i5, int i6) {
        EditGridFragment editGridFragment = new EditGridFragment();
        Bundle bundle = new Bundle();
        bundle.putSerializable(ARG_CONTENT, strArr);
        bundle.putInt(ARG_COLS, i5);
        bundle.putInt(ARG_ROWS, i6);
        editGridFragment.setArguments(bundle);
        return editGridFragment;
    }

    @Override // com.kvenjoy.kdraw.BasicFragment
    public boolean onBack() {
        this.homeActivity.setContent(new GridFragment());
        return false;
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (getArguments() != null) {
            this.content = (String[][]) getArguments().getSerializable(ARG_CONTENT);
            this.cols = getArguments().getInt(ARG_COLS);
            this.rows = getArguments().getInt(ARG_ROWS);
        }
    }

    @Override // com.kvenjoy.kdraw.BasicFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        final int i5 = 0;
        View viewInflate = layoutInflater.inflate(R.layout.fragment_edit_grid, viewGroup, false);
        android.widget.GridView gridView = (android.widget.GridView) viewInflate.findViewById(R.id.gridView);
        this.etContent = (EditText) viewInflate.findViewById(R.id.etContent);
        gridView.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: com.kvenjoy.kdraw.grid.a
            @Override // android.widget.AdapterView.OnItemClickListener
            public final void onItemClick(AdapterView adapterView, View view, int i6, long j5) {
                this.f2676a.lambda$onCreateView$0(adapterView, view, i6, j5);
            }
        });
        gridView.setNumColumns(this.cols);
        final int i6 = 1;
        if (this.content == null) {
            this.content = (String[][]) Array.newInstance((Class<?>) String.class, this.rows, this.cols);
            for (int i7 = 0; i7 < this.rows; i7++) {
                Arrays.fill(this.content[i7], GcodePreprocessorUtils.EMPTY);
            }
        }
        GridAdapter gridAdapter = new GridAdapter(getHomeActivity(), this.content, this.cols, this.rows);
        this.gridAdapter = gridAdapter;
        gridView.setAdapter((ListAdapter) gridAdapter);
        DisplayMetrics displayMetrics = new DisplayMetrics();
        this.homeActivity.getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        int i8 = (int) (displayMetrics.density * 100.0f);
        gridView.setLayoutParams(new LinearLayout.LayoutParams((i8 + 10) * this.cols, -2));
        gridView.setColumnWidth(i8);
        gridView.setHorizontalSpacing(10);
        gridView.setVerticalSpacing(10);
        gridView.setStretchMode(0);
        viewInflate.findViewById(R.id.btnOk).setOnClickListener(new View.OnClickListener(this) { // from class: com.kvenjoy.kdraw.grid.b

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ EditGridFragment f2678c;

            {
                this.f2678c = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i9 = i5;
                EditGridFragment editGridFragment = this.f2678c;
                switch (i9) {
                    case 0:
                        editGridFragment.lambda$onCreateView$1(view);
                        break;
                    default:
                        editGridFragment.lambda$onCreateView$4(view);
                        break;
                }
            }
        });
        viewInflate.findViewById(R.id.btnBack).setOnClickListener(new View.OnClickListener(this) { // from class: com.kvenjoy.kdraw.grid.c

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ EditGridFragment f2680c;

            {
                this.f2680c = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i9 = i5;
                EditGridFragment editGridFragment = this.f2680c;
                switch (i9) {
                    case 0:
                        editGridFragment.lambda$onCreateView$2(view);
                        break;
                    default:
                        editGridFragment.lambda$onCreateView$5(view);
                        break;
                }
            }
        });
        viewInflate.findViewById(R.id.btnFillCol).setOnClickListener(new View.OnClickListener(this) { // from class: com.kvenjoy.kdraw.grid.d

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ EditGridFragment f2682c;

            {
                this.f2682c = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i9 = i5;
                EditGridFragment editGridFragment = this.f2682c;
                switch (i9) {
                    case 0:
                        editGridFragment.lambda$onCreateView$3(view);
                        break;
                    default:
                        editGridFragment.lambda$onCreateView$6(view);
                        break;
                }
            }
        });
        viewInflate.findViewById(R.id.btnFillRow).setOnClickListener(new View.OnClickListener(this) { // from class: com.kvenjoy.kdraw.grid.b

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ EditGridFragment f2678c;

            {
                this.f2678c = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i9 = i6;
                EditGridFragment editGridFragment = this.f2678c;
                switch (i9) {
                    case 0:
                        editGridFragment.lambda$onCreateView$1(view);
                        break;
                    default:
                        editGridFragment.lambda$onCreateView$4(view);
                        break;
                }
            }
        });
        viewInflate.findViewById(R.id.btnClear).setOnClickListener(new View.OnClickListener(this) { // from class: com.kvenjoy.kdraw.grid.c

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ EditGridFragment f2680c;

            {
                this.f2680c = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i9 = i6;
                EditGridFragment editGridFragment = this.f2680c;
                switch (i9) {
                    case 0:
                        editGridFragment.lambda$onCreateView$2(view);
                        break;
                    default:
                        editGridFragment.lambda$onCreateView$5(view);
                        break;
                }
            }
        });
        viewInflate.findViewById(R.id.btnFillAll).setOnClickListener(new View.OnClickListener(this) { // from class: com.kvenjoy.kdraw.grid.d

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ EditGridFragment f2682c;

            {
                this.f2682c = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i9 = i6;
                EditGridFragment editGridFragment = this.f2682c;
                switch (i9) {
                    case 0:
                        editGridFragment.lambda$onCreateView$3(view);
                        break;
                    default:
                        editGridFragment.lambda$onCreateView$6(view);
                        break;
                }
            }
        });
        return viewInflate;
    }
}
