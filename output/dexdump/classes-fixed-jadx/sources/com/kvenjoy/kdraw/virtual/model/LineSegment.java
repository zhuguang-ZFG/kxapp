package com.kvenjoy.kdraw.virtual.model;

import o2.k;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class LineSegment {
    private final k first;
    private final int lineNumber;
    private final k second;
    private float speed;
    private int toolhead = 0;
    private boolean isZMovement = false;
    private boolean isArc = false;
    private boolean isFastTraverse = false;

    public LineSegment(k kVar, k kVar2, int i5) {
        this.first = new k(kVar);
        this.second = new k(kVar2);
        this.lineNumber = i5;
    }

    public k getEnd() {
        return this.second;
    }

    public int getLineNumber() {
        return this.lineNumber;
    }

    public k[] getPointArray() {
        return new k[]{this.first, this.second};
    }

    public float[] getPoints() {
        k kVar = this.first;
        k kVar2 = this.second;
        return new float[]{kVar.f4116x, kVar.f4117y, kVar.f4118z, kVar2.f4116x, kVar2.f4117y, kVar2.f4118z};
    }

    public float getSpeed() {
        return this.speed;
    }

    public k getStart() {
        return this.first;
    }

    public int getToolhead() {
        return this.toolhead;
    }

    public boolean isArc() {
        return this.isArc;
    }

    public boolean isFastTraverse() {
        return this.isFastTraverse;
    }

    public boolean isZMovement() {
        return this.isZMovement;
    }

    public void setIsArc(boolean z5) {
        this.isArc = z5;
    }

    public void setIsFastTraverse(boolean z5) {
        this.isFastTraverse = z5;
    }

    public void setIsZMovement(boolean z5) {
        this.isZMovement = z5;
    }

    public void setSpeed(float f) {
        this.speed = f;
    }

    public void setToolHead(int i5) {
        this.toolhead = i5;
    }
}
