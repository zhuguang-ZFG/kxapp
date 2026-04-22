package android.net.connectivity.org.chromium.base.library_loader;

import android.net.connectivity.org.chromium.base.library_loader.Linker;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes05.fixed.dex */
class LinkerJni implements Linker.Natives {
    private static native void nativeFindMemoryRegionAtRandomAddress(Linker.LibInfo libInfo);

    private static native boolean nativeFindRegionReservedByWebViewZygote(Linker.LibInfo libInfo);

    private static native int nativeGetRelroSharingResult();

    private static native boolean nativeLoadLibrary(String str, Linker.LibInfo libInfo, boolean z);

    private static native void nativeReserveMemoryForLibrary(Linker.LibInfo libInfo);

    private static native boolean nativeUseRelros(long j, Linker.LibInfo libInfo);

    LinkerJni() {
    }

    @Override // android.net.connectivity.org.chromium.base.library_loader.Linker.Natives
    public void findMemoryRegionAtRandomAddress(Linker.LibInfo libInfo) {
        nativeFindMemoryRegionAtRandomAddress(libInfo);
    }

    @Override // android.net.connectivity.org.chromium.base.library_loader.Linker.Natives
    public void reserveMemoryForLibrary(Linker.LibInfo libInfo) {
        nativeReserveMemoryForLibrary(libInfo);
    }

    @Override // android.net.connectivity.org.chromium.base.library_loader.Linker.Natives
    public boolean findRegionReservedByWebViewZygote(Linker.LibInfo libInfo) {
        return nativeFindRegionReservedByWebViewZygote(libInfo);
    }

    @Override // android.net.connectivity.org.chromium.base.library_loader.Linker.Natives
    public boolean loadLibrary(String libFilePath, Linker.LibInfo libInfo, boolean spawnRelroRegion) {
        return nativeLoadLibrary(libFilePath, libInfo, spawnRelroRegion);
    }

    @Override // android.net.connectivity.org.chromium.base.library_loader.Linker.Natives
    public boolean useRelros(long localLoadAddress, Linker.LibInfo remoteLibInfo) {
        return nativeUseRelros(localLoadAddress, remoteLibInfo);
    }

    @Override // android.net.connectivity.org.chromium.base.library_loader.Linker.Natives
    public int getRelroSharingResult() {
        return nativeGetRelroSharingResult();
    }

    public static void reportDlopenExtTime(long millis) {
        Linker.reportDlopenExtTime(millis);
    }

    public static void reportIteratePhdrTime(long millis) {
        Linker.reportIteratePhdrTime(millis);
    }
}
