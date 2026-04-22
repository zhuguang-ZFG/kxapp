package android.net.connectivity.org.chromium.net.impl;

import android.net.connectivity.org.chromium.net.impl.CronetLogger;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes05.fixed.dex */
public final class NoOpLogger extends CronetLogger {
    @Override // android.net.connectivity.org.chromium.net.impl.CronetLogger
    public void logCronetEngineCreation(int cronetEngineId, CronetLogger.CronetEngineBuilderInfo engineBuilderInfo, CronetLogger.CronetVersion version, CronetLogger.CronetSource source) {
    }

    @Override // android.net.connectivity.org.chromium.net.impl.CronetLogger
    public void logCronetTrafficInfo(int cronetEngineId, CronetLogger.CronetTrafficInfo trafficInfo) {
    }
}
