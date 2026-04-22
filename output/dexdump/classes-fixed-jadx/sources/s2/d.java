package s2;

import com.kvenjoy.kdraw.draw.DrawFragment;
import com.kvenjoy.kdraw.gcode.GcodeCreaterDialog;
import com.kvenjoy.kdraw.gcode.UploadEspTask;
import com.kvenjoy.kdraw.machine.KeepAvailableTicker;
import com.kvenjoy.kdraw.net.NetUtils;
import com.kvenjoy.kdraw.net.ProgressMultipartRequestBody;
import com.kvenjoy.kdraw.picture.PictureFragment;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final /* synthetic */ class d implements GcodeCreaterDialog.Callback, ProgressMultipartRequestBody.ProgressListener, NetUtils.JsonCallback, NetUtils.DataCallback, androidx.activity.result.b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f4822c;

    public /* synthetic */ d(Object obj) {
        this.f4822c = obj;
    }

    @Override // androidx.activity.result.b
    public final void a(Object obj) {
        ((PictureFragment) this.f4822c).lambda$onCreate$0((androidx.activity.result.a) obj);
    }

    @Override // com.kvenjoy.kdraw.net.NetUtils.DataCallback
    public final void httpCallback(Object obj) {
        NetUtils.lambda$getCloudId$1((NetUtils.DataCallback) this.f4822c, obj);
    }

    @Override // com.kvenjoy.kdraw.net.NetUtils.JsonCallback
    public final void httpCallback(JSONObject jSONObject) {
        ((KeepAvailableTicker) this.f4822c).lambda$tick$0(jSONObject);
    }

    @Override // com.kvenjoy.kdraw.gcode.GcodeCreaterDialog.Callback
    public final void onComplete(List list) {
        ((DrawFragment) this.f4822c).lambda$createPaths$4(list);
    }

    @Override // com.kvenjoy.kdraw.net.ProgressMultipartRequestBody.ProgressListener
    public final void onProgress(long j5, long j6) {
        ((UploadEspTask) this.f4822c).onProgress(j5, j6);
    }
}
