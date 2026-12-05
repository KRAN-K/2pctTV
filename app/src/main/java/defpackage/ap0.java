package defpackage;

import android.os.Looper;
import android.os.SystemClock;
import android.util.SparseArray;
import java.io.IOException;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ap0 implements qz2, gj2, ry0 {
    public final yb0 R;
    public final nb4 S;
    public final pb4 T;
    public final jl2 U;
    public final SparseArray V;
    public e52 W;
    public sz2 X;
    public o74 Y;
    public boolean Z;

    public ap0(yb0 yb0Var) {
        yb0Var.getClass();
        this.R = yb0Var;
        int i = lw4.a;
        Looper looperMyLooper = Looper.myLooper();
        this.W = new e52(looperMyLooper == null ? Looper.getMainLooper() : looperMyLooper, yb0Var, new i2(26));
        nb4 nb4Var = new nb4();
        this.S = nb4Var;
        this.T = new pb4();
        jl2 jl2Var = new jl2();
        jl2Var.a = nb4Var;
        qt1 qt1Var = st1.S;
        jl2Var.b = dj3.V;
        jl2Var.c = ij3.X;
        this.U = jl2Var;
        this.V = new SparseArray();
    }

    @Override // defpackage.ry0
    public final void a(int i, aj2 aj2Var, Exception exc) {
        q(n(i, aj2Var), 1024, new wo0(1));
    }

    public final u9 b() {
        return h((aj2) this.U.d);
    }

    @Override // defpackage.gj2
    public final void c(int i, aj2 aj2Var, xc2 xc2Var) {
        u9 u9VarN = n(i, aj2Var);
        q(u9VarN, 1004, new p00(u9VarN, xc2Var, 7));
    }

    @Override // defpackage.gj2
    public final void d(int i, aj2 aj2Var, xc2 xc2Var) {
        q(n(i, aj2Var), 1005, new wo0(12));
    }

    @Override // defpackage.ry0
    public final void e(int i, aj2 aj2Var, int i2) {
        q(n(i, aj2Var), 1022, new wo0(0));
    }

    @Override // defpackage.gj2
    public final void f(int i, aj2 aj2Var, r52 r52Var, xc2 xc2Var) {
        u9 u9VarN = n(i, aj2Var);
        q(u9VarN, 1000, new qo0(u9VarN, r52Var, xc2Var, 0));
    }

    @Override // defpackage.gj2
    public final void g(int i, aj2 aj2Var, r52 r52Var, xc2 xc2Var) {
        u9 u9VarN = n(i, aj2Var);
        q(u9VarN, 1002, new qo0(u9VarN, r52Var, xc2Var, 1));
    }

    public final u9 h(aj2 aj2Var) {
        this.X.getClass();
        qb4 qb4Var = aj2Var == null ? null : (qb4) ((ut1) this.U.c).get(aj2Var);
        if (aj2Var != null && qb4Var != null) {
            return l(qb4Var, qb4Var.getPeriodByUid(aj2Var.a, this.S).c, aj2Var);
        }
        int iP0 = this.X.p0();
        qb4 qb4VarB0 = this.X.B0();
        if (iP0 >= qb4VarB0.getWindowCount()) {
            qb4VarB0 = qb4.EMPTY;
        }
        return l(qb4VarB0, iP0, null);
    }

    @Override // defpackage.gj2
    public final void i(int i, aj2 aj2Var, r52 r52Var, xc2 xc2Var) {
        u9 u9VarN = n(i, aj2Var);
        q(u9VarN, 1001, new qo0(u9VarN, r52Var, xc2Var, 2));
    }

    @Override // defpackage.gj2
    public final void j(int i, aj2 aj2Var, r52 r52Var, xc2 xc2Var, IOException iOException, boolean z) {
        u9 u9VarN = n(i, aj2Var);
        q(u9VarN, 1003, new so0(u9VarN, r52Var, xc2Var, iOException, z));
    }

    @Override // defpackage.ry0
    public final void k(int i, aj2 aj2Var) {
        q(n(i, aj2Var), 1025, new wo0(11));
    }

    public final u9 l(qb4 qb4Var, int i, aj2 aj2Var) {
        aj2 aj2Var2 = qb4Var.isEmpty() ? null : aj2Var;
        ((i74) this.R).getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        boolean z = qb4Var.equals(this.X.B0()) && i == this.X.p0();
        long jE0 = 0;
        if (aj2Var2 == null || !aj2Var2.b()) {
            if (z) {
                jE0 = this.X.c0();
            } else if (!qb4Var.isEmpty()) {
                jE0 = lw4.e0(qb4Var.getWindow(i, this.T).l);
            }
        } else if (z && this.X.o0() == aj2Var2.b && this.X.M() == aj2Var2.c) {
            jE0 = this.X.P0();
        }
        return new u9(jElapsedRealtime, qb4Var, i, aj2Var2, jE0, this.X.B0(), this.X.p0(), (aj2) this.U.d, this.X.P0(), this.X.o());
    }

    @Override // defpackage.ry0
    public final void m(int i, aj2 aj2Var) {
        q(n(i, aj2Var), 1023, new wo0(14));
    }

    public final u9 n(int i, aj2 aj2Var) {
        this.X.getClass();
        if (aj2Var != null) {
            return ((qb4) ((ut1) this.U.c).get(aj2Var)) != null ? h(aj2Var) : l(qb4.EMPTY, i, aj2Var);
        }
        qb4 qb4VarB0 = this.X.B0();
        if (i >= qb4VarB0.getWindowCount()) {
            qb4VarB0 = qb4.EMPTY;
        }
        return l(qb4VarB0, i, null);
    }

    @Override // defpackage.ry0
    public final void o(int i, aj2 aj2Var) {
        q(n(i, aj2Var), 1027, new wo0(6));
    }

    @Override // defpackage.qz2
    public final void onAudioAttributesChanged(ui uiVar) {
        q(p(), 20, new i2(18));
    }

    @Override // defpackage.qz2
    public final void onAvailableCommandsChanged(oz2 oz2Var) {
        q(b(), 13, new i2(13));
    }

    @Override // defpackage.qz2
    public final void onCues(List list) {
        u9 u9VarB = b();
        q(u9VarB, 27, new vo0(u9VarB, list));
    }

    @Override // defpackage.qz2
    public final void onIsLoadingChanged(boolean z) {
        q(b(), 3, new wo0(20));
    }

    @Override // defpackage.qz2
    public final void onIsPlayingChanged(boolean z) {
        q(b(), 7, new i2(21));
    }

    @Override // defpackage.qz2
    public final void onMediaItemTransition(tc2 tc2Var, int i) {
        q(b(), 1, new i2(15));
    }

    @Override // defpackage.qz2
    public final void onMediaMetadataChanged(bd2 bd2Var) {
        q(b(), 14, new wo0(13));
    }

    @Override // defpackage.qz2
    public final void onMetadata(zk2 zk2Var) {
        q(b(), 28, new i2(19));
    }

    @Override // defpackage.qz2
    public final void onPlayWhenReadyChanged(boolean z, int i) {
        q(b(), 5, new i2(25));
    }

    @Override // defpackage.qz2
    public final void onPlaybackParametersChanged(gz2 gz2Var) {
        q(b(), 12, new i2(12));
    }

    @Override // defpackage.qz2
    public final void onPlaybackStateChanged(int i) {
        q(b(), 4, new i2(29));
    }

    @Override // defpackage.qz2
    public final void onPlaybackSuppressionReasonChanged(int i) {
        q(b(), 6, new i2(22));
    }

    @Override // defpackage.qz2
    public final void onPlayerError(ez2 ez2Var) {
        aj2 aj2Var;
        u9 u9VarB = (!(ez2Var instanceof q61) || (aj2Var = ((q61) ez2Var).f0) == null) ? b() : h(aj2Var);
        q(u9VarB, 10, new p00(u9VarB, ez2Var, 6));
    }

    @Override // defpackage.qz2
    public final void onPlayerErrorChanged(ez2 ez2Var) {
        aj2 aj2Var;
        q((!(ez2Var instanceof q61) || (aj2Var = ((q61) ez2Var).f0) == null) ? b() : h(aj2Var), 10, new i2(24));
    }

    @Override // defpackage.qz2
    public final void onPlayerStateChanged(boolean z, int i) {
        q(b(), -1, new i2(17));
    }

    @Override // defpackage.qz2
    public final void onPlaylistMetadataChanged(bd2 bd2Var) {
        q(b(), 15, new wo0(2));
    }

    @Override // defpackage.qz2
    public final void onPositionDiscontinuity(int i) {
    }

    @Override // defpackage.qz2
    public final void onRepeatModeChanged(int i) {
        q(b(), 8, new wo0(5));
    }

    @Override // defpackage.qz2
    public final void onShuffleModeEnabledChanged(boolean z) {
        q(b(), 9, new wo0(8));
    }

    @Override // defpackage.qz2
    public final void onSkipSilenceEnabledChanged(boolean z) {
        q(p(), 23, new wo0(15));
    }

    @Override // defpackage.qz2
    public final void onSurfaceSizeChanged(int i, int i2) {
        q(p(), 24, new wo0(9));
    }

    @Override // defpackage.qz2
    public final void onTimelineChanged(qb4 qb4Var, int i) {
        sz2 sz2Var = this.X;
        sz2Var.getClass();
        jl2 jl2Var = this.U;
        jl2Var.d = jl2.h(sz2Var, (st1) jl2Var.b, (aj2) jl2Var.e, (nb4) jl2Var.a);
        jl2Var.q(sz2Var.B0());
        q(b(), 0, new i2(14));
    }

    @Override // defpackage.qz2
    public final void onTrackSelectionParametersChanged(jj4 jj4Var) {
        q(b(), 19, new wo0(18));
    }

    @Override // defpackage.qz2
    public final void onTracksChanged(mj4 mj4Var) {
        u9 u9VarB = b();
        q(u9VarB, 2, new p00(u9VarB, mj4Var, 5));
    }

    @Override // defpackage.qz2
    public final void onVideoSizeChanged(bz4 bz4Var) {
        u9 u9VarP = p();
        q(u9VarP, 25, new zo0(u9VarP, bz4Var));
    }

    @Override // defpackage.qz2
    public final void onVolumeChanged(float f) {
        q(p(), 22, new i2(16));
    }

    public final u9 p() {
        return h((aj2) this.U.f);
    }

    public final void q(u9 u9Var, int i, b52 b52Var) {
        this.V.put(i, u9Var);
        this.W.e(i, b52Var);
    }

    public final void r(g71 g71Var, Looper looper) {
        r26.g(this.X == null || ((st1) this.U.b).isEmpty());
        g71Var.getClass();
        this.X = g71Var;
        this.Y = ((i74) this.R).a(looper, null);
        e52 e52Var = this.W;
        this.W = new e52(e52Var.d, looper, e52Var.a, new p00(this, g71Var, 4), e52Var.i);
    }

    @Override // defpackage.qz2
    public final void onPositionDiscontinuity(rz2 rz2Var, rz2 rz2Var2, int i) {
        if (i == 1) {
            this.Z = false;
        }
        sz2 sz2Var = this.X;
        sz2Var.getClass();
        jl2 jl2Var = this.U;
        jl2Var.d = jl2.h(sz2Var, (st1) jl2Var.b, (aj2) jl2Var.e, (nb4) jl2Var.a);
        u9 u9VarB = b();
        q(u9VarB, 11, new yo0(u9VarB, i, rz2Var, rz2Var2));
    }

    @Override // defpackage.qz2
    public final void onCues(il0 il0Var) {
        q(b(), 27, new wo0(7));
    }

    @Override // defpackage.qz2
    public final void onRenderedFirstFrame() {
    }

    @Override // defpackage.qz2
    public final void onLoadingChanged(boolean z) {
    }

    @Override // defpackage.qz2
    public final void onEvents(sz2 sz2Var, pz2 pz2Var) {
    }
}
