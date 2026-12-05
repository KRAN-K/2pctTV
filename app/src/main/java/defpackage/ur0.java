package defpackage;

import java.io.EOFException;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ur0 implements ot2 {
    public final nt2 R;
    public final long S;
    public final long T;
    public final h14 U;
    public int V;
    public long W;
    public long X;
    public long Y;
    public long Z;
    public long a0;
    public long b0;
    public long c0;

    public ur0(h14 h14Var, long j, long j2, long j3, long j4, boolean z) {
        r26.c(j >= 0 && j2 > j);
        this.U = h14Var;
        this.S = j;
        this.T = j2;
        if (j3 == j2 - j || z) {
            this.W = j4;
            this.V = 4;
        } else {
            this.V = 0;
        }
        this.R = new nt2();
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00c3 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:44:0x00c4  */
    @Override // defpackage.ot2
    public final long b(v71 v71Var) throws IOException {
        long j;
        long j2;
        long jI;
        int i = this.V;
        long j3 = this.T;
        nt2 nt2Var = this.R;
        if (i == 0) {
            j = 0;
            long position = v71Var.getPosition();
            this.X = position;
            this.V = 1;
            long j4 = j3 - 65307;
            if (j4 > position) {
                return j4;
            }
        } else if (i != 1) {
            if (i == 2) {
                if (this.Z == this.a0) {
                    jI = -1;
                } else {
                    long position2 = v71Var.getPosition();
                    if (nt2Var.b(v71Var, this.a0)) {
                        nt2Var.a(v71Var, false);
                        v71Var.q();
                        long j5 = this.Y;
                        long j6 = nt2Var.b;
                        long j7 = j5 - j6;
                        j2 = 2;
                        int i2 = nt2Var.d + nt2Var.e;
                        if (0 > j7 || j7 >= 72000) {
                            if (j7 < 0) {
                                this.a0 = position2;
                                this.c0 = j6;
                            } else {
                                this.Z = v71Var.getPosition() + ((long) i2);
                                this.b0 = nt2Var.b;
                            }
                            long j8 = this.a0;
                            long j9 = this.Z;
                            if (j8 - j9 < 100000) {
                                this.a0 = j9;
                                jI = j9;
                            } else {
                                long position3 = v71Var.getPosition() - (((long) i2) * (j7 <= 0 ? 2L : 1L));
                                long j10 = this.a0;
                                long j11 = this.Z;
                                jI = lw4.i((((j10 - j11) * j7) / (this.c0 - this.b0)) + position3, j11, j10 - 1);
                            }
                        } else {
                            jI = -1;
                        }
                    } else {
                        jI = this.Z;
                        if (jI == position2) {
                            throw new IOException("No ogg page can be found.");
                        }
                    }
                    if (jI != -1) {
                        return jI;
                    }
                    this.V = 3;
                }
                j2 = 2;
                if (jI != -1) {
                    return jI;
                }
                this.V = 3;
            } else {
                if (i != 3) {
                    if (i == 4) {
                        return -1L;
                    }
                    throw new IllegalStateException();
                }
                j2 = 2;
            }
            while (true) {
                nt2Var.b(v71Var, -1L);
                nt2Var.a(v71Var, false);
                if (nt2Var.b > this.Y) {
                    v71Var.q();
                    this.V = 4;
                    return -(this.b0 + j2);
                }
                v71Var.s(nt2Var.d + nt2Var.e);
                this.Z = v71Var.getPosition();
                this.b0 = nt2Var.b;
            }
        } else {
            j = 0;
        }
        nt2Var.a = 0;
        nt2Var.b = j;
        nt2Var.c = 0;
        nt2Var.d = 0;
        nt2Var.e = 0;
        if (!nt2Var.b(v71Var, -1L)) {
            throw new EOFException();
        }
        nt2Var.a(v71Var, false);
        v71Var.s(nt2Var.d + nt2Var.e);
        long j12 = nt2Var.b;
        while ((nt2Var.a & 4) != 4 && nt2Var.b(v71Var, -1L) && v71Var.getPosition() < j3 && nt2Var.a(v71Var, true)) {
            try {
                v71Var.s(nt2Var.d + nt2Var.e);
                j12 = nt2Var.b;
            } catch (EOFException unused) {
            }
        }
        this.W = j12;
        this.V = 4;
        return this.X;
    }

    @Override // defpackage.ot2
    public final vq3 m() {
        if (this.W != 0) {
            return new tr0(this);
        }
        return null;
    }

    @Override // defpackage.ot2
    public final void u(long j) {
        this.Y = lw4.i(j, 0L, this.W - 1);
        this.V = 2;
        this.Z = this.S;
        this.a0 = this.T;
        this.b0 = 0L;
        this.c0 = this.W;
    }
}
