package defpackage;

import android.R;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.viewpager2.widget.ViewPager2;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class x05 extends pc6 {
    public final v05 a = new v05(this);
    public final w05 b = new w05(this);
    public q05 c;
    public final /* synthetic */ ViewPager2 d;

    public x05(ViewPager2 viewPager2) {
        this.d = viewPager2;
    }

    public final void c() {
        int itemCount;
        int i = R.id.accessibilityActionPageLeft;
        ViewPager2 viewPager2 = this.d;
        zz4.j(R.id.accessibilityActionPageLeft, viewPager2);
        zz4.h(0, viewPager2);
        zz4.j(R.id.accessibilityActionPageRight, viewPager2);
        zz4.h(0, viewPager2);
        zz4.j(R.id.accessibilityActionPageUp, viewPager2);
        zz4.h(0, viewPager2);
        zz4.j(R.id.accessibilityActionPageDown, viewPager2);
        zz4.h(0, viewPager2);
        if (viewPager2.getAdapter() == null || (itemCount = viewPager2.getAdapter().getItemCount()) == 0 || !viewPager2.l0) {
            return;
        }
        int orientation = viewPager2.getOrientation();
        w05 w05Var = this.b;
        v05 v05Var = this.a;
        if (orientation != 0) {
            if (viewPager2.U < itemCount - 1) {
                zz4.k(viewPager2, new AccessibilityNodeInfoCompat.AccessibilityActionCompat(R.id.accessibilityActionPageDown, null), v05Var);
            }
            if (viewPager2.U > 0) {
                zz4.k(viewPager2, new AccessibilityNodeInfoCompat.AccessibilityActionCompat(R.id.accessibilityActionPageUp, null), w05Var);
                return;
            }
            return;
        }
        boolean z = viewPager2.a0.I() == 1;
        int i2 = z ? 16908360 : 16908361;
        if (z) {
            i = 16908361;
        }
        if (viewPager2.U < itemCount - 1) {
            zz4.k(viewPager2, new AccessibilityNodeInfoCompat.AccessibilityActionCompat(i2, null), v05Var);
        }
        if (viewPager2.U > 0) {
            zz4.k(viewPager2, new AccessibilityNodeInfoCompat.AccessibilityActionCompat(i, null), w05Var);
        }
    }
}
