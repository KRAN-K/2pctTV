package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class fk3 extends hk3 {
    public final /* synthetic */ int a = 1;
    public final tj2 b;
    public final Object c;

    public fk3(tj2 tj2Var, uy uyVar) {
        this.b = tj2Var;
        this.c = uyVar;
    }

    @Override // defpackage.hk3
    public final long a() {
        switch (this.a) {
            case 0:
                return ((uy) this.c).c();
            default:
                return ((hk3) this.c).a();
        }
    }

    @Override // defpackage.hk3
    public final tj2 b() {
        switch (this.a) {
            case 0:
                break;
        }
        return this.b;
    }

    @Override // defpackage.hk3
    public final void c(qx qxVar) {
        switch (this.a) {
            case 0:
                qxVar.y((uy) this.c);
                break;
            default:
                ((hk3) this.c).c(qxVar);
                break;
        }
    }

    public fk3(hk3 hk3Var, tj2 tj2Var) {
        this.c = hk3Var;
        this.b = tj2Var;
    }
}
