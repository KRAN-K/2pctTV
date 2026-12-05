package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class lo {
    public final String a;
    public final long b;
    public final long c;

    public lo(long j, long j2, String str) {
        this.a = str;
        this.b = j;
        this.c = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lo)) {
            return false;
        }
        lo loVar = (lo) obj;
        return xv1.a(this.a, loVar.a) && this.b == loVar.b && this.c == loVar.c;
    }

    public final int hashCode() {
        return Long.hashCode(this.c) + cd2.h(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        return "ResumeEntry(key=" + this.a + ", positionMs=" + this.b + ", updatedAt=" + this.c + ")";
    }
}
