package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ma0 extends AnimatorListenerAdapter {
    public final /* synthetic */ int a;
    public final /* synthetic */ na0 b;

    public /* synthetic */ ma0(na0 na0Var, int i) {
        this.a = i;
        this.b = na0Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        switch (this.a) {
            case 1:
                super.onAnimationEnd(animator);
                na0 na0Var = this.b;
                ObjectAnimator objectAnimator = na0Var.T;
                if (objectAnimator != null) {
                    objectAnimator.cancel();
                }
                ks ksVar = na0Var.a0;
                if (ksVar != null) {
                    ksVar.a((au1) na0Var.R);
                }
                break;
            default:
                super.onAnimationEnd(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animator) {
        switch (this.a) {
            case 0:
                super.onAnimationRepeat(animator);
                na0 na0Var = this.b;
                na0Var.X = (na0Var.X + 4) % na0Var.W.c.length;
                break;
            default:
                super.onAnimationRepeat(animator);
                break;
        }
    }
}
