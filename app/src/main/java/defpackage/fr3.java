package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class fr3 extends er3 {
    public final List j;

    public fr3(sf3 sf3Var, long j, long j2, long j3, long j4, List list, long j5, List list2, long j6, long j7) {
        super(sf3Var, j, j2, j3, j4, list, j5, j6, j7);
        this.j = list2;
    }

    @Override // defpackage.er3
    public final long d(long j) {
        return this.j.size();
    }

    @Override // defpackage.er3
    public final sf3 h(zj3 zj3Var, long j) {
        return (sf3) this.j.get((int) (j - this.d));
    }

    @Override // defpackage.er3
    public final boolean i() {
        return true;
    }
}
