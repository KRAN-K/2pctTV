package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class uw3 {
    public final tw3 a;
    public final long b;
    public final long c;

    public uw3(tw3 tw3Var, long j, long j2) {
        xv1.f(tw3Var, "kind");
        this.a = tw3Var;
        this.b = j;
        this.c = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof uw3)) {
            return false;
        }
        uw3 uw3Var = (uw3) obj;
        return this.a == uw3Var.a && this.b == uw3Var.b && this.c == uw3Var.c;
    }

    public final int hashCode() {
        return Long.hashCode(this.c) + cd2.h(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        return "Segment(kind=" + this.a + ", startMs=" + this.b + ", endMs=" + this.c + ")";
    }
}
