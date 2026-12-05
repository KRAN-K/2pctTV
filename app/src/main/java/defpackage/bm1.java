package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class bm1 implements Comparable {
    public final String R;
    public final am1 S;
    public final long T;
    public final int U;
    public final long V;
    public final ly0 W;
    public final String X;
    public final String Y;
    public final long Z;
    public final long a0;
    public final boolean b0;

    public bm1(String str, am1 am1Var, long j, int i, long j2, ly0 ly0Var, String str2, String str3, long j3, long j4, boolean z) {
        this.R = str;
        this.S = am1Var;
        this.T = j;
        this.U = i;
        this.V = j2;
        this.W = ly0Var;
        this.X = str2;
        this.Y = str3;
        this.Z = j3;
        this.a0 = j4;
        this.b0 = z;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        Long l = (Long) obj;
        long jLongValue = l.longValue();
        long j = this.V;
        if (j > jLongValue) {
            return 1;
        }
        return j < l.longValue() ? -1 : 0;
    }
}
