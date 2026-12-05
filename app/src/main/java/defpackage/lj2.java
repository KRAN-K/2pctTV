package defpackage;

import android.util.Pair;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class lj2 implements Runnable {
    public final /* synthetic */ int R;
    public final /* synthetic */ rt0 S;
    public final /* synthetic */ Pair T;

    public /* synthetic */ lj2(rt0 rt0Var, Pair pair, int i) {
        this.R = i;
        this.S = rt0Var;
        this.T = pair;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.R) {
            case 0:
                ap0 ap0Var = (ap0) ((oj2) this.S.T).i;
                Pair pair = this.T;
                ap0Var.k(((Integer) pair.first).intValue(), (aj2) pair.second);
                break;
            case 1:
                ap0 ap0Var2 = (ap0) ((oj2) this.S.T).i;
                Pair pair2 = this.T;
                ap0Var2.o(((Integer) pair2.first).intValue(), (aj2) pair2.second);
                break;
            default:
                ap0 ap0Var3 = (ap0) ((oj2) this.S.T).i;
                Pair pair3 = this.T;
                ap0Var3.m(((Integer) pair3.first).intValue(), (aj2) pair3.second);
                break;
        }
    }
}
