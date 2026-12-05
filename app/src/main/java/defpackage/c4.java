package defpackage;

import android.R;
import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.ActionProvider;
import android.view.ContextMenu;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class c4 implements v44 {
    public CharSequence R;
    public CharSequence S;
    public Intent T;
    public char U;
    public int V;
    public char W;
    public int X;
    public Drawable Y;
    public Context Z;
    public CharSequence a0;
    public CharSequence b0;
    public ColorStateList c0;
    public PorterDuff.Mode d0;
    public boolean e0;
    public boolean f0;
    public int g0;

    @Override // defpackage.v44
    public final v44 a(ek2 ek2Var) {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.v44
    public final ek2 b() {
        return null;
    }

    public final void c() {
        Drawable drawable = this.Y;
        if (drawable != null) {
            if (this.e0 || this.f0) {
                this.Y = drawable;
                Drawable drawableMutate = drawable.mutate();
                this.Y = drawableMutate;
                if (this.e0) {
                    mx0.h(drawableMutate, this.c0);
                }
                if (this.f0) {
                    mx0.i(this.Y, this.d0);
                }
            }
        }
    }

    @Override // android.view.MenuItem
    public final boolean collapseActionView() {
        return false;
    }

    @Override // android.view.MenuItem
    public final boolean expandActionView() {
        return false;
    }

    @Override // android.view.MenuItem
    public final ActionProvider getActionProvider() {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public final View getActionView() {
        return null;
    }

    @Override // defpackage.v44, android.view.MenuItem
    public final int getAlphabeticModifiers() {
        return this.X;
    }

    @Override // android.view.MenuItem
    public final char getAlphabeticShortcut() {
        return this.W;
    }

    @Override // defpackage.v44, android.view.MenuItem
    public final CharSequence getContentDescription() {
        return this.a0;
    }

    @Override // android.view.MenuItem
    public final int getGroupId() {
        return 0;
    }

    @Override // android.view.MenuItem
    public final Drawable getIcon() {
        return this.Y;
    }

    @Override // defpackage.v44, android.view.MenuItem
    public final ColorStateList getIconTintList() {
        return this.c0;
    }

    @Override // defpackage.v44, android.view.MenuItem
    public final PorterDuff.Mode getIconTintMode() {
        return this.d0;
    }

    @Override // android.view.MenuItem
    public final Intent getIntent() {
        return this.T;
    }

    @Override // android.view.MenuItem
    public final int getItemId() {
        return R.id.home;
    }

    @Override // android.view.MenuItem
    public final ContextMenu.ContextMenuInfo getMenuInfo() {
        return null;
    }

    @Override // defpackage.v44, android.view.MenuItem
    public final int getNumericModifiers() {
        return this.V;
    }

    @Override // android.view.MenuItem
    public final char getNumericShortcut() {
        return this.U;
    }

    @Override // android.view.MenuItem
    public final int getOrder() {
        return 0;
    }

    @Override // android.view.MenuItem
    public final SubMenu getSubMenu() {
        return null;
    }

    @Override // android.view.MenuItem
    public final CharSequence getTitle() {
        return this.R;
    }

    @Override // android.view.MenuItem
    public final CharSequence getTitleCondensed() {
        CharSequence charSequence = this.S;
        return charSequence != null ? charSequence : this.R;
    }

    @Override // defpackage.v44, android.view.MenuItem
    public final CharSequence getTooltipText() {
        return this.b0;
    }

    @Override // android.view.MenuItem
    public final boolean hasSubMenu() {
        return false;
    }

    @Override // android.view.MenuItem
    public final boolean isActionViewExpanded() {
        return false;
    }

    @Override // android.view.MenuItem
    public final boolean isCheckable() {
        return (this.g0 & 1) != 0;
    }

    @Override // android.view.MenuItem
    public final boolean isChecked() {
        return (this.g0 & 2) != 0;
    }

    @Override // android.view.MenuItem
    public final boolean isEnabled() {
        return (this.g0 & 16) != 0;
    }

    @Override // android.view.MenuItem
    public final boolean isVisible() {
        return (this.g0 & 8) == 0;
    }

    @Override // android.view.MenuItem
    public final MenuItem setActionProvider(ActionProvider actionProvider) {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public final MenuItem setActionView(View view) {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public final MenuItem setAlphabeticShortcut(char c) {
        this.W = Character.toLowerCase(c);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setCheckable(boolean z) {
        this.g0 = (z ? 1 : 0) | (this.g0 & (-2));
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setChecked(boolean z) {
        this.g0 = (z ? 2 : 0) | (this.g0 & (-3));
        return this;
    }

    @Override // defpackage.v44, android.view.MenuItem
    public final v44 setContentDescription(CharSequence charSequence) {
        this.a0 = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setEnabled(boolean z) {
        this.g0 = (z ? 16 : 0) | (this.g0 & (-17));
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIcon(Drawable drawable) {
        this.Y = drawable;
        c();
        return this;
    }

    @Override // defpackage.v44, android.view.MenuItem
    public final MenuItem setIconTintList(ColorStateList colorStateList) {
        this.c0 = colorStateList;
        this.e0 = true;
        c();
        return this;
    }

    @Override // defpackage.v44, android.view.MenuItem
    public final MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.d0 = mode;
        this.f0 = true;
        c();
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIntent(Intent intent) {
        this.T = intent;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setNumericShortcut(char c) {
        this.U = c;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public final MenuItem setShortcut(char c, char c2) {
        this.U = c;
        this.W = Character.toLowerCase(c2);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitle(CharSequence charSequence) {
        this.R = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitleCondensed(CharSequence charSequence) {
        this.S = charSequence;
        return this;
    }

    @Override // defpackage.v44, android.view.MenuItem
    public final v44 setTooltipText(CharSequence charSequence) {
        this.b0 = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setVisible(boolean z) {
        this.g0 = (this.g0 & 8) | (z ? 0 : 8);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setActionView(int i) {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.v44, android.view.MenuItem
    public final MenuItem setAlphabeticShortcut(char c, int i) {
        this.W = Character.toLowerCase(c);
        this.X = KeyEvent.normalizeMetaState(i);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setContentDescription(CharSequence charSequence) {
        this.a0 = charSequence;
        return this;
    }

    @Override // defpackage.v44, android.view.MenuItem
    public final MenuItem setNumericShortcut(char c, int i) {
        this.U = c;
        this.V = KeyEvent.normalizeMetaState(i);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitle(int i) {
        this.R = this.Z.getResources().getString(i);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTooltipText(CharSequence charSequence) {
        this.b0 = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIcon(int i) {
        this.Y = gj0.b(this.Z, i);
        c();
        return this;
    }

    @Override // defpackage.v44, android.view.MenuItem
    public final MenuItem setShortcut(char c, char c2, int i, int i2) {
        this.U = c;
        this.V = KeyEvent.normalizeMetaState(i);
        this.W = Character.toLowerCase(c2);
        this.X = KeyEvent.normalizeMetaState(i2);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        return this;
    }

    @Override // android.view.MenuItem
    public final void setShowAsAction(int i) {
    }

    @Override // android.view.MenuItem
    public final MenuItem setShowAsActionFlags(int i) {
        return this;
    }
}
