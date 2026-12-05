package defpackage;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Build;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import android.widget.FrameLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.snackbar.SnackbarContentLayout;
import org.clipbox.player.R;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class cx3 extends dt {
    public static final int[] B = {R.attr.snackbarButtonStyle, R.attr.snackbarTextViewStyle};
    public boolean A;
    public final AccessibilityManager z;

    public cx3(Context context, ViewGroup viewGroup, SnackbarContentLayout snackbarContentLayout, SnackbarContentLayout snackbarContentLayout2) {
        super(context, viewGroup, snackbarContentLayout, snackbarContentLayout2);
        this.z = (AccessibilityManager) viewGroup.getContext().getSystemService("accessibility");
    }

    public static cx3 f(View view, int i, int i2) {
        return g(view, view.getResources().getText(i), i2);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x001e  */
    /* JADX WARN: Code duplicated, block: B:15:0x0026  */
    /* JADX WARN: Code duplicated, block: B:16:0x0029  */
    /* JADX WARN: Code duplicated, block: B:31:0x002c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:33:0x002a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:35:? A[LOOP:0: B:3:0x0002->B:35:?, LOOP_END, SYNTHETIC] */
    public static cx3 g(View view, CharSequence charSequence, int i) {
        ViewGroup viewGroup;
        Object parent;
        ViewGroup viewGroup2 = null;
        while (true) {
            if (view instanceof CoordinatorLayout) {
                viewGroup = (ViewGroup) view;
                break;
            }
            if (!(view instanceof FrameLayout)) {
                if (view != null) {
                    parent = view.getParent();
                    if (parent instanceof View) {
                        view = (View) parent;
                    } else {
                        view = null;
                    }
                }
                if (view == null) {
                    viewGroup = viewGroup2;
                    break;
                }
            } else {
                if (view.getId() == 16908290) {
                    viewGroup = (ViewGroup) view;
                    break;
                }
                viewGroup2 = (ViewGroup) view;
                if (view != null) {
                    parent = view.getParent();
                    if (parent instanceof View) {
                        view = (View) parent;
                    } else {
                        view = null;
                    }
                }
                if (view == null) {
                    viewGroup = viewGroup2;
                    break;
                }
            }
        }
        if (viewGroup == null) {
            throw new IllegalArgumentException("No suitable parent found from the given view. Please provide a valid view.");
        }
        Context context = viewGroup.getContext();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(B);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, -1);
        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(1, -1);
        typedArrayObtainStyledAttributes.recycle();
        SnackbarContentLayout snackbarContentLayout = (SnackbarContentLayout) layoutInflaterFrom.inflate((resourceId == -1 || resourceId2 == -1) ? R.layout.design_layout_snackbar_include : R.layout.mtrl_layout_snackbar_include, viewGroup, false);
        cx3 cx3Var = new cx3(context, viewGroup, snackbarContentLayout, snackbarContentLayout);
        ((SnackbarContentLayout) cx3Var.i.getChildAt(0)).getMessageView().setText(charSequence);
        cx3Var.k = i;
        return cx3Var;
    }

    /* JADX WARN: Code duplicated, block: B:4:0x000d  */
    public final void h() {
        r74 r74VarU = r74.U();
        AccessibilityManager accessibilityManager = this.z;
        int recommendedTimeoutMillis = this.k;
        boolean z = false;
        if (recommendedTimeoutMillis == -2) {
            recommendedTimeoutMillis = -2;
        } else if (Build.VERSION.SDK_INT >= 29) {
            recommendedTimeoutMillis = accessibilityManager.getRecommendedTimeoutMillis(recommendedTimeoutMillis, (this.A ? 4 : 0) | 3);
        } else if (this.A && accessibilityManager.isTouchExplorationEnabled()) {
            recommendedTimeoutMillis = -2;
        }
        at atVar = this.t;
        synchronized (r74VarU.S) {
            try {
                if (r74VarU.a0(atVar)) {
                    dx3 dx3Var = (dx3) r74VarU.U;
                    dx3Var.b = recommendedTimeoutMillis;
                    ((Handler) r74VarU.T).removeCallbacksAndMessages(dx3Var);
                    r74VarU.p0((dx3) r74VarU.U);
                    return;
                }
                dx3 dx3Var2 = (dx3) r74VarU.V;
                if (dx3Var2 != null && dx3Var2.a.get() == atVar) {
                    z = true;
                }
                if (z) {
                    ((dx3) r74VarU.V).b = recommendedTimeoutMillis;
                } else {
                    r74VarU.V = new dx3(recommendedTimeoutMillis, atVar);
                }
                dx3 dx3Var3 = (dx3) r74VarU.U;
                if (dx3Var3 == null || !r74VarU.B(dx3Var3, 4)) {
                    r74VarU.U = null;
                    r74VarU.r0();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
