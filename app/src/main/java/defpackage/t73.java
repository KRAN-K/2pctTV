package defpackage;

import org.clipbox.player.scraper.StreamSource;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class t73 {
    public final String a;
    public final String b;
    public final StreamSource c;
    public final long d;

    public t73(String str, String str2, StreamSource streamSource, long j) {
        xv1.f(str, "plugin");
        this.a = str;
        this.b = str2;
        this.c = streamSource;
        this.d = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t73)) {
            return false;
        }
        t73 t73Var = (t73) obj;
        return xv1.a(this.a, t73Var.a) && xv1.a(this.b, t73Var.b) && xv1.a(this.c, t73Var.c) && this.d == t73Var.d;
    }

    public final int hashCode() {
        return Long.hashCode(this.d) + ((this.c.hashCode() + sc0.c(this.a.hashCode() * 31, 31, this.b)) * 31);
    }

    public final String toString() {
        StringBuilder sbT = t00.t("Stream(plugin=", this.a, ", title=", this.b, ", source=");
        sbT.append(this.c);
        sbT.append(", sizeBytes=");
        sbT.append(this.d);
        sbT.append(")");
        return sbT.toString();
    }
}
