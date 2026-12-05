package defpackage;

import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class sg implements Collection {
    public final /* synthetic */ tg R;

    public sg(tg tgVar) {
        this.R = tgVar;
    }

    @Override // java.util.Collection
    public final boolean add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Collection
    public final boolean addAll(Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Collection
    public final void clear() {
        this.R.clear();
    }

    @Override // java.util.Collection
    public final boolean contains(Object obj) {
        return this.R.i(obj) >= 0;
    }

    @Override // java.util.Collection
    public final boolean containsAll(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Collection
    public final boolean isEmpty() {
        return this.R.isEmpty();
    }

    @Override // java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new pg(this.R, 1);
    }

    @Override // java.util.Collection
    public final boolean remove(Object obj) {
        tg tgVar = this.R;
        int i = tgVar.i(obj);
        if (i < 0) {
            return false;
        }
        tgVar.l(i);
        return true;
    }

    @Override // java.util.Collection
    public final boolean removeAll(Collection collection) {
        tg tgVar = this.R;
        int i = tgVar.T;
        int i2 = 0;
        boolean z = false;
        while (i2 < i) {
            if (collection.contains(tgVar.n(i2))) {
                tgVar.l(i2);
                i2--;
                i--;
                z = true;
            }
            i2++;
        }
        return z;
    }

    @Override // java.util.Collection
    public final boolean retainAll(Collection collection) {
        tg tgVar = this.R;
        int i = tgVar.T;
        int i2 = 0;
        boolean z = false;
        while (i2 < i) {
            if (!collection.contains(tgVar.n(i2))) {
                tgVar.l(i2);
                i2--;
                i--;
                z = true;
            }
            i2++;
        }
        return z;
    }

    @Override // java.util.Collection
    public final int size() {
        return this.R.T;
    }

    @Override // java.util.Collection
    public final Object[] toArray() {
        tg tgVar = this.R;
        int i = tgVar.T;
        Object[] objArr = new Object[i];
        for (int i2 = 0; i2 < i; i2++) {
            objArr[i2] = tgVar.n(i2);
        }
        return objArr;
    }

    @Override // java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return this.R.o(1, objArr);
    }
}
