package dalvik.system;

import android.annotation.SystemApi;
import java.util.Objects;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes13.fixed.dex */
@SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
public final class BlockGuard {

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static final Policy LAX_POLICY = new Policy() { // from class: dalvik.system.BlockGuard.1
        public String toString() {
            return "LAX_POLICY";
        }

        @Override // dalvik.system.BlockGuard.Policy
        public void onWriteToDisk() {
        }

        @Override // dalvik.system.BlockGuard.Policy
        public void onReadFromDisk() {
        }

        @Override // dalvik.system.BlockGuard.Policy
        public void onNetwork() {
        }

        @Override // dalvik.system.BlockGuard.Policy
        public void onUnbufferedIO() {
        }

        @Override // dalvik.system.BlockGuard.Policy
        public void onExplicitGc() {
        }

        @Override // dalvik.system.BlockGuard.Policy
        public int getPolicyMask() {
            return 0;
        }
    };

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static final VmPolicy LAX_VM_POLICY;
    private static ThreadLocal<Policy> threadPolicy;
    private static volatile VmPolicy vmPolicy;

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public interface Policy {
        @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
        int getPolicyMask();

        void onExplicitGc();

        void onNetwork();

        @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
        void onReadFromDisk();

        @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
        void onUnbufferedIO();

        @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
        void onWriteToDisk();
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public interface VmPolicy {
        @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
        void onPathAccess(String str);
    }

    @Deprecated
    public static class BlockGuardPolicyException extends RuntimeException {
        private final String mMessage;
        private final int mPolicyState;
        private final int mPolicyViolated;

        public BlockGuardPolicyException(int policyState, int policyViolated) {
            this(policyState, policyViolated, null);
        }

        public BlockGuardPolicyException(int policyState, int policyViolated, String message) {
            this.mPolicyState = policyState;
            this.mPolicyViolated = policyViolated;
            this.mMessage = message;
            fillInStackTrace();
        }

        public int getPolicy() {
            return this.mPolicyState;
        }

        public int getPolicyViolation() {
            return this.mPolicyViolated;
        }

        @Override // java.lang.Throwable
        public String getMessage() {
            return "policy=" + this.mPolicyState + " violation=" + this.mPolicyViolated + (this.mMessage == null ? "" : " msg=" + this.mMessage);
        }
    }

    static {
        VmPolicy vmPolicy2 = new VmPolicy() { // from class: dalvik.system.BlockGuard.2
            public String toString() {
                return "LAX_VM_POLICY";
            }

            @Override // dalvik.system.BlockGuard.VmPolicy
            public void onPathAccess(String path) {
            }
        };
        LAX_VM_POLICY = vmPolicy2;
        threadPolicy = new ThreadLocal<Policy>() { // from class: dalvik.system.BlockGuard.3
            /* JADX INFO: Access modifiers changed from: protected */
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.lang.ThreadLocal
            public Policy initialValue() {
                return BlockGuard.LAX_POLICY;
            }
        };
        vmPolicy = vmPolicy2;
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static Policy getThreadPolicy() {
        return threadPolicy.get();
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static void setThreadPolicy(Policy policy) {
        threadPolicy.set((Policy) Objects.requireNonNull(policy));
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static VmPolicy getVmPolicy() {
        return vmPolicy;
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static void setVmPolicy(VmPolicy policy) {
        vmPolicy = (VmPolicy) Objects.requireNonNull(policy);
    }

    private BlockGuard() {
    }
}
