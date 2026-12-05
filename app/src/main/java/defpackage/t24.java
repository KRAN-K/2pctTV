package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public class t24 extends zj2 implements SubMenu {
    public final zj2 q0;
    public final dk2 r0;

    public t24(Context context, zj2 zj2Var, dk2 dk2Var) {
        super(context);
        this.q0 = zj2Var;
        this.r0 = dk2Var;
    }

    @Override // defpackage.zj2
    public final boolean d(dk2 dk2Var) {
        return this.q0.d(dk2Var);
    }

    @Override // defpackage.zj2
    public final boolean e(zj2 zj2Var, MenuItem menuItem) {
        return super.e(zj2Var, menuItem) || this.q0.e(zj2Var, menuItem);
    }

    @Override // defpackage.zj2
    public final boolean f(dk2 dk2Var) {
        return this.q0.f(dk2Var);
    }

    @Override // android.view.SubMenu
    public final MenuItem getItem() {
        return this.r0;
    }

    @Override // defpackage.zj2
    public final String j() {
        dk2 dk2Var = this.r0;
        int i = dk2Var != null ? dk2Var.R : 0;
        if (i == 0) {
            return null;
        }
        return cd2.l(i, "android:menu:actionviewstates:");
    }

    @Override // defpackage.zj2
    public final zj2 k() {
        return this.q0.k();
    }

    @Override // defpackage.zj2
    public final boolean m() {
        return this.q0.m();
    }

    @Override // defpackage.zj2
    public final boolean n() {
        return this.q0.n();
    }

    @Override // defpackage.zj2
    public final boolean o() {
        return this.q0.o();
    }

    @Override // defpackage.zj2, android.view.Menu
    public final void setGroupDividerEnabled(boolean z) {
        this.q0.setGroupDividerEnabled(z);
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderIcon(Drawable drawable) {
        u(0, null, 0, drawable, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderTitle(CharSequence charSequence) {
        u(0, charSequence, 0, null, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderView(View view) {
        u(0, null, 0, null, view);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setIcon(Drawable drawable) {
        this.r0.setIcon(drawable);
        return this;
    }

    @Override // defpackage.zj2, android.view.Menu
    public final void setQwertyMode(boolean z) {
        this.q0.setQwertyMode(z);
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderIcon(int i) {
        u(0, null, i, null, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderTitle(int i) {
        u(i, null, 0, null, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setIcon(int i) {
        this.r0.setIcon(i);
        return this;
    }
}
