package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class s00 implements Runnable {
    public final /* synthetic */ int R;
    public final /* synthetic */ ah2 S;

    public /* synthetic */ s00(ah2 ah2Var, int i) {
        this.R = i;
        this.S = ah2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.R) {
            case 0:
                ah2 ah2Var = this.S;
                if (!((AtomicBoolean) ah2Var.S).getAndSet(true)) {
                    ((x00) ((k65) ah2Var.T).T).T.execute(new s00(ah2Var, 1));
                    break;
                }
                break;
            default:
                ah2 ah2Var2 = this.S;
                if (((x00) ((k65) ah2Var2.T).T).y0 == 8) {
                    ((x00) ((k65) ah2Var2.T).T).t("Camera onError timeout, reopen it.");
                    ((x00) ((k65) ah2Var2.T).T).E(7);
                    ((x00) ((k65) ah2Var2.T).T).Y.b();
                } else {
                    x00 x00Var = (x00) ((k65) ah2Var2.T).T;
                    x00Var.t("Camera skip reopen at state: ".concat(t00.C(x00Var.y0)));
                }
                break;
        }
    }
}
