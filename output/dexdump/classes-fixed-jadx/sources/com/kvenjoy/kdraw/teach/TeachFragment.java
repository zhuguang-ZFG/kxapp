package com.kvenjoy.kdraw.teach;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.kvenjoy.drawsoft.lib.data.Storage;
import com.kvenjoy.kdraw.BasicFragment;
import com.kvenjoy.kdraw.BasicRenderView;
import com.kvenjoy.kdraw.HomeActivity;
import com.kvenjoy.kdraw.LoseCharsDialog;
import com.kvenjoy.kdraw.LoseCharsHandler;
import com.kvenjoy.kdraw.R;
import com.kvenjoy.kdraw.ToolsFragment;
import com.kvenjoy.kdraw.Utils;
import com.kvenjoy.kdraw.data.NoteDataParcel;
import com.kvenjoy.kdraw.data.Settings;
import com.kvenjoy.kdraw.data.TeachData;
import com.kvenjoy.kdraw.virtual.GcodePreprocessorUtils;
import java.text.MessageFormat;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class TeachFragment extends BasicFragment {
    private BottomSheetBehavior<View> bottomSheetBehavior;
    private Button btnEdit;
    private Button btnEditWord;
    private Button btnNextPage;
    private Button btnPrePage;
    private Button btnWrite;
    private FloatingActionButton floatingBtnEdit;
    private View layoutPage;
    private boolean noFontSelected;
    private NoteDataParcel noteData;
    private TeachView teachView;
    private TextView tvPage;

    /* JADX INFO: Access modifiers changed from: private */
    public void updatePageUI() {
        int curPage = this.teachView.getCurPage();
        int i5 = this.teachView.totalPages();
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

    @Override // com.kvenjoy.kdraw.BasicFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        final int i5 = 0;
        View viewInflate = layoutInflater.inflate(R.layout.fragment_teach, viewGroup, false);
        this.teachView = (TeachView) viewInflate.findViewById(R.id.teachView);
        BottomSheetBehavior<View> bottomSheetBehaviorX = BottomSheetBehavior.x(viewInflate.findViewById(R.id.design_bottom_sheet1));
        this.bottomSheetBehavior = bottomSheetBehaviorX;
        bottomSheetBehaviorX.C(5);
        FloatingActionButton floatingActionButton = (FloatingActionButton) viewInflate.findViewById(R.id.floatingBtnEdit);
        this.floatingBtnEdit = floatingActionButton;
        floatingActionButton.setOnClickListener(new View.OnClickListener(this) { // from class: com.kvenjoy.kdraw.teach.a

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ TeachFragment f2830c;

            {
                this.f2830c = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i6 = i5;
                TeachFragment teachFragment = this.f2830c;
                switch (i6) {
                    case 0:
                        teachFragment.clickButton(view);
                        break;
                    default:
                        teachFragment.clickButton(view);
                        break;
                }
            }
        });
        Button button = (Button) viewInflate.findViewById(R.id.btnEdit);
        this.btnEdit = button;
        button.setOnClickListener(new View.OnClickListener(this) { // from class: com.kvenjoy.kdraw.teach.a

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ TeachFragment f2830c;

            {
                this.f2830c = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i6 = i5;
                TeachFragment teachFragment = this.f2830c;
                switch (i6) {
                    case 0:
                        teachFragment.clickButton(view);
                        break;
                    default:
                        teachFragment.clickButton(view);
                        break;
                }
            }
        });
        Button button2 = (Button) viewInflate.findViewById(R.id.btnEditWord);
        this.btnEditWord = button2;
        button2.setOnClickListener(new View.OnClickListener(this) { // from class: com.kvenjoy.kdraw.teach.a

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ TeachFragment f2830c;

            {
                this.f2830c = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i6 = i5;
                TeachFragment teachFragment = this.f2830c;
                switch (i6) {
                    case 0:
                        teachFragment.clickButton(view);
                        break;
                    default:
                        teachFragment.clickButton(view);
                        break;
                }
            }
        });
        Button button3 = (Button) viewInflate.findViewById(R.id.btnWrite);
        this.btnWrite = button3;
        final int i6 = 1;
        button3.setOnClickListener(new View.OnClickListener(this) { // from class: com.kvenjoy.kdraw.teach.a

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ TeachFragment f2830c;

            {
                this.f2830c = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i62 = i6;
                TeachFragment teachFragment = this.f2830c;
                switch (i62) {
                    case 0:
                        teachFragment.clickButton(view);
                        break;
                    default:
                        teachFragment.clickButton(view);
                        break;
                }
            }
        });
        this.layoutPage = viewInflate.findViewById(R.id.layoutPage);
        Button button4 = (Button) viewInflate.findViewById(R.id.btnPre);
        this.btnPrePage = button4;
        button4.setOnClickListener(new View.OnClickListener(this) { // from class: com.kvenjoy.kdraw.teach.a

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ TeachFragment f2830c;

            {
                this.f2830c = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i62 = i6;
                TeachFragment teachFragment = this.f2830c;
                switch (i62) {
                    case 0:
                        teachFragment.clickButton(view);
                        break;
                    default:
                        teachFragment.clickButton(view);
                        break;
                }
            }
        });
        Button button5 = (Button) viewInflate.findViewById(R.id.btnNext);
        this.btnNextPage = button5;
        button5.setOnClickListener(new View.OnClickListener(this) { // from class: com.kvenjoy.kdraw.teach.a

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ TeachFragment f2830c;

            {
                this.f2830c = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i62 = i6;
                TeachFragment teachFragment = this.f2830c;
                switch (i62) {
                    case 0:
                        teachFragment.clickButton(view);
                        break;
                    default:
                        teachFragment.clickButton(view);
                        break;
                }
            }
        });
        this.tvPage = (TextView) viewInflate.findViewById(R.id.tvPage);
        this.teachView.setListener(new BasicRenderView.Callback() { // from class: com.kvenjoy.kdraw.teach.TeachFragment.1
            @Override // com.kvenjoy.kdraw.BasicRenderView.Callback
            public void onEndFingerAction() {
                if (!TeachFragment.this.noFontSelected) {
                    TeachFragment.this.floatingBtnEdit.o();
                }
                TeachFragment.this.layoutPage.setVisibility(0);
            }

            @Override // com.kvenjoy.kdraw.BasicRenderView.Callback
            public void onFingerAction() {
                TeachFragment.this.floatingBtnEdit.h();
                TeachFragment.this.bottomSheetBehavior.C(5);
                TeachFragment.this.layoutPage.setVisibility(8);
            }

            @Override // com.kvenjoy.kdraw.BasicRenderView.Callback
            public void onProcessComplete() {
                if (!TeachFragment.this.noFontSelected) {
                    TeachFragment.this.floatingBtnEdit.o();
                }
                TeachFragment.this.updatePageUI();
                if (LoseCharsHandler.getInstance().hasLoseChars()) {
                    new LoseCharsDialog().show(TeachFragment.this.getHomeActivity().getSupportFragmentManager(), "lose chars");
                }
            }
        });
        this.floatingBtnEdit.h();
        if (Settings.getInst().checkFontAvailable()) {
            NoteDataParcel noteDataParcelLoadData = TeachData.loadData(((TeachData) Storage.getStore(TeachData.class)).getSelectedFile(Utils.getVersionCode(requireContext())));
            this.noteData = noteDataParcelLoadData;
            if (noteDataParcelLoadData != null) {
                this.teachView.setData(noteDataParcelLoadData);
                this.teachView.asyncProcess();
            }
            updatePageUI();
        } else {
            this.noFontSelected = true;
            alertSelectFont("teach");
        }
        return viewInflate;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clickButton(View view) {
        TeachView teachView;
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
            basicFragmentNewInstance = new EditTeachFormatFragment();
        } else {
            if (view != this.btnEditWord) {
                if (view == this.btnPrePage) {
                    teachView = this.teachView;
                    curPage = teachView.getCurPage() - 1;
                } else {
                    if (view != this.btnNextPage) {
                        if (view == this.btnWrite) {
                            if (this.homeActivity.getMachine().isOfflinePrint() || this.homeActivity.getSender().isStreaming()) {
                                Toast.makeText(getContext(), R.string.running, 0).show();
                                return;
                            } else {
                                this.bottomSheetBehavior.C(5);
                                createPaths(this.teachView);
                                return;
                            }
                        }
                        return;
                    }
                    teachView = this.teachView;
                    curPage = teachView.getCurPage() + 1;
                }
                teachView.setPage(curPage);
                updatePageUI();
                return;
            }
            homeActivity = this.homeActivity;
            basicFragmentNewInstance = EditTeachContentFragment.newInstance(this.noteData);
        }
        homeActivity.setContent(basicFragmentNewInstance);
    }
}
