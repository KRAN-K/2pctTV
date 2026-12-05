package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class pb {
    public final qb a;
    public final int b;

    public pb(qb qbVar, int i) {
        xv1.f(qbVar, "ids");
        this.a = qbVar;
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pb)) {
            return false;
        }
        pb pbVar = (pb) obj;
        return xv1.a(this.a, pbVar.a) && this.b == pbVar.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Episode(ids=" + this.a + ", episode=" + this.b + ")";
    }
}
