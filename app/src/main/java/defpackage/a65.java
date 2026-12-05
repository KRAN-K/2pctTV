package defpackage;

import android.content.Context;
import android.os.Build;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class a65 implements Runnable {
    public static final /* synthetic */ int X = 0;
    public final eu3 R = new eu3();
    public final Context S;
    public final q65 T;
    public final x42 U;
    public final c65 V;
    public final i65 W;

    static {
        z62.e("WorkForegroundRunnable");
    }

    public a65(Context context, q65 q65Var, x42 x42Var, c65 c65Var, i65 i65Var) {
        this.S = context;
        this.T = q65Var;
        this.U = x42Var;
        this.V = c65Var;
        this.W = i65Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (!this.T.q || Build.VERSION.SDK_INT >= 31) {
            this.R.i(null);
            return;
        }
        eu3 eu3Var = new eu3();
        i65 i65Var = this.W;
        ((jw1) i65Var.d).execute(new my3(this, eu3Var, 18));
        eu3Var.a(new kg1(11, this, eu3Var, false), (jw1) i65Var.d);
    }
}
