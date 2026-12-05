package defpackage;

import android.view.View;
import android.view.ViewParent;
import com.google.android.material.behavior.SwipeDismissBehavior;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class w54 extends dc6 {
    public int a;
    public int b = -1;
    public final /* synthetic */ SwipeDismissBehavior c;

    public w54(SwipeDismissBehavior swipeDismissBehavior) {
        this.c = swipeDismissBehavior;
    }

    @Override // defpackage.dc6
    public final int a(int i, View view) {
        int width;
        int width2;
        int width3;
        WeakHashMap weakHashMap = zz4.a;
        boolean z = view.getLayoutDirection() == 1;
        int i2 = this.c.V;
        if (i2 == 0) {
            if (z) {
                width = this.a - view.getWidth();
                width2 = this.a;
            } else {
                width = this.a;
                width3 = view.getWidth();
                width2 = width3 + width;
            }
        } else if (i2 != 1) {
            width = this.a - view.getWidth();
            width2 = view.getWidth() + this.a;
        } else if (z) {
            width = this.a;
            width3 = view.getWidth();
            width2 = width3 + width;
        } else {
            width = this.a - view.getWidth();
            width2 = this.a;
        }
        return Math.min(Math.max(width, i), width2);
    }

    @Override // defpackage.dc6
    public final int b(int i, View view) {
        return view.getTop();
    }

    @Override // defpackage.dc6
    public final int d(View view) {
        return view.getWidth();
    }

    @Override // defpackage.dc6
    public final void i(int i, View view) {
        this.b = i;
        this.a = view.getLeft();
        ViewParent parent = view.getParent();
        if (parent != null) {
            SwipeDismissBehavior swipeDismissBehavior = this.c;
            swipeDismissBehavior.U = true;
            parent.requestDisallowInterceptTouchEvent(true);
            swipeDismissBehavior.U = false;
        }
    }

    @Override // defpackage.dc6
    public final void j(int i) {
        hn3 hn3Var = this.c.S;
        if (hn3Var != null) {
            at atVar = ((dt) hn3Var.S).t;
            if (i == 0) {
                r74.U().o0(atVar);
            } else if (i == 1 || i == 2) {
                r74.U().k0(atVar);
            }
        }
    }

    @Override // defpackage.dc6
    public final void k(View view, int i, int i2) {
        float width = view.getWidth();
        SwipeDismissBehavior swipeDismissBehavior = this.c;
        float f = width * swipeDismissBehavior.W;
        float width2 = view.getWidth() * swipeDismissBehavior.X;
        float fAbs = Math.abs(i - this.a);
        if (fAbs <= f) {
            view.setAlpha(1.0f);
        } else if (fAbs >= width2) {
            view.setAlpha(0.0f);
        } else {
            view.setAlpha(Math.min(Math.max(0.0f, 1.0f - ((fAbs - f) / (width2 - f))), 1.0f));
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0052  */
    /* JADX WARN: Code duplicated, block: B:29:0x0056  */
    /* JADX WARN: Code duplicated, block: B:32:0x005f  */
    /* JADX WARN: Code duplicated, block: B:33:0x0061  */
    /* JADX WARN: Code duplicated, block: B:35:0x0067  */
    @Override // defpackage.dc6
    public final void l(View view, float f, float f2) {
        int i;
        int left;
        int i2;
        hn3 hn3Var;
        this.b = -1;
        int width = view.getWidth();
        boolean z = false;
        SwipeDismissBehavior swipeDismissBehavior = this.c;
        if (f != 0.0f) {
            WeakHashMap weakHashMap = zz4.a;
            boolean z2 = view.getLayoutDirection() == 1;
            int i3 = swipeDismissBehavior.V;
            if (i3 != 2 && (i3 != 0 ? i3 != 1 || (!z2 ? f < 0.0f : f > 0.0f) : !z2 ? f > 0.0f : f < 0.0f)) {
                i = this.a;
            } else {
                if (f >= 0.0f) {
                    left = view.getLeft();
                    i2 = this.a;
                    if (left < i2) {
                        i = this.a - width;
                    } else {
                        i = i2 + width;
                    }
                } else {
                    i = this.a - width;
                }
                z = true;
            }
        } else {
            if (Math.abs(view.getLeft() - this.a) >= Math.round(view.getWidth() * 0.5f)) {
                if (f >= 0.0f) {
                    left = view.getLeft();
                    i2 = this.a;
                    if (left < i2) {
                        i = this.a - width;
                    } else {
                        i = i2 + width;
                    }
                } else {
                    i = this.a - width;
                }
                z = true;
            } else {
                i = this.a;
            }
        }
        if (swipeDismissBehavior.R.q(i, view.getTop())) {
            v00 v00Var = new v00(swipeDismissBehavior, view, z);
            WeakHashMap weakHashMap2 = zz4.a;
            view.postOnAnimation(v00Var);
        } else {
            if (!z || (hn3Var = swipeDismissBehavior.S) == null) {
                return;
            }
            hn3Var.v(view);
        }
    }

    @Override // defpackage.dc6
    public final boolean m(int i, View view) {
        int i2 = this.b;
        return (i2 == -1 || i2 == i) && this.c.w(view);
    }
}
