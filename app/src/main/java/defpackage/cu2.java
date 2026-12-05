package defpackage;

import android.window.BackEvent;
import android.window.OnBackAnimationCallback;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class cu2 implements OnBackAnimationCallback {
    public final /* synthetic */ df1 a;
    public final /* synthetic */ df1 b;
    public final /* synthetic */ bf1 c;
    public final /* synthetic */ bf1 d;

    public cu2(df1 df1Var, df1 df1Var2, bf1 bf1Var, bf1 bf1Var2) {
        this.a = df1Var;
        this.b = df1Var2;
        this.c = bf1Var;
        this.d = bf1Var2;
    }

    public final void onBackCancelled() {
        this.d.invoke();
    }

    public final void onBackInvoked() {
        this.c.invoke();
    }

    public final void onBackProgressed(BackEvent backEvent) {
        xv1.f(backEvent, "backEvent");
        this.b.invoke(new kn(backEvent));
    }

    public final void onBackStarted(BackEvent backEvent) {
        xv1.f(backEvent, "backEvent");
        this.a.invoke(new kn(backEvent));
    }
}
