package defpackage;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.VectorDrawable;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class fx4 extends Drawable.ConstantState {
    public final Drawable.ConstantState a;

    public fx4(Drawable.ConstantState constantState) {
        this.a = constantState;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final boolean canApplyTheme() {
        return this.a.canApplyTheme();
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public int getChangingConfigurations() {
        return this.a.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable() {
        gx4 gx4Var = new gx4();
        gx4Var.R = (VectorDrawable) this.a.newDrawable();
        return gx4Var;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable(Resources resources) {
        gx4 gx4Var = new gx4();
        gx4Var.R = (VectorDrawable) this.a.newDrawable(resources);
        return gx4Var;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable(Resources resources, Resources.Theme theme) {
        gx4 gx4Var = new gx4();
        gx4Var.R = (VectorDrawable) this.a.newDrawable(resources, theme);
        return gx4Var;
    }
}
