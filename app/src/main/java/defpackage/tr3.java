package defpackage;

import java.util.concurrent.atomic.AtomicReferenceArray;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class tr3 extends dr3 {
    public final /* synthetic */ AtomicReferenceArray e;

    public tr3(long j, tr3 tr3Var, int i) {
        super(j, tr3Var, i);
        this.e = new AtomicReferenceArray(sr3.f);
    }

    @Override // defpackage.dr3
    public final int g() {
        return sr3.f;
    }

    @Override // defpackage.dr3
    public final void h(int i, kk0 kk0Var) {
        this.e.set(i, sr3.e);
        i();
    }

    public final String toString() {
        return "SemaphoreSegment[id=" + this.c + ", hashCode=" + hashCode() + ']';
    }
}
