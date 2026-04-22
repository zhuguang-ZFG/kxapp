package android.net.connectivity.org.chromium.base;

import android.net.connectivity.org.chromium.base.annotations.JNINamespace;
import android.net.connectivity.org.chromium.base.library_loader.LibraryLoader;
import android.net.connectivity.org.chromium.build.annotations.MainDex;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes05.fixed.dex */
@JNINamespace("base::android")
@MainDex
public class FeatureList {
    private static boolean sTestCanUseDefaults;
    private static TestValues sTestFeatures;

    public interface Natives {
        boolean isInitialized();
    }

    public static class TestValues {
        private Map<String, Boolean> mFeatureFlags = new HashMap();
        private Map<String, String> mFieldTrialParams = new HashMap();

        public void setFeatureFlagsOverride(Map<String, Boolean> featureFlags) {
            this.mFeatureFlags = featureFlags;
        }

        public void addFeatureFlagOverride(String featureName, boolean testValue) {
            this.mFeatureFlags.put(featureName, Boolean.valueOf(testValue));
        }

        public void addFieldTrialParamOverride(String featureName, String paramName, String testValue) {
            this.mFieldTrialParams.put(makeKey(featureName, paramName), testValue);
        }

        Boolean getFeatureFlagOverride(String featureName) {
            return this.mFeatureFlags.get(featureName);
        }

        String getFieldTrialParamOverride(String featureName, String paramName) {
            return this.mFieldTrialParams.get(makeKey(featureName, paramName));
        }

        private static String makeKey(String featureName, String paramName) {
            return featureName + ":" + paramName;
        }
    }

    private FeatureList() {
    }

    public static boolean isInitialized() {
        return hasTestFeatures() || isNativeInitialized();
    }

    public static boolean isNativeInitialized() {
        if (LibraryLoader.getInstance().isInitialized()) {
            return FeatureListJni.get().isInitialized();
        }
        return false;
    }

    public static void setTestCanUseDefaultsForTesting() {
        sTestCanUseDefaults = true;
    }

    public static void resetTestCanUseDefaultsForTesting() {
        sTestCanUseDefaults = false;
    }

    public static void setTestFeatures(Map<String, Boolean> testFeatures) {
        if (testFeatures == null) {
            setTestValues(null);
            return;
        }
        TestValues testValues = new TestValues();
        testValues.setFeatureFlagsOverride(testFeatures);
        setTestValues(testValues);
    }

    public static void setTestValues(TestValues testFeatures) {
        sTestFeatures = testFeatures;
    }

    public static boolean hasTestFeatures() {
        return sTestFeatures != null;
    }

    public static boolean hasTestFeature(String featureName) {
        return hasTestFeatures() && sTestFeatures.mFeatureFlags.containsKey(featureName);
    }

    public static Boolean getTestValueForFeature(String featureName) {
        if (hasTestFeatures()) {
            Boolean override = sTestFeatures.getFeatureFlagOverride(featureName);
            if (override != null) {
                return override;
            }
            if (!sTestCanUseDefaults) {
                throw new IllegalArgumentException("No test value configured for " + featureName + " and native is not available to provide a default value. Use @EnableFeatures or @DisableFeatures to provide test values for the flag.");
            }
            return null;
        }
        return null;
    }

    public static String getTestValueForFieldTrialParam(String featureName, String paramName) {
        String override;
        if (hasTestFeatures() && (override = sTestFeatures.getFieldTrialParamOverride(featureName, paramName)) != null) {
            return override;
        }
        return null;
    }
}
