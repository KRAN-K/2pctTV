package defpackage;

import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class u1 extends AbstractCollection {
    public final /* synthetic */ int R;
    public final Object S;

    public /* synthetic */ u1(int i, Serializable serializable) {
        this.R = i;
        this.S = serializable;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        switch (this.R) {
            case 0:
                ((g1) this.S).b();
                break;
            case 1:
                ((ud0) this.S).clear();
                break;
            default:
                ((k1) this.S).clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean contains(Object obj) {
        switch (this.R) {
            case 0:
                Iterator it = ((g1) this.S).a().values().iterator();
                while (it.hasNext()) {
                    if (((Collection) it.next()).contains(obj)) {
                        return true;
                    }
                }
                return false;
            case 1:
            default:
                return super.contains(obj);
            case 2:
                return ((k1) this.S).containsValue(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean isEmpty() {
        switch (this.R) {
            case 2:
                return ((k1) this.S).isEmpty();
            default:
                return super.isEmpty();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        switch (this.R) {
            case 0:
                return new h1((g1) this.S);
            case 1:
                ud0 ud0Var = (ud0) this.S;
                Map mapB = ud0Var.b();
                return mapB != null ? mapB.values().iterator() : new sd0(ud0Var, 2);
            default:
                return new p82(((k1) this.S).entrySet().iterator());
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean remove(Object obj) {
        switch (this.R) {
            case 2:
                k1 k1Var = (k1) this.S;
                try {
                    return super.remove(obj);
                } catch (UnsupportedOperationException unused) {
                    for (Map.Entry entry : k1Var.entrySet()) {
                        if (b16.a(obj, entry.getValue())) {
                            k1Var.remove(entry.getKey());
                            return true;
                        }
                    }
                    return false;
                }
            default:
                return super.remove(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean removeAll(Collection collection) {
        switch (this.R) {
            case 2:
                k1 k1Var = (k1) this.S;
                try {
                    collection.getClass();
                    return super.removeAll(collection);
                } catch (UnsupportedOperationException unused) {
                    HashSet hashSet = new HashSet();
                    for (Map.Entry entry : k1Var.entrySet()) {
                        if (collection.contains(entry.getValue())) {
                            hashSet.add(entry.getKey());
                        }
                    }
                    return k1Var.keySet().removeAll(hashSet);
                }
            default:
                return super.removeAll(collection);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean retainAll(Collection collection) {
        switch (this.R) {
            case 2:
                k1 k1Var = (k1) this.S;
                try {
                    collection.getClass();
                    return super.retainAll(collection);
                } catch (UnsupportedOperationException unused) {
                    HashSet hashSet = new HashSet();
                    for (Map.Entry entry : k1Var.entrySet()) {
                        if (collection.contains(entry.getValue())) {
                            hashSet.add(entry.getKey());
                        }
                    }
                    return k1Var.keySet().retainAll(hashSet);
                }
            default:
                return super.retainAll(collection);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        switch (this.R) {
            case 0:
                return ((g1) this.S).V;
            case 1:
                return ((ud0) this.S).size();
            default:
                return ((k1) this.S).T.size();
        }
    }

    public u1(k1 k1Var) {
        this.R = 2;
        this.S = k1Var;
    }
}
