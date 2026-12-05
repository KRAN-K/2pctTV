package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.g;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class br0 extends AnimatorListenerAdapter {
    public final /* synthetic */ int a = 1;
    public final /* synthetic */ g b;
    public final /* synthetic */ View c;
    public final /* synthetic */ ViewPropertyAnimator d;
    public final /* synthetic */ gr0 e;

    public br0(gr0 gr0Var, g gVar, ViewPropertyAnimator viewPropertyAnimator, View view) {
        this.e = gr0Var;
        this.b = gVar;
        this.d = viewPropertyAnimator;
        this.c = view;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 1:
                this.c.setAlpha(1.0f);
                break;
            default:
                super.onAnimationCancel(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        switch (this.a) {
            case 0:
                this.d.setListener(null);
                this.c.setAlpha(1.0f);
                gr0 gr0Var = this.e;
                g gVar = this.b;
                gr0Var.c(gVar);
                gr0Var.q.remove(gVar);
                gr0Var.i();
                break;
            default:
                this.d.setListener(null);
                gr0 gr0Var2 = this.e;
                g gVar2 = this.b;
                gr0Var2.c(gVar2);
                gr0Var2.o.remove(gVar2);
                gr0Var2.i();
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 0:
                this.e.getClass();
                break;
            default:
                this.e.getClass();
                break;
        }
    }

    public br0(gr0 gr0Var, g gVar, View view, ViewPropertyAnimator viewPropertyAnimator) {
        this.e = gr0Var;
        this.b = gVar;
        this.c = view;
        this.d = viewPropertyAnimator;
    }
}
