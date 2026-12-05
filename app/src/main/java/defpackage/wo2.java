package defpackage;

import androidx.recyclerview.widget.RecyclerView;
import org.clipbox.player.ui.MyListActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class wo2 extends fh3 {
    public final /* synthetic */ MyListActivity a;
    public final /* synthetic */ vo2 b;

    public wo2(MyListActivity myListActivity, vo2 vo2Var) {
        this.a = myListActivity;
        this.b = vo2Var;
    }

    @Override // defpackage.fh3
    public final void b(int i, RecyclerView recyclerView, int i2) {
        vo2 vo2Var = this.b;
        MyListActivity.w(this.a, vo2Var.b, vo2Var.d);
    }
}
