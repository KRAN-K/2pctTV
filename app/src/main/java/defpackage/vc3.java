package defpackage;

import android.net.Uri;
import android.os.Looper;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class vc3 extends fs {
    public final an0 R;
    public final li2 S;
    public final uy0 T;
    public final q52 U;
    public final int V;
    public boolean W = true;
    public long X = -9223372036854775807L;
    public boolean Y;
    public boolean Z;
    public pj4 a0;
    public tc2 b0;

    public vc3(tc2 tc2Var, an0 an0Var, li2 li2Var, uy0 uy0Var, q52 q52Var, int i) {
        this.b0 = tc2Var;
        this.R = an0Var;
        this.S = li2Var;
        this.T = uy0Var;
        this.U = q52Var;
        this.V = i;
    }

    @Override // defpackage.cj2
    public final boolean canUpdateMediaItem(tc2 tc2Var) {
        oc2 oc2Var = getMediaItem().b;
        oc2Var.getClass();
        oc2 oc2Var2 = tc2Var.b;
        return oc2Var2 != null && oc2Var2.a.equals(oc2Var.a) && oc2Var2.h == oc2Var.h && lw4.a(oc2Var2.f, oc2Var.f);
    }

    @Override // defpackage.cj2
    public final jd2 createPeriod(aj2 aj2Var, p9 p9Var, long j) {
        bn0 bn0VarI = this.R.I();
        pj4 pj4Var = this.a0;
        if (pj4Var != null) {
            bn0VarI.f(pj4Var);
        }
        oc2 oc2Var = getMediaItem().b;
        oc2Var.getClass();
        Uri uri = oc2Var.a;
        getPlayerId();
        return new sc3(uri, bn0VarI, new l65((x71) this.S.S), this.T, createDrmEventDispatcher(aj2Var), this.U, createEventDispatcher(aj2Var), this, p9Var, oc2Var.f, this.V, lw4.Q(oc2Var.h));
    }

    @Override // defpackage.cj2
    public final synchronized tc2 getMediaItem() {
        return this.b0;
    }

    public final void h() {
        long j = this.X;
        boolean z = this.Y;
        boolean z2 = this.Z;
        tc2 mediaItem = getMediaItem();
        qb4 zv3Var = new zv3(-9223372036854775807L, -9223372036854775807L, j, j, 0L, 0L, z, false, false, null, mediaItem, z2 ? mediaItem.c : null);
        if (this.W) {
            zv3Var = new tc3(zv3Var);
        }
        refreshSourceInfo(zv3Var);
    }

    public final void l(long j, boolean z, boolean z2) {
        if (j == -9223372036854775807L) {
            j = this.X;
        }
        if (!this.W && this.X == j && this.Y == z && this.Z == z2) {
            return;
        }
        this.X = j;
        this.Y = z;
        this.Z = z2;
        this.W = false;
        h();
    }

    @Override // defpackage.fs
    public final void prepareSourceInternal(pj4 pj4Var) {
        this.a0 = pj4Var;
        Looper looperMyLooper = Looper.myLooper();
        looperMyLooper.getClass();
        c73 playerId = getPlayerId();
        uy0 uy0Var = this.T;
        uy0Var.d(looperMyLooper, playerId);
        uy0Var.a();
        h();
    }

    @Override // defpackage.cj2
    public final void releasePeriod(jd2 jd2Var) {
        sc3 sc3Var = (sc3) jd2Var;
        if (sc3Var.n0) {
            for (mo3 mo3Var : sc3Var.k0) {
                mo3Var.g();
                ny0 ny0Var = mo3Var.h;
                if (ny0Var != null) {
                    ny0Var.d(mo3Var.e);
                    mo3Var.h = null;
                    mo3Var.g = null;
                }
            }
        }
        sc3Var.c0.e(sc3Var);
        sc3Var.h0.removeCallbacksAndMessages(null);
        sc3Var.i0 = null;
        sc3Var.E0 = true;
    }

    @Override // defpackage.fs
    public final void releaseSourceInternal() {
        this.T.release();
    }

    @Override // defpackage.cj2
    public final synchronized void updateMediaItem(tc2 tc2Var) {
        this.b0 = tc2Var;
    }

    @Override // defpackage.cj2
    public final void maybeThrowSourceInfoRefreshError() {
    }
}
