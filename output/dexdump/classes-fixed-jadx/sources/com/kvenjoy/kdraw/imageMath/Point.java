package com.kvenjoy.kdraw.imageMath;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class Point {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public float f2703x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public float f2704y;

    public Point() {
        this(0.0f, 0.0f);
    }

    public Point(float f, float f5) {
        this.f2703x = f;
        this.f2704y = f5;
    }

    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
    public Point m6clone() {
        return new Point(this.f2703x, this.f2704y);
    }

    public float getX() {
        return this.f2703x;
    }

    public float getY() {
        return this.f2704y;
    }

    public int intX() {
        return (int) this.f2703x;
    }

    public int intY() {
        return (int) this.f2704y;
    }

    public void set(float f, float f5) {
        this.f2703x = f;
        this.f2704y = f5;
    }
}
