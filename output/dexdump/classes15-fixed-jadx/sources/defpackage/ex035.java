package defpackage;

/* JADX WARN: Classes with same name are omitted, all sources:
  D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes15.fixed.dex
  D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes15.fixed.dex
  D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes15.fixed.dex
  D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes15.fixed.dex
  D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes15.fixed.dex
  synthetic
 */
/* JADX INFO: renamed from: ex
035, reason: invalid class name */
/*  JADX ERROR: Load error
    jadx.core.utils.exceptions.JadxRuntimeException: Error decode class: ex
    035
    	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:144)
    	at jadx.core.dex.nodes.ClassNode.<init>(ClassNode.java:115)
    	at jadx.core.dex.nodes.RootNode.lambda$loadClasses$0(RootNode.java:144)
    	at jadx.plugins.input.dex.DexReader.visitClasses(DexReader.java:35)
    	at jadx.plugins.input.dex.DexLoadResult.visitClasses(DexLoadResult.java:26)
    	at jadx.core.dex.nodes.RootNode.loadClasses(RootNode.java:142)
    Caused by: java.lang.IllegalArgumentException: newPosition > limit: (892547082 > 68804)
    	at java.base/java.nio.Buffer.createPositionException(Buffer.java:341)
    	at java.base/java.nio.Buffer.position(Buffer.java:316)
    	at java.base/java.nio.ByteBuffer.position(ByteBuffer.java:1516)
    	at jadx.plugins.input.dex.sections.SectionReader.absPos(SectionReader.java:82)
    	at jadx.plugins.input.dex.sections.annotations.AnnotationsParser.readAnnotationList(AnnotationsParser.java:104)
    	at jadx.plugins.input.dex.sections.annotations.AnnotationsParser.readClassAnnotations(AnnotationsParser.java:55)
    	at jadx.plugins.input.dex.sections.DexClassData.getAnnotations(DexClassData.java:190)
    	at jadx.plugins.input.dex.sections.DexClassData.getAttributes(DexClassData.java:200)
    	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:120)
    	... 5 more
    */
/* synthetic */ enum ex035 {
}
