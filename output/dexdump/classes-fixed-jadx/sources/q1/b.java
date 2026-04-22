package q1;

import android.content.Context;
import android.view.SubMenu;
import androidx.appcompat.view.menu.h;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class b extends androidx.appcompat.view.menu.f {
    public final int A;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final Class<?> f4470z;

    public b(Context context, Class<?> cls, int i5) {
        super(context);
        this.f4470z = cls;
        this.A = i5;
    }

    @Override // androidx.appcompat.view.menu.f, android.view.Menu
    public final SubMenu addSubMenu(int i5, int i6, int i7, CharSequence charSequence) {
        throw new UnsupportedOperationException(this.f4470z.getSimpleName().concat(" does not support submenus"));
    }

    @Override // androidx.appcompat.view.menu.f
    public final h a(int i5, int i6, int i7, CharSequence charSequence) {
        int size = size() + 1;
        int i8 = this.A;
        if (size <= i8) {
            w();
            h hVarA = super.a(i5, i6, i7, charSequence);
            hVarA.f460x = (hVarA.f460x & (-5)) | 4;
            v();
            return hVarA;
        }
        String simpleName = this.f4470z.getSimpleName();
        StringBuilder sb = new StringBuilder("Maximum number of items supported by ");
        sb.append(simpleName);
        sb.append(" is ");
        sb.append(i8);
        sb.append(". Limit can be checked with ");
        throw new IllegalArgumentException(androidx.activity.b.m(sb, simpleName, "#getMaxItemCount()"));
    }
}
