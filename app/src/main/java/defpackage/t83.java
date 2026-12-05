package defpackage;

import android.view.View;
import android.widget.ListView;
import org.clipbox.player.R;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class t83 {
    public final zj2 a;
    public final View b;
    public final kk2 c;
    public s83 d;

    public t83(zc zcVar, View view) {
        this.b = view;
        zj2 zj2Var = new zj2(zcVar);
        this.a = zj2Var;
        zj2Var.V = new qd1(this, 20);
        kk2 kk2Var = new kk2(zcVar, zj2Var, view, false, R.attr.popupMenuStyle, 0);
        this.c = kk2Var;
        kk2Var.f = 0;
        kk2Var.j = new jk2(this, 1);
    }

    public ListView getMenuListView() {
        kk2 kk2Var = this.c;
        if (kk2Var.b()) {
            return kk2Var.a().k();
        }
        return null;
    }
}
