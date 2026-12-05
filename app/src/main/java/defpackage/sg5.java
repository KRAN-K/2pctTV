package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class sg5 extends wg5 {
    public final transient int T;
    public final transient int U;
    public final /* synthetic */ wg5 V;

    public sg5(wg5 wg5Var, int i, int i2) {
        this.V = wg5Var;
        this.T = i;
        this.U = i2;
    }

    @Override // defpackage.kg5
    public final int e() {
        return this.V.f() + this.T + this.U;
    }

    @Override // defpackage.kg5
    public final int f() {
        return this.V.f() + this.T;
    }

    @Override // java.util.List
    public final Object get(int i) {
        rh5.c(i, this.U);
        return this.V.get(i + this.T);
    }

    @Override // defpackage.kg5
    public final boolean h() {
        return true;
    }

    @Override // defpackage.kg5
    public final Object[] i() {
        return this.V.i();
    }

    @Override // defpackage.wg5, java.util.List
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public final wg5 subList(int i, int i2) {
        rh5.e(i, i2, this.U);
        int i3 = this.T;
        return this.V.subList(i + i3, i2 + i3);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.U;
    }
}
