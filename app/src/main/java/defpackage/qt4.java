package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class qt4 implements Comparable {
    public final byte R;

    public /* synthetic */ qt4(byte b) {
        this.R = b;
    }

    @Override // java.lang.Comparable
    public final /* synthetic */ int compareTo(Object obj) {
        return xv1.g(this.R & 255, ((qt4) obj).R & 255);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof qt4) {
            return this.R == ((qt4) obj).R;
        }
        return false;
    }

    public final int hashCode() {
        return Byte.hashCode(this.R);
    }

    public final String toString() {
        return String.valueOf(this.R & 255);
    }
}
