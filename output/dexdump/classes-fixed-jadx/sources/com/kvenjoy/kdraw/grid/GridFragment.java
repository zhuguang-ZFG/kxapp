package com.kvenjoy.kdraw.grid;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.kvenjoy.drawsoft.lib.data.GridData;
import com.kvenjoy.drawsoft.lib.data.Storage;
import com.kvenjoy.kdraw.BasicFragment;
import com.kvenjoy.kdraw.BasicRenderView;
import com.kvenjoy.kdraw.HomeActivity;
import com.kvenjoy.kdraw.LoseCharsDialog;
import com.kvenjoy.kdraw.LoseCharsHandler;
import com.kvenjoy.kdraw.R;
import com.kvenjoy.kdraw.ToolsFragment;
import com.kvenjoy.kdraw.data.GridTemplate;
import com.kvenjoy.kdraw.data.Settings;
import com.kvenjoy.kdraw.virtual.GcodePreprocessorUtils;
import java.lang.reflect.Array;
import java.text.MessageFormat;
import java.util.Arrays;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class GridFragment extends BasicFragment {
    private static final String ARG_PARAM_CONTENT = "content";
    private static final String ARG_PARAM_CONTENT_GRID = "content grid";
    private static String content;
    private static String[][] contentGrid;
    private BottomSheetBehavior<View> bottomSheetBehavior;
    private Button btnEdit;
    private Button btnEditWord;
    private Button btnNextPage;
    private Button btnPrePage;
    private Button btnWrite;
    private FloatingActionButton floatingBtnEdit;
    private GridData gridData;
    private GridView gridView;
    private View layoutPage;
    private boolean noFontSelected;
    private TextView tvPage;

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$clickButton$0(HomeActivity homeActivity) {
        if (homeActivity.getMachine().isOfflinePrint() || homeActivity.getSender().isStreaming()) {
            Toast.makeText(getContext(), R.string.running, 0).show();
        } else {
            this.bottomSheetBehavior.C(5);
            createPaths(this.gridView);
        }
    }

    public static GridFragment newInstance(String str) {
        GridFragment gridFragment = new GridFragment();
        Bundle bundle = new Bundle();
        bundle.putString(ARG_PARAM_CONTENT, str);
        gridFragment.setArguments(bundle);
        return gridFragment;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static GridFragment newInstance(String[][] strArr) {
        GridFragment gridFragment = new GridFragment();
        Bundle bundle = new Bundle();
        bundle.putSerializable(ARG_PARAM_CONTENT_GRID, strArr);
        gridFragment.setArguments(bundle);
        return gridFragment;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updatePageUI() {
        int curPage = this.gridView.getCurPage();
        int i5 = this.gridView.totalPages();
        this.btnPrePage.setEnabled(curPage > 0);
        this.btnNextPage.setEnabled(curPage < i5 + (-1));
        if (i5 > 0) {
            this.tvPage.setText(MessageFormat.format("{0} / {1}", Integer.valueOf(curPage + 1), Integer.valueOf(i5)));
        } else {
            this.tvPage.setText(GcodePreprocessorUtils.EMPTY);
        }
    }

    @Override // com.kvenjoy.kdraw.BasicFragment
    public boolean onBack() {
        this.homeActivity.setContent(new ToolsFragment());
        return false;
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (getArguments() != null) {
            if (getArguments().containsKey(ARG_PARAM_CONTENT)) {
                content = getArguments().getString(ARG_PARAM_CONTENT);
            } else if (getArguments().containsKey(ARG_PARAM_CONTENT_GRID)) {
                contentGrid = (String[][]) getArguments().getSerializable(ARG_PARAM_CONTENT_GRID);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clickButton(View view) {
        GridView gridView;
        int curPage;
        HomeActivity homeActivity;
        BasicFragment basicFragmentNewInstance;
        if (view == this.floatingBtnEdit) {
            BottomSheetBehavior<View> bottomSheetBehavior = this.bottomSheetBehavior;
            if (bottomSheetBehavior.F == 4) {
                bottomSheetBehavior.C(5);
                return;
            } else {
                bottomSheetBehavior.C(4);
                return;
            }
        }
        if (view == this.btnEdit) {
            homeActivity = this.homeActivity;
            basicFragmentNewInstance = new EditGridFormatFragment();
        } else {
            if (view != this.btnEditWord) {
                if (view == this.btnPrePage) {
                    gridView = this.gridView;
                    curPage = gridView.getCurPage() - 1;
                } else {
                    if (view != this.btnNextPage) {
                        if (view == this.btnWrite) {
                            this.homeActivity.requireMachine(new HomeActivity.WaitConnectedListener() { // from class: com.kvenjoy.kdraw.grid.e
                                @Override // com.kvenjoy.kdraw.HomeActivity.WaitConnectedListener
                                public final void onConnected(HomeActivity homeActivity2) {
                                    this.f2683a.lambda$clickButton$0(homeActivity2);
                                }
                            });
                            return;
                        }
                        return;
                    }
                    gridView = this.gridView;
                    curPage = gridView.getCurPage() + 1;
                }
                gridView.setPage(curPage);
                updatePageUI();
                return;
            }
            GridData gridData = this.gridData;
            if (gridData.type != 0) {
                this.homeActivity.setContent(EditGridFragment.newInstance(contentGrid, gridData.cols, gridData.rows));
                return;
            } else {
                homeActivity = this.homeActivity;
                basicFragmentNewInstance = EditGridContentFragment.newInstance(content);
            }
        }
        homeActivity.setContent(basicFragmentNewInstance);
    }

    @Override // com.kvenjoy.kdraw.BasicFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        final int i5 = 0;
        View viewInflate = layoutInflater.inflate(R.layout.fragment_grid, viewGroup, false);
        this.gridView = (GridView) viewInflate.findViewById(R.id.gridView);
        BottomSheetBehavior<View> bottomSheetBehaviorX = BottomSheetBehavior.x(viewInflate.findViewById(R.id.design_bottom_sheet1));
        this.bottomSheetBehavior = bottomSheetBehaviorX;
        bottomSheetBehaviorX.C(5);
        FloatingActionButton floatingActionButton = (FloatingActionButton) viewInflate.findViewById(R.id.floatingBtnEdit);
        this.floatingBtnEdit = floatingActionButton;
        floatingActionButton.setOnClickListener(new View.OnClickListener(this) { // from class: com.kvenjoy.kdraw.grid.f

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ GridFragment f2685c;

            {
                this.f2685c = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i6 = i5;
                GridFragment gridFragment = this.f2685c;
                switch (i6) {
                    case 0:
                        gridFragment.clickButton(view);
                        break;
                    default:
                        gridFragment.clickButton(view);
                        break;
                }
            }
        });
        Button button = (Button) viewInflate.findViewById(R.id.btnEdit);
        this.btnEdit = button;
        button.setOnClickListener(new View.OnClickListener(this) { // from class: com.kvenjoy.kdraw.grid.f

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ GridFragment f2685c;

            {
                this.f2685c = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i6 = i5;
                GridFragment gridFragment = this.f2685c;
                switch (i6) {
                    case 0:
                        gridFragment.clickButton(view);
                        break;
                    default:
                        gridFragment.clickButton(view);
                        break;
                }
            }
        });
        Button button2 = (Button) viewInflate.findViewById(R.id.btnEditWord);
        this.btnEditWord = button2;
        button2.setOnClickListener(new View.OnClickListener(this) { // from class: com.kvenjoy.kdraw.grid.f

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ GridFragment f2685c;

            {
                this.f2685c = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i6 = i5;
                GridFragment gridFragment = this.f2685c;
                switch (i6) {
                    case 0:
                        gridFragment.clickButton(view);
                        break;
                    default:
                        gridFragment.clickButton(view);
                        break;
                }
            }
        });
        Button button3 = (Button) viewInflate.findViewById(R.id.btnWrite);
        this.btnWrite = button3;
        final int i6 = 1;
        button3.setOnClickListener(new View.OnClickListener(this) { // from class: com.kvenjoy.kdraw.grid.f

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ GridFragment f2685c;

            {
                this.f2685c = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i62 = i6;
                GridFragment gridFragment = this.f2685c;
                switch (i62) {
                    case 0:
                        gridFragment.clickButton(view);
                        break;
                    default:
                        gridFragment.clickButton(view);
                        break;
                }
            }
        });
        this.layoutPage = viewInflate.findViewById(R.id.layoutPage);
        Button button4 = (Button) viewInflate.findViewById(R.id.btnPre);
        this.btnPrePage = button4;
        button4.setOnClickListener(new View.OnClickListener(this) { // from class: com.kvenjoy.kdraw.grid.f

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ GridFragment f2685c;

            {
                this.f2685c = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i62 = i6;
                GridFragment gridFragment = this.f2685c;
                switch (i62) {
                    case 0:
                        gridFragment.clickButton(view);
                        break;
                    default:
                        gridFragment.clickButton(view);
                        break;
                }
            }
        });
        Button button5 = (Button) viewInflate.findViewById(R.id.btnNext);
        this.btnNextPage = button5;
        button5.setOnClickListener(new View.OnClickListener(this) { // from class: com.kvenjoy.kdraw.grid.f

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ GridFragment f2685c;

            {
                this.f2685c = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i62 = i6;
                GridFragment gridFragment = this.f2685c;
                switch (i62) {
                    case 0:
                        gridFragment.clickButton(view);
                        break;
                    default:
                        gridFragment.clickButton(view);
                        break;
                }
            }
        });
        this.tvPage = (TextView) viewInflate.findViewById(R.id.tvPage);
        this.gridView.setListener(new BasicRenderView.Callback() { // from class: com.kvenjoy.kdraw.grid.GridFragment.1
            @Override // com.kvenjoy.kdraw.BasicRenderView.Callback
            public void onEndFingerAction() {
                if (!GridFragment.this.noFontSelected) {
                    GridFragment.this.floatingBtnEdit.o();
                }
                GridFragment.this.layoutPage.setVisibility(0);
            }

            @Override // com.kvenjoy.kdraw.BasicRenderView.Callback
            public void onFingerAction() {
                GridFragment.this.floatingBtnEdit.h();
                GridFragment.this.bottomSheetBehavior.C(5);
                GridFragment.this.layoutPage.setVisibility(8);
            }

            @Override // com.kvenjoy.kdraw.BasicRenderView.Callback
            public void onProcessComplete() {
                if (!GridFragment.this.noFontSelected) {
                    GridFragment.this.floatingBtnEdit.o();
                }
                GridFragment.this.updatePageUI();
                if (LoseCharsHandler.getInstance().hasLoseChars()) {
                    new LoseCharsDialog().show(GridFragment.this.getHomeActivity().getSupportFragmentManager(), "lose chars");
                }
            }
        });
        this.floatingBtnEdit.h();
        if (!Settings.getInst().checkFontAvailable()) {
            this.noFontSelected = true;
            alertSelectFont("grid");
        } else {
            GridData gridDataLoadData = GridTemplate.loadData(((GridTemplate) Storage.getStore(GridTemplate.class)).getSelectedFile());
            this.gridData = gridDataLoadData;
            if (gridDataLoadData != null) {
                Settings.getInst().applyFontToPage(this.gridData.pageInfo);
                this.gridView.setGridData(this.gridData);
                GridData gridData = this.gridData;
                if (gridData.type == 0) {
                    String str = content;
                    int i7 = r2.c.f4753a;
                    if (str == null || str.length() == 0) {
                        i5 = 1;
                    }
                    if (i5 != 0) {
                        content = "请编辑内容";
                    }
                    this.gridView.setContent(content);
                } else {
                    String[][] strArr = contentGrid;
                    if (strArr == null) {
                        String[][] strArr2 = (String[][]) Array.newInstance((Class<?>) String.class, gridData.rows, gridData.cols);
                        contentGrid = strArr2;
                        GridData gridData2 = this.gridData;
                        if (gridData2.rows > 0 && gridData2.cols > 0) {
                            strArr2[0][0] = "请编辑内容";
                        }
                    } else {
                        contentGrid = (String[][]) Arrays.copyOf(strArr, gridData.rows);
                        while (true) {
                            String[][] strArr3 = contentGrid;
                            if (i5 >= strArr3.length) {
                                break;
                            }
                            String[] strArr4 = strArr3[i5];
                            if (strArr4 == null) {
                                strArr3[i5] = new String[this.gridData.cols];
                            } else {
                                int length = strArr4.length;
                                int i8 = this.gridData.cols;
                                if (length != i8) {
                                    strArr3[i5] = (String[]) Arrays.copyOf(strArr4, i8);
                                }
                            }
                            i5++;
                        }
                    }
                    this.gridView.setContent(contentGrid);
                }
                this.gridView.asyncProcess();
            }
            updatePageUI();
        }
        return viewInflate;
    }
}
