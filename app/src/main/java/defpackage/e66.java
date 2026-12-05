package defpackage;

import android.view.View;
import androidx.core.widget.NestedScrollView;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class e66 {
    public static void a(rf1 rf1Var, b0 b0Var, b0 b0Var2) {
        try {
            e65.c(pu4.a, bv2.d(bv2.a(b0Var, b0Var2, rf1Var)));
        } catch (Throwable th) {
            b0Var2.resumeWith(o56.a(th));
            throw th;
        }
    }

    public static void b(View view, NestedScrollView nestedScrollView) {
        boolean z = nestedScrollView.canScrollVertically(1) && ((float) nestedScrollView.getScrollY()) < ((float) 48) * nestedScrollView.getResources().getDisplayMetrics().density;
        if (xv1.a(view.getTag(), Boolean.valueOf(z))) {
            return;
        }
        view.setTag(Boolean.valueOf(z));
        view.animate().cancel();
        if (!z) {
            view.animate().alpha(0.0f).setDuration(150L).withEndAction(new w5(11, view)).start();
            return;
        }
        if (view.getVisibility() != 0) {
            view.setAlpha(0.0f);
            view.setVisibility(0);
        }
        view.animate().alpha(0.9f).setDuration(150L).start();
    }
}
