package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class gj3 extends wt1 {
    public final transient ut1 U;
    public final transient hj3 V;

    public gj3(ut1 ut1Var, hj3 hj3Var) {
        this.U = ut1Var;
        this.V = hj3Var;
    }

    @Override // defpackage.mt1, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.U.get(obj) != null;
    }

    @Override // defpackage.wt1, defpackage.mt1
    public final st1 d() {
        return this.V;
    }

    @Override // defpackage.mt1
    public final int e(int i, Object[] objArr) {
        return this.V.e(i, objArr);
    }

    @Override // defpackage.mt1
    public final boolean i() {
        return true;
    }

    @Override // defpackage.mt1
    /* JADX INFO: renamed from: j */
    public final uu4 iterator() {
        return this.V.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.U.size();
    }
}
