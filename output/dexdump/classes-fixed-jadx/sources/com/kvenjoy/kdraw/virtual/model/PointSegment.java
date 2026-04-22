package com.kvenjoy.kdraw.virtual.model;

import o2.k;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class PointSegment {
    private ArcProperties arcProperties;
    private boolean isArc;
    private boolean isFastTraverse;
    private boolean isMetric;
    private boolean isZMovement;
    private int lineNumber;
    private k point;
    private float speed;
    private int toolhead;

    /* JADX INFO: renamed from: com.kvenjoy.kdraw.virtual.model.PointSegment$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
    }

    public static class ArcProperties {
        public k center;
        public boolean isClockwise;
        public Plane plane;
        public float radius;

        private ArcProperties() {
            this.radius = 0.0f;
            this.center = null;
            this.plane = null;
        }

        public /* synthetic */ ArcProperties(AnonymousClass1 anonymousClass1) {
            this();
        }
    }

    public PointSegment() {
        this.toolhead = 0;
        this.isMetric = true;
        this.isZMovement = false;
        this.isArc = false;
        this.isFastTraverse = false;
        this.arcProperties = null;
        this.lineNumber = -1;
        this.point = new k();
    }

    public PointSegment(PointSegment pointSegment) {
        this(pointSegment.point(), pointSegment.getLineNumber());
        setToolHead(pointSegment.toolhead);
        setSpeed(pointSegment.speed);
        setIsMetric(pointSegment.isMetric);
        setIsZMovement(pointSegment.isZMovement);
        setIsFastTraverse(pointSegment.isFastTraverse);
        if (pointSegment.isArc) {
            setArcCenter(pointSegment.center());
            setRadius(pointSegment.getRadius());
            setIsClockwise(pointSegment.isClockwise());
        }
    }

    public PointSegment(k kVar, int i5) {
        this();
        this.point = new k(kVar);
        this.lineNumber = i5;
    }

    public PointSegment(k kVar, int i5, k kVar2, float f, boolean z5, Plane plane) {
        this(kVar, i5);
        this.isArc = true;
        ArcProperties arcProperties = new ArcProperties(null);
        this.arcProperties = arcProperties;
        arcProperties.center = new k(kVar2);
        ArcProperties arcProperties2 = this.arcProperties;
        arcProperties2.radius = f;
        arcProperties2.isClockwise = z5;
        arcProperties2.plane = plane;
    }

    public k center() {
        k kVar;
        ArcProperties arcProperties = this.arcProperties;
        if (arcProperties == null || (kVar = arcProperties.center) == null) {
            return null;
        }
        return kVar;
    }

    public float[] centerPoints() {
        k kVar;
        ArcProperties arcProperties = this.arcProperties;
        if (arcProperties == null || (kVar = arcProperties.center) == null) {
            return null;
        }
        return new float[]{kVar.f4116x, kVar.f4117y, kVar.f4118z};
    }

    public void convertToMetric() {
        ArcProperties arcProperties;
        if (this.isMetric) {
            return;
        }
        this.isMetric = true;
        this.point.scl(25.4f);
        if (!this.isArc || (arcProperties = this.arcProperties) == null) {
            return;
        }
        arcProperties.center.scl(25.4f);
        ArcProperties arcProperties2 = this.arcProperties;
        arcProperties2.radius = (float) (((double) arcProperties2.radius) * 25.4d);
    }

    public int getLineNumber() {
        return this.lineNumber;
    }

    public Plane getPlaneState() {
        return this.arcProperties.plane;
    }

    public float getRadius() {
        ArcProperties arcProperties = this.arcProperties;
        if (arcProperties == null || arcProperties.center == null) {
            return 0.0f;
        }
        return arcProperties.radius;
    }

    public float getSpeed() {
        return this.speed;
    }

    public int getToolhead() {
        return this.toolhead;
    }

    public boolean isArc() {
        return this.isArc;
    }

    public boolean isClockwise() {
        ArcProperties arcProperties = this.arcProperties;
        if (arcProperties == null || arcProperties.center == null) {
            return false;
        }
        return arcProperties.isClockwise;
    }

    public boolean isFastTraverse() {
        return this.isFastTraverse;
    }

    public boolean isMetric() {
        return this.isMetric;
    }

    public boolean isZMovement() {
        return this.isZMovement;
    }

    public k point() {
        return this.point;
    }

    public float[] points() {
        k kVar = this.point;
        return new float[]{kVar.f4116x, kVar.f4117y, kVar.f4118z};
    }

    public void setArcCenter(k kVar) {
        if (this.arcProperties == null) {
            this.arcProperties = new ArcProperties(null);
        }
        this.arcProperties.center = new k(kVar);
        setIsArc(true);
    }

    public void setIsArc(boolean z5) {
        this.isArc = z5;
    }

    public void setIsClockwise(boolean z5) {
        if (this.arcProperties == null) {
            this.arcProperties = new ArcProperties(null);
        }
        this.arcProperties.isClockwise = z5;
    }

    public void setIsFastTraverse(boolean z5) {
        this.isFastTraverse = z5;
    }

    public void setIsMetric(boolean z5) {
        this.isMetric = z5;
    }

    public void setIsZMovement(boolean z5) {
        this.isZMovement = z5;
    }

    public void setLineNumber(int i5) {
        this.lineNumber = i5;
    }

    public void setPlaneState(Plane plane) {
        this.arcProperties.plane = plane;
    }

    public void setPoint(k kVar) {
        this.point = new k(kVar);
    }

    public void setRadius(float f) {
        if (this.arcProperties == null) {
            this.arcProperties = new ArcProperties(null);
        }
        this.arcProperties.radius = f;
    }

    public void setSpeed(float f) {
        this.speed = f;
    }

    public void setToolHead(int i5) {
        this.toolhead = i5;
    }
}
