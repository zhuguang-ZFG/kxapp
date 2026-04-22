package com.kvenjoy.kdraw.picture;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.provider.MediaStore;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.Toast;
import android.widget.ToggleButton;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.kvenjoy.kdraw.BasicFragment;
import com.kvenjoy.kdraw.BasicRenderView;
import com.kvenjoy.kdraw.R;
import com.kvenjoy.kdraw.ToolsFragment;
import com.kvenjoy.kdraw.b0;
import com.kvenjoy.kdraw.d0;
import com.kvenjoy.kdraw.machine.MachineFragment;
import com.kvenjoy.kdraw.picture.processor.ImageProcessor;
import com.kvenjoy.kdraw.w;
import java.io.IOException;
import org.json.JSONObject;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class PictureFragment extends BasicFragment {
    public static final String KEY_TYPE = "type";
    private Bitmap bitmap;
    private BottomSheetBehavior<View> bottomSheetBehavior;
    private ToggleButton btnMode;
    private Button btnParams;
    private Button btnPicture;
    private Button btnWrite;
    private androidx.activity.result.c<Intent> choosePictureLauncher;
    private FloatingActionButton floatingBtnEdit;
    private JSONObject params;
    private ImageView pictureView;
    private ImageProcessor processor;

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$clickButton$1(ImageProcessor imageProcessor) {
        this.processor = imageProcessor;
        process();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showChoosePicture$2(Bitmap bitmap) {
        Bitmap bitmap2 = this.bitmap;
        if (bitmap2 != null) {
            bitmap2.recycle();
        }
        this.bitmap = bitmap;
        this.processor.reset();
        process();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$showChoosePicture$3(DialogInterface dialogInterface, int i5) {
        if (i5 == -1) {
            this.choosePictureLauncher.a(new Intent("android.intent.action.PICK", MediaStore.Images.Media.EXTERNAL_CONTENT_URI));
        } else if (i5 == -2) {
            new CreateTextPicture(getActivity(), new w(3, this)).show();
        }
        dialogInterface.dismiss();
    }

    private void process() {
        Bitmap bitmap = this.bitmap;
        if (bitmap == null) {
            return;
        }
        this.pictureView.setImage(bitmap);
        this.pictureView.setProcessor(this.processor);
        this.pictureView.asyncProcess();
    }

    private void showChoosePicture() {
        AlertDialog.Builder builder = new AlertDialog.Builder(getActivity(), R.style.AlertDialogStyle);
        builder.setMessage(R.string.choose_picture);
        d0 d0Var = new d0(3, this);
        builder.setPositiveButton(R.string.import_from_file, d0Var);
        builder.setNegativeButton(R.string.create_text_pic, d0Var);
        builder.create().show();
    }

    @Override // com.kvenjoy.kdraw.BasicFragment
    public boolean onBack() {
        this.homeActivity.setContent(new ToolsFragment());
        return false;
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int i5;
        super.onCreate(bundle);
        if (getArguments() == null) {
            if (bundle == null) {
                i5 = 0;
            }
            ImageProcessor processor = ProcessorDialog.getProcessor(i5);
            this.processor = processor;
            processor.reset();
            this.choosePictureLauncher = registerForActivityResult(new b.c(), new s2.d(this));
        }
        bundle = getArguments();
        i5 = bundle.getInt(KEY_TYPE);
        ImageProcessor processor2 = ProcessorDialog.getProcessor(i5);
        this.processor = processor2;
        processor2.reset();
        this.choosePictureLauncher = registerForActivityResult(new b.c(), new s2.d(this));
    }

    @Override // com.kvenjoy.kdraw.BasicFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        final int i5 = 0;
        View viewInflate = layoutInflater.inflate(R.layout.fragment_picture, viewGroup, false);
        BottomSheetBehavior<View> bottomSheetBehaviorX = BottomSheetBehavior.x(viewInflate.findViewById(R.id.design_bottom_sheet1));
        this.bottomSheetBehavior = bottomSheetBehaviorX;
        bottomSheetBehaviorX.C(5);
        this.pictureView = (ImageView) viewInflate.findViewById(R.id.pictureView);
        FloatingActionButton floatingActionButton = (FloatingActionButton) viewInflate.findViewById(R.id.floatingBtnEdit);
        this.floatingBtnEdit = floatingActionButton;
        floatingActionButton.setOnClickListener(new View.OnClickListener(this) { // from class: com.kvenjoy.kdraw.picture.f

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ PictureFragment f2771c;

            {
                this.f2771c = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i6 = i5;
                PictureFragment pictureFragment = this.f2771c;
                switch (i6) {
                    case 0:
                        pictureFragment.clickButton(view);
                        break;
                    default:
                        pictureFragment.clickButton(view);
                        break;
                }
            }
        });
        this.pictureView.setListener(new BasicRenderView.Callback() { // from class: com.kvenjoy.kdraw.picture.PictureFragment.1
            @Override // com.kvenjoy.kdraw.BasicRenderView.Callback
            public void onEndFingerAction() {
                PictureFragment.this.floatingBtnEdit.o();
            }

            @Override // com.kvenjoy.kdraw.BasicRenderView.Callback
            public void onFingerAction() {
                PictureFragment.this.floatingBtnEdit.h();
                PictureFragment.this.bottomSheetBehavior.C(5);
            }

            @Override // com.kvenjoy.kdraw.BasicRenderView.Callback
            public void onProcessComplete() {
                PictureFragment.this.floatingBtnEdit.o();
            }
        });
        Button button = (Button) viewInflate.findViewById(R.id.btnImage);
        this.btnPicture = button;
        button.setOnClickListener(new View.OnClickListener(this) { // from class: com.kvenjoy.kdraw.picture.f

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ PictureFragment f2771c;

            {
                this.f2771c = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i6 = i5;
                PictureFragment pictureFragment = this.f2771c;
                switch (i6) {
                    case 0:
                        pictureFragment.clickButton(view);
                        break;
                    default:
                        pictureFragment.clickButton(view);
                        break;
                }
            }
        });
        Button button2 = (Button) viewInflate.findViewById(R.id.btnParams);
        this.btnParams = button2;
        button2.setOnClickListener(new b0(7, this));
        Button button3 = (Button) viewInflate.findViewById(R.id.btnWrite);
        this.btnWrite = button3;
        final int i6 = 1;
        button3.setOnClickListener(new View.OnClickListener(this) { // from class: com.kvenjoy.kdraw.picture.f

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ PictureFragment f2771c;

            {
                this.f2771c = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i62 = i6;
                PictureFragment pictureFragment = this.f2771c;
                switch (i62) {
                    case 0:
                        pictureFragment.clickButton(view);
                        break;
                    default:
                        pictureFragment.clickButton(view);
                        break;
                }
            }
        });
        ToggleButton toggleButton = (ToggleButton) viewInflate.findViewById(R.id.toggleButton);
        this.btnMode = toggleButton;
        toggleButton.setOnClickListener(new View.OnClickListener(this) { // from class: com.kvenjoy.kdraw.picture.f

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ PictureFragment f2771c;

            {
                this.f2771c = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i62 = i6;
                PictureFragment pictureFragment = this.f2771c;
                switch (i62) {
                    case 0:
                        pictureFragment.clickButton(view);
                        break;
                    default:
                        pictureFragment.clickButton(view);
                        break;
                }
            }
        });
        this.bottomSheetBehavior.C(4);
        return viewInflate;
    }

    @Override // com.kvenjoy.kdraw.BasicFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        Bitmap bitmap = this.bitmap;
        if (bitmap != null) {
            bitmap.recycle();
            this.bitmap = null;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        bundle.putInt(KEY_TYPE, ProcessorDialog.getProcessorIndex(this.processor));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clickButton(View view) {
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
        if (view == this.btnPicture) {
            showChoosePicture();
            return;
        }
        if (view == this.btnParams) {
            new ProcessorDialog(this.homeActivity, ProcessorDialog.getProcessorIndex(this.processor), new w(6, this)).show();
            return;
        }
        if (view != this.btnWrite) {
            ToggleButton toggleButton = this.btnMode;
            if (view == toggleButton) {
                this.pictureView.setHandMode(toggleButton.isChecked());
                return;
            }
            return;
        }
        if (this.homeActivity.getMachine() == null) {
            this.homeActivity.setContent(new MachineFragment());
            this.homeActivity.checkService();
        } else if (this.homeActivity.getMachine().isOfflinePrint() || this.homeActivity.getSender().isStreaming()) {
            Toast.makeText(getContext(), R.string.running, 0).show();
        } else {
            this.bottomSheetBehavior.C(5);
            createPaths(this.pictureView);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$onCreate$0(androidx.activity.result.a aVar) {
        Intent intent;
        if (aVar.f117a != -1 || (intent = aVar.f118c) == null) {
            return;
        }
        Bitmap bitmap = this.bitmap;
        if (bitmap != null) {
            bitmap.recycle();
            this.bitmap = null;
        }
        try {
            this.bitmap = MediaStore.Images.Media.getBitmap(this.homeActivity.getContentResolver(), intent.getData());
            this.processor.reset();
            process();
        } catch (IOException e5) {
            throw new RuntimeException(e5);
        }
    }
}
