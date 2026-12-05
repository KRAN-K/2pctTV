package defpackage;

import android.content.Context;
import android.os.Looper;
import android.util.Pair;
import android.view.Surface;
import java.util.ArrayList;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class uf0 {
    public final Context a;
    public final int b;
    public final ArrayList c;
    public mc1 d;
    public long e;
    public boolean f;
    public long g;
    public zy4 h;
    public Executor i;
    public final /* synthetic */ vf0 j;

    public uf0(vf0 vf0Var, Context context) {
        this.j = vf0Var;
        this.a = context;
        this.b = lw4.M(context) ? 1 : 5;
        this.c = new ArrayList();
        this.e = -9223372036854775807L;
        this.h = zy4.Q;
        this.i = vf0.m;
    }

    public final void a(boolean z) {
        this.f = false;
        this.e = -9223372036854775807L;
        vf0 vf0Var = this.j;
        if (vf0Var.l == 1) {
            vf0Var.k++;
            vf0Var.c.a();
            o74 o74Var = vf0Var.i;
            r26.h(o74Var);
            o74Var.c(new d3(vf0Var, 25));
        }
        if (z) {
            oy4 oy4Var = vf0Var.b;
            ty4 ty4Var = oy4Var.b;
            ty4Var.m = 0L;
            ty4Var.p = -1L;
            ty4Var.n = -1L;
            oy4Var.g = -9223372036854775807L;
            oy4Var.e = -9223372036854775807L;
            oy4Var.c(1);
            oy4Var.h = -9223372036854775807L;
        }
    }

    public final void b(mc1 mc1Var) throws az4 {
        vf0 vf0Var = this.j;
        r26.g(vf0Var.l == 0);
        rc0 rc0Var = mc1Var.z;
        if (rc0Var == null || !rc0Var.d()) {
            rc0Var = rc0.h;
        }
        if (rc0Var.c != 7 || lw4.a < 34) {
        }
        yb0 yb0Var = vf0Var.e;
        Looper looperMyLooper = Looper.myLooper();
        r26.h(looperMyLooper);
        vf0Var.i = ((i74) yb0Var).a(looperMyLooper, null);
        try {
            sf0 sf0Var = vf0Var.d;
            qt1 qt1Var = st1.S;
            dj3 dj3Var = dj3.V;
            sf0Var.a();
            Pair pair = vf0Var.j;
            if (pair == null) {
                throw null;
            }
            int i = ((lw3) pair.second).a;
            throw null;
        } catch (ly4 e) {
            throw new az4(e, mc1Var);
        }
    }

    public final void c() {
        if (this.d == null) {
            return;
        }
        new ArrayList().addAll(this.c);
        mc1 mc1Var = this.d;
        mc1Var.getClass();
        r26.h(null);
        rc0 rc0Var = mc1Var.z;
        if (rc0Var == null || !rc0Var.d()) {
            rc0 rc0Var2 = rc0.h;
        }
        int i = mc1Var.s;
        int i2 = mc1Var.t;
        r26.b("width must be positive, but is: " + i, i > 0);
        r26.b("height must be positive, but is: " + i2, i2 > 0);
        throw null;
    }

    public final void d(long j, long j2) throws az4 {
        try {
            this.j.a(j, j2);
        } catch (q61 e) {
            mc1 mc1Var = this.d;
            if (mc1Var == null) {
                mc1Var = new mc1(new lc1());
            }
            throw new az4(e, mc1Var);
        }
    }

    public final void e(Surface surface, lw3 lw3Var) {
        vf0 vf0Var = this.j;
        Pair pair = vf0Var.j;
        if (pair != null && ((Surface) pair.first).equals(surface) && ((lw3) vf0Var.j.second).equals(lw3Var)) {
            return;
        }
        vf0Var.j = Pair.create(surface, lw3Var);
        int i = lw3Var.a;
    }
}
