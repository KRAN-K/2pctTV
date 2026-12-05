package defpackage;

import android.util.Pair;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class kj2 implements Runnable {
    public final /* synthetic */ int R;
    public final /* synthetic */ rt0 S;
    public final /* synthetic */ Pair T;
    public final /* synthetic */ r52 U;
    public final /* synthetic */ xc2 V;

    public /* synthetic */ kj2(rt0 rt0Var, Pair pair, r52 r52Var, xc2 xc2Var, int i) {
        this.R = i;
        this.S = rt0Var;
        this.T = pair;
        this.U = r52Var;
        this.V = xc2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.R) {
            case 0:
                ap0 ap0Var = (ap0) ((oj2) this.S.T).i;
                Pair pair = this.T;
                ap0Var.g(((Integer) pair.first).intValue(), (aj2) pair.second, this.U, this.V);
                break;
            case 1:
                ap0 ap0Var2 = (ap0) ((oj2) this.S.T).i;
                Pair pair2 = this.T;
                ap0Var2.f(((Integer) pair2.first).intValue(), (aj2) pair2.second, this.U, this.V);
                break;
            default:
                ap0 ap0Var3 = (ap0) ((oj2) this.S.T).i;
                Pair pair3 = this.T;
                ap0Var3.i(((Integer) pair3.first).intValue(), (aj2) pair3.second, this.U, this.V);
                break;
        }
    }
}
