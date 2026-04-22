package com.kvenjoy.kdraw.svg;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import c.a;
import com.kvenjoy.drawsoft.lib.font.f;
import com.kvenjoy.drawsoft.lib.font.j;
import com.kvenjoy.kdraw.AndroidMatrix;
import com.kvenjoy.kdraw.Utils;
import com.kvenjoy.kdraw.imageMath.LinesPath;
import com.kvenjoy.kdraw.imageMath.SvgPathHandler;
import com.kvenjoy.kdraw.svg.SVG;
import com.kvenjoy.kdraw.svg.text.TextCreater;
import com.kvenjoy.kdraw.virtual.GcodePreprocessorUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Stack;
import o2.b;
import o2.d;
import o2.h;
import o2.i;
import w0.d0;
import w0.d4;
import w0.f4;
import w0.g4;
import w0.i1;
import w0.l2;
import w0.m2;
import w0.m3;
import w0.o4;
import w0.q;
import w0.q1;
import w0.s3;
import w0.t3;
import w0.v3;
import w0.w;
import w0.w3;
import w0.x;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class SvgUtils {
    private static final float CIRCLE_SEG = 5.0f;
    public static float dpi;
    private static int[][] nearTab = {new int[]{-1, -1}, new int[]{0, -1}, new int[]{1, -1}, new int[]{-1, 0}, new int[]{1, 0}, new int[]{-1, 1}, new int[]{0, 1}, new int[]{1, 1}};
    private ClipPath currentClipPath;
    private int groupColor;
    private SVG svg;
    private TextCreater textCreater;
    private float viewHeight;
    private float viewWidth;
    private Stack<b> transformStack = new Stack<>();
    private List<ClipPath> clipPaths = new ArrayList();
    private List<j> paths = new ArrayList();
    private String clipPathId = null;
    private float viewScaleX = 1.0f;
    private float viewScaleY = 1.0f;

    public class ClipPath {
        String id;
        List<j> paths = new ArrayList();

        public ClipPath(String str) {
            this.id = str;
        }

        public void addPath(j jVar) {
            this.paths.add(jVar);
        }
    }

    private static List<Integer> findNearLikeColor(Bitmap bitmap, int i5, int i6, int i7) {
        int pixel;
        ArrayList arrayList = new ArrayList();
        LinkedList linkedList = new LinkedList();
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        linkedList.add(Integer.valueOf((i6 * width) + i5));
        int pixel2 = bitmap.getPixel(i5, i6);
        bitmap.setPixel(i5, i6, 0);
        while (!linkedList.isEmpty()) {
            int iIntValue = ((Integer) linkedList.pop()).intValue();
            int i8 = iIntValue % width;
            int i9 = iIntValue / width;
            arrayList.add(Integer.valueOf(iIntValue));
            int i10 = 0;
            while (true) {
                int[][] iArr = nearTab;
                if (i10 < iArr.length) {
                    int[] iArr2 = iArr[i10];
                    int i11 = iArr2[0] + i8;
                    int i12 = iArr2[1] + i9;
                    if (i11 >= 0 && i11 < width && i12 >= 0 && i12 < height && (pixel = bitmap.getPixel(i11, i12)) != 0 && likeColor(pixel2, pixel, i7)) {
                        linkedList.add(Integer.valueOf((i12 * width) + i11));
                        bitmap.setPixel(i11, i12, 0);
                    }
                    i10++;
                }
            }
        }
        return arrayList;
    }

    private void getPath(SVG.SvgObject svgObject) {
        if (svgObject instanceof SVG.Svg) {
            renderPath((SVG.Svg) svgObject);
            return;
        }
        if (svgObject instanceof SVG.Use) {
            renderPath((SVG.Use) svgObject);
            return;
        }
        if (svgObject instanceof SVG.Defs) {
            return;
        }
        if (svgObject instanceof SVG.Group) {
            renderPath((SVG.Group) svgObject);
        } else {
            if (svgObject instanceof SVG.Text) {
                renderPath((SVG.Text) svgObject);
                return;
            }
            if (svgObject instanceof SVG.TSpan) {
                svgObject = (SVG.TSpan) svgObject;
            }
            renderPath(svgObject);
        }
    }

    private b getTransform() {
        AndroidMatrix androidMatrix = new AndroidMatrix();
        for (int i5 = 0; i5 < this.transformStack.size(); i5++) {
            androidMatrix.preConcat(this.transformStack.get(i5));
        }
        return androidMatrix;
    }

    public static boolean likeColor(int i5, int i6, int i7) {
        int i8 = ((i5 >> 16) & 255) - ((i6 >> 16) & 255);
        int i9 = ((i5 >> 8) & 255) - ((i6 >> 8) & 255);
        int i10 = (i5 & 255) - (i6 & 255);
        return Math.sqrt((double) ((i10 * i10) + ((i9 * i9) + (i8 * i8)))) <= ((double) i7);
    }

    private void popTransform() {
        this.transformStack.pop();
    }

    private void pushTransform(b bVar) {
        this.transformStack.push(bVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0015 A[PHI: r3
  0x0015: PHI (r3v3 com.kvenjoy.kdraw.svg.SVG$SvgPaint) = (r3v1 com.kvenjoy.kdraw.svg.SVG$SvgPaint), (r3v6 com.kvenjoy.kdraw.svg.SVG$SvgPaint) binds: [B:14:0x0024, B:9:0x0013] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:11:0x001c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void renderPath(SVG.Group group) {
        boolean z5;
        b bVar = group.transform;
        if (bVar != null) {
            pushTransform(bVar);
            z5 = true;
        } else {
            z5 = false;
        }
        SVG.Style style = group.baseStyle;
        if (style != null) {
            SVG.SvgPaint svgPaint = style.fill;
            if (svgPaint instanceof SVG.Colour) {
                this.groupColor = ((SVG.Colour) svgPaint).colour;
            } else {
                SVG.Style style2 = group.style;
                if (style2 != null) {
                    svgPaint = style2.fill;
                    if (svgPaint instanceof SVG.Colour) {
                    }
                }
            }
        }
        if (style == null && (style = group.style) == null) {
            this.clipPathId = null;
        } else {
            this.clipPathId = style.clipPath;
        }
        if (group instanceof SVG.ClipPath) {
            ClipPath clipPath = new ClipPath(group.id);
            this.currentClipPath = clipPath;
            this.clipPaths.add(clipPath);
        }
        Iterator<SVG.SvgObject> it = group.getChildren().iterator();
        while (it.hasNext()) {
            getPath(it.next());
        }
        if (z5) {
            popTransform();
        }
        this.groupColor = 0;
        this.currentClipPath = null;
        this.clipPathId = null;
    }

    private void renderPath(SVG.Svg svg) {
        Iterator<SVG.SvgObject> it = svg.getChildren().iterator();
        while (it.hasNext()) {
            getPath(it.next());
        }
    }

    private void renderPath(SVG.TSpan tSpan, String str, float f) {
        List<SVG.Length> list = tSpan.f2813x;
        float fFloatValue = list != null ? list.get(0).floatValue(dpi) : 0.0f;
        List<SVG.Length> list2 = tSpan.f2814y;
        float fFloatValue2 = list2 != null ? list2.get(0).floatValue(dpi) : 0.0f;
        List<SVG.Length> list3 = tSpan.dx;
        float fFloatValue3 = list3 != null ? list3.get(0).floatValue(dpi) : 0.0f;
        List<SVG.Length> list4 = tSpan.dy;
        float fFloatValue4 = list4 != null ? list4.get(0).floatValue(dpi) : 0.0f;
        AndroidMatrix androidMatrix = new AndroidMatrix();
        androidMatrix.preTranslate(fFloatValue + fFloatValue3, fFloatValue2 + fFloatValue4);
        pushTransform(androidMatrix);
        for (SVG.SvgObject svgObject : tSpan.getChildren()) {
            if (svgObject instanceof SVG.TextSequence) {
                SVG.TextSequence textSequence = (SVG.TextSequence) svgObject;
                SVG.Style style = tSpan.style;
                if (style == null) {
                    style = tSpan.baseStyle;
                }
                SVG.Length length = style.fontSize;
                float fFloatValue5 = length != null ? length.floatValue(dpi) : f;
                List<String> list5 = style.fontFamily;
                List<j> listCreateSpan = this.textCreater.createSpan(textSequence.text, getTransform(), fFloatValue5, list5 != null ? list5.get(0) : str, style.textAnchor);
                if (listCreateSpan != null) {
                    this.paths.addAll(listCreateSpan);
                }
            } else if (svgObject instanceof SVG.TSpan) {
                renderPath((SVG.TSpan) svgObject, str, f);
            }
        }
        popTransform();
    }

    private void renderPath(SVG.Text text) {
        boolean z5;
        SVG.Length length;
        List<String> list;
        b bVar = text.transform;
        if (bVar != null) {
            pushTransform(bVar);
            z5 = true;
        } else {
            z5 = false;
        }
        if (this.textCreater != null) {
            SVG.Style style = text.style;
            String str = (style == null || (list = style.fontFamily) == null) ? null : list.get(0);
            SVG.Style style2 = text.style;
            float fFloatValue = (style2 == null || (length = style2.fontSize) == null) ? 0.0f : length.floatValue(dpi);
            List<SVG.Length> list2 = text.f2813x;
            float fFloatValue2 = list2 != null ? list2.get(0).floatValue(dpi) : 0.0f;
            List<SVG.Length> list3 = text.f2814y;
            float fFloatValue3 = list3 != null ? list3.get(0).floatValue(dpi) : 0.0f;
            AndroidMatrix androidMatrix = new AndroidMatrix();
            androidMatrix.preTranslate(fFloatValue2, fFloatValue3);
            pushTransform(androidMatrix);
            this.textCreater.startText(str, fFloatValue, getTransform());
            popTransform();
            for (SVG.SvgObject svgObject : text.getChildren()) {
                if (svgObject instanceof SVG.TSpan) {
                    renderPath((SVG.TSpan) svgObject, str, fFloatValue);
                }
            }
            this.textCreater.endText();
        }
        if (z5) {
            popTransform();
        }
    }

    private void renderPath(SVG.Use use) {
        SVG.SvgObject elementById = this.svg.getElementById(use.href.substring(1));
        if (elementById == null) {
            return;
        }
        b bVar = use.transform;
        if (bVar != null) {
            pushTransform(bVar);
        }
        if (elementById instanceof SVG.Group) {
            renderPath((SVG.Group) elementById);
        } else if (elementById instanceof SVG.Text) {
            renderPath((SVG.Text) elementById);
        } else {
            renderPath(elementById);
        }
        if (use.transform != null) {
            popTransform();
        }
    }

    public float getViewHeight() {
        return this.viewHeight;
    }

    public float getViewScaleX() {
        return this.viewScaleX;
    }

    public float getViewScaleY() {
        return this.viewScaleY;
    }

    public float getViewWidth() {
        return this.viewWidth;
    }

    private j applyClipPath(j jVar, String str) {
        ClipPath next;
        String strReplace = str.replace("#", GcodePreprocessorUtils.EMPTY);
        Iterator<ClipPath> it = this.clipPaths.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (next.id.equals(strReplace)) {
                break;
            }
        }
        if (next == null || next.paths.isEmpty()) {
            return jVar;
        }
        v3 v3VarCreatePolygon = createPolygon(next.paths);
        d4 d4Var = new d4(pathToGeometry(jVar, new w3()));
        d4 d4Var2 = new d4(v3VarCreatePolygon);
        g4 g4Var = new g4();
        g4Var.f5495a = 1;
        HashMap<d0.a, d0> map = q1.f5689a;
        m2 m2VarA = ((l2) q1.a(d0.a.Intersection)).a(d4Var, d4Var2, g4Var);
        j jVar2 = new j();
        loop1: while (true) {
            q qVarH = m2VarA.h();
            if (qVarH == null) {
                if (jVar2.f2535a > 0) {
                    return jVar2;
                }
                return null;
            }
            w wVar = (w) qVarH;
            int iY = wVar.f5750d.Y();
            for (int i5 = 0; i5 < iY; i5++) {
                int iZ = wVar.f5750d.Z(i5);
                boolean z5 = true;
                for (int iC0 = wVar.f5750d.c0(i5); iC0 < iZ; iC0++) {
                    x xVar = wVar.f5750d;
                    if (iC0 < 0) {
                        xVar.getClass();
                        break loop1;
                    }
                    if (iC0 >= xVar.f) {
                        break loop1;
                    }
                    xVar.C();
                    t3 t3Var = new t3();
                    t3Var.f(xVar.f5687a);
                    int i6 = 0;
                    while (true) {
                        o4 o4Var = xVar.f5687a;
                        if (i6 >= o4Var.f5674a) {
                            break;
                        }
                        int i7 = o4Var.f[i6];
                        int i8 = o4.f5673l[i7];
                        int i9 = 0;
                        while (i9 < i8) {
                            t3Var.x(xVar.f5406d[i6].g((i8 * iC0) + i9), i7, i9);
                            i9++;
                            m2VarA = m2VarA;
                        }
                        i6++;
                    }
                    if (z5) {
                        jVar2.l((float) t3Var.f5735d, (float) t3Var.f5736e);
                        z5 = false;
                    } else {
                        jVar2.k((float) t3Var.f5735d, (float) t3Var.f5736e);
                    }
                }
            }
        }
        throw new IndexOutOfBoundsException();
    }

    private v3 createPolygon(List<j> list) {
        ArrayList arrayList = new ArrayList();
        Iterator<j> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(pathToGeometry(it.next(), new v3()));
        }
        d4 d4Var = new d4(arrayList);
        HashMap<d0.a, d0> map = q1.f5689a;
        return (v3) ((m3) q1.a(d0.a.Union)).a(d4Var).h();
    }

    public static void printJSONGeometry(f4 f4Var, q qVar) {
        System.out.println("Type: ".concat(androidx.activity.b.z(qVar.m())));
        HashMap<d0.a, d0> map = q1.f5689a;
        System.out.println(((i1) q1.a(d0.a.ExportToJson)).a(f4Var, qVar));
        System.out.println();
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0029, code lost:
    
        r6.f2541h = ((com.kvenjoy.kdraw.svg.SVG.Colour) r2).colour;
     */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0033  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void renderPath(SVG.SvgObject svgObject) {
        b bVar;
        SVG.SvgElementBase svgElementBase;
        SVG.Style style;
        SVG.Style style2;
        j jVar = new j();
        int i5 = this.groupColor;
        if (i5 != 0) {
            jVar.f2541h = i5;
        }
        if (svgObject instanceof SVG.SvgElementBase) {
            if ((r2 = (style = (svgElementBase = (SVG.SvgElementBase) svgObject).baseStyle).fill) != null) {
                if (this.clipPathId == null) {
                    this.clipPathId = style.clipPath;
                }
                if (this.clipPathId == null && (style2 = svgElementBase.style) != null) {
                    this.clipPathId = style2.clipPath;
                }
            } else {
                if (this.clipPathId == null) {
                }
                if (this.clipPathId == null) {
                    this.clipPathId = style2.clipPath;
                }
            }
        }
        if (jVar.f2541h == 16777215) {
            return;
        }
        boolean z5 = true;
        if (svgObject instanceof SVG.Path) {
            ((SVG.Path) svgObject).f2801d.enumeratePath(new SvgPathHandler(jVar));
        } else if (svgObject instanceof SVG.Line) {
            SVG.Line line = (SVG.Line) svgObject;
            jVar.l(line.f2795x1.floatValue(dpi), line.f2797y1.floatValue(dpi));
            SVG.Length length = line.f2796x2;
            if (length != null && line.f2798y2 != null) {
                jVar.k(length.floatValue(dpi), line.f2798y2.floatValue(dpi));
            }
        } else if (svgObject instanceof SVG.Ellipse) {
            SVG.Ellipse ellipse = (SVG.Ellipse) svgObject;
            float fFloatValue = ellipse.rx.floatValue(dpi);
            float fFloatValue2 = ellipse.ry.floatValue(dpi);
            float fMax = 1.0f / Math.max(fFloatValue, fFloatValue2);
            h hVar = d.f4101a;
            jVar.g(ellipse.cx.floatValue(dpi), ellipse.cy.floatValue(dpi), fFloatValue, fFloatValue2, fMax < 1.0E-4f ? 1.0E-4f : fMax > 0.1f ? 0.1f : fMax);
        } else if (svgObject instanceof SVG.Rect) {
            SVG.Rect rect = (SVG.Rect) svgObject;
            SVG.Length length2 = rect.f2804x;
            float fFloatValue3 = length2 != null ? length2.floatValue(dpi) : 0.0f;
            SVG.Length length3 = rect.f2805y;
            float fFloatValue4 = length3 != null ? length3.floatValue(dpi) : 0.0f;
            float fFloatValue5 = rect.width.floatValue(dpi);
            float fFloatValue6 = rect.height.floatValue(dpi);
            jVar.l(fFloatValue3, fFloatValue4);
            float f = fFloatValue5 + fFloatValue3;
            jVar.k(f, fFloatValue4);
            float f5 = fFloatValue6 + fFloatValue4;
            jVar.k(f, f5);
            jVar.k(fFloatValue3, f5);
            jVar.k(fFloatValue3, fFloatValue4);
        } else {
            int i6 = 2;
            if (svgObject instanceof SVG.Polygon) {
                float[] fArr = ((SVG.Polygon) svgObject).points;
                jVar.l(fArr[0], fArr[1]);
                while (i6 < fArr.length - 1) {
                    jVar.k(fArr[i6], fArr[i6 + 1]);
                    i6 += 2;
                }
                jVar.k(fArr[0], fArr[1]);
            } else if (svgObject instanceof SVG.PolyLine) {
                float[] fArr2 = ((SVG.PolyLine) svgObject).points;
                jVar.l(fArr2[0], fArr2[1]);
                while (i6 < fArr2.length - 1) {
                    jVar.k(fArr2[i6], fArr2[i6 + 1]);
                    i6 += 2;
                }
            } else if (svgObject instanceof SVG.Circle) {
                SVG.Circle circle = (SVG.Circle) svgObject;
                float fFloatValue7 = circle.f2792r.floatValue(dpi);
                jVar.g(circle.cx.floatValue(dpi), circle.cy.floatValue(dpi), fFloatValue7, fFloatValue7, CIRCLE_SEG / ((2.0f * fFloatValue7) * 3.1415927f));
            }
        }
        if (jVar.f2535a > 0) {
            if (!(svgObject instanceof SVG.GraphicsElement) || (bVar = ((SVG.GraphicsElement) svgObject).transform) == null) {
                z5 = false;
            } else {
                pushTransform(bVar);
            }
            jVar.a(getTransform());
            ClipPath clipPath = this.currentClipPath;
            if (clipPath != null) {
                clipPath.addPath(jVar);
            } else {
                String str = this.clipPathId;
                if (str != null) {
                    jVar = applyClipPath(jVar, str);
                }
                if (jVar != null) {
                    this.paths.add(jVar);
                }
            }
            if (z5) {
                popTransform();
            }
        }
    }

    public List<j> toPath(SVG svg, boolean z5, TextCreater textCreater) {
        SVG.Length length;
        this.svg = svg;
        this.textCreater = textCreater;
        this.transformStack.clear();
        svg.setRenderDPI(dpi);
        SVG.Svg rootElement = svg.getRootElement();
        i documentViewBox = svg.getDocumentViewBox();
        SVG.Length length2 = rootElement.width;
        if (length2 != null && rootElement.height != null) {
            this.viewWidth = length2.floatValue(dpi);
            this.viewHeight = rootElement.height.floatValue(dpi);
        }
        if (z5 && (length = rootElement.width) != null && documentViewBox != null) {
            this.viewScaleX = length.floatValue(dpi) / (documentViewBox.f4112c - documentViewBox.f4110a);
            SVG.Length length3 = rootElement.height;
            if (length3 != null) {
                this.viewScaleY = length3.floatValue(dpi) / (documentViewBox.f4113d - documentViewBox.f4111b);
            }
        }
        getPath(rootElement);
        if (this.viewScaleX != 1.0f || this.viewScaleY != 1.0f) {
            Iterator<j> it = this.paths.iterator();
            while (it.hasNext()) {
                it.next().q(this.viewScaleX, this.viewScaleY);
            }
        }
        if ((this.viewWidth == 0.0f || this.viewHeight == 0.0f) && !this.paths.isEmpty()) {
            i iVarH = a.H(this.paths);
            this.viewWidth = iVarH.f4112c - iVarH.f4110a;
            this.viewHeight = iVarH.f4113d - iVarH.f4111b;
        }
        return this.paths;
    }

    public static List<j> getFillPath(List<j> list, int i5, float f, int i6) {
        List<j> listVerticalScan;
        i iVarH = a.H(list);
        int i7 = (int) (iVarH.f4112c - iVarH.f4110a);
        int i8 = (int) (iVarH.f4113d - iVarH.f4111b);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i7, i8, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paint = new Paint();
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        for (j jVar : list) {
            Path path = new Path();
            Utils.toPath2D(jVar, path);
            paint.setColor(jVar.f2541h);
            canvas.drawPath(path, paint);
        }
        ArrayList arrayList = new ArrayList();
        byte[] bArr = new byte[i7 * i8];
        for (int i9 = 0; i9 < i7; i9++) {
            for (int i10 = 0; i10 < i8; i10++) {
                int pixel = bitmapCreateBitmap.getPixel(i9, i10);
                if (pixel != 0) {
                    List<Integer> listFindNearLikeColor = findNearLikeColor(bitmapCreateBitmap, i9, i10, i6);
                    Arrays.fill(bArr, (byte) 0);
                    Iterator<Integer> it = listFindNearLikeColor.iterator();
                    while (it.hasNext()) {
                        bArr[it.next().intValue()] = 1;
                    }
                    LinesPath linesPath = new LinesPath(bArr, i7, (int) (f.m(1.0f) / f));
                    if (i5 == 1) {
                        listVerticalScan = linesPath.horizontalScan();
                    } else if (i5 == 2) {
                        listVerticalScan = linesPath.verticalScan();
                    } else {
                        listVerticalScan = null;
                    }
                    Iterator<j> it2 = listVerticalScan.iterator();
                    while (it2.hasNext()) {
                        it2.next().f2541h = pixel;
                    }
                    arrayList.addAll(listVerticalScan);
                    linesPath.dispose();
                }
            }
        }
        return arrayList;
    }

    private w pathToGeometry(j jVar, w wVar) {
        float f;
        float f5;
        j.c cVarJ = jVar.j();
        float[] fArr = new float[6];
        float f6 = 0.0f;
        float f7 = 0.0f;
        while (!cVarJ.c()) {
            byte b6 = cVarJ.b(fArr);
            if (b6 != 0) {
                if (b6 != 1) {
                    if (b6 == 2) {
                        o2.a aVar = new o2.a(new o2.j(f6, f7), new o2.j(fArr[0], fArr[1]), new o2.j(fArr[2], fArr[3]), new o2.j(fArr[4], fArr[5]));
                        float fC = j.c(aVar);
                        o2.j jVar2 = new o2.j();
                        float f8 = fC;
                        while (true) {
                            float f9 = 1.0f;
                            if (f8 <= 1.0f) {
                                f9 = f8;
                            }
                            aVar.a(jVar2, f9);
                            double d5 = jVar2.f4114a;
                            double d6 = jVar2.f4115c;
                            x xVar = wVar.f5750d;
                            xVar.S();
                            xVar.Q(xVar.f - 1, d5, d6);
                            f = jVar2.f4114a;
                            f5 = jVar2.f4115c;
                            if (f8 >= 1.0f) {
                                break;
                            }
                            f8 += fC;
                        }
                        f6 = f;
                        f7 = f5;
                    }
                } else {
                    double d7 = fArr[0];
                    double d8 = fArr[1];
                    x xVar2 = wVar.f5750d;
                    xVar2.S();
                    xVar2.Q(xVar2.f - 1, d7, d8);
                    f6 = fArr[0];
                    f7 = fArr[1];
                }
            } else {
                double d9 = fArr[0];
                double d10 = fArr[1];
                x xVar3 = wVar.f5750d;
                xVar3.getClass();
                s3 s3Var = new s3();
                s3Var.f5730a = d9;
                s3Var.f5731c = d10;
                xVar3.T();
                t3 t3Var = xVar3.f5752k;
                t3Var.c();
                double d11 = s3Var.f5730a;
                double d12 = s3Var.f5731c;
                t3Var.c();
                t3Var.f5735d = d11;
                t3Var.f5736e = d12;
                xVar3.f5754m = true;
                f6 = fArr[0];
                f7 = fArr[1];
            }
            cVarJ.d();
        }
        return wVar;
    }
}
