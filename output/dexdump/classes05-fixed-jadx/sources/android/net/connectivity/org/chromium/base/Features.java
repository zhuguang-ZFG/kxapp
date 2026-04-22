package android.net.connectivity.org.chromium.base;

import android.net.connectivity.org.chromium.base.annotations.JNINamespace;
import android.net.connectivity.org.chromium.build.annotations.MainDex;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes05.fixed.dex */
@JNINamespace("base::android")
@MainDex
public abstract class Features {
    private final String mName;

    interface Natives {
        boolean getFieldTrialParamByFeatureAsBoolean(long j, String str, boolean z);

        boolean isEnabled(long j);
    }

    protected abstract long getFeaturePointer();

    protected Features(String name) {
        this.mName = name;
    }

    public String getName() {
        return this.mName;
    }

    public boolean isEnabled() {
        Boolean testValue = FeatureList.getTestValueForFeature(getName());
        return testValue != null ? testValue.booleanValue() : FeaturesJni.get().isEnabled(getFeaturePointer());
    }

    public boolean getFieldTrialParamByFeatureAsBoolean(String paramName, boolean defaultValue) {
        return FeaturesJni.get().getFieldTrialParamByFeatureAsBoolean(getFeaturePointer(), paramName, defaultValue);
    }
}
