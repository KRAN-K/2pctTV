package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class as0 extends AnimatorListenerAdapter {
    public final /* synthetic */ ViewGroup a;
    public final /* synthetic */ View b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ yx3 d;
    public final /* synthetic */ cs0 e;

    public as0(ViewGroup viewGroup, View view, boolean z, yx3 yx3Var, cs0 cs0Var) {
        this.a = viewGroup;
        this.b = view;
        this.c = z;
        this.d = yx3Var;
        this.e = cs0Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        ViewGroup viewGroup = this.a;
        View view = this.b;
        viewGroup.endViewTransition(view);
        boolean z = this.c;
        yx3 yx3Var = this.d;
        if (z) {
            cd2.a(yx3Var.a, view);
        }
        this.e.d();
        if (ud1.F(2)) {
            Objects.toString(yx3Var);
        }
    }
}
