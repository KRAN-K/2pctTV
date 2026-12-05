package defpackage;

import android.view.View;
import android.view.ViewGroup;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.sidesheet.SideSheetBehavior;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class yu extends dc6 {
    public final /* synthetic */ int a;
    public final /* synthetic */ bk0 b;

    public /* synthetic */ yu(bk0 bk0Var, int i) {
        this.a = i;
        this.b = bk0Var;
    }

    @Override // defpackage.dc6
    public final int a(int i, View view) {
        switch (this.a) {
            case 0:
                return view.getLeft();
            default:
                SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) this.b;
                return zj5.b(i, sideSheetBehavior.R.i(), sideSheetBehavior.R.h());
        }
    }

    @Override // defpackage.dc6
    public final int b(int i, View view) {
        switch (this.a) {
            case 0:
                return zj5.b(i, ((BottomSheetBehavior) this.b).D(), e());
            default:
                return view.getTop();
        }
    }

    @Override // defpackage.dc6
    public int d(View view) {
        switch (this.a) {
            case 1:
                SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) this.b;
                return sideSheetBehavior.c0 + sideSheetBehavior.f0;
            default:
                return super.d(view);
        }
    }

    @Override // defpackage.dc6
    public int e() {
        switch (this.a) {
            case 0:
                BottomSheetBehavior bottomSheetBehavior = (BottomSheetBehavior) this.b;
                return bottomSheetBehavior.z0 ? bottomSheetBehavior.K0 : bottomSheetBehavior.x0;
            default:
                return super.e();
        }
    }

    @Override // defpackage.dc6
    public final void j(int i) {
        switch (this.a) {
            case 0:
                if (i == 1) {
                    BottomSheetBehavior bottomSheetBehavior = (BottomSheetBehavior) this.b;
                    if (bottomSheetBehavior.B0) {
                        bottomSheetBehavior.L(1);
                    }
                }
                break;
            default:
                if (i == 1) {
                    SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) this.b;
                    if (sideSheetBehavior.X) {
                        sideSheetBehavior.x(1);
                    }
                }
                break;
        }
    }

    @Override // defpackage.dc6
    public final void k(View view, int i, int i2) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        switch (this.a) {
            case 0:
                ((BottomSheetBehavior) this.b).z(i2);
                return;
            default:
                SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) this.b;
                WeakReference weakReference = sideSheetBehavior.h0;
                View view2 = weakReference != null ? (View) weakReference.get() : null;
                if (view2 != null && (marginLayoutParams = (ViewGroup.MarginLayoutParams) view2.getLayoutParams()) != null) {
                    sideSheetBehavior.R.s(marginLayoutParams, view.getLeft(), view.getRight());
                    view2.setLayoutParams(marginLayoutParams);
                }
                LinkedHashSet linkedHashSet = sideSheetBehavior.m0;
                if (linkedHashSet.isEmpty()) {
                    return;
                }
                sideSheetBehavior.R.c(i);
                Iterator it = linkedHashSet.iterator();
                if (it.hasNext()) {
                    throw cd2.k(it);
                }
                return;
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x005a  */
    /* JADX WARN: Code duplicated, block: B:29:0x0071  */
    /* JADX WARN: Code duplicated, block: B:43:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:57:0x00e9  */
    @Override // defpackage.dc6
    public final void l(View view, float f, float f2) {
        int i;
        switch (this.a) {
            case 0:
                BottomSheetBehavior bottomSheetBehavior = (BottomSheetBehavior) this.b;
                int i2 = 6;
                if (f2 < 0.0f) {
                    if (bottomSheetBehavior.S) {
                        i2 = 3;
                    } else {
                        int top = view.getTop();
                        System.currentTimeMillis();
                        bottomSheetBehavior.getClass();
                        if (top <= bottomSheetBehavior.v0) {
                            i2 = 3;
                        }
                    }
                } else if (bottomSheetBehavior.z0 && bottomSheetBehavior.M(view, f2)) {
                    if (Math.abs(f) >= Math.abs(f2) || f2 <= bottomSheetBehavior.U) {
                        if (view.getTop() > (bottomSheetBehavior.D() + bottomSheetBehavior.K0) / 2) {
                            i2 = 5;
                        } else if (bottomSheetBehavior.S || Math.abs(view.getTop() - bottomSheetBehavior.D()) < Math.abs(view.getTop() - bottomSheetBehavior.v0)) {
                            i2 = 3;
                        }
                    } else {
                        i2 = 5;
                    }
                } else if (f2 == 0.0f || Math.abs(f) > Math.abs(f2)) {
                    int top2 = view.getTop();
                    if (!bottomSheetBehavior.S) {
                        int i3 = bottomSheetBehavior.v0;
                        if (top2 < i3) {
                            if (top2 < Math.abs(top2 - bottomSheetBehavior.x0)) {
                                i2 = 3;
                            } else {
                                bottomSheetBehavior.getClass();
                            }
                        } else if (Math.abs(top2 - i3) < Math.abs(top2 - bottomSheetBehavior.x0)) {
                            bottomSheetBehavior.getClass();
                        } else {
                            i2 = 4;
                        }
                    } else if (Math.abs(top2 - bottomSheetBehavior.u0) < Math.abs(top2 - bottomSheetBehavior.x0)) {
                        i2 = 3;
                    } else {
                        i2 = 4;
                    }
                } else if (bottomSheetBehavior.S) {
                    i2 = 4;
                } else {
                    int top3 = view.getTop();
                    if (Math.abs(top3 - bottomSheetBehavior.v0) < Math.abs(top3 - bottomSheetBehavior.x0)) {
                        bottomSheetBehavior.getClass();
                    } else {
                        i2 = 4;
                    }
                }
                bottomSheetBehavior.getClass();
                bottomSheetBehavior.N(view, i2, true);
                break;
            default:
                SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) this.b;
                if (!sideSheetBehavior.R.m(f)) {
                    if (!sideSheetBehavior.R.q(view, f)) {
                        if (f == 0.0f || Math.abs(f) <= Math.abs(f2)) {
                            int left = view.getLeft();
                            i = Math.abs(left - sideSheetBehavior.R.f()) < Math.abs(left - sideSheetBehavior.R.g()) ? 3 : 5;
                        }
                    } else if (sideSheetBehavior.R.o(f, f2) || sideSheetBehavior.R.n(view)) {
                    }
                }
                sideSheetBehavior.z(view, i, true);
                break;
        }
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0048  */
    @Override // defpackage.dc6
    public final boolean m(int i, View view) {
        WeakReference weakReference;
        WeakReference weakReference2;
        switch (this.a) {
            case 0:
                BottomSheetBehavior bottomSheetBehavior = (BottomSheetBehavior) this.b;
                int i2 = bottomSheetBehavior.C0;
                if (i2 != 1 && !bottomSheetBehavior.S0) {
                    if (i2 == 3 && bottomSheetBehavior.Q0 == i) {
                        WeakReference weakReference3 = bottomSheetBehavior.M0;
                        View view2 = weakReference3 != null ? (View) weakReference3.get() : null;
                        if (view2 == null || !view2.canScrollVertically(-1)) {
                            System.currentTimeMillis();
                            weakReference = bottomSheetBehavior.L0;
                            if (weakReference == null) {
                            }
                        }
                    } else {
                        System.currentTimeMillis();
                        weakReference = bottomSheetBehavior.L0;
                        if (weakReference == null && weakReference.get() == view) {
                            return true;
                        }
                    }
                }
                return false;
            default:
                SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) this.b;
                return (sideSheetBehavior.Y == 1 || (weakReference2 = sideSheetBehavior.g0) == null || weakReference2.get() != view) ? false : true;
        }
    }
}
