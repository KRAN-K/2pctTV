package defpackage;

import android.view.View;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.drawerlayout.widget.DrawerLayout;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ay0 extends o2 {
    public final /* synthetic */ int d;

    public /* synthetic */ ay0(int i) {
        this.d = i;
    }

    @Override // defpackage.o2
    public final void d(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        switch (this.d) {
            case 0:
                this.a.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat.unwrap());
                if (!DrawerLayout.k(view)) {
                    accessibilityNodeInfoCompat.setParent(null);
                }
                break;
            case 1:
                this.a.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat.unwrap());
                accessibilityNodeInfoCompat.setCollectionInfo(null);
                break;
            case 2:
                this.a.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat.unwrap());
                accessibilityNodeInfoCompat.setScrollable(false);
                break;
            default:
                this.a.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat.unwrap());
                accessibilityNodeInfoCompat.setCollectionInfo(null);
                break;
        }
    }
}
