package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class uj2 implements it2 {
    public final k52 R;
    public final l7 S;
    public int T = -1;

    public uj2(k52 k52Var, l7 l7Var) {
        this.R = k52Var;
        this.S = l7Var;
    }

    public final void a() {
        this.R.d(this);
    }

    @Override // defpackage.it2
    public final void l(Object obj) {
        int i = this.T;
        int i2 = this.R.g;
        if (i != i2) {
            this.T = i2;
            this.S.l(obj);
        }
    }
}
