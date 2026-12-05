package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class o51 implements no3 {
    public final mc1 R;
    public long[] T;
    public boolean U;
    public q51 V;
    public boolean W;
    public int X;
    public final rt0 S = new rt0(8);
    public long Y = -9223372036854775807L;

    public o51(q51 q51Var, mc1 mc1Var, boolean z) {
        this.R = mc1Var;
        this.V = q51Var;
        this.T = q51Var.b;
        b(q51Var, z);
    }

    public final void b(q51 q51Var, boolean z) {
        int i = this.X;
        long j = -9223372036854775807L;
        long j2 = i == 0 ? -9223372036854775807L : this.T[i - 1];
        this.U = z;
        this.V = q51Var;
        long[] jArr = q51Var.b;
        this.T = jArr;
        long j3 = this.Y;
        if (j3 == -9223372036854775807L) {
            if (j2 != -9223372036854775807L) {
                this.X = lw4.b(jArr, j2, false);
            }
        } else {
            int iB = lw4.b(jArr, j3, true);
            this.X = iB;
            if (this.U && iB == this.T.length) {
                j = j3;
            }
            this.Y = j;
        }
    }

    @Override // defpackage.no3
    public final boolean f() {
        return true;
    }

    @Override // defpackage.no3
    public final int k(long j) {
        int iMax = Math.max(this.X, lw4.b(this.T, j, true));
        int i = iMax - this.X;
        this.X = iMax;
        return i;
    }

    @Override // defpackage.no3
    public final int l(rt0 rt0Var, io0 io0Var, int i) {
        int i2 = this.X;
        boolean z = i2 == this.T.length;
        if (z && !this.U) {
            io0Var.S = 4;
            return -4;
        }
        if ((i & 2) != 0 || !this.W) {
            rt0Var.T = this.R;
            this.W = true;
            return -5;
        }
        if (z) {
            return -3;
        }
        if ((i & 1) == 0) {
            this.X = i2 + 1;
        }
        if ((i & 4) == 0) {
            byte[] bArrQ = this.S.q(this.V.a[i2]);
            io0Var.z(bArrQ.length);
            io0Var.V.put(bArrQ);
        }
        io0Var.X = this.T[i2];
        io0Var.S = 1;
        return -4;
    }

    @Override // defpackage.no3
    public final void a() {
    }
}
