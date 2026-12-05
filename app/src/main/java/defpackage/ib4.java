package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ib4 implements jd2, id2 {
    public final jd2 R;
    public final long S;
    public id2 T;

    public ib4(jd2 jd2Var, long j) {
        this.R = jd2Var;
        this.S = j;
    }

    @Override // defpackage.jd2
    public final long c(p71[] p71VarArr, boolean[] zArr, no3[] no3VarArr, boolean[] zArr2, long j) {
        no3[] no3VarArr2 = new no3[no3VarArr.length];
        int i = 0;
        while (true) {
            no3 no3Var = null;
            if (i >= no3VarArr.length) {
                break;
            }
            hb4 hb4Var = (hb4) no3VarArr[i];
            if (hb4Var != null) {
                no3Var = hb4Var.R;
            }
            no3VarArr2[i] = no3Var;
            i++;
        }
        jd2 jd2Var = this.R;
        long j2 = this.S;
        long jC = jd2Var.c(p71VarArr, zArr, no3VarArr2, zArr2, j - j2);
        for (int i2 = 0; i2 < no3VarArr.length; i2++) {
            no3 no3Var2 = no3VarArr2[i2];
            if (no3Var2 == null) {
                no3VarArr[i2] = null;
            } else {
                no3 no3Var3 = no3VarArr[i2];
                if (no3Var3 == null || ((hb4) no3Var3).R != no3Var2) {
                    no3VarArr[i2] = new hb4(no3Var2, j2);
                }
            }
        }
        return jC + j2;
    }

    @Override // defpackage.zr3
    public final long d() {
        long jD = this.R.d();
        if (jD == Long.MIN_VALUE) {
            return Long.MIN_VALUE;
        }
        return jD + this.S;
    }

    @Override // defpackage.jd2
    public final long e(long j, wq3 wq3Var) {
        long j2 = this.S;
        return this.R.e(j - j2, wq3Var) + j2;
    }

    @Override // defpackage.id2
    public final void f(jd2 jd2Var) {
        id2 id2Var = this.T;
        id2Var.getClass();
        id2Var.f(this);
    }

    @Override // defpackage.jd2
    public final void g() {
        this.R.g();
    }

    @Override // defpackage.zr3
    public final boolean h() {
        return this.R.h();
    }

    @Override // defpackage.jd2
    public final long i(long j) {
        long j2 = this.S;
        return this.R.i(j - j2) + j2;
    }

    @Override // defpackage.jd2
    public final void j(long j) {
        this.R.j(j - this.S);
    }

    @Override // defpackage.jd2
    public final long m() {
        long jM = this.R.m();
        if (jM == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        return jM + this.S;
    }

    @Override // defpackage.jd2
    public final void n(id2 id2Var, long j) {
        this.T = id2Var;
        this.R.n(this, j - this.S);
    }

    @Override // defpackage.jd2
    public final bj4 o() {
        return this.R.o();
    }

    @Override // defpackage.zr3
    public final boolean p(e62 e62Var) {
        d62 d62Var = new d62();
        long j = e62Var.a;
        d62Var.b = e62Var.b;
        d62Var.c = e62Var.c;
        d62Var.a = j - this.S;
        return this.R.p(new e62(d62Var));
    }

    @Override // defpackage.zr3
    public final long q() {
        long jQ = this.R.q();
        if (jQ == Long.MIN_VALUE) {
            return Long.MIN_VALUE;
        }
        return jQ + this.S;
    }

    @Override // defpackage.yr3
    public final void s(zr3 zr3Var) {
        id2 id2Var = this.T;
        id2Var.getClass();
        id2Var.s(this);
    }

    @Override // defpackage.zr3
    public final void t(long j) {
        this.R.t(j - this.S);
    }
}
