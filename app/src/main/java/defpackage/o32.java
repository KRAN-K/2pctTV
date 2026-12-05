package defpackage;

import android.content.Context;
import android.graphics.PointF;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import androidx.media3.exoplayer.ima.ImaServerSideAdInsertionUriBuilder;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.e;
import androidx.recyclerview.widget.g;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public class o32 {
    public int a = -1;
    public RecyclerView b;
    public e c;
    public boolean d;
    public boolean e;
    public View f;
    public final kh3 g;
    public final LinearInterpolator h;
    public final DecelerateInterpolator i;
    public PointF j;
    public final DisplayMetrics k;
    public boolean l;
    public float m;
    public int n;
    public int o;

    public o32(Context context) {
        kh3 kh3Var = new kh3();
        kh3Var.d = -1;
        kh3Var.f = false;
        kh3Var.g = 0;
        kh3Var.a = 0;
        kh3Var.b = 0;
        kh3Var.c = Integer.MIN_VALUE;
        kh3Var.e = null;
        this.g = kh3Var;
        this.h = new LinearInterpolator();
        this.i = new DecelerateInterpolator();
        this.l = false;
        this.n = 0;
        this.o = 0;
        this.k = context.getResources().getDisplayMetrics();
    }

    public static int a(int i, int i2, int i3, int i4, int i5) {
        if (i5 == -1) {
            return i3 - i;
        }
        if (i5 != 0) {
            if (i5 == 1) {
                return i4 - i2;
            }
            throw new IllegalArgumentException("snap preference should be one of the constants defined in SmoothScroller, starting with SNAP_");
        }
        int i6 = i3 - i;
        if (i6 > 0) {
            return i6;
        }
        int i7 = i4 - i2;
        if (i7 < 0) {
            return i7;
        }
        return 0;
    }

    public int b(View view, int i) {
        e eVar = this.c;
        if (eVar == null || !eVar.e()) {
            return 0;
        }
        dh3 dh3Var = (dh3) view.getLayoutParams();
        return a(eVar.C(view) - ((ViewGroup.MarginLayoutParams) dh3Var).leftMargin, eVar.F(view) + ((ViewGroup.MarginLayoutParams) dh3Var).rightMargin, eVar.K(), eVar.n - eVar.L(), i);
    }

    public int c(View view, int i) {
        e eVar = this.c;
        if (eVar == null || !eVar.f()) {
            return 0;
        }
        dh3 dh3Var = (dh3) view.getLayoutParams();
        return a(eVar.G(view) - ((ViewGroup.MarginLayoutParams) dh3Var).topMargin, eVar.A(view) + ((ViewGroup.MarginLayoutParams) dh3Var).bottomMargin, eVar.M(), eVar.o - eVar.J(), i);
    }

    public float d(DisplayMetrics displayMetrics) {
        return 25.0f / displayMetrics.densityDpi;
    }

    public int e(int i) {
        float fAbs = Math.abs(i);
        if (!this.l) {
            this.m = d(this.k);
            this.l = true;
        }
        return (int) Math.ceil(fAbs * this.m);
    }

    public PointF f(int i) {
        Object obj = this.c;
        if (obj instanceof lh3) {
            return ((lh3) obj).a(i);
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:50:0x00f8  */
    public final void g(int i, int i2) {
        PointF pointFF;
        RecyclerView recyclerView = this.b;
        if (this.a == -1 || recyclerView == null) {
            j();
        }
        if (this.d && this.f == null && this.c != null && (pointFF = f(this.a)) != null) {
            float f = pointFF.x;
            if (f != 0.0f || pointFF.y != 0.0f) {
                recyclerView.h0((int) Math.signum(f), (int) Math.signum(pointFF.y), null);
            }
        }
        this.d = false;
        View view = this.f;
        kh3 kh3Var = this.g;
        if (view != null) {
            this.b.getClass();
            g gVarN = RecyclerView.N(view);
            if ((gVarN != null ? gVarN.getLayoutPosition() : -1) == this.a) {
                View view2 = this.f;
                mh3 mh3Var = recyclerView.Z0;
                i(view2, kh3Var);
                kh3Var.a(recyclerView);
                j();
            } else {
                Log.e("RecyclerView", "Passed over target position while smooth scrolling.");
                this.f = null;
            }
        }
        if (this.e) {
            mh3 mh3Var2 = recyclerView.Z0;
            if (this.b.h0.x() == 0) {
                j();
            } else {
                int i3 = this.n;
                int i4 = i3 - i;
                if (i3 * i4 <= 0) {
                    i4 = 0;
                }
                this.n = i4;
                int i5 = this.o;
                int i6 = i5 - i2;
                if (i5 * i6 <= 0) {
                    i6 = 0;
                }
                this.o = i6;
                if (i4 == 0 && i6 == 0) {
                    PointF pointFF2 = f(this.a);
                    if (pointFF2 != null) {
                        float f2 = pointFF2.x;
                        if (f2 == 0.0f && pointFF2.y == 0.0f) {
                            kh3Var.d = this.a;
                            j();
                        } else {
                            float f3 = pointFF2.y;
                            float fSqrt = (float) Math.sqrt((f3 * f3) + (f2 * f2));
                            float f4 = pointFF2.x / fSqrt;
                            pointFF2.x = f4;
                            float f5 = pointFF2.y / fSqrt;
                            pointFF2.y = f5;
                            this.j = pointFF2;
                            this.n = (int) (f4 * 10000.0f);
                            this.o = (int) (f5 * 10000.0f);
                            int iE = e(ImaServerSideAdInsertionUriBuilder.DEFAULT_LOAD_VIDEO_TIMEOUT_MS);
                            int i7 = (int) (this.n * 1.2f);
                            int i8 = (int) (this.o * 1.2f);
                            kh3Var.a = i7;
                            kh3Var.b = i8;
                            kh3Var.c = (int) (iE * 1.2f);
                            kh3Var.e = this.h;
                            kh3Var.f = true;
                        }
                    } else {
                        kh3Var.d = this.a;
                        j();
                    }
                }
            }
            boolean z = kh3Var.d >= 0;
            kh3Var.a(recyclerView);
            if (z && this.e) {
                this.d = true;
                recyclerView.W0.b();
            }
        }
    }

    public void h() {
        this.o = 0;
        this.n = 0;
        this.j = null;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0015  */
    public void i(View view, kh3 kh3Var) {
        int i;
        PointF pointF = this.j;
        int i2 = 0;
        if (pointF != null) {
            float f = pointF.x;
            if (f == 0.0f) {
                i = 0;
            } else {
                i = f > 0.0f ? 1 : -1;
            }
        } else {
            i = 0;
        }
        int iB = b(view, i);
        PointF pointF2 = this.j;
        if (pointF2 != null) {
            float f2 = pointF2.y;
            if (f2 != 0.0f) {
                i2 = f2 > 0.0f ? 1 : -1;
            }
        }
        int iC = c(view, i2);
        int iCeil = (int) Math.ceil(((double) e((int) Math.sqrt((iC * iC) + (iB * iB)))) / 0.3356d);
        if (iCeil > 0) {
            kh3Var.a = -iB;
            kh3Var.b = -iC;
            kh3Var.c = iCeil;
            kh3Var.e = this.i;
            kh3Var.f = true;
        }
    }

    public final void j() {
        if (this.e) {
            this.e = false;
            h();
            this.b.Z0.a = -1;
            this.f = null;
            this.a = -1;
            this.d = false;
            e eVar = this.c;
            if (eVar.e == this) {
                eVar.e = null;
            }
            this.c = null;
            this.b = null;
        }
    }
}
