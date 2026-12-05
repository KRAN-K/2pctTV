package defpackage;

import android.net.Uri;
import android.os.Looper;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class em1 extends fs {
    public final tl1 R;
    public final m35 S;
    public final hl0 T;
    public final uy0 U;
    public final q52 V;
    public final boolean W;
    public final int X;
    public final sq0 Y;
    public final long Z;
    public nc2 a0;
    public pj4 b0;
    public tc2 c0;

    static {
        uc2.a("media3.exoplayer.hls");
    }

    public em1(tc2 tc2Var, m35 m35Var, tl1 tl1Var, hl0 hl0Var, uy0 uy0Var, q52 q52Var, sq0 sq0Var, long j, boolean z, int i) {
        this.c0 = tc2Var;
        this.a0 = tc2Var.c;
        this.S = m35Var;
        this.R = tl1Var;
        this.T = hl0Var;
        this.U = uy0Var;
        this.V = q52Var;
        this.Y = sq0Var;
        this.Z = j;
        this.W = z;
        this.X = i;
    }

    public static yl1 h(long j, List list) {
        yl1 yl1Var = null;
        for (int i = 0; i < list.size(); i++) {
            yl1 yl1Var2 = (yl1) list.get(i);
            long j2 = yl1Var2.V;
            if (j2 > j || !yl1Var2.c0) {
                if (j2 > j) {
                    break;
                }
            } else {
                yl1Var = yl1Var2;
            }
        }
        return yl1Var;
    }

    @Override // defpackage.cj2
    public final boolean canUpdateMediaItem(tc2 tc2Var) {
        tc2 mediaItem = getMediaItem();
        oc2 oc2Var = mediaItem.b;
        oc2Var.getClass();
        oc2 oc2Var2 = tc2Var.b;
        return oc2Var2 != null && oc2Var2.a.equals(oc2Var.a) && oc2Var2.e.equals(oc2Var.e) && lw4.a(oc2Var2.c, oc2Var.c) && mediaItem.c.equals(tc2Var.c);
    }

    @Override // defpackage.cj2
    public final jd2 createPeriod(aj2 aj2Var, p9 p9Var, long j) {
        fj2 fj2VarCreateEventDispatcher = createEventDispatcher(aj2Var);
        qy0 qy0VarCreateDrmEventDispatcher = createDrmEventDispatcher(aj2Var);
        return new xl1(this.R, this.Y, this.S, this.b0, this.U, qy0VarCreateDrmEventDispatcher, this.V, fj2VarCreateEventDispatcher, p9Var, this.T, this.W, this.X, getPlayerId());
    }

    @Override // defpackage.cj2
    public final synchronized tc2 getMediaItem() {
        return this.c0;
    }

    public final void l(dm1 dm1Var) {
        long j;
        zv3 zv3Var;
        long j2;
        long jQ;
        long j3;
        boolean z = dm1Var.p;
        boolean z2 = dm1Var.g;
        st1 st1Var = dm1Var.r;
        long j4 = dm1Var.u;
        long jQ2 = dm1Var.e;
        int i = dm1Var.d;
        long j5 = dm1Var.h;
        long jE0 = z ? lw4.e0(j5) : -9223372036854775807L;
        long j6 = (i == 2 || i == 1) ? jE0 : -9223372036854775807L;
        sq0 sq0Var = this.Y;
        sq0Var.a0.getClass();
        hl0 hl0Var = new hl0(13);
        long j7 = 0;
        if (sq0Var.d0) {
            cm1 cm1Var = dm1Var.v;
            long j8 = j5 - sq0Var.e0;
            boolean z3 = dm1Var.o;
            long j9 = z3 ? j8 + j4 : -9223372036854775807L;
            long jQ3 = dm1Var.p ? lw4.Q(lw4.x(this.Z)) - (j5 + j4) : 0L;
            long j10 = this.a0.a;
            if (j10 != -9223372036854775807L) {
                jQ = lw4.Q(j10);
            } else {
                if (jQ2 != -9223372036854775807L) {
                    j2 = j4 - jQ2;
                } else {
                    j2 = cm1Var.d;
                    if (j2 == -9223372036854775807L || dm1Var.n == -9223372036854775807L) {
                        j2 = cm1Var.c;
                        if (j2 == -9223372036854775807L) {
                            j2 = 3 * dm1Var.m;
                        }
                    }
                }
                jQ = j2 + jQ3;
            }
            long j11 = j4 + jQ3;
            long jI = lw4.i(jQ, jQ3, j11);
            nc2 nc2Var = getMediaItem().c;
            boolean z4 = nc2Var.d == -3.4028235E38f && nc2Var.e == -3.4028235E38f && cm1Var.c == -9223372036854775807L && cm1Var.d == -9223372036854775807L;
            mc2 mc2Var = new mc2();
            mc2Var.a = lw4.e0(jI);
            mc2Var.d = z4 ? 1.0f : this.a0.d;
            mc2Var.e = z4 ? 1.0f : this.a0.e;
            nc2 nc2Var2 = new nc2(mc2Var);
            this.a0 = nc2Var2;
            if (jQ2 == -9223372036854775807L) {
                jQ2 = j11 - lw4.Q(nc2Var2.a);
            }
            if (z2) {
                j7 = jQ2;
            } else {
                yl1 yl1VarH = h(jQ2, dm1Var.s);
                if (yl1VarH != null) {
                    j3 = yl1VarH.V;
                } else if (!st1Var.isEmpty()) {
                    am1 am1Var = (am1) st1Var.get(lw4.c(st1Var, Long.valueOf(jQ2), true));
                    yl1 yl1VarH2 = h(jQ2, am1Var.d0);
                    j3 = yl1VarH2 != null ? yl1VarH2.V : am1Var.V;
                }
                j7 = j3;
            }
            zv3Var = new zv3(j6, jE0, j9, dm1Var.u, j8, j7, true, !z3, i == 2 && dm1Var.f, hl0Var, getMediaItem(), this.a0);
        } else {
            if (jQ2 == -9223372036854775807L || st1Var.isEmpty()) {
                j = 0;
            } else {
                if (!z2 && jQ2 != j4) {
                    jQ2 = ((am1) st1Var.get(lw4.c(st1Var, Long.valueOf(jQ2), true))).V;
                }
                j = jQ2;
            }
            long j12 = dm1Var.u;
            zv3Var = new zv3(j6, jE0, j12, j12, 0L, j, true, false, true, hl0Var, getMediaItem(), null);
        }
        refreshSourceInfo(zv3Var);
    }

    @Override // defpackage.cj2
    public final void maybeThrowSourceInfoRefreshError() throws IOException {
        sq0 sq0Var = this.Y;
        a62 a62Var = sq0Var.X;
        if (a62Var != null) {
            a62Var.a();
        }
        Uri uri = sq0Var.b0;
        if (uri != null) {
            rq0 rq0Var = (rq0) sq0Var.U.get(uri);
            rq0Var.S.a();
            IOException iOException = rq0Var.a0;
            if (iOException != null) {
                throw iOException;
            }
        }
    }

    @Override // defpackage.fs
    public final void prepareSourceInternal(pj4 pj4Var) {
        this.b0 = pj4Var;
        Looper looperMyLooper = Looper.myLooper();
        looperMyLooper.getClass();
        c73 playerId = getPlayerId();
        uy0 uy0Var = this.U;
        uy0Var.d(looperMyLooper, playerId);
        uy0Var.a();
        fj2 fj2VarCreateEventDispatcher = createEventDispatcher(null);
        oc2 oc2Var = getMediaItem().b;
        oc2Var.getClass();
        Uri uri = oc2Var.a;
        sq0 sq0Var = this.Y;
        sq0Var.getClass();
        sq0Var.Y = lw4.l(null);
        sq0Var.W = fj2VarCreateEventDispatcher;
        sq0Var.Z = this;
        px2 px2Var = new px2(((an0) sq0Var.R.S).I(), uri, 4, sq0Var.S.t());
        r26.g(sq0Var.X == null);
        a62 a62Var = new a62("DefaultHlsPlaylistTracker:MultivariantPlaylist");
        sq0Var.X = a62Var;
        q52 q52Var = sq0Var.T;
        int i = px2Var.T;
        a62Var.f(px2Var, sq0Var, q52Var.m(i));
        fj2VarCreateEventDispatcher.j(new r52(px2Var.R, px2Var.S), i, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }

    @Override // defpackage.cj2
    public final void releasePeriod(jd2 jd2Var) {
        xl1 xl1Var = (xl1) jd2Var;
        xl1Var.S.V.remove(xl1Var);
        for (wm1 wm1Var : xl1Var.k0) {
            if (wm1Var.u0) {
                for (vm1 vm1Var : wm1Var.m0) {
                    vm1Var.g();
                    ny0 ny0Var = vm1Var.h;
                    if (ny0Var != null) {
                        ny0Var.d(vm1Var.e);
                        vm1Var.h = null;
                        vm1Var.g = null;
                    }
                }
            }
            ql1 ql1Var = wm1Var.U;
            rq0 rq0Var = (rq0) ql1Var.g.U.get(ql1Var.e[ql1Var.q.m()]);
            if (rq0Var != null) {
                rq0Var.b0 = false;
            }
            ql1Var.n = null;
            wm1Var.a0.e(wm1Var);
            wm1Var.i0.removeCallbacksAndMessages(null);
            wm1Var.y0 = true;
            wm1Var.j0.clear();
        }
        xl1Var.h0 = null;
    }

    @Override // defpackage.fs
    public final void releaseSourceInternal() {
        sq0 sq0Var = this.Y;
        sq0Var.b0 = null;
        sq0Var.c0 = null;
        sq0Var.a0 = null;
        sq0Var.e0 = -9223372036854775807L;
        sq0Var.X.e(null);
        sq0Var.X = null;
        HashMap map = sq0Var.U;
        Iterator it = map.values().iterator();
        while (it.hasNext()) {
            ((rq0) it.next()).S.e(null);
        }
        sq0Var.Y.removeCallbacksAndMessages(null);
        sq0Var.Y = null;
        map.clear();
        this.U.release();
    }

    @Override // defpackage.cj2
    public final synchronized void updateMediaItem(tc2 tc2Var) {
        this.c0 = tc2Var;
    }
}
