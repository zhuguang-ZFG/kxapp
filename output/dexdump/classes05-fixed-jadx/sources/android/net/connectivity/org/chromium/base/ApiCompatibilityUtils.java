package android.net.connectivity.org.chromium.base;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.ActivityOptions;
import android.app.Application;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import android.graphics.drawable.Drawable;
import android.hardware.display.DisplayManager;
import android.net.Uri;
import android.net.connectivity.com.android.modules.utils.build.SdkLevel;
import android.net.connectivity.com.android.net.module.util.NetworkStackConstants;
import android.os.Bundle;
import android.os.StrictMode;
import android.os.UserManager;
import android.view.Display;
import android.view.View;
import android.view.Window;
import android.view.textclassifier.TextClassifier;
import android.widget.TextView;
import java.io.IOException;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes05.fixed.dex */
public class ApiCompatibilityUtils {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final String TAG = "ApiCompatUtil";

    private ApiCompatibilityUtils() {
    }

    private static class ApisQ {
        private ApisQ() {
        }

        static boolean isRunningInUserTestHarness() {
            return ActivityManager.isRunningInUserTestHarness();
        }

        static List<Integer> getTargetableDisplayIds(Activity activity) {
            DisplayManager displayManager;
            List<Integer> displayList = new ArrayList<>();
            if (activity == null || (displayManager = (DisplayManager) activity.getSystemService("display")) == null) {
                return displayList;
            }
            Display[] displays = displayManager.getDisplays();
            ActivityManager am = (ActivityManager) activity.getSystemService("activity");
            for (Display display : displays) {
                if (display.getState() == 2 && am.isActivityStartAllowedOnDisplay(activity, display.getDisplayId(), new Intent(activity, activity.getClass()))) {
                    displayList.add(Integer.valueOf(display.getDisplayId()));
                }
            }
            return displayList;
        }
    }

    private static class ApisP {
        private ApisP() {
        }

        static String getProcessName() {
            return Application.getProcessName();
        }

        static Bitmap getBitmapByUri(ContentResolver cr, Uri uri) throws IOException {
            return ImageDecoder.decodeBitmap(ImageDecoder.createSource(cr, uri));
        }
    }

    private static class ApisO {
        private ApisO() {
        }

        static void initNotificationSettingsIntent(Intent intent, String packageName) {
            intent.setAction("android.settings.APP_NOTIFICATION_SETTINGS");
            intent.putExtra("android.provider.extra.APP_PACKAGE", packageName);
        }

        static void disableSmartSelectionTextClassifier(TextView textView) {
            textView.setTextClassifier(TextClassifier.NO_OP);
        }

        static Bundle createLaunchDisplayIdActivityOptions(int displayId) {
            ActivityOptions options = ActivityOptions.makeBasic();
            options.setLaunchDisplayId(displayId);
            return options.toBundle();
        }
    }

    private static class ApisNMR1 {
        private ApisNMR1() {
        }

        static boolean isDemoUser() {
            UserManager userManager = (UserManager) ContextUtils.getApplicationContext().getSystemService("user");
            return userManager.isDemoUser();
        }
    }

    public static <T> T requireNonNull(T obj) {
        if (obj == null) {
            throw new NullPointerException();
        }
        return obj;
    }

    public static <T> T requireNonNull(T obj, String message) {
        if (obj == null) {
            throw new NullPointerException(message);
        }
        return obj;
    }

    public static byte[] getBytesUtf8(String str) {
        return str.getBytes(StandardCharsets.UTF_8);
    }

    public static Intent getNotificationSettingsIntent() {
        Intent intent = new Intent();
        String packageName = ContextUtils.getApplicationContext().getPackageName();
        ApisO.initNotificationSettingsIntent(intent, packageName);
        return intent;
    }

    public static void setStatusBarColor(Window window, int statusBarColor) {
        window.addFlags(Integer.MIN_VALUE);
        window.setStatusBarColor(statusBarColor);
    }

