package defpackage;

import android.graphics.RectF;
import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class rl0 extends ca2 {
    public final RectF r;

    public rl0(uu3 uu3Var, RectF rectF) {
        super(uu3Var);
        this.r = rectF;
    }

    @Override // defpackage.ca2, android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable() {
        sl0 sl0Var = new sl0(this);
        sl0Var.p0 = this;
        sl0Var.invalidateSelf();
        return sl0Var;
    }

    public rl0(rl0 rl0Var) {
        super(rl0Var);
        this.r = rl0Var.r;
    }
}
