package defpackage;

import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.e;
import androidx.recyclerview.widget.f;
import androidx.viewpager2.widget.ViewPager2;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class t05 extends LinearLayoutManager {
    public final /* synthetic */ ViewPager2 E;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t05(ViewPager2 viewPager2) {
        super(1);
        this.E = viewPager2;
    }

    @Override // androidx.recyclerview.widget.e
    public final boolean B0(RecyclerView recyclerView, View view, Rect rect, boolean z, boolean z2) {
        return false;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final void S0(mh3 mh3Var, int[] iArr) {
        ViewPager2 viewPager2 = this.E;
        int offscreenPageLimit = viewPager2.getOffscreenPageLimit();
        if (offscreenPageLimit == -1) {
            super.S0(mh3Var, iArr);
            return;
        }
        int pageSize = viewPager2.getPageSize() * offscreenPageLimit;
        iArr[0] = pageSize;
        iArr[1] = pageSize;
    }

    @Override // androidx.recyclerview.widget.e
    public final void d0(f fVar, mh3 mh3Var, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        super.d0(fVar, mh3Var, accessibilityNodeInfoCompat);
        this.E.n0.getClass();
    }

    @Override // androidx.recyclerview.widget.e
    public final void f0(f fVar, mh3 mh3Var, View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        int iN;
        ViewPager2 viewPager2 = this.E.n0.d;
        int iN2 = 0;
        if (viewPager2.getOrientation() == 1) {
            viewPager2.a0.getClass();
            iN = e.N(view);
        } else {
            iN = 0;
        }
        if (viewPager2.getOrientation() == 0) {
            viewPager2.a0.getClass();
            iN2 = e.N(view);
        }
        accessibilityNodeInfoCompat.setCollectionItemInfo(AccessibilityNodeInfoCompat.CollectionItemInfoCompat.obtain(iN, 1, iN2, 1, false, false));
    }

    @Override // androidx.recyclerview.widget.e
    public final boolean u0(f fVar, mh3 mh3Var, int i, Bundle bundle) {
        this.E.n0.getClass();
        return super.u0(fVar, mh3Var, i, bundle);
    }
}
