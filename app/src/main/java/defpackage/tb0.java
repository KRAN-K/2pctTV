package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class tb0 implements jd2, id2 {
    public final jd2 R;
    public id2 S;
    public sb0[] T = new sb0[0];
    public long U;
    public long V;
    public long W;
    public vb0 X;

    public tb0(jd2 jd2Var, boolean z, long j, long j2) {
        this.R = jd2Var;
        this.U = z ? j : -9223372036854775807L;
        this.V = j;
        this.W = j2;
    }

    public final boolean a() {
        return this.U != -9223372036854775807L;
    }

    /* JADX WARN: Code duplicated, block: B:83:0x0101  */
    /* JADX WARN: Code duplicated, block: B:93:0x011f  */
    @Override // defpackage.jd2
    public final long c(p71[] p71VarArr, boolean[] zArr, no3[] no3VarArr, boolean[] zArr2, long j) {
        long j2;
        ru0 ru0VarF;
        int iA;
        this.T = new sb0[no3VarArr.length];
        no3[] no3VarArr2 = new no3[no3VarArr.length];
        int i = 0;
        while (true) {
            no3 no3Var = null;
            if (i >= no3VarArr.length) {
                break;
            }
            sb0[] sb0VarArr = this.T;
            sb0 sb0Var = (sb0) no3VarArr[i];
            sb0VarArr[i] = sb0Var;
            if (sb0Var != null) {
                no3Var = sb0Var.R;
            }
            no3VarArr2[i] = no3Var;
            i++;
        }
        long jC = this.R.c(p71VarArr, zArr, no3VarArr2, zArr2, j);
        boolean z = true;
        if (a()) {
            long j3 = this.V;
            if (j != j3 || j3 == 0) {
                j2 = -9223372036854775807L;
            } else {
                int length = p71VarArr.length;
                int i2 = 0;
                while (true) {
                    if (i2 >= length) {
                        j2 = -9223372036854775807L;
                    } else {
                        p71 p71Var = p71VarArr[i2];
                        if (p71Var != null) {
                            mc1 mc1VarN = p71Var.n();
                            String str = mc1VarN.m;
                            String str2 = mc1VarN.j;
                            ArrayList arrayList = nl2.a;
                            if (str != null) {
                                switch (str) {
                                    case "audio/eac3-joc":
                                    case "audio/mpeg-L1":
                                    case "audio/mpeg-L2":
                                    case "audio/ac3":
                                    case "audio/raw":
                                    case "audio/eac3":
                                    case "audio/flac":
                                    case "audio/mpeg":
                                    case "audio/g711-alaw":
                                    case "audio/g711-mlaw":
                                        continue;
                                        break;
                                    case "audio/mp4a-latm":
                                        if (str2 != null && (ru0VarF = nl2.f(str2)) != null && (iA = ru0VarF.a()) != 0 && iA != 16) {
                                            break;
                                        } else {
                                            break;
                                        }
                                        break;
                                }
                            }
                            j2 = jC;
                        }
                        i2++;
                    }
                }
            }
        } else {
            j2 = -9223372036854775807L;
        }
        this.U = j2;
        if (jC != j) {
            if (jC >= this.V) {
                long j4 = this.W;
                if (j4 != Long.MIN_VALUE && jC > j4) {
                    z = false;
                }
            } else {
                z = false;
            }
        }
        r26.g(z);
        for (int i3 = 0; i3 < no3VarArr.length; i3++) {
            no3 no3Var2 = no3VarArr2[i3];
            if (no3Var2 == null) {
                this.T[i3] = null;
            } else {
                sb0[] sb0VarArr2 = this.T;
                sb0 sb0Var2 = sb0VarArr2[i3];
                if (sb0Var2 == null || sb0Var2.R != no3Var2) {
                    sb0VarArr2[i3] = new sb0(this, no3Var2);
                }
            }
            no3VarArr[i3] = this.T[i3];
        }
        return jC;
    }

    @Override // defpackage.zr3
    public final long d() {
        long jD = this.R.d();
        if (jD != Long.MIN_VALUE) {
            long j = this.W;
            if (j == Long.MIN_VALUE || jD < j) {
                return jD;
            }
        }
        return Long.MIN_VALUE;
    }

    @Override // defpackage.jd2
    public final long e(long j, wq3 wq3Var) {
        long j2 = this.V;
        if (j == j2) {
            return j2;
        }
        long jI = lw4.i(wq3Var.a, 0L, j - j2);
        long j3 = wq3Var.b;
        long j4 = this.W;
        long jI2 = lw4.i(j3, 0L, j4 == Long.MIN_VALUE ? Long.MAX_VALUE : j4 - j);
        if (jI != wq3Var.a || jI2 != wq3Var.b) {
            wq3Var = new wq3(jI, jI2);
        }
        return this.R.e(j, wq3Var);
    }

    @Override // defpackage.id2
    public final void f(jd2 jd2Var) {
        if (this.X != null) {
            return;
        }
        id2 id2Var = this.S;
        id2Var.getClass();
        id2Var.f(this);
    }

    @Override // defpackage.jd2
    public final void g() throws vb0 {
        vb0 vb0Var = this.X;
        if (vb0Var != null) {
            throw vb0Var;
        }
        this.R.g();
    }

    @Override // defpackage.zr3
    public final boolean h() {
        return this.R.h();
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0033  */
    @Override // defpackage.jd2
    public final long i(long j) {
        this.U = -9223372036854775807L;
        boolean z = false;
        for (sb0 sb0Var : this.T) {
            if (sb0Var != null) {
                sb0Var.S = false;
            }
        }
        long jI = this.R.i(j);
        if (jI == j) {
            z = true;
        } else if (jI >= this.V) {
            long j2 = this.W;
            if (j2 == Long.MIN_VALUE || jI <= j2) {
                z = true;
            }
        }
        r26.g(z);
        return jI;
    }

    @Override // defpackage.jd2
    public final void j(long j) {
        this.R.j(j);
    }

    @Override // defpackage.jd2
    public final long m() {
        if (a()) {
            long j = this.U;
            this.U = -9223372036854775807L;
            long jM = m();
            return jM != -9223372036854775807L ? jM : j;
        }
        long jM2 = this.R.m();
        if (jM2 == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        r26.g(jM2 >= this.V);
        long j2 = this.W;
        r26.g(j2 == Long.MIN_VALUE || jM2 <= j2);
        return jM2;
    }

    @Override // defpackage.jd2
    public final void n(id2 id2Var, long j) {
        this.S = id2Var;
        this.R.n(this, j);
    }

    @Override // defpackage.jd2
    public final bj4 o() {
        return this.R.o();
    }

    @Override // defpackage.zr3
    public final boolean p(e62 e62Var) {
        return this.R.p(e62Var);
    }

    @Override // defpackage.zr3
    public final long q() {
        long jQ = this.R.q();
        if (jQ != Long.MIN_VALUE) {
            long j = this.W;
            if (j == Long.MIN_VALUE || jQ < j) {
                return jQ;
            }
        }
        return Long.MIN_VALUE;
    }

    @Override // defpackage.yr3
    public final void s(zr3 zr3Var) {
        id2 id2Var = this.S;
        id2Var.getClass();
        id2Var.s(this);
    }

    @Override // defpackage.zr3
    public final void t(long j) {
        this.R.t(j);
    }
}
