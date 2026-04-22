package com.kvenjoy.kdraw;

import android.graphics.Bitmap;
import com.kvenjoy.kdraw.LoginDialog;
import com.kvenjoy.kdraw.editor.NewFontDialog;
import com.kvenjoy.kdraw.font.FontFragment;
import com.kvenjoy.kdraw.font.NetGcodeFont;
import com.kvenjoy.kdraw.gcode.GcodeCreaterDialog;
import com.kvenjoy.kdraw.gcode.ProgressHttpEntityWrapper;
import com.kvenjoy.kdraw.gcode.UploadEspTask2;
import com.kvenjoy.kdraw.machine.ControllerView;
import com.kvenjoy.kdraw.machine.MachineFragment;
import com.kvenjoy.kdraw.net.NetUtils;
import com.kvenjoy.kdraw.picture.CreateTextPicture;
import com.kvenjoy.kdraw.picture.PictureFragment;
import com.kvenjoy.kdraw.picture.ProcessorDialog;
import com.kvenjoy.kdraw.picture.processor.ImageProcessor;
import k4.n;
import org.json.JSONObject;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final /* synthetic */ class w implements NetUtils.DataCallback, NetUtils.JsonCallback, CreateTextPicture.Callback, androidx.activity.result.b, NewFontDialog.Callback, LoginDialog.Callback, ProgressHttpEntityWrapper.ProgressCallback, ControllerView.ClickListener, ProcessorDialog.Callback, n.b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f2836c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f2837d;

    public /* synthetic */ w(int i5, Object obj) {
        this.f2836c = i5;
        this.f2837d = obj;
    }

    @Override // androidx.activity.result.b
    public void a(Object obj) {
        int i5 = this.f2836c;
        Object obj2 = this.f2837d;
        switch (i5) {
            case 0:
                ((SplashActivity) obj2).lambda$onCreate$1((androidx.activity.result.a) obj);
                break;
            default:
                ((VersionUpdate) obj2).lambda$checkUpdate$0((androidx.activity.result.a) obj);
                break;
        }
    }

    @Override // com.kvenjoy.kdraw.editor.NewFontDialog.Callback
    public void create(com.kvenjoy.drawsoft.lib.font.c cVar) {
        ((FontFragment) this.f2837d).lambda$clickNewFont$9(cVar);
    }

    @Override // com.kvenjoy.kdraw.net.NetUtils.DataCallback
    public void httpCallback(Object obj) {
        int i5 = this.f2836c;
        Object obj2 = this.f2837d;
        switch (i5) {
            case 0:
                ((LoginActivity) obj2).lambda$getNotice$9(obj);
                break;
            default:
                ((NetGcodeFont) obj2).lambda$loadPreviewImage$1(obj);
                break;
        }
    }

    @Override // com.kvenjoy.kdraw.net.NetUtils.JsonCallback
    public void httpCallback(JSONObject jSONObject) {
        ((LoginDialog) this.f2837d).lambda$clickLogin$1(jSONObject);
    }

    @Override // com.kvenjoy.kdraw.machine.ControllerView.ClickListener
    public void onClick(ControllerView.Button button) {
        ((MachineFragment) this.f2837d).clickController(button);
    }

    @Override // com.kvenjoy.kdraw.picture.CreateTextPicture.Callback
    public void onCreateText(Bitmap bitmap) {
        ((PictureFragment) this.f2837d).lambda$showChoosePicture$2(bitmap);
    }

    @Override // com.kvenjoy.kdraw.LoginDialog.Callback
    public void onLoginSuccess() {
        ((GcodeCreaterDialog) this.f2837d).lambda$clickLogin$0();
    }

    @Override // com.kvenjoy.kdraw.picture.ProcessorDialog.Callback
    public void onSetProcessor(ImageProcessor imageProcessor) {
        ((PictureFragment) this.f2837d).lambda$clickButton$1(imageProcessor);
    }

    @Override // com.kvenjoy.kdraw.gcode.ProgressHttpEntityWrapper.ProgressCallback
    public void progress(float f, float f5) {
        ((UploadEspTask2) this.f2837d).onProgress(f, f5);
    }
}
