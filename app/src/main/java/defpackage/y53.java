package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.clipbox.player.ui.PlayerActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class y53 extends fh3 {
    public final /* synthetic */ View a;
    public final /* synthetic */ RecyclerView b;
    public final /* synthetic */ View c;
    public final /* synthetic */ PlayerActivity d;
    public final /* synthetic */ wh3 e;
    public final /* synthetic */ wh3 f;
    public final /* synthetic */ wh3 g;

    public y53(View view, RecyclerView recyclerView, View view2, PlayerActivity playerActivity, wh3 wh3Var, wh3 wh3Var2, wh3 wh3Var3) {
        this.a = view;
        this.b = recyclerView;
        this.c = view2;
        this.d = playerActivity;
        this.e = wh3Var;
        this.f = wh3Var2;
        this.g = wh3Var3;
    }

    @Override // defpackage.fh3
    public final void b(int i, RecyclerView recyclerView, int i2) {
        PlayerActivity.U4(this.a, this.b, this.c, this.d, this.e, this.f, this.g);
    }
}
