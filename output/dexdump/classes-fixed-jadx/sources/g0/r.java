package g0;

import android.view.View;
import com.kvenjoy.kdraw.R;
import g0.p;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class r extends p.b<Boolean> {
    @Override // g0.p.b
    public final Boolean a(View view) {
        return Boolean.valueOf(view.isAccessibilityHeading());
    }

    public r() {
        super(R.id.tag_accessibility_heading, Boolean.class, 0, 28);
    }

    @Override // g0.p.b
    public final void b(View view, Boolean bool) {
        view.setAccessibilityHeading(bool.booleanValue());
    }

    @Override // g0.p.b
    public final boolean e(Boolean bool, Boolean bool2) {
        Boolean bool3 = bool;
        Boolean bool4 = bool2;
        return !((bool3 == null ? false : bool3.booleanValue()) == (bool4 == null ? false : bool4.booleanValue()));
    }
}
