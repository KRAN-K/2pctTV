package defpackage;

import android.view.View;
import android.view.ViewTreeObserver;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class wu2 implements ViewTreeObserver.OnPreDrawListener, View.OnAttachStateChangeListener {
    public final View R;
    public ViewTreeObserver S;
    public final Runnable T;

    public wu2(View view, Runnable runnable) {
        this.R = view;
        this.S = view.getViewTreeObserver();
        this.T = runnable;
    }

    public static void a(View view, Runnable runnable) {
        if (view == null) {
            throw new NullPointerException("view == null");
        }
        wu2 wu2Var = new wu2(view, runnable);
        view.getViewTreeObserver().addOnPreDrawListener(wu2Var);
        view.addOnAttachStateChangeListener(wu2Var);
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        boolean zIsAlive = this.S.isAlive();
        View view = this.R;
        if (zIsAlive) {
            this.S.removeOnPreDrawListener(this);
        } else {
            view.getViewTreeObserver().removeOnPreDrawListener(this);
        }
        view.removeOnAttachStateChangeListener(this);
        this.T.run();
        return true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        this.S = view.getViewTreeObserver();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        boolean zIsAlive = this.S.isAlive();
        View view2 = this.R;
        if (zIsAlive) {
            this.S.removeOnPreDrawListener(this);
        } else {
            view2.getViewTreeObserver().removeOnPreDrawListener(this);
        }
        view2.removeOnAttachStateChangeListener(this);
    }
}
