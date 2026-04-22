package com.kvenjoy.kdraw.virtual.model;

import java.nio.FloatBuffer;
import javax.microedition.khronos.opengles.GL10;
import r2.c;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class AxisModel implements Model {
    private final FloatBuffer xBuffer = c.a(new float[]{0.0f, 0.0f, 50.0f, 0.0f});
    private final FloatBuffer yBuffer = c.a(new float[]{0.0f, 0.0f, 0.0f, 50.0f});
    private final FloatBuffer zBuffer = c.a(new float[]{0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 50.0f});

    @Override // com.kvenjoy.kdraw.virtual.model.Model
    public void draw(GL10 gl10) {
        gl10.glEnableClientState(32884);
        gl10.glLineWidth(1.0f);
        gl10.glColor4f(1.0f, 0.0f, 0.0f, 1.0f);
        gl10.glVertexPointer(2, 5126, 0, this.xBuffer);
        gl10.glDrawArrays(1, 0, 2);
        gl10.glDisableClientState(32884);
        gl10.glEnableClientState(32884);
        gl10.glLineWidth(1.0f);
        gl10.glColor4f(0.0f, 1.0f, 0.0f, 1.0f);
        gl10.glVertexPointer(2, 5126, 0, this.yBuffer);
        gl10.glDrawArrays(1, 0, 2);
        gl10.glDisableClientState(32884);
        gl10.glEnableClientState(32884);
        gl10.glLineWidth(1.0f);
        gl10.glColor4f(0.0f, 0.0f, 1.0f, 1.0f);
        gl10.glVertexPointer(3, 5126, 0, this.zBuffer);
        gl10.glDrawArrays(1, 0, 2);
        gl10.glDisableClientState(32884);
    }
}
