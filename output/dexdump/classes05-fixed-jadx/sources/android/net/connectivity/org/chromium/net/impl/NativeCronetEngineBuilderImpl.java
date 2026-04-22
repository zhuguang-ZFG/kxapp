package android.net.connectivity.org.chromium.net.impl;

import android.content.Context;
import android.net.http.ExperimentalHttpEngine;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes05.fixed.dex */
public class NativeCronetEngineBuilderImpl extends CronetEngineBuilderImpl {
    public NativeCronetEngineBuilderImpl(Context context) {
        super(context);
    }

    @Override // android.net.http.IHttpEngineBuilder
    public ExperimentalHttpEngine build() {
        if (getUserAgent() == null) {
            setUserAgent(getDefaultUserAgent());
        }
        ExperimentalHttpEngine builder = new CronetUrlRequestContext(this);
        this.mMockCertVerifier = 0L;
        return builder;
    }
}
