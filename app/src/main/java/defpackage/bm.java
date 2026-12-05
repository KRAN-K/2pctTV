package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class bm {
    public final d32 a;
    public final ml b;

    public bm(d32 d32Var, ml mlVar) {
        if (d32Var == null) {
            throw new NullPointerException("Null lifecycleOwner");
        }
        this.a = d32Var;
        if (mlVar == null) {
            throw new NullPointerException("Null cameraId");
        }
        this.b = mlVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof bm) {
            bm bmVar = (bm) obj;
            if (this.a.equals(bmVar.a) && this.b.equals(bmVar.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode();
    }

    public final String toString() {
        return "Key{lifecycleOwner=" + this.a + ", cameraId=" + this.b + "}";
    }
}
