package com.kvenjoy.kdraw.virtual.model;

import android.opengl.Matrix;
import java.nio.FloatBuffer;
import javax.microedition.khronos.opengles.GL10;
import o2.k;
import r2.c;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class ToolModel implements Model {
    private final float[] vertex;
    private final FloatBuffer vertexBuff;
    public final k position = new k();
    public float scaleFactor = 1.0f;
    private final float[] vertexMatrix = {1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f};
    private final float[] vertexTemp = new float[16];

    public ToolModel() {
        float[] fArr = {0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f};
        this.vertex = fArr;
        this.vertexBuff = c.a(fArr);
    }

    @Override // com.kvenjoy.kdraw.virtual.model.Model
    public void draw(GL10 gl10) {
        float[] fArr = this.vertexMatrix;
        System.arraycopy(fArr, 0, this.vertexTemp, 0, fArr.length);
        float[] fArr2 = this.vertexTemp;
        k kVar = this.position;
        Matrix.translateM(fArr2, 0, kVar.f4116x, kVar.f4117y, kVar.f4118z);
        Matrix.scaleM(this.vertexTemp, 0, 0.0f, 0.0f, 1.0f / this.scaleFactor);
        gl10.glMultMatrixf(this.vertexTemp, 0);
        gl10.glEnableClientState(32884);
        gl10.glLineWidth(8.0f);
        gl10.glColor4f(1.0f, 1.0f, 0.0f, 1.0f);
        gl10.glVertexPointer(3, 5126, 0, this.vertexBuff);
        gl10.glDrawArrays(1, 0, 2);
        gl10.glDisableClientState(32884);
    }
}
