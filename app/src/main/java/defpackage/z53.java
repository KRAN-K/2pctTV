package defpackage;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import org.clipbox.player.ui.PlayerActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class z53 implements h84 {
    public final /* synthetic */ yh3 a;
    public final /* synthetic */ th3 b;
    public final /* synthetic */ PlayerActivity c;
    public final /* synthetic */ View d;
    public final /* synthetic */ c63 e;
    public final /* synthetic */ TextView f;
    public final /* synthetic */ en1 g;
    public final /* synthetic */ RecyclerView h;
    public final /* synthetic */ TextView i;
    public final /* synthetic */ yh3 j;
    public final /* synthetic */ View k;
    public final /* synthetic */ TextView l;
    public final /* synthetic */ View m;
    public final /* synthetic */ View n;
    public final /* synthetic */ wh3 o;
    public final /* synthetic */ wh3 p;
    public final /* synthetic */ wh3 q;

    public z53(en1 en1Var, c63 c63Var, th3 th3Var, wh3 wh3Var, wh3 wh3Var2, wh3 wh3Var3, yh3 yh3Var, yh3 yh3Var2, View view, View view2, View view3, View view4, TextView textView, TextView textView2, TextView textView3, RecyclerView recyclerView, PlayerActivity playerActivity) {
        this.a = yh3Var;
        this.b = th3Var;
        this.c = playerActivity;
        this.d = view;
        this.e = c63Var;
        this.f = textView;
        this.g = en1Var;
        this.h = recyclerView;
        this.i = textView2;
        this.j = yh3Var2;
        this.k = view2;
        this.l = textView3;
        this.m = view3;
        this.n = view4;
        this.o = wh3Var;
        this.p = wh3Var2;
        this.q = wh3Var3;
    }

    @Override // defpackage.g84
    public final void a(k84 k84Var) {
        xv1.f(k84Var, "tab");
    }

    @Override // defpackage.g84
    public final void b(k84 k84Var) {
        xv1.f(k84Var, "tab");
    }

    @Override // defpackage.g84
    public final void c(k84 k84Var) throws Throwable {
        xv1.f(k84Var, "tab");
        String str = k84Var.a;
        if (str == null) {
            str = null;
        }
        if (str == null) {
            str = "main";
        }
        yh3 yh3Var = this.a;
        yh3Var.R = str;
        boolean zEquals = str.equals("lang");
        th3 th3Var = this.b;
        th3Var.R = zEquals;
        String str2 = (String) yh3Var.R;
        PlayerActivity playerActivity = this.c;
        playerActivity.J0 = str2;
        if (zEquals) {
            playerActivity.g5();
        }
        if (xv1.a(yh3Var.R, "plugins")) {
            playerActivity.j5();
        }
        PlayerActivity.T4(this.g, this.e, th3Var, this.o, this.p, this.q, yh3Var, this.j, this.d, this.k, this.m, this.n, this.f, this.i, this.l, this.h, playerActivity);
    }
}
