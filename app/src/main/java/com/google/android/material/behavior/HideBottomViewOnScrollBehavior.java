package com.google.android.material.behavior;

import android.animation.TimeInterpolator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import defpackage.ab;
import defpackage.bk0;
import defpackage.cd2;
import defpackage.o06;
import defpackage.x3;
import java.util.Iterator;
import java.util.LinkedHashSet;
import org.clipbox.player.R;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public class HideBottomViewOnScrollBehavior<V extends View> extends bk0 {
    public int S;
    public int T;
    public TimeInterpolator U;
    public TimeInterpolator V;
    public ViewPropertyAnimator Y;
    public final LinkedHashSet R = new LinkedHashSet();
    public int W = 0;
    public int X = 2;

    public HideBottomViewOnScrollBehavior() {
    }

    @Override // defpackage.bk0
    public boolean l(CoordinatorLayout coordinatorLayout, View view, int i) {
        this.W = view.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).bottomMargin;
        this.S = o06.c(view.getContext(), R.attr.motionDurationLong2, 225);
        this.T = o06.c(view.getContext(), R.attr.motionDurationMedium4, 175);
        this.U = o06.d(view.getContext(), R.attr.motionEasingEmphasizedInterpolator, ab.d);
        this.V = o06.d(view.getContext(), R.attr.motionEasingEmphasizedInterpolator, ab.c);
        return false;
    }

    @Override // defpackage.bk0
    public final void p(CoordinatorLayout coordinatorLayout, View view, int i, int i2, int i3, int[] iArr) {
        LinkedHashSet linkedHashSet = this.R;
        if (i > 0) {
            if (this.X == 1) {
                return;
            }
            ViewPropertyAnimator viewPropertyAnimator = this.Y;
            if (viewPropertyAnimator != null) {
                viewPropertyAnimator.cancel();
                view.clearAnimation();
            }
            this.X = 1;
            Iterator it = linkedHashSet.iterator();
            if (it.hasNext()) {
                throw cd2.k(it);
            }
            this.Y = view.animate().translationY(this.W).setInterpolator(this.V).setDuration(this.T).setListener(new x3(this, 5));
            return;
        }
        if (i >= 0 || this.X == 2) {
            return;
        }
        ViewPropertyAnimator viewPropertyAnimator2 = this.Y;
        if (viewPropertyAnimator2 != null) {
            viewPropertyAnimator2.cancel();
            view.clearAnimation();
        }
        this.X = 2;
        Iterator it2 = linkedHashSet.iterator();
        if (it2.hasNext()) {
            throw cd2.k(it2);
        }
        this.Y = view.animate().translationY(0).setInterpolator(this.U).setDuration(this.S).setListener(new x3(this, 5));
    }

    @Override // defpackage.bk0
    public boolean t(CoordinatorLayout coordinatorLayout, View view, View view2, int i, int i2) {
        return i == 2;
    }

    public HideBottomViewOnScrollBehavior(Context context, AttributeSet attributeSet) {
    }
}
