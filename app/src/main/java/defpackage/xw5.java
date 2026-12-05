package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class xw5 extends yw5 {
    public final transient int T;
    public final transient int U;
    public final /* synthetic */ yw5 V;

    public xw5(yw5 yw5Var, int i, int i2) {
        this.V = yw5Var;
        this.T = i;
        this.U = i2;
    }

    @Override // defpackage.sw5
    public final int e() {
        return this.V.f() + this.T + this.U;
    }

    @Override // defpackage.sw5
    public final int f() {
        return this.V.f() + this.T;
    }

    @Override // defpackage.sw5
    public final Object[] g() {
        return this.V.g();
    }

    @Override // java.util.List
    public final Object get(int i) {
        lj5.e(i, this.U);
        return this.V.get(i + this.T);
    }

    @Override // defpackage.yw5, java.util.List
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public final yw5 subList(int i, int i2) {
        lj5.g(i, i2, this.U);
        int i3 = this.T;
        return this.V.subList(i + i3, i2 + i3);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.U;
    }
}
