package b;

import android.content.Intent;
import androidx.activity.ComponentActivity;
import b.a;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class b extends a<String[], Map<String, Boolean>> {
    @Override // b.a
    public final Object c(Intent intent, int i5) {
        if (i5 == -1 && intent != null) {
            String[] stringArrayExtra = intent.getStringArrayExtra("androidx.activity.result.contract.extra.PERMISSIONS");
            int[] intArrayExtra = intent.getIntArrayExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS");
            if (intArrayExtra != null && stringArrayExtra != null) {
                HashMap map = new HashMap();
                int length = stringArrayExtra.length;
                for (int i6 = 0; i6 < length; i6++) {
                    map.put(stringArrayExtra[i6], Boolean.valueOf(intArrayExtra[i6] == 0));
                }
                return map;
            }
        }
        return Collections.emptyMap();
    }

    @Override // b.a
    public final Intent a(Object obj) {
        return new Intent("androidx.activity.result.contract.action.REQUEST_PERMISSIONS").putExtra("androidx.activity.result.contract.extra.PERMISSIONS", (String[]) obj);
    }

    @Override // b.a
    public final a.C0016a b(ComponentActivity componentActivity, Object obj) {
        String[] strArr = (String[]) obj;
        if (strArr == null || strArr.length == 0) {
            return new a.C0016a(Collections.emptyMap());
        }
        n.b bVar = new n.b();
        boolean z5 = true;
        for (String str : strArr) {
            boolean z6 = x.a.a(componentActivity, str) == 0;
            bVar.put(str, Boolean.valueOf(z6));
            if (!z6) {
                z5 = false;
            }
        }
        if (z5) {
            return new a.C0016a(bVar);
        }
        return null;
    }
}
