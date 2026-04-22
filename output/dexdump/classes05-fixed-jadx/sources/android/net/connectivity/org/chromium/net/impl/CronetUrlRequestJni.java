package android.net.connectivity.org.chromium.net.impl;

import android.net.connectivity.org.chromium.base.JniStaticTestMocker;
import android.net.connectivity.org.chromium.base.NativeLibraryLoadedStatus;
import android.net.connectivity.org.chromium.base.natives.GEN_JNI;
import android.net.connectivity.org.chromium.net.impl.CronetUrlRequest;
import android.net.connectivity.org.chromium.net.impl.VersionSafeCallbacks;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes05.fixed.dex */
class CronetUrlRequestJni implements CronetUrlRequest.Natives {
    public static final JniStaticTestMocker<CronetUrlRequest.Natives> TEST_HOOKS = new JniStaticTestMocker<CronetUrlRequest.Natives>() { // from class: android.net.connectivity.org.chromium.net.impl.CronetUrlRequestJni.1
        @Override // android.net.connectivity.org.chromium.base.JniStaticTestMocker
        public void setInstanceForTesting(CronetUrlRequest.Natives instance) {
            throw new RuntimeException("Tried to set a JNI mock when mocks aren't enabled!");
        }
    };
    private static CronetUrlRequest.Natives testInstance;

    CronetUrlRequestJni() {
    }

    @Override // android.net.connectivity.org.chromium.net.impl.CronetUrlRequest.Natives
    public long createRequestAdapter(CronetUrlRequest caller, long urlRequestContextAdapter, String url, int priority, boolean disableCache, boolean disableConnectionMigration, boolean trafficStatsTagSet, int trafficStatsTag, boolean trafficStatsUidSet, int trafficStatsUid, int idempotency, long networkHandle) {
        return GEN_JNI.android_net_connectivity_org_chromium_net_impl_CronetUrlRequest_createRequestAdapter(caller, urlRequestContextAdapter, url, priority, disableCache, disableConnectionMigration, trafficStatsTagSet, trafficStatsTag, trafficStatsUidSet, trafficStatsUid, idempotency, networkHandle);
    }

    @Override // android.net.connectivity.org.chromium.net.impl.CronetUrlRequest.Natives
    public boolean setHttpMethod(long nativePtr, CronetUrlRequest caller, String method) {
        return GEN_JNI.android_net_connectivity_org_chromium_net_impl_CronetUrlRequest_setHttpMethod(nativePtr, caller, method);
    }

    @Override // android.net.connectivity.org.chromium.net.impl.CronetUrlRequest.Natives
    public boolean addRequestHeader(long nativePtr, CronetUrlRequest caller, String name, String value) {
        return GEN_JNI.android_net_connectivity_org_chromium_net_impl_CronetUrlRequest_addRequestHeader(nativePtr, caller, name, value);
    }

    @Override // android.net.connectivity.org.chromium.net.impl.CronetUrlRequest.Natives
    public void start(long nativePtr, CronetUrlRequest caller) {
        GEN_JNI.android_net_connectivity_org_chromium_net_impl_CronetUrlRequest_start(nativePtr, caller);
    }

    @Override // android.net.connectivity.org.chromium.net.impl.CronetUrlRequest.Natives
    public void followDeferredRedirect(long nativePtr, CronetUrlRequest caller) {
        GEN_JNI.android_net_connectivity_org_chromium_net_impl_CronetUrlRequest_followDeferredRedirect(nativePtr, caller);
    }

    @Override // android.net.connectivity.org.chromium.net.impl.CronetUrlRequest.Natives
    public boolean readData(long nativePtr, CronetUrlRequest caller, ByteBuffer byteBuffer, int position, int capacity) {
        return GEN_JNI.android_net_connectivity_org_chromium_net_impl_CronetUrlRequest_readData(nativePtr, caller, byteBuffer, position, capacity);
    }

    @Override // android.net.connectivity.org.chromium.net.impl.CronetUrlRequest.Natives
    public void destroy(long nativePtr, CronetUrlRequest caller, boolean sendOnCanceled) {
        GEN_JNI.android_net_connectivity_org_chromium_net_impl_CronetUrlRequest_destroy(nativePtr, caller, sendOnCanceled);
    }

    @Override // android.net.connectivity.org.chromium.net.impl.CronetUrlRequest.Natives
    public void getStatus(long nativePtr, CronetUrlRequest caller, VersionSafeCallbacks.UrlRequestStatusListener listener) {
        GEN_JNI.android_net_connectivity_org_chromium_net_impl_CronetUrlRequest_getStatus(nativePtr, caller, listener);
    }

    public static CronetUrlRequest.Natives get() {
        NativeLibraryLoadedStatus.checkLoaded();
        return new CronetUrlRequestJni();
    }
}
