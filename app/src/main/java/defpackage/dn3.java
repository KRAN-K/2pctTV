package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class dn3 extends b1 {
    public int T;
    public int U;
    public final /* synthetic */ en3 V;

    public dn3(en3 en3Var) {
        this.V = en3Var;
        this.T = en3Var.U;
        this.U = en3Var.T;
    }

    @Override // defpackage.b1
    public final void a() {
        int i = this.T;
        if (i == 0) {
            this.R = 2;
            return;
        }
        en3 en3Var = this.V;
        Object[] objArr = en3Var.R;
        int i2 = this.U;
        this.S = objArr[i2];
        this.R = 1;
        this.U = (i2 + 1) % en3Var.S;
        this.T = i - 1;
    }
}
