package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class zn {
    public final int a;
    public final String b;
    public final long c;

    public zn(int i, long j, String str) {
        this.a = i;
        this.b = str;
        this.c = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zn)) {
            return false;
        }
        zn znVar = (zn) obj;
        return this.a == znVar.a && xv1.a(this.b, znVar.b) && this.c == znVar.c;
    }

    public final int hashCode() {
        return Long.hashCode(this.c) + sc0.c(Integer.hashCode(this.a) * 31, 31, this.b);
    }

    public final String toString() {
        return cd2.t(u95.h("HistoryRemoval(id=", ", type=", this.b, ", removedAtMs=", this.a), this.c, ")");
    }
}
