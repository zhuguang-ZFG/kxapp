package dalvik.annotation.optimization;

import android.annotation.SystemApi;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes13.fixed.dex */
@Target({ElementType.CONSTRUCTOR, ElementType.METHOD})
@SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
@Retention(RetentionPolicy.CLASS)
public @interface NeverInline {
}
