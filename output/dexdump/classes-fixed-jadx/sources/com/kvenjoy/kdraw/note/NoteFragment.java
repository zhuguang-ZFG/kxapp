package com.kvenjoy.kdraw.note;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.kvenjoy.drawsoft.lib.data.PageInfo;
import com.kvenjoy.drawsoft.lib.data.Storage;
import com.kvenjoy.kdraw.BasicFragment;
import com.kvenjoy.kdraw.BasicRenderView;
import com.kvenjoy.kdraw.HomeActivity;
import com.kvenjoy.kdraw.LoseCharsDialog;
import com.kvenjoy.kdraw.LoseCharsHandler;
import com.kvenjoy.kdraw.R;
import com.kvenjoy.kdraw.ToolsFragment;
import com.kvenjoy.kdraw.data.NoteDataTemplate;
import com.kvenjoy.kdraw.data.Settings;
import com.kvenjoy.kdraw.machine.MachineFragment;
import com.kvenjoy.kdraw.virtual.GcodePreprocessorUtils;
import java.text.MessageFormat;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class NoteFragment extends BasicFragment {
    private static final String KEY_CONTENT = "content";
    private static StringBuffer word = new StringBuffer("请点击右下角按钮输入文字");
    private BottomSheetBehavior<View> bottomSheetBehavior;
    private Button btnEdit;
    private Button btnEditWord;
    private Button btnNextPage;
    private Button btnPrePage;
    private Button btnWrite;
    private FloatingActionButton floatingBtnEdit;
    private View layoutPage;
    private NoteView noteView;
    private TextView tvPage;

    public static NoteFragment newInstance(String str) {
        NoteFragment noteFragment = new NoteFragment();
        if (!TextUtils.isEmpty(str)) {
            Bundle bundle = new Bundle();
            bundle.putString(KEY_CONTENT, str);
            noteFragment.setArguments(bundle);
        }
        return noteFragment;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updatePageUI() {
        int curPage = this.noteView.getCurPage();
        int i5 = this.noteView.totalPages();
        this.btnPrePage.setEnabled(curPage > 0);
        this.btnNextPage.setEnabled(curPage < i5 + (-1));
        if (i5 > 0) {
            this.tvPage.setText(MessageFormat.format("{0} / {1}", Integer.valueOf(curPage + 1), Integer.valueOf(i5)));
        } else {
            this.tvPage.setText(GcodePreprocessorUtils.EMPTY);
        }
    }

    private void updateUI() {
        if (Settings.getInst().checkFontAvailable()) {
            this.floatingBtnEdit.h();
            NoteDataTemplate noteDataTemplate = (NoteDataTemplate) Storage.getStore(NoteDataTemplate.class);
            PageInfo selectedPageInfo = noteDataTemplate.getSelectedPageInfo();
            Settings.getInst().applyFontToPage(selectedPageInfo);
            this.noteView.setPageInfo(selectedPageInfo, selectedPageInfo.numShowPage, selectedPageInfo.showPageGap);
            this.noteView.setContent(word, noteDataTemplate.contentFormat);
            this.noteView.asyncProcess();
            updatePageUI();
        }
    }

    @Override // com.kvenjoy.kdraw.BasicFragment
    public boolean onBack() {
        this.homeActivity.setContent(new ToolsFragment());
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001a  */
    /* JADX WARN: Removed duplicated region for block: B:12:? A[RETURN, SYNTHETIC] */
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
                word = new StringBuffer(string);
                return;
            }
            return;
        }
        bundle = getArguments();
        string = bundle.getString(KEY_CONTENT);
        if (string == null) {
        }
    }

    @Override // com.kvenjoy.kdraw.BasicFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        final int i5 = 0;
        View viewInflate = layoutInflater.inflate(R.layout.fragment_note, viewGroup, false);
        BottomSheetBehavior<View> bottomSheetBehaviorX = BottomSheetBehavior.x(viewInflate.findViewById(R.id.design_bottom_sheet1));
        this.bottomSheetBehavior = bottomSheetBehaviorX;
        bottomSheetBehaviorX.C(5);
        this.noteView = (NoteView) viewInflate.findViewById(R.id.noteView);
        FloatingActionButton floatingActionButton = (FloatingActionButton) viewInflate.findViewById(R.id.floatingBtnEdit);
        this.floatingBtnEdit = floatingActionButton;
        floatingActionButton.setOnClickListener(new View.OnClickListener(this) { // from class: com.kvenjoy.kdraw.note.b

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ NoteFragment f2757c;

            {
                this.f2757c = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i6 = i5;
                NoteFragment noteFragment = this.f2757c;
                switch (i6) {
                    case 0:
                        noteFragment.clickButton(view);
                        break;
                    default:
                        noteFragment.clickButton(view);
                        break;
                }
            }
        });
        this.noteView.setListener(new BasicRenderView.Callback() { // from class: com.kvenjoy.kdraw.note.NoteFragment.1
            @Override // com.kvenjoy.kdraw.BasicRenderView.Callback
            public void onEndFingerAction() {
                NoteFragment.this.floatingBtnEdit.o();
                NoteFragment.this.layoutPage.setVisibility(0);
            }

            @Override // com.kvenjoy.kdraw.BasicRenderView.Callback
            public void onFingerAction() {
                NoteFragment.this.floatingBtnEdit.h();
                NoteFragment.this.bottomSheetBehavior.C(5);
                NoteFragment.this.layoutPage.setVisibility(8);
            }

            @Override // com.kvenjoy.kdraw.BasicRenderView.Callback
            public void onProcessComplete() {
                NoteFragment.this.floatingBtnEdit.o();
                NoteFragment.this.updatePageUI();
                if (LoseCharsHandler.getInstance().hasLoseChars()) {
                    new LoseCharsDialog().show(NoteFragment.this.getHomeActivity().getSupportFragmentManager(), "lose chars");
                }
            }
        });
        Button button = (Button) viewInflate.findViewById(R.id.btnEdit);
        this.btnEdit = button;
        button.setOnClickListener(new View.OnClickListener(this) { // from class: com.kvenjoy.kdraw.note.b

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ NoteFragment f2757c;

            {
                this.f2757c = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i6 = i5;
                NoteFragment noteFragment = this.f2757c;
                switch (i6) {
                    case 0:
                        noteFragment.clickButton(view);
                        break;
                    default:
                        noteFragment.clickButton(view);
                        break;
                }
            }
        });
        Button button2 = (Button) viewInflate.findViewById(R.id.btnEditWord);
        this.btnEditWord = button2;
        button2.setOnClickListener(new View.OnClickListener(this) { // from class: com.kvenjoy.kdraw.note.b

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ NoteFragment f2757c;

            {
                this.f2757c = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i6 = i5;
                NoteFragment noteFragment = this.f2757c;
                switch (i6) {
                    case 0:
                        noteFragment.clickButton(view);
                        break;
                    default:
                        noteFragment.clickButton(view);
                        break;
                }
            }
        });
        Button button3 = (Button) viewInflate.findViewById(R.id.btnWrite);
        this.btnWrite = button3;
        final int i6 = 1;
        button3.setOnClickListener(new View.OnClickListener(this) { // from class: com.kvenjoy.kdraw.note.b

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ NoteFragment f2757c;

            {
                this.f2757c = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i62 = i6;
                NoteFragment noteFragment = this.f2757c;
                switch (i62) {
                    case 0:
                        noteFragment.clickButton(view);
                        break;
                    default:
                        noteFragment.clickButton(view);
                        break;
                }
            }
        });
        this.layoutPage = viewInflate.findViewById(R.id.layoutPage);
        Button button4 = (Button) viewInflate.findViewById(R.id.btnPre);
        this.btnPrePage = button4;
        button4.setOnClickListener(new View.OnClickListener(this) { // from class: com.kvenjoy.kdraw.note.b

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ NoteFragment f2757c;

            {
                this.f2757c = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i62 = i6;
                NoteFragment noteFragment = this.f2757c;
                switch (i62) {
                    case 0:
                        noteFragment.clickButton(view);
                        break;
                    default:
                        noteFragment.clickButton(view);
                        break;
                }
            }
        });
        Button button5 = (Button) viewInflate.findViewById(R.id.btnNext);
        this.btnNextPage = button5;
        button5.setOnClickListener(new View.OnClickListener(this) { // from class: com.kvenjoy.kdraw.note.b

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ NoteFragment f2757c;

            {
                this.f2757c = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i62 = i6;
                NoteFragment noteFragment = this.f2757c;
                switch (i62) {
                    case 0:
                        noteFragment.clickButton(view);
                        break;
                    default:
                        noteFragment.clickButton(view);
                        break;
                }
            }
        });
        this.tvPage = (TextView) viewInflate.findViewById(R.id.tvPage);
        if (!Settings.getInst().checkFontAvailable()) {
            alertSelectFont("note");
        }
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.noteView.destroy();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        updateUI();
    }

    @Override // androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        bundle.putString(KEY_CONTENT, word.toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clickButton(View view) {
        NoteView noteView;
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
            basicFragmentNewInstance = new EditNoteForamtFragment();
        } else {
            if (view != this.btnEditWord) {
                if (view == this.btnPrePage) {
                    noteView = this.noteView;
                    curPage = noteView.getCurPage() - 1;
                } else {
                    if (view != this.btnNextPage) {
                        if (view == this.btnWrite) {
                            if (this.homeActivity.getMachine() == null) {
                                this.homeActivity.setContent(new MachineFragment());
                                this.homeActivity.checkService();
                                return;
                            } else if (this.homeActivity.getMachine().isOfflinePrint() || this.homeActivity.getSender().isStreaming()) {
                                Toast.makeText(getContext(), R.string.running, 0).show();
                                return;
                            } else {
                                this.bottomSheetBehavior.C(5);
                                createPaths(this.noteView);
                                return;
                            }
                        }
                        return;
                    }
                    noteView = this.noteView;
                    curPage = noteView.getCurPage() + 1;
                }
                noteView.setPage(curPage);
                updatePageUI();
                return;
            }
            homeActivity = this.homeActivity;
            basicFragmentNewInstance = EditNoteContentFragment.newInstance(word.toString());
        }
        homeActivity.setContent(basicFragmentNewInstance);
    }
}
