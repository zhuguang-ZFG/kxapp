package a5;

import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.math.BigInteger;
import java.nio.channels.FileChannel;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f77a = 0;

    static {
        BigInteger bigIntegerValueOf = BigInteger.valueOf(1024L);
        bigIntegerValueOf.multiply(bigIntegerValueOf.multiply(bigIntegerValueOf.multiply(bigIntegerValueOf.multiply(bigIntegerValueOf.multiply(bigIntegerValueOf)))));
        bigIntegerValueOf.multiply(BigInteger.valueOf(1024L).multiply(BigInteger.valueOf(1152921504606846976L)));
    }

    public static boolean e(File file) {
        if (file == null) {
            return false;
        }
        try {
            if (file.isDirectory()) {
                a(file);
            }
        } catch (Exception unused) {
        }
        try {
            return file.delete();
        } catch (Exception unused2) {
            return false;
        }
    }

    public static void f(File file) throws IOException {
        if (file.isDirectory()) {
            d(file);
            return;
        }
        boolean zExists = file.exists();
        if (file.delete()) {
            return;
        }
        if (zExists) {
            throw new IOException("Unable to delete file: " + file);
        }
        throw new FileNotFoundException("File does not exist: " + file);
    }

    public static FileOutputStream g(File file) throws IOException {
        if (!file.exists()) {
            File parentFile = file.getParentFile();
            if (parentFile != null && !parentFile.mkdirs() && !parentFile.isDirectory()) {
                throw new IOException("Directory '" + parentFile + "' could not be created");
            }
        } else {
            if (file.isDirectory()) {
                throw new IOException("File '" + file + "' exists but is a directory");
            }
            if (!file.canWrite()) {
                throw new IOException("File '" + file + "' cannot be written to");
            }
        }
        return new FileOutputStream(file, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x0146 A[LOOP:2: B:66:0x0144->B:67:0x0146, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void b(File file, File file2) throws Throwable {
        FileInputStream fileInputStream;
        FileOutputStream fileOutputStream;
        FileChannel channel;
        if (!file.exists()) {
            throw new FileNotFoundException("Source '" + file + "' does not exist");
        }
        if (file.isDirectory()) {
            throw new IOException("Source '" + file + "' exists but is a directory");
        }
        if (file.getCanonicalPath().equals(file2.getCanonicalPath())) {
            throw new IOException("Source '" + file + "' and destination '" + file2 + "' are the same");
        }
        File parentFile = file2.getParentFile();
        if (parentFile != null && !parentFile.mkdirs() && !parentFile.isDirectory()) {
            throw new IOException("Destination '" + parentFile + "' directory cannot be created");
        }
        if (file2.exists() && !file2.canWrite()) {
            throw new IOException("Destination '" + file2 + "' exists but is read-only");
        }
        if (file2.exists() && file2.isDirectory()) {
            throw new IOException("Destination '" + file2 + "' exists but is a directory");
        }
        int i5 = 0;
        FileChannel channel2 = null;
        try {
            fileInputStream = new FileInputStream(file);
            try {
                fileOutputStream = new FileOutputStream(file2);
                try {
                    channel = fileInputStream.getChannel();
                    try {
                        channel2 = fileOutputStream.getChannel();
                        long size = channel.size();
                        long j5 = 0;
                        while (j5 < size) {
                            long j6 = size - j5;
                            long jTransferFrom = channel2.transferFrom(channel, j5, j6 > 31457280 ? 31457280L : j6);
                            if (jTransferFrom == 0) {
                                break;
                            } else {
                                j5 += jTransferFrom;
                            }
                        }
                        Closeable[] closeableArr = {channel2, fileOutputStream, channel, fileInputStream};
                        int i6 = e.f79a;
                        while (i5 < 4) {
                            e.a(closeableArr[i5]);
                            i5++;
                        }
                        long length = file.length();
                        long length2 = file2.length();
                        if (length == length2) {
                            file2.setLastModified(file.lastModified());
                            return;
                        }
                        throw new IOException("Failed to copy full contents from '" + file + "' to '" + file2 + "' Expected length: " + length + " Actual: " + length2);
                    } catch (Throwable th) {
                        th = th;
                        Closeable[] closeableArr2 = {channel2, fileOutputStream, channel, fileInputStream};
                        int i7 = e.f79a;
                        while (i5 < 4) {
                        }
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    channel = null;
                }
            } catch (Throwable th3) {
                th = th3;
                fileOutputStream = null;
                channel = null;
                Closeable[] closeableArr22 = {channel2, fileOutputStream, channel, fileInputStream};
                int i72 = e.f79a;
                while (i5 < 4) {
                    e.a(closeableArr22[i5]);
                    i5++;
                }
                throw th;
            }
        } catch (Throwable th4) {
            th = th4;
            fileInputStream = null;
        }
    }

    public static void a(File file) throws IOException {
        if (file.exists()) {
            if (file.isDirectory()) {
                File[] fileArrListFiles = file.listFiles();
                if (fileArrListFiles != null) {
                    IOException e5 = null;
                    for (File file2 : fileArrListFiles) {
                        try {
                            f(file2);
                        } catch (IOException e6) {
                            e5 = e6;
                        }
                    }
                    if (e5 == null) {
                        return;
                    } else {
                        throw e5;
                    }
                }
                throw new IOException("Failed to list contents of " + file);
            }
            throw new IllegalArgumentException(file + " is not a directory");
        }
        throw new IllegalArgumentException(file + " does not exist");
    }

    public static void c(File file, InputStream inputStream) {
        try {
            FileOutputStream fileOutputStreamG = g(file);
            try {
                e.b(inputStream, fileOutputStreamG);
                fileOutputStreamG.close();
            } finally {
                e.a(fileOutputStreamG);
            }
        } finally {
            e.a(inputStream);
        }
    }

    public static void d(File file) {
        boolean z5;
        File file2;
        File canonicalFile;
        File parentFile;
        File[] fileArrListFiles;
        if (!file.exists()) {
            return;
        }
        boolean zBooleanValue = false;
        if (f.f80a) {
            try {
                zBooleanValue = ((Boolean) f.f81b.invoke(null, f.f82c.invoke(file, new Object[0]))).booleanValue();
            } catch (IllegalAccessException e5) {
                throw new RuntimeException(e5);
            } catch (InvocationTargetException e6) {
                throw new RuntimeException(e6);
            }
        } else {
            if (d.f78a == '\\') {
                z5 = true;
            } else {
                z5 = false;
            }
            if (!z5) {
                if (file.getParent() == null) {
                    file2 = file;
                } else {
                    file2 = new File(file.getParentFile().getCanonicalFile(), file.getName());
                }
                if (!file2.getCanonicalFile().equals(file2.getAbsoluteFile()) || (!file.exists() && (parentFile = (canonicalFile = file.getCanonicalFile()).getParentFile()) != null && parentFile.exists() && (fileArrListFiles = parentFile.listFiles(new b(canonicalFile))) != null && fileArrListFiles.length > 0)) {
                    zBooleanValue = true;
                }
            }
        }
        if (!zBooleanValue) {
            a(file);
        }
        if (file.delete()) {
            return;
        }
        throw new IOException("Unable to delete directory " + file + ".");
    }
}
