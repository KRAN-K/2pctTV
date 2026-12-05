package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class fu4 implements Comparable {
    public final short R;

    public /* synthetic */ fu4(short s) {
        this.R = s;
    }

    @Override // java.lang.Comparable
    public final /* synthetic */ int compareTo(Object obj) {
        return xv1.g(this.R & 65535, ((fu4) obj).R & 65535);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof fu4) {
            return this.R == ((fu4) obj).R;
        }
        return false;
    }

    public final int hashCode() {
        return Short.hashCode(this.R);
    }

    public final String toString() {
        return String.valueOf(this.R & 65535);
    }
}
