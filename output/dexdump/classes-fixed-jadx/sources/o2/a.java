package o2;

import java.lang.reflect.Array;
import o2.l;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class a<T extends l<T>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final r2.a<T> f4097a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public T f4098b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public T f4099c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public T f4100d;

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(l lVar, float f) {
        r2.a<T> aVar = this.f4097a;
        int i5 = aVar.f4738c;
        if (i5 == 2) {
            T t = aVar.get(0);
            T t5 = aVar.get(1);
            lVar.set(t).scl(1.0f - f).add(this.f4098b.set(t5).scl(f));
            return;
        }
        if (i5 == 3) {
            T t6 = aVar.get(0);
            T t7 = aVar.get(1);
            T t8 = aVar.get(2);
            T t9 = this.f4098b;
            float f5 = 1.0f - f;
            lVar.set(t6).scl(f5 * f5).add(t9.set(t7).scl(f5 * 2.0f * f)).add(t9.set(t8).scl(f * f));
            return;
        }
        if (i5 == 4) {
            T t10 = aVar.get(0);
            T t11 = aVar.get(1);
            T t12 = aVar.get(2);
            T t13 = aVar.get(3);
            T t14 = this.f4098b;
            float f6 = 1.0f - f;
            float f7 = f6 * f6;
            float f8 = f * f;
            lVar.set(t10).scl(f7 * f6).add(t14.set(t11).scl(f7 * 3.0f * f)).add(t14.set(t12).scl(f6 * 3.0f * f8)).add(t14.set(t13).scl(f8 * f));
        }
    }

    public a(T... tArr) {
        r2.a<T> aVar = new r2.a<>();
        this.f4097a = aVar;
        int length = tArr.length;
        if (length >= 2 && length <= 4) {
            if (this.f4098b == null) {
                this.f4098b = (T) tArr[0].cpy();
            }
            if (this.f4099c == null) {
                this.f4099c = (T) tArr[0].cpy();
            }
            if (this.f4100d == null) {
                this.f4100d = (T) tArr[0].cpy();
            }
            T[] tArr2 = aVar.f4737a;
            int i5 = aVar.f4738c;
            for (int i6 = 0; i6 < i5; i6++) {
                tArr2[i6] = null;
            }
            aVar.f4738c = 0;
            Object[] objArr = (T[]) aVar.f4737a;
            int i7 = length + 0;
            int length2 = objArr.length;
            Object obj = objArr;
            if (i7 > length2) {
                int iMax = Math.max(8, (int) (i7 * 1.75f));
                T[] tArr3 = aVar.f4737a;
                T[] tArr4 = (T[]) ((Object[]) Array.newInstance(tArr3.getClass().getComponentType(), iMax));
                System.arraycopy(tArr3, 0, tArr4, 0, Math.min(aVar.f4738c, tArr4.length));
                aVar.f4737a = tArr4;
                obj = tArr4;
            }
            System.arraycopy(tArr, 0, obj, aVar.f4738c, length);
            aVar.f4738c += length;
            return;
        }
        throw new RuntimeException("Only first, second and third degree Bezier curves are supported.");
    }
}
