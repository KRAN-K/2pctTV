package defpackage;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class gm0 implements u52 {
    public final /* synthetic */ jm0 R;

    public /* synthetic */ gm0(jm0 jm0Var) {
        this.R = jm0Var;
    }

    @Override // defpackage.u52
    public void onLoadCanceled(x52 x52Var, long j, long j2, boolean z) {
        this.R.n((px2) x52Var, j2);
    }

    @Override // defpackage.u52
    public void onLoadCompleted(x52 x52Var, long j, long j2) {
        px2 px2Var = (px2) x52Var;
        jm0 jm0Var = this.R;
        long j3 = px2Var.R;
        k04 k04Var = px2Var.U;
        r52 r52Var = new r52(j3, k04Var.T, k04Var.U, j2, k04Var.S);
        jm0Var.W.getClass();
        jm0Var.a0.e(r52Var, px2Var.T, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
        jm0Var.v0 = ((Long) px2Var.W).longValue() - j;
        jm0Var.q(true);
    }

    @Override // defpackage.u52
    public v52 onLoadError(x52 x52Var, long j, long j2, IOException iOException, int i) {
        px2 px2Var = (px2) x52Var;
        jm0 jm0Var = this.R;
        fj2 fj2Var = jm0Var.a0;
        long j3 = px2Var.R;
        k04 k04Var = px2Var.U;
        fj2Var.h(new r52(j3, k04Var.T, k04Var.U, j2, k04Var.S), px2Var.T, iOException, true);
        jm0Var.W.getClass();
        jm0Var.p(iOException);
        return a62.e;
    }
}
