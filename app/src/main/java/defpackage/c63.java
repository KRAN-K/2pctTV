package defpackage;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import org.clipbox.player.ui.PlayerActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class c63 implements Runnable {
    public final /* synthetic */ PlayerActivity R;
    public final /* synthetic */ View S;
    public final /* synthetic */ yh3 T;
    public final /* synthetic */ TextView U;
    public final /* synthetic */ th3 V;
    public final /* synthetic */ en1 W;
    public final /* synthetic */ RecyclerView X;
    public final /* synthetic */ TextView Y;
    public final /* synthetic */ yh3 Z;
    public final /* synthetic */ View a0;
    public final /* synthetic */ TextView b0;
    public final /* synthetic */ View c0;
    public final /* synthetic */ View d0;
    public final /* synthetic */ wh3 e0;
    public final /* synthetic */ wh3 f0;
    public final /* synthetic */ wh3 g0;

    public c63(PlayerActivity playerActivity, View view, yh3 yh3Var, TextView textView, th3 th3Var, en1 en1Var, RecyclerView recyclerView, TextView textView2, yh3 yh3Var2, View view2, TextView textView3, View view3, View view4, wh3 wh3Var, wh3 wh3Var2, wh3 wh3Var3) {
        this.R = playerActivity;
        this.S = view;
        this.T = yh3Var;
        this.U = textView;
        this.V = th3Var;
        this.W = en1Var;
        this.X = recyclerView;
        this.Y = textView2;
        this.Z = yh3Var2;
        this.a0 = view2;
        this.b0 = textView3;
        this.c0 = view3;
        this.d0 = view4;
        this.e0 = wh3Var;
        this.f0 = wh3Var2;
        this.g0 = wh3Var3;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        mi3 mi3Var = PlayerActivity.b9;
        PlayerActivity playerActivity = this.R;
        if (playerActivity.c2() || playerActivity.Y0 == h13.S || (playerActivity.p1 && playerActivity.c2() && playerActivity.Y0 != h13.V)) {
            PlayerActivity.S4(this.T, this.U, playerActivity, this.V, this.W, this.X, this.Y, this.Z, this.a0, this.b0, this.c0, this.d0, this.e0, this.f0, this.g0);
            this.S.postDelayed(this, 500L);
        }
    }
}
