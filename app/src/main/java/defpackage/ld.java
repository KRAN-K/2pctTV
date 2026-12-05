package defpackage;

import android.content.Context;
import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import androidx.appcompat.widget.ActionBarContextView;
import java.lang.reflect.Method;
import java.util.WeakHashMap;
import org.clipbox.player.R;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ld implements xt2, pk2 {
    public final /* synthetic */ xd R;

    public /* synthetic */ ld(xd xdVar) {
        this.R = xdVar;
    }

    @Override // defpackage.xt2
    public r55 E(View view, r55 r55Var) {
        boolean z;
        boolean z2;
        int iD = r55Var.d();
        xd xdVar = this.R;
        Context context = xdVar.b0;
        int iD2 = r55Var.d();
        ActionBarContextView actionBarContextView = xdVar.m0;
        if (actionBarContextView == null || !(actionBarContextView.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            z = false;
        } else {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) xdVar.m0.getLayoutParams();
            boolean z3 = true;
            if (xdVar.m0.isShown()) {
                if (xdVar.U0 == null) {
                    xdVar.U0 = new Rect();
                    xdVar.V0 = new Rect();
                }
                Rect rect = xdVar.U0;
                Rect rect2 = xdVar.V0;
                rect.set(r55Var.b(), r55Var.d(), r55Var.c(), r55Var.a());
                ViewGroup viewGroup = xdVar.s0;
                if (Build.VERSION.SDK_INT >= 29) {
                    boolean z4 = l15.a;
                    j15.a(viewGroup, rect, rect2);
                } else {
                    if (!l15.a) {
                        l15.a = true;
                        try {
                            Method declaredMethod = View.class.getDeclaredMethod("computeFitSystemWindows", Rect.class, Rect.class);
                            l15.b = declaredMethod;
                            if (!declaredMethod.isAccessible()) {
                                l15.b.setAccessible(true);
                            }
                        } catch (NoSuchMethodException unused) {
                        }
                    }
                    Method method = l15.b;
                    if (method != null) {
                        try {
                            method.invoke(viewGroup, rect, rect2);
                        } catch (Exception unused2) {
                        }
                    }
                }
                int i = rect.top;
                int i2 = rect.left;
                int i3 = rect.right;
                ViewGroup viewGroup2 = xdVar.s0;
                WeakHashMap weakHashMap = zz4.a;
                r55 r55VarA = oz4.a(viewGroup2);
                int iB = r55VarA == null ? 0 : r55VarA.b();
                int iC = r55VarA == null ? 0 : r55VarA.c();
                if (marginLayoutParams.topMargin == i && marginLayoutParams.leftMargin == i2 && marginLayoutParams.rightMargin == i3) {
                    z2 = false;
                } else {
                    marginLayoutParams.topMargin = i;
                    marginLayoutParams.leftMargin = i2;
                    marginLayoutParams.rightMargin = i3;
                    z2 = true;
                }
                if (i <= 0 || xdVar.u0 != null) {
                    View view2 = xdVar.u0;
                    if (view2 != null) {
                        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) view2.getLayoutParams();
                        int i4 = marginLayoutParams2.height;
                        int i5 = marginLayoutParams.topMargin;
                        if (i4 != i5 || marginLayoutParams2.leftMargin != iB || marginLayoutParams2.rightMargin != iC) {
                            marginLayoutParams2.height = i5;
                            marginLayoutParams2.leftMargin = iB;
                            marginLayoutParams2.rightMargin = iC;
                            xdVar.u0.setLayoutParams(marginLayoutParams2);
                        }
                    }
                } else {
                    View view3 = new View(context);
                    xdVar.u0 = view3;
                    view3.setVisibility(8);
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, marginLayoutParams.topMargin, 51);
                    layoutParams.leftMargin = iB;
                    layoutParams.rightMargin = iC;
                    xdVar.s0.addView(xdVar.u0, -1, layoutParams);
                }
                View view4 = xdVar.u0;
                z3 = view4 != null;
                if (z3 && view4.getVisibility() != 0) {
                    View view5 = xdVar.u0;
                    view5.setBackgroundColor((view5.getWindowSystemUiVisibility() & 8192) != 0 ? hj0.a(context, R.color.abc_decor_view_status_guard_light) : hj0.a(context, R.color.abc_decor_view_status_guard));
                }
                if (!xdVar.z0 && z3) {
                    iD2 = 0;
                }
                z = z3;
                z3 = z2;
            } else if (marginLayoutParams.topMargin != 0) {
                marginLayoutParams.topMargin = 0;
                z = false;
            } else {
                z = false;
                z3 = false;
            }
            if (z3) {
                xdVar.m0.setLayoutParams(marginLayoutParams);
            }
        }
        View view6 = xdVar.u0;
        if (view6 != null) {
            view6.setVisibility(z ? 0 : 8);
        }
        r55 r55VarF = iD != iD2 ? r55Var.f(r55Var.b(), iD2, r55Var.c(), r55Var.a()) : r55Var;
        WeakHashMap weakHashMap2 = zz4.a;
        WindowInsets windowInsetsG = r55VarF.g();
        if (windowInsetsG == null) {
            return r55VarF;
        }
        WindowInsets windowInsetsB = lz4.b(view, windowInsetsG);
        return !windowInsetsB.equals(windowInsetsG) ? r55.h(view, windowInsetsB) : r55VarF;
    }

    @Override // defpackage.pk2
    public boolean F(zj2 zj2Var) {
        Window.Callback callback;
        if (zj2Var != zj2Var.k()) {
            return true;
        }
        xd xdVar = this.R;
        if (!xdVar.x0 || (callback = xdVar.c0.getCallback()) == null || xdVar.I0) {
            return true;
        }
        callback.onMenuOpened(108, zj2Var);
        return true;
    }

    @Override // defpackage.pk2
    public void d(zj2 zj2Var, boolean z) {
        wd wdVar;
        zj2 zj2VarK = zj2Var.k();
        int i = 0;
        boolean z2 = zj2VarK != zj2Var;
        if (z2) {
            zj2Var = zj2VarK;
        }
        xd xdVar = this.R;
        wd[] wdVarArr = xdVar.D0;
        int length = wdVarArr != null ? wdVarArr.length : 0;
        while (true) {
            if (i < length) {
                wdVar = wdVarArr[i];
                if (wdVar != null && wdVar.h == zj2Var) {
                    break;
                } else {
                    i++;
                }
            } else {
                wdVar = null;
                break;
            }
        }
        if (wdVar != null) {
            if (!z2) {
                xdVar.u(wdVar, z);
            } else {
                xdVar.s(wdVar.a, wdVar, zj2VarK);
                xdVar.u(wdVar, true);
            }
        }
    }
}
