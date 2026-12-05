package defpackage;

import android.view.animation.Interpolator;
import android.widget.OverScroller;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.a;
import java.util.Arrays;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ph3 implements Runnable {
    public int R;
    public int S;
    public OverScroller T;
    public Interpolator U;
    public boolean V;
    public boolean W;
    public final /* synthetic */ RecyclerView X;

    public ph3(RecyclerView recyclerView) {
        this.X = recyclerView;
        vg3 vg3Var = RecyclerView.B1;
        this.U = vg3Var;
        this.V = false;
        this.W = false;
        this.T = new OverScroller(recyclerView.getContext(), vg3Var);
    }

    public final void a(int i, int i2) {
        RecyclerView recyclerView = this.X;
        recyclerView.setScrollState(2);
        this.S = 0;
        this.R = 0;
        Interpolator interpolator = this.U;
        vg3 vg3Var = RecyclerView.B1;
        if (interpolator != vg3Var) {
            this.U = vg3Var;
            this.T = new OverScroller(recyclerView.getContext(), vg3Var);
        }
        this.T.fling(0, 0, i, i2, Integer.MIN_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MAX_VALUE);
        b();
    }

    public final void b() {
        if (this.V) {
            this.W = true;
            return;
        }
        RecyclerView recyclerView = this.X;
        recyclerView.removeCallbacks(this);
        WeakHashMap weakHashMap = zz4.a;
        recyclerView.postOnAnimation(this);
    }

    public final void c(int i, int i2, int i3, Interpolator interpolator) {
        RecyclerView recyclerView = this.X;
        if (i3 == Integer.MIN_VALUE) {
            int iAbs = Math.abs(i);
            int iAbs2 = Math.abs(i2);
            boolean z = iAbs > iAbs2;
            int width = z ? recyclerView.getWidth() : recyclerView.getHeight();
            if (!z) {
                iAbs = iAbs2;
            }
            i3 = Math.min((int) (((iAbs / width) + 1.0f) * 300.0f), 2000);
        }
        int i4 = i3;
        if (interpolator == null) {
            interpolator = RecyclerView.B1;
        }
        if (this.U != interpolator) {
            this.U = interpolator;
            this.T = new OverScroller(recyclerView.getContext(), interpolator);
        }
        this.S = 0;
        this.R = 0;
        recyclerView.setScrollState(2);
        this.T.startScroll(0, 0, i, i2, i4);
        b();
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        RecyclerView recyclerView = this.X;
        int[] iArr = recyclerView.m1;
        if (recyclerView.h0 == null) {
            recyclerView.removeCallbacks(this);
            this.T.abortAnimation();
            return;
        }
        this.W = false;
        this.V = true;
        recyclerView.p();
        OverScroller overScroller = this.T;
        if (overScroller.computeScrollOffset()) {
            int currX = overScroller.getCurrX();
            int currY = overScroller.getCurrY();
            int i6 = currX - this.R;
            int i7 = currY - this.S;
            this.R = currX;
            this.S = currY;
            int iO = RecyclerView.o(i6, recyclerView.D0, recyclerView.F0, recyclerView.getWidth());
            int iO2 = RecyclerView.o(i7, recyclerView.E0, recyclerView.G0, recyclerView.getHeight());
            int[] iArr2 = recyclerView.m1;
            iArr2[0] = 0;
            iArr2[1] = 0;
            if (recyclerView.v(iO, iO2, 1, iArr2, null)) {
                iO -= iArr[0];
                iO2 -= iArr[1];
            }
            if (recyclerView.getOverScrollMode() != 2) {
                recyclerView.n(iO, iO2);
            }
            if (recyclerView.g0 != null) {
                iArr[0] = 0;
                iArr[1] = 0;
                recyclerView.h0(iO, iO2, iArr);
                int i8 = iArr[0];
                int i9 = iArr[1];
                int i10 = iO - i8;
                int i11 = iO2 - i9;
                o32 o32Var = recyclerView.h0.e;
                if (o32Var != null && !o32Var.d && o32Var.e) {
                    int iB = recyclerView.Z0.b();
                    if (iB == 0) {
                        o32Var.j();
                    } else if (o32Var.a >= iB) {
                        o32Var.a = iB - 1;
                        o32Var.g(i8, i9);
                    } else {
                        o32Var.g(i8, i9);
                    }
                }
                i = i10;
                i3 = i8;
                i2 = i11;
                i4 = i9;
            } else {
                i = iO;
                i2 = iO2;
                i3 = 0;
                i4 = 0;
            }
            if (!recyclerView.k0.isEmpty()) {
                recyclerView.invalidate();
            }
            int[] iArr3 = recyclerView.m1;
            iArr3[0] = 0;
            iArr3[1] = 0;
            recyclerView.w(i3, i4, i, i2, null, 1, iArr3);
            int i12 = i - iArr[0];
            int i13 = i2 - iArr[1];
            if (i3 != 0 || i4 != 0) {
                recyclerView.x(i3, i4);
            }
            if (!recyclerView.awakenScrollBars()) {
                recyclerView.invalidate();
            }
            boolean z = overScroller.isFinished() || (((overScroller.getCurrX() == overScroller.getFinalX()) || i12 != 0) && ((overScroller.getCurrY() == overScroller.getFinalY()) || i13 != 0));
            o32 o32Var2 = recyclerView.h0.e;
            if ((o32Var2 == null || !o32Var2.d) && z) {
                if (recyclerView.getOverScrollMode() != 2) {
                    int currVelocity = (int) overScroller.getCurrVelocity();
                    if (i12 < 0) {
                        i5 = -currVelocity;
                    } else {
                        i5 = i12 > 0 ? currVelocity : 0;
                    }
                    if (i13 < 0) {
                        currVelocity = -currVelocity;
                    } else if (i13 <= 0) {
                        currVelocity = 0;
                    }
                    if (i5 < 0) {
                        recyclerView.z();
                        if (recyclerView.D0.isFinished()) {
                            recyclerView.D0.onAbsorb(-i5);
                        }
                    } else if (i5 > 0) {
                        recyclerView.A();
                        if (recyclerView.F0.isFinished()) {
                            recyclerView.F0.onAbsorb(i5);
                        }
                    }
                    if (currVelocity < 0) {
                        recyclerView.B();
                        if (recyclerView.E0.isFinished()) {
                            recyclerView.E0.onAbsorb(-currVelocity);
                        }
                    } else if (currVelocity > 0) {
                        recyclerView.y();
                        if (recyclerView.G0.isFinished()) {
                            recyclerView.G0.onAbsorb(currVelocity);
                        }
                    }
                    if (i5 != 0 || currVelocity != 0) {
                        WeakHashMap weakHashMap = zz4.a;
                        recyclerView.postInvalidateOnAnimation();
                    }
                }
                if (RecyclerView.z1) {
                    oa0 oa0Var = recyclerView.Y0;
                    int[] iArr4 = oa0Var.c;
                    if (iArr4 != null) {
                        Arrays.fill(iArr4, -1);
                    }
                    oa0Var.d = 0;
                }
            } else {
                b();
                a aVar = recyclerView.X0;
                if (aVar != null) {
                    aVar.a(i3, recyclerView, i4);
                }
            }
        }
        o32 o32Var3 = recyclerView.h0.e;
        if (o32Var3 != null && o32Var3.d) {
            o32Var3.g(0, 0);
        }
        this.V = false;
        if (!this.W) {
            recyclerView.setScrollState(0);
            recyclerView.q0(1);
        } else {
            recyclerView.removeCallbacks(this);
            WeakHashMap weakHashMap2 = zz4.a;
            recyclerView.postOnAnimation(this);
        }
    }
}
