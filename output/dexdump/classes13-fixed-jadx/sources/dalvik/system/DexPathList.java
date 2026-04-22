package dalvik.system;

import android.system.ErrnoException;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.Array;
import java.net.MalformedURLException;
import java.net.URL;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Enumeration;
import java.util.List;
import java.util.Objects;
import java.util.function.Predicate;
import libcore.io.ClassPathURLStreamHandler;
import libcore.io.IoUtils;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes13.fixed.dex */
public final class DexPathList {
    private static final String DEX_SUFFIX = ".dex";
    private static final String zipSeparator = "!/";
    private final ClassLoader definingContext;
    private Element[] dexElements;
    private IOException[] dexElementsSuppressedExceptions;
    private final List<File> nativeLibraryDirectories;
    NativeLibraryElement[] nativeLibraryPathElements;
    private final List<File> systemNativeLibraryDirectories;

    private List<File> getAllNativeLibraryDirectories() {
        List<File> allNativeLibraryDirectories = new ArrayList<>(this.nativeLibraryDirectories);
        allNativeLibraryDirectories.addAll(this.systemNativeLibraryDirectories);
        return allNativeLibraryDirectories;
    }

    public DexPathList(ClassLoader definingContext, String librarySearchPath) {
        if (definingContext == null) {
            throw new NullPointerException("definingContext == null");
        }
        this.definingContext = definingContext;
        this.nativeLibraryDirectories = splitPaths(librarySearchPath, false);
        this.systemNativeLibraryDirectories = splitPaths(System.getProperty("java.library.path"), true);
        this.nativeLibraryPathElements = makePathElements(getAllNativeLibraryDirectories());
    }

    public DexPathList(ClassLoader definingContext, String dexPath, String librarySearchPath, File optimizedDirectory) {
        this(definingContext, dexPath, librarySearchPath, optimizedDirectory, false);
    }

    DexPathList(ClassLoader definingContext, String dexPath, String librarySearchPath, File optimizedDirectory, boolean isTrusted) {
        if (definingContext == null) {
            throw new NullPointerException("definingContext == null");
        }
        if (dexPath == null) {
            throw new NullPointerException("dexPath == null");
        }
        if (optimizedDirectory != null) {
            if (!optimizedDirectory.exists()) {
                throw new IllegalArgumentException("optimizedDirectory doesn't exist: " + optimizedDirectory);
            }
            if (!optimizedDirectory.canRead() || !optimizedDirectory.canWrite()) {
                throw new IllegalArgumentException("optimizedDirectory not readable/writable: " + optimizedDirectory);
            }
        }
        this.definingContext = definingContext;
        ArrayList<IOException> suppressedExceptions = new ArrayList<>();
        this.dexElements = makeDexElements(splitDexPath(dexPath), optimizedDirectory, suppressedExceptions, definingContext, isTrusted);
        this.nativeLibraryDirectories = splitPaths(librarySearchPath, false);
        this.systemNativeLibraryDirectories = splitPaths(System.getProperty("java.library.path"), true);
        this.nativeLibraryPathElements = makePathElements(getAllNativeLibraryDirectories());
        if (suppressedExceptions.size() > 0) {
            this.dexElementsSuppressedExceptions = (IOException[]) suppressedExceptions.toArray(new IOException[suppressedExceptions.size()]);
        } else {
            this.dexElementsSuppressedExceptions = null;
        }
    }

    public String toString() {
        return "DexPathList[" + Arrays.toString(this.dexElements) + ",nativeLibraryDirectories=" + Arrays.toString(getAllNativeLibraryDirectories().toArray()) + "]";
    }

    public List<File> getNativeLibraryDirectories() {
        return this.nativeLibraryDirectories;
    }

    public void addDexPath(String dexPath, File optimizedDirectory) throws ErrnoException {
        addDexPath(dexPath, optimizedDirectory, false);
    }

