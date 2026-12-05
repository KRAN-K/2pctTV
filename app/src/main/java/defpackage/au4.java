package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class au4 implements Comparable {
    public final long R;

    public /* synthetic */ au4(long j) {
        this.R = j;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        long j = ((au4) obj).R;
        long j2 = this.R ^ Long.MIN_VALUE;
        long j3 = j ^ Long.MIN_VALUE;
        if (j2 < j3) {
            return -1;
        }
        return j2 == j3 ? 0 : 1;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof au4) {
            return this.R == ((au4) obj).R;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.R);
    }

    public final String toString() {
        long j = this.R;
        if (j >= 0) {
            p66.a(10);
            String string = Long.toString(j, 10);
            xv1.e(string, "toString(...)");
            return string;
        }
        long j2 = 10;
        long j3 = ((j >>> 1) / j2) << 1;
        long j4 = j - (j3 * j2);
        if (j4 >= j2) {
            j4 -= j2;
            j3++;
        }
        p66.a(10);
        String string2 = Long.toString(j3, 10);
        xv1.e(string2, "toString(...)");
        p66.a(10);
        String string3 = Long.toString(j4, 10);
        xv1.e(string3, "toString(...)");
        return string2.concat(string3);
    }
}
