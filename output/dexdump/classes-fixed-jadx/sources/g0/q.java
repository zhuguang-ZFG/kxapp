package g0;

import android.text.TextUtils;
import android.view.View;
import com.kvenjoy.kdraw.R;
import g0.p;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class q extends p.b<CharSequence> {
    public q() {
        super(R.id.tag_state_description, CharSequence.class, 64, 30);
    }

    @Override // g0.p.b
    public final CharSequence a(View view) {
        return view.getStateDescription();
    }

    @Override // g0.p.b
    public final void b(View view, CharSequence charSequence) {
        view.setStateDescription(charSequence);
    }

    @Override // g0.p.b
    public final boolean e(CharSequence charSequence, CharSequence charSequence2) {
        return !TextUtils.equals(charSequence, charSequence2);
    }
}
