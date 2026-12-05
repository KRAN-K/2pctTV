package defpackage;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class w72 implements Map.Entry, a02 {
    public final y72 R;
    public final int S;

    public w72(y72 y72Var, int i) {
        xv1.f(y72Var, "map");
        this.R = y72Var;
        this.S = i;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        return xv1.a(entry.getKey(), getKey()) && xv1.a(entry.getValue(), getValue());
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.R.R[this.S];
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        Object[] objArr = this.R.S;
        xv1.c(objArr);
        return objArr[this.S];
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        Object key = getKey();
        int iHashCode = key != null ? key.hashCode() : 0;
        Object value = getValue();
        return iHashCode ^ (value != null ? value.hashCode() : 0);
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        y72 y72Var = this.R;
        y72Var.c();
        Object[] objArr = y72Var.S;
        if (objArr == null) {
            int length = y72Var.R.length;
            if (length < 0) {
                throw new IllegalArgumentException("capacity must be non-negative.");
            }
            objArr = new Object[length];
            y72Var.S = objArr;
        }
        int i = this.S;
        Object obj2 = objArr[i];
        objArr[i] = obj;
        return obj2;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getKey());
        sb.append('=');
        sb.append(getValue());
        return sb.toString();
    }
}
