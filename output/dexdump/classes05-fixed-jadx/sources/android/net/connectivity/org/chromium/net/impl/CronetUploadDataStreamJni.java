package android.net.connectivity.org.chromium.net.impl;

import android.net.connectivity.org.chromium.base.JniStaticTestMocker;
import android.net.connectivity.org.chromium.base.NativeLibraryLoadedStatus;
import android.net.connectivity.org.chromium.base.natives.GEN_JNI;
import android.net.connectivity.org.chromium.net.impl.CronetUploadDataStream;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes05.fixed.dex */
class CronetUploadDataStreamJni implements CronetUploadDataStream.Natives {
    public static final JniStaticTestMocker<CronetUploadDataStream.Natives> TEST_HOOKS = new JniStaticTestMocker<CronetUploadDataStream.Natives>() { // from class: android.net.connectivity.org.chromium.net.impl.CronetUploadDataStreamJni.1
        @Override // android.net.connectivity.org.chromium.base.JniStaticTestMocker
        public void setInstanceForTesting(CronetUploadDataStream.Natives instance) {
            throw new RuntimeException("Tried to set a JNI mock when mocks aren't enabled!");
        }
    };
    private static CronetUploadDataStream.Natives testInstance;

    CronetUploadDataStreamJni() {
    }

    @Override // android.net.connectivity.org.chromium.net.impl.CronetUploadDataStream.Natives
    public long attachUploadDataToRequest(CronetUploadDataStream caller, long urlRequestAdapter, long length) {
        return GEN_JNI.android_net_connectivity_org_chromium_net_impl_CronetUploadDataStream_attachUploadDataToRequest(caller, urlRequestAdapter, length);
    }

    @Override // android.net.connectivity.org.chromium.net.impl.CronetUploadDataStream.Natives
    public long createAdapterForTesting(CronetUploadDataStream caller) {
        return GEN_JNI.android_net_connectivity_org_chromium_net_impl_CronetUploadDataStream_createAdapterForTesting(caller);
    }

    @Override // android.net.connectivity.org.chromium.net.impl.CronetUploadDataStream.Natives
    public long createUploadDataStreamForTesting(CronetUploadDataStream caller, long length, long adapter) {
        return GEN_JNI.android_net_connectivity_org_chromium_net_impl_CronetUploadDataStream_createUploadDataStreamForTesting(caller, length, adapter);
    }

    @Override // android.net.connectivity.org.chromium.net.impl.CronetUploadDataStream.Natives
    public void onReadSucceeded(long nativePtr, CronetUploadDataStream caller, int bytesRead, boolean finalChunk) {
        GEN_JNI.android_net_connectivity_org_chromium_net_impl_CronetUploadDataStream_onReadSucceeded(nativePtr, caller, bytesRead, finalChunk);
    }

    @Override // android.net.connectivity.org.chromium.net.impl.CronetUploadDataStream.Natives
    public void onRewindSucceeded(long nativePtr, CronetUploadDataStream caller) {
        GEN_JNI.android_net_connectivity_org_chromium_net_impl_CronetUploadDataStream_onRewindSucceeded(nativePtr, caller);
    }

    @Override // android.net.connectivity.org.chromium.net.impl.CronetUploadDataStream.Natives
    public void destroy(long nativePtr) {
        GEN_JNI.android_net_connectivity_org_chromium_net_impl_CronetUploadDataStream_destroy(nativePtr);
    }

    public static CronetUploadDataStream.Natives get() {
        NativeLibraryLoadedStatus.checkLoaded();
        return new CronetUploadDataStreamJni();
    }
}
