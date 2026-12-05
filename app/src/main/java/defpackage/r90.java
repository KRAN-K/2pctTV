package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class r90 {
    public final dj4 a;
    public final int b;
    public final int c;
    public final long d;
    public final int e;
    public int f;
    public int g;
    public int h;
    public int i;
    public int j;
    public long[] k;
    public int[] l;

    public r90(int i, int i2, long j, int i3, dj4 dj4Var) {
        boolean z = true;
        if (i2 != 1 && i2 != 2) {
            z = false;
        }
        r26.c(z);
        this.d = j;
        this.e = i3;
        this.a = dj4Var;
        int i4 = (((i % 10) + 48) << 8) | ((i / 10) + 48);
        this.b = (i2 == 2 ? 1667497984 : 1651965952) | i4;
        this.c = i2 == 2 ? i4 | 1650720768 : -1;
        this.k = new long[512];
        this.l = new int[512];
    }

    public final xq3 a(int i) {
        return new xq3(((this.d * ((long) 1)) / ((long) this.e)) * ((long) this.l[i]), this.k[i]);
    }

    public final uq3 b(long j) {
        int i = (int) (j / ((this.d * ((long) 1)) / ((long) this.e)));
        int iD = lw4.d(this.l, i, true, true);
        if (this.l[iD] == i) {
            xq3 xq3VarA = a(iD);
            return new uq3(xq3VarA, xq3VarA);
        }
        xq3 xq3VarA2 = a(iD);
        int i2 = iD + 1;
        return i2 < this.k.length ? new uq3(xq3VarA2, a(i2)) : new uq3(xq3VarA2, xq3VarA2);
    }
}
