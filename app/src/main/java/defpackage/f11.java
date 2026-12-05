package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.function.Predicate;
import java.util.function.UnaryOperator;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class f11 extends ArrayList {
    @Override // java.util.ArrayList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        h();
        super.clear();
    }

    @Override // java.util.ArrayList
    public final Object clone() {
        f11 f11Var = new f11(size());
        int size = size();
        int i = 0;
        while (i < size) {
            Object obj = get(i);
            i++;
            f11Var.add(((c11) obj).o());
        }
        return f11Var;
    }

    public final String e(String str) {
        int size = size();
        int i = 0;
        while (i < size) {
            Object obj = get(i);
            i++;
            c11 c11Var = (c11) obj;
            if (c11Var.u(str)) {
                return c11Var.h(str);
            }
        }
        return "";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final c11 g() {
        if (isEmpty()) {
            return null;
        }
        return (c11) get(size() - 1);
    }

    public final void h() {
        int size = size();
        int i = 0;
        while (i < size) {
            Object obj = get(i);
            i++;
            ((c11) obj).H();
        }
    }

    public final f11 i(String str) {
        qw4.f(str);
        e51 e51VarK = pe3.k(str);
        f11 f11Var = new f11();
        HashSet hashSet = new HashSet();
        int size = size();
        int i = 0;
        while (i < size) {
            Object obj = get(i);
            i++;
            c11 c11Var = (c11) obj;
            qw4.h(e51VarK);
            qw4.h(c11Var);
            w66.c(e51VarK, c11Var).filter(new m73(1, hashSet)).forEach(new nr3(f11Var, 0));
        }
        return f11Var;
    }

    public final c11 j() {
        c11 c11Var;
        qw4.f("a");
        e51 e51VarK = pe3.k("a");
        int size = size();
        int i = 0;
        do {
            c11Var = null;
            if (i >= size) {
                break;
            }
            Object obj = get(i);
            i++;
            c11Var = (c11) w66.c(e51VarK, (c11) obj).findFirst().orElse(null);
        } while (c11Var == null);
        return c11Var;
    }

    public final String l() {
        return (String) stream().map(new z01(4)).collect(a24.h(" "));
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final Object remove(int i) {
        c11 c11Var = (c11) super.remove(i);
        c11Var.H();
        return c11Var;
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection collection) {
        Iterator it = collection.iterator();
        boolean zRemove = false;
        while (it.hasNext()) {
            zRemove |= remove(it.next());
        }
        return zRemove;
    }

    @Override // java.util.ArrayList, java.util.Collection
    public final boolean removeIf(Predicate predicate) {
        Iterator<E> it = iterator();
        boolean z = false;
        while (it.hasNext()) {
            if (predicate.test((c11) it.next())) {
                it.remove();
                z = true;
            }
        }
        return z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.ArrayList, java.util.List
    public final void replaceAll(UnaryOperator unaryOperator) {
        for (int i = 0; i < size(); i++) {
            c11 c11Var = (c11) unaryOperator.apply((c11) get(i));
            qw4.h(c11Var);
            ((c11) super.set(i, c11Var)).J(c11Var);
        }
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(Collection collection) {
        Iterator<E> it = iterator();
        boolean z = false;
        while (it.hasNext()) {
            if (!collection.contains((c11) it.next())) {
                it.remove();
                z = true;
            }
        }
        return z;
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        c11 c11Var = (c11) obj;
        qw4.h(c11Var);
        c11 c11Var2 = (c11) super.set(i, c11Var);
        c11Var2.J(c11Var);
        return c11Var2;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        return (String) stream().map(new z01(5)).collect(a24.h("\n"));
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        int iIndexOf = indexOf(obj);
        if (iIndexOf == -1) {
            return false;
        }
        ((c11) super.remove(iIndexOf)).H();
        return true;
    }
}
