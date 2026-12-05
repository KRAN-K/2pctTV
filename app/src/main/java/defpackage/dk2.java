package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.ActionProvider;
import android.view.ContextMenu;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class dk2 implements v44 {
    public final int R;
    public final int S;
    public final int T;
    public final int U;
    public CharSequence V;
    public CharSequence W;
    public Intent X;
    public char Y;
    public char a0;
    public Drawable c0;
    public final zj2 e0;
    public t24 f0;
    public MenuItem.OnMenuItemClickListener g0;
    public CharSequence h0;
    public CharSequence i0;
    public int p0;
    public View q0;
    public ek2 r0;
    public MenuItem.OnActionExpandListener s0;
    public int Z = 4096;
    public int b0 = 4096;
    public int d0 = 0;
    public ColorStateList j0 = null;
    public PorterDuff.Mode k0 = null;
    public boolean l0 = false;
    public boolean m0 = false;
    public boolean n0 = false;
    public int o0 = 16;
    public boolean t0 = false;

    public dk2(zj2 zj2Var, int i, int i2, int i3, int i4, CharSequence charSequence, int i5) {
        this.e0 = zj2Var;
        this.R = i2;
        this.S = i;
        this.T = i3;
        this.U = i4;
        this.V = charSequence;
        this.p0 = i5;
    }

    public static void c(int i, int i2, String str, StringBuilder sb) {
        if ((i & i2) == i2) {
            sb.append(str);
        }
    }

    @Override // defpackage.v44
    public final v44 a(ek2 ek2Var) {
        this.q0 = null;
        this.r0 = ek2Var;
        this.e0.p(true);
        ek2 ek2Var2 = this.r0;
        if (ek2Var2 != null) {
            ek2Var2.a = new ze1(this, 9);
            ek2Var2.b.setVisibilityListener(ek2Var2);
        }
        return this;
    }

    @Override // defpackage.v44
    public final ek2 b() {
        return this.r0;
    }

    @Override // android.view.MenuItem
    public final boolean collapseActionView() {
        if ((this.p0 & 8) == 0) {
            return false;
        }
        if (this.q0 == null) {
            return true;
        }
        MenuItem.OnActionExpandListener onActionExpandListener = this.s0;
        if (onActionExpandListener == null || onActionExpandListener.onMenuItemActionCollapse(this)) {
            return this.e0.d(this);
        }
        return false;
    }

    public final Drawable d(Drawable drawable) {
        if (drawable != null && this.n0 && (this.l0 || this.m0)) {
            drawable = drawable.mutate();
            if (this.l0) {
                mx0.h(drawable, this.j0);
            }
            if (this.m0) {
                mx0.i(drawable, this.k0);
            }
            this.n0 = false;
        }
        return drawable;
    }

    public final boolean e() {
        ek2 ek2Var;
        if ((this.p0 & 8) != 0) {
            if (this.q0 == null && (ek2Var = this.r0) != null) {
                this.q0 = ek2Var.b.onCreateActionView(this);
            }
            if (this.q0 != null) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.MenuItem
    public final boolean expandActionView() {
        if (!e()) {
            return false;
        }
        MenuItem.OnActionExpandListener onActionExpandListener = this.s0;
        if (onActionExpandListener == null || onActionExpandListener.onMenuItemActionExpand(this)) {
            return this.e0.f(this);
        }
        return false;
    }

    public final void f(boolean z) {
        this.o0 = (z ? 4 : 0) | (this.o0 & (-5));
    }

    public final void g(boolean z) {
        if (z) {
            this.o0 |= 32;
        } else {
            this.o0 &= -33;
        }
    }

    @Override // android.view.MenuItem
    public final ActionProvider getActionProvider() {
        throw new UnsupportedOperationException("This is not supported, use MenuItemCompat.getActionProvider()");
    }

    @Override // android.view.MenuItem
    public final View getActionView() {
        View view = this.q0;
        if (view != null) {
            return view;
        }
        ek2 ek2Var = this.r0;
        if (ek2Var == null) {
            return null;
        }
        View viewOnCreateActionView = ek2Var.b.onCreateActionView(this);
        this.q0 = viewOnCreateActionView;
        return viewOnCreateActionView;
    }

    @Override // defpackage.v44, android.view.MenuItem
    public final int getAlphabeticModifiers() {
        return this.b0;
    }

    @Override // android.view.MenuItem
    public final char getAlphabeticShortcut() {
        return this.a0;
    }

    @Override // defpackage.v44, android.view.MenuItem
    public final CharSequence getContentDescription() {
        return this.h0;
    }

    @Override // android.view.MenuItem
    public final int getGroupId() {
        return this.S;
    }

    @Override // android.view.MenuItem
    public final Drawable getIcon() {
        Drawable drawable = this.c0;
        if (drawable != null) {
            return d(drawable);
        }
        int i = this.d0;
        if (i == 0) {
            return null;
        }
        Drawable drawableH = l26.h(this.e0.R, i);
        this.d0 = 0;
        this.c0 = drawableH;
        return d(drawableH);
    }

    @Override // defpackage.v44, android.view.MenuItem
    public final ColorStateList getIconTintList() {
        return this.j0;
    }

    @Override // defpackage.v44, android.view.MenuItem
    public final PorterDuff.Mode getIconTintMode() {
        return this.k0;
    }

    @Override // android.view.MenuItem
    public final Intent getIntent() {
        return this.X;
    }

    @Override // android.view.MenuItem
    public final int getItemId() {
        return this.R;
    }

    @Override // android.view.MenuItem
    public final ContextMenu.ContextMenuInfo getMenuInfo() {
        return null;
    }

    @Override // defpackage.v44, android.view.MenuItem
    public final int getNumericModifiers() {
        return this.Z;
    }

    @Override // android.view.MenuItem
    public final char getNumericShortcut() {
        return this.Y;
    }

    @Override // android.view.MenuItem
    public final int getOrder() {
        return this.T;
    }

    @Override // android.view.MenuItem
    public final SubMenu getSubMenu() {
        return this.f0;
    }

    @Override // android.view.MenuItem
    public final CharSequence getTitle() {
        return this.V;
    }

    @Override // android.view.MenuItem
    public final CharSequence getTitleCondensed() {
        CharSequence charSequence = this.W;
        return charSequence != null ? charSequence : this.V;
    }

    @Override // defpackage.v44, android.view.MenuItem
    public final CharSequence getTooltipText() {
        return this.i0;
    }

    @Override // android.view.MenuItem
    public final boolean hasSubMenu() {
        return this.f0 != null;
    }

    @Override // android.view.MenuItem
    public final boolean isActionViewExpanded() {
        return this.t0;
    }

    @Override // android.view.MenuItem
    public final boolean isCheckable() {
        return (this.o0 & 1) == 1;
    }

    @Override // android.view.MenuItem
    public final boolean isChecked() {
        return (this.o0 & 2) == 2;
    }

    @Override // android.view.MenuItem
    public final boolean isEnabled() {
        return (this.o0 & 16) != 0;
    }

    @Override // android.view.MenuItem
    public final boolean isVisible() {
        ek2 ek2Var = this.r0;
        if (ek2Var == null || !ek2Var.b.overridesItemVisibility()) {
            return (this.o0 & 8) == 0;
        }
        return (this.o0 & 8) == 0 && this.r0.b.isVisible();
    }

    @Override // android.view.MenuItem
    public final MenuItem setActionProvider(ActionProvider actionProvider) {
        throw new UnsupportedOperationException("This is not supported, use MenuItemCompat.setActionProvider()");
    }

    @Override // android.view.MenuItem
    public final MenuItem setActionView(View view) {
        int i;
        this.q0 = view;
        this.r0 = null;
        if (view != null && view.getId() == -1 && (i = this.R) > 0) {
            view.setId(i);
        }
        zj2 zj2Var = this.e0;
        zj2Var.b0 = true;
        zj2Var.p(true);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setAlphabeticShortcut(char c) {
        if (this.a0 == c) {
            return this;
        }
        this.a0 = Character.toLowerCase(c);
        this.e0.p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setCheckable(boolean z) {
        int i = this.o0;
        int i2 = (z ? 1 : 0) | (i & (-2));
        this.o0 = i2;
        if (i != i2) {
            this.e0.p(false);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setChecked(boolean z) {
        int i = this.o0;
        int i2 = i & 4;
        zj2 zj2Var = this.e0;
        if (i2 == 0) {
            int i3 = (i & (-3)) | (z ? 2 : 0);
            this.o0 = i3;
            if (i != i3) {
                zj2Var.p(false);
            }
            return this;
        }
        ArrayList arrayList = zj2Var.W;
        int size = arrayList.size();
        zj2Var.w();
        for (int i4 = 0; i4 < size; i4++) {
            dk2 dk2Var = (dk2) arrayList.get(i4);
            if (dk2Var.S == this.S && (dk2Var.o0 & 4) != 0 && dk2Var.isCheckable()) {
                boolean z2 = dk2Var == this;
                int i5 = dk2Var.o0;
                int i6 = (z2 ? 2 : 0) | (i5 & (-3));
                dk2Var.o0 = i6;
                if (i5 != i6) {
                    dk2Var.e0.p(false);
                }
            }
        }
        zj2Var.v();
        return this;
    }

    @Override // android.view.MenuItem
    public final /* bridge */ /* synthetic */ MenuItem setContentDescription(CharSequence charSequence) {
        setContentDescription(charSequence);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setEnabled(boolean z) {
        if (z) {
            this.o0 |= 16;
        } else {
            this.o0 &= -17;
        }
        this.e0.p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIcon(Drawable drawable) {
        this.d0 = 0;
        this.c0 = drawable;
        this.n0 = true;
        this.e0.p(false);
        return this;
    }

    @Override // defpackage.v44, android.view.MenuItem
    public final MenuItem setIconTintList(ColorStateList colorStateList) {
        this.j0 = colorStateList;
        this.l0 = true;
        this.n0 = true;
        this.e0.p(false);
        return this;
    }

    @Override // defpackage.v44, android.view.MenuItem
    public final MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.k0 = mode;
        this.m0 = true;
        this.n0 = true;
        this.e0.p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIntent(Intent intent) {
        this.X = intent;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setNumericShortcut(char c) {
        if (this.Y == c) {
            return this;
        }
        this.Y = c;
        this.e0.p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        this.s0 = onActionExpandListener;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.g0 = onMenuItemClickListener;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setShortcut(char c, char c2) {
        this.Y = c;
        this.a0 = Character.toLowerCase(c2);
        this.e0.p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final void setShowAsAction(int i) {
        int i2 = i & 3;
        if (i2 != 0 && i2 != 1 && i2 != 2) {
            throw new IllegalArgumentException("SHOW_AS_ACTION_ALWAYS, SHOW_AS_ACTION_IF_ROOM, and SHOW_AS_ACTION_NEVER are mutually exclusive.");
        }
        this.p0 = i;
        zj2 zj2Var = this.e0;
        zj2Var.b0 = true;
        zj2Var.p(true);
    }

    @Override // android.view.MenuItem
    public final MenuItem setShowAsActionFlags(int i) {
        setShowAsAction(i);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitle(CharSequence charSequence) {
        this.V = charSequence;
        this.e0.p(false);
        t24 t24Var = this.f0;
        if (t24Var != null) {
            t24Var.setHeaderTitle(charSequence);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitleCondensed(CharSequence charSequence) {
        this.W = charSequence;
        this.e0.p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final /* bridge */ /* synthetic */ MenuItem setTooltipText(CharSequence charSequence) {
        setTooltipText(charSequence);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setVisible(boolean z) {
        int i = this.o0;
        int i2 = (z ? 0 : 8) | (i & (-9));
        this.o0 = i2;
        if (i != i2) {
            zj2 zj2Var = this.e0;
            zj2Var.Y = true;
            zj2Var.p(true);
        }
        return this;
    }

    public final String toString() {
        CharSequence charSequence = this.V;
        if (charSequence != null) {
            return charSequence.toString();
        }
        return null;
    }

    @Override // defpackage.v44, android.view.MenuItem
    public final v44 setContentDescription(CharSequence charSequence) {
        this.h0 = charSequence;
        this.e0.p(false);
        return this;
    }

    @Override // defpackage.v44, android.view.MenuItem
    public final v44 setTooltipText(CharSequence charSequence) {
        this.i0 = charSequence;
        this.e0.p(false);
        return this;
    }

    @Override // defpackage.v44, android.view.MenuItem
    public final MenuItem setAlphabeticShortcut(char c, int i) {
        if (this.a0 == c && this.b0 == i) {
            return this;
        }
        this.a0 = Character.toLowerCase(c);
        this.b0 = KeyEvent.normalizeMetaState(i);
        this.e0.p(false);
        return this;
    }

    @Override // defpackage.v44, android.view.MenuItem
    public final MenuItem setNumericShortcut(char c, int i) {
        if (this.Y == c && this.Z == i) {
            return this;
        }
        this.Y = c;
        this.Z = KeyEvent.normalizeMetaState(i);
        this.e0.p(false);
        return this;
    }

    @Override // defpackage.v44, android.view.MenuItem
    public final MenuItem setShortcut(char c, char c2, int i, int i2) {
        this.Y = c;
        this.Z = KeyEvent.normalizeMetaState(i);
        this.a0 = Character.toLowerCase(c2);
        this.b0 = KeyEvent.normalizeMetaState(i2);
        this.e0.p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIcon(int i) {
        this.c0 = null;
        this.d0 = i;
        this.n0 = true;
        this.e0.p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitle(int i) {
        setTitle(this.e0.R.getString(i));
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setActionView(int i) {
        int i2;
        zj2 zj2Var = this.e0;
        Context context = zj2Var.R;
        View viewInflate = LayoutInflater.from(context).inflate(i, (ViewGroup) new LinearLayout(context), false);
        this.q0 = viewInflate;
        this.r0 = null;
        if (viewInflate != null && viewInflate.getId() == -1 && (i2 = this.R) > 0) {
            viewInflate.setId(i2);
        }
        zj2Var.b0 = true;
        zj2Var.p(true);
        return this;
    }
}
