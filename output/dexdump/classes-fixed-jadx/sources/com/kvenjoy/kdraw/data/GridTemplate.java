package com.kvenjoy.kdraw.data;

import a5.c;
import a5.e;
import b2.i;
import com.kvenjoy.drawsoft.lib.data.GridData;
import com.kvenjoy.drawsoft.lib.data.PageInfo;
import com.kvenjoy.drawsoft.lib.data.WordContentFormat;
import com.kvenjoy.kdraw.Utils;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FilenameFilter;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
@m2.a
public class GridTemplate {
    public static final String FILE_SUFFIX = ".grid";
    public WordContentFormat contentFormat = new WordContentFormat();
    public String selectedFile;

    private static String createDefault() {
        GridData gridData = new GridData();
        gridData.name = "默认";
        gridData.contentWidth = 157.0f;
        gridData.contentHeight = 215.0f;
        gridData.cols = 20;
        gridData.rows = 20;
        gridData.rowsGap = 2.9f;
        gridData.isDefault = true;
        gridData.type = 0;
        PageInfo pageInfo = new PageInfo();
        gridData.pageInfo = pageInfo;
        pageInfo.fontSize = 100.0f;
        File fileSave = save(gridData);
        if (fileSave != null) {
            return fileSave.getName();
        }
        return null;
    }

    public static boolean delete(String str) {
        return c.e(new File(getTemplatePath(), str));
    }

    public static String[] getTemplates() {
        return getTemplatePath().list(new FilenameFilter() { // from class: com.kvenjoy.kdraw.data.a
            @Override // java.io.FilenameFilter
            public final boolean accept(File file, String str) {
                return GridTemplate.lambda$getTemplates$0(file, str);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$getTemplates$0(File file, String str) {
        return Utils.getFileSuffix(str).equals(FILE_SUFFIX);
    }

    public static GridData loadData(String str) {
        FileReader fileReader;
        FileReader fileReader2 = null;
        try {
            fileReader = new FileReader(new File(getTemplatePath(), str));
            try {
                try {
                    GridData gridData = (GridData) new i().d(fileReader, GridData.class);
                    if (gridData.pageInfo == null) {
                        PageInfo pageInfo = new PageInfo();
                        gridData.pageInfo = pageInfo;
                        pageInfo.fontSize = 100.0f;
                    }
                    e.a(fileReader);
                    return gridData;
                } catch (IOException e5) {
                    e = e5;
                    e.printStackTrace();
                    e.a(fileReader);
                    return null;
                }
            } catch (Throwable th) {
                th = th;
                fileReader2 = fileReader;
                e.a(fileReader2);
                throw th;
            }
        } catch (IOException e6) {
            e = e6;
            fileReader = null;
        } catch (Throwable th2) {
            th = th2;
            e.a(fileReader2);
            throw th;
        }
    }

    public String getSelectedFile() {
        if (this.selectedFile != null && new File(getTemplatePath(), this.selectedFile).exists()) {
            return this.selectedFile;
        }
        String[] templates = getTemplates();
        String strCreateDefault = (templates == null || templates.length <= 0) ? createDefault() : templates[0];
        this.selectedFile = strCreateDefault;
        return strCreateDefault;
    }

    public static File getTemplatePath() {
        File file = new File(k2.b.f3558a.getAppPath(), "grid");
        if (file.exists() || file.mkdirs()) {
            return file;
        }
        return null;
    }

    public static File save(GridData gridData) {
        FileOutputStream fileOutputStreamG;
        String strI = new i().i(gridData);
        try {
            File file = new File(getTemplatePath(), gridData.name + FILE_SUFFIX);
            Charset charsetDefaultCharset = StandardCharsets.UTF_8;
            int i5 = c.f77a;
            if (strI == null) {
                strI = null;
            }
            try {
                fileOutputStreamG = c.g(file);
                try {
                    int i6 = e.f79a;
                    if (strI != null) {
                        int i7 = a5.a.f75a;
                        if (charsetDefaultCharset == null) {
                            charsetDefaultCharset = Charset.defaultCharset();
                        }
                        fileOutputStreamG.write(strI.getBytes(charsetDefaultCharset));
                    }
                    fileOutputStreamG.close();
                    e.a(fileOutputStreamG);
                    return file;
                } catch (Throwable th) {
                    th = th;
                    e.a(fileOutputStreamG);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                fileOutputStreamG = null;
            }
        } catch (IOException unused) {
            return null;
        }
    }
}
