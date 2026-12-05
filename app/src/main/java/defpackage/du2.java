package defpackage;

import android.window.OnBackInvokedCallback;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class du2 {
    public static final du2 a = new du2();

    public final OnBackInvokedCallback a(df1 df1Var, df1 df1Var2, bf1 bf1Var, bf1 bf1Var2) {
        xv1.f(df1Var, "onBackStarted");
        xv1.f(df1Var2, "onBackProgressed");
        xv1.f(bf1Var, "onBackInvoked");
        xv1.f(bf1Var2, "onBackCancelled");
        return new cu2(df1Var, df1Var2, bf1Var, bf1Var2);
    }
}
