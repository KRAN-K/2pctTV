package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class qg implements Set {
    public final /* synthetic */ tg R;

    public qg(tg tgVar) {
        this.R = tgVar;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean addAll(Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Set, java.util.Collection
    public final void clear() {
        this.R.clear();
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean contains(Object obj) {
        return this.R.containsKey(obj);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean containsAll(Collection collection) {
        tg tgVar = this.R;
        tgVar.getClass();
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!tgVar.containsKey(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Set)) {
            return false;
        }
        Set set = (Set) obj;
        try {
            return size() == set.size() && containsAll(set);
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final int hashCode() {
        tg tgVar = this.R;
        int iHashCode = 0;
        for (int i = tgVar.T - 1; i >= 0; i--) {
            Object objJ = tgVar.j(i);
            iHashCode += objJ == null ? 0 : objJ.hashCode();
        }
        return iHashCode;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean isEmpty() {
        return this.R.isEmpty();
    }

    @Override // java.util.Set, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new pg(this.R, 0);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean remove(Object obj) {
        tg tgVar = this.R;
        int iF = tgVar.f(obj);
        if (iF < 0) {
            return false;
        }
        tgVar.l(iF);
        return true;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean removeAll(Collection collection) {
        tg tgVar = this.R;
        int i = tgVar.T;
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            tgVar.remove(it.next());
        }
        return i != tgVar.T;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean retainAll(Collection collection) {
        tg tgVar = this.R;
        int i = tgVar.T;
        for (int i2 = i - 1; i2 >= 0; i2--) {
            if (!collection.contains(tgVar.j(i2))) {
                tgVar.l(i2);
            }
        }
        return i != tgVar.T;
    }

    @Override // java.util.Set, java.util.Collection
    public final int size() {
        return this.R.T;
    }

    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray() {
        tg tgVar = this.R;
        int i = tgVar.T;
        Object[] objArr = new Object[i];
        for (int i2 = 0; i2 < i; i2++) {
            objArr[i2] = tgVar.j(i2);
        }
        return objArr;
    }

    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return this.R.o(0, objArr);
    }
}
