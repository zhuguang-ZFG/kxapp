package b;

import android.annotation.SuppressLint;
import android.content.Intent;
import androidx.activity.ComponentActivity;
import java.util.Map;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public abstract class a<I, O> {

    /* JADX INFO: renamed from: b.a$a, reason: collision with other inner class name */
    public static final class C0016a<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @SuppressLint({"UnknownNullness"})
        public final T f1899a;

        /* JADX WARN: Multi-variable type inference failed */
        public C0016a(@SuppressLint({"UnknownNullness"}) Map map) {
            this.f1899a = map;
        }
    }

    public abstract Intent a(@SuppressLint({"UnknownNullness"}) Object obj);

    public C0016a b(ComponentActivity componentActivity, @SuppressLint({"UnknownNullness"}) Object obj) {
        return null;
    }

    @SuppressLint({"UnknownNullness"})
    public abstract Object c(Intent intent, int i5);
}
