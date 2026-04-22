package com.kvenjoy.kdraw.font;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.AsyncTask;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import android.widget.TextView;
import android.widget.Toast;
import com.alibaba.sdk.android.oss.ClientException;
import com.alibaba.sdk.android.oss.OSSClient;
import com.alibaba.sdk.android.oss.ServiceException;
import com.alibaba.sdk.android.oss.model.DeleteObjectRequest;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.switchmaterial.SwitchMaterial;
import com.kvenjoy.kdraw.BasicFragment;
import com.kvenjoy.kdraw.Constants;
import com.kvenjoy.kdraw.HomeActivity;
import com.kvenjoy.kdraw.KDrawApp;
import com.kvenjoy.kdraw.R;
import com.kvenjoy.kdraw.Utils;
import com.kvenjoy.kdraw.WaitingDialog;
import com.kvenjoy.kdraw.d0;
import com.kvenjoy.kdraw.data.FontLevel;
import com.kvenjoy.kdraw.data.Settings;
import com.kvenjoy.kdraw.editor.CloudSettingsDialog;
import com.kvenjoy.kdraw.editor.FontEditorActivity;
import com.kvenjoy.kdraw.editor.NewFontDialog;
import com.kvenjoy.kdraw.editor.q;
import com.kvenjoy.kdraw.font.DownloadFontTask;
import com.kvenjoy.kdraw.font.LoadFontTask;
import com.kvenjoy.kdraw.font.UploadFontTask;
import com.kvenjoy.kdraw.font.UploadFontToCloudTask;
import com.kvenjoy.kdraw.grid.GridFragment;
import com.kvenjoy.kdraw.net.BosUtils;
import com.kvenjoy.kdraw.note.NoteFragment;
import com.kvenjoy.kdraw.teach.TeachFragment;
import com.kvenjoy.kdraw.virtual.GcodePreprocessorUtils;
import com.kvenjoy.kdraw.w;
import java.util.List;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class FontFragment extends BasicFragment {
    private static final String ARG_BACK_TAG = "back tag";
    private String backTag;
    private BottomSheetBehavior<View> bottomSheetBehavior;
    private FloatingActionButton btnAdd;
    private Button btnDelete;
    private EditText etSearch;
    private FontAdapter fontAdapter;
    private androidx.activity.result.c<Intent> fontEditResultLauncher;
    private LinearLayout layoutCloud;
    private LinearLayout layoutLocal;
    private LinearLayout layoutNet;
    private int maxFontPage;
    private int netFontPage;
    private final AdapterView.OnItemClickListener onFontItemClickListener = new AdapterView.OnItemClickListener() { // from class: com.kvenjoy.kdraw.font.FontFragment.9
        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i5, long j5) {
            FontFragment fontFragment = FontFragment.this;
            fontFragment.selectedFont = (com.kvenjoy.drawsoft.lib.font.c) fontFragment.fontAdapter.getItem(i5);
            FontFragment.this.tvTitle.setText(FontFragment.this.selectedFont.toString());
            LinearLayout linearLayout = FontFragment.this.layoutLocal;
            FontLocation location = FontFragment.this.fontAdapter.getLocation();
            FontLocation fontLocation = FontLocation.Local;
            linearLayout.setVisibility(location == fontLocation ? 0 : 8);
            FontFragment.this.layoutCloud.setVisibility(FontFragment.this.fontAdapter.getLocation() != fontLocation ? 0 : 8);
            FontFragment.this.bottomSheetBehavior.C(4);
            FontFragment.this.btnDelete.setVisibility(FontFragment.this.fontAdapter.getLocation() != FontLocation.Cloud ? 8 : 0);
            boolean zIsFontSelected = Settings.getInst().isFontSelected(FontFragment.this.selectedFont.fileName);
            FontFragment.this.switchSelect.setChecked(zIsFontSelected);
            FontFragment.this.spinnerLevel.setEnabled(zIsFontSelected);
            FontFragment.this.switchSelect.setEnabled(!FontFragment.this.selectedFont.isBadFont);
            if (zIsFontSelected) {
                FontFragment.this.spinnerLevel.setSelection(Settings.getInst().getSelectedFontLevel(FontFragment.this.selectedFont.fileName).ordinal());
            }
            FontFragment.this.fontAdapter.setChoosePos(i5);
        }
    };
    private final RadioGroup.OnCheckedChangeListener onNetFontCheckedChangeListener = new b(this, 0);
    private RadioButton rbHot;
    private RadioButton rbLike;
    private com.kvenjoy.drawsoft.lib.font.c selectedFont;
    private Spinner spinnerLevel;
    private SwitchMaterial switchSelect;
    private TextView tvTitle;
    private WaitingDialog waitingDialog;

    public static /* synthetic */ int access$208(FontFragment fontFragment) {
        int i5 = fontFragment.netFontPage;
        fontFragment.netFontPage = i5 + 1;
        return i5;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clickAction(View view) {
        this.bottomSheetBehavior.C(5);
        AlertDialog.Builder builder = new AlertDialog.Builder(this.homeActivity, R.style.AlertDialogStyle);
        builder.setTitle(R.string.menu);
        View viewInflate = getLayoutInflater().inflate(R.layout.layout_font_menu, (ViewGroup) null, false);
        builder.setView(viewInflate);
        builder.setCancelable(true);
        AlertDialog alertDialogCreate = builder.create();
        j jVar = new j(this, alertDialogCreate, 0);
        if (this.selectedFont.isBadFont) {
            viewInflate.findViewById(R.id.btnDelete).setOnClickListener(jVar);
            viewInflate.findViewById(R.id.btnEdit).setVisibility(8);
            viewInflate.findViewById(R.id.btnUploadCloud).setVisibility(8);
            viewInflate.findViewById(R.id.btnShare).setVisibility(8);
        } else {
            viewInflate.findViewById(R.id.btnDelete).setOnClickListener(jVar);
            viewInflate.findViewById(R.id.btnEdit).setOnClickListener(jVar);
            viewInflate.findViewById(R.id.btnUploadCloud).setOnClickListener(jVar);
            viewInflate.findViewById(R.id.btnShare).setOnClickListener(jVar);
        }
        alertDialogCreate.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clickDownload(View view) {
        this.bottomSheetBehavior.C(5);
        DownloadFontTask downloadFontTask = new DownloadFontTask(this.selectedFont, new DownloadFontTask.Listener() { // from class: com.kvenjoy.kdraw.font.FontFragment.5
            @Override // com.kvenjoy.kdraw.font.DownloadFontTask.Listener
            public void canceled() {
                FontFragment.this.hideDialog();
            }

            @Override // com.kvenjoy.kdraw.font.DownloadFontTask.Listener
            public void end(boolean z5) {
                FontFragment.this.hideDialog();
            }
        });
        showDialog(downloadFontTask, "download_font");
        downloadFontTask.execute(new String[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clickNewFont(View view) {
        new NewFontDialog(this.homeActivity, new w(2, this)).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void delFormCloud(View view) {
        this.bottomSheetBehavior.C(5);
        Utils.showChooseDialog(this.homeActivity, R.string.delete_reconfirm, new a(this, 0));
    }

    private void deleteFromDisk() {
        Utils.showChooseDialog(this.homeActivity, R.string.delete_reconfirm, new k(this, 1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void hideDialog() {
        WaitingDialog waitingDialog = this.waitingDialog;
        if (waitingDialog != null) {
            waitingDialog.dismissAllowingStateLoss();
            this.waitingDialog = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$delFormCloud$7(DialogInterface dialogInterface, int i5) {
        if (i5 == -1) {
            OSSClient oSSClientBuildClientWithoutExp = BosUtils.buildClientWithoutExp(this.homeActivity);
            if (oSSClientBuildClientWithoutExp != null) {
                try {
                    oSSClientBuildClientWithoutExp.deleteObject(new DeleteObjectRequest(Constants.BLUCK_NAME, this.selectedFont.fileName));
                    this.fontAdapter.remove(this.selectedFont);
                    Toast.makeText(this.homeActivity, R.string.delete_success, 0).show();
                    return;
                } catch (ClientException | ServiceException unused) {
                }
            }
            Toast.makeText(this.homeActivity, R.string.delete_fail, 0).show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$deleteFromDisk$8(DialogInterface dialogInterface, int i5) {
        if (i5 != -1 || this.fontAdapter.deleteFormDisk(this.selectedFont)) {
            return;
        }
        com.kvenjoy.drawsoft.lib.font.d.a();
        Toast.makeText(this.homeActivity, R.string.delete_fail, 0).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$loadFont$3() {
        loadFont(FontLocation.Cloud);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$loadFont$4(DialogInterface dialogInterface, int i5) {
        if (i5 == -1) {
            new CloudSettingsDialog(getContext(), new d(this));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$loadFont$5(Object obj, FontLocation fontLocation) {
        if (obj != null) {
            Toast.makeText(getContext(), (String) obj, 0).show();
        } else {
            loadFont(fontLocation);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$loadFont$6(final FontLocation fontLocation, final Object obj) {
        this.homeActivity.runOnUiThread(new Runnable() { // from class: com.kvenjoy.kdraw.font.l
            @Override // java.lang.Runnable
            public final void run() {
                this.f2658a.lambda$loadFont$5(obj, fontLocation);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$14(RadioGroup radioGroup, int i5) {
        this.bottomSheetBehavior.C(5);
        this.etSearch.setText(GcodePreprocessorUtils.EMPTY);
        this.fontAdapter.clear();
        this.netFontPage = 0;
        loadFont(FontLocation.Internet);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreateView$1(CompoundButton compoundButton, boolean z5) {
        if (this.selectedFont != null) {
            Settings inst = Settings.getInst();
            String str = this.selectedFont.fileName;
            if (z5) {
                inst.addSelectedFont(str);
                this.spinnerLevel.setSelection(Settings.getInst().getSelectedFontLevel(this.selectedFont.fileName).ordinal());
            } else {
                inst.removeSelectedFont(str);
            }
            this.fontAdapter.sort();
            this.spinnerLevel.setEnabled(z5);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreateView$2(View view) {
        this.netFontPage = 0;
        this.fontAdapter.clear();
        loadFont(FontLocation.Internet);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$uploadCloud$11(DialogInterface dialogInterface, int i5) {
        if (i5 == -1) {
            new CloudSettingsDialog(getContext(), new i(this));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$uploadCloud$12(Object obj) {
        if (obj != null) {
            Toast.makeText(getContext(), (String) obj, 0).show();
            return;
        }
        UploadFontToCloudTask uploadFontToCloudTask = new UploadFontToCloudTask(this.selectedFont, new UploadFontToCloudTask.Listener() { // from class: com.kvenjoy.kdraw.font.FontFragment.6
            @Override // com.kvenjoy.kdraw.font.UploadFontToCloudTask.Listener
            public void canceled() {
                FontFragment.this.hideDialog();
            }

            @Override // com.kvenjoy.kdraw.font.UploadFontToCloudTask.Listener
            public void end(boolean z5) {
                FontFragment.this.hideDialog();
            }
        });
        showDialog(uploadFontToCloudTask, "upload_cloud_font");
        uploadFontToCloudTask.execute(new Object[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$uploadCloud$13(Object obj) {
        this.homeActivity.runOnUiThread(new c(0, this, obj));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void loadFont(final FontLocation fontLocation) {
        this.fontAdapter.setLocation(fontLocation);
        if (fontLocation != FontLocation.Local) {
            this.btnAdd.h();
        } else {
            this.btnAdd.o();
        }
        FontLocation fontLocation2 = FontLocation.Internet;
        int i5 = 0;
        LinearLayout linearLayout = this.layoutNet;
        if (fontLocation == fontLocation2) {
            linearLayout.setVisibility(0);
        } else {
            linearLayout.setVisibility(8);
        }
        Settings inst = Settings.getInst();
        int i6 = 1;
        if (fontLocation == FontLocation.Cloud) {
            if (TextUtils.isEmpty(inst.cloudUsername)) {
                Utils.showChooseDialog(getContext(), R.string.no_cloud_name_tips, new k(this, i5));
                return;
            } else if (TextUtils.isEmpty(inst.cloudOssuid)) {
                KDrawApp.getInst().getNetUtils().getCloudId(new q(this, fontLocation, i6));
                return;
            }
        }
        AsyncTask<?, ?, ?> loadFontTask = new LoadFontTask(fontLocation, new LoadFontTask.Listener() { // from class: com.kvenjoy.kdraw.font.FontFragment.4
            @Override // com.kvenjoy.kdraw.font.LoadFontTask.Listener
            public void cancelled() {
                FontFragment.this.hideDialog();
            }

            @Override // com.kvenjoy.kdraw.font.LoadFontTask.Listener
            public void end(List<com.kvenjoy.drawsoft.lib.font.c> list, int i7) {
                if (list != null) {
                    FontFragment.this.fontAdapter.addItems(list);
                    if (fontLocation != FontLocation.Internet) {
                        FontFragment.this.fontAdapter.sort();
                    }
                    FontFragment.this.maxFontPage = i7;
                }
                FontFragment.this.hideDialog();
            }

            @Override // com.kvenjoy.kdraw.font.LoadFontTask.Listener
            public void progress(float f) {
                if (FontFragment.this.waitingDialog != null) {
                    FontFragment.this.waitingDialog.setProgress(f, 1.0f);
                }
            }
        });
        showDialog(loadFontTask, "load_font");
        if (fontLocation == fontLocation2) {
            loadFontTask.execute(Integer.valueOf(this.rbHot.isChecked() ? 0 : this.rbLike.isChecked() ? 1 : 2), Integer.valueOf(this.netFontPage), this.etSearch.getText().toString().trim());
        } else {
            loadFontTask.execute(new Object[0]);
        }
    }

    public static FontFragment newInstance(String str) {
        Bundle bundle = new Bundle();
        if (str != null) {
            bundle.putString(ARG_BACK_TAG, str);
        }
        FontFragment fontFragment = new FontFragment();
        fontFragment.setArguments(bundle);
        return fontFragment;
    }

    private void shareFont(com.kvenjoy.drawsoft.lib.font.c cVar) {
        AsyncTask<?, ?, ?> uploadFontTask = new UploadFontTask(cVar, new UploadFontTask.Listener() { // from class: com.kvenjoy.kdraw.font.FontFragment.8
            @Override // com.kvenjoy.kdraw.font.UploadFontTask.Listener
            public void canceled() {
                FontFragment.this.hideDialog();
            }

            @Override // com.kvenjoy.kdraw.font.UploadFontTask.Listener
            public void end(String str) {
                FontFragment.this.hideDialog();
            }
        });
        showDialog(uploadFontTask, "upload_font");
        uploadFontTask.execute((Object[]) new Object[0][]);
    }

    private void showDialog(AsyncTask<?, ?, ?> asyncTask, String str) {
        WaitingDialog waitingDialog = new WaitingDialog(asyncTask, true);
        this.waitingDialog = waitingDialog;
        waitingDialog.show(getParentFragmentManager(), str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void uploadCloud() {
        if (!TextUtils.isEmpty(Settings.getInst().cloudOssuid)) {
            UploadFontToCloudTask uploadFontToCloudTask = new UploadFontToCloudTask(this.selectedFont, new UploadFontToCloudTask.Listener() { // from class: com.kvenjoy.kdraw.font.FontFragment.7
                @Override // com.kvenjoy.kdraw.font.UploadFontToCloudTask.Listener
                public void canceled() {
                    FontFragment.this.hideDialog();
                }

                @Override // com.kvenjoy.kdraw.font.UploadFontToCloudTask.Listener
                public void end(boolean z5) {
                    FontFragment.this.hideDialog();
                }
            });
            showDialog(uploadFontToCloudTask, "upload_cloud_font");
            uploadFontToCloudTask.execute(new Object[0]);
        } else if (TextUtils.isEmpty(Settings.getInst().cloudUsername)) {
            Utils.showChooseDialog(getContext(), R.string.no_cloud_name_tips, new d0(1, this));
        } else {
            KDrawApp.getInst().getNetUtils().getCloudId(new d(this));
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:6:0x001c  */
    @Override // com.kvenjoy.kdraw.BasicFragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onBack() {
        HomeActivity homeActivity;
        BasicFragment gridFragment;
        if (this.backTag == null) {
            return true;
        }
        this.homeActivity.selectButton(R.id.menu_word, null);
        String str = this.backTag;
        str.getClass();
        switch (str) {
            case "grid":
                homeActivity = this.homeActivity;
                gridFragment = new GridFragment();
                break;
            case "note":
                homeActivity = this.homeActivity;
                gridFragment = new NoteFragment();
                break;
            case "teach":
                homeActivity = this.homeActivity;
                gridFragment = new TeachFragment();
                break;
            default:
                return false;
        }
        homeActivity.setContent(gridFragment);
        return false;
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        String string;
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments == null) {
            if (bundle != null) {
                string = bundle.getString(ARG_BACK_TAG);
            }
            this.fontEditResultLauncher = registerForActivityResult(new b.c(), new i(this));
        }
        string = arguments.getString(ARG_BACK_TAG);
        this.backTag = string;
        this.fontEditResultLauncher = registerForActivityResult(new b.c(), new i(this));
    }

    @Override // com.kvenjoy.kdraw.BasicFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        final int i5 = 0;
        View viewInflate = layoutInflater.inflate(R.layout.fragment_font, viewGroup, false);
        this.btnAdd = (FloatingActionButton) viewInflate.findViewById(R.id.floatingAdd);
        BottomSheetBehavior<View> bottomSheetBehaviorX = BottomSheetBehavior.x(viewInflate.findViewById(R.id.design_bottom_sheet1));
        this.bottomSheetBehavior = bottomSheetBehaviorX;
        bottomSheetBehaviorX.C(5);
        this.layoutCloud = (LinearLayout) viewInflate.findViewById(R.id.layout_cloud);
        this.layoutLocal = (LinearLayout) viewInflate.findViewById(R.id.layout_local);
        LinearLayout linearLayout = (LinearLayout) viewInflate.findViewById(R.id.layoutNet);
        this.layoutNet = linearLayout;
        linearLayout.setVisibility(8);
        this.fontAdapter = new FontAdapter(getContext());
        ListView listView = (ListView) viewInflate.findViewById(R.id.lvFonts);
        listView.setAdapter((ListAdapter) this.fontAdapter);
        listView.setOnItemClickListener(this.onFontItemClickListener);
        listView.setOnScrollListener(new AbsListView.OnScrollListener() { // from class: com.kvenjoy.kdraw.font.FontFragment.1
            @Override // android.widget.AbsListView.OnScrollListener
            public void onScroll(AbsListView absListView, int i6, int i7, int i8) {
            }

            @Override // android.widget.AbsListView.OnScrollListener
            public void onScrollStateChanged(AbsListView absListView, int i6) {
                if (i6 == 1) {
                    FontFragment.this.bottomSheetBehavior.C(5);
                }
                FontLocation location = FontFragment.this.fontAdapter.getLocation();
                FontLocation fontLocation = FontLocation.Internet;
                if (location == fontLocation && i6 == 0 && absListView.getLastVisiblePosition() == absListView.getCount() - 1 && FontFragment.this.netFontPage < FontFragment.this.maxFontPage - 1) {
                    FontFragment.access$208(FontFragment.this);
                    FontFragment.this.loadFont(fontLocation);
                }
            }
        });
        SwitchMaterial switchMaterial = (SwitchMaterial) viewInflate.findViewById(R.id.switchSelect);
        this.switchSelect = switchMaterial;
        switchMaterial.setOnCheckedChangeListener(new e(this, i5));
        this.tvTitle = (TextView) viewInflate.findViewById(R.id.tvTitle);
        Spinner spinner = (Spinner) viewInflate.findViewById(R.id.spinnerPri);
        this.spinnerLevel = spinner;
        spinner.setAdapter((SpinnerAdapter) new ArrayAdapter(this.homeActivity, android.R.layout.simple_spinner_dropdown_item, FontLevel.values()));
        this.spinnerLevel.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() { // from class: com.kvenjoy.kdraw.font.FontFragment.2
            @Override // android.widget.AdapterView.OnItemSelectedListener
            public void onItemSelected(AdapterView<?> adapterView, View view, int i6, long j5) {
                if (FontFragment.this.selectedFont != null) {
                    Settings.getInst().changeSelectedFontLevel(FontFragment.this.selectedFont.fileName, FontLevel.values()[i6]);
                    FontFragment.this.fontAdapter.notifyDataSetChanged();
                }
            }

            @Override // android.widget.AdapterView.OnItemSelectedListener
            public void onNothingSelected(AdapterView<?> adapterView) {
            }
        });
        final Spinner spinner2 = (Spinner) viewInflate.findViewById(R.id.spinnerLocation);
        spinner2.setAdapter((SpinnerAdapter) new ArrayAdapter(this.homeActivity, android.R.layout.simple_spinner_dropdown_item, FontLocation.values()));
        spinner2.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() { // from class: com.kvenjoy.kdraw.font.FontFragment.3
            @Override // android.widget.AdapterView.OnItemSelectedListener
            public void onItemSelected(AdapterView<?> adapterView, View view, int i6, long j5) {
                FontFragment.this.bottomSheetBehavior.C(5);
                FontLocation fontLocation = (FontLocation) spinner2.getSelectedItem();
                if (fontLocation != FontLocation.Internet || FontFragment.this.rbHot.isChecked()) {
                    FontFragment.this.loadFont(fontLocation);
                } else {
                    FontFragment.this.rbHot.setChecked(true);
                }
            }

            @Override // android.widget.AdapterView.OnItemSelectedListener
            public void onNothingSelected(AdapterView<?> adapterView) {
            }
        });
        viewInflate.findViewById(R.id.btnDownloadCloud).setOnClickListener(new View.OnClickListener(this) { // from class: com.kvenjoy.kdraw.font.f

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ FontFragment f2647c;

            {
                this.f2647c = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i6 = i5;
                FontFragment fontFragment = this.f2647c;
                switch (i6) {
                    case 0:
                        fontFragment.clickDownload(view);
                        break;
                    default:
                        fontFragment.lambda$onCreateView$2(view);
                        break;
                }
            }
        });
        ((Button) viewInflate.findViewById(R.id.btnAction)).setOnClickListener(new View.OnClickListener(this) { // from class: com.kvenjoy.kdraw.font.g

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ FontFragment f2649c;

            {
                this.f2649c = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i6 = i5;
                FontFragment fontFragment = this.f2649c;
                switch (i6) {
                    case 0:
                        fontFragment.clickAction(view);
                        break;
                    default:
                        fontFragment.clickNewFont(view);
                        break;
                }
            }
        });
        Button button = (Button) viewInflate.findViewById(R.id.btnDeleteCloud);
        this.btnDelete = button;
        button.setOnClickListener(new h(i5, this));
        this.rbHot = (RadioButton) viewInflate.findViewById(R.id.rbHot);
        this.rbLike = (RadioButton) viewInflate.findViewById(R.id.rbLike);
        this.etSearch = (EditText) viewInflate.findViewById(R.id.etSearch);
        ((RadioGroup) viewInflate.findViewById(R.id.rgFontSort)).setOnCheckedChangeListener(this.onNetFontCheckedChangeListener);
        final int i6 = 1;
        viewInflate.findViewById(R.id.btnSearch).setOnClickListener(new View.OnClickListener(this) { // from class: com.kvenjoy.kdraw.font.f

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ FontFragment f2647c;

            {
                this.f2647c = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i62 = i6;
                FontFragment fontFragment = this.f2647c;
                switch (i62) {
                    case 0:
                        fontFragment.clickDownload(view);
                        break;
                    default:
                        fontFragment.lambda$onCreateView$2(view);
                        break;
                }
            }
        });
        this.btnAdd.setOnClickListener(new View.OnClickListener(this) { // from class: com.kvenjoy.kdraw.font.g

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ FontFragment f2649c;

            {
                this.f2649c = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i62 = i6;
                FontFragment fontFragment = this.f2649c;
                switch (i62) {
                    case 0:
                        fontFragment.clickAction(view);
                        break;
                    default:
                        fontFragment.clickNewFont(view);
                        break;
                }
            }
        });
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        WaitingDialog waitingDialog = this.waitingDialog;
        if (waitingDialog != null) {
            if (waitingDialog.isAdded()) {
                this.waitingDialog.dismissAllowingStateLoss();
            }
            this.waitingDialog = null;
        }
        this.fontAdapter.clear();
        Settings.getInst().store();
    }

    @Override // androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putString(ARG_BACK_TAG, this.backTag);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$clickNewFont$9(com.kvenjoy.drawsoft.lib.font.c cVar) {
        Intent intent = new Intent(this.homeActivity, (Class<?>) FontEditorActivity.class);
        intent.putExtra("font", cVar.fileName);
        this.fontEditResultLauncher.a(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$onCreate$0(androidx.activity.result.a aVar) {
        if (aVar.f117a == -1) {
            this.fontAdapter.clear();
            loadFont(FontLocation.Local);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$clickAction$10(AlertDialog alertDialog, View view) {
        alertDialog.dismiss();
        if (view.getId() == 2131296354) {
            deleteFromDisk();
            return;
        }
        if (view.getId() == 2131296360) {
            Intent intent = new Intent(this.homeActivity, (Class<?>) FontEditorActivity.class);
            intent.putExtra("font", this.selectedFont.fileName);
            this.fontEditResultLauncher.a(intent);
        } else if (view.getId() == 2131296398) {
            shareFont(this.selectedFont);
        } else if (view.getId() == 2131296404) {
            uploadCloud();
        }
    }
}
