package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class xh5 extends fh5 {
    public final transient ci5 T;
    public final transient ai5 U;

    public xh5(ci5 ci5Var, ai5 ai5Var) {
        this.T = ci5Var;
        this.U = ai5Var;
    }

    @Override // defpackage.kg5, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.T.get(obj) != null;
    }

    @Override // defpackage.kg5
    public final int d(Object[] objArr) {
        return this.U.d(objArr);
    }

    @Override // defpackage.fh5, defpackage.kg5
    public final wg5 g() {
        return this.U;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return this.U.listIterator(0);
    }

    @Override // defpackage.fh5
    public final uu4 j() {
        return this.U.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.T.U;
    }
}
