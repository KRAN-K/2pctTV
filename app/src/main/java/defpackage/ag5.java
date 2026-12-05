package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ag5 {
    public final String a;
    public final String b;
    public final boolean c;

    public ag5(String str, String str2, boolean z) {
        if (str == null) {
            throw new NullPointerException("Null advertisingId");
        }
        this.a = str;
        this.b = str2;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ag5) {
            ag5 ag5Var = (ag5) obj;
            if (this.a.equals(ag5Var.a) && this.b.equals(ag5Var.b) && this.c == ag5Var.c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ (true != this.c ? 1237 : 1231);
    }

    public final String toString() {
        return t00.q("}", t00.t("AdvertisingIdInfo{advertisingId=", this.a, ", advertisingIdType=", this.b, ", isLimitAdTracking="), this.c);
    }
}
