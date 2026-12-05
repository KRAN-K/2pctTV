package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.g;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class dr0 extends AnimatorListenerAdapter {
    public final /* synthetic */ int a;
    public final /* synthetic */ er0 b;
    public final /* synthetic */ ViewPropertyAnimator c;
    public final /* synthetic */ View d;
    public final /* synthetic */ gr0 e;

    public /* synthetic */ dr0(gr0 gr0Var, er0 er0Var, ViewPropertyAnimator viewPropertyAnimator, View view, int i) {
        this.a = i;
        this.e = gr0Var;
        this.b = er0Var;
        this.c = viewPropertyAnimator;
        this.d = view;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        switch (this.a) {
            case 0:
                this.c.setListener(null);
                View view = this.d;
                view.setAlpha(1.0f);
                view.setTranslationX(0.0f);
                view.setTranslationY(0.0f);
                er0 er0Var = this.b;
                g gVar = er0Var.a;
                gr0 gr0Var = this.e;
                gr0Var.c(gVar);
                gr0Var.r.remove(er0Var.a);
                gr0Var.i();
                break;
            default:
                this.c.setListener(null);
                View view2 = this.d;
                view2.setAlpha(1.0f);
                view2.setTranslationX(0.0f);
                view2.setTranslationY(0.0f);
                er0 er0Var2 = this.b;
                g gVar2 = er0Var2.b;
                gr0 gr0Var2 = this.e;
                gr0Var2.c(gVar2);
                gr0Var2.r.remove(er0Var2.b);
                gr0Var2.i();
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 0:
                g gVar = this.b.a;
                this.e.getClass();
                break;
            default:
                g gVar2 = this.b.b;
                this.e.getClass();
                break;
        }
    }
}
