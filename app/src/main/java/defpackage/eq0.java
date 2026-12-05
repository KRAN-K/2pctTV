package defpackage;

import android.os.Handler;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class eq0 implements ty0 {
    public final qy0 R;
    public ny0 S;
    public boolean T;
    public final /* synthetic */ fq0 U;

    public eq0(fq0 fq0Var, qy0 qy0Var) {
        this.U = fq0Var;
        this.R = qy0Var;
    }

    @Override // defpackage.ty0
    public final void release() {
        Handler handler = this.U.u;
        handler.getClass();
        lw4.U(handler, new dp0(this, 1));
    }
}
