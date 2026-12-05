package defpackage;

import java.util.AbstractCollection;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public class s1 extends AbstractCollection implements List {
    public final Object R;
    public Collection S;
    public final s1 T;
    public final Collection U;
    public final /* synthetic */ g1 V;
    public final /* synthetic */ g1 W;

    public s1(g1 g1Var, Object obj, List list, s1 s1Var) {
        this.W = g1Var;
        this.V = g1Var;
        this.R = obj;
        this.S = list;
        this.T = s1Var;
        this.U = s1Var == null ? null : s1Var.S;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        e();
        boolean zIsEmpty = this.S.isEmpty();
        boolean zAdd = this.S.add(obj);
        if (zAdd) {
            this.V.V++;
            if (zIsEmpty) {
                d();
            }
        }
        return zAdd;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        int size = size();
        boolean zAddAll = this.S.addAll(collection);
        if (zAddAll) {
            this.V.V += this.S.size() - size;
            if (size == 0) {
                d();
            }
        }
        return zAddAll;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        int size = size();
        if (size == 0) {
            return;
        }
        this.S.clear();
        this.V.V -= size;
        f();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        e();
        return this.S.contains(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean containsAll(Collection collection) {
        e();
        return this.S.containsAll(collection);
    }

    public final void d() {
        s1 s1Var = this.T;
        if (s1Var != null) {
            s1Var.d();
        } else {
            this.V.U.put(this.R, this.S);
        }
    }

    public final void e() {
        Collection collection;
        s1 s1Var = this.T;
        if (s1Var != null) {
            s1Var.e();
            if (s1Var.S != this.U) {
                throw new ConcurrentModificationException();
            }
        } else {
            if (!this.S.isEmpty() || (collection = (Collection) this.V.U.get(this.R)) == null) {
                return;
            }
            this.S = collection;
        }
    }

    @Override // java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        e();
        return this.S.equals(obj);
    }

    public final void f() {
        s1 s1Var = this.T;
        if (s1Var != null) {
            s1Var.f();
        } else if (this.S.isEmpty()) {
            this.V.U.remove(this.R);
        }
    }

    @Override // java.util.List
    public final Object get(int i) {
        e();
        return ((List) this.S).get(i);
    }

    @Override // java.util.Collection, java.util.List
    public final int hashCode() {
        e();
        return this.S.hashCode();
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        e();
        return ((List) this.S).indexOf(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        e();
        return new j1(this);
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        e();
        return ((List) this.S).lastIndexOf(obj);
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        e();
        return new r1(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        e();
        boolean zRemove = this.S.remove(obj);
        if (zRemove) {
            this.V.V--;
            f();
        }
        return zRemove;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        int size = size();
        boolean zRemoveAll = this.S.removeAll(collection);
        if (zRemoveAll) {
            this.V.V += this.S.size() - size;
            f();
        }
        return zRemoveAll;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(Collection collection) {
        collection.getClass();
        int size = size();
        boolean zRetainAll = this.S.retainAll(collection);
        if (zRetainAll) {
            this.V.V += this.S.size() - size;
            f();
        }
        return zRetainAll;
    }

    @Override // java.util.List
    public final Object set(int i, Object obj) {
        e();
        return ((List) this.S).set(i, obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        e();
        return this.S.size();
    }

    @Override // java.util.List
    public final List subList(int i, int i2) {
        e();
        List listSubList = ((List) this.S).subList(i, i2);
        s1 s1Var = this.T;
        if (s1Var == null) {
            s1Var = this;
        }
        boolean z = listSubList instanceof RandomAccess;
        g1 g1Var = this.W;
        Object obj = this.R;
        return z ? new o1(g1Var, obj, listSubList, s1Var) : new s1(g1Var, obj, listSubList, s1Var);
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        e();
        return this.S.toString();
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i) {
        e();
        return new r1(this, i);
    }

    @Override // java.util.List
    public final Object remove(int i) {
        e();
        Object objRemove = ((List) this.S).remove(i);
        this.W.V--;
        f();
        return objRemove;
    }

    @Override // java.util.List
    public final void add(int i, Object obj) {
        e();
        boolean zIsEmpty = this.S.isEmpty();
        ((List) this.S).add(i, obj);
        this.W.V++;
        if (zIsEmpty) {
            d();
        }
    }

    @Override // java.util.List
    public final boolean addAll(int i, Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        int size = size();
        boolean zAddAll = ((List) this.S).addAll(i, collection);
        if (zAddAll) {
            this.W.V += this.S.size() - size;
            if (size == 0) {
                d();
            }
        }
        return zAddAll;
    }
}
