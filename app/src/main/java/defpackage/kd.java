package defpackage;

import android.view.ViewGroup;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class kd implements Runnable {
    public final /* synthetic */ int R;
    public final /* synthetic */ xd S;

    public /* synthetic */ kd(xd xdVar, int i) {
        this.R = i;
        this.S = xdVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ViewGroup viewGroup;
        switch (this.R) {
            case 0:
                xd xdVar = this.S;
                if ((xdVar.R0 & 1) != 0) {
                    xdVar.x(0);
                }
                if ((xdVar.R0 & 4096) != 0) {
                    xdVar.x(108);
                }
                xdVar.Q0 = false;
                xdVar.R0 = 0;
                break;
            default:
                xd xdVar2 = this.S;
                xdVar2.n0.showAtLocation(xdVar2.m0, 55, 0, 0);
                f15 f15Var = xdVar2.p0;
                if (f15Var != null) {
                    f15Var.b();
                }
                if (xdVar2.r0 && (viewGroup = xdVar2.s0) != null && viewGroup.isLaidOut()) {
                    xdVar2.m0.setAlpha(0.0f);
                    f15 f15VarA = zz4.a(xdVar2.m0);
                    f15VarA.a(1.0f);
                    xdVar2.p0 = f15VarA;
                    f15VarA.d(new md(this, 0));
                } else {
                    xdVar2.m0.setAlpha(1.0f);
                    xdVar2.m0.setVisibility(0);
                }
                break;
        }
    }
}
