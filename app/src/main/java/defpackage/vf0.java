package defpackage;

import android.content.Context;
import android.os.SystemClock;
import android.util.Pair;
import java.util.NoSuchElementException;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class vf0 {
    public static final z7 m = new z7(2);
    public final uf0 a;
    public final oy4 b;
    public final uy4 c;
    public final sf0 d;
    public final yb0 e;
    public final CopyOnWriteArraySet f;
    public mc1 g;
    public ky4 h;
    public o74 i;
    public Pair j;
    public int k;
    public int l;

    public vf0(pf0 pf0Var) {
        uf0 uf0Var = new uf0(this, (Context) pf0Var.S);
        this.a = uf0Var;
        yb0 yb0Var = (yb0) pf0Var.W;
        this.e = yb0Var;
        oy4 oy4Var = (oy4) pf0Var.T;
        this.b = oy4Var;
        oy4Var.k = yb0Var;
        this.c = new uy4(new m35(this, 19), oy4Var);
        sf0 sf0Var = (sf0) pf0Var.V;
        r26.h(sf0Var);
        this.d = sf0Var;
        CopyOnWriteArraySet copyOnWriteArraySet = new CopyOnWriteArraySet();
        this.f = copyOnWriteArraySet;
        this.l = 0;
        copyOnWriteArraySet.add(uf0Var);
    }

    public final void a(long j, long j2) throws q61 {
        if (this.k == 0) {
            uy4 uy4Var = this.c;
            vf0 vf0Var = (vf0) uy4Var.a.S;
            oy4 oy4Var = uy4Var.b;
            ka0 ka0Var = uy4Var.f;
            int i = ka0Var.b;
            if (i == 0) {
                return;
            }
            if (i == 0) {
                throw new NoSuchElementException();
            }
            long j3 = ((long[]) ka0Var.d)[ka0Var.a];
            Long l = (Long) uy4Var.e.f(j3);
            if (l != null && l.longValue() != uy4Var.i) {
                uy4Var.i = l.longValue();
                oy4Var.c(2);
            }
            int iA = uy4Var.b.a(j3, j, j2, uy4Var.i, false, uy4Var.c);
            if (iA != 0 && iA != 1) {
                if (iA != 2 && iA != 3 && iA != 4) {
                    if (iA != 5) {
                        throw new IllegalStateException(String.valueOf(iA));
                    }
                    return;
                }
                uy4Var.j = j3;
                ka0Var.c();
                for (uf0 uf0Var : vf0Var.f) {
                    uf0Var.i.execute(new tf0(uf0Var, uf0Var.h, 1));
                }
                r26.h(null);
                throw null;
            }
            uy4Var.j = j3;
            long jC = ka0Var.c();
            bz4 bz4Var = (bz4) uy4Var.d.f(jC);
            if (bz4Var != null && !bz4Var.equals(bz4.e) && !bz4Var.equals(uy4Var.h)) {
                uy4Var.h = bz4Var;
                lc1 lc1Var = new lc1();
                lc1Var.r = bz4Var.a;
                lc1Var.s = bz4Var.b;
                lc1Var.l = nl2.n("video/raw");
                vf0Var.g = new mc1(lc1Var);
                for (uf0 uf0Var2 : vf0Var.f) {
                    uf0Var2.i.execute(new tf0(uf0Var2, uf0Var2.h, bz4Var));
                }
            }
            boolean z = oy4Var.d != 3;
            oy4Var.d = 3;
            ((i74) oy4Var.k).getClass();
            oy4Var.f = lw4.Q(SystemClock.elapsedRealtime());
            if (z && vf0Var.j != null) {
                for (uf0 uf0Var3 : vf0Var.f) {
                    uf0Var3.i.execute(new tf0(uf0Var3, uf0Var3.h, 2));
                }
            }
            if (vf0Var.h != null) {
                mc1 mc1Var = vf0Var.g;
                mc1 mc1Var2 = mc1Var == null ? new mc1(new lc1()) : mc1Var;
                ky4 ky4Var = vf0Var.h;
                ((i74) vf0Var.e).getClass();
                ky4Var.d(jC, System.nanoTime(), mc1Var2, null);
            }
            r26.h(null);
            throw null;
        }
    }
}
