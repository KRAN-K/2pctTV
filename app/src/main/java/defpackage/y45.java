package defpackage;

import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import android.view.animation.PathInterpolator;
import java.util.Collections;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class y45 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ e55 a;
    public final /* synthetic */ r55 b;
    public final /* synthetic */ r55 c;
    public final /* synthetic */ int d;
    public final /* synthetic */ View e;

    public y45(e55 e55Var, r55 r55Var, r55 r55Var2, int i, View view) {
        this.a = e55Var;
        this.b = r55Var;
        this.c = r55Var2;
        this.d = i;
        this.e = view;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float animatedFraction = valueAnimator.getAnimatedFraction();
        e55 e55Var = this.a;
        d55 d55Var = e55Var.a;
        d55Var.d(animatedFraction);
        r55 r55Var = this.b;
        p55 p55Var = r55Var.a;
        float fB = d55Var.b();
        PathInterpolator pathInterpolator = a55.e;
        int i = Build.VERSION.SDK_INT;
        j55 i55Var = i >= 30 ? new i55(r55Var) : i >= 29 ? new h55(r55Var) : new g55(r55Var);
        for (int i2 = 1; i2 <= 256; i2 <<= 1) {
            if ((this.d & i2) == 0) {
                i55Var.c(i2, p55Var.f(i2));
            } else {
                bv1 bv1VarF = p55Var.f(i2);
                bv1 bv1VarF2 = this.c.a.f(i2);
                float f = 1.0f - fB;
                i55Var.c(i2, r55.e(bv1VarF, (int) (((double) ((bv1VarF.a - bv1VarF2.a) * f)) + 0.5d), (int) (((double) ((bv1VarF.b - bv1VarF2.b) * f)) + 0.5d), (int) (((double) ((bv1VarF.c - bv1VarF2.c) * f)) + 0.5d), (int) (((double) ((bv1VarF.d - bv1VarF2.d) * f)) + 0.5d)));
            }
        }
        a55.g(this.e, i55Var.b(), Collections.singletonList(e55Var));
    }
}