    public void addDexPath(String dexPath, File optimizedDirectory, boolean isTrusted) throws ErrnoException {
        IOException[] iOExceptionArr;
        List<IOException> suppressedExceptionList = new ArrayList<>();
        Element[] newElements = makeDexElements(splitDexPath(dexPath), optimizedDirectory, suppressedExceptionList, this.definingContext, isTrusted);
        if (newElements != null && newElements.length > 0) {
            this.dexElements = (Element[]) concat(Element.class, this.dexElements, newElements);
        }
        if (suppressedExceptionList.size() > 0) {
            IOException[] newSuppExceptions = (IOException[]) suppressedExceptionList.toArray(new IOException[suppressedExceptionList.size()]);
            IOException[] iOExceptionArr2 = this.dexElementsSuppressedExceptions;
            if (iOExceptionArr2 != null) {
                iOExceptionArr = (IOException[]) concat(IOException.class, iOExceptionArr2, newSuppExceptions);
            } else {
                iOExceptionArr = newSuppExceptions;
            }
            this.dexElementsSuppressedExceptions = iOExceptionArr;
        }
    }

    private static <T> T[] concat(Class<T> cls, T[] tArr, T[] tArr2) {
        T[] tArr3 = (T[]) ((Object[]) Array.newInstance((Class<?>) cls, tArr.length + tArr2.length));
        System.arraycopy(tArr, 0, tArr3, 0, tArr.length);
        System.arraycopy(tArr2, 0, tArr3, tArr.length, tArr2.length);
        return tArr3;
    }

