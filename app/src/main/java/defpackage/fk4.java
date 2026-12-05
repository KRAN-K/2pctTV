package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class fk4 extends bk4 {
    public final /* synthetic */ int a = 1;
    public ak4 b;

    public /* synthetic */ fk4() {
    }

    @Override // defpackage.bk4, defpackage.zj4
    public void a(ak4 ak4Var) {
        switch (this.a) {
            case 1:
                dl dlVar = (dl) this.b;
                if (!dlVar.u0) {
                    dlVar.I();
                    dlVar.u0 = true;
                }
                break;
        }
    }

    @Override // defpackage.zj4
    public final void c(ak4 ak4Var) {
        switch (this.a) {
            case 0:
                this.b.B();
                ak4Var.z(this);
                break;
            default:
                dl dlVar = (dl) this.b;
                int i = dlVar.t0 - 1;
                dlVar.t0 = i;
                if (i == 0) {
                    dlVar.u0 = false;
                    dlVar.o();
                }
                ak4Var.z(this);
                break;
        }
    }

    public fk4(ak4 ak4Var) {
        this.b = ak4Var;
    }
}
