package defpackage;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class w32 implements Map.Entry {
    public w32 R;
    public w32 S;
    public w32 T;
    public w32 U;
    public w32 V;
    public final Object W;
    public final boolean X;
    public Object Y;
    public int Z;

    public w32(boolean z) {
        this.W = null;
        this.X = z;
        this.V = this;
        this.U = this;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            Object obj2 = this.W;
            if (obj2 != null ? obj2.equals(entry.getKey()) : entry.getKey() == null) {
                Object obj3 = this.Y;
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
        return this.Y;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        Object obj = this.W;
        int iHashCode = obj == null ? 0 : obj.hashCode();
        Object obj2 = this.Y;
        return (obj2 != null ? obj2.hashCode() : 0) ^ iHashCode;
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        if (obj == null && !this.X) {
            throw new NullPointerException("value == null");
        }
        Object obj2 = this.Y;
        this.Y = obj;
        return obj2;
    }

    public final String toString() {
        return this.W + "=" + this.Y;
    }

    public w32(boolean z, w32 w32Var, Object obj, w32 w32Var2, w32 w32Var3) {
        this.R = w32Var;
        this.W = obj;
        this.X = z;
        this.Z = 1;
        this.U = w32Var2;
        this.V = w32Var3;
        w32Var3.U = this;
        w32Var2.V = this;
    }
}
