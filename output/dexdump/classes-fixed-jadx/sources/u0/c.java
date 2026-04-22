package u0;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.Keyframe;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.animation.TypeEvaluator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.util.Xml;
import android.view.InflateException;
import android.view.animation.AnimationUtils;
import com.kvenjoy.kdraw.virtual.GcodePreprocessorUtils;
import java.io.IOException;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParserException;
import y.i;
import z.c;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class c {

    public static class a implements TypeEvaluator<c.a[]> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public c.a[] f5041a;

        @Override // android.animation.TypeEvaluator
        public final c.a[] evaluate(float f, c.a[] aVarArr, c.a[] aVarArr2) {
            c.a[] aVarArr3 = aVarArr;
            c.a[] aVarArr4 = aVarArr2;
            if (!z.c.a(aVarArr3, aVarArr4)) {
                throw new IllegalArgumentException("Can't interpolate between two incompatible pathData");
            }
            if (!z.c.a(this.f5041a, aVarArr3)) {
                this.f5041a = z.c.e(aVarArr3);
            }
            for (int i5 = 0; i5 < aVarArr3.length; i5++) {
                c.a aVar = this.f5041a[i5];
                c.a aVar2 = aVarArr3[i5];
                c.a aVar3 = aVarArr4[i5];
                aVar.getClass();
                aVar.f6174a = aVar2.f6174a;
                int i6 = 0;
                while (true) {
                    float[] fArr = aVar2.f6175b;
                    if (i6 < fArr.length) {
                        aVar.f6175b[i6] = (aVar3.f6175b[i6] * f) + ((1.0f - f) * fArr[i6]);
                        i6++;
                    }
                }
            }
            return this.f5041a;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:169:0x0331, code lost:
    
        if (r32 == null) goto L178;
     */
    /* JADX WARN: Code restructure failed: missing block: B:170:0x0333, code lost:
    
        if (r13 == null) goto L178;
     */
    /* JADX WARN: Code restructure failed: missing block: B:171:0x0335, code lost:
    
        r1 = new android.animation.Animator[r13.size()];
        r2 = r13.iterator();
        r14 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:173:0x0344, code lost:
    
        if (r2.hasNext() == false) goto L186;
     */
    /* JADX WARN: Code restructure failed: missing block: B:174:0x0346, code lost:
    
        r1[r14] = (android.animation.Animator) r2.next();
        r14 = r14 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:175:0x0352, code lost:
    
        if (r33 != 0) goto L177;
     */
    /* JADX WARN: Code restructure failed: missing block: B:176:0x0354, code lost:
    
        r32.playTogether(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:177:0x0358, code lost:
    
        r32.playSequentially(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:178:0x035b, code lost:
    
        return r0;
     */
    /* JADX WARN: Removed duplicated region for block: B:163:0x030a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Animator a(Context context, Resources resources, Resources.Theme theme, XmlResourceParser xmlResourceParser, AttributeSet attributeSet, AnimatorSet animatorSet, int i5) throws XmlPullParserException, IOException {
        PropertyValuesHolder[] propertyValuesHolderArr;
        AttributeSet attributeSet2;
        String str;
        PropertyValuesHolder propertyValuesHolderC;
        int size;
        int i6;
        float f;
        String str2;
        Animator animatorE;
        Resources resources2 = resources;
        Resources.Theme theme2 = theme;
        int depth = xmlResourceParser.getDepth();
        Animator animator = null;
        ArrayList arrayList = null;
        while (true) {
            int next = xmlResourceParser.next();
            int i7 = 3;
            boolean z5 = false;
            if (next == 3 && xmlResourceParser.getDepth() <= depth) {
                break;
            }
            int i8 = 1;
            if (next == 1) {
                break;
            }
            int i9 = 2;
            if (next == 2) {
                String name = xmlResourceParser.getName();
                if (name.equals("objectAnimator")) {
                    ObjectAnimator objectAnimator = new ObjectAnimator();
                    e(context, resources, theme, attributeSet, objectAnimator, xmlResourceParser);
                    animatorE = objectAnimator;
                } else if (name.equals("animator")) {
                    animatorE = e(context, resources, theme, attributeSet, null, xmlResourceParser);
                } else {
                    if (name.equals("set")) {
                        AnimatorSet animatorSet2 = new AnimatorSet();
                        TypedArray typedArrayF = i.f(resources2, theme2, attributeSet, u0.a.f5028h);
                        a(context, resources, theme, xmlResourceParser, attributeSet, animatorSet2, i.c(typedArrayF, xmlResourceParser, "ordering", 0, 0));
                        typedArrayF.recycle();
                        animator = animatorSet2;
                    } else {
                        String str3 = "propertyValuesHolder";
                        if (!name.equals("propertyValuesHolder")) {
                            throw new RuntimeException("Unknown animator name: " + xmlResourceParser.getName());
                        }
                        AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xmlResourceParser);
                        ArrayList arrayList2 = null;
                        while (true) {
                            int eventType = xmlResourceParser.getEventType();
                            if (eventType == i7 || eventType == i8) {
                                break;
                            }
                            if (eventType != i9) {
                                xmlResourceParser.next();
                            } else {
                                if (xmlResourceParser.getName().equals(str3)) {
                                    TypedArray typedArrayF2 = i.f(resources2, theme2, attributeSetAsAttributeSet, u0.a.f5029i);
                                    String strD = i.d(typedArrayF2, xmlResourceParser, "propertyName", i7);
                                    int iC = i.c(typedArrayF2, xmlResourceParser, "valueType", i9, 4);
                                    int i10 = iC;
                                    ArrayList arrayList3 = null;
                                    while (true) {
                                        int next2 = xmlResourceParser.next();
                                        attributeSet2 = attributeSetAsAttributeSet;
                                        if (next2 == i7 || next2 == 1) {
                                            break;
                                        }
                                        if (xmlResourceParser.getName().equals("keyframe")) {
                                            int[] iArr = u0.a.f5030j;
                                            if (i10 == 4) {
                                                TypedArray typedArrayF3 = i.f(resources2, theme2, Xml.asAttributeSet(xmlResourceParser), iArr);
                                                TypedValue typedValuePeekValue = !i.e(xmlResourceParser, "value") ? null : typedArrayF3.peekValue(0);
                                                i10 = ((typedValuePeekValue != null) && d(typedValuePeekValue.type)) ? 3 : 0;
                                                typedArrayF3.recycle();
                                            }
                                            TypedArray typedArrayF4 = i.f(resources2, theme2, Xml.asAttributeSet(xmlResourceParser), iArr);
                                            str2 = str3;
                                            float fB = i.b(typedArrayF4, xmlResourceParser, "fraction", 3, -1.0f);
                                            TypedValue typedValuePeekValue2 = !i.e(xmlResourceParser, "value") ? null : typedArrayF4.peekValue(0);
                                            boolean z6 = typedValuePeekValue2 != null;
                                            int i11 = i10 == 4 ? (z6 && d(typedValuePeekValue2.type)) ? 3 : 0 : i10;
                                            Keyframe keyframeOfInt = z6 ? i11 != 0 ? (i11 == 1 || i11 == 3) ? Keyframe.ofInt(fB, i.c(typedArrayF4, xmlResourceParser, "value", 0, 0)) : null : Keyframe.ofFloat(fB, i.b(typedArrayF4, xmlResourceParser, "value", 0, 0.0f)) : i11 == 0 ? Keyframe.ofFloat(fB) : Keyframe.ofInt(fB);
                                            int resourceId = !i.e(xmlResourceParser, "interpolator") ? 0 : typedArrayF4.getResourceId(1, 0);
                                            if (resourceId > 0) {
                                                keyframeOfInt.setInterpolator(AnimationUtils.loadInterpolator(context, resourceId));
                                            }
                                            typedArrayF4.recycle();
                                            ArrayList arrayList4 = arrayList3;
                                            if (keyframeOfInt != null) {
                                                if (arrayList4 == null) {
                                                    arrayList4 = new ArrayList();
                                                }
                                                arrayList4.add(keyframeOfInt);
                                                arrayList3 = arrayList4;
                                            }
                                            xmlResourceParser.next();
                                        } else {
                                            str2 = str3;
                                        }
                                        resources2 = resources;
                                        theme2 = theme;
                                        attributeSetAsAttributeSet = attributeSet2;
                                        str3 = str2;
                                        i7 = 3;
                                    }
                                    str = str3;
                                    ArrayList arrayList5 = arrayList3;
                                    if (arrayList5 == null || (size = arrayList5.size()) <= 0) {
                                        i7 = 3;
                                        propertyValuesHolderC = null;
                                    } else {
                                        Keyframe keyframe = (Keyframe) arrayList5.get(0);
                                        Keyframe keyframe2 = (Keyframe) arrayList5.get(size - 1);
                                        float fraction = keyframe2.getFraction();
                                        if (fraction < 1.0f) {
                                            if (fraction < 0.0f) {
                                                keyframe2.setFraction(1.0f);
                                            } else {
                                                arrayList5.add(arrayList5.size(), b(keyframe2, 1.0f));
                                                size++;
                                            }
                                        }
                                        float fraction2 = keyframe.getFraction();
                                        if (fraction2 != 0.0f) {
                                            if (fraction2 < 0.0f) {
                                                keyframe.setFraction(0.0f);
                                            } else {
                                                arrayList5.add(0, b(keyframe, 0.0f));
                                                size++;
                                            }
                                        }
                                        Keyframe[] keyframeArr = new Keyframe[size];
                                        arrayList5.toArray(keyframeArr);
                                        int i12 = 0;
                                        while (i12 < size) {
                                            Keyframe keyframe3 = keyframeArr[i12];
                                            if (keyframe3.getFraction() >= 0.0f) {
                                                i6 = size;
                                            } else {
                                                if (i12 == 0) {
                                                    f = 0.0f;
                                                } else {
                                                    int i13 = size - 1;
                                                    if (i12 == i13) {
                                                        f = 1.0f;
                                                    } else {
                                                        int i14 = i12 + 1;
                                                        int i15 = i12;
                                                        while (i14 < i13 && keyframeArr[i14].getFraction() < 0.0f) {
                                                            int i16 = i14;
                                                            i14++;
                                                            i15 = i16;
                                                        }
                                                        float fraction3 = (keyframeArr[i15 + 1].getFraction() - keyframeArr[i12 - 1].getFraction()) / ((i15 - i12) + 2);
                                                        int i17 = i12;
                                                        while (true) {
                                                            i6 = size;
                                                            if (i17 <= i15) {
                                                                keyframeArr[i17].setFraction(keyframeArr[i17 - 1].getFraction() + fraction3);
                                                                i17++;
                                                                size = i6;
                                                                i15 = i15;
                                                            }
                                                        }
                                                    }
                                                }
                                                keyframe3.setFraction(f);
                                                i6 = size;
                                            }
                                            i12++;
                                            size = i6;
                                        }
                                        propertyValuesHolderC = PropertyValuesHolder.ofKeyframe(strD, keyframeArr);
                                        i7 = 3;
                                        if (i10 == 3) {
                                            propertyValuesHolderC.setEvaluator(d.f5042a);
                                        }
                                    }
                                    if (propertyValuesHolderC == null) {
                                        propertyValuesHolderC = c(typedArrayF2, iC, 0, 1, strD);
                                    }
                                    if (propertyValuesHolderC != null) {
                                        if (arrayList2 == null) {
                                            arrayList2 = new ArrayList();
                                        }
                                        arrayList2.add(propertyValuesHolderC);
                                    }
                                    typedArrayF2.recycle();
                                } else {
                                    attributeSet2 = attributeSetAsAttributeSet;
                                    str = str3;
                                }
                                xmlResourceParser.next();
                                resources2 = resources;
                                theme2 = theme;
                                attributeSetAsAttributeSet = attributeSet2;
                                str3 = str;
                                i8 = 1;
                                i9 = 2;
                            }
                        }
                        if (arrayList2 != null) {
                            int size2 = arrayList2.size();
                            propertyValuesHolderArr = new PropertyValuesHolder[size2];
                            for (int i18 = 0; i18 < size2; i18++) {
                                propertyValuesHolderArr[i18] = (PropertyValuesHolder) arrayList2.get(i18);
                            }
                        } else {
                            propertyValuesHolderArr = null;
                        }
                        if (propertyValuesHolderArr != null && (animator instanceof ValueAnimator)) {
                            ((ValueAnimator) animator).setValues(propertyValuesHolderArr);
                        }
                        z5 = true;
                        animator = animator;
                    }
                    if (animatorSet != null && !z5) {
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                        }
                        arrayList.add(animator);
                    }
                    resources2 = resources;
                    theme2 = theme;
                }
                animator = animatorE;
                if (animatorSet != null) {
                    if (arrayList == null) {
                    }
                    arrayList.add(animator);
                }
                resources2 = resources;
                theme2 = theme;
            }
        }
    }

    public static Keyframe b(Keyframe keyframe, float f) {
        return keyframe.getType() == Float.TYPE ? Keyframe.ofFloat(f) : keyframe.getType() == Integer.TYPE ? Keyframe.ofInt(f) : Keyframe.ofObject(f);
    }

    public static PropertyValuesHolder c(TypedArray typedArray, int i5, int i6, int i7, String str) {
        PropertyValuesHolder propertyValuesHolderOfFloat;
        PropertyValuesHolder propertyValuesHolderOfObject;
        TypedValue typedValuePeekValue = typedArray.peekValue(i6);
        boolean z5 = typedValuePeekValue != null;
        int i8 = z5 ? typedValuePeekValue.type : 0;
        TypedValue typedValuePeekValue2 = typedArray.peekValue(i7);
        boolean z6 = typedValuePeekValue2 != null;
        int i9 = z6 ? typedValuePeekValue2.type : 0;
        if (i5 == 4) {
            i5 = ((z5 && d(i8)) || (z6 && d(i9))) ? 3 : 0;
        }
        boolean z7 = i5 == 0;
        PropertyValuesHolder propertyValuesHolderOfInt = null;
        if (i5 != 2) {
            d dVar = i5 == 3 ? d.f5042a : null;
            if (z7) {
                if (z5) {
                    float dimension = i8 == 5 ? typedArray.getDimension(i6, 0.0f) : typedArray.getFloat(i6, 0.0f);
                    if (z6) {
                        propertyValuesHolderOfFloat = PropertyValuesHolder.ofFloat(str, dimension, i9 == 5 ? typedArray.getDimension(i7, 0.0f) : typedArray.getFloat(i7, 0.0f));
                    } else {
                        propertyValuesHolderOfFloat = PropertyValuesHolder.ofFloat(str, dimension);
                    }
                } else {
                    propertyValuesHolderOfFloat = PropertyValuesHolder.ofFloat(str, i9 == 5 ? typedArray.getDimension(i7, 0.0f) : typedArray.getFloat(i7, 0.0f));
                }
                propertyValuesHolderOfInt = propertyValuesHolderOfFloat;
            } else if (z5) {
                int dimension2 = i8 == 5 ? (int) typedArray.getDimension(i6, 0.0f) : d(i8) ? typedArray.getColor(i6, 0) : typedArray.getInt(i6, 0);
                if (z6) {
                    propertyValuesHolderOfInt = PropertyValuesHolder.ofInt(str, dimension2, i9 == 5 ? (int) typedArray.getDimension(i7, 0.0f) : d(i9) ? typedArray.getColor(i7, 0) : typedArray.getInt(i7, 0));
                } else {
                    propertyValuesHolderOfInt = PropertyValuesHolder.ofInt(str, dimension2);
                }
            } else if (z6) {
                propertyValuesHolderOfInt = PropertyValuesHolder.ofInt(str, i9 == 5 ? (int) typedArray.getDimension(i7, 0.0f) : d(i9) ? typedArray.getColor(i7, 0) : typedArray.getInt(i7, 0));
            }
            if (propertyValuesHolderOfInt == null || dVar == null) {
                return propertyValuesHolderOfInt;
            }
            propertyValuesHolderOfInt.setEvaluator(dVar);
            return propertyValuesHolderOfInt;
        }
        String string = typedArray.getString(i6);
        String string2 = typedArray.getString(i7);
        c.a[] aVarArrC = z.c.c(string);
        c.a[] aVarArrC2 = z.c.c(string2);
        if (aVarArrC == null && aVarArrC2 == null) {
            return null;
        }
        if (aVarArrC == null) {
            if (aVarArrC2 != null) {
                return PropertyValuesHolder.ofObject(str, new a(), aVarArrC2);
            }
            return null;
        }
        a aVar = new a();
        if (aVarArrC2 == null) {
            propertyValuesHolderOfObject = PropertyValuesHolder.ofObject(str, aVar, aVarArrC);
        } else {
            if (!z.c.a(aVarArrC, aVarArrC2)) {
                throw new InflateException(" Can't morph from " + string + " to " + string2);
            }
            propertyValuesHolderOfObject = PropertyValuesHolder.ofObject(str, aVar, aVarArrC, aVarArrC2);
        }
        return propertyValuesHolderOfObject;
    }

    public static boolean d(int i5) {
        return i5 >= 28 && i5 <= 31;
    }

    public static ValueAnimator e(Context context, Resources resources, Resources.Theme theme, AttributeSet attributeSet, ObjectAnimator objectAnimator, XmlResourceParser xmlResourceParser) {
        ValueAnimator valueAnimator;
        TypedArray typedArray;
        TypedArray typedArray2;
        ValueAnimator valueAnimator2;
        TypedArray typedArrayF = i.f(resources, theme, attributeSet, u0.a.f5027g);
        TypedArray typedArrayF2 = i.f(resources, theme, attributeSet, u0.a.f5031k);
        ValueAnimator valueAnimator3 = objectAnimator == null ? new ValueAnimator() : objectAnimator;
        long jC = i.c(typedArrayF, xmlResourceParser, "duration", 1, 300);
        int resourceId = 0;
        long jC2 = i.c(typedArrayF, xmlResourceParser, "startOffset", 2, 0);
        int iC = i.c(typedArrayF, xmlResourceParser, "valueType", 7, 4);
        if (i.e(xmlResourceParser, "valueFrom") && i.e(xmlResourceParser, "valueTo")) {
            if (iC == 4) {
                TypedValue typedValuePeekValue = typedArrayF.peekValue(5);
                boolean z5 = typedValuePeekValue != null;
                int i5 = z5 ? typedValuePeekValue.type : 0;
                TypedValue typedValuePeekValue2 = typedArrayF.peekValue(6);
                boolean z6 = typedValuePeekValue2 != null;
                iC = ((z5 && d(i5)) || (z6 && d(z6 ? typedValuePeekValue2.type : 0))) ? 3 : 0;
            }
            PropertyValuesHolder propertyValuesHolderC = c(typedArrayF, iC, 5, 6, GcodePreprocessorUtils.EMPTY);
            if (propertyValuesHolderC != null) {
                valueAnimator3.setValues(propertyValuesHolderC);
            }
        }
        valueAnimator3.setDuration(jC);
        valueAnimator3.setStartDelay(jC2);
        valueAnimator3.setRepeatCount(i.c(typedArrayF, xmlResourceParser, "repeatCount", 3, 0));
        valueAnimator3.setRepeatMode(i.c(typedArrayF, xmlResourceParser, "repeatMode", 4, 1));
        if (typedArrayF2 != null) {
            ObjectAnimator objectAnimator2 = (ObjectAnimator) valueAnimator3;
            String strD = i.d(typedArrayF2, xmlResourceParser, "pathData", 1);
            if (strD != null) {
                String strD2 = i.d(typedArrayF2, xmlResourceParser, "propertyXName", 2);
                String strD3 = i.d(typedArrayF2, xmlResourceParser, "propertyYName", 3);
                if (strD2 == null && strD3 == null) {
                    throw new InflateException(typedArrayF2.getPositionDescription() + " propertyXName or propertyYName is needed for PathData");
                }
                Path pathD = z.c.d(strD);
                PathMeasure pathMeasure = new PathMeasure(pathD, false);
                ArrayList arrayList = new ArrayList();
                arrayList.add(Float.valueOf(0.0f));
                float length = 0.0f;
                do {
                    length += pathMeasure.getLength();
                    arrayList.add(Float.valueOf(length));
                } while (pathMeasure.nextContour());
                PathMeasure pathMeasure2 = new PathMeasure(pathD, false);
                int iMin = Math.min(100, ((int) (length / 0.5f)) + 1);
                float[] fArr = new float[iMin];
                float[] fArr2 = new float[iMin];
                float[] fArr3 = new float[2];
                float f = length / (iMin - 1);
                valueAnimator = valueAnimator3;
                typedArray = typedArrayF;
                int i6 = 0;
                float f5 = 0.0f;
                while (true) {
                    if (resourceId >= iMin) {
                        break;
                    }
                    int i7 = iMin;
                    pathMeasure2.getPosTan(f5 - ((Float) arrayList.get(i6)).floatValue(), fArr3, null);
                    fArr[resourceId] = fArr3[0];
                    fArr2[resourceId] = fArr3[1];
                    f5 += f;
                    int i8 = i6 + 1;
                    if (i8 < arrayList.size() && f5 > ((Float) arrayList.get(i8)).floatValue()) {
                        pathMeasure2.nextContour();
                        i6 = i8;
                    }
                    resourceId++;
                    iMin = i7;
                }
                PropertyValuesHolder propertyValuesHolderOfFloat = strD2 != null ? PropertyValuesHolder.ofFloat(strD2, fArr) : null;
                PropertyValuesHolder propertyValuesHolderOfFloat2 = strD3 != null ? PropertyValuesHolder.ofFloat(strD3, fArr2) : null;
                if (propertyValuesHolderOfFloat == null) {
                    resourceId = 0;
                    objectAnimator2.setValues(propertyValuesHolderOfFloat2);
                } else {
                    resourceId = 0;
                    if (propertyValuesHolderOfFloat2 == null) {
                        objectAnimator2.setValues(propertyValuesHolderOfFloat);
                    } else {
                        objectAnimator2.setValues(propertyValuesHolderOfFloat, propertyValuesHolderOfFloat2);
                    }
                }
            } else {
                valueAnimator = valueAnimator3;
                typedArray = typedArrayF;
                objectAnimator2.setPropertyName(i.d(typedArrayF2, xmlResourceParser, "propertyName", 0));
            }
        } else {
            valueAnimator = valueAnimator3;
            typedArray = typedArrayF;
        }
        if (i.e(xmlResourceParser, "interpolator")) {
            typedArray2 = typedArray;
            resourceId = typedArray2.getResourceId(resourceId, resourceId);
        } else {
            typedArray2 = typedArray;
        }
        if (resourceId > 0) {
            valueAnimator2 = valueAnimator;
            valueAnimator2.setInterpolator(AnimationUtils.loadInterpolator(context, resourceId));
        } else {
            valueAnimator2 = valueAnimator;
        }
        typedArray2.recycle();
        if (typedArrayF2 != null) {
            typedArrayF2.recycle();
        }
        return valueAnimator2;
    }
}
