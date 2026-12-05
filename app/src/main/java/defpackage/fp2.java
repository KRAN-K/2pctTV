package defpackage;

import android.view.SubMenu;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class fp2 extends zj2 {
    @Override // defpackage.zj2, android.view.Menu
    public final SubMenu addSubMenu(int i, int i2, int i3, CharSequence charSequence) {
        dk2 dk2VarA = a(i, i2, i3, charSequence);
        rp2 rp2Var = new rp2(this.R, this, dk2VarA);
        dk2VarA.f0 = rp2Var;
        rp2Var.setHeaderTitle(dk2VarA.V);
        return rp2Var;
    }
}
