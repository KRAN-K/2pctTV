package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class uy4 {
    public final m35 a;
    public final oy4 b;
    public final ny4 c = new ny4();
    public final di d = new di();
    public final di e = new di();
    public final ka0 f;
    public bz4 g;
    public bz4 h;
    public long i;
    public long j;

    public uy4(m35 m35Var, oy4 oy4Var) {
        this.a = m35Var;
        this.b = oy4Var;
        ka0 ka0Var = new ka0();
        int iHighestOneBit = Integer.bitCount(16) != 1 ? Integer.highestOneBit(15) << 1 : 16;
        ka0Var.a = 0;
        ka0Var.b = 0;
        ka0Var.d = new long[iHighestOneBit];
        ka0Var.c = iHighestOneBit - 1;
        this.f = ka0Var;
        this.h = bz4.e;
        this.j = -9223372036854775807L;
    }

    public final void a() {
        ka0 ka0Var = this.f;
        ka0Var.a = 0;
        ka0Var.b = 0;
        this.j = -9223372036854775807L;
        di diVar = this.e;
        if (diVar.h() > 0) {
            r26.c(diVar.h() > 0);
            while (diVar.h() > 1) {
                diVar.e();
            }
            Object objE = diVar.e();
            objE.getClass();
            diVar.a((Long) objE, 0L);
        }
        bz4 bz4Var = this.g;
        di diVar2 = this.d;
        if (bz4Var != null) {
            diVar2.b();
            return;
        }
        if (diVar2.h() > 0) {
            r26.c(diVar2.h() > 0);
            while (diVar2.h() > 1) {
                diVar2.e();
            }
            Object objE2 = diVar2.e();
            objE2.getClass();
            this.g = (bz4) objE2;
        }
    }
}
