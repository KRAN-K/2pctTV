package defpackage;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.core.view.accessibility.AccessibilityNodeProviderCompat;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.f;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class qh3 extends o2 {
    public final rh3 d;
    public final WeakHashMap e = new WeakHashMap();

    public qh3(rh3 rh3Var) {
        this.d = rh3Var;
    }

    @Override // defpackage.o2
    public final boolean a(View view, AccessibilityEvent accessibilityEvent) {
        o2 o2Var = (o2) this.e.get(view);
        return o2Var != null ? o2Var.a(view, accessibilityEvent) : this.a.dispatchPopulateAccessibilityEvent(view, accessibilityEvent);
    }

    @Override // defpackage.o2
    public final AccessibilityNodeProviderCompat b(View view) {
        o2 o2Var = (o2) this.e.get(view);
        return o2Var != null ? o2Var.b(view) : super.b(view);
    }

    @Override // defpackage.o2
    public final void c(View view, AccessibilityEvent accessibilityEvent) {
        o2 o2Var = (o2) this.e.get(view);
        if (o2Var != null) {
            o2Var.c(view, accessibilityEvent);
        } else {
            super.c(view, accessibilityEvent);
        }
    }

    @Override // defpackage.o2
    public final void d(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        rh3 rh3Var = this.d;
        RecyclerView recyclerView = rh3Var.d;
        RecyclerView recyclerView2 = rh3Var.d;
        boolean zP = recyclerView.P();
        View.AccessibilityDelegate accessibilityDelegate = this.a;
        if (zP || recyclerView2.getLayoutManager() == null) {
            accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat.unwrap());
            return;
        }
        recyclerView2.getLayoutManager().e0(view, accessibilityNodeInfoCompat);
        o2 o2Var = (o2) this.e.get(view);
        if (o2Var != null) {
            o2Var.d(view, accessibilityNodeInfoCompat);
        } else {
            accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat.unwrap());
        }
    }

    @Override // defpackage.o2
    public final void e(View view, AccessibilityEvent accessibilityEvent) {
        o2 o2Var = (o2) this.e.get(view);
        if (o2Var != null) {
            o2Var.e(view, accessibilityEvent);
        } else {
            super.e(view, accessibilityEvent);
        }
    }

    @Override // defpackage.o2
    public final boolean f(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
        o2 o2Var = (o2) this.e.get(viewGroup);
        return o2Var != null ? o2Var.f(viewGroup, view, accessibilityEvent) : this.a.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent);
    }

    @Override // defpackage.o2
    public final boolean g(View view, int i, Bundle bundle) {
        rh3 rh3Var = this.d;
        RecyclerView recyclerView = rh3Var.d;
        RecyclerView recyclerView2 = rh3Var.d;
        if (recyclerView.P() || recyclerView2.getLayoutManager() == null) {
            return super.g(view, i, bundle);
        }
        o2 o2Var = (o2) this.e.get(view);
        if (o2Var != null) {
            if (o2Var.g(view, i, bundle)) {
                return true;
            }
        } else if (super.g(view, i, bundle)) {
            return true;
        }
        f fVar = recyclerView2.getLayoutManager().b.T;
        return false;
    }

    @Override // defpackage.o2
    public final void h(View view, int i) {
        o2 o2Var = (o2) this.e.get(view);
        if (o2Var != null) {
            o2Var.h(view, i);
        } else {
            super.h(view, i);
        }
    }

    @Override // defpackage.o2
    public final void i(View view, AccessibilityEvent accessibilityEvent) {
        o2 o2Var = (o2) this.e.get(view);
        if (o2Var != null) {
            o2Var.i(view, accessibilityEvent);
        } else {
            super.i(view, accessibilityEvent);
        }
    }
}
