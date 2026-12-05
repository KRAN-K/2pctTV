package defpackage;

import android.view.View;
import android.widget.LinearLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.appbar.MaterialToolbar;
import java.util.Objects;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class w4 implements xt2 {
    public final CoordinatorLayout R;

    public w4(CoordinatorLayout coordinatorLayout, MaterialToolbar materialToolbar, LinearLayout linearLayout, LinearLayout linearLayout2) {
        this.R = coordinatorLayout;
    }

    @Override // defpackage.xt2
    public r55 E(View view, r55 r55Var) {
        p55 p55Var = r55Var.a;
        CoordinatorLayout coordinatorLayout = this.R;
        if (!Objects.equals(coordinatorLayout.h0, r55Var)) {
            coordinatorLayout.h0 = r55Var;
            boolean z = r55Var.d() > 0;
            coordinatorLayout.i0 = z;
            coordinatorLayout.setWillNotDraw(!z && coordinatorLayout.getBackground() == null);
            if (!p55Var.m()) {
                int childCount = coordinatorLayout.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = coordinatorLayout.getChildAt(i);
                    WeakHashMap weakHashMap = zz4.a;
                    if (childAt.getFitsSystemWindows() && ((ek0) childAt.getLayoutParams()).a != null && p55Var.m()) {
                        break;
                    }
                }
            }
            coordinatorLayout.requestLayout();
        }
        return r55Var;
    }

    public w4(CoordinatorLayout coordinatorLayout) {
        this.R = coordinatorLayout;
    }
}
