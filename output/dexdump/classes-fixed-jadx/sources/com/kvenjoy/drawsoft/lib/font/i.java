package com.kvenjoy.drawsoft.lib.font;

import com.kvenjoy.drawsoft.lib.font.j;
import com.kvenjoy.kdraw.AndroidMatrix;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class i extends j {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public o2.b f2533i;

    public static class a extends j.c {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final i f2534e;

        public a(j jVar) {
            super(jVar);
            this.f2534e = (i) jVar;
        }

        @Override // com.kvenjoy.drawsoft.lib.font.j.c
        public final void a(float[] fArr) {
            this.f2534e.f2533i.mapPoints(fArr);
            super.a(fArr);
        }
    }

    public i(float[] fArr, byte[] bArr) {
        super(fArr, bArr, fArr.length, bArr.length);
        ((androidx.activity.b) c.matrixCreater).getClass();
        this.f2533i = new AndroidMatrix();
    }

    @Override // com.kvenjoy.drawsoft.lib.font.j
    public final void a(o2.b bVar) {
        this.f2533i.postConcat(bVar);
    }

    @Override // com.kvenjoy.drawsoft.lib.font.j
    /* JADX INFO: renamed from: d */
    public final j clone() {
        i iVar = new i(this.f2537c, this.f2538d);
        iVar.f2533i = this.f2533i.clone();
        return iVar;
    }

    @Override // com.kvenjoy.drawsoft.lib.font.j
    public final j.c j() {
        return new a(this);
    }

    @Override // com.kvenjoy.drawsoft.lib.font.j
    public final void o() {
        super.o();
        this.f2533i.reset();
    }

    @Override // com.kvenjoy.drawsoft.lib.font.j
    public final void p(float f, float f5) {
        this.f2533i.postRotate(f, f5, 0.0f);
    }

    @Override // com.kvenjoy.drawsoft.lib.font.j
    public final void q(float f, float f5) {
        this.f2533i.postScale(f, f5);
    }

    @Override // com.kvenjoy.drawsoft.lib.font.j
    public final void s(float f, float f5) {
        this.f2533i.postTranslate(f, f5);
    }
}
