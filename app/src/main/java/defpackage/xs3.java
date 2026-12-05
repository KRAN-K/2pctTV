package defpackage;

import android.os.Handler;
import android.util.Pair;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class xs3 extends fs implements bj2, gj2, ry0 {
    public final cj2 R;
    public final ss3 V;
    public Handler W;
    public ws3 X;
    public final ng S = new ng();
    public ut1 Y = ij3.X;
    public final fj2 T = createEventDispatcher(null);
    public final qy0 U = createDrmEventDispatcher(null);

    public xs3(cj2 cj2Var, ss3 ss3Var) {
        this.R = cj2Var;
        this.V = ss3Var;
    }

    public static long h(ts3 ts3Var, d7 d7Var) {
        aj2 aj2Var = ts3Var.S;
        if (aj2Var.b()) {
            c7 c7VarB = d7Var.b(aj2Var.b);
            if (c7VarB.b == -1) {
                return 0L;
            }
            return c7VarB.g[aj2Var.c];
        }
        int i = aj2Var.e;
        if (i != -1) {
            long j = d7Var.b(i).a;
            if (j != Long.MIN_VALUE) {
                return j;
            }
        }
        return Long.MAX_VALUE;
    }

    public static xc2 l(ts3 ts3Var, xc2 xc2Var, d7 d7Var) {
        return new xc2(xc2Var.a, xc2Var.b, xc2Var.c, xc2Var.d, xc2Var.e, n(xc2Var.f, ts3Var, d7Var), n(xc2Var.g, ts3Var, d7Var));
    }

    public static long n(long j, ts3 ts3Var, d7 d7Var) {
        if (j == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        long jQ = lw4.Q(j);
        aj2 aj2Var = ts3Var.S;
        return lw4.e0(aj2Var.b() ? r66.e(aj2Var.b, aj2Var.c, jQ, d7Var) : r66.f(jQ, -1, d7Var));
    }

    @Override // defpackage.ry0
    public final void a(int i, aj2 aj2Var, Exception exc) {
        ts3 ts3VarP = p(aj2Var, null, false);
        if (ts3VarP == null) {
            this.U.d(exc);
        } else {
            ts3VarP.U.d(exc);
        }
    }

    @Override // defpackage.bj2
    public final void b(fs fsVar, qb4 qb4Var) {
        ss3 ss3Var = this.V;
        if ((ss3Var == null || !ss3Var.onAdPlaybackStateUpdateRequested(qb4Var)) && !this.Y.isEmpty()) {
            refreshSourceInfo(new vs3(qb4Var, this.Y));
        }
    }

    @Override // defpackage.gj2
    public final void c(int i, aj2 aj2Var, xc2 xc2Var) {
        int i2;
        String str;
        ts3 ts3VarP = p(aj2Var, xc2Var, false);
        if (ts3VarP == null) {
            this.T.b(xc2Var);
            return;
        }
        ws3 ws3Var = ts3VarP.R;
        mc1 mc1Var = xc2Var.c;
        if (mc1Var == null) {
            i2 = -1;
            break;
        }
        i2 = 0;
        loop0: while (true) {
            p71[] p71VarArr = ws3Var.Z;
            if (i2 >= p71VarArr.length) {
                i2 = -1;
                break;
            }
            p71 p71Var = p71VarArr[i2];
            if (p71Var != null) {
                aj4 aj4VarC = p71Var.c();
                boolean z = xc2Var.b == 0 && aj4VarC.equals(ws3Var.R.o().a(0));
                for (int i3 = 0; i3 < aj4VarC.a; i3++) {
                    mc1 mc1Var2 = aj4VarC.d[i3];
                    if (mc1Var2.equals(mc1Var) || (z && (str = mc1Var2.a) != null && str.equals(mc1Var.a))) {
                        break loop0;
                    }
                }
            }
            i2++;
        }
        if (i2 != -1) {
            ws3Var.b0[i2] = xc2Var;
            ts3VarP.X[i2] = true;
        }
        fj2 fj2Var = ts3VarP.T;
        d7 d7Var = (d7) this.Y.get(ts3VarP.S.a);
        d7Var.getClass();
        fj2Var.b(l(ts3VarP, xc2Var, d7Var));
    }

    @Override // defpackage.cj2
    public final boolean canUpdateMediaItem(tc2 tc2Var) {
        return this.R.canUpdateMediaItem(tc2Var);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0065  */
    @Override // defpackage.cj2
    public final jd2 createPeriod(aj2 aj2Var, p9 p9Var, long j) {
        ws3 ws3Var;
        Long lValueOf = Long.valueOf(aj2Var.d);
        Object obj = aj2Var.a;
        Pair pair = new Pair(lValueOf, obj);
        ws3 ws3Var2 = this.X;
        cj2 cj2Var = this.R;
        ng ngVar = this.S;
        ws3 ws3Var3 = null;
        boolean z = false;
        if (ws3Var2 != null) {
            if (ws3Var2.U.equals(obj)) {
                ws3Var = this.X;
                ngVar.g(pair, ws3Var);
                z = true;
            } else {
                this.X.b(cj2Var);
                ws3Var = null;
            }
            this.X = null;
            ws3Var3 = ws3Var;
        }
        if (ws3Var3 == null) {
            ws3Var3 = (ws3) ft4.f(ngVar.f(pair));
            if (ws3Var3 != null) {
                ts3 ts3Var = (ts3) ft4.e(ws3Var3.S);
                if (r66.g(j, aj2Var, ws3Var3.V) != r66.g(h(ts3Var, ws3Var3.V), ts3Var.S, ws3Var3.V)) {
                    d7 d7Var = (d7) this.Y.get(obj);
                    d7Var.getClass();
                    ws3Var3 = new ws3(cj2Var.createPeriod(new aj2(obj, aj2Var.d), p9Var, r66.g(j, aj2Var, d7Var)), obj, d7Var);
                    ngVar.g(pair, ws3Var3);
                }
            } else {
                d7 d7Var2 = (d7) this.Y.get(obj);
                d7Var2.getClass();
                ws3Var3 = new ws3(cj2Var.createPeriod(new aj2(obj, aj2Var.d), p9Var, r66.g(j, aj2Var, d7Var2)), obj, d7Var2);
                ngVar.g(pair, ws3Var3);
            }
        }
        ts3 ts3Var2 = new ts3(ws3Var3, aj2Var, createEventDispatcher(aj2Var), createDrmEventDispatcher(aj2Var));
        ws3Var3.S.add(ts3Var2);
        if (z && ws3Var3.Z.length > 0) {
            ts3Var2.i(j);
        }
        return ts3Var2;
    }

    @Override // defpackage.gj2
    public final void d(int i, aj2 aj2Var, xc2 xc2Var) {
        ts3 ts3VarP = p(aj2Var, xc2Var, false);
        if (ts3VarP == null) {
            this.T.l(xc2Var);
            return;
        }
        fj2 fj2Var = ts3VarP.T;
        d7 d7Var = (d7) this.Y.get(ts3VarP.S.a);
        d7Var.getClass();
        fj2Var.l(l(ts3VarP, xc2Var, d7Var));
    }

    @Override // defpackage.fs
    public final void disableInternal() {
        ws3 ws3Var = this.X;
        cj2 cj2Var = this.R;
        if (ws3Var != null) {
            ws3Var.b(cj2Var);
            this.X = null;
        }
        cj2Var.disable(this);
    }

    @Override // defpackage.ry0
    public final void e(int i, aj2 aj2Var, int i2) {
        ts3 ts3VarP = p(aj2Var, null, true);
        if (ts3VarP == null) {
            this.U.c(i2);
        } else {
            ts3VarP.U.c(i2);
        }
    }

    @Override // defpackage.fs
    public final void enableInternal() {
        this.R.enable(this);
    }

    @Override // defpackage.gj2
    public final void f(int i, aj2 aj2Var, r52 r52Var, xc2 xc2Var) {
        ts3 ts3VarP = p(aj2Var, xc2Var, true);
        if (ts3VarP == null) {
            this.T.k(r52Var, xc2Var);
            return;
        }
        ts3VarP.R.T.put(Long.valueOf(r52Var.a), Pair.create(r52Var, xc2Var));
        fj2 fj2Var = ts3VarP.T;
        d7 d7Var = (d7) this.Y.get(ts3VarP.S.a);
        d7Var.getClass();
        fj2Var.k(r52Var, l(ts3VarP, xc2Var, d7Var));
    }

    @Override // defpackage.gj2
    public final void g(int i, aj2 aj2Var, r52 r52Var, xc2 xc2Var) {
        ts3 ts3VarP = p(aj2Var, xc2Var, true);
        if (ts3VarP == null) {
            this.T.d(r52Var, xc2Var);
            return;
        }
        ts3VarP.R.T.remove(Long.valueOf(r52Var.a));
        fj2 fj2Var = ts3VarP.T;
        d7 d7Var = (d7) this.Y.get(ts3VarP.S.a);
        d7Var.getClass();
        fj2Var.d(r52Var, l(ts3VarP, xc2Var, d7Var));
    }

    @Override // defpackage.cj2
    public final tc2 getMediaItem() {
        return this.R.getMediaItem();
    }

    @Override // defpackage.gj2
    public final void i(int i, aj2 aj2Var, r52 r52Var, xc2 xc2Var) {
        ts3 ts3VarP = p(aj2Var, xc2Var, true);
        if (ts3VarP == null) {
            this.T.f(r52Var, xc2Var);
            return;
        }
        ts3VarP.R.T.remove(Long.valueOf(r52Var.a));
        fj2 fj2Var = ts3VarP.T;
        d7 d7Var = (d7) this.Y.get(ts3VarP.S.a);
        d7Var.getClass();
        fj2Var.f(r52Var, l(ts3VarP, xc2Var, d7Var));
    }

    @Override // defpackage.gj2
    public final void j(int i, aj2 aj2Var, r52 r52Var, xc2 xc2Var, IOException iOException, boolean z) {
        ts3 ts3VarP = p(aj2Var, xc2Var, true);
        if (ts3VarP == null) {
            this.T.i(r52Var, xc2Var, iOException, z);
            return;
        }
        if (z) {
            ts3VarP.R.T.remove(Long.valueOf(r52Var.a));
        }
        fj2 fj2Var = ts3VarP.T;
        d7 d7Var = (d7) this.Y.get(ts3VarP.S.a);
        d7Var.getClass();
        fj2Var.i(r52Var, l(ts3VarP, xc2Var, d7Var), iOException, z);
    }

    @Override // defpackage.ry0
    public final void k(int i, aj2 aj2Var) {
        ts3 ts3VarP = p(aj2Var, null, false);
        if (ts3VarP == null) {
            this.U.b();
        } else {
            ts3VarP.U.b();
        }
    }

    @Override // defpackage.ry0
    public final void m(int i, aj2 aj2Var) {
        ts3 ts3VarP = p(aj2Var, null, false);
        if (ts3VarP == null) {
            this.U.a();
        } else {
            ts3VarP.U.a();
        }
    }

    @Override // defpackage.cj2
    public final void maybeThrowSourceInfoRefreshError() {
        this.R.maybeThrowSourceInfoRefreshError();
    }

    @Override // defpackage.ry0
    public final void o(int i, aj2 aj2Var) {
        ts3 ts3VarP = p(aj2Var, null, false);
        if (ts3VarP == null) {
            this.U.e();
        } else {
            ts3VarP.U.e();
        }
    }

    /* JADX WARN: Code duplicated, block: B:33:0x008e A[EDGE_INSN: B:33:0x008e->B:34:0x008f BREAK  A[LOOP:1: B:22:0x005d->B:32:0x008b]] */
    public final ts3 p(aj2 aj2Var, xc2 xc2Var, boolean z) {
        ts3 ts3Var;
        if (aj2Var != null) {
            List listF = this.S.f(new Pair(Long.valueOf(aj2Var.d), aj2Var.a));
            if (!listF.isEmpty()) {
                if (z) {
                    ws3 ws3Var = (ws3) ft4.e(listF);
                    ts3 ts3Var2 = ws3Var.W;
                    return ts3Var2 != null ? ts3Var2 : (ts3) ft4.e(ws3Var.S);
                }
                int i = 0;
                while (true) {
                    s1 s1Var = (s1) listF;
                    if (i >= s1Var.size()) {
                        return (ts3) ((ws3) s1Var.get(0)).S.get(0);
                    }
                    ws3 ws3Var2 = (ws3) s1Var.get(i);
                    ArrayList arrayList = ws3Var2.S;
                    if (xc2Var == null) {
                        ts3Var = null;
                        break;
                    }
                    long j = xc2Var.f;
                    if (j == -9223372036854775807L) {
                        ts3Var = null;
                        break;
                    }
                    int i2 = 0;
                    while (true) {
                        if (i2 >= arrayList.size()) {
                            ts3Var = null;
                            break;
                        }
                        ts3Var = (ts3) arrayList.get(i2);
                        if (ts3Var.Y) {
                            long jD = r66.d(lw4.Q(j), ts3Var.S, ws3Var2.V);
                            long jH = h(ts3Var, ws3Var2.V);
                            if (jD >= 0 && jD < jH) {
                                break;
                            }
                        }
                        i2++;
                    }
                    if (ts3Var != null) {
                        return ts3Var;
                    }
                    i++;
                }
            }
        }
        return null;
    }

    @Override // defpackage.fs
    public final void prepareSourceInternal(pj4 pj4Var) {
        Handler handlerL = lw4.l(null);
        synchronized (this) {
            this.W = handlerL;
        }
        this.R.addEventListener(handlerL, this);
        this.R.addDrmEventListener(handlerL, this);
        this.R.prepareSource(this, pj4Var, getPlayerId());
    }

    @Override // defpackage.cj2
    public final void releasePeriod(jd2 jd2Var) {
        ts3 ts3Var = (ts3) jd2Var;
        ws3 ws3Var = ts3Var.R;
        aj2 aj2Var = ts3Var.S;
        if (ts3Var.equals(ws3Var.W)) {
            ws3Var.W = null;
            ws3Var.T.clear();
        }
        ws3Var.S.remove(ts3Var);
        if (ws3Var.S.isEmpty()) {
            Pair pair = new Pair(Long.valueOf(aj2Var.d), aj2Var.a);
            ng ngVar = this.S;
            Collection collection = (Collection) ngVar.a().get(pair);
            if (collection != null) {
                collection.remove(ws3Var);
            }
            ngVar.getClass();
            if (ngVar.V == 0) {
                this.X = ws3Var;
            } else {
                ws3Var.b(this.R);
            }
        }
    }

    @Override // defpackage.fs
    public final void releaseSourceInternal() {
        ws3 ws3Var = this.X;
        if (ws3Var != null) {
            ws3Var.b(this.R);
            this.X = null;
        }
        synchronized (this) {
            this.W = null;
        }
        this.R.releaseSource(this);
        this.R.removeEventListener(this);
        this.R.removeDrmEventListener(this);
    }

    @Override // defpackage.cj2
    public final void updateMediaItem(tc2 tc2Var) {
        this.R.updateMediaItem(tc2Var);
    }
}
