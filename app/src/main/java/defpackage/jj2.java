package defpackage;

import android.util.Pair;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class jj2 implements Runnable {
    public final /* synthetic */ int R;
    public final /* synthetic */ rt0 S;
    public final /* synthetic */ Pair T;
    public final /* synthetic */ xc2 U;

    public /* synthetic */ jj2(rt0 rt0Var, Pair pair, xc2 xc2Var, int i) {
        this.R = i;
        this.S = rt0Var;
        this.T = pair;
        this.U = xc2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.R) {
            case 0:
                ap0 ap0Var = (ap0) ((oj2) this.S.T).i;
                Pair pair = this.T;
                int iIntValue = ((Integer) pair.first).intValue();
                aj2 aj2Var = (aj2) pair.second;
                aj2Var.getClass();
                ap0Var.d(iIntValue, aj2Var, this.U);
                break;
            default:
                ap0 ap0Var2 = (ap0) ((oj2) this.S.T).i;
                Pair pair2 = this.T;
                ap0Var2.c(((Integer) pair2.first).intValue(), (aj2) pair2.second, this.U);
                break;
        }
    }
}
