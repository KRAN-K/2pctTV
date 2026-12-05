package defpackage;

import android.view.View;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class hp2 extends o2 {
    public final /* synthetic */ int d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ ip2 f;

    public hp2(ip2 ip2Var, int i, boolean z) {
        this.f = ip2Var;
        this.d = i;
        this.e = z;
    }

    @Override // defpackage.o2
    public final void d(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        this.a.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat.unwrap());
        qp2 qp2Var = this.f.d;
        int i = this.d;
        int i2 = i;
        for (int i3 = 0; i3 < i; i3++) {
            if (qp2Var.V.getItemViewType(i3) == 2 || qp2Var.V.getItemViewType(i3) == 3) {
                i2--;
            }
        }
        accessibilityNodeInfoCompat.setCollectionItemInfo(AccessibilityNodeInfoCompat.CollectionItemInfoCompat.obtain(i2, 1, 1, 1, this.e, view.isSelected()));
    }
}