    public static void setStatusBarIconColor(View rootView, boolean useDarkIcons) {
        int systemUiVisibility;
        int systemUiVisibility2 = rootView.getSystemUiVisibility();
        if (useDarkIcons) {
            systemUiVisibility = systemUiVisibility2 | NetworkStackConstants.IPV4_FLAG_MF;
        } else {
            systemUiVisibility = systemUiVisibility2 & (-8193);
        }
        rootView.setSystemUiVisibility(systemUiVisibility);
    }

    public static Drawable getDrawable(Resources res, int id) throws Resources.NotFoundException {
        return getDrawableForDensity(res, id, 0);
    }

    public static Drawable getDrawableForDensity(Resources res, int id, int density) {
        StrictMode.ThreadPolicy oldPolicy = StrictMode.allowThreadDiskReads();
        try {
            if (density == 0) {
                return res.getDrawable(id, null);
            }
            return res.getDrawableForDensity(id, density, null);
        } finally {
            StrictMode.setThreadPolicy(oldPolicy);
        }
    }

    public static int getColor(Resources res, int id) throws Resources.NotFoundException {
        return res.getColor(id);
    }

    public static void setTextAppearance(TextView view, int id) {
        view.setTextAppearance(view.getContext(), id);
    }

    public static boolean isDemoUser() {
        return ApisNMR1.isDemoUser();
    }

    public static int checkPermission(Context context, String permission, int pid, int uid) {
        try {
            return context.checkPermission(permission, pid, uid);
        } catch (RuntimeException e) {
            return -1;
        }
    }

    public static boolean isInMultiWindowMode(Activity activity) {
        return activity.isInMultiWindowMode();
    }

    public static List<Integer> getTargetableDisplayIds(Activity activity) {
        return ApisQ.getTargetableDisplayIds(activity);
    }

    public static void disableSmartSelectionTextClassifier(TextView textView) {
        ApisO.disableSmartSelectionTextClassifier(textView);
    }

    public static Bundle createLaunchDisplayIdActivityOptions(int displayId) {
        return ApisO.createLaunchDisplayIdActivityOptions(displayId);
    }

    public static void setActivityOptionsBackgroundActivityStartMode(ActivityOptions options) {
        if (SdkLevel.isAtLeastU()) {
            try {
                Method method = ActivityOptions.class.getMethod("setPendingIntentBackgroundActivityStartMode", Integer.TYPE);
                Field field = ActivityOptions.class.getField("MODE_BACKGROUND_ACTIVITY_START_ALLOWED");
                int mode = field.getInt(null);
                method.invoke(options, Integer.valueOf(mode));
            } catch (IllegalAccessException | NoSuchFieldException | NoSuchMethodException | InvocationTargetException e) {
                Log.e(TAG, "Reflection failure: " + e);
            }
        }
    }

    public static void clearHandwritingBoundsOffsetBottom(View view) {
        if (SdkLevel.isAtLeastU()) {
            try {
                float offsetTop = ((Float) View.class.getMethod("getHandwritingBoundsOffsetTop", new Class[0]).invoke(view, new Object[0])).floatValue();
                float offsetLeft = ((Float) View.class.getMethod("getHandwritingBoundsOffsetLeft", new Class[0]).invoke(view, new Object[0])).floatValue();
                float offsetRight = ((Float) View.class.getMethod("getHandwritingBoundsOffsetRight", new Class[0]).invoke(view, new Object[0])).floatValue();
                Method setHandwritingBoundsOffsets = View.class.getMethod("setHandwritingBoundsOffsets", Float.TYPE, Float.TYPE, Float.TYPE, Float.TYPE);
                setHandwritingBoundsOffsets.invoke(view, Float.valueOf(offsetLeft), Float.valueOf(offsetTop), Float.valueOf(offsetRight), 0);
            } catch (IllegalAccessException | NoSuchMethodException | NullPointerException | InvocationTargetException e) {
            }
        }
    }

    static String getProcessName() {
        return ApisP.getProcessName();
    }

    public static boolean isRunningInUserTestHarness() {
        return ApisQ.isRunningInUserTestHarness();
    }

    public static Bitmap getBitmapByUri(ContentResolver cr, Uri uri) throws IOException {
        return ApisP.getBitmapByUri(cr, uri);
    }
}
