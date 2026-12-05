package defpackage;

import java.util.AbstractMap;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.RandomAccess;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public class k1 extends AbstractMap {
    public transient i1 R;
    public transient u1 S;
    public final transient Map T;
    public final /* synthetic */ g1 U;

    public k1(g1 g1Var, Map map) {
        this.U = g1Var;
        this.T = map;
    }

    public final nt1 a(Map.Entry entry) {
        Object key = entry.getKey();
        List list = (List) ((Collection) entry.getValue());
        boolean z = list instanceof RandomAccess;
        g1 g1Var = this.U;
        return new nt1(key, z ? new o1(g1Var, key, list, null) : new s1(g1Var, key, list, null));
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        g1 g1Var = this.U;
        if (this.T == g1Var.U) {
            g1Var.b();
            return;
        }
        j1 j1Var = new j1(this);
        while (j1Var.hasNext()) {
            j1Var.next();
            j1Var.remove();
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        Map map = this.T;
        map.getClass();
        try {
            return map.containsKey(obj);
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        i1 i1Var = this.R;
        if (i1Var != null) {
            return i1Var;
        }
        i1 i1Var2 = new i1(this);
        this.R = i1Var2;
        return i1Var2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        return this == obj || this.T.equals(obj);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        Object obj2;
        Map map = this.T;
        map.getClass();
        try {
            obj2 = map.get(obj);
        } catch (ClassCastException | NullPointerException unused) {
            obj2 = null;
        }
        Collection collection = (Collection) obj2;
        if (collection == null) {
            return null;
        }
        List list = (List) collection;
        boolean z = list instanceof RandomAccess;
        g1 g1Var = this.U;
        return z ? new o1(g1Var, obj, list, null) : new s1(g1Var, obj, list, null);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        return this.T.hashCode();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set keySet() {
        g1 g1Var = this.U;
        Set set = g1Var.R;
        if (set != null) {
            return set;
        }
        l1 l1VarE = g1Var.e();
        g1Var.R = l1VarE;
        return l1VarE;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        Collection collection = (Collection) this.T.remove(obj);
        if (collection == null) {
            return null;
        }
        g1 g1Var = this.U;
        Collection collectionD = g1Var.d();
        collectionD.addAll(collection);
        g1Var.V -= collection.size();
        collection.clear();
        return collectionD;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.T.size();
    }

    @Override // java.util.AbstractMap
    public final String toString() {
        return this.T.toString();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Collection values() {
        u1 u1Var = this.S;
        if (u1Var != null) {
            return u1Var;
        }
        u1 u1Var2 = new u1(this);
        this.S = u1Var2;
        return u1Var2;
    }
}
