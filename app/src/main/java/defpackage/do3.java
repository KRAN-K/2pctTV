package defpackage;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class do3 implements Map.Entry {
    public final Object R;
    public final Object S;
    public do3 T;
    public do3 U;

    public do3(Object obj, Object obj2) {
        this.R = obj;
        this.S = obj2;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof do3)) {
            return false;
        }
        do3 do3Var = (do3) obj;
        return this.R.equals(do3Var.R) && this.S.equals(do3Var.S);
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.R;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.S;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        return this.R.hashCode() ^ this.S.hashCode();
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        throw new UnsupportedOperationException("An entry modification is not supported");
    }

    public final String toString() {
        return this.R + "=" + this.S;
    }
}
