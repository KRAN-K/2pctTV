package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class jw3 extends wt1 {
    public final transient Object U;

    public jw3(Object obj) {
        obj.getClass();
        this.U = obj;
    }

    @Override // defpackage.mt1, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.U.equals(obj);
    }

    @Override // defpackage.wt1, defpackage.mt1
    public final st1 d() {
        return st1.q(this.U);
    }

    @Override // defpackage.mt1
    public final int e(int i, Object[] objArr) {
        objArr[i] = this.U;
        return i + 1;
    }

    @Override // defpackage.wt1, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.U.hashCode();
    }

    @Override // defpackage.mt1
    public final boolean i() {
        return false;
    }

    @Override // defpackage.mt1
    /* JADX INFO: renamed from: j */
    public final uu4 iterator() {
        ow1 ow1Var = new ow1(0);
        ow1Var.S = this.U;
        return ow1Var;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return 1;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        return "[" + this.U.toString() + ']';
    }
}
