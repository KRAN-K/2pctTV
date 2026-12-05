package defpackage;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class ut1 implements Map, Serializable {
    public transient wt1 R;
    public transient wt1 S;
    public transient mt1 T;

    public static ut1 a(Map map) {
        if ((map instanceof ut1) && !(map instanceof SortedMap)) {
            return (ut1) map;
        }
        Set<Map.Entry> setEntrySet = map.entrySet();
        ne1 ne1Var = new ne1(setEntrySet != null ? setEntrySet.size() : 4);
        if (setEntrySet != null) {
            int size = (setEntrySet.size() + ne1Var.S) * 2;
            Object[] objArr = (Object[]) ne1Var.T;
            if (size > objArr.length) {
                ne1Var.T = Arrays.copyOf(objArr, lt1.d(objArr.length, size));
            }
        }
        for (Map.Entry entry : setEntrySet) {
            ne1Var.D(entry.getKey(), entry.getValue());
        }
        return ne1Var.h();
    }

    public abstract fj3 b();

    public abstract gj3 c();

    @Override // java.util.Map
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        return get(obj) != null;
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        return values().contains(obj);
    }

    public abstract mt1 d();

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        return mj5.c(this, obj);
    }

    @Override // java.util.Map
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public final wt1 entrySet() {
        wt1 wt1Var = this.R;
        if (wt1Var != null) {
            return wt1Var;
        }
        fj3 fj3VarB = b();
        this.R = fj3VarB;
        return fj3VarB;
    }

    @Override // java.util.Map
    public abstract Object get(Object obj);

    @Override // java.util.Map
    public final Object getOrDefault(Object obj, Object obj2) {
        Object obj3 = get(obj);
        return obj3 != null ? obj3 : obj2;
    }

    @Override // java.util.Map
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public mt1 values() {
        mt1 mt1Var = this.T;
        if (mt1Var != null) {
            return mt1Var;
        }
        mt1 mt1VarD = d();
        this.T = mt1VarD;
        return mt1VarD;
    }

    @Override // java.util.Map
    public final int hashCode() {
        return s66.d(entrySet());
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.Map
    public final Set keySet() {
        wt1 wt1Var = this.S;
        if (wt1Var != null) {
            return wt1Var;
        }
        gj3 gj3VarC = c();
        this.S = gj3VarC;
        return gj3VarC;
    }

    @Override // java.util.Map
    public final Object put(Object obj, Object obj2) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final Object remove(Object obj) {
        throw new UnsupportedOperationException();
    }

    public final String toString() {
        int size = size();
        cu3.c(size, "size");
        StringBuilder sb = new StringBuilder((int) Math.min(((long) size) * 8, 1073741824L));
        sb.append('{');
        boolean z = true;
        for (Map.Entry entry : entrySet()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append(entry.getKey());
            sb.append('=');
            sb.append(entry.getValue());
            z = false;
        }
        sb.append('}');
        return sb.toString();
    }
}
