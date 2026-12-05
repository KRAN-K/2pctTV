package defpackage;

import org.clipbox.player.scraper.StreamSource;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class h81 {
    public final StreamSource a;
    public final int b;
    public final long c;
    public final int d;
    public volatile f81 e;
    public volatile boolean f;

    public h81(StreamSource streamSource, int i, long j, int i2) {
        xv1.f(streamSource, "source");
        this.a = streamSource;
        this.b = i;
        this.c = j;
        this.d = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h81)) {
            return false;
        }
        h81 h81Var = (h81) obj;
        return xv1.a(this.a, h81Var.a) && this.b == h81Var.b && this.c == h81Var.c && this.d == h81Var.d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.d) + cd2.h(this.c, cd2.e(this.b, this.a.hashCode() * 31, 31), 31);
    }

    public final String toString() {
        return "Hit(source=" + this.a + ", height=" + this.b + ", ms=" + this.c + ", mirrorIndex=" + this.d + ")";
    }
}
