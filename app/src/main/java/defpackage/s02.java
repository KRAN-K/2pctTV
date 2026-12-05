package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class s02 {
    public static final String c;
    public static final String d;
    public final String a;
    public final String b;

    static {
        int i = lw4.a;
        c = Integer.toString(0, 36);
        d = Integer.toString(1, 36);
    }

    public s02(String str, String str2) {
        this.a = lw4.R(str);
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && s02.class == obj.getClass()) {
            s02 s02Var = (s02) obj;
            if (lw4.a(this.a, s02Var.a) && lw4.a(this.b, s02Var.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = this.b.hashCode() * 31;
        String str = this.a;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }
}
