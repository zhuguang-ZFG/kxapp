package s2;

import android.widget.RadioGroup;
import com.kvenjoy.kdraw.draw.DrawFragment;
import com.kvenjoy.kdraw.draw.PaintView;
import com.kvenjoy.kdraw.editor.CloudSettingsDialog;
import com.kvenjoy.kdraw.editor.FontEditorHomeActivity;
import com.kvenjoy.kdraw.font.FontLocation;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final /* synthetic */ class c implements PaintView.Listener, CloudSettingsDialog.OnSetListener {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f4820c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f4821d;

    public /* synthetic */ c(Object obj, Object obj2) {
        this.f4820c = obj;
        this.f4821d = obj2;
    }

    @Override // com.kvenjoy.kdraw.editor.CloudSettingsDialog.OnSetListener
    public final void onSet() {
        ((FontEditorHomeActivity) this.f4820c).lambda$loadFont$7((FontLocation) this.f4821d);
    }

    @Override // com.kvenjoy.kdraw.draw.PaintView.Listener
    public final void onTouching(boolean z5) {
        ((DrawFragment) this.f4820c).lambda$onCreateView$2((RadioGroup) this.f4821d, z5);
    }
}
