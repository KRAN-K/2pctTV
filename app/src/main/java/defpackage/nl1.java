package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class nl1 extends es {
    public final List U;
    public final long V;

    public nl1(long j, List list) {
        super(0L, list.size() - 1);
        this.V = j;
        this.U = list;
    }

    @Override // defpackage.na2
    public final long b() {
        a();
        return this.V + ((bm1) this.U.get((int) this.T)).V;
    }

    @Override // defpackage.na2
    public final long g() {
        a();
        bm1 bm1Var = (bm1) this.U.get((int) this.T);
        return this.V + bm1Var.V + bm1Var.T;
    }
}
