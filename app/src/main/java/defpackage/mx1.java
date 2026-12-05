package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class mx1 extends gi {
    public final ix1 b;
    public tq2 c;
    public final /* synthetic */ nx1 d;
    public final /* synthetic */ yt1 e;

    public mx1(ix1 ix1Var, nx1 nx1Var, yt1 yt1Var) {
        this.d = nx1Var;
        this.e = yt1Var;
        this.b = ix1Var;
    }

    @Override // defpackage.gi
    public final void b(Object obj, Object obj2) {
        n62 n62Var = (n62) obj;
        boolean z = obj2 == null;
        ix1 ix1Var = this.b;
        yt1 yt1Var = z ? ix1Var : this.c;
        if (yt1Var != null) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = n62.R;
            while (!atomicReferenceFieldUpdater.compareAndSet(n62Var, this, yt1Var)) {
                if (atomicReferenceFieldUpdater.get(n62Var) != this) {
                    return;
                }
            }
            if (z) {
                tq2 tq2Var = this.c;
                xv1.c(tq2Var);
                ix1Var.g(tq2Var);
            }
        }
    }

    @Override // defpackage.gi
    public final y11 c(Object obj) {
        if (this.d.I() == this.e) {
            return null;
        }
        return pi5.a;
    }
}
