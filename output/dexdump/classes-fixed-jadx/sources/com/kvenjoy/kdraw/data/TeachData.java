package com.kvenjoy.kdraw.data;

import a5.e;
import com.kvenjoy.drawsoft.lib.data.NoteData;
import com.kvenjoy.kdraw.KDrawApp;
import com.kvenjoy.kdraw.R;
import com.kvenjoy.kdraw.Utils;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FilenameFilter;
import java.io.IOException;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
@m2.a
public class TeachData {
    public static final String FILE_SUFFIX = ".t";
    public String selectedFile;

    private static String createDefault(int i5) {
        NoteData noteDataCreateDefault = NoteData.createDefault();
        noteDataCreateDefault.data = new String[][]{new String[]{KDrawApp.getContext().getString(R.string.title), KDrawApp.getContext().getString(R.string.content)}};
        String str = KDrawApp.getContext().getString(R.string.default_t) + FILE_SUFFIX;
        SelectedFont[] selectedFontArr = Settings.getInst().selectedFonts;
        if (selectedFontArr != null) {
            noteDataCreateDefault.fontPath = new String[selectedFontArr.length];
            noteDataCreateDefault.fontChance = new int[selectedFontArr.length];
            for (int i6 = 0; i6 < selectedFontArr.length; i6++) {
                SelectedFont selectedFont = selectedFontArr[i6];
                noteDataCreateDefault.fontPath[i6] = selectedFont.fileName;
                noteDataCreateDefault.fontChance[i6] = selectedFont.level.ordinal();
            }
        }
        save(noteDataCreateDefault, str, i5);
        return str;
    }

    public static boolean delete(String str) {
        return new File(getTemplatePath(), str).delete();
    }

    public static String[] getTemplates() {
        return getTemplatePath().list(new FilenameFilter() { // from class: com.kvenjoy.kdraw.data.b
            @Override // java.io.FilenameFilter
            public final boolean accept(File file, String str) {
                return TeachData.lambda$getTemplates$0(file, str);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$getTemplates$0(File file, String str) {
        return Utils.getFileSuffix(str).equals(FILE_SUFFIX);
    }

    public static boolean save(NoteData noteData, String str, int i5) {
        d4.b bVar = new d4.b();
        bVar.l(i5);
        noteData.write(bVar);
        bVar.a();
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(new File(getTemplatePath(), str));
            fileOutputStream.write(bVar.g());
            fileOutputStream.close();
            return true;
        } catch (IOException unused) {
            return false;
        }
    }

    public String getSelectedFile(int i5) {
        if (this.selectedFile != null && new File(getTemplatePath(), this.selectedFile).exists()) {
            return this.selectedFile;
        }
        String[] templates = getTemplates();
        String strCreateDefault = (templates == null || templates.length <= 0) ? createDefault(i5) : templates[0];
        this.selectedFile = strCreateDefault;
        return strCreateDefault;
    }

    public static File getTemplatePath() {
        File file = new File(k2.b.f3558a.getAppPath(), "teach");
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    /* JADX WARN: Not initialized variable reg: 2, insn: 0x0081: MOVE (r1 I:??[OBJECT, ARRAY]) = (r2 I:??[OBJECT, ARRAY]) (LINE:130), block:B:30:0x0081 */
    public static NoteDataParcel loadData(String str) {
        FileInputStream fileInputStream;
        Closeable closeable;
        NoteDataParcel noteDataParcel = new NoteDataParcel();
        Closeable closeable2 = null;
        try {
            try {
                fileInputStream = new FileInputStream(new File(getTemplatePath(), str));
                try {
                    int i5 = e.f79a;
                    b5.a aVar = new b5.a();
                    e.b(fileInputStream, aVar);
                    d4.b bVar = new d4.b(aVar.b());
                    int iE = bVar.e();
                    if (iE <= 35) {
                        noteDataParcel.softwareVersion = 169;
                    } else if (iE == 36) {
                        noteDataParcel.softwareVersion = 170;
                    } else {
                        noteDataParcel.softwareVersion = 171;
                    }
                    noteDataParcel.read(bVar);
                    SelectedFont[] selectedFontArr = Settings.getInst().selectedFonts;
                    if (selectedFontArr != null) {
                        noteDataParcel.fontPath = new String[selectedFontArr.length];
                        noteDataParcel.fontChance = new int[selectedFontArr.length];
                        for (int i6 = 0; i6 < selectedFontArr.length; i6++) {
                            SelectedFont selectedFont = selectedFontArr[i6];
                            noteDataParcel.fontPath[i6] = selectedFont.fileName;
                            noteDataParcel.fontChance[i6] = selectedFont.level.ordinal();
                        }
                    }
                    e.a(fileInputStream);
                    return noteDataParcel;
                } catch (IOException e5) {
                    e = e5;
                    e.printStackTrace();
                    e.a(fileInputStream);
                    return null;
                }
            } catch (Throwable th) {
                th = th;
                closeable2 = closeable;
                e.a(closeable2);
                throw th;
            }
        } catch (IOException e6) {
            e = e6;
            fileInputStream = null;
        } catch (Throwable th2) {
            th = th2;
            e.a(closeable2);
            throw th;
        }
    }
}
