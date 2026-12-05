package defpackage;

import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class hd3 {
    public final String a;
    public final Map b;
    public final Object c;
    public final String d;

    public hd3(String str, Map map, List list, String str2) {
        xv1.f(str, "url");
        xv1.f(str2, "serverName");
        this.a = str;
        this.b = map;
        this.c = list;
        this.d = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hd3)) {
            return false;
        }
        hd3 hd3Var = (hd3) obj;
        return xv1.a(this.a, hd3Var.a) && this.b.equals(hd3Var.b) && this.c.equals(hd3Var.c) && xv1.a(this.d, hd3Var.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "Result(url=" + this.a + ", headers=" + this.b + ", subtitles=" + this.c + ", serverName=" + this.d + ")";
    }
}
