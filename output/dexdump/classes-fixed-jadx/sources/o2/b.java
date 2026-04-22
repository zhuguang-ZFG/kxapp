package o2;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public interface b {
    /* JADX INFO: renamed from: clone */
    b mo5clone();

    void mapPoints(float[] fArr);

    void postConcat(b bVar);

    void postRotate(float f);

    void postRotate(float f, float f5, float f6);

    void postScale(float f, float f5);

    void postTranslate(float f, float f5);

    void preConcat(b bVar);

    void preRotate(float f);

    void preRotate(float f, float f5, float f6);

    void preScale(float f, float f5);

    void preSkew(float f, float f5);

    void preTranslate(float f, float f5);

    void reset();

    void setValues(float[] fArr);
}
