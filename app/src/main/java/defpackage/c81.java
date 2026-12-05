package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import org.clipbox.player.R;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class c81 extends AnimatorListenerAdapter implements zj4 {
    public final View a;
    public boolean b = false;

    public c81(View view) {
        this.a = view;
    }

    @Override // defpackage.zj4
    public final void b() {
        View view = this.a;
        view.setTag(R.id.transition_pause_alpha, Float.valueOf(view.getVisibility() == 0 ? k15.a.b(view) : 0.0f));
    }

    @Override // defpackage.zj4
    public final void e() {
        this.a.setTag(R.id.transition_pause_alpha, null);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        k15.a.c(this.a, 1.0f);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        onAnimationEnd(animator, false);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        View view = this.a;
        if (view.hasOverlappingRendering() && view.getLayerType() == 0) {
            this.b = true;
            view.setLayerType(2, null);
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator, boolean z) {
        boolean z2 = this.b;
        View view = this.a;
        if (z2) {
            view.setLayerType(0, null);
        }
        if (z) {
            return;
        }
        r15 r15Var = k15.a;
        r15Var.c(view, 1.0f);
        r15Var.getClass();
    }

    @Override // defpackage.zj4
    public final void a(ak4 ak4Var) {
    }

    @Override // defpackage.zj4
    public final void c(ak4 ak4Var) {
    }

    @Override // defpackage.zj4
    public final void d(ak4 ak4Var) {
    }

    @Override // defpackage.zj4
    public final void f(ak4 ak4Var) {
    }
}
