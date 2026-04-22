package dalvik.system;

import java.util.Objects;
import java.util.zip.ZipException;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes13.fixed.dex */
public final class ZipPathValidator {
    public static final Callback DEFAULT;
    private static volatile Callback sInstance;

    static {
        Callback callback = new Callback() { // from class: dalvik.system.ZipPathValidator.1
        };
        DEFAULT = callback;
        sInstance = callback;
    }

    public static void clearCallback() {
        sInstance = DEFAULT;
    }

    public static void setCallback(Callback callback) {
        sInstance = (Callback) Objects.requireNonNull(callback);
    }

    public static Callback getInstance() {
        return sInstance;
    }

    public static boolean isClear() {
        return sInstance.equals(DEFAULT);
    }

    public interface Callback {
        default void onZipEntryAccess(String path) throws ZipException {
        }
    }

    private ZipPathValidator() {
    }
}
