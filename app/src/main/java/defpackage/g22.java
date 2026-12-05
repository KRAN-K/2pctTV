package defpackage;

import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.sidesheet.SideSheetBehavior;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class g22 extends v66 {
    public final /* synthetic */ int a;
    public final SideSheetBehavior b;

    public /* synthetic */ g22(SideSheetBehavior sideSheetBehavior, int i) {
        this.a = i;
        this.b = sideSheetBehavior;
    }

    @Override // defpackage.v66
    public final int b(ViewGroup.MarginLayoutParams marginLayoutParams) {
        switch (this.a) {
            case 0:
                return marginLayoutParams.leftMargin;
            default:
                return marginLayoutParams.rightMargin;
        }
    }

    @Override // defpackage.v66
    public final float c(int i) {
        switch (this.a) {
            case 0:
                float fG = g();
                return (i - fG) / (f() - fG);
            default:
                float f = this.b.d0;
                return (f - i) / (f - f());
        }
    }

    @Override // defpackage.v66
    public final int e(ViewGroup.MarginLayoutParams marginLayoutParams) {
        switch (this.a) {
            case 0:
                return marginLayoutParams.leftMargin;
            default:
                return marginLayoutParams.rightMargin;
        }
    }

    @Override // defpackage.v66
    public final int f() {
        switch (this.a) {
            case 0:
                SideSheetBehavior sideSheetBehavior = this.b;
                return Math.max(0, sideSheetBehavior.e0 + sideSheetBehavior.f0);
            default:
                SideSheetBehavior sideSheetBehavior2 = this.b;
                return Math.max(0, (sideSheetBehavior2.d0 - sideSheetBehavior2.c0) - sideSheetBehavior2.f0);
        }
    }

    @Override // defpackage.v66
    public final int g() {
        switch (this.a) {
            case 0:
                SideSheetBehavior sideSheetBehavior = this.b;
                return (-sideSheetBehavior.c0) - sideSheetBehavior.f0;
            default:
                return this.b.d0;
        }
    }

    @Override // defpackage.v66
    public final int h() {
        switch (this.a) {
            case 0:
                return this.b.f0;
            default:
                return this.b.d0;
        }
    }

    @Override // defpackage.v66
    public final int i() {
        switch (this.a) {
            case 0:
                return -this.b.c0;
            default:
                return f();
        }
    }

    @Override // defpackage.v66
    public final int j(View view) {
        switch (this.a) {
            case 0:
                return view.getRight() + this.b.f0;
            default:
                return view.getLeft() - this.b.f0;
        }
    }

    @Override // defpackage.v66
    public final int k(CoordinatorLayout coordinatorLayout) {
        switch (this.a) {
            case 0:
                return coordinatorLayout.getLeft();
            default:
                return coordinatorLayout.getRight();
        }
    }

    @Override // defpackage.v66
    public final int l() {
        switch (this.a) {
            case 0:
                return 1;
            default:
                return 0;
        }
    }

    @Override // defpackage.v66
    public final boolean m(float f) {
        switch (this.a) {
            case 0:
                return f > 0.0f;
            default:
                return f < 0.0f;
        }
    }

    @Override // defpackage.v66
    public final boolean n(View view) {
        switch (this.a) {
            case 0:
                return view.getRight() < (f() - g()) / 2;
            default:
                return view.getLeft() > (f() + this.b.d0) / 2;
        }
    }

    @Override // defpackage.v66
    public final boolean o(float f, float f2) {
        switch (this.a) {
            case 0:
                return Math.abs(f) > Math.abs(f2) && Math.abs(f) > ((float) 500);
            default:
                return Math.abs(f) > Math.abs(f2) && Math.abs(f) > ((float) 500);
        }
    }

    @Override // defpackage.v66
    public final boolean q(View view, float f) {
        switch (this.a) {
            case 0:
                float left = view.getLeft();
                SideSheetBehavior sideSheetBehavior = this.b;
                float fAbs = Math.abs((f * sideSheetBehavior.b0) + left);
                sideSheetBehavior.getClass();
                return fAbs > 0.5f;
            default:
                float right = view.getRight();
                SideSheetBehavior sideSheetBehavior2 = this.b;
                float fAbs2 = Math.abs((f * sideSheetBehavior2.b0) + right);
                sideSheetBehavior2.getClass();
                return fAbs2 > 0.5f;
        }
    }

    @Override // defpackage.v66
    public final void r(ViewGroup.MarginLayoutParams marginLayoutParams, int i) {
        switch (this.a) {
            case 0:
                marginLayoutParams.leftMargin = i;
                break;
            default:
                marginLayoutParams.rightMargin = i;
                break;
        }
    }

    @Override // defpackage.v66
    public final void s(ViewGroup.MarginLayoutParams marginLayoutParams, int i, int i2) {
        switch (this.a) {
            case 0:
                if (i <= this.b.d0) {
                    marginLayoutParams.leftMargin = i2;
                }
                break;
            default:
                int i3 = this.b.d0;
                if (i <= i3) {
                    marginLayoutParams.rightMargin = i3 - i;
                }
                break;
        }
    }
}
