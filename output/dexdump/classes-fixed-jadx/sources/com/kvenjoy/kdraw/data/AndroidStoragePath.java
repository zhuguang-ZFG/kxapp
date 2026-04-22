package com.kvenjoy.kdraw.data;

import android.content.Context;
import android.os.Environment;
import com.kvenjoy.drawsoft.lib.font.c;
import com.kvenjoy.kdraw.KDrawApp;
import java.io.File;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import k2.b;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class AndroidStoragePath implements b.a {
    private final Context context;

    public AndroidStoragePath(Context context) {
        this.context = context;
    }

    @Override // k2.b.a
    public String getAppPath() {
        return getExternalFilePath("kdraw").getAbsolutePath() + "/";
    }

    @Override // k2.b.a
    public String getDataPath() {
        return getAppPath();
    }

    public File getExternalFilePath(String str) {
        File file = "mounted".equals(Environment.getExternalStorageState()) ? new File(Environment.getExternalStorageDirectory(), str) : this.context.getExternalFilesDir(str);
        if (file == null) {
            return null;
        }
        if (file.exists() || file.mkdirs()) {
            return file;
        }
        return null;
    }

    @Override // k2.b.a
    public File getFontFile(c cVar) {
        if (cVar.fileName == null) {
            return null;
        }
        File file = new File(getGcodeFontsPath(), cVar.fileName);
        if (file.exists()) {
            return file;
        }
        return null;
    }

    @Override // k2.b.a
    public File getFontRenameFile() {
        return new File(getSettingsDirectory(), c.RENAME_FILE);
    }

    @Override // k2.b.a
    public File getGcodeFontsPath() {
        File file = new File(getDataPath(), "gcodeFonts");
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    @Override // k2.b.a
    public List getLocalFonts() {
        LinkedList linkedList = new LinkedList();
        linkedList.add(getGcodeFontsPath());
        ArrayList arrayList = new ArrayList();
        while (!linkedList.isEmpty()) {
            for (File file : ((File) linkedList.pop()).listFiles()) {
                if (file.isDirectory()) {
                    linkedList.add(file);
                } else {
                    String name = file.getName();
                    int iLastIndexOf = name.lastIndexOf(".");
                    if (iLastIndexOf != -1 && c.GCODE_FONT_EXP.equals(name.substring(iLastIndexOf))) {
                        arrayList.add(file);
                    }
                }
            }
        }
        return arrayList;
    }

    @Override // k2.b.a
    public String getMachineName() {
        MachineData machineConfig = KDrawApp.getInst().getMachineConfig();
        return machineConfig != null ? machineConfig.name : "global";
    }

    @Override // k2.b.a
    public File getMachineSettingsDirectory() {
        File file = new File(getSettingsDirectory(), getMachineName());
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    @Override // k2.b.a
    public File getSettingsDirectory() {
        File file = new File(String.valueOf(getDataPath()).concat("settings"));
        if (!file.exists()) {
            file.mkdir();
        }
        return file;
    }
}
