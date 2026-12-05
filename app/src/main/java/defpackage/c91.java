package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class c91 extends AnimatorListenerAdapter {
    public boolean a = false;
    public final /* synthetic */ d91 b;

    public c91(d91 d91Var) {
        this.b = d91Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        this.a = true;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        if (this.a) {
            this.a = false;
            return;
        }
        d91 d91Var = this.b;
        if (((Float) d91Var.z.getAnimatedValue()).floatValue() == 0.0f) {
            d91Var.A = 0;
            d91Var.g(0);
        } else {
            d91Var.A = 2;
            d91Var.s.invalidate();
        }
    }
}
