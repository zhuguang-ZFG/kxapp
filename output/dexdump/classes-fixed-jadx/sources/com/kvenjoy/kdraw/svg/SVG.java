package com.kvenjoy.kdraw.svg;

import com.kvenjoy.kdraw.svg.CSSParser;
import com.kvenjoy.kdraw.virtual.GcodePreprocessorUtils;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import o2.b;
import o2.i;
import org.xml.sax.SAXException;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class SVG {
    protected static final long SPECIFIED_ALL = -1;
    protected static final long SPECIFIED_CLIP = 1048576;
    protected static final long SPECIFIED_CLIP_PATH = 268435456;
    protected static final long SPECIFIED_CLIP_RULE = 536870912;
    protected static final long SPECIFIED_COLOR = 4096;
    protected static final long SPECIFIED_DIRECTION = 68719476736L;
    protected static final long SPECIFIED_DISPLAY = 16777216;
    protected static final long SPECIFIED_FILL = 1;
    protected static final long SPECIFIED_FILL_OPACITY = 4;
    protected static final long SPECIFIED_FILL_RULE = 2;
    protected static final long SPECIFIED_FONT_FAMILY = 8192;
    protected static final long SPECIFIED_FONT_SIZE = 16384;
    protected static final long SPECIFIED_FONT_STYLE = 65536;
    protected static final long SPECIFIED_FONT_WEIGHT = 32768;
    protected static final long SPECIFIED_MARKER_END = 8388608;
    protected static final long SPECIFIED_MARKER_MID = 4194304;
    protected static final long SPECIFIED_MARKER_START = 2097152;
    protected static final long SPECIFIED_MASK = 1073741824;
    protected static final long SPECIFIED_NON_INHERITING = 68133849088L;
    protected static final long SPECIFIED_OPACITY = 2048;
    protected static final long SPECIFIED_OVERFLOW = 524288;
    protected static final long SPECIFIED_SOLID_COLOR = 2147483648L;
    protected static final long SPECIFIED_SOLID_OPACITY = 4294967296L;
    protected static final long SPECIFIED_STOP_COLOR = 67108864;
    protected static final long SPECIFIED_STOP_OPACITY = 134217728;
    protected static final long SPECIFIED_STROKE = 8;
    protected static final long SPECIFIED_STROKE_DASHARRAY = 512;
    protected static final long SPECIFIED_STROKE_DASHOFFSET = 1024;
    protected static final long SPECIFIED_STROKE_LINECAP = 64;
    protected static final long SPECIFIED_STROKE_LINEJOIN = 128;
    protected static final long SPECIFIED_STROKE_MITERLIMIT = 256;
    protected static final long SPECIFIED_STROKE_OPACITY = 16;
    protected static final long SPECIFIED_STROKE_WIDTH = 32;
    protected static final long SPECIFIED_TEXT_ANCHOR = 262144;
    protected static final long SPECIFIED_TEXT_DECORATION = 131072;
    protected static final long SPECIFIED_VECTOR_EFFECT = 34359738368L;
    protected static final long SPECIFIED_VIEWPORT_FILL = 8589934592L;
    protected static final long SPECIFIED_VIEWPORT_FILL_OPACITY = 17179869184L;
    protected static final long SPECIFIED_VISIBILITY = 33554432;
    protected static final String SUPPORTED_SVG_VERSION = "1.2";
    private static final String VERSION = "1.2.3-beta-1";
    private Svg rootElement = null;
    private String title = GcodePreprocessorUtils.EMPTY;
    private String desc = GcodePreprocessorUtils.EMPTY;
    private float renderDPI = 96.0f;
    private CSSParser.Ruleset cssRules = new CSSParser.Ruleset();
    Map<String, SvgElementBase> idToElementMap = new HashMap();

    /* JADX INFO: renamed from: com.kvenjoy.kdraw.svg.SVG$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$kvenjoy$kdraw$svg$SVG$Unit;

        static {
            int[] iArr = new int[Unit.values().length];
            $SwitchMap$com$kvenjoy$kdraw$svg$SVG$Unit = iArr;
            try {
                iArr[Unit.px.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$kvenjoy$kdraw$svg$SVG$Unit[Unit.in.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$kvenjoy$kdraw$svg$SVG$Unit[Unit.cm.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$kvenjoy$kdraw$svg$SVG$Unit[Unit.mm.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$kvenjoy$kdraw$svg$SVG$Unit[Unit.pt.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$kvenjoy$kdraw$svg$SVG$Unit[Unit.pc.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$kvenjoy$kdraw$svg$SVG$Unit[Unit.em.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$com$kvenjoy$kdraw$svg$SVG$Unit[Unit.ex.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                $SwitchMap$com$kvenjoy$kdraw$svg$SVG$Unit[Unit.percent.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    public static class Box implements Cloneable {
        public float height;
        public float minX;
        public float minY;
        public float width;

        public Box(float f, float f5, float f6, float f7) {
            this.minX = f;
            this.minY = f5;
            this.width = f6;
            this.height = f7;
        }

        public static Box fromLimits(float f, float f5, float f6, float f7) {
            return new Box(f, f5, f6 - f, f7 - f5);
        }

        public float maxX() {
            return this.minX + this.width;
        }

        public float maxY() {
            return this.minY + this.height;
        }

        public i toRectF() {
            return new i(this.minX, this.minY, maxX(), maxY());
        }

        public String toString() {
            return "[" + this.minX + " " + this.minY + " " + this.width + " " + this.height + "]";
        }

        public void union(Box box) {
            float f = box.minX;
            if (f < this.minX) {
                this.minX = f;
            }
            float f5 = box.minY;
            if (f5 < this.minY) {
                this.minY = f5;
            }
            if (box.maxX() > maxX()) {
                this.width = box.maxX() - this.minX;
            }
            if (box.maxY() > maxY()) {
                this.height = box.maxY() - this.minY;
            }
        }
    }

    public static class CSSClipRect {
        public Length bottom;
        public Length left;
        public Length right;
        public Length top;

        public CSSClipRect(Length length, Length length2, Length length3, Length length4) {
            this.top = length;
            this.right = length2;
            this.bottom = length3;
            this.left = length4;
        }
    }

    public static class Circle extends GraphicsElement {
        public Length cx;
        public Length cy;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public Length f2792r;
    }

    public static class ClipPath extends Group implements NotDirectlyRendered {
        public Boolean clipPathUnitsAreUser;
    }

    public static class Colour extends SvgPaint {
        public static final Colour BLACK = new Colour(0);
        public int colour;

        public Colour(int i5) {
            this.colour = i5;
        }

        public String toString() {
            return String.format("#%06x", Integer.valueOf(this.colour));
        }
    }

    public static class CurrentColor extends SvgPaint {
        private static CurrentColor instance = new CurrentColor();

        private CurrentColor() {
        }

        public static CurrentColor getInstance() {
            return instance;
        }
    }

    public static class Defs extends Group implements NotDirectlyRendered {
    }

    public static class Ellipse extends GraphicsElement {
        public Length cx;
        public Length cy;
        public Length rx;
        public Length ry;
    }

    public static class GradientElement extends SvgElementBase implements SvgContainer {
        public List<SvgObject> children = new ArrayList();
        public b gradientTransform;
        public Boolean gradientUnitsAreUser;
        public String href;
        public GradientSpread spreadMethod;

        @Override // com.kvenjoy.kdraw.svg.SVG.SvgContainer
        public void addChild(SvgObject svgObject) throws SAXException {
            if (svgObject instanceof Stop) {
                this.children.add(svgObject);
                return;
            }
            throw new SAXException("Gradient elements cannot contain " + svgObject + " elements.");
        }

        @Override // com.kvenjoy.kdraw.svg.SVG.SvgContainer
        public List<SvgObject> getChildren() {
            return this.children;
        }
    }

    public enum GradientSpread {
        pad,
        reflect,
        repeat
    }

    public static abstract class GraphicsElement extends SvgConditionalElement implements HasTransform {
        public b transform;

        @Override // com.kvenjoy.kdraw.svg.SVG.SvgConditionalElement, com.kvenjoy.kdraw.svg.SVG.SvgConditional
        public /* bridge */ /* synthetic */ String getRequiredExtensions() {
            return super.getRequiredExtensions();
        }

        @Override // com.kvenjoy.kdraw.svg.SVG.SvgConditionalElement, com.kvenjoy.kdraw.svg.SVG.SvgConditional
        public /* bridge */ /* synthetic */ Set getRequiredFeatures() {
            return super.getRequiredFeatures();
        }

        @Override // com.kvenjoy.kdraw.svg.SVG.SvgConditionalElement, com.kvenjoy.kdraw.svg.SVG.SvgConditional
        public /* bridge */ /* synthetic */ Set getRequiredFonts() {
            return super.getRequiredFonts();
        }

        @Override // com.kvenjoy.kdraw.svg.SVG.SvgConditionalElement, com.kvenjoy.kdraw.svg.SVG.SvgConditional
        public /* bridge */ /* synthetic */ Set getRequiredFormats() {
            return super.getRequiredFormats();
        }

        @Override // com.kvenjoy.kdraw.svg.SVG.SvgConditionalElement, com.kvenjoy.kdraw.svg.SVG.SvgConditional
        public /* bridge */ /* synthetic */ Set getSystemLanguage() {
            return super.getSystemLanguage();
        }

        @Override // com.kvenjoy.kdraw.svg.SVG.SvgConditionalElement, com.kvenjoy.kdraw.svg.SVG.SvgConditional
        public /* bridge */ /* synthetic */ void setRequiredExtensions(String str) {
            super.setRequiredExtensions(str);
        }

        @Override // com.kvenjoy.kdraw.svg.SVG.SvgConditionalElement, com.kvenjoy.kdraw.svg.SVG.SvgConditional
        public /* bridge */ /* synthetic */ void setRequiredFeatures(Set set) {
            super.setRequiredFeatures(set);
        }

        @Override // com.kvenjoy.kdraw.svg.SVG.SvgConditionalElement, com.kvenjoy.kdraw.svg.SVG.SvgConditional
        public /* bridge */ /* synthetic */ void setRequiredFonts(Set set) {
            super.setRequiredFonts(set);
        }

        @Override // com.kvenjoy.kdraw.svg.SVG.SvgConditionalElement, com.kvenjoy.kdraw.svg.SVG.SvgConditional
        public /* bridge */ /* synthetic */ void setRequiredFormats(Set set) {
            super.setRequiredFormats(set);
        }

        @Override // com.kvenjoy.kdraw.svg.SVG.SvgConditionalElement, com.kvenjoy.kdraw.svg.SVG.SvgConditional
        public /* bridge */ /* synthetic */ void setSystemLanguage(Set set) {
            super.setSystemLanguage(set);
        }

        @Override // com.kvenjoy.kdraw.svg.SVG.HasTransform
        public void setTransform(b bVar) {
            this.transform = bVar;
        }
    }

    public static class Group extends SvgConditionalContainer implements HasTransform {
        public b transform;

        @Override // com.kvenjoy.kdraw.svg.SVG.HasTransform
        public void setTransform(b bVar) {
            this.transform = bVar;
        }
    }

    public interface HasTransform {
        void setTransform(b bVar);
    }

    public static class Image extends SvgPreserveAspectRatioContainer implements HasTransform {
        public Length height;
        public String href;
        public b transform;
        public Length width;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public Length f2793x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public Length f2794y;

        @Override // com.kvenjoy.kdraw.svg.SVG.HasTransform
        public void setTransform(b bVar) {
            this.transform = bVar;
        }
    }

    public static class Length implements Cloneable {
        Unit unit;
        float value;

        public Length(float f) {
            this.value = 0.0f;
            Unit unit = Unit.px;
            this.value = f;
            this.unit = unit;
        }

        public Length(float f, Unit unit) {
            this.value = 0.0f;
            Unit unit2 = Unit.px;
            this.value = f;
            this.unit = unit;
        }

        public static float unitToPxScale(Unit unit, float f) {
            float f5;
            int i5 = AnonymousClass1.$SwitchMap$com$kvenjoy$kdraw$svg$SVG$Unit[unit.ordinal()];
            if (i5 == 2) {
                return f;
            }
            if (i5 == 3) {
                f5 = 2.54f;
            } else if (i5 == 4) {
                f5 = 25.4f;
            } else if (i5 == 5) {
                f5 = 72.0f;
            } else {
                if (i5 != 6) {
                    return 1.0f;
                }
                f5 = 6.0f;
            }
            return f / f5;
        }

        public float floatValue() {
            return this.value;
        }

        public float floatValue(float f) {
            return unitToPxScale(this.unit, f) * this.value;
        }

        public Unit getUnit() {
            return this.unit;
        }

        public boolean isNegative() {
            return this.value < 0.0f;
        }

        public boolean isZero() {
            return this.value == 0.0f;
        }

        public String toString() {
            return String.valueOf(this.value) + this.unit;
        }
    }

    public static class Line extends GraphicsElement {

        /* JADX INFO: renamed from: x1, reason: collision with root package name */
        public Length f2795x1;

        /* JADX INFO: renamed from: x2, reason: collision with root package name */
        public Length f2796x2;

        /* JADX INFO: renamed from: y1, reason: collision with root package name */
        public Length f2797y1;

        /* JADX INFO: renamed from: y2, reason: collision with root package name */
        public Length f2798y2;
    }

    public static class Marker extends SvgViewBoxContainer implements NotDirectlyRendered {
        public Length markerHeight;
        public boolean markerUnitsAreUser;
        public Length markerWidth;
        public Float orient;
        public Length refX;
        public Length refY;
    }

    public static class Mask extends SvgConditionalContainer implements NotDirectlyRendered {
        public Length height;
        public Boolean maskContentUnitsAreUser;
        public Boolean maskUnitsAreUser;
        public Length width;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public Length f2799x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public Length f2800y;
    }

    public interface NotDirectlyRendered {
    }

    public static class PaintReference extends SvgPaint {
        public SvgPaint fallback;
        public String href;

        public PaintReference(String str, SvgPaint svgPaint) {
            this.href = str;
            this.fallback = svgPaint;
        }

        public String toString() {
            return this.href + " " + this.fallback;
        }
    }

    public static class Path extends GraphicsElement {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public PathDefinition f2801d;
        public Float pathLength;
    }

    public static class PathDefinition implements PathInterface {
        private static final byte ARCTO = 4;
        private static final byte CLOSE = 8;
        private static final byte CUBICTO = 2;
        private static final byte LINETO = 1;
        private static final byte MOVETO = 0;
        private static final byte QUADTO = 3;
        private int commandsLength = 0;
        private int coordsLength = 0;
        private byte[] commands = new byte[8];
        private float[] coords = new float[16];

        private void addCommand(byte b6) {
            int i5 = this.commandsLength;
            byte[] bArr = this.commands;
            if (i5 == bArr.length) {
                byte[] bArr2 = new byte[bArr.length * 2];
                System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
                this.commands = bArr2;
            }
            byte[] bArr3 = this.commands;
            int i6 = this.commandsLength;
            this.commandsLength = i6 + 1;
            bArr3[i6] = b6;
        }

        private void coordsEnsure(int i5) {
            float[] fArr = this.coords;
            if (fArr.length < this.coordsLength + i5) {
                float[] fArr2 = new float[fArr.length * 2];
                System.arraycopy(fArr, 0, fArr2, 0, fArr.length);
                this.coords = fArr2;
            }
        }

        @Override // com.kvenjoy.kdraw.svg.SVG.PathInterface
        public void arcTo(float f, float f5, float f6, boolean z5, boolean z6, float f7, float f8) {
            addCommand((byte) ((z5 ? 2 : 0) | 4 | (z6 ? 1 : 0)));
            coordsEnsure(5);
            float[] fArr = this.coords;
            int i5 = this.coordsLength;
            int i6 = i5 + 1;
            fArr[i5] = f;
            int i7 = i6 + 1;
            fArr[i6] = f5;
            int i8 = i7 + 1;
            fArr[i7] = f6;
            int i9 = i8 + 1;
            fArr[i8] = f7;
            this.coordsLength = i9 + 1;
            fArr[i9] = f8;
        }

        @Override // com.kvenjoy.kdraw.svg.SVG.PathInterface
        public void close() {
            addCommand(CLOSE);
        }

        @Override // com.kvenjoy.kdraw.svg.SVG.PathInterface
        public void cubicTo(float f, float f5, float f6, float f7, float f8, float f9) {
            addCommand(CUBICTO);
            coordsEnsure(6);
            float[] fArr = this.coords;
            int i5 = this.coordsLength;
            int i6 = i5 + 1;
            fArr[i5] = f;
            int i7 = i6 + 1;
            fArr[i6] = f5;
            int i8 = i7 + 1;
            fArr[i7] = f6;
            int i9 = i8 + 1;
            fArr[i8] = f7;
            int i10 = i9 + 1;
            fArr[i9] = f8;
            this.coordsLength = i10 + 1;
            fArr[i10] = f9;
        }

        public void enumeratePath(PathInterface pathInterface) {
            int i5;
            int i6 = 0;
            for (int i7 = 0; i7 < this.commandsLength; i7++) {
                byte b6 = this.commands[i7];
                if (b6 == 0) {
                    float[] fArr = this.coords;
                    int i8 = i6 + 1;
                    i5 = i8 + 1;
                    pathInterface.moveTo(fArr[i6], fArr[i8]);
                } else if (b6 != 1) {
                    if (b6 == 2) {
                        float[] fArr2 = this.coords;
                        int i9 = i6 + 1;
                        float f = fArr2[i6];
                        int i10 = i9 + 1;
                        float f5 = fArr2[i9];
                        int i11 = i10 + 1;
                        float f6 = fArr2[i10];
                        int i12 = i11 + 1;
                        float f7 = fArr2[i11];
                        int i13 = i12 + 1;
                        float f8 = fArr2[i12];
                        i6 = i13 + 1;
                        pathInterface.cubicTo(f, f5, f6, f7, f8, fArr2[i13]);
                    } else if (b6 == 3) {
                        float[] fArr3 = this.coords;
                        int i14 = i6 + 1;
                        int i15 = i14 + 1;
                        int i16 = i15 + 1;
                        pathInterface.quadTo(fArr3[i6], fArr3[i14], fArr3[i15], fArr3[i16]);
                        i6 = i16 + 1;
                    } else if (b6 != 8) {
                        boolean z5 = (b6 & CUBICTO) != 0;
                        boolean z6 = (b6 & LINETO) != 0;
                        float[] fArr4 = this.coords;
                        int i17 = i6 + 1;
                        float f9 = fArr4[i6];
                        int i18 = i17 + 1;
                        float f10 = fArr4[i17];
                        int i19 = i18 + 1;
                        float f11 = fArr4[i18];
                        int i20 = i19 + 1;
                        pathInterface.arcTo(f9, f10, f11, z5, z6, fArr4[i19], fArr4[i20]);
                        i6 = i20 + 1;
                    } else {
                        pathInterface.close();
                    }
                } else {
                    float[] fArr5 = this.coords;
                    int i21 = i6 + 1;
                    i5 = i21 + 1;
                    pathInterface.lineTo(fArr5[i6], fArr5[i21]);
                }
                i6 = i5;
            }
        }

        public boolean isEmpty() {
            return this.commandsLength == 0;
        }

        @Override // com.kvenjoy.kdraw.svg.SVG.PathInterface
        public void lineTo(float f, float f5) {
            addCommand(LINETO);
            coordsEnsure(2);
            float[] fArr = this.coords;
            int i5 = this.coordsLength;
            int i6 = i5 + 1;
            fArr[i5] = f;
            this.coordsLength = i6 + 1;
            fArr[i6] = f5;
        }

        @Override // com.kvenjoy.kdraw.svg.SVG.PathInterface
        public void moveTo(float f, float f5) {
            addCommand(MOVETO);
            coordsEnsure(2);
            float[] fArr = this.coords;
            int i5 = this.coordsLength;
            int i6 = i5 + 1;
            fArr[i5] = f;
            this.coordsLength = i6 + 1;
            fArr[i6] = f5;
        }

        @Override // com.kvenjoy.kdraw.svg.SVG.PathInterface
        public void quadTo(float f, float f5, float f6, float f7) {
            addCommand(QUADTO);
            coordsEnsure(4);
            float[] fArr = this.coords;
            int i5 = this.coordsLength;
            int i6 = i5 + 1;
            fArr[i5] = f;
            int i7 = i6 + 1;
            fArr[i6] = f5;
            int i8 = i7 + 1;
            fArr[i7] = f6;
            this.coordsLength = i8 + 1;
            fArr[i8] = f7;
        }
    }

    public interface PathInterface {
        void arcTo(float f, float f5, float f6, boolean z5, boolean z6, float f7, float f8);

        void close();

        void cubicTo(float f, float f5, float f6, float f7, float f8, float f9);

        void lineTo(float f, float f5);

        void moveTo(float f, float f5);

        void quadTo(float f, float f5, float f6, float f7);
    }

    public static class Pattern extends SvgViewBoxContainer implements NotDirectlyRendered {
        public Length height;
        public String href;
        public Boolean patternContentUnitsAreUser;
        public b patternTransform;
        public Boolean patternUnitsAreUser;
        public Length width;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public Length f2802x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public Length f2803y;
    }

    public static class PolyLine extends GraphicsElement {
        public float[] points;
    }

    public static class Polygon extends PolyLine {
    }

    public static class Rect extends GraphicsElement {
        public Length height;
        public Length rx;
        public Length ry;
        public Length width;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public Length f2804x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public Length f2805y;
    }

    public static class SolidColor extends SvgElementBase implements SvgContainer {
        public Length solidColor;
        public Length solidOpacity;

        @Override // com.kvenjoy.kdraw.svg.SVG.SvgContainer
        public void addChild(SvgObject svgObject) {
        }

        @Override // com.kvenjoy.kdraw.svg.SVG.SvgContainer
        public List<SvgObject> getChildren() {
            return Collections.emptyList();
        }
    }

    public static class Stop extends SvgElementBase implements SvgContainer {
        public Float offset;

        @Override // com.kvenjoy.kdraw.svg.SVG.SvgContainer
        public void addChild(SvgObject svgObject) {
        }

        @Override // com.kvenjoy.kdraw.svg.SVG.SvgContainer
        public List<SvgObject> getChildren() {
            return Collections.emptyList();
        }
    }

    public static class Style implements Cloneable {
        public static final int FONT_WEIGHT_BOLD = 700;
        public static final int FONT_WEIGHT_BOLDER = 1;
        public static final int FONT_WEIGHT_LIGHTER = -1;
        public static final int FONT_WEIGHT_NORMAL = 400;
        public CSSClipRect clip;
        public String clipPath;
        public FillRule clipRule;
        public Colour color;
        public TextDirection direction;
        public Boolean display;
        public SvgPaint fill;
        public Float fillOpacity;
        public FillRule fillRule;
        public List<String> fontFamily;
        public Length fontSize;
        public FontStyle fontStyle;
        public Integer fontWeight;
        public String markerEnd;
        public String markerMid;
        public String markerStart;
        public String mask;
        public Float opacity;
        public Boolean overflow;
        public SvgPaint solidColor;
        public Float solidOpacity;
        public long specifiedFlags = 0;
        public SvgPaint stopColor;
        public Float stopOpacity;
        public SvgPaint stroke;
        public Length[] strokeDashArray;
        public Length strokeDashOffset;
        public LineCaps strokeLineCap;
        public LineJoin strokeLineJoin;
        public Float strokeMiterLimit;
        public Float strokeOpacity;
        public Length strokeWidth;
        public TextAnchor textAnchor;
        public TextDecoration textDecoration;
        public VectorEffect vectorEffect;
        public SvgPaint viewportFill;
        public Float viewportFillOpacity;
        public Boolean visibility;

        public enum FillRule {
            NonZero,
            EvenOdd
        }

        public enum FontStyle {
            Normal,
            Italic,
            Oblique
        }

        public enum LineCaps {
            Butt,
            Round,
            Square
        }

        public enum LineJoin {
            Miter,
            Round,
            Bevel
        }

        public enum TextAnchor {
            Start,
            Middle,
            End
        }

        public enum TextDecoration {
            None,
            Underline,
            Overline,
            LineThrough,
            Blink
        }

        public enum TextDirection {
            LTR,
            RTL
        }

        public enum VectorEffect {
            None,
            NonScalingStroke
        }

        public static Style getDefaultStyle() {
            Style style = new Style();
            style.specifiedFlags = -1L;
            Colour colour = Colour.BLACK;
            style.fill = colour;
            FillRule fillRule = FillRule.NonZero;
            style.fillRule = fillRule;
            Float fValueOf = Float.valueOf(1.0f);
            style.fillOpacity = fValueOf;
            style.stroke = null;
            style.strokeOpacity = fValueOf;
            style.strokeWidth = new Length(1.0f);
            style.strokeLineCap = LineCaps.Butt;
            style.strokeLineJoin = LineJoin.Miter;
            style.strokeMiterLimit = Float.valueOf(4.0f);
            style.strokeDashArray = null;
            style.strokeDashOffset = new Length(0.0f);
            style.opacity = fValueOf;
            style.color = colour;
            style.fontFamily = null;
            style.fontSize = new Length(12.0f, Unit.pt);
            style.fontWeight = 400;
            style.fontStyle = FontStyle.Normal;
            style.textDecoration = TextDecoration.None;
            style.direction = TextDirection.LTR;
            style.textAnchor = TextAnchor.Start;
            Boolean bool = Boolean.TRUE;
            style.overflow = bool;
            style.clip = null;
            style.markerStart = null;
            style.markerMid = null;
            style.markerEnd = null;
            style.display = bool;
            style.visibility = bool;
            style.stopColor = colour;
            style.stopOpacity = fValueOf;
            style.clipPath = null;
            style.clipRule = fillRule;
            style.mask = null;
            style.solidColor = null;
            style.solidOpacity = fValueOf;
            style.viewportFill = null;
            style.viewportFillOpacity = fValueOf;
            style.vectorEffect = VectorEffect.None;
            return style;
        }

        public Object clone() {
            try {
                Style style = (Style) super.clone();
                Length[] lengthArr = this.strokeDashArray;
                if (lengthArr != null) {
                    style.strokeDashArray = (Length[]) lengthArr.clone();
                }
                return style;
            } catch (CloneNotSupportedException e5) {
                throw new InternalError(e5.toString());
            }
        }

        public void resetNonInheritingProperties() {
            resetNonInheritingProperties(false);
        }

        public void resetNonInheritingProperties(boolean z5) {
            Boolean bool = Boolean.TRUE;
            this.display = bool;
            if (!z5) {
                bool = Boolean.FALSE;
            }
            this.overflow = bool;
            this.clip = null;
            this.clipPath = null;
            this.opacity = Float.valueOf(1.0f);
            this.stopColor = Colour.BLACK;
            this.stopOpacity = Float.valueOf(1.0f);
            this.mask = null;
            this.solidColor = null;
            this.solidOpacity = Float.valueOf(1.0f);
            this.viewportFill = null;
            this.viewportFillOpacity = Float.valueOf(1.0f);
            this.vectorEffect = VectorEffect.None;
        }
    }

    public static class Svg extends SvgViewBoxContainer {
        public Length height;
        public String version;
        public Length width;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public Length f2806x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public Length f2807y;
    }

    public interface SvgConditional {
        String getRequiredExtensions();

        Set<String> getRequiredFeatures();

        Set<String> getRequiredFonts();

        Set<String> getRequiredFormats();

        Set<String> getSystemLanguage();

        void setRequiredExtensions(String str);

        void setRequiredFeatures(Set<String> set);

        void setRequiredFonts(Set<String> set);

        void setRequiredFormats(Set<String> set);

        void setSystemLanguage(Set<String> set);
    }

    public static class SvgConditionalContainer extends SvgElement implements SvgContainer, SvgConditional {
        public List<SvgObject> children = new ArrayList();
        public Set<String> requiredFeatures = null;
        public String requiredExtensions = null;
        public Set<String> systemLanguage = null;
        public Set<String> requiredFormats = null;
        public Set<String> requiredFonts = null;

        @Override // com.kvenjoy.kdraw.svg.SVG.SvgContainer
        public void addChild(SvgObject svgObject) {
            this.children.add(svgObject);
        }

        @Override // com.kvenjoy.kdraw.svg.SVG.SvgContainer
        public List<SvgObject> getChildren() {
            return this.children;
        }

        @Override // com.kvenjoy.kdraw.svg.SVG.SvgConditional
        public String getRequiredExtensions() {
            return this.requiredExtensions;
        }

        @Override // com.kvenjoy.kdraw.svg.SVG.SvgConditional
        public Set<String> getRequiredFeatures() {
            return this.requiredFeatures;
        }

        @Override // com.kvenjoy.kdraw.svg.SVG.SvgConditional
        public Set<String> getRequiredFonts() {
            return this.requiredFonts;
        }

        @Override // com.kvenjoy.kdraw.svg.SVG.SvgConditional
        public Set<String> getRequiredFormats() {
            return this.requiredFormats;
        }

        @Override // com.kvenjoy.kdraw.svg.SVG.SvgConditional
        public Set<String> getSystemLanguage() {
            return null;
        }

        @Override // com.kvenjoy.kdraw.svg.SVG.SvgConditional
        public void setRequiredExtensions(String str) {
            this.requiredExtensions = str;
        }

        @Override // com.kvenjoy.kdraw.svg.SVG.SvgConditional
        public void setRequiredFeatures(Set<String> set) {
            this.requiredFeatures = set;
        }

        @Override // com.kvenjoy.kdraw.svg.SVG.SvgConditional
        public void setRequiredFonts(Set<String> set) {
            this.requiredFonts = set;
        }

        @Override // com.kvenjoy.kdraw.svg.SVG.SvgConditional
        public void setRequiredFormats(Set<String> set) {
            this.requiredFormats = set;
        }

        @Override // com.kvenjoy.kdraw.svg.SVG.SvgConditional
        public void setSystemLanguage(Set<String> set) {
            this.systemLanguage = set;
        }
    }

    public static class SvgConditionalElement extends SvgElement implements SvgConditional {
        public Set<String> requiredFeatures = null;
        public String requiredExtensions = null;
        public Set<String> systemLanguage = null;
        public Set<String> requiredFormats = null;
        public Set<String> requiredFonts = null;

        public String getRequiredExtensions() {
            return this.requiredExtensions;
        }

        public Set<String> getRequiredFeatures() {
            return this.requiredFeatures;
        }

        public Set<String> getRequiredFonts() {
            return this.requiredFonts;
        }

        public Set<String> getRequiredFormats() {
            return this.requiredFormats;
        }

        public Set<String> getSystemLanguage() {
            return this.systemLanguage;
        }

        public void setRequiredExtensions(String str) {
            this.requiredExtensions = str;
        }

        public void setRequiredFeatures(Set<String> set) {
            this.requiredFeatures = set;
        }

        public void setRequiredFonts(Set<String> set) {
            this.requiredFonts = set;
        }

        public void setRequiredFormats(Set<String> set) {
            this.requiredFormats = set;
        }

        public void setSystemLanguage(Set<String> set) {
            this.systemLanguage = set;
        }
    }

    public interface SvgContainer {
        void addChild(SvgObject svgObject);

        List<SvgObject> getChildren();
    }

    public static class SvgElement extends SvgElementBase {
        public Box boundingBox = null;
    }

    public static class SvgElementBase extends SvgObject {
        public String id = null;
        public Boolean spacePreserve = null;
        public Style baseStyle = null;
        public Style style = null;
        public List<String> classNames = null;
    }

    public static class SvgLinearGradient extends GradientElement {

        /* JADX INFO: renamed from: x1, reason: collision with root package name */
        public Length f2808x1;

        /* JADX INFO: renamed from: x2, reason: collision with root package name */
        public Length f2809x2;

        /* JADX INFO: renamed from: y1, reason: collision with root package name */
        public Length f2810y1;

        /* JADX INFO: renamed from: y2, reason: collision with root package name */
        public Length f2811y2;
    }

    public static class SvgObject {
        public SVG document;
        public SvgContainer parent;

        public String toString() {
            return getClass().getSimpleName();
        }
    }

    public static abstract class SvgPaint implements Cloneable {
    }

    public static class SvgPreserveAspectRatioContainer extends SvgConditionalContainer {
        public PreserveAspectRatio preserveAspectRatio = null;
    }

    public static class SvgRadialGradient extends GradientElement {
        public Length cx;
        public Length cy;
        public Length fx;
        public Length fy;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public Length f2812r;
    }

    public static class SvgViewBoxContainer extends SvgPreserveAspectRatioContainer {
        public Box viewBox;
    }

    public static class Switch extends Group {
    }

    public static class Symbol extends SvgViewBoxContainer implements NotDirectlyRendered {
    }

    public static class TRef extends TextContainer implements TextChild {
        public String href;
        private TextRoot textRoot;

        @Override // com.kvenjoy.kdraw.svg.SVG.TextChild
        public TextRoot getTextRoot() {
            return this.textRoot;
        }

        @Override // com.kvenjoy.kdraw.svg.SVG.TextChild
        public void setTextRoot(TextRoot textRoot) {
            this.textRoot = textRoot;
        }
    }

    public static class TSpan extends TextPositionedContainer implements TextChild {
        private TextRoot textRoot;

        @Override // com.kvenjoy.kdraw.svg.SVG.TextContainer, com.kvenjoy.kdraw.svg.SVG.SvgConditionalContainer, com.kvenjoy.kdraw.svg.SVG.SvgContainer
        public /* bridge */ /* synthetic */ void addChild(SvgObject svgObject) throws SAXException {
            super.addChild(svgObject);
        }

        @Override // com.kvenjoy.kdraw.svg.SVG.TextChild
        public TextRoot getTextRoot() {
            return this.textRoot;
        }

        @Override // com.kvenjoy.kdraw.svg.SVG.TextChild
        public void setTextRoot(TextRoot textRoot) {
            this.textRoot = textRoot;
        }
    }

    public static class Text extends TextPositionedContainer implements TextRoot, HasTransform {
        public b transform;

        @Override // com.kvenjoy.kdraw.svg.SVG.TextContainer, com.kvenjoy.kdraw.svg.SVG.SvgConditionalContainer, com.kvenjoy.kdraw.svg.SVG.SvgContainer
        public /* bridge */ /* synthetic */ void addChild(SvgObject svgObject) throws SAXException {
            super.addChild(svgObject);
        }

        @Override // com.kvenjoy.kdraw.svg.SVG.HasTransform
        public void setTransform(b bVar) {
            this.transform = bVar;
        }
    }

    public interface TextChild {
        TextRoot getTextRoot();

        void setTextRoot(TextRoot textRoot);
    }

    public static class TextContainer extends SvgConditionalContainer {
        @Override // com.kvenjoy.kdraw.svg.SVG.SvgConditionalContainer, com.kvenjoy.kdraw.svg.SVG.SvgContainer
        public void addChild(SvgObject svgObject) throws SAXException {
            if (svgObject instanceof TextChild) {
                this.children.add(svgObject);
                return;
            }
            throw new SAXException("Text content elements cannot contain " + svgObject + " elements.");
        }
    }

    public static class TextPath extends TextContainer implements TextChild {
        public String href;
        public Length startOffset;
        private TextRoot textRoot;

        @Override // com.kvenjoy.kdraw.svg.SVG.TextChild
        public TextRoot getTextRoot() {
            return this.textRoot;
        }

        @Override // com.kvenjoy.kdraw.svg.SVG.TextChild
        public void setTextRoot(TextRoot textRoot) {
            this.textRoot = textRoot;
        }
    }

    public static class TextPositionedContainer extends TextContainer {
        public List<Length> dx;
        public List<Length> dy;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public List<Length> f2813x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public List<Length> f2814y;
    }

    public interface TextRoot {
    }

    public static class TextSequence extends SvgObject implements TextChild {
        public String text;
        private TextRoot textRoot;

        public TextSequence(String str) {
            this.text = str;
        }

        @Override // com.kvenjoy.kdraw.svg.SVG.TextChild
        public TextRoot getTextRoot() {
            return this.textRoot;
        }

        @Override // com.kvenjoy.kdraw.svg.SVG.TextChild
        public void setTextRoot(TextRoot textRoot) {
            this.textRoot = textRoot;
        }

        @Override // com.kvenjoy.kdraw.svg.SVG.SvgObject
        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append(getClass().getSimpleName());
            sb.append(" '");
            return androidx.activity.b.m(sb, this.text, "'");
        }
    }

    public enum Unit {
        px,
        em,
        ex,
        in,
        cm,
        mm,
        pt,
        pc,
        percent
    }

    public static class Use extends Group {
        public Length height;
        public String href;
        public Length width;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public Length f2815x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public Length f2816y;
    }

    public static class View extends SvgViewBoxContainer implements NotDirectlyRendered {
    }

    private Box getDocumentDimensions(float f) {
        Unit unit;
        Unit unit2;
        Unit unit3;
        Unit unit4;
        float fFloatValue;
        Unit unit5;
        Svg svg = this.rootElement;
        Length length = svg.width;
        Length length2 = svg.height;
        if (length == null || length.isZero() || (unit = length.unit) == (unit2 = Unit.percent) || unit == (unit3 = Unit.em) || unit == (unit4 = Unit.ex)) {
            return new Box(-1.0f, -1.0f, -1.0f, -1.0f);
        }
        float fFloatValue2 = length.floatValue(f);
        if (length2 == null) {
            Box box = this.rootElement.viewBox;
            fFloatValue = box != null ? (box.height * fFloatValue2) / box.width : fFloatValue2;
        } else {
            if (length2.isZero() || (unit5 = length2.unit) == unit2 || unit5 == unit3 || unit5 == unit4) {
                return new Box(-1.0f, -1.0f, -1.0f, -1.0f);
            }
            fFloatValue = length2.floatValue(f);
        }
        return new Box(0.0f, 0.0f, fFloatValue2, fFloatValue);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private List<SvgObject> getElementsByTagName(SvgContainer svgContainer, Class cls) {
        ArrayList arrayList = new ArrayList();
        if (svgContainer.getClass() == cls) {
            arrayList.add((SvgObject) svgContainer);
        }
        for (Object obj : svgContainer.getChildren()) {
            if (obj.getClass() == cls) {
                arrayList.add(obj);
            }
            if (obj instanceof SvgContainer) {
                getElementsByTagName((SvgContainer) obj, cls);
            }
        }
        return arrayList;
    }

    public static SVG getFromInputStream(InputStream inputStream) {
        return new SVGParser().parse(inputStream);
    }

    public static SVG getFromString(String str) {
        return new SVGParser().parse(new ByteArrayInputStream(str.getBytes()));
    }

    public static String getVersion() {
        return VERSION;
    }

    public void addCSSRules(CSSParser.Ruleset ruleset) {
        this.cssRules.addAll(ruleset);
    }

    public List<CSSParser.Rule> getCSSRules() {
        return this.cssRules.getRules();
    }

    public float getDocumentAspectRatio() {
        Svg svg = this.rootElement;
        if (svg == null) {
            throw new IllegalArgumentException("SVG document is empty");
        }
        Length length = svg.width;
        Length length2 = svg.height;
        if (length != null && length2 != null) {
            Unit unit = length.unit;
            Unit unit2 = Unit.percent;
            if (unit != unit2 && length2.unit != unit2) {
                if (length.isZero() || length2.isZero()) {
                    return -1.0f;
                }
                return length.floatValue(this.renderDPI) / length2.floatValue(this.renderDPI);
            }
        }
        Box box = svg.viewBox;
        if (box != null) {
            float f = box.width;
            if (f != 0.0f) {
                float f5 = box.height;
                if (f5 != 0.0f) {
                    return f / f5;
                }
            }
        }
        return -1.0f;
    }

    public String getDocumentDescription() {
        if (this.rootElement != null) {
            return this.desc;
        }
        throw new IllegalArgumentException("SVG document is empty");
    }

    public float getDocumentHeight() {
        if (this.rootElement != null) {
            return getDocumentDimensions(this.renderDPI).height;
        }
        throw new IllegalArgumentException("SVG document is empty");
    }

    public PreserveAspectRatio getDocumentPreserveAspectRatio() {
        Svg svg = this.rootElement;
        if (svg == null) {
            throw new IllegalArgumentException("SVG document is empty");
        }
        PreserveAspectRatio preserveAspectRatio = svg.preserveAspectRatio;
        if (preserveAspectRatio == null) {
            return null;
        }
        return preserveAspectRatio;
    }

    public String getDocumentSVGVersion() {
        Svg svg = this.rootElement;
        if (svg != null) {
            return svg.version;
        }
        throw new IllegalArgumentException("SVG document is empty");
    }

    public String getDocumentTitle() {
        if (this.rootElement != null) {
            return this.title;
        }
        throw new IllegalArgumentException("SVG document is empty");
    }

    public i getDocumentViewBox() {
        Svg svg = this.rootElement;
        if (svg == null) {
            throw new IllegalArgumentException("SVG document is empty");
        }
        Box box = svg.viewBox;
        if (box == null) {
            return null;
        }
        return box.toRectF();
    }

    public float getDocumentWidth() {
        if (this.rootElement != null) {
            return getDocumentDimensions(this.renderDPI).width;
        }
        throw new IllegalArgumentException("SVG document is empty");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SvgElementBase getElementById(SvgContainer svgContainer, String str) {
        SvgElementBase elementById;
        SvgElementBase svgElementBase = (SvgElementBase) svgContainer;
        if (str.equals(svgElementBase.id)) {
            return svgElementBase;
        }
        for (Object obj : svgContainer.getChildren()) {
            if (obj instanceof SvgElementBase) {
                SvgElementBase svgElementBase2 = (SvgElementBase) obj;
                if (str.equals(svgElementBase2.id)) {
                    return svgElementBase2;
                }
                if ((obj instanceof SvgContainer) && (elementById = getElementById((SvgContainer) obj, str)) != null) {
                    return elementById;
                }
            }
        }
        return null;
    }

    public SvgObject getElementById(String str) {
        if (str == null || str.length() == 0) {
            return null;
        }
        if (str.equals(this.rootElement.id)) {
            return this.rootElement;
        }
        if (this.idToElementMap.containsKey(str)) {
            return this.idToElementMap.get(str);
        }
        SvgElementBase elementById = getElementById(this.rootElement, str);
        this.idToElementMap.put(str, elementById);
        return elementById;
    }

    public List<SvgObject> getElementsByTagName(Class cls) {
        return getElementsByTagName(this.rootElement, cls);
    }

    public float getRenderDPI() {
        return this.renderDPI;
    }

    public Svg getRootElement() {
        return this.rootElement;
    }

    public Set<String> getViewList() {
        if (this.rootElement == null) {
            throw new IllegalArgumentException("SVG document is empty");
        }
        List<SvgObject> elementsByTagName = getElementsByTagName(View.class);
        HashSet hashSet = new HashSet(elementsByTagName.size());
        Iterator<SvgObject> it = elementsByTagName.iterator();
        while (it.hasNext()) {
            String str = ((View) it.next()).id;
            if (str != null) {
                hashSet.add(str);
            } else {
                System.out.println("AndroidSVG getViewList(): found a <view> without an id attribute");
            }
        }
        return hashSet;
    }

    public boolean hasCSSRules() {
        return !this.cssRules.isEmpty();
    }

    public SvgObject resolveIRI(String str) {
        if (str != null && str.length() > 1 && str.startsWith("#")) {
            return getElementById(str.substring(1));
        }
        return null;
    }

    public void setDesc(String str) {
        this.desc = str;
    }

    public void setDocumentHeight(float f) {
        Svg svg = this.rootElement;
        if (svg == null) {
            throw new IllegalArgumentException("SVG document is empty");
        }
        svg.height = new Length(f);
    }

    public void setDocumentHeight(String str) throws SVGParseException {
        Svg svg = this.rootElement;
        if (svg == null) {
            throw new IllegalArgumentException("SVG document is empty");
        }
        try {
            svg.height = SVGParser.parseLength(str);
        } catch (SAXException e5) {
            throw new SVGParseException(e5.getMessage());
        }
    }

    public void setDocumentPreserveAspectRatio(PreserveAspectRatio preserveAspectRatio) {
        Svg svg = this.rootElement;
        if (svg == null) {
            throw new IllegalArgumentException("SVG document is empty");
        }
        svg.preserveAspectRatio = preserveAspectRatio;
    }

    public void setDocumentViewBox(float f, float f5, float f6, float f7) {
        Svg svg = this.rootElement;
        if (svg == null) {
            throw new IllegalArgumentException("SVG document is empty");
        }
        svg.viewBox = new Box(f, f5, f6, f7);
    }

    public void setDocumentWidth(float f) {
        Svg svg = this.rootElement;
        if (svg == null) {
            throw new IllegalArgumentException("SVG document is empty");
        }
        svg.width = new Length(f);
    }

    public void setDocumentWidth(String str) throws SVGParseException {
        Svg svg = this.rootElement;
        if (svg == null) {
            throw new IllegalArgumentException("SVG document is empty");
        }
        try {
            svg.width = SVGParser.parseLength(str);
        } catch (SAXException e5) {
            throw new SVGParseException(e5.getMessage());
        }
    }

    public void setRenderDPI(float f) {
        this.renderDPI = f;
    }

    public void setRootElement(Svg svg) {
        this.rootElement = svg;
    }

    public void setTitle(String str) {
        this.title = str;
    }
}
