package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class h34 implements Comparable {
    public final long R;
    public final byte[] S;

    public h34(long j, byte[] bArr) {
        this.R = j;
        this.S = bArr;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return Long.compare(this.R, ((h34) obj).R);
    }
}
