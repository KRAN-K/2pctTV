package defpackage;

import org.clipbox.player.api.TmdbMovie;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class pg3 {
    public final TmdbMovie a;
    public double b;
    public int c = 1;

    public pg3(TmdbMovie tmdbMovie, double d) {
        this.a = tmdbMovie;
        this.b = d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pg3)) {
            return false;
        }
        pg3 pg3Var = (pg3) obj;
        return xv1.a(this.a, pg3Var.a) && Double.compare(this.b, pg3Var.b) == 0 && this.c == pg3Var.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + t00.b(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        return "Agg(movie=" + this.a + ", score=" + this.b + ", hits=" + this.c + ")";
    }
}
