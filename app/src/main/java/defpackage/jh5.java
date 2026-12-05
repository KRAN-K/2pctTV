package defpackage;

import com.google.mlkit.common.MlKitException;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class jh5 implements Runnable {
    public final /* synthetic */ int R;
    public final /* synthetic */ th5 S;

    public /* synthetic */ jh5(th5 th5Var, int i) {
        this.R = i;
        this.S = th5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.R) {
            case 0:
                a72 a72Var = th5.i;
                th5 th5Var = this.S;
                a72Var.d("transfer with type = %d has timed out", Integer.valueOf(th5Var.e));
                th5Var.b(MlKitException.NOT_ENOUGH_SPACE);
                break;
            default:
                th5 th5Var2 = this.S;
                dh5 dh5Var = new dh5(th5Var2);
                ot3 ot3Var = th5Var2.f;
                k26.h(ot3Var);
                ot3Var.a(dh5Var);
                break;
        }
    }
}
