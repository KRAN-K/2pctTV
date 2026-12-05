package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class is5 extends kr5 {
    public final transient ci5 W;
    public final transient js5 X;

    public is5(ci5 ci5Var, js5 js5Var) {
        super(1);
        this.W = ci5Var;
        this.X = js5Var;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.W.get(obj) != null;
    }

    @Override // defpackage.ja5
    public final int d(Object[] objArr) {
        return this.X.d(objArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return this.X.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.W.U;
    }
}
