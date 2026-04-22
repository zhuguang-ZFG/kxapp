package y;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.util.Xml;
import com.kvenjoy.kdraw.picture.PictureFragment;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Shader f6035a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ColorStateList f6036b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f6037c;

    public b(Shader shader, ColorStateList colorStateList, int i5) {
        this.f6035a = shader;
        this.f6036b = colorStateList;
        this.f6037c = i5;
    }

    public final boolean b() {
        ColorStateList colorStateList;
        return this.f6035a == null && (colorStateList = this.f6036b) != null && colorStateList.isStateful();
    }

    /* JADX WARN: Code restructure failed: missing block: B:53:0x017e, code lost:
    
        if (r8.size() <= 0) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0180, code lost:
    
        r0 = new y.d(r8, r15);
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0186, code lost:
    
        r0 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0187, code lost:
    
        if (r0 == null) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x018c, code lost:
    
        if (r19 == false) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x018e, code lost:
    
        r0 = new y.d(r5, r10, r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0192, code lost:
    
        r0 = new y.d(r5, r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0196, code lost:
    
        if (r11 == 1) goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0199, code lost:
    
        if (r11 == 2) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x019b, code lost:
    
        r4 = r0.f6048a;
        r0 = r0.f6049b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x01a1, code lost:
    
        if (r7 == 1) goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x01a3, code lost:
    
        if (r7 == 2) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x01a5, code lost:
    
        r1 = android.graphics.Shader.TileMode.CLAMP;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x01a8, code lost:
    
        r1 = android.graphics.Shader.TileMode.MIRROR;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x01ab, code lost:
    
        r1 = android.graphics.Shader.TileMode.REPEAT;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x01ad, code lost:
    
        r3 = new android.graphics.LinearGradient(r12, r26, r25, r15, r4, r0, r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x01be, code lost:
    
        r3 = new android.graphics.SweepGradient(r7, r9, r0.f6048a, r0.f6049b);
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x01d3, code lost:
    
        if (r8 <= 0.0f) goto L86;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x01d5, code lost:
    
        r1 = r0.f6048a;
        r0 = r0.f6049b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x01dc, code lost:
    
        if (r7 == 1) goto L82;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x01df, code lost:
    
        if (r7 == 2) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x01e1, code lost:
    
        r5 = android.graphics.Shader.TileMode.CLAMP;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x01e4, code lost:
    
        r5 = android.graphics.Shader.TileMode.MIRROR;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x01e7, code lost:
    
        r5 = android.graphics.Shader.TileMode.REPEAT;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x01e9, code lost:
    
        r3 = new android.graphics.RadialGradient(r7, r9, r8, r1, r0, r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x0201, code lost:
    
        return new y.b(r3, null, 0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x0209, code lost:
    
        throw new org.xmlpull.v1.XmlPullParserException("<gradient> tag requires 'gradientRadius' attribute with radial type");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static b a(Resources resources, int i5, Resources.Theme theme) {
        int next;
        float f;
        XmlResourceParser xml = resources.getXml(i5);
        AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xml);
        do {
            next = xml.next();
            if (next == 2) {
                break;
            }
        } while (next != 1);
        if (next != 2) {
            throw new XmlPullParserException("No start tag found");
        }
        String name = xml.getName();
        name.getClass();
        if (!name.equals("gradient")) {
            if (name.equals("selector")) {
                ColorStateList colorStateListB = a.b(resources, xml, attributeSetAsAttributeSet, theme);
                return new b(null, colorStateListB, colorStateListB.getDefaultColor());
            }
            throw new XmlPullParserException(xml.getPositionDescription() + ": unsupported complex color tag " + name);
        }
        String name2 = xml.getName();
        if (!name2.equals("gradient")) {
            throw new XmlPullParserException(xml.getPositionDescription() + ": invalid gradient color tag " + name2);
        }
        TypedArray typedArrayF = i.f(resources, theme, attributeSetAsAttributeSet, v.a.f5186d);
        float fB = i.b(typedArrayF, xml, "startX", 8, 0.0f);
        float fB2 = i.b(typedArrayF, xml, "startY", 9, 0.0f);
        float fB3 = i.b(typedArrayF, xml, "endX", 10, 0.0f);
        float fB4 = i.b(typedArrayF, xml, "endY", 11, 0.0f);
        float fB5 = i.b(typedArrayF, xml, "centerX", 3, 0.0f);
        float fB6 = i.b(typedArrayF, xml, "centerY", 4, 0.0f);
        int iC = i.c(typedArrayF, xml, PictureFragment.KEY_TYPE, 2, 0);
        int color = !i.e(xml, "startColor") ? 0 : typedArrayF.getColor(0, 0);
        boolean zE = i.e(xml, "centerColor");
        int color2 = !i.e(xml, "centerColor") ? 0 : typedArrayF.getColor(7, 0);
        int color3 = !i.e(xml, "endColor") ? 0 : typedArrayF.getColor(1, 0);
        int iC2 = i.c(typedArrayF, xml, "tileMode", 6, 0);
        float fB7 = i.b(typedArrayF, xml, "gradientRadius", 5, 0.0f);
        typedArrayF.recycle();
        int depth = xml.getDepth() + 1;
        ArrayList arrayList = new ArrayList(20);
        ArrayList arrayList2 = new ArrayList(20);
        while (true) {
            int next2 = xml.next();
            float f5 = fB3;
            if (next2 == 1) {
                f = fB2;
                break;
            }
            int depth2 = xml.getDepth();
            f = fB2;
            if (depth2 < depth && next2 == 3) {
                break;
            }
            if (next2 == 2 && depth2 <= depth && xml.getName().equals("item")) {
                TypedArray typedArrayF2 = i.f(resources, theme, attributeSetAsAttributeSet, v.a.f5187e);
                boolean zHasValue = typedArrayF2.hasValue(0);
                boolean zHasValue2 = typedArrayF2.hasValue(1);
                if (!zHasValue || !zHasValue2) {
                    break;
                }
                int color4 = typedArrayF2.getColor(0, 0);
                float f6 = typedArrayF2.getFloat(1, 0.0f);
                typedArrayF2.recycle();
                arrayList2.add(Integer.valueOf(color4));
                arrayList.add(Float.valueOf(f6));
            }
            fB3 = f5;
            fB2 = f;
        }
        throw new XmlPullParserException(xml.getPositionDescription() + ": <item> tag requires a 'color' attribute and a 'offset' attribute!");
    }
}
