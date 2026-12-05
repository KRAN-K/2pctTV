package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class h14 {
    public dj4 b;
    public w71 c;
    public ot2 d;
    public long e;
    public long f;
    public long g;
    public int h;
    public int i;
    public long k;
    public boolean l;
    public boolean m;
    public final mt2 a = new mt2();
    public v06 j = new v06(14, false);

    public void a(long j) {
        this.g = j;
    }

    public abstract long b(jx2 jx2Var);

    public abstract boolean c(jx2 jx2Var, long j, v06 v06Var);

    public void d(boolean z) {
        if (z) {
            this.j = new v06(14, false);
            this.f = 0L;
            this.h = 0;
        } else {
            this.h = 1;
        }
        this.e = -1L;
        this.g = 0L;
    }
}
