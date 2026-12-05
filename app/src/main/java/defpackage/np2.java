package defpackage;

import android.view.View;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.google.android.material.internal.NavigationMenuView;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class np2 extends rh3 {
    public final /* synthetic */ qp2 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public np2(qp2 qp2Var, NavigationMenuView navigationMenuView) {
        super(navigationMenuView);
        this.f = qp2Var;
    }

    @Override // defpackage.rh3, defpackage.o2
    public final void d(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        super.d(view, accessibilityNodeInfoCompat);
        qp2 qp2Var = this.f.V.d;
        int i = 0;
        for (int i2 = 0; i2 < qp2Var.V.a.size(); i2++) {
            int itemViewType = qp2Var.V.getItemViewType(i2);
            if (itemViewType == 0 || itemViewType == 1) {
                i++;
            }
        }
        accessibilityNodeInfoCompat.setCollectionInfo(AccessibilityNodeInfoCompat.CollectionInfoCompat.obtain(i, 1, false));
    }
}
