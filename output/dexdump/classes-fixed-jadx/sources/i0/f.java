package i0;

import android.content.ClipDescription;
import android.net.Uri;
import android.os.Build;
import android.view.inputmethod.InputContentInfo;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f3411a;

    public static final class a implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final InputContentInfo f3412a;

        public a(Uri uri, ClipDescription clipDescription, Uri uri2) {
            this.f3412a = new InputContentInfo(uri, clipDescription, uri2);
        }

        public a(Object obj) {
            this.f3412a = (InputContentInfo) obj;
        }

        @Override // i0.f.c
        public final ClipDescription a() {
            return this.f3412a.getDescription();
        }

        @Override // i0.f.c
        public final Object b() {
            return this.f3412a;
        }

        @Override // i0.f.c
        public final Uri c() {
            return this.f3412a.getContentUri();
        }

        @Override // i0.f.c
        public final void d() {
            this.f3412a.requestPermission();
        }

        @Override // i0.f.c
        public final Uri e() {
            return this.f3412a.getLinkUri();
        }
    }

    public static final class b implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Uri f3413a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final ClipDescription f3414b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Uri f3415c;

        public b(Uri uri, ClipDescription clipDescription, Uri uri2) {
            this.f3413a = uri;
            this.f3414b = clipDescription;
            this.f3415c = uri2;
        }

        @Override // i0.f.c
        public final ClipDescription a() {
            return this.f3414b;
        }

        @Override // i0.f.c
        public final Object b() {
            return null;
        }

        @Override // i0.f.c
        public final Uri c() {
            return this.f3413a;
        }

        @Override // i0.f.c
        public final void d() {
        }

        @Override // i0.f.c
        public final Uri e() {
            return this.f3415c;
        }
    }

    public interface c {
        ClipDescription a();

        Object b();

        Uri c();

        void d();

        Uri e();
    }

    public f(Uri uri, ClipDescription clipDescription, Uri uri2) {
        this.f3411a = Build.VERSION.SDK_INT >= 25 ? new a(uri, clipDescription, uri2) : new b(uri, clipDescription, uri2);
    }

    public f(a aVar) {
        this.f3411a = aVar;
    }
}
