package defpackage;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class w90 {
    public final String a;
    public final String b;
    public final String c;
    public final boolean d;
    public final boolean e;
    public final boolean f;
    public final Map g;

    public w90(String str, String str2, String str3, boolean z, Map map, int i) {
        this(str, str2, str3, z, (i & 16) != 0 ? z : false, false, (i & 64) != 0 ? q82.e(new qw2("Referer", "https://embed.vidrift.net/"), new qw2("User-Agent", "Mozilla/5.0 (Linux; Android 14; SM-S921B) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/130.0.0.0 Mobile Safari/537.36")) : map);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w90)) {
            return false;
        }
        w90 w90Var = (w90) obj;
        return xv1.a(this.a, w90Var.a) && xv1.a(this.b, w90Var.b) && xv1.a(this.c, w90Var.c) && this.d == w90Var.d && this.e == w90Var.e && this.f == w90Var.f && xv1.a(this.g, w90Var.g);
    }

    public final int hashCode() {
        return this.g.hashCode() + cd2.g(cd2.g(cd2.g(sc0.c(sc0.c(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e), 31, this.f);
    }

    public final String toString() {
        StringBuilder sbT = t00.t("Copy(lang=", this.a, ", label=", this.b, ", url=");
        sbT.append(this.c);
        sbT.append(", hls=");
        sbT.append(this.d);
        sbT.append(", hevc=");
        sbT.append(this.e);
        sbT.append(", track=");
        sbT.append(this.f);
        sbT.append(", headers=");
        sbT.append(this.g);
        sbT.append(")");
        return sbT.toString();
    }

    public w90(String str, String str2, String str3, boolean z, boolean z2, boolean z3, Map map) {
        xv1.f(str2, "label");
        xv1.f(str3, "url");
        xv1.f(map, "headers");
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = z;
        this.e = z2;
        this.f = z3;
        this.g = map;
    }
}
