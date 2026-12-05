package defpackage;

import android.animation.Animator;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class qa0 implements Animator.AnimatorListener {
    public final /* synthetic */ ra0 a;
    public final /* synthetic */ sa0 b;

    public qa0(sa0 sa0Var, ra0 ra0Var) {
        this.b = sa0Var;
        this.a = ra0Var;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
        sa0 sa0Var = this.b;
        ra0 ra0Var = this.a;
        sa0Var.a(1.0f, ra0Var, true);
        ra0Var.k = ra0Var.e;
        ra0Var.l = ra0Var.f;
        ra0Var.m = ra0Var.g;
        ra0Var.a((ra0Var.j + 1) % ra0Var.i.length);
        if (!sa0Var.W) {
            sa0Var.V += 1.0f;
            return;
        }
        sa0Var.W = false;
        animator.cancel();
        animator.setDuration(1332L);
        animator.start();
        if (ra0Var.n) {
            ra0Var.n = false;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        this.b.V = 0.0f;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
    }
}
