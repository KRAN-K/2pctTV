package defpackage;

import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class wd5 implements Map, Serializable {
    public transient oe5 R;
    public transient pe5 S;
    public transient te5 T;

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
        te5 te5Var = this.T;
        if (te5Var == null) {
            ve5 ve5Var = (ve5) this;
            te5 te5Var2 = new te5(ve5Var.V, 1, ve5Var.W);
            this.T = te5Var2;
            te5Var = te5Var2;
        }
        return te5Var.contains(obj);
    }

    @Override // java.util.Map
    public final Set entrySet() {
        oe5 oe5Var = this.R;
        if (oe5Var != null) {
            return oe5Var;
        }
        ve5 ve5Var = (ve5) this;
        oe5 oe5Var2 = new oe5(ve5Var, ve5Var.V, ve5Var.W);
        this.R = oe5Var2;
        return oe5Var2;
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Map) {
            return entrySet().equals(((Map) obj).entrySet());
        }
        return false;
    }

    @Override // java.util.Map
    public abstract Object get(Object obj);

    @Override // java.util.Map
    public final Object getOrDefault(Object obj, Object obj2) {
        Object obj3 = get(obj);
        return obj3 != null ? obj3 : obj2;
    }

    @Override // java.util.Map
    public final int hashCode() {
        oe5 oe5Var = this.R;
        if (oe5Var == null) {
            ve5 ve5Var = (ve5) this;
            oe5 oe5Var2 = new oe5(ve5Var, ve5Var.V, ve5Var.W);
            this.R = oe5Var2;
            oe5Var = oe5Var2;
        }
        Iterator it = oe5Var.iterator();
        int iHashCode = 0;
        while (it.hasNext()) {
            Object next = it.next();
            iHashCode += next != null ? next.hashCode() : 0;
        }
        return iHashCode;
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return ((ve5) this).size() == 0;
    }

    @Override // java.util.Map
    public final Set keySet() {
        pe5 pe5Var = this.S;
        if (pe5Var != null) {
            return pe5Var;
        }
        ve5 ve5Var = (ve5) this;
        pe5 pe5Var2 = new pe5(ve5Var, new te5(ve5Var.V, 0, ve5Var.W));
        this.S = pe5Var2;
        return pe5Var2;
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
        int i = ((ve5) this).W;
        if (i < 0) {
            throw new IllegalArgumentException(cd2.l(i, "size cannot be negative but was: "));
        }
        StringBuilder sb = new StringBuilder((int) Math.min(((long) i) * 8, 1073741824L));
        sb.append('{');
        boolean z = true;
        for (Map.Entry entry : (oe5) entrySet()) {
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

    @Override // java.util.Map
    public final Collection values() {
        te5 te5Var = this.T;
        if (te5Var != null) {
            return te5Var;
        }
        ve5 ve5Var = (ve5) this;
        te5 te5Var2 = new te5(ve5Var.V, 1, ve5Var.W);
        this.T = te5Var2;
        return te5Var2;
    }
}
