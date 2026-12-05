package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class z72 extends x1 {
    public final /* synthetic */ int R;
    public final y72 S;

    public /* synthetic */ z72(y72 y72Var, int i) {
        this.R = i;
        this.S = y72Var;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean add(Object obj) {
        switch (this.R) {
            case 0:
                xv1.f((Map.Entry) obj, "element");
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean addAll(Collection collection) {
        switch (this.R) {
            case 0:
                xv1.f(collection, "elements");
                throw new UnsupportedOperationException();
            default:
                xv1.f(collection, "elements");
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        switch (this.R) {
            case 0:
                this.S.clear();
                break;
            default:
                this.S.clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        switch (this.R) {
            case 0:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                return this.S.h((Map.Entry) obj);
            default:
                return this.S.containsKey(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean containsAll(Collection collection) {
        switch (this.R) {
            case 0:
                xv1.f(collection, "elements");
                return this.S.f(collection);
            default:
                return super.containsAll(collection);
        }
    }

    @Override // defpackage.x1
    public final int d() {
        switch (this.R) {
            case 0:
                break;
        }
        return this.S.Z;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        switch (this.R) {
            case 0:
                break;
        }
        return this.S.isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        switch (this.R) {
            case 0:
                y72 y72Var = this.S;
                y72Var.getClass();
                return new v72(y72Var, 0);
            default:
                y72 y72Var2 = this.S;
                y72Var2.getClass();
                return new v72(y72Var2, 1);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        switch (this.R) {
            case 0:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                y72 y72Var = this.S;
                y72Var.getClass();
                y72Var.c();
                int iJ = y72Var.j(entry.getKey());
                if (iJ < 0) {
                    return false;
                }
                Object[] objArr = y72Var.S;
                xv1.c(objArr);
                if (!xv1.a(objArr[iJ], entry.getValue())) {
                    return false;
                }
                y72Var.n(iJ);
                return true;
            default:
                y72 y72Var2 = this.S;
                y72Var2.c();
                int iJ2 = y72Var2.j(obj);
                if (iJ2 < 0) {
                    return false;
                }
                y72Var2.n(iJ2);
                return true;
        }
    }

    @Override // java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean removeAll(Collection collection) {
        switch (this.R) {
            case 0:
                xv1.f(collection, "elements");
                this.S.c();
                break;
            default:
                xv1.f(collection, "elements");
                this.S.c();
                break;
        }
        return super.removeAll(collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean retainAll(Collection collection) {
        switch (this.R) {
            case 0:
                xv1.f(collection, "elements");
                this.S.c();
                break;
            default:
                xv1.f(collection, "elements");
                this.S.c();
                break;
        }
        return super.retainAll(collection);
    }
}
