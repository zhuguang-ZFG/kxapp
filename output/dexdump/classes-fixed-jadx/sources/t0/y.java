package t0;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Picture;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.kvenjoy.kdraw.R;
import java.util.HashMap;
import t0.h;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public abstract class y extends h {

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final String[] f4931z = {"android:visibility:visibility", "android:visibility:parent"};

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f4932y = 3;

    public static class a extends AnimatorListenerAdapter implements h.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final View f4933a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f4934b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final ViewGroup f4935c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f4937e;
        public boolean f = false;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final boolean f4936d = true;

        public a(View view, int i5) {
            this.f4933a = view;
            this.f4934b = i5;
            this.f4935c = (ViewGroup) view.getParent();
            f(true);
        }

        @Override // t0.h.d
        public final void a() {
        }

        @Override // t0.h.d
        public final void b() {
            f(false);
        }

        @Override // t0.h.d
        public final void c() {
            f(true);
        }

        @Override // t0.h.d
        public final void d() {
        }

        public final void f(boolean z5) {
            ViewGroup viewGroup;
            if (!this.f4936d || this.f4937e == z5 || (viewGroup = this.f4935c) == null) {
                return;
            }
            this.f4937e = z5;
            p.a(viewGroup, z5);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animator) {
            this.f = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
        }

        @Override // t0.h.d
        public final void e(h hVar) {
            if (!this.f) {
                q.f4921a.n0(this.f4933a, this.f4934b);
                ViewGroup viewGroup = this.f4935c;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                }
            }
            f(false);
            hVar.v(this);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            if (!this.f) {
                q.f4921a.n0(this.f4933a, this.f4934b);
                ViewGroup viewGroup = this.f4935c;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                }
            }
            f(false);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
        public final void onAnimationPause(Animator animator) {
            if (this.f) {
                return;
            }
            q.f4921a.n0(this.f4933a, this.f4934b);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
        public final void onAnimationResume(Animator animator) {
            if (this.f) {
                return;
            }
            q.f4921a.n0(this.f4933a, 0);
        }
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f4938a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f4939b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f4940c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f4941d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public ViewGroup f4942e;
        public ViewGroup f;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x006d, code lost:
    
        if (r9 == 0) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0077, code lost:
    
        if (r0.f4942e == null) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0087, code lost:
    
        if (r0.f4940c == 0) goto L39;
     */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x002f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static b I(o oVar, o oVar2) {
        b bVar = new b();
        bVar.f4938a = false;
        bVar.f4939b = false;
        if (oVar != null) {
            HashMap map = oVar.f4917a;
            if (map.containsKey("android:visibility:visibility")) {
                bVar.f4940c = ((Integer) map.get("android:visibility:visibility")).intValue();
                bVar.f4942e = (ViewGroup) map.get("android:visibility:parent");
            } else {
                bVar.f4940c = -1;
                bVar.f4942e = null;
            }
        }
        if (oVar2 != null) {
            HashMap map2 = oVar2.f4917a;
            if (map2.containsKey("android:visibility:visibility")) {
                bVar.f4941d = ((Integer) map2.get("android:visibility:visibility")).intValue();
                bVar.f = (ViewGroup) map2.get("android:visibility:parent");
            } else {
                bVar.f4941d = -1;
                bVar.f = null;
            }
        }
        if (oVar == null || oVar2 == null) {
            if (oVar != null || bVar.f4941d != 0) {
                if (oVar2 == null) {
                }
                return bVar;
            }
            bVar.f4939b = true;
        } else {
            int i5 = bVar.f4940c;
            int i6 = bVar.f4941d;
            if (i5 == i6 && bVar.f4942e == bVar.f) {
                return bVar;
            }
            if (i5 != i6) {
                if (i5 != 0) {
                }
                bVar.f4939b = false;
            } else {
                if (bVar.f != null) {
                }
                bVar.f4939b = false;
            }
        }
        bVar.f4938a = true;
        return bVar;
    }

    public final void H(o oVar) {
        View view = oVar.f4918b;
        int visibility = view.getVisibility();
        HashMap map = oVar.f4917a;
        map.put("android:visibility:visibility", Integer.valueOf(visibility));
        map.put("android:visibility:parent", view.getParent());
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        map.put("android:visibility:screenLocation", iArr);
    }

    @Override // t0.h
    public final void d(o oVar) {
        H(oVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0043, code lost:
    
        if (I(n(r3, false), q(r3, false)).f4938a != false) goto L30;
     */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01ed  */
    @Override // t0.h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Animator k(ViewGroup viewGroup, o oVar, o oVar2) {
        boolean z5;
        View view;
        int i5;
        Object obj;
        o oVar3;
        View view2;
        boolean z6;
        boolean zIsAttachedToWindow;
        int i6;
        ViewGroup viewGroup2;
        Bitmap bitmapCreateBitmap;
        float f;
        float fFloatValue;
        ObjectAnimator objectAnimator;
        h hVar;
        h.d xVar;
        float f5;
        float fFloatValue2;
        Float f6;
        b bVarI = I(oVar, oVar2);
        if (!bVarI.f4938a || (bVarI.f4942e == null && bVarI.f == null)) {
            return null;
        }
        boolean z7 = true;
        if (bVarI.f4939b) {
            if ((this.f4932y & 1) == 1 && oVar2 != null) {
                View view3 = oVar2.f4918b;
                if (oVar == null) {
                    View view4 = (View) view3.getParent();
                }
                d dVar = (d) this;
                float fFloatValue3 = (oVar == null || (f6 = (Float) oVar.f4917a.get("android:fade:transitionAlpha")) == null) ? 0.0f : f6.floatValue();
                return dVar.J(view3, fFloatValue3 != 1.0f ? fFloatValue3 : 0.0f, 1.0f);
            }
            return null;
        }
        int i7 = bVarI.f4941d;
        if ((this.f4932y & 2) == 2 && oVar != null) {
            View view5 = oVar2 != null ? oVar2.f4918b : null;
            View view6 = oVar.f4918b;
            View view7 = (View) view6.getTag(R.id.save_overlay_view);
            if (view7 != null) {
                oVar3 = oVar;
                i5 = i7;
                obj = "android:fade:transitionAlpha";
                view2 = null;
            } else {
                if (view5 == null || view5.getParent() == null) {
                    if (view5 != null) {
                        view7 = view5;
                        view5 = null;
                        z5 = false;
                    }
                    view5 = null;
                    view7 = null;
                    z5 = true;
                } else {
                    if (i7 == 4 || view6 == view5) {
                        view7 = null;
                        z5 = false;
                    }
                    view5 = null;
                    view7 = null;
                    z5 = true;
                }
                if (!z5) {
                    view = view5;
                    i5 = i7;
                    obj = "android:fade:transitionAlpha";
                    oVar3 = oVar;
                    view2 = view;
                    z7 = false;
                } else if (view6.getParent() == null) {
                    view = view5;
                    i5 = i7;
                    view7 = view6;
                    obj = "android:fade:transitionAlpha";
                    oVar3 = oVar;
                    view2 = view;
                    z7 = false;
                } else {
                    if (view6.getParent() instanceof View) {
                        View view8 = (View) view6.getParent();
                        if (I(q(view8, true), n(view8, true)).f4938a) {
                            view = view5;
                            i5 = i7;
                            obj = "android:fade:transitionAlpha";
                            int id = view8.getId();
                            if (view8.getParent() == null && id != -1) {
                                viewGroup.findViewById(id);
                            }
                        } else {
                            boolean z8 = n.f4914a;
                            Matrix matrix = new Matrix();
                            matrix.setTranslate(-view8.getScrollX(), -view8.getScrollY());
                            t tVar = q.f4921a;
                            tVar.u0(view6, matrix);
                            tVar.v0(viewGroup, matrix);
                            RectF rectF = new RectF(0.0f, 0.0f, view6.getWidth(), view6.getHeight());
                            matrix.mapRect(rectF);
                            int iRound = Math.round(rectF.left);
                            int iRound2 = Math.round(rectF.top);
                            int iRound3 = Math.round(rectF.right);
                            int iRound4 = Math.round(rectF.bottom);
                            ImageView imageView = new ImageView(view6.getContext());
                            imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
                            if (n.f4914a) {
                                z6 = !view6.isAttachedToWindow();
                                zIsAttachedToWindow = viewGroup.isAttachedToWindow();
                            } else {
                                z6 = false;
                                zIsAttachedToWindow = false;
                            }
                            boolean z9 = n.f4915b;
                            if (!z9 || !z6) {
                                view = view5;
                                i6 = 0;
                                viewGroup2 = null;
                            } else if (zIsAttachedToWindow) {
                                viewGroup2 = (ViewGroup) view6.getParent();
                                int iIndexOfChild = viewGroup2.indexOfChild(view6);
                                view = view5;
                                viewGroup.getOverlay().add(view6);
                                i6 = iIndexOfChild;
                            } else {
                                view = view5;
                                i5 = i7;
                                obj = "android:fade:transitionAlpha";
                                bitmapCreateBitmap = null;
                                if (bitmapCreateBitmap != null) {
                                    imageView.setImageBitmap(bitmapCreateBitmap);
                                }
                                imageView.measure(View.MeasureSpec.makeMeasureSpec(iRound3 - iRound, 1073741824), View.MeasureSpec.makeMeasureSpec(iRound4 - iRound2, 1073741824));
                                imageView.layout(iRound, iRound2, iRound3, iRound4);
                                view7 = imageView;
                            }
                            i5 = i7;
                            int iRound5 = Math.round(rectF.width());
                            obj = "android:fade:transitionAlpha";
                            int iRound6 = Math.round(rectF.height());
                            if (iRound5 <= 0 || iRound6 <= 0) {
                                bitmapCreateBitmap = null;
                            } else {
                                float fMin = Math.min(1.0f, 1048576.0f / (iRound5 * iRound6));
                                int iRound7 = Math.round(iRound5 * fMin);
                                int iRound8 = Math.round(iRound6 * fMin);
                                matrix.postTranslate(-rectF.left, -rectF.top);
                                matrix.postScale(fMin, fMin);
                                if (n.f4916c) {
                                    Picture picture = new Picture();
                                    Canvas canvasBeginRecording = picture.beginRecording(iRound7, iRound8);
                                    canvasBeginRecording.concat(matrix);
                                    view6.draw(canvasBeginRecording);
                                    picture.endRecording();
                                    bitmapCreateBitmap = Bitmap.createBitmap(picture);
                                } else {
                                    bitmapCreateBitmap = Bitmap.createBitmap(iRound7, iRound8, Bitmap.Config.ARGB_8888);
                                    Canvas canvas = new Canvas(bitmapCreateBitmap);
                                    canvas.concat(matrix);
                                    view6.draw(canvas);
                                }
                            }
                            if (z9 && z6) {
                                viewGroup.getOverlay().remove(view6);
                                viewGroup2.addView(view6, i6);
                            }
                            if (bitmapCreateBitmap != null) {
                            }
                            imageView.measure(View.MeasureSpec.makeMeasureSpec(iRound3 - iRound, 1073741824), View.MeasureSpec.makeMeasureSpec(iRound4 - iRound2, 1073741824));
                            imageView.layout(iRound, iRound2, iRound3, iRound4);
                            view7 = imageView;
                        }
                        oVar3 = oVar;
                        view2 = view;
                        z7 = false;
                    }
                    view = view5;
                    i5 = i7;
                    obj = "android:fade:transitionAlpha";
                    oVar3 = oVar;
                    view2 = view;
                    z7 = false;
                }
            }
            HashMap map = oVar3.f4917a;
            if (view7 != null) {
                if (!z7) {
                    int[] iArr = (int[]) map.get("android:visibility:screenLocation");
                    int i8 = iArr[0];
                    int i9 = iArr[1];
                    int[] iArr2 = new int[2];
                    viewGroup.getLocationOnScreen(iArr2);
                    view7.offsetLeftAndRight((i8 - iArr2[0]) - view7.getLeft());
                    view7.offsetTopAndBottom((i9 - iArr2[1]) - view7.getTop());
                    viewGroup.getOverlay().add(view7);
                }
                y yVar = this;
                d dVar2 = (d) yVar;
                q.f4921a.getClass();
                Float f7 = (Float) map.get(obj);
                if (f7 != null) {
                    fFloatValue2 = f7.floatValue();
                    f5 = 0.0f;
                } else {
                    f5 = 0.0f;
                    fFloatValue2 = 1.0f;
                }
                ObjectAnimator objectAnimatorJ = dVar2.J(view7, fFloatValue2, f5);
                if (z7) {
                    return objectAnimatorJ;
                }
                if (objectAnimatorJ == null) {
                    viewGroup.getOverlay().remove(view7);
                    return objectAnimatorJ;
                }
                view6.setTag(R.id.save_overlay_view, view7);
                xVar = new x(yVar, viewGroup, view7, view6);
                hVar = yVar;
                objectAnimator = objectAnimatorJ;
            } else {
                y yVar2 = this;
                Object obj2 = obj;
                if (view2 != null) {
                    int visibility = view2.getVisibility();
                    t tVar2 = q.f4921a;
                    tVar2.n0(view2, 0);
                    d dVar3 = (d) yVar2;
                    tVar2.getClass();
                    Float f8 = (Float) map.get(obj2);
                    if (f8 != null) {
                        fFloatValue = f8.floatValue();
                        f = 0.0f;
                    } else {
                        f = 0.0f;
                        fFloatValue = 1.0f;
                    }
                    ObjectAnimator objectAnimatorJ2 = dVar3.J(view2, fFloatValue, f);
                    if (objectAnimatorJ2 == null) {
                        tVar2.n0(view2, visibility);
                        return objectAnimatorJ2;
                    }
                    a aVar = new a(view2, i5);
                    objectAnimatorJ2.addListener(aVar);
                    objectAnimatorJ2.addPauseListener(aVar);
                    xVar = aVar;
                    hVar = yVar2;
                    objectAnimator = objectAnimatorJ2;
                }
            }
            hVar.a(xVar);
            return objectAnimator;
        }
        return null;
    }

    @Override // t0.h
    public final String[] p() {
        return f4931z;
    }

    @Override // t0.h
    public final boolean r(o oVar, o oVar2) {
        if (oVar == null && oVar2 == null) {
            return false;
        }
        if (oVar != null && oVar2 != null && oVar2.f4917a.containsKey("android:visibility:visibility") != oVar.f4917a.containsKey("android:visibility:visibility")) {
            return false;
        }
        b bVarI = I(oVar, oVar2);
        if (bVarI.f4938a) {
            return bVarI.f4940c == 0 || bVarI.f4941d == 0;
        }
        return false;
    }
}
