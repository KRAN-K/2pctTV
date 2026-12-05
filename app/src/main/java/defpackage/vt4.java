package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class vt4 implements Comparable {
    public final int R;

    public /* synthetic */ vt4(int i) {
        this.R = i;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return xv1.g(this.R ^ Integer.MIN_VALUE, ((vt4) obj).R ^ Integer.MIN_VALUE);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof vt4) {
            return this.R == ((vt4) obj).R;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.R);
    }

    public final String toString() {
        return String.valueOf(((long) this.R) & 4294967295L);
    }
}
