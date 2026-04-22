package com.kvenjoy.kdraw.virtual.model;

import o2.k;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class PlaneFormatter {
    private final Plane plane;

    /* JADX INFO: renamed from: com.kvenjoy.kdraw.virtual.model.PlaneFormatter$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$kvenjoy$kdraw$virtual$model$Plane;

        static {
            int[] iArr = new int[Plane.values().length];
            $SwitchMap$com$kvenjoy$kdraw$virtual$model$Plane = iArr;
            try {
                iArr[Plane.XY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$kvenjoy$kdraw$virtual$model$Plane[Plane.ZX.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$kvenjoy$kdraw$virtual$model$Plane[Plane.YZ.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public PlaneFormatter(Plane plane) {
        this.plane = plane == null ? Plane.XY : plane;
    }

    public float axis0(k kVar) {
        int i5 = AnonymousClass1.$SwitchMap$com$kvenjoy$kdraw$virtual$model$Plane[this.plane.ordinal()];
        if (i5 == 1) {
            return kVar.f4116x;
        }
        if (i5 == 2) {
            return kVar.f4118z;
        }
        if (i5 == 3) {
            return kVar.f4117y;
        }
        throw new IllegalArgumentException("Plane not supported: " + this.plane);
    }

    public float axis1(k kVar) {
        int i5 = AnonymousClass1.$SwitchMap$com$kvenjoy$kdraw$virtual$model$Plane[this.plane.ordinal()];
        if (i5 == 1) {
            return kVar.f4117y;
        }
        if (i5 == 2) {
            return kVar.f4116x;
        }
        if (i5 == 3) {
            return kVar.f4118z;
        }
        throw new IllegalArgumentException("Plane not supported: " + this.plane);
    }

    public float linear(k kVar) {
        int i5 = AnonymousClass1.$SwitchMap$com$kvenjoy$kdraw$virtual$model$Plane[this.plane.ordinal()];
        if (i5 == 1) {
            return kVar.f4118z;
        }
        if (i5 == 2) {
            return kVar.f4117y;
        }
        if (i5 == 3) {
            return kVar.f4116x;
        }
        throw new IllegalArgumentException("Plane not supported: " + this.plane);
    }

    public void setAxis0(k kVar, float f) {
        int i5 = AnonymousClass1.$SwitchMap$com$kvenjoy$kdraw$virtual$model$Plane[this.plane.ordinal()];
        if (i5 == 1) {
            kVar.f4116x = f;
            return;
        }
        if (i5 == 2) {
            kVar.f4118z = f;
        } else if (i5 == 3) {
            kVar.f4117y = f;
        } else {
            throw new IllegalArgumentException("Plane not supported: " + this.plane);
        }
    }

    public void setAxis1(k kVar, float f) {
        int i5 = AnonymousClass1.$SwitchMap$com$kvenjoy$kdraw$virtual$model$Plane[this.plane.ordinal()];
        if (i5 == 1) {
            kVar.f4117y = f;
            return;
        }
        if (i5 == 2) {
            kVar.f4116x = f;
        } else if (i5 == 3) {
            kVar.f4118z = f;
        } else {
            throw new IllegalArgumentException("Plane not supported: " + this.plane);
        }
    }

    public void setLinear(k kVar, float f) {
        int i5 = AnonymousClass1.$SwitchMap$com$kvenjoy$kdraw$virtual$model$Plane[this.plane.ordinal()];
        if (i5 == 1) {
            kVar.f4118z = f;
            return;
        }
        if (i5 == 2) {
            kVar.f4117y = f;
        } else if (i5 == 3) {
            kVar.f4116x = f;
        } else {
            throw new IllegalArgumentException("Plane not supported: " + this.plane);
        }
    }
}
