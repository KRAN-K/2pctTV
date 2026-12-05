package defpackage;

import java.util.concurrent.atomic.AtomicReferenceArray;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class e80 extends dr3 {
    public final mx e;
    public final /* synthetic */ AtomicReferenceArray f;

    public e80(long j, e80 e80Var, mx mxVar, int i) {
        super(j, e80Var, i);
        this.e = mxVar;
        this.f = new AtomicReferenceArray(ox.b * 2);
    }

    @Override // defpackage.dr3
    public final int g() {
        return ox.b;
    }

    @Override // defpackage.dr3
    public final void h(int i, kk0 kk0Var) {
        mx mxVar;
        int i2 = ox.b;
        boolean z = i >= i2;
        if (z) {
            i -= i2;
        }
        this.f.get(i * 2);
        while (true) {
            Object objL = l(i);
            boolean z2 = objL instanceof x25;
            mxVar = this.e;
            if (z2 || (objL instanceof y25)) {
                if (k(i, objL, z ? ox.j : ox.k)) {
                    n(i, null);
                    m(i, !z);
                    if (z) {
                        xv1.c(mxVar);
                        return;
                    }
                    return;
                }
            } else {
                if (objL == ox.j || objL == ox.k) {
                    break;
                }
                if (objL != ox.g && objL != ox.f) {
                    if (objL == ox.i || objL == ox.d || objL == ox.l) {
                        return;
                    }
                    throw new IllegalStateException(("unexpected state: " + objL).toString());
                }
            }
        }
        n(i, null);
        if (z) {
            xv1.c(mxVar);
        }
    }

    public final boolean k(int i, Object obj, Object obj2) {
        AtomicReferenceArray atomicReferenceArray;
        int i2 = (i * 2) + 1;
        do {
            atomicReferenceArray = this.f;
            if (atomicReferenceArray.compareAndSet(i2, obj, obj2)) {
                return true;
            }
        } while (atomicReferenceArray.get(i2) == obj);
        return false;
    }

    public final Object l(int i) {
        return this.f.get((i * 2) + 1);
    }

    public final void m(int i, boolean z) {
        if (z) {
            mx mxVar = this.e;
            xv1.c(mxVar);
            mxVar.I((this.c * ((long) ox.b)) + ((long) i));
        }
        i();
    }

    public final void n(int i, Object obj) {
        this.f.set(i * 2, obj);
    }

    public final void o(int i, Object obj) {
        this.f.set((i * 2) + 1, obj);
    }
}
