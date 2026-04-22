package com.kvenjoy.drawsoft.lib.font;

import com.kvenjoy.drawsoft.lib.font.j;
import com.kvenjoy.kdraw.editor.SaveTask;
import com.kvenjoy.kdraw.virtual.GcodePreprocessorUtils;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.UUID;
import java.util.zip.ZipException;
import w4.a0;
import w4.b0;
import w4.c0;
import w4.d0;
import w4.e0;
import w4.h0;
import w4.i0;
import w4.k;
import w4.k0;
import w4.l;
import w4.l0;
import w4.m;
import w4.z;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class c {
    public static final String GCODE_FONT_EXP = ".gfont";
    public static final int MAX_CACHE_SIZE = 5;
    private static final int PREVIEW_FONT_SIZE = 30;
    public static final String RENAME_FILE = "fontrename.properties";
    public static final int SUPPORT_MAX_VERSION = 9;
    static j.b matrixCreater;
    private static File renameFile;
    private static Properties renameProperties;
    private static final boolean userMemoryZip = false;
    public float ascent;
    public String author;
    public String authorize;
    public float capHeight;
    private String customChars;
    public String desc;
    public float descent;
    public boolean editMode;
    public String fileName;
    public int fontSize;
    public float horizAdvX;
    private String id;
    public boolean isBadFont;
    private Map<String, com.kvenjoy.drawsoft.lib.font.a> itemDir;
    public Date lastModified;
    public String name;
    private int numSize;
    private String password;
    private File tempFile;
    public b type;
    public float unitsPerEm;
    private int version;
    public float xHeight;
    private h0 zipFile;
    private static int[] HEADER_KEY = {1, 9, 8, 9, 0, 8, 2, 6, 1, 9, 9, 2, 0, 8, 2, 8};
    private static final char[] WORD_SPLITER = {' ', '?', '\"', ':', ',', '.', '-', '!', ';', '(', ')', '[', ']', 8243};

    public interface a {
    }

    public c() {
        this.name = GcodePreprocessorUtils.EMPTY;
        this.itemDir = new HashMap();
        this.password = GcodePreprocessorUtils.EMPTY;
        this.customChars = GcodePreprocessorUtils.EMPTY;
    }

    public c(b bVar, String str, String str2, String str3, int i5, int i6, String str4) {
        this.name = GcodePreprocessorUtils.EMPTY;
        this.itemDir = new HashMap();
        this.password = GcodePreprocessorUtils.EMPTY;
        this.customChars = GcodePreprocessorUtils.EMPTY;
        this.type = bVar;
        this.author = str;
        this.name = str2;
        this.desc = str3;
        this.fontSize = i5;
        this.version = i6;
        this.authorize = str4;
        this.id = UUID.randomUUID().toString();
    }

    public c(b bVar, String str, String str2, String str3, int i5, int i6, String str4, String str5, String str6) {
        this(bVar, str, str2, str3, i5, i6, str4);
        this.password = str5;
        this.id = str6;
    }

    private Properties getRenameProperties() {
        Properties properties = renameProperties;
        if (properties != null) {
            return properties;
        }
        Properties properties2 = new Properties();
        renameProperties = properties2;
        try {
            properties2.load(new FileInputStream(renameFile));
        } catch (IOException unused) {
        }
        return renameProperties;
    }

    public static boolean isWordSpliter(char c6) {
        int i5 = 0;
        while (true) {
            char[] cArr = WORD_SPLITER;
            if (i5 >= cArr.length) {
                return false;
            }
            if (cArr[i5] == c6) {
                return true;
            }
            i5++;
        }
    }

    private void readHeader(DataInputStream dataInputStream) throws Exception {
        int i5 = dataInputStream.readInt();
        this.version = i5;
        if (i5 > 9) {
            throw new Exception("当前软件不支持此字体");
        }
        if (i5 < 5) {
            readSimpleHeader(dataInputStream);
            return;
        }
        byte[] bArr = new byte[dataInputStream.readInt()];
        dataInputStream.readFully(bArr);
        readSimpleHeader(new DataInputStream(new ByteArrayInputStream(n2.a.c(c.a.o0(bArr), HEADER_KEY).g())));
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:22:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void readSimpleHeader(DataInputStream dataInputStream) throws IOException {
        String string;
        this.authorize = dataInputStream.readUTF();
        this.type = b.valuesCustom()[Math.min(b.valuesCustom().length - 1, dataInputStream.readInt())];
        this.name = dataInputStream.readUTF();
        this.author = dataInputStream.readUTF();
        this.desc = dataInputStream.readUTF();
        this.fontSize = dataInputStream.readInt();
        this.numSize = dataInputStream.readInt();
        if (this.version >= 2) {
            this.password = dataInputStream.readUTF();
        }
        if (this.version >= 4) {
            if (this.editMode) {
                this.customChars = dataInputStream.readUTF();
            } else {
                dataInputStream.skipBytes(dataInputStream.readUnsignedShort());
            }
        }
        if (this.version < 7) {
            if (this.editMode) {
                string = UUID.randomUUID().toString();
            }
            if (this.version < 9) {
                this.horizAdvX = dataInputStream.readFloat();
                this.unitsPerEm = dataInputStream.readFloat();
                this.ascent = dataInputStream.readFloat();
                this.descent = dataInputStream.readFloat();
                this.capHeight = dataInputStream.readFloat();
                this.xHeight = dataInputStream.readFloat();
                return;
            }
            return;
        }
        string = dataInputStream.readUTF();
        this.id = string;
        if (this.version < 9) {
        }
    }

    public static boolean valid(File file) {
        try {
            new c().readHeaderOnly(new FileInputStream(file));
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    private void writeSimpleHeader(DataOutputStream dataOutputStream) throws Exception {
        dataOutputStream.writeUTF(this.authorize);
        dataOutputStream.writeInt(this.type.ordinal());
        dataOutputStream.writeUTF(this.name);
        dataOutputStream.writeUTF(this.author);
        dataOutputStream.writeUTF(this.desc);
        int i5 = this.fontSize;
        if (i5 <= 0) {
            throw new Exception("font size = " + this.fontSize);
        }
        dataOutputStream.writeInt(i5);
        dataOutputStream.writeInt(this.numSize);
        if (this.version >= 2) {
            dataOutputStream.writeUTF(this.password);
        }
        if (this.version >= 4) {
            dataOutputStream.writeUTF(this.customChars);
        }
        if (this.version >= 7) {
            dataOutputStream.writeUTF(this.id);
        }
        if (this.version >= 9) {
            dataOutputStream.writeFloat(this.horizAdvX);
            dataOutputStream.writeFloat(this.unitsPerEm);
            dataOutputStream.writeFloat(this.ascent);
            dataOutputStream.writeFloat(this.descent);
            dataOutputStream.writeFloat(this.capHeight);
            dataOutputStream.writeFloat(this.xHeight);
        }
    }

    public void add(com.kvenjoy.drawsoft.lib.font.a aVar) {
        this.itemDir.put(aVar.f2508a, aVar);
        this.numSize = this.itemDir.size();
    }

    public boolean containers(char c6) {
        return containers(String.valueOf(c6));
    }

    public void destroy() {
        Map<String, com.kvenjoy.drawsoft.lib.font.a> map = this.itemDir;
        if (map != null) {
            for (com.kvenjoy.drawsoft.lib.font.a aVar : map.values()) {
            }
            this.itemDir.clear();
            this.itemDir = null;
        }
        h0 h0Var = this.zipFile;
        if (h0Var != null) {
            try {
                h0Var.close();
            } catch (IOException e5) {
                e5.printStackTrace();
            }
            this.zipFile = null;
        }
        File file = this.tempFile;
        if (file != null) {
            file.delete();
            this.tempFile = null;
        }
        this.authorize = null;
        this.name = null;
        this.author = null;
        this.desc = null;
    }

    public void disableWidth() {
        this.unitsPerEm = 0.0f;
        this.descent = 0.0f;
        this.ascent = 0.0f;
        this.xHeight = 0.0f;
        this.capHeight = 0.0f;
        this.horizAdvX = 0.0f;
    }

    public void finalize() throws Throwable {
        super.finalize();
        destroy();
    }

    public String getAuthorize() {
        return this.authorize;
    }

    public List<String> getAvaliableChars() {
        ArrayList arrayList = new ArrayList();
        Iterator<String> it = this.itemDir.keySet().iterator();
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return arrayList;
    }

    public String getCustomChars() {
        return this.customChars;
    }

    public com.kvenjoy.drawsoft.lib.font.a getFirstChar() {
        Map<String, com.kvenjoy.drawsoft.lib.font.a> map = this.itemDir;
        if (map == null || map.size() <= 0) {
            return null;
        }
        return this.itemDir.values().iterator().next();
    }

    public String getId() {
        return this.id;
    }

    public com.kvenjoy.drawsoft.lib.font.a getItem(char c6) {
        return getItem(String.valueOf(c6));
    }

    public float getItemWidth(com.kvenjoy.drawsoft.lib.font.a aVar) {
        return aVar.f() > 0.0f ? aVar.f() : this.horizAdvX;
    }

    public String getPassword() {
        return this.password;
    }

    public int getSize() {
        return this.numSize;
    }

    public int getVersion() {
        return this.version;
    }

    public boolean isDownload() {
        String str = this.fileName;
        return str != null && str.contains("_download");
    }

    public boolean isEnabledWidth() {
        return this.horizAdvX > 0.0f;
    }

    public boolean isSupportWorld() {
        b bVar = this.type;
        return bVar == b.en_default || bVar == b.german;
    }

    public void readAsList(InputStream inputStream) throws Exception {
        this.itemDir.clear();
        DataInputStream dataInputStream = new DataInputStream(inputStream);
        readHeader(dataInputStream);
        int iMin = Math.min(dataInputStream.readInt(), 1);
        for (int i5 = 0; i5 < iMin; i5++) {
            com.kvenjoy.drawsoft.lib.font.a aVar = new com.kvenjoy.drawsoft.lib.font.a(Integer.valueOf(this.version));
            aVar.j(dataInputStream, true);
            this.itemDir.put(aVar.f2508a, aVar);
        }
        dataInputStream.close();
    }

    public void readAsPreview(InputStream inputStream) throws Exception {
        this.itemDir.clear();
        DataInputStream dataInputStream = new DataInputStream(inputStream);
        readHeader(dataInputStream);
        int i5 = dataInputStream.readInt();
        for (int i6 = 0; i6 < i5; i6++) {
            com.kvenjoy.drawsoft.lib.font.a aVar = new com.kvenjoy.drawsoft.lib.font.a(Integer.valueOf(this.version));
            aVar.j(dataInputStream, true);
            this.itemDir.put(aVar.f2508a, aVar);
        }
        inputStream.close();
    }

    public void readHeaderOnly(InputStream inputStream) throws Exception {
        readHeader(new DataInputStream(inputStream));
        inputStream.close();
    }

    public void remove(char c6) {
        remove(String.valueOf(c6));
    }

    public void remove(String str) {
        this.itemDir.remove(str);
    }

    public boolean renameFont(String str) {
        Properties renameProperties2 = getRenameProperties();
        renameProperties2.setProperty(this.name, str);
        try {
            renameProperties2.store(new FileOutputStream(renameFile), GcodePreprocessorUtils.EMPTY);
            return true;
        } catch (IOException e5) {
            e5.printStackTrace();
            return false;
        }
    }

    public void save(OutputStream outputStream) throws Exception {
        save(outputStream, null);
    }

    public boolean saveToFile(File file, a aVar) {
        if (this.fileName == null) {
            this.fileName = UUID.randomUUID() + GCODE_FONT_EXP;
        }
        try {
            save(new FileOutputStream(file), aVar);
            return true;
        } catch (Exception e5) {
            e5.printStackTrace();
            return false;
        }
    }

    public void setCustomChars(String str) {
        if (isSupportWorld()) {
            this.customChars = str;
            return;
        }
        this.customChars = new String();
        for (int i5 = 0; i5 < str.length(); i5++) {
            char cCharAt = str.charAt(i5);
            if (!Character.isWhitespace(cCharAt)) {
                this.customChars = String.valueOf(this.customChars) + cCharAt;
            }
        }
    }

    public void setDefaultWidth() {
        int i5 = this.fontSize;
        this.unitsPerEm = i5;
        this.descent = (-i5) * 0.2f;
        this.ascent = i5 * 0.8f;
        this.xHeight = i5 * 0.3f;
        this.capHeight = i5 * 0.5f;
        this.horizAdvX = i5 * 0.38f;
    }

    public void setVersion(int i5) {
        this.version = i5;
    }

    public List<String> splitChars(String str) {
        ArrayList arrayList = new ArrayList();
        boolean zIsSupportWorld = isSupportWorld();
        String str2 = new String();
        int length = str.length();
        for (int i5 = 0; i5 < length; i5++) {
            char cCharAt = str.charAt(i5);
            if (cCharAt != '\n' && cCharAt != '\r' && cCharAt != '\t' && cCharAt != '\f') {
                if (zIsSupportWorld) {
                    if (!isWordSpliter(cCharAt)) {
                        str2 = String.valueOf(str2) + cCharAt;
                    }
                    if (isWordSpliter(cCharAt) || i5 == length - 1) {
                        if (str2.length() == 0 || arrayList.contains(str2)) {
                            if (cCharAt != ' ' && !arrayList.contains(String.valueOf(cCharAt))) {
                                str2 = String.valueOf(cCharAt);
                                arrayList.add(str2);
                            }
                            str2 = new String();
                        } else {
                            arrayList.add(str2);
                            str2 = new String();
                        }
                    }
                } else if (cCharAt != ' ') {
                    String strValueOf = String.valueOf(cCharAt);
                    if (!arrayList.contains(strValueOf)) {
                        arrayList.add(strValueOf);
                    }
                }
            }
        }
        return arrayList;
    }

    public String toString() {
        String strSubstring = this.name.length() > 50 ? this.name.substring(0, 50) : this.name;
        String property = getRenameProperties().getProperty(this.name, GcodePreprocessorUtils.EMPTY);
        if (property == null || property.trim().length() == 0) {
            return strSubstring;
        }
        return "[" + property + "]" + strSubstring;
    }

    public void writeHeader(DataOutputStream dataOutputStream) throws Exception {
        dataOutputStream.writeInt(this.version);
        if (this.version < 5) {
            writeSimpleHeader(dataOutputStream);
            return;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        writeSimpleHeader(new DataOutputStream(byteArrayOutputStream));
        byte[] bArrG = n2.a.d(c.a.o0(byteArrayOutputStream.toByteArray()), HEADER_KEY).g();
        dataOutputStream.writeInt(bArrG.length);
        dataOutputStream.write(bArrG);
    }

    public static void init(j.b bVar) {
        matrixCreater = bVar;
        renameFile = k2.b.f3558a.getFontRenameFile();
    }

    public boolean containers(String str) {
        if (this.zipFile == null) {
            return false;
        }
        LinkedList linkedList = (LinkedList) this.zipFile.f5904c.get(com.kvenjoy.drawsoft.lib.font.a.c(this.version, str));
        return (linkedList != null ? (b0) linkedList.getFirst() : null) != null;
    }

    public List<com.kvenjoy.drawsoft.lib.font.a> getAllItems() {
        ArrayList arrayList = new ArrayList();
        h0 h0Var = this.zipFile;
        if (h0Var == null) {
            return arrayList;
        }
        Enumeration enumeration = Collections.enumeration(h0Var.f5903a);
        while (enumeration.hasMoreElements()) {
            arrayList.add(getItem(com.kvenjoy.drawsoft.lib.font.a.b(this.version, ((b0) enumeration.nextElement()).getName())));
        }
        return arrayList;
    }

    public com.kvenjoy.drawsoft.lib.font.a getItem(String str) {
        if (this.itemDir.containsKey(str)) {
            return this.itemDir.get(str);
        }
        if (!containers(str)) {
            return null;
        }
        try {
            LinkedList linkedList = (LinkedList) this.zipFile.f5904c.get(com.kvenjoy.drawsoft.lib.font.a.c(this.version, str));
            b0 b0Var = linkedList != null ? (b0) linkedList.getFirst() : null;
            com.kvenjoy.drawsoft.lib.font.a aVar = new com.kvenjoy.drawsoft.lib.font.a(str, this.zipFile.a(b0Var), b0Var.f5842c, this.version);
            this.itemDir.put(aVar.f2508a, aVar);
            return aVar;
        } catch (IOException e5) {
            e5.printStackTrace();
            return null;
        }
    }

    public void read(InputStream inputStream) throws Exception {
        this.itemDir.clear();
        this.zipFile = null;
        DataInputStream dataInputStream = new DataInputStream(inputStream);
        readHeader(dataInputStream);
        int i5 = dataInputStream.readInt();
        for (int i6 = 0; i6 < i5; i6++) {
            new com.kvenjoy.drawsoft.lib.font.a(Integer.valueOf(this.version)).j(dataInputStream, true);
        }
        if (this.numSize == 0) {
            dataInputStream.close();
            return;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[8024];
        while (true) {
            int i7 = dataInputStream.read(bArr);
            if (-1 == i7) {
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                dataInputStream.close();
                File fileCreateTempFile = File.createTempFile("kvenjoy", GCODE_FONT_EXP);
                this.tempFile = fileCreateTempFile;
                fileCreateTempFile.deleteOnExit();
                FileOutputStream fileOutputStream = new FileOutputStream(this.tempFile);
                fileOutputStream.write(byteArray);
                fileOutputStream.close();
                this.zipFile = new h0(this.tempFile);
                return;
            }
            byteArrayOutputStream.write(bArr, 0, i7);
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(29:55|(1:62)(1:61)|(3:64|(2:66|(1:68))(1:69)|70)(1:71)|72|(4:74|(1:77)|78|(2:82|(1:85)))|86|(1:89)|90|(1:92)(1:93)|(1:95)(3:96|(1:98)(1:99)|(1:101)(1:102))|103|(1:105)(1:106)|(1:108)|109|(1:111)(1:112)|113|(1:115)(1:116)|117|(1:119)(2:120|(1:122)(10:124|125|164|126|127|162|128|132|(2:134|188)(2:135|187)|136))|123|125|164|126|127|162|128|132|(0)(0)|136) */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0325  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0345  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void save(OutputStream outputStream, a aVar) throws Exception {
        int i5;
        long j5;
        Iterator<com.kvenjoy.drawsoft.lib.font.a> it;
        long j6;
        int i6;
        ByteBuffer byteBuffer;
        com.kvenjoy.drawsoft.lib.font.a aVar2;
        int i7;
        OutputStream outputStream2 = outputStream;
        DataOutputStream dataOutputStream = new DataOutputStream(outputStream2);
        HashMap map = new HashMap();
        Iterator<String> it2 = this.itemDir.keySet().iterator();
        while (true) {
            i5 = 1;
            if (!it2.hasNext()) {
                break;
            }
            String next = it2.next();
            com.kvenjoy.drawsoft.lib.font.a aVar3 = this.itemDir.get(next);
            if (!aVar3.f2510c.isEmpty()) {
                aVar3.g();
            } else {
                try {
                    aVar3.i();
                    aVar3.g();
                } catch (Exception unused) {
                    map.put(next, aVar3);
                }
            }
            outputStream2 = outputStream;
        }
        Iterator it3 = map.keySet().iterator();
        while (it3.hasNext()) {
            this.itemDir.remove((String) it3.next());
            outputStream2 = outputStream;
            i5 = 1;
        }
        this.numSize = this.itemDir.size();
        writeHeader(dataOutputStream);
        int iMin = Math.min(30, this.numSize);
        dataOutputStream.writeInt(iMin);
        ArrayList arrayList = new ArrayList();
        int i8 = 0;
        while (true) {
            j5 = -1;
            if (i8 >= iMin) {
                break;
            }
            long jD = -1;
            com.kvenjoy.drawsoft.lib.font.a aVar4 = null;
            for (com.kvenjoy.drawsoft.lib.font.a aVar5 : this.itemDir.values()) {
                if (!arrayList.contains(aVar5) && aVar5.d() > jD) {
                    jD = aVar5.d();
                    aVar4 = aVar5;
                }
            }
            arrayList.add(aVar4);
            aVar4.k(dataOutputStream, true);
            if (aVar != null) {
                SaveTask.lambda$doInBackground$0((SaveTask) ((com.kvenjoy.kdraw.editor.b) aVar).f2585c, Float.valueOf((i8 / iMin) * 0.2f));
            }
            i8++;
            outputStream2 = outputStream;
            i5 = 1;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        c0 c0Var = new c0(byteArrayOutputStream);
        Iterator<com.kvenjoy.drawsoft.lib.font.a> it4 = this.itemDir.values().iterator();
        int i9 = 0;
        while (it4.hasNext()) {
            com.kvenjoy.drawsoft.lib.font.a next2 = it4.next();
            b0 b0Var = new b0(com.kvenjoy.drawsoft.lib.font.a.c(this.version, next2.f2508a));
            if (c0Var.f5856c) {
                throw new IOException("Stream has already been finished");
            }
            if (c0Var.f5857d != null) {
                c0Var.a();
            }
            c0Var.f5857d = new c0.a(b0Var);
            c0Var.f5859g.add(b0Var);
            b0 b0Var2 = c0Var.f5857d.f5870a;
            if (b0Var2.f5841a == -1) {
                b0Var2.setMethod(c0Var.f);
            }
            Iterator<com.kvenjoy.drawsoft.lib.font.a> it5 = it4;
            if (b0Var2.getTime() == j5) {
                b0Var2.setTime(System.currentTimeMillis());
            }
            b0 b0Var3 = c0Var.f5857d.f5870a;
            int i10 = c0Var.f5868q;
            if (i10 == 3 && b0Var3.f5841a == 8) {
                it = it5;
                if (b0Var3.f5842c == j5) {
                    i10 = 2;
                }
            } else {
                it = it5;
            }
            if (b0Var3.f5841a == 0) {
                if (b0Var3.f5842c == j5) {
                    throw new ZipException("uncompressed size is required for STORED method when not writing to a file");
                }
                if (b0Var3.getCrc() == j5) {
                    throw new ZipException("crc checksum is required for STORED method when not writing to a file");
                }
                b0 b0Var4 = c0Var.f5857d.f5870a;
                b0Var4.setCompressedSize(b0Var4.f5842c);
            }
            b0 b0Var5 = c0Var.f5857d.f5870a;
            if ((b0Var5.f5842c >= 4294967295L || b0Var5.getCompressedSize() >= 4294967295L) && i10 == 2) {
                throw new a0(c0Var.f5857d.f5870a.getName() + "'s size exceeds the limit of 4GByte.");
            }
            b0 b0Var6 = c0Var.f5857d.f5870a;
            if (i10 == i5 || b0Var6.f5842c >= 4294967295L || b0Var6.getCompressedSize() >= 4294967295L) {
                z zVarB = c0Var.b(c0Var.f5857d.f5870a);
                d0 d0Var = d0.f5878c;
                b0 b0Var7 = c0Var.f5857d.f5870a;
                if (b0Var7.f5841a == 0) {
                    j6 = -1;
                    if (b0Var7.f5842c != -1) {
                        d0Var = new d0(c0Var.f5857d.f5870a.f5842c);
                    }
                } else {
                    j6 = -1;
                }
                zVarB.f5993a = d0Var;
                zVarB.f5994c = d0Var;
                c0Var.f5857d.f5870a.g();
            } else {
                j6 = -1;
            }
            int i11 = c0Var.f5857d.f5870a.f5841a;
            String name = b0Var.getName();
            e0 e0Var = c0Var.f5864l;
            boolean zB = e0Var.b(name);
            e0Var.b(b0Var.getName());
            ByteBuffer byteBufferC = e0Var.c(b0Var.getName());
            c0.b bVar = c0.b.f5873c;
            c0.b bVar2 = c0Var.o;
            if (bVar2 != bVar) {
                c0.b bVar3 = c0.b.f5872b;
                if (bVar2 == bVar3 || !zB) {
                    b0Var.a(new m(b0Var.getName(), byteBufferC.array(), byteBufferC.arrayOffset(), byteBufferC.limit() - byteBufferC.position()));
                }
                String comment = b0Var.getComment();
                if (comment != null && !GcodePreprocessorUtils.EMPTY.equals(comment)) {
                    boolean zB2 = e0Var.b(comment);
                    if (bVar2 == bVar3 || !zB2) {
                        e0Var.b(b0Var.getName());
                        ByteBuffer byteBufferC2 = e0Var.c(comment);
                        b0Var.a(new l(comment, byteBufferC2.array(), byteBufferC2.arrayOffset(), byteBufferC2.limit() - byteBufferC2.position()));
                    }
                }
            }
            byte[] extra = b0Var.getExtra();
            if (extra == null) {
                extra = b0.f5839k;
            }
            int iLimit = byteBufferC.limit() - byteBufferC.position();
            int i12 = iLimit + 30;
            byte[] bArr = new byte[extra.length + i12];
            System.arraycopy(c0.f5852w, 0, bArr, 0, 4);
            int i13 = b0Var.f5841a;
            k0 k0Var = z.f5991g;
            k0.d(b0Var.d(k0Var) != null ? 45 : i13 == 8 ? 20 : 10, 4, bArr);
            w4.g gVar = new w4.g();
            gVar.f5894a = c0Var.f5866n;
            if (i13 == 8) {
                gVar.f5895c = true;
            }
            gVar.a(bArr, 6);
            k0.d(i13, 8, bArr);
            Iterator<com.kvenjoy.drawsoft.lib.font.a> it6 = it;
            ByteArrayOutputStream byteArrayOutputStream2 = byteArrayOutputStream;
            l0.e(c0Var.f5869r, b0Var.getTime(), bArr, 10);
            byte[] bArr2 = c0.f5850u;
            if (i13 != 8) {
                i6 = i9;
                byteBuffer = byteBufferC;
                i0.c(b0Var.getCrc(), bArr, 14);
            } else {
                i6 = i9;
                byteBuffer = byteBufferC;
                System.arraycopy(bArr2, 0, bArr, 14, 4);
            }
            if (c0Var.f5857d.f5870a.d(k0Var) != null) {
                aVar2 = next2;
                i0.c(4294967295L, bArr, 18);
                i0.c(4294967295L, bArr, 22);
            } else {
                aVar2 = next2;
                if (i13 != 8) {
                    i0.c(b0Var.f5842c, bArr, 18);
                    i0.c(b0Var.f5842c, bArr, 22);
                } else {
                    i7 = 0;
                    System.arraycopy(bArr2, 0, bArr, 18, 4);
                    System.arraycopy(bArr2, 0, bArr, 22, 4);
                    k0.d(iLimit, 26, bArr);
                    k0.d(extra.length, 28, bArr);
                    System.arraycopy(byteBuffer.array(), byteBuffer.arrayOffset(), bArr, 30, iLimit);
                    System.arraycopy(extra, i7, bArr, i12, extra.length);
                    k.a aVar6 = c0Var.f5860h;
                    c0Var.f5863k.put(b0Var, Long.valueOf(aVar6.f));
                    c0Var.f5857d.getClass();
                    c0Var.d(bArr);
                    c0Var.f5857d.f5871b = aVar6.f;
                    aVar2.k(new DataOutputStream(c0Var), false);
                    c0Var.a();
                    if (aVar == null) {
                        i9 = i6 + 1;
                        SaveTask.lambda$doInBackground$0((SaveTask) ((com.kvenjoy.kdraw.editor.b) aVar).f2585c, Float.valueOf(((i9 / this.numSize) * 0.8f) + 0.2f));
                    } else {
                        i9 = i6;
                    }
                    outputStream2 = outputStream;
                    j5 = j6;
                    it4 = it6;
                    byteArrayOutputStream = byteArrayOutputStream2;
                    i5 = 1;
                }
            }
            i7 = 0;
            k0.d(iLimit, 26, bArr);
            k0.d(extra.length, 28, bArr);
            System.arraycopy(byteBuffer.array(), byteBuffer.arrayOffset(), bArr, 30, iLimit);
            System.arraycopy(extra, i7, bArr, i12, extra.length);
            k.a aVar62 = c0Var.f5860h;
            c0Var.f5863k.put(b0Var, Long.valueOf(aVar62.f));
            c0Var.f5857d.getClass();
            c0Var.d(bArr);
            c0Var.f5857d.f5871b = aVar62.f;
            aVar2.k(new DataOutputStream(c0Var), false);
            c0Var.a();
            if (aVar == null) {
            }
            outputStream2 = outputStream;
            j5 = j6;
            it4 = it6;
            byteArrayOutputStream = byteArrayOutputStream2;
            i5 = 1;
        }
        c0Var.close();
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        outputStream2.write(byteArray);
        File file = this.tempFile;
        if (file != null) {
            file.delete();
        }
        File fileCreateTempFile = File.createTempFile("kvenjoy", GCODE_FONT_EXP);
        this.tempFile = fileCreateTempFile;
        fileCreateTempFile.deleteOnExit();
        FileOutputStream fileOutputStream = new FileOutputStream(this.tempFile);
        fileOutputStream.write(byteArray);
        fileOutputStream.close();
        this.zipFile = new h0(this.tempFile);
    }
}
