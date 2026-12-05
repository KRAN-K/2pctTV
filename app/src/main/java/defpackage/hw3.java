package defpackage;

import android.net.Uri;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class hw3 extends fs {
    public final in0 R;
    public final an0 S;
    public final mc1 T;
    public final q52 V;
    public final zv3 X;
    public final tc2 Y;
    public pj4 Z;
    public final long U = -9223372036854775807L;
    public final boolean W = true;

    public hw3(sc2 sc2Var, an0 an0Var, q52 q52Var) {
        oc2 oc2Var;
        this.S = an0Var;
        this.V = q52Var;
        boolean z = true;
        hc2 hc2Var = new hc2();
        kc2 kc2Var = new kc2();
        List list = Collections.EMPTY_LIST;
        dj3 dj3Var = dj3.V;
        mc2 mc2Var = new mc2();
        pc2 pc2Var = pc2.d;
        Uri uri = Uri.EMPTY;
        String string = sc2Var.a.toString();
        string.getClass();
        st1 st1VarM = st1.m(st1.q(sc2Var));
        if (((Uri) kc2Var.e) != null && ((UUID) kc2Var.d) == null) {
            z = false;
        }
        r26.g(z);
        if (uri != null) {
            oc2Var = new oc2(uri, null, ((UUID) kc2Var.d) != null ? new lc2(kc2Var) : null, null, list, null, st1VarM, -9223372036854775807L);
        } else {
            oc2Var = null;
        }
        tc2 tc2Var = new tc2(string, new jc2(hc2Var), oc2Var, new nc2(mc2Var), bd2.J, pc2Var);
        this.Y = tc2Var;
        lc1 lc1Var = new lc1();
        String str = sc2Var.b;
        lc1Var.l = nl2.n(str == null ? "text/x-unknown" : str);
        lc1Var.d = sc2Var.c;
        lc1Var.e = sc2Var.d;
        lc1Var.f = sc2Var.e;
        lc1Var.b = sc2Var.f;
        String str2 = sc2Var.g;
        lc1Var.a = str2 != null ? str2 : null;
        this.T = new mc1(lc1Var);
        Map map = Collections.EMPTY_MAP;
        Uri uri2 = sc2Var.a;
        r26.i(uri2, "The uri must be set.");
        this.R = new in0(uri2, 1, null, map, 0L, -1L, null, 1);
        this.X = new zv3(-9223372036854775807L, -9223372036854775807L, -9223372036854775807L, -9223372036854775807L, 0L, 0L, true, false, false, null, tc2Var, null);
    }

    @Override // defpackage.cj2
    public final jd2 createPeriod(aj2 aj2Var, p9 p9Var, long j) {
        return new gw3(this.R, this.S, this.Z, this.T, this.U, this.V, createEventDispatcher(aj2Var), this.W);
    }

    @Override // defpackage.cj2
    public final tc2 getMediaItem() {
        return this.Y;
    }

    @Override // defpackage.fs
    public final void prepareSourceInternal(pj4 pj4Var) {
        this.Z = pj4Var;
        refreshSourceInfo(this.X);
    }

    @Override // defpackage.cj2
    public final void releasePeriod(jd2 jd2Var) {
        ((gw3) jd2Var).Z.e(null);
    }

    @Override // defpackage.cj2
    public final void maybeThrowSourceInfoRefreshError() {
    }

    @Override // defpackage.fs
    public final void releaseSourceInternal() {
    }
}