    void initByteBufferDexPath(ByteBuffer[] dexFiles) throws IOException {
        if (dexFiles == null) {
            throw new NullPointerException("dexFiles == null");
        }
        if (Arrays.stream(dexFiles).anyMatch(new Predicate() { // from class: dalvik.system.DexPathList$$ExternalSyntheticLambda0
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return DexPathList.lambda$initByteBufferDexPath$0((ByteBuffer) obj);
            }
        })) {
            throw new NullPointerException("dexFiles contains a null Buffer!");
        }
        if (this.dexElements != null || this.dexElementsSuppressedExceptions != null) {
            throw new IllegalStateException("Should only be called once");
        }
        List<IOException> suppressedExceptions = new ArrayList<>();
        try {
            DexFile dex = new DexFile(dexFiles, this.definingContext, (Element[]) null);
            this.dexElements = new Element[]{new Element(dex)};
        } catch (IOException suppressed) {
            System.logE("Unable to load dex files", suppressed);
            suppressedExceptions.add(suppressed);
            this.dexElements = new Element[0];
        }
        if (suppressedExceptions.size() > 0) {
            this.dexElementsSuppressedExceptions = (IOException[]) suppressedExceptions.toArray(new IOException[suppressedExceptions.size()]);
        }
    }

    static /* synthetic */ boolean lambda$initByteBufferDexPath$0(ByteBuffer v) {
        return v == null;
    }

    void maybeRunBackgroundVerification(ClassLoader loader) {
        for (Element element : this.dexElements) {
            if (element.dexFile != null && !element.dexFile.isBackedByOatFile()) {
                element.dexFile.verifyInBackground(loader);
            }
        }
    }

    private static List<File> splitDexPath(String path) throws ErrnoException {
        return splitPaths(path, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static java.util.List<java.io.File> splitPaths(java.lang.String r7, boolean r8) throws android.system.ErrnoException {
        /*
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            if (r7 == 0) goto L32
            java.lang.String r1 = java.io.File.pathSeparator
            java.lang.String[] r1 = r7.split(r1)
            int r2 = r1.length
            r3 = 0
        Lf:
            if (r3 >= r2) goto L32
            r4 = r1[r3]
            if (r8 == 0) goto L27
            libcore.io.Os r5 = libcore.io.Libcore.os     // Catch: android.system.ErrnoException -> L25
            android.system.StructStat r5 = r5.stat(r4)     // Catch: android.system.ErrnoException -> L25
            int r6 = r5.st_mode     // Catch: android.system.ErrnoException -> L25
            boolean r6 = android.system.OsConstants.S_ISDIR(r6)     // Catch: android.system.ErrnoException -> L25
            if (r6 != 0) goto L24
            goto L2f
        L24:
            goto L27
        L25:
            r5 = move-exception
            goto L2f
        L27:
            java.io.File r5 = new java.io.File
            r5.<init>(r4)
            r0.add(r5)
        L2f:
            int r3 = r3 + 1
            goto Lf
        L32:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: dalvik.system.DexPathList.splitPaths(java.lang.String, boolean):java.util.List");
    }

    public static Element[] makeInMemoryDexElements(ByteBuffer[] dexFiles, List<IOException> suppressedExceptions) {
        int elementPos;
        IOException suppressed;
        DexFile dex;
        Element[] elements = new Element[dexFiles.length];
        int elementPos2 = 0;
        for (ByteBuffer buf : dexFiles) {
            try {
                dex = new DexFile(new ByteBuffer[]{buf}, (ClassLoader) null, (Element[]) null);
                elementPos = elementPos2 + 1;
            } catch (IOException e) {
                elementPos = elementPos2;
                suppressed = e;
            }
            try {
                elements[elementPos2] = new Element(dex);
            } catch (IOException e2) {
                suppressed = e2;
                System.logE("Unable to load dex file: " + buf, suppressed);
                suppressedExceptions.add(suppressed);
            }
            elementPos2 = elementPos;
        }
        if (elementPos2 != elements.length) {
            return (Element[]) Arrays.copyOf(elements, elementPos2);
        }
        return elements;
    }

    private static Element[] makeDexElements(List<File> files, File optimizedDirectory, List<IOException> suppressedExceptions, ClassLoader loader) {
        return makeDexElements(files, optimizedDirectory, suppressedExceptions, loader, false);
    }

    private static Element[] makeDexElements(List<File> files, File optimizedDirectory, List<IOException> suppressedExceptions, ClassLoader loader, boolean isTrusted) {
        int elementsPos;
        IOException suppressed;
        Element[] elements = new Element[files.size()];
        int elementsPos2 = 0;
        for (File file : files) {
            if (file.isDirectory()) {
                elements[elementsPos2] = new Element(file);
                elementsPos2++;
            } else if (file.isFile()) {
                String name = file.getName();
                DexFile dex = null;
                if (name.endsWith(DEX_SUFFIX)) {
                    try {
                        dex = loadDexFile(file, optimizedDirectory, loader, elements);
                        if (dex != null) {
                            elementsPos = elementsPos2 + 1;
                            try {
                                elements[elementsPos2] = new Element(dex, null);
                                elementsPos2 = elementsPos;
                            } catch (IOException e) {
                                suppressed = e;
                                System.logE("Unable to load dex file: " + file, suppressed);
                                suppressedExceptions.add(suppressed);
                                elementsPos2 = elementsPos;
                            }
                        }
                    } catch (IOException e2) {
                        elementsPos = elementsPos2;
                        suppressed = e2;
                    }
                } else {
                    try {
                        dex = loadDexFile(file, optimizedDirectory, loader, elements);
                    } catch (IOException suppressed2) {
                        suppressedExceptions.add(suppressed2);
                    }
                    if (dex == null) {
                        elements[elementsPos2] = new Element(file);
                        elementsPos2++;
                    } else {
                        elements[elementsPos2] = new Element(dex, file);
                        elementsPos2++;
                    }
                }
                if (dex != null && isTrusted) {
                    dex.setTrusted();
                }
            } else {
                System.logW("ClassLoader referenced unknown path: " + file);
            }
        }
        if (elementsPos2 != elements.length) {
            return (Element[]) Arrays.copyOf(elements, elementsPos2);
        }
        return elements;
    }

    private static DexFile loadDexFile(File file, File optimizedDirectory, ClassLoader loader, Element[] elements) throws IOException {
        if (optimizedDirectory == null) {
            return new DexFile(file, loader, elements);
        }
        String optimizedPath = optimizedPathFor(file, optimizedDirectory);
        return DexFile.loadDex(file.getPath(), optimizedPath, 0, loader, elements);
    }

    private static String optimizedPathFor(File path, File optimizedDirectory) {
        String fileName = path.getName();
        if (!fileName.endsWith(DEX_SUFFIX)) {
            int lastDot = fileName.lastIndexOf(".");
            if (lastDot < 0) {
                fileName = fileName + DEX_SUFFIX;
            } else {
                StringBuilder sb = new StringBuilder(lastDot + 4);
                sb.append((CharSequence) fileName, 0, lastDot);
                sb.append(DEX_SUFFIX);
                fileName = sb.toString();
            }
        }
        File result = new File(optimizedDirectory, fileName);
        return result.getPath();
    }

    private static Element[] makePathElements(List<File> files, File optimizedDirectory, List<IOException> suppressedExceptions) {
        return makeDexElements(files, optimizedDirectory, suppressedExceptions, null);
    }

    private static NativeLibraryElement[] makePathElements(List<File> files) {
        NativeLibraryElement[] elements = new NativeLibraryElement[files.size()];
        int elementsPos = 0;
        for (File file : files) {
            String path = file.getPath();
            if (path.contains(zipSeparator)) {
                String[] split = path.split(zipSeparator, 2);
                File zip = new File(split[0]);
                String dir = split[1];
                elements[elementsPos] = new NativeLibraryElement(zip, dir);
                elementsPos++;
            } else if (file.isDirectory()) {
                elements[elementsPos] = new NativeLibraryElement(file);
                elementsPos++;
            }
        }
        if (elementsPos != elements.length) {
            return (NativeLibraryElement[]) Arrays.copyOf(elements, elementsPos);
        }
        return elements;
    }

    public Class<?> findClass(String name, List<Throwable> suppressed) {
        for (Element element : this.dexElements) {
            Class<?> clazz = element.findClass(name, this.definingContext, suppressed);
            if (clazz != null) {
                return clazz;
            }
        }
        IOException[] iOExceptionArr = this.dexElementsSuppressedExceptions;
        if (iOExceptionArr != null) {
            suppressed.addAll(Arrays.asList(iOExceptionArr));
            return null;
        }
        return null;
    }

    public URL findResource(String name) {
        for (Element element : this.dexElements) {
            URL url = element.findResource(name);
            if (url != null) {
                return url;
            }
        }
        return null;
    }

    public Enumeration<URL> findResources(String name) {
        ArrayList<URL> result = new ArrayList<>();
        for (Element element : this.dexElements) {
            URL url = element.findResource(name);
            if (url != null) {
                result.add(url);
            }
        }
        return Collections.enumeration(result);
    }

    public String findLibrary(String libraryName) {
        String fileName = System.mapLibraryName(libraryName);
        for (NativeLibraryElement element : this.nativeLibraryPathElements) {
            String path = element.findNativeLibrary(fileName);
            if (path != null) {
                return path;
            }
        }
        return null;
    }

    List<String> getDexPaths() {
        List<String> dexPaths = new ArrayList<>();
        for (Element e : this.dexElements) {
            String dexPath = e.getDexPath();
            if (dexPath != null) {
                dexPaths.add(dexPath);
            }
        }
        return dexPaths;
    }

    public void addNativePath(Collection<String> libPaths) {
        if (libPaths.isEmpty()) {
            return;
        }
        List<File> libFiles = new ArrayList<>(libPaths.size());
        for (String path : libPaths) {
            libFiles.add(new File(path));
        }
        ArrayList<NativeLibraryElement> newPaths = new ArrayList<>(this.nativeLibraryPathElements.length + libPaths.size());
        newPaths.addAll(Arrays.asList(this.nativeLibraryPathElements));
        for (NativeLibraryElement element : makePathElements(libFiles)) {
            if (!newPaths.contains(element)) {
                newPaths.add(element);
            }
        }
        this.nativeLibraryPathElements = (NativeLibraryElement[]) newPaths.toArray(new NativeLibraryElement[newPaths.size()]);
    }

    static class Element {
        private final DexFile dexFile;
        private boolean initialized;
        private final File path;
        private final Boolean pathIsDirectory;
        private ClassPathURLStreamHandler urlHandler;

        public Element(DexFile dexFile, File dexZipPath) {
            if (dexFile == null && dexZipPath == null) {
                throw new NullPointerException("Either dexFile or path must be non-null");
            }
            this.dexFile = dexFile;
            this.path = dexZipPath;
            this.pathIsDirectory = dexZipPath == null ? null : Boolean.valueOf(dexZipPath.isDirectory());
        }

        public Element(DexFile dexFile) {
            this(dexFile, null);
        }

        public Element(File path) {
            this(null, path);
        }

        @Deprecated
        public Element(File dir, boolean isDirectory, File zip, DexFile dexFile) {
            this(dir != null ? null : dexFile, dir != null ? dir : zip);
            System.err.println("Warning: Using deprecated Element constructor. Do not use internal APIs, this constructor will be removed in the future.");
            if (dir != null && (zip != null || dexFile != null)) {
                throw new IllegalArgumentException("Using dir and zip|dexFile no longer supported.");
            }
            if (isDirectory) {
                if (zip != null || dexFile != null) {
                    throw new IllegalArgumentException("Unsupported argument combination.");
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public String getDexPath() {
            File file = this.path;
            if (file != null) {
                if (file.isDirectory()) {
                    return null;
                }
                return this.path.getAbsolutePath();
            }
            DexFile dexFile = this.dexFile;
            if (dexFile != null) {
                return dexFile.getName();
            }
            return null;
        }

        public String toString() {
            if (this.dexFile == null) {
                return (this.pathIsDirectory.booleanValue() ? "directory \"" : "zip file \"") + this.path + "\"";
            }
            if (this.path == null) {
                return "dex file \"" + this.dexFile + "\"";
            }
            return "zip file \"" + this.path + "\"";
        }

        public synchronized void maybeInit() {
            if (this.initialized) {
                return;
            }
            if (this.path == null || this.pathIsDirectory.booleanValue()) {
                this.initialized = true;
                return;
            }
            try {
                this.urlHandler = new ClassPathURLStreamHandler(this.path.getPath(), false);
            } catch (IOException ioe) {
                System.logE("Unable to open zip file: " + this.path, ioe);
                this.urlHandler = null;
            }
            this.initialized = true;
        }

        public Class<?> findClass(String name, ClassLoader definingContext, List<Throwable> suppressed) {
            DexFile dexFile = this.dexFile;
            if (dexFile != null) {
                return dexFile.loadClassBinaryName(name, definingContext, suppressed);
            }
            return null;
        }

        public URL findResource(String name) {
            maybeInit();
            ClassPathURLStreamHandler classPathURLStreamHandler = this.urlHandler;
            if (classPathURLStreamHandler != null) {
                return classPathURLStreamHandler.getEntryUrlOrNull(name);
            }
            File file = this.path;
            if (file != null && file.isDirectory()) {
                File resourceFile = new File(this.path, name);
                if (resourceFile.exists()) {
                    try {
                        return resourceFile.toURI().toURL();
                    } catch (MalformedURLException ex) {
                        throw new RuntimeException(ex);
                    }
                }
                return null;
            }
            return null;
        }
    }

    static class NativeLibraryElement {
        private boolean initialized;
        private final File path;
        private ClassPathURLStreamHandler urlHandler;
        private final String zipDir;

        public NativeLibraryElement(File dir) {
            this.path = dir;
            this.zipDir = null;
        }

        public NativeLibraryElement(File zip, String zipDir) {
            this.path = zip;
            this.zipDir = zipDir;
            if (zipDir == null) {
                throw new IllegalArgumentException();
            }
        }

        public String toString() {
            if (this.zipDir == null) {
                return "directory \"" + this.path + "\"";
            }
            return "zip file \"" + this.path + "\"" + (!this.zipDir.isEmpty() ? ", dir \"" + this.zipDir + "\"" : "");
        }

        public synchronized void maybeInit() {
            if (this.initialized) {
                return;
            }
            if (this.zipDir == null) {
                this.initialized = true;
                return;
            }
            try {
                this.urlHandler = new ClassPathURLStreamHandler(this.path.getPath(), false);
            } catch (IOException ioe) {
                System.logE("Unable to open zip file: " + this.path, ioe);
                this.urlHandler = null;
            }
            this.initialized = true;
        }

        public String findNativeLibrary(String name) {
            maybeInit();
            if (this.zipDir == null) {
                String entryPath = new File(this.path, name).getPath();
                if (IoUtils.canOpenReadOnly(entryPath)) {
                    return entryPath;
                }
                return null;
            }
            if (this.urlHandler != null) {
                String entryName = this.zipDir + '/' + name;
                if (this.urlHandler.isEntryStored(entryName)) {
                    return this.path.getPath() + DexPathList.zipSeparator + entryName;
                }
                return null;
            }
            return null;
        }

        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (!(o instanceof NativeLibraryElement)) {
                return false;
            }
            NativeLibraryElement that = (NativeLibraryElement) o;
            return Objects.equals(this.path, that.path) && Objects.equals(this.zipDir, that.zipDir);
        }

        public int hashCode() {
            return Objects.hash(this.path, this.zipDir);
        }
    }
}
