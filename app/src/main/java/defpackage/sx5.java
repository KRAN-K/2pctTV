package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class sx5 extends jx5 {
    public final transient vx5 T;
    public final transient tx5 U;

    public sx5(vx5 vx5Var, tx5 tx5Var) {
        this.T = vx5Var;
        this.U = tx5Var;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.T.get(obj) != null;
    }

    @Override // defpackage.sw5
    public final int d(Object[] objArr) {
        return this.U.d(objArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return this.U.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.T.W;
    }
}
