package defpackage;

import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class xt3 extends x1 implements Serializable {
    public static final xt3 S;
    public final y72 R;

    static {
        y72 y72Var = y72.e0;
        S = new xt3(y72.e0);
    }

    public xt3(y72 y72Var) {
        xv1.f(y72Var, "backing");
        this.R = y72Var;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean add(Object obj) {
        return this.R.a(obj) >= 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean addAll(Collection collection) {
        xv1.f(collection, "elements");
        this.R.c();
        return super.addAll(collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        this.R.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.R.containsKey(obj);
    }

    @Override // defpackage.x1
    public final int d() {
        return this.R.Z;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        return this.R.isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        y72 y72Var = this.R;
        y72Var.getClass();
        return new v72(y72Var, 1);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        y72 y72Var = this.R;
        y72Var.c();
        int iJ = y72Var.j(obj);
        if (iJ < 0) {
            return false;
        }
        y72Var.n(iJ);
        return true;
    }

    @Override // java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean removeAll(Collection collection) {
        xv1.f(collection, "elements");
        this.R.c();
        return super.removeAll(collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean retainAll(Collection collection) {
        xv1.f(collection, "elements");
        this.R.c();
        return super.retainAll(collection);
    }

    public xt3() {
        this(new y72());
    }
}
