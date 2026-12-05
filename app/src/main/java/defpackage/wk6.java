package defpackage;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class wk6 implements Map.Entry {
    public wk6 R;
    public wk6 S;
    public wk6 T;
    public wk6 U;
    public wk6 V;
    public final Object W;
    public Object X;
    public int Y;

    public wk6() {
        this.W = null;
        this.V = this;
        this.U = this;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            Object obj2 = this.W;
            if (obj2 != null ? obj2.equals(entry.getKey()) : entry.getKey() == null) {
                Object obj3 = this.X;
                if (obj3 == null) {
                    if (entry.getValue() == null) {
                        return true;
                    }
                } else if (obj3.equals(entry.getValue())) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.W;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.X;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        Object obj = this.W;
        int iHashCode = obj == null ? 0 : obj.hashCode();
        Object obj2 = this.X;
        return (obj2 != null ? obj2.hashCode() : 0) ^ iHashCode;
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        Object obj2 = this.X;
        this.X = obj;
        return obj2;
    }

    public final String toString() {
        return this.W + "=" + this.X;
    }

    public wk6(wk6 wk6Var, Object obj, wk6 wk6Var2, wk6 wk6Var3) {
        this.R = wk6Var;
        this.W = obj;
        this.Y = 1;
        this.U = wk6Var2;
        this.V = wk6Var3;
        wk6Var3.U = this;
        wk6Var2.V = this;
    }
}
