package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class to0 implements b52, vi2, xi2, ri0 {
    public final /* synthetic */ int R;
    public final /* synthetic */ long S;
    public final /* synthetic */ Object T;

    public /* synthetic */ to0(long j, Object obj, int i) {
        this.T = obj;
        this.R = i;
        this.S = j;
    }

    @Override // defpackage.ri0
    public void accept(Object obj) {
        z34 z34Var = (z34) this.T;
        kl0 kl0Var = (kl0) obj;
        r26.h(z34Var.h);
        byte[] bArrA = hl0.A(kl0Var.a, kl0Var.c);
        jx2 jx2Var = z34Var.c;
        jx2Var.getClass();
        jx2Var.E(bArrA.length, bArrA);
        z34Var.a.b(jx2Var, bArrA.length, 0);
        long j = kl0Var.b;
        long j2 = this.S;
        if (j == -9223372036854775807L) {
            r26.g(z34Var.h.r == Long.MAX_VALUE);
        } else {
            long j3 = z34Var.h.r;
            j2 = j3 == Long.MAX_VALUE ? j2 + j : j + j3;
        }
        z34Var.a.a(j2, this.R, bArrA.length, 0, null);
    }

    @Override // defpackage.vi2
    public void b(l73 l73Var, gg2 gg2Var) {
        yi2 yi2Var = (yi2) this.T;
        l73Var.p(yi2Var.D0(gg2Var, l73Var, this.R), this.S);
    }

    @Override // defpackage.b52
    public void invoke(Object obj) {
        ((v9) obj).h((u9) this.T, this.R, this.S);
    }

    @Override // defpackage.xi2
    public Object m(ih2 ih2Var, gg2 gg2Var, int i) {
        List list = (List) this.T;
        int i2 = this.R;
        return ih2Var.o(gg2Var, list, i2 == -1 ? ih2Var.s.p0() : i2, i2 == -1 ? ih2Var.s.P0() : this.S);
    }

    public /* synthetic */ to0(u9 u9Var, int i, long j, long j2) {
        this.T = u9Var;
        this.R = i;
        this.S = j;
    }

    public /* synthetic */ to0(z34 z34Var, long j, int i) {
        this.T = z34Var;
        this.S = j;
        this.R = i;
    }
}
