package defpackage;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class fj3 extends wt1 {
    public final transient ut1 U;
    public final transient Object[] V;
    public final transient int W;
    public final transient int X;

    public fj3(ut1 ut1Var, Object[] objArr, int i, int i2) {
        this.U = ut1Var;
        this.V = objArr;
        this.W = i;
        this.X = i2;
    }

    @Override // defpackage.mt1, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (value != null && value.equals(this.U.get(key))) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.mt1
    public final int e(int i, Object[] objArr) {
        return d().e(i, objArr);
    }

    @Override // defpackage.mt1
    public final boolean i() {
        return true;
    }

    @Override // defpackage.mt1
    /* JADX INFO: renamed from: j */
    public final uu4 iterator() {
        return d().listIterator(0);
    }

    @Override // defpackage.wt1
    public final st1 n() {
        return new ej3(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.X;
    }
}
