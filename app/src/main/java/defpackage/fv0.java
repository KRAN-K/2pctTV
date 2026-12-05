package defpackage;

import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class fv0 implements View.OnLayoutChangeListener {
    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        View childAt;
        xv1.f(view, "v");
        view.removeOnLayoutChangeListener(this);
        boolean z = view instanceof ViewGroup;
        ViewGroup viewGroup = z ? (ViewGroup) view : null;
        if (((viewGroup == null || (childAt = viewGroup.getChildAt(0)) == null) ? 0 : childAt.getHeight()) <= (view.getHeight() - view.getPaddingTop()) - view.getPaddingBottom()) {
            return;
        }
        view.setFocusable(true);
        view.setFocusableInTouchMode(false);
        ViewGroup viewGroup2 = z ? (ViewGroup) view : null;
        if (viewGroup2 != null) {
            viewGroup2.setDescendantFocusability(393216);
        }
        boolean z2 = xn4.a;
        xn4.e(view, 8.0f);
    }
}
