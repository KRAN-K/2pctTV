package defpackage;

import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class p84 {
    public final String a;
    public final String b;
    public final boolean c;
    public final int d;
    public final String e;
    public final int f;
    public final int g;

    public p84(int i, int i2, String str, String str2, String str3, boolean z) {
        this.a = str;
        this.b = str2;
        this.c = z;
        this.d = i;
        this.e = str3;
        this.f = i2;
        Locale locale = Locale.US;
        xv1.e(locale, "US");
        String upperCase = str2.toUpperCase(locale);
        xv1.e(upperCase, "this as java.lang.String).toUpperCase(locale)");
        this.g = c24.w(upperCase, "INT", false) ? 3 : (c24.w(upperCase, "CHAR", false) || c24.w(upperCase, "CLOB", false) || c24.w(upperCase, "TEXT", false)) ? 2 : c24.w(upperCase, "BLOB", false) ? 5 : (c24.w(upperCase, "REAL", false) || c24.w(upperCase, "FLOA", false) || c24.w(upperCase, "DOUB", false)) ? 4 : 1;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (!(obj instanceof p84)) {
                return false;
            }
            p84 p84Var = (p84) obj;
            if (this.d != p84Var.d) {
                return false;
            }
            int i = p84Var.f;
            String str = p84Var.e;
            if (!this.a.equals(p84Var.a) || this.c != p84Var.c) {
                return false;
            }
            String str2 = this.e;
            int i2 = this.f;
            if (i2 == 1 && i == 2 && str2 != null && !d86.a(str2, str)) {
                return false;
            }
            if (i2 == 2 && i == 1 && str != null && !d86.a(str, str2)) {
                return false;
            }
            if (i2 != 0 && i2 == i) {
                if (str2 != null) {
                    if (!d86.a(str2, str)) {
                        return false;
                    }
                } else if (str != null) {
                    return false;
                }
            }
            if (this.g != p84Var.g) {
                return false;
            }
        }
        return true;
    }

    public final int hashCode() {
        return (((((this.a.hashCode() * 31) + this.g) * 31) + (this.c ? 1231 : 1237)) * 31) + this.d;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Column{name='");
        sb.append(this.a);
        sb.append("', type='");
        sb.append(this.b);
        sb.append("', affinity='");
        sb.append(this.g);
        sb.append("', notNull=");
        sb.append(this.c);
        sb.append(", primaryKeyPosition=");
        sb.append(this.d);
        sb.append(", defaultValue='");
        String str = this.e;
        if (str == null) {
            str = "undefined";
        }
        return sc0.i(sb, str, "'}");
    }
}
