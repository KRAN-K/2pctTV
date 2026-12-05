package defpackage;

import android.view.View;
import android.view.ViewTreeObserver;
import android.view.animation.DecelerateInterpolator;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class oa implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ ViewTreeObserver R;
    public final /* synthetic */ View S;

    public oa(ViewTreeObserver viewTreeObserver, View view) {
        this.R = viewTreeObserver;
        this.S = view;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        ViewTreeObserver viewTreeObserver = this.R;
        boolean zIsAlive = viewTreeObserver.isAlive();
        View view = this.S;
        if (zIsAlive) {
            viewTreeObserver.removeOnPreDrawListener(this);
        } else {
            view.getViewTreeObserver().removeOnPreDrawListener(this);
        }
        long jB = pa.b(180L);
        view.animate().alpha(1.0f).setDuration(jB).setInterpolator(new DecelerateInterpolator()).start();
        view.postDelayed(new w5(3, view), jB + ((long) 100));
        return true;
    }
}
