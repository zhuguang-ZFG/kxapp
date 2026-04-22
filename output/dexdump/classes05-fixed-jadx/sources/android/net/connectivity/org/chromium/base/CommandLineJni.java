package android.net.connectivity.org.chromium.base;

import android.net.connectivity.org.chromium.base.CommandLine;
import android.net.connectivity.org.chromium.base.natives.GEN_JNI;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes05.fixed.dex */
class CommandLineJni implements CommandLine.Natives {
    public static final JniStaticTestMocker<CommandLine.Natives> TEST_HOOKS = new JniStaticTestMocker<CommandLine.Natives>() { // from class: android.net.connectivity.org.chromium.base.CommandLineJni.1
        @Override // android.net.connectivity.org.chromium.base.JniStaticTestMocker
        public void setInstanceForTesting(CommandLine.Natives instance) {
            throw new RuntimeException("Tried to set a JNI mock when mocks aren't enabled!");
        }
    };
    private static CommandLine.Natives testInstance;

    CommandLineJni() {
    }

    @Override // android.net.connectivity.org.chromium.base.CommandLine.Natives
    public void init(String[] args) {
        GEN_JNI.android_net_connectivity_org_chromium_base_CommandLine_init(args);
    }

    @Override // android.net.connectivity.org.chromium.base.CommandLine.Natives
    public boolean hasSwitch(String switchString) {
        return GEN_JNI.android_net_connectivity_org_chromium_base_CommandLine_hasSwitch(switchString);
    }

    @Override // android.net.connectivity.org.chromium.base.CommandLine.Natives
    public String getSwitchValue(String switchString) {
        return GEN_JNI.android_net_connectivity_org_chromium_base_CommandLine_getSwitchValue(switchString);
    }

    @Override // android.net.connectivity.org.chromium.base.CommandLine.Natives
    public String[] getSwitchesFlattened() {
        return GEN_JNI.android_net_connectivity_org_chromium_base_CommandLine_getSwitchesFlattened();
    }

    @Override // android.net.connectivity.org.chromium.base.CommandLine.Natives
    public void appendSwitch(String switchString) {
        GEN_JNI.android_net_connectivity_org_chromium_base_CommandLine_appendSwitch(switchString);
    }

    @Override // android.net.connectivity.org.chromium.base.CommandLine.Natives
    public void appendSwitchWithValue(String switchString, String value) {
        GEN_JNI.android_net_connectivity_org_chromium_base_CommandLine_appendSwitchWithValue(switchString, value);
    }

    @Override // android.net.connectivity.org.chromium.base.CommandLine.Natives
    public void appendSwitchesAndArguments(String[] array) {
        GEN_JNI.android_net_connectivity_org_chromium_base_CommandLine_appendSwitchesAndArguments(array);
    }

    @Override // android.net.connectivity.org.chromium.base.CommandLine.Natives
    public void removeSwitch(String switchString) {
        GEN_JNI.android_net_connectivity_org_chromium_base_CommandLine_removeSwitch(switchString);
    }

    public static CommandLine.Natives get() {
        NativeLibraryLoadedStatus.checkLoaded();
        return new CommandLineJni();
    }
}
