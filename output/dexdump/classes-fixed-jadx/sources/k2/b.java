package k2;

import com.kvenjoy.drawsoft.lib.font.c;
import java.io.File;
import java.util.List;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static a f3558a;

    public interface a {
        String getAppPath();

        String getDataPath();

        File getFontFile(c cVar);

        File getFontRenameFile();

        File getGcodeFontsPath();

        List<File> getLocalFonts();

        String getMachineName();

        File getMachineSettingsDirectory();

        File getSettingsDirectory();
    }
}
