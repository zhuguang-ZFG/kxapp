package com.kvenjoy.kdraw.virtual;

import android.opengl.GLSurfaceView;
import android.opengl.GLU;
import com.kvenjoy.kdraw.virtual.VisualizerUtils;
import com.kvenjoy.kdraw.virtual.model.AxisModel;
import com.kvenjoy.kdraw.virtual.model.LineSegment;
import com.kvenjoy.kdraw.virtual.model.Position;
import com.kvenjoy.kdraw.virtual.model.ToolModel;
import com.kvenjoy.kdraw.virtual.model.UnitUtils;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.util.List;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;
import o2.d;
import o2.k;
import r2.c;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class VirtualRender implements GLSurfaceView.Renderer {
    private static final float touchMultiplier = 0.5f;
    public static float zoomMultiplier = 1.0f;
    private float arcLength;
    private float aspectRatio;
    private final AxisModel axisModel;
    private List<LineSegment> gcodeLineList;
    private GcodeViewParse gcvp;
    private final k machineCoord;
    private float maxSide;
    private float minArcLength;
    private float objectHeight;
    private k objectMax;
    private k objectMin;
    private float objectWidth;
    private float scaleFactor;
    private float scaleFactorBase;
    private final ToolModel toolModel;
    private k translationVectorH;
    private k translationVectorV;
    private final k workCoord;
    private int xSize;
    private int ySize;
    private InputStream gcodeFile = null;
    private boolean processedGcodeFile = false;
    private boolean isDrawable = false;
    private int currentCommandNumber = 0;
    private int lastCommandNumber = 0;
    private boolean colorArrayDirty = false;
    private boolean vertexArrayDirty = false;
    private int numberOfVertices = -1;
    private float[] lineVertexData = null;
    private byte[] lineColorData = null;
    private FloatBuffer lineVertexBuffer = null;
    private ByteBuffer lineColorBuffer = null;
    private float panMultiplierX = 1.0f;
    private float panMultiplierY = 1.0f;
    private boolean cancel = false;
    private final k eye = new k(0.0f, 0.0f, 1.5f);
    private k center = new k();
    private final k rotation = new k(0.0f, -30.0f, 0.0f);

    public VirtualRender() {
        setVerticalTranslationVector();
        setHorizontalTranslationVector();
        this.axisModel = new AxisModel();
        this.toolModel = new ToolModel();
        this.machineCoord = new k();
        this.workCoord = new k();
        this.objectMin = new k();
        this.objectMax = new k();
    }

    private void createVertexBuffers() {
        int size = this.gcodeLineList.size() * 2;
        this.numberOfVertices = size;
        this.lineVertexData = new float[size * 3];
        this.lineColorData = new byte[size * 4];
        int i5 = 0;
        int i6 = 0;
        for (LineSegment lineSegment : this.gcodeLineList) {
            VisualizerUtils.Color color = lineSegment.isArc() ? VisualizerUtils.Color.RED : lineSegment.isFastTraverse() ? VisualizerUtils.Color.BLUE : lineSegment.isZMovement() ? VisualizerUtils.Color.GREEN : VisualizerUtils.Color.WHITE;
            if (lineSegment.getLineNumber() <= this.currentCommandNumber) {
                color = VisualizerUtils.Color.GRAY;
            }
            k start = lineSegment.getStart();
            k end = lineSegment.getEnd();
            byte[] bytes = color.getBytes();
            byte[] bArr = this.lineColorData;
            int i7 = i6 + 1;
            bArr[i6] = bytes[0];
            int i8 = i7 + 1;
            bArr[i7] = bytes[1];
            int i9 = i8 + 1;
            bArr[i8] = bytes[2];
            int i10 = i9 + 1;
            bArr[i9] = 1;
            int i11 = i10 + 1;
            bArr[i10] = bytes[0];
            int i12 = i11 + 1;
            bArr[i11] = bytes[1];
            int i13 = i12 + 1;
            bArr[i12] = bytes[2];
            i6 = i13 + 1;
            bArr[i13] = 1;
            float[] fArr = this.lineVertexData;
            int i14 = i5 + 1;
            fArr[i5] = start.f4116x;
            int i15 = i14 + 1;
            fArr[i14] = start.f4117y;
            int i16 = i15 + 1;
            fArr[i15] = start.f4118z;
            int i17 = i16 + 1;
            fArr[i16] = end.f4116x;
            int i18 = i17 + 1;
            fArr[i17] = end.f4117y;
            i5 = i18 + 1;
            fArr[i18] = end.f4118z;
            if (this.cancel) {
                return;
            }
        }
    }

    private void renderModel(GL10 gl10) {
        if (this.colorArrayDirty) {
            updateGLColorArray(gl10);
            this.colorArrayDirty = false;
        }
        if (this.vertexArrayDirty) {
            updateGLGeometryArray(gl10);
            this.vertexArrayDirty = false;
        }
        gl10.glEnableClientState(32884);
        gl10.glEnableClientState(32886);
        gl10.glLineWidth(1.0f);
        gl10.glColorPointer(4, 5121, 0, this.lineColorBuffer);
        gl10.glVertexPointer(3, 5126, 0, this.lineVertexBuffer);
        gl10.glDrawArrays(1, 0, this.numberOfVertices);
        gl10.glDisableClientState(32886);
        gl10.glDisableClientState(32884);
    }

    private void setHorizontalTranslationVector() {
        float fA = d.a(this.rotation.f4116x);
        float fA2 = d.a(this.rotation.f4116x);
        k kVar = new k(fA, d.a(this.rotation.f4117y) * fA2, d.a(this.rotation.f4117y) * fA2);
        this.translationVectorH = kVar;
        kVar.m10nor();
    }

    private void setVerticalTranslationVector() {
        k kVar = new k(0.0f, d.a(this.rotation.f4117y), d.a(this.rotation.f4117y));
        this.translationVectorV = kVar;
        kVar.m10nor();
    }

    private void setupPerpective(GL10 gl10) {
        gl10.glEnable(2929);
        gl10.glMatrixMode(5889);
        gl10.glLoadIdentity();
        GLU.gluPerspective(gl10, 45.0f, this.aspectRatio, 0.1f, 100.0f);
        k kVar = this.eye;
        GLU.gluLookAt(gl10, kVar.f4116x, kVar.f4117y, kVar.f4118z, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f);
        gl10.glMatrixMode(5888);
        gl10.glLoadIdentity();
    }

    private void update() {
        this.toolModel.position.set(this.workCoord);
        this.toolModel.scaleFactor = this.scaleFactor;
    }

    private void updateGLGeometryArray(GL10 gl10) {
        FloatBuffer floatBuffer = this.lineVertexBuffer;
        if (floatBuffer != null) {
            floatBuffer.clear();
            if (this.lineVertexBuffer.remaining() < this.lineVertexData.length) {
                this.lineVertexBuffer = null;
            }
        }
        FloatBuffer floatBuffer2 = this.lineVertexBuffer;
        if (floatBuffer2 == null) {
            this.lineVertexBuffer = c.a(this.lineVertexData);
        } else {
            floatBuffer2.put(this.lineVertexData);
        }
        this.lineVertexBuffer.flip();
        this.lineVertexData = null;
    }

    public void dispose() {
        this.lineColorBuffer = null;
        this.lineVertexBuffer = null;
        this.gcodeLineList = null;
        this.isDrawable = false;
        this.numberOfVertices = 0;
        this.cancel = true;
    }

    public void generateObject() {
        try {
            this.gcvp = new GcodeViewParse();
            this.gcodeLineList = this.gcvp.toObjRedux(VisualizerUtils.readFiletoArrayList(this.gcodeFile), 0.3f);
            if (this.cancel) {
                return;
            }
            this.objectMin = this.gcvp.getMinimumExtremes();
            this.objectMax = this.gcvp.getMaximumExtremes();
            if (this.gcodeLineList.size() == 0) {
                return;
            }
            List<LineSegment> list = this.gcodeLineList;
            this.lastCommandNumber = list.get(list.size() - 1).getLineNumber();
            this.center = VisualizerUtils.findCenter(this.objectMin, this.objectMax);
            this.maxSide = VisualizerUtils.findMaxSide(this.objectMin, this.objectMax);
            float fFindScaleFactor = VisualizerUtils.findScaleFactor(this.xSize, this.ySize, this.objectMin, this.objectMax, 0.9f);
            this.scaleFactorBase = fFindScaleFactor;
            this.scaleFactor = fFindScaleFactor * zoomMultiplier;
            k kVar = this.objectMax;
            float f = kVar.f4116x;
            k kVar2 = this.objectMin;
            this.objectWidth = f - kVar2.f4116x;
            this.objectHeight = kVar.f4117y - kVar2.f4117y;
            createVertexBuffers();
            this.colorArrayDirty = true;
            this.vertexArrayDirty = true;
            this.isDrawable = true;
        } catch (GcodeParserException | IOException e5) {
            e5.printStackTrace();
        }
    }

    public float getObjectHeight() {
        return this.objectHeight;
    }

    public float getObjectWidth() {
        return this.objectWidth;
    }

    public void mouseDrag(float f, float f5) {
        k kVar = this.rotation;
        kVar.f4116x = (f * touchMultiplier) + kVar.f4116x;
        kVar.f4117y -= f5 * touchMultiplier;
        setHorizontalTranslationVector();
        setVerticalTranslationVector();
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public void onDrawFrame(GL10 gl10) {
        if (this.isDrawable) {
            update();
            setupPerpective(gl10);
            float f = this.scaleFactor;
            gl10.glScalef(f, f, f);
            gl10.glRotatef(this.rotation.f4116x, 0.0f, 1.0f, 0.0f);
            gl10.glRotatef(this.rotation.f4117y, 1.0f, 0.0f, 0.0f);
            k kVar = this.eye;
            float f5 = -kVar.f4116x;
            k kVar2 = this.center;
            gl10.glTranslatef(f5 - kVar2.f4116x, (-kVar.f4117y) - kVar2.f4117y, (-kVar.f4118z) - kVar2.f4118z);
            gl10.glClear(16640);
            renderModel(gl10);
            this.toolModel.draw(gl10);
            gl10.glDisable(2929);
            gl10.glPopMatrix();
        }
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public void onSurfaceChanged(GL10 gl10, int i5, int i6) {
        this.xSize = i5;
        this.ySize = i6;
        int i7 = i6 == 0 ? 1 : i6;
        this.aspectRatio = i5 / i7;
        float fFindScaleFactor = VisualizerUtils.findScaleFactor(i5, i6, this.objectMin, this.objectMax, 0.9f);
        this.scaleFactorBase = fFindScaleFactor;
        this.scaleFactor = fFindScaleFactor * zoomMultiplier;
        this.panMultiplierX = VisualizerUtils.getRelativeMovementMultiplier(this.objectMin.f4116x, this.objectMax.f4116x, this.xSize);
        this.panMultiplierY = VisualizerUtils.getRelativeMovementMultiplier(this.objectMin.f4117y, this.objectMax.f4117y, this.ySize);
        gl10.glViewport(0, 0, i5, i7);
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public void onSurfaceCreated(GL10 gl10, EGLConfig eGLConfig) {
        gl10.glColor4f(0.0f, 0.0f, 0.0f, 0.0f);
        gl10.glClearDepthf(1.0f);
        gl10.glEnable(2929);
        gl10.glDepthFunc(515);
        gl10.glHint(3152, 4353);
        gl10.glShadeModel(7425);
    }

    public void setCurrentCommandNumber(int i5) {
        this.currentCommandNumber = i5;
        createVertexBuffers();
        this.colorArrayDirty = true;
    }

    public void setGcodeFile(InputStream inputStream) {
        this.processedGcodeFile = false;
        this.gcodeFile = inputStream;
        this.isDrawable = false;
        this.currentCommandNumber = 0;
        this.lastCommandNumber = 0;
    }

    public void setMachineCoordinate(Position position) {
        this.machineCoord.set((k) position.getPositionIn(UnitUtils.Units.MM));
    }

    public void setWorkCoordinate(Position position) {
        this.workCoord.set((k) position.getPositionIn(UnitUtils.Units.MM));
    }

    private void updateGLColorArray(GL10 gl10) {
        ByteBuffer byteBuffer = this.lineColorBuffer;
        if (byteBuffer != null) {
            byteBuffer.clear();
            if (this.lineColorBuffer.remaining() < this.lineColorData.length) {
                this.lineColorBuffer = null;
            }
        }
        ByteBuffer byteBuffer2 = this.lineColorBuffer;
        if (byteBuffer2 == null) {
            byte[] bArr = this.lineColorData;
            int i5 = c.f4753a;
            ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(bArr.length);
            byteBufferAllocateDirect.order(ByteOrder.nativeOrder());
            byteBufferAllocateDirect.put(bArr);
            byteBufferAllocateDirect.position(0);
            this.lineColorBuffer = byteBufferAllocateDirect;
        } else {
            byteBuffer2.put(this.lineColorData);
        }
        this.lineColorBuffer.flip();
        this.lineColorData = null;
    }
}
