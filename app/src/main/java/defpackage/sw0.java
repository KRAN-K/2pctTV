package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class sw0 implements jb1 {
    public final vz a;

    public sw0(vz vzVar) {
        this.a = vzVar;
    }

    @Override // defpackage.jb1
    public final Object collect(lb1 lb1Var, qj0 qj0Var) {
        yh3 yh3Var = new yh3();
        yh3Var.R = kj5.a;
        Object objCollect = this.a.collect(new rw0(this, yh3Var, lb1Var), qj0Var);
        return objCollect == tk0.R ? objCollect : pu4.a;
    }
}
