package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class e45 implements Comparable {
    public final int R;
    public final a45 S;

    public e45(int i, a45 a45Var) {
        this.R = i;
        this.S = a45Var;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return Integer.compare(this.R, ((e45) obj).R);
    }
}
