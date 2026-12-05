package defpackage;

import android.os.Looper;
import android.view.Surface;
import android.view.SurfaceView;
import android.view.TextureView;
import java.util.ArrayDeque;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class cs implements sz2, im2 {
    public final /* synthetic */ int R;
    public final Object S;

    public /* synthetic */ cs(Object obj, int i) {
        this.R = i;
        this.S = obj;
    }

    @Override // defpackage.sz2
    public long A() {
        switch (this.R) {
            case 1:
                g71 g71Var = (g71) this;
                qb4 qb4VarB0 = g71Var.B0();
                if (qb4VarB0.isEmpty()) {
                    return -9223372036854775807L;
                }
                return lw4.e0(qb4VarB0.getWindow(g71Var.p0(), (pb4) this.S).m);
            default:
                return ((sz2) this.S).A();
        }
    }

    @Override // defpackage.sz2
    public void A0(List list) {
        switch (this.R) {
            case 1:
                ((g71) this).d0(Integer.MAX_VALUE, list);
                break;
            default:
                ((sz2) this.S).A0(list);
                break;
        }
    }

    @Override // defpackage.sz2
    public int B() {
        return ((sz2) this.S).B();
    }

    @Override // defpackage.sz2
    public qb4 B0() {
        return ((sz2) this.S).B0();
    }

    @Override // defpackage.sz2
    public void C(TextureView textureView) {
        ((sz2) this.S).C(textureView);
    }

    @Override // defpackage.sz2
    public boolean C0() {
        return ((sz2) this.S).C0();
    }

    @Override // defpackage.sz2
    public bz4 D() {
        return ((sz2) this.S).D();
    }

    @Override // defpackage.sz2
    public Looper D0() {
        return ((sz2) this.S).D0();
    }

    @Override // defpackage.sz2
    public void E() {
        switch (this.R) {
            case 1:
                Z0(6);
                break;
            default:
                ((sz2) this.S).E();
                break;
        }
    }

    @Override // defpackage.sz2
    public void E0() {
        ((sz2) this.S).E0();
    }

    @Override // defpackage.sz2
    public void F() {
        switch (this.R) {
            case 1:
                W0(((g71) this).p0(), -9223372036854775807L, false);
                break;
            default:
                ((sz2) this.S).F();
                break;
        }
    }

    @Override // defpackage.sz2
    public boolean F0() {
        return ((sz2) this.S).F0();
    }

    @Override // defpackage.sz2
    public ui G() {
        return ((sz2) this.S).G();
    }

    @Override // defpackage.sz2
    public jj4 G0() {
        return ((sz2) this.S).G0();
    }

    @Override // defpackage.sz2
    public void H(int i, boolean z) {
        ((sz2) this.S).H(i, z);
    }

    @Override // defpackage.sz2
    public long H0() {
        return ((sz2) this.S).H0();
    }

    @Override // defpackage.sz2
    public su0 I() {
        return ((sz2) this.S).I();
    }

    @Override // defpackage.sz2
    public void I0(int i) {
        ((sz2) this.S).I0(i);
    }

    @Override // defpackage.sz2
    public void J() {
        ((sz2) this.S).J();
    }

    @Override // defpackage.sz2
    public void J0() {
        int nextWindowIndex;
        switch (this.R) {
            case 1:
                g71 g71Var = (g71) this;
                if (g71Var.B0().isEmpty() || g71Var.m()) {
                    U0();
                } else if (S0()) {
                    qb4 qb4VarB0 = g71Var.B0();
                    if (qb4VarB0.isEmpty()) {
                        nextWindowIndex = -1;
                    } else {
                        int iP0 = g71Var.p0();
                        g71Var.F1();
                        int i = g71Var.x0;
                        if (i == 1) {
                            i = 0;
                        }
                        g71Var.F1();
                        nextWindowIndex = qb4VarB0.getNextWindowIndex(iP0, i, g71Var.y0);
                    }
                    if (nextWindowIndex == -1) {
                        U0();
                    } else if (nextWindowIndex != g71Var.p0()) {
                        W0(nextWindowIndex, -9223372036854775807L, false);
                    } else {
                        W0(g71Var.p0(), -9223372036854775807L, true);
                    }
                } else if (R0() && y0()) {
                    W0(g71Var.p0(), -9223372036854775807L, false);
                } else {
                    U0();
                }
                break;
            default:
                ((sz2) this.S).J0();
                break;
        }
    }

    @Override // defpackage.sz2
    public void K(int i, int i2) {
        ((sz2) this.S).K(i, i2);
    }

    @Override // defpackage.sz2
    public void K0() {
        switch (this.R) {
            case 1:
                g71 g71Var = (g71) this;
                g71Var.F1();
                Y0(12, g71Var.n0);
                break;
            default:
                ((sz2) this.S).K0();
                break;
        }
    }

    @Override // defpackage.sz2
    public void L(int i) {
        ((sz2) this.S).L(i);
    }

    @Override // defpackage.sz2
    public void L0(TextureView textureView) {
        ((sz2) this.S).L0(textureView);
    }

    @Override // defpackage.sz2
    public int M() {
        return ((sz2) this.S).M();
    }

    @Override // defpackage.sz2
    public void M0() {
        switch (this.R) {
            case 1:
                g71 g71Var = (g71) this;
                g71Var.F1();
                Y0(11, -g71Var.m0);
                break;
            default:
                ((sz2) this.S).M0();
                break;
        }
    }

    @Override // defpackage.sz2
    public void N(SurfaceView surfaceView) {
        ((sz2) this.S).N(surfaceView);
    }

    @Override // defpackage.sz2
    public bd2 N0() {
        return ((sz2) this.S).N0();
    }

    @Override // defpackage.sz2
    public void O(jj4 jj4Var) {
        ((sz2) this.S).O(jj4Var);
    }

    @Override // defpackage.sz2
    public void O0(List list) {
        ((sz2) this.S).O0(list);
    }

    @Override // defpackage.sz2
    public boolean P() {
        switch (this.R) {
            case 1:
                return true;
            default:
                return ((sz2) this.S).P();
        }
    }

    @Override // defpackage.sz2
    public long P0() {
        return ((sz2) this.S).P0();
    }

    @Override // defpackage.sz2
    public void Q(int i) {
        switch (this.R) {
            case 1:
                ((g71) this).T(i, i + 1);
                break;
            default:
                ((sz2) this.S).Q(i);
                break;
        }
    }

    @Override // defpackage.sz2
    public long Q0() {
        return ((sz2) this.S).Q0();
    }

    @Override // defpackage.sz2
    public int R() {
        switch (this.R) {
            case 1:
                return ((g71) this).B0().getWindowCount();
            default:
                return ((sz2) this.S).R();
        }
    }

    @Override // defpackage.sz2
    public boolean R0() {
        switch (this.R) {
            case 1:
                g71 g71Var = (g71) this;
                qb4 qb4VarB0 = g71Var.B0();
                return !qb4VarB0.isEmpty() && qb4VarB0.getWindow(g71Var.p0(), (pb4) this.S).a();
            default:
                return ((sz2) this.S).R0();
        }
    }

    @Override // defpackage.im2
    public hm2 S(r74 r74Var) {
        return new iy((z91) this.S, 2);
    }

    public boolean S0() {
        int nextWindowIndex;
        g71 g71Var = (g71) this;
        qb4 qb4VarB0 = g71Var.B0();
        if (qb4VarB0.isEmpty()) {
            nextWindowIndex = -1;
        } else {
            int iP0 = g71Var.p0();
            g71Var.F1();
            int i = g71Var.x0;
            if (i == 1) {
                i = 0;
            }
            g71Var.F1();
            nextWindowIndex = qb4VarB0.getNextWindowIndex(iP0, i, g71Var.y0);
        }
        return nextWindowIndex != -1;
    }

    @Override // defpackage.sz2
    public void T(int i, int i2) {
        ((sz2) this.S).T(i, i2);
    }

    public boolean T0() {
        int previousWindowIndex;
        g71 g71Var = (g71) this;
        qb4 qb4VarB0 = g71Var.B0();
        if (qb4VarB0.isEmpty()) {
            previousWindowIndex = -1;
        } else {
            int iP0 = g71Var.p0();
            g71Var.F1();
            int i = g71Var.x0;
            if (i == 1) {
                i = 0;
            }
            g71Var.F1();
            previousWindowIndex = qb4VarB0.getPreviousWindowIndex(iP0, i, g71Var.y0);
        }
        return previousWindowIndex != -1;
    }

    @Override // defpackage.sz2
    public void U(float f) {
        ((sz2) this.S).U(f);
    }

    public void U0() {
        ((g71) this).F1();
    }

    @Override // defpackage.sz2
    public void V() {
        switch (this.R) {
            case 1:
                g71 g71Var = (g71) this;
                if (g71Var.B0().isEmpty() || g71Var.m()) {
                    U0();
                } else {
                    boolean zT0 = T0();
                    if (!R0() || f0()) {
                        if (zT0) {
                            long jP0 = g71Var.P0();
                            g71Var.F1();
                            if (jP0 <= g71Var.o0) {
                                Z0(7);
                            }
                        }
                        X0(7, 0L);
                    } else if (!zT0) {
                        U0();
                    } else {
                        Z0(7);
                    }
                }
                break;
            default:
                ((sz2) this.S).V();
                break;
        }
    }

    public void V0(j83 j83Var) {
        ArrayDeque arrayDeque = (ArrayDeque) this.S;
        if (arrayDeque.size() < 20) {
            arrayDeque.offer(j83Var);
        }
    }

    @Override // defpackage.sz2
    public void W(tc2 tc2Var, int i) {
        switch (this.R) {
            case 1:
                g71 g71Var = (g71) this;
                g71Var.u0(st1.q(tc2Var), i, i + 1);
                break;
            default:
                ((sz2) this.S).W(tc2Var, i);
                break;
        }
    }

    public abstract void W0(int i, long j, boolean z);

    @Override // defpackage.sz2
    public void X(List list, int i, long j) {
        ((sz2) this.S).X(list, i, j);
    }

    public void X0(int i, long j) {
        W0(((g71) this).p0(), j, false);
    }

    @Override // defpackage.sz2
    public ez2 Y() {
        return ((sz2) this.S).Y();
    }

    public void Y0(int i, long j) {
        g71 g71Var = (g71) this;
        long jP0 = g71Var.P0() + j;
        long duration = g71Var.getDuration();
        if (duration != -9223372036854775807L) {
            jP0 = Math.min(jP0, duration);
        }
        X0(i, Math.max(jP0, 0L));
    }

    @Override // defpackage.sz2
    public void Z(boolean z) {
        ((sz2) this.S).Z(z);
    }

    public void Z0(int i) {
        int previousWindowIndex;
        g71 g71Var = (g71) this;
        qb4 qb4VarB0 = g71Var.B0();
        if (qb4VarB0.isEmpty()) {
            previousWindowIndex = -1;
        } else {
            int iP0 = g71Var.p0();
            g71Var.F1();
            int i2 = g71Var.x0;
            if (i2 == 1) {
                i2 = 0;
            }
            g71Var.F1();
            previousWindowIndex = qb4VarB0.getPreviousWindowIndex(iP0, i2, g71Var.y0);
        }
        if (previousWindowIndex == -1) {
            U0();
        } else if (previousWindowIndex == g71Var.p0()) {
            W0(g71Var.p0(), -9223372036854775807L, true);
        } else {
            W0(previousWindowIndex, -9223372036854775807L, false);
        }
    }

    @Override // defpackage.sz2
    public void a() {
        ((sz2) this.S).a();
    }

    @Override // defpackage.sz2
    public void a0(int i) {
        switch (this.R) {
            case 1:
                W0(i, -9223372036854775807L, false);
                break;
            default:
                ((sz2) this.S).a0(i);
                break;
        }
    }

    public abstract qa5 a1(qa5 qa5Var);

    @Override // defpackage.sz2
    public void b(gz2 gz2Var) {
        ((sz2) this.S).b(gz2Var);
    }

    @Override // defpackage.sz2
    public long b0() {
        return ((sz2) this.S).b0();
    }

    public abstract qa5 b1(va5 va5Var);

    @Override // defpackage.sz2
    public void c(long j) {
        switch (this.R) {
            case 1:
                X0(5, j);
                break;
            default:
                ((sz2) this.S).c(j);
                break;
        }
    }

    @Override // defpackage.sz2
    public long c0() {
        return ((sz2) this.S).c0();
    }

    public Map c1() {
        return Collections.EMPTY_MAP;
    }

    @Override // defpackage.sz2
    public void d(float f) {
        switch (this.R) {
            case 1:
                g71 g71Var = (g71) this;
                g71Var.b(new gz2(f, g71Var.j().b));
                break;
            default:
                ((sz2) this.S).d(f);
                break;
        }
    }

    @Override // defpackage.sz2
    public void d0(int i, List list) {
        ((sz2) this.S).d0(i, list);
    }

    public abstract void d1(qa5 qa5Var);

    @Override // defpackage.sz2
    public int e() {
        return ((sz2) this.S).e();
    }

    @Override // defpackage.sz2
    public long e0() {
        return ((sz2) this.S).e0();
    }

    @Override // defpackage.sz2
    public void f() {
        switch (this.R) {
            case 1:
                ((g71) this).Z(true);
                break;
            default:
                ((sz2) this.S).f();
                break;
        }
    }

    @Override // defpackage.sz2
    public boolean f0() {
        switch (this.R) {
            case 1:
                g71 g71Var = (g71) this;
                qb4 qb4VarB0 = g71Var.B0();
                return !qb4VarB0.isEmpty() && qb4VarB0.getWindow(g71Var.p0(), (pb4) this.S).h;
            default:
                return ((sz2) this.S).f0();
        }
    }

    @Override // defpackage.sz2
    public void g(int i) {
        ((sz2) this.S).g(i);
    }

    @Override // defpackage.sz2
    public void g0() {
        int nextWindowIndex;
        switch (this.R) {
            case 1:
                g71 g71Var = (g71) this;
                qb4 qb4VarB0 = g71Var.B0();
                if (qb4VarB0.isEmpty()) {
                    nextWindowIndex = -1;
                } else {
                    int iP0 = g71Var.p0();
                    g71Var.F1();
                    int i = g71Var.x0;
                    if (i == 1) {
                        i = 0;
                    }
                    g71Var.F1();
                    nextWindowIndex = qb4VarB0.getNextWindowIndex(iP0, i, g71Var.y0);
                }
                if (nextWindowIndex == -1) {
                    U0();
                } else if (nextWindowIndex != g71Var.p0()) {
                    W0(nextWindowIndex, -9223372036854775807L, false);
                } else {
                    W0(g71Var.p0(), -9223372036854775807L, true);
                }
                break;
            default:
                ((sz2) this.S).g0();
                break;
        }
    }

    @Override // defpackage.sz2
    public long getDuration() {
        return ((sz2) this.S).getDuration();
    }

    @Override // defpackage.sz2
    public float getVolume() {
        return ((sz2) this.S).getVolume();
    }

    @Override // defpackage.sz2
    public boolean h() {
        return ((sz2) this.S).h();
    }

    @Override // defpackage.sz2
    public void h0(int i) {
        ((sz2) this.S).h0(i);
    }

    @Override // defpackage.sz2
    public int i() {
        return ((sz2) this.S).i();
    }

    @Override // defpackage.sz2
    public mj4 i0() {
        return ((sz2) this.S).i0();
    }

    @Override // defpackage.sz2
    public gz2 j() {
        return ((sz2) this.S).j();
    }

    @Override // defpackage.sz2
    public bd2 j0() {
        return ((sz2) this.S).j0();
    }

    @Override // defpackage.sz2
    public int k() {
        return ((sz2) this.S).k();
    }

    @Override // defpackage.sz2
    public boolean k0() {
        switch (this.R) {
            case 1:
                g71 g71Var = (g71) this;
                return g71Var.e() == 3 && g71Var.s() && g71Var.z0() == 0;
            default:
                return ((sz2) this.S).k0();
        }
    }

    @Override // defpackage.sz2
    public void l(Surface surface) {
        ((sz2) this.S).l(surface);
    }

    @Override // defpackage.sz2
    public il0 l0() {
        return ((sz2) this.S).l0();
    }

    @Override // defpackage.sz2
    public boolean m() {
        return ((sz2) this.S).m();
    }

    @Override // defpackage.sz2
    public void m0(ui uiVar, boolean z) {
        ((sz2) this.S).m0(uiVar, z);
    }

    @Override // defpackage.sz2
    public long n() {
        switch (this.R) {
            case 1:
                pb4 pb4Var = (pb4) this.S;
                g71 g71Var = (g71) this;
                qb4 qb4VarB0 = g71Var.B0();
                if (qb4VarB0.isEmpty() || qb4VarB0.getWindow(g71Var.p0(), pb4Var).f == -9223372036854775807L) {
                    return -9223372036854775807L;
                }
                return (lw4.x(pb4Var.g) - pb4Var.f) - g71Var.c0();
            default:
                return ((sz2) this.S).n();
        }
    }

    @Override // defpackage.sz2
    public void n0(bd2 bd2Var) {
        ((sz2) this.S).n0(bd2Var);
    }

    @Override // defpackage.sz2
    public long o() {
        return ((sz2) this.S).o();
    }

    @Override // defpackage.sz2
    public int o0() {
        return ((sz2) this.S).o0();
    }

    @Override // defpackage.sz2
    public void p(int i, long j) {
        switch (this.R) {
            case 1:
                W0(i, j, false);
                break;
            default:
                ((sz2) this.S).p(i, j);
                break;
        }
    }

    @Override // defpackage.sz2
    public int p0() {
        return ((sz2) this.S).p0();
    }

    @Override // defpackage.sz2
    public void pause() {
        switch (this.R) {
            case 1:
                ((g71) this).Z(false);
                break;
            default:
                ((sz2) this.S).pause();
                break;
        }
    }

    @Override // defpackage.sz2
    public oz2 q() {
        return ((sz2) this.S).q();
    }

    @Override // defpackage.sz2
    public boolean q0(int i) {
        switch (this.R) {
            case 1:
                g71 g71Var = (g71) this;
                g71Var.F1();
                return g71Var.D0.a(i);
            default:
                return ((sz2) this.S).q0(i);
        }
    }

    @Override // defpackage.sz2
    public void r(tc2 tc2Var, long j) {
        switch (this.R) {
            case 1:
                ((g71) this).X(st1.q(tc2Var), 0, j);
                break;
            default:
                ((sz2) this.S).r(tc2Var, j);
                break;
        }
    }

    @Override // defpackage.sz2
    public void r0(boolean z) {
        ((sz2) this.S).r0(z);
    }

    @Override // defpackage.sz2
    public boolean s() {
        return ((sz2) this.S).s();
    }

    @Override // defpackage.sz2
    public void s0(qz2 qz2Var) {
        ((sz2) this.S).s0(new vc1(this, qz2Var));
    }

    @Override // defpackage.sz2
    public void stop() {
        ((sz2) this.S).stop();
    }

    @Override // defpackage.sz2
    public void t() {
        switch (this.R) {
            case 1:
                ((g71) this).T(0, Integer.MAX_VALUE);
                break;
            default:
                ((sz2) this.S).t();
                break;
        }
    }

    @Override // defpackage.sz2
    public void t0(tc2 tc2Var) {
        switch (this.R) {
            case 1:
                ((g71) this).O0(st1.q(tc2Var));
                break;
            default:
                ((sz2) this.S).t0(tc2Var);
                break;
        }
    }

    @Override // defpackage.sz2
    public tc2 u() {
        switch (this.R) {
            case 1:
                g71 g71Var = (g71) this;
                qb4 qb4VarB0 = g71Var.B0();
                if (qb4VarB0.isEmpty()) {
                    return null;
                }
                return qb4VarB0.getWindow(g71Var.p0(), (pb4) this.S).c;
            default:
                return ((sz2) this.S).u();
        }
    }

    @Override // defpackage.sz2
    public void u0(List list, int i, int i2) {
        ((sz2) this.S).u0(list, i, i2);
    }

    @Override // defpackage.sz2
    public void v(boolean z) {
        ((sz2) this.S).v(z);
    }

    @Override // defpackage.sz2
    public void v0(SurfaceView surfaceView) {
        ((sz2) this.S).v0(surfaceView);
    }

    @Override // defpackage.sz2
    public int w() {
        switch (this.R) {
            case 1:
                g71 g71Var = (g71) this;
                long jE0 = g71Var.e0();
                long duration = g71Var.getDuration();
                if (jE0 == -9223372036854775807L || duration == -9223372036854775807L) {
                    return 0;
                }
                if (duration == 0) {
                    return 100;
                }
                return lw4.h((int) ((jE0 * 100) / duration), 0, 100);
            default:
                return ((sz2) this.S).w();
        }
    }

    @Override // defpackage.sz2
    public void w0(int i, int i2) {
        switch (this.R) {
            case 1:
                if (i != i2) {
                    ((g71) this).x0(i, i + 1, i2);
                }
                break;
            default:
                ((sz2) this.S).w0(i, i2);
                break;
        }
    }

    @Override // defpackage.sz2
    public tc2 x(int i) {
        switch (this.R) {
            case 1:
                return ((g71) this).B0().getWindow(i, (pb4) this.S).c;
            default:
                return ((sz2) this.S).x(i);
        }
    }

    @Override // defpackage.sz2
    public void x0(int i, int i2, int i3) {
        ((sz2) this.S).x0(i, i2, i3);
    }

    @Override // defpackage.sz2
    public long y() {
        return ((sz2) this.S).y();
    }

    @Override // defpackage.sz2
    public boolean y0() {
        switch (this.R) {
            case 1:
                g71 g71Var = (g71) this;
                qb4 qb4VarB0 = g71Var.B0();
                return !qb4VarB0.isEmpty() && qb4VarB0.getWindow(g71Var.p0(), (pb4) this.S).i;
            default:
                return ((sz2) this.S).y0();
        }
    }

    @Override // defpackage.sz2
    public void z(qz2 qz2Var) {
        ((sz2) this.S).z(new vc1(this, qz2Var));
    }

    @Override // defpackage.sz2
    public int z0() {
        return ((sz2) this.S).z0();
    }

    public cs(int i) {
        this.R = i;
        switch (i) {
            case 1:
                this.S = new pb4();
                break;
            default:
                char[] cArr = jw4.a;
                this.S = new ArrayDeque(20);
                break;
        }
    }
}
