package k0;

import android.content.Context;
import android.view.LayoutInflater;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public abstract class c extends a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f3553i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f3554j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final LayoutInflater f3555k;

    @Deprecated
    public c(Context context, int i5) {
        super(context);
        this.f3554j = i5;
        this.f3553i = i5;
        this.f3555k = (LayoutInflater) context.getSystemService("layout_inflater");
    }
}
