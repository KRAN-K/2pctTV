package defpackage;

import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.core.view.accessibility.AccessibilityNodeProviderCompat;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class q71 extends AccessibilityNodeProviderCompat {
    public final /* synthetic */ r71 a;

    public q71(r71 r71Var) {
        this.a = r71Var;
    }

    @Override // androidx.core.view.accessibility.AccessibilityNodeProviderCompat
    public final AccessibilityNodeInfoCompat createAccessibilityNodeInfo(int i) {
        return AccessibilityNodeInfoCompat.obtain(this.a.r(i));
    }

    @Override // androidx.core.view.accessibility.AccessibilityNodeProviderCompat
    public final AccessibilityNodeInfoCompat findFocus(int i) {
        r71 r71Var = this.a;
        int i2 = i == 2 ? r71Var.k : r71Var.l;
        if (i2 == Integer.MIN_VALUE) {
            return null;
        }
        return createAccessibilityNodeInfo(i2);
    }

    @Override // androidx.core.view.accessibility.AccessibilityNodeProviderCompat
    public final boolean performAction(int i, int i2, Bundle bundle) {
        int i3;
        r71 r71Var = this.a;
        View view = r71Var.i;
        if (i == -1) {
            WeakHashMap weakHashMap = zz4.a;
            return view.performAccessibilityAction(i2, bundle);
        }
        if (i2 == 1) {
            return r71Var.w(i);
        }
        if (i2 == 2) {
            return r71Var.j(i);
        }
        if (i2 != 64) {
            if (i2 != 128) {
                return r71Var.s(i, i2, bundle);
            }
            if (r71Var.k != i) {
                return false;
            }
            r71Var.k = Integer.MIN_VALUE;
            view.invalidate();
            r71Var.x(i, 65536);
            return true;
        }
        AccessibilityManager accessibilityManager = r71Var.h;
        if (!accessibilityManager.isEnabled() || !accessibilityManager.isTouchExplorationEnabled() || (i3 = r71Var.k) == i) {
            return false;
        }
        if (i3 != Integer.MIN_VALUE) {
            r71Var.k = Integer.MIN_VALUE;
            view.invalidate();
            r71Var.x(i3, 65536);
        }
        r71Var.k = i;
        view.invalidate();
        r71Var.x(i, 32768);
        return true;
    }
}
