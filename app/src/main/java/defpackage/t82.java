package defpackage;

import android.os.SystemClock;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class t82 implements jd2, id2 {
    public final aj2 R;
    public final long S;
    public final p9 T;
    public cj2 U;
    public jd2 V;
    public id2 W;
    public k65 X;
    public boolean Y;
    public long Z = -9223372036854775807L;

    public t82(aj2 aj2Var, p9 p9Var, long j) {
        this.R = aj2Var;
        this.T = p9Var;
        this.S = j;
    }

    public final void a(aj2 aj2Var) {
        long j = this.Z;
        if (j == -9223372036854775807L) {
            j = this.S;
        }
        cj2 cj2Var = this.U;
        cj2Var.getClass();
        jd2 jd2VarCreatePeriod = cj2Var.createPeriod(aj2Var, this.T, j);
        this.V = jd2VarCreatePeriod;
        if (this.W != null) {
            jd2VarCreatePeriod.n(this, j);
        }
    }

    public final void b() {
        if (this.V != null) {
            cj2 cj2Var = this.U;
            cj2Var.getClass();
            cj2Var.releasePeriod(this.V);
        }
    }

    @Override // defpackage.jd2
    public final long c(p71[] p71VarArr, boolean[] zArr, no3[] no3VarArr, boolean[] zArr2, long j) {
        long j2 = this.Z;
        long j3 = (j2 == -9223372036854775807L || j != this.S) ? j : j2;
        this.Z = -9223372036854775807L;
        jd2 jd2Var = this.V;
        int i = lw4.a;
        return jd2Var.c(p71VarArr, zArr, no3VarArr, zArr2, j3);
    }

    @Override // defpackage.zr3
    public final long d() {
        jd2 jd2Var = this.V;
        int i = lw4.a;
        return jd2Var.d();
    }

    @Override // defpackage.jd2
    public final long e(long j, wq3 wq3Var) {
        jd2 jd2Var = this.V;
        int i = lw4.a;
        return jd2Var.e(j, wq3Var);
    }

    @Override // defpackage.id2
    public final void f(jd2 jd2Var) {
        id2 id2Var = this.W;
        int i = lw4.a;
        id2Var.f(this);
        k65 k65Var = this.X;
        if (k65Var != null) {
            ((u8) k65Var.T).Y.post(new g(k65Var, this.R, 4));
        }
    }

    @Override // defpackage.jd2
    public final void g() throws IOException {
        try {
            jd2 jd2Var = this.V;
            if (jd2Var != null) {
                jd2Var.g();
                return;
            }
            cj2 cj2Var = this.U;
            if (cj2Var != null) {
                cj2Var.maybeThrowSourceInfoRefreshError();
            }
        } catch (IOException e) {
            k65 k65Var = this.X;
            if (k65Var == null) {
                throw e;
            }
            if (this.Y) {
                return;
            }
            this.Y = true;
            u8 u8Var = (u8) k65Var.T;
            aj2 aj2Var = this.R;
            fj2 fj2VarCreateEventDispatcher = u8Var.createEventDispatcher(aj2Var);
            long andIncrement = r52.f.getAndIncrement();
            oc2 oc2Var = ((tc2) k65Var.S).b;
            oc2Var.getClass();
            in0 in0Var = new in0(oc2Var.a);
            SystemClock.elapsedRealtime();
            fj2VarCreateEventDispatcher.h(new r52(andIncrement, in0Var), 6, new r8(e), true);
            u8Var.Y.post(new q7(k65Var, aj2Var, e, 2));
        }
    }

    @Override // defpackage.zr3
    public final boolean h() {
        jd2 jd2Var = this.V;
        return jd2Var != null && jd2Var.h();
    }

    @Override // defpackage.jd2
    public final long i(long j) {
        jd2 jd2Var = this.V;
        int i = lw4.a;
        return jd2Var.i(j);
    }

    @Override // defpackage.jd2
    public final void j(long j) {
        jd2 jd2Var = this.V;
        int i = lw4.a;
        jd2Var.j(j);
    }

    public final void k(cj2 cj2Var) {
        r26.g(this.U == null);
        this.U = cj2Var;
    }

    @Override // defpackage.jd2
    public final long m() {
        jd2 jd2Var = this.V;
        int i = lw4.a;
        return jd2Var.m();
    }

    @Override // defpackage.jd2
    public final void n(id2 id2Var, long j) {
        this.W = id2Var;
        jd2 jd2Var = this.V;
        if (jd2Var != null) {
            long j2 = this.Z;
            if (j2 == -9223372036854775807L) {
                j2 = this.S;
            }
            jd2Var.n(this, j2);
        }
    }

    @Override // defpackage.jd2
    public final bj4 o() {
        jd2 jd2Var = this.V;
        int i = lw4.a;
        return jd2Var.o();
    }

    @Override // defpackage.zr3
    public final boolean p(e62 e62Var) {
        jd2 jd2Var = this.V;
        return jd2Var != null && jd2Var.p(e62Var);
    }

    @Override // defpackage.zr3
    public final long q() {
        jd2 jd2Var = this.V;
        int i = lw4.a;
        return jd2Var.q();
    }

    @Override // defpackage.yr3
    public final void s(zr3 zr3Var) {
        id2 id2Var = this.W;
        int i = lw4.a;
        id2Var.s(this);
    }

    @Override // defpackage.zr3
    public final void t(long j) {
        jd2 jd2Var = this.V;
        int i = lw4.a;
        jd2Var.t(j);
    }
}
