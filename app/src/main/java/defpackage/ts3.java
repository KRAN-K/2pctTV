package defpackage;

import android.util.Pair;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ts3 implements jd2 {
    public final ws3 R;
    public final aj2 S;
    public final fj2 T;
    public final qy0 U;
    public id2 V;
    public long W;
    public boolean[] X = new boolean[0];
    public boolean Y;

    public ts3(ws3 ws3Var, aj2 aj2Var, fj2 fj2Var, qy0 qy0Var) {
        this.R = ws3Var;
        this.S = aj2Var;
        this.T = fj2Var;
        this.U = qy0Var;
    }

    @Override // defpackage.jd2
    public final long c(p71[] p71VarArr, boolean[] zArr, no3[] no3VarArr, boolean[] zArr2, long j) {
        if (this.X.length == 0) {
            this.X = new boolean[no3VarArr.length];
        }
        this.W = j;
        ws3 ws3Var = this.R;
        if (!equals(ws3Var.S.get(0))) {
            for (int i = 0; i < p71VarArr.length; i++) {
                p71 p71Var = p71VarArr[i];
                boolean z = true;
                if (p71Var != null) {
                    if (zArr[i] && no3VarArr[i] != null) {
                        z = false;
                    }
                    zArr2[i] = z;
                    if (z) {
                        no3VarArr[i] = lw4.a(ws3Var.Z[i], p71Var) ? new us3(this, i) : new l21();
                    }
                } else {
                    no3VarArr[i] = null;
                    zArr2[i] = true;
                }
            }
            return j;
        }
        ws3Var.Z = (p71[]) Arrays.copyOf(p71VarArr, p71VarArr.length);
        d7 d7Var = ws3Var.V;
        aj2 aj2Var = this.S;
        long jG = r66.g(j, aj2Var, d7Var);
        no3[] no3VarArr2 = ws3Var.a0;
        no3[] no3VarArr3 = no3VarArr2.length == 0 ? new no3[p71VarArr.length] : (no3[]) Arrays.copyOf(no3VarArr2, no3VarArr2.length);
        long jC = ws3Var.R.c(p71VarArr, zArr, no3VarArr3, zArr2, jG);
        ws3Var.a0 = (no3[]) Arrays.copyOf(no3VarArr3, no3VarArr3.length);
        ws3Var.b0 = (xc2[]) Arrays.copyOf(ws3Var.b0, no3VarArr3.length);
        for (int i2 = 0; i2 < no3VarArr3.length; i2++) {
            if (no3VarArr3[i2] == null) {
                no3VarArr[i2] = null;
                ws3Var.b0[i2] = null;
            } else if (no3VarArr[i2] == null || zArr2[i2]) {
                no3VarArr[i2] = new us3(this, i2);
                ws3Var.b0[i2] = null;
            }
        }
        return r66.d(jC, aj2Var, ws3Var.V);
    }

    @Override // defpackage.zr3
    public final long d() {
        ws3 ws3Var = this.R;
        return ws3Var.a(this, ws3Var.R.d());
    }

    @Override // defpackage.jd2
    public final long e(long j, wq3 wq3Var) {
        ws3 ws3Var = this.R;
        ws3Var.getClass();
        d7 d7Var = ws3Var.V;
        aj2 aj2Var = this.S;
        return r66.d(ws3Var.R.e(r66.g(j, aj2Var, d7Var), wq3Var), aj2Var, ws3Var.V);
    }

    @Override // defpackage.jd2
    public final void g() {
        this.R.R.g();
    }

    @Override // defpackage.zr3
    public final boolean h() {
        ws3 ws3Var = this.R;
        return equals(ws3Var.W) && ws3Var.R.h();
    }

    @Override // defpackage.jd2
    public final long i(long j) {
        ws3 ws3Var = this.R;
        ws3Var.getClass();
        d7 d7Var = ws3Var.V;
        aj2 aj2Var = this.S;
        return r66.d(ws3Var.R.i(r66.g(j, aj2Var, d7Var)), aj2Var, ws3Var.V);
    }

    @Override // defpackage.jd2
    public final void j(long j) {
        aj2 aj2Var = this.S;
        ws3 ws3Var = this.R;
        ws3Var.R.j(r66.g(j, aj2Var, ws3Var.V));
    }

    @Override // defpackage.jd2
    public final long m() {
        ws3 ws3Var = this.R;
        if (equals(ws3Var.S.get(0))) {
            long jM = ws3Var.R.m();
            if (jM != -9223372036854775807L) {
                return r66.d(jM, this.S, ws3Var.V);
            }
        }
        return -9223372036854775807L;
    }

    @Override // defpackage.jd2
    public final void n(id2 id2Var, long j) {
        this.V = id2Var;
        this.W = j;
        ws3 ws3Var = this.R;
        if (!ws3Var.X) {
            ws3Var.X = true;
            ws3Var.R.n(ws3Var, r66.g(j, this.S, ws3Var.V));
        } else if (ws3Var.Y) {
            id2Var.f(this);
            this.Y = true;
        }
    }

    @Override // defpackage.jd2
    public final bj4 o() {
        return this.R.R.o();
    }

    @Override // defpackage.zr3
    public final boolean p(e62 e62Var) {
        ws3 ws3Var = this.R;
        ts3 ts3Var = ws3Var.W;
        if (ts3Var != null && !equals(ts3Var)) {
            for (Pair pair : ws3Var.T.values()) {
                ts3Var.T.f((r52) pair.first, xs3.l(ts3Var, (xc2) pair.second, ws3Var.V));
                this.T.k((r52) pair.first, xs3.l(this, (xc2) pair.second, ws3Var.V));
            }
        }
        ws3Var.W = this;
        long j = e62Var.a;
        long j2 = this.W;
        aj2 aj2Var = this.S;
        long jG = j < j2 ? r66.g(j2, aj2Var, ws3Var.V) - (this.W - j) : r66.g(j, aj2Var, ws3Var.V);
        jd2 jd2Var = ws3Var.R;
        d62 d62Var = new d62();
        d62Var.b = e62Var.b;
        d62Var.c = e62Var.c;
        d62Var.a = jG;
        return jd2Var.p(new e62(d62Var));
    }

    @Override // defpackage.zr3
    public final long q() {
        ws3 ws3Var = this.R;
        return ws3Var.a(this, ws3Var.R.q());
    }

    @Override // defpackage.zr3
    public final void t(long j) {
        ws3 ws3Var = this.R;
        jd2 jd2Var = ws3Var.R;
        long j2 = this.W;
        aj2 aj2Var = this.S;
        jd2Var.t(j < j2 ? r66.g(j2, aj2Var, ws3Var.V) - (this.W - j) : r66.g(j, aj2Var, ws3Var.V));
    }
}
