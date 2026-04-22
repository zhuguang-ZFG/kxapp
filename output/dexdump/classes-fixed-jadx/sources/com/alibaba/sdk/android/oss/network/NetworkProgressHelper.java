package com.alibaba.sdk.android.oss.network;

import java.io.InputStream;
import k4.r;
import k4.u;
import k4.z;
import o4.f;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class NetworkProgressHelper {
    public static ProgressTouchableRequestBody addProgressRequestBody(InputStream inputStream, long j5, String str, ExecutionContext executionContext) {
        return new ProgressTouchableRequestBody(inputStream, j5, str, executionContext);
    }

    public static u addProgressResponseListener(u uVar, final ExecutionContext executionContext) {
        uVar.getClass();
        u.b bVar = new u.b(uVar);
        bVar.f.add(new r() { // from class: com.alibaba.sdk.android.oss.network.NetworkProgressHelper.1
            @Override // k4.r
            public z intercept(r.a aVar) {
                z zVarA = ((f) aVar).a(((f) aVar).f4156e);
                z.a aVar2 = new z.a(zVarA);
                aVar2.f3792g = new ProgressTouchableResponseBody(zVarA.f3780h, executionContext);
                return aVar2.a();
            }
        });
        return new u(bVar);
    }
}
