package defpackage;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class kf5 implements Runnable {
    public final /* synthetic */ int R;
    public final /* synthetic */ yf5 S;

    public /* synthetic */ kf5(yf5 yf5Var, int i) {
        this.R = i;
        this.S = yf5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.R) {
            case 0:
                yf5 yf5Var = this.S;
                sp5 sp5Var = yf5Var.e;
                if (((vf2) sp5Var.R) == null) {
                    sp5Var.R = vf2.d((Context) sp5Var.S);
                }
                vf2 vf2Var = (vf2) sp5Var.R;
                if (vf2Var != null) {
                    vf2Var.i(yf5Var);
                }
                break;
            default:
                this.S.n();
                break;
        }
    }
}
