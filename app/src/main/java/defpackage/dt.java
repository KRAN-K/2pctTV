package defpackage;

import android.accessibilityservice.AccessibilityServiceInfo;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityManager;
import android.view.animation.LinearInterpolator;
import com.google.android.material.behavior.SwipeDismissBehavior;
import com.google.android.material.snackbar.SnackbarContentLayout;
import java.util.List;
import java.util.WeakHashMap;
import org.clipbox.player.R;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class dt {
    public final int a;
    public final int b;
    public final int c;
    public final TimeInterpolator d;
    public final TimeInterpolator e;
    public final TimeInterpolator f;
    public final ViewGroup g;
    public final Context h;
    public final ct i;
    public final dj0 j;
    public int k;
    public final ys l;
    public int m;
    public int n;
    public int o;
    public int p;
    public int q;
    public boolean r;
    public final AccessibilityManager s;
    public final at t = new at(this);
    public static final a91 u = ab.b;
    public static final LinearInterpolator v = ab.a;
    public static final a91 w = ab.d;
    public static final int[] y = {R.attr.snackbarStyle};
    public static final Handler x = new Handler(Looper.getMainLooper(), new xs(0));

    public dt(Context context, ViewGroup viewGroup, View view, dj0 dj0Var) {
        int i = 0;
        this.l = new ys(this, i);
        if (view == null) {
            throw new IllegalArgumentException("Transient bottom bar must have non-null content");
        }
        if (dj0Var == null) {
            throw new IllegalArgumentException("Transient bottom bar must have non-null callback");
        }
        this.g = viewGroup;
        this.j = dj0Var;
        this.h = context;
        kk5.c(context, kk5.a, "Theme.AppCompat");
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(y);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, -1);
        typedArrayObtainStyledAttributes.recycle();
        ct ctVar = (ct) layoutInflaterFrom.inflate(resourceId != -1 ? R.layout.mtrl_layout_snackbar : R.layout.design_layout_snackbar, viewGroup, false);
        this.i = ctVar;
        ctVar.setBaseTransientBottomBar(this);
        if (view instanceof SnackbarContentLayout) {
            SnackbarContentLayout snackbarContentLayout = (SnackbarContentLayout) view;
            float actionTextColorAlpha = ctVar.getActionTextColorAlpha();
            if (actionTextColorAlpha != 1.0f) {
                snackbarContentLayout.S.setTextColor(sj5.f(sj5.b(R.attr.colorSurface, snackbarContentLayout), actionTextColorAlpha, snackbarContentLayout.S.getCurrentTextColor()));
            }
            snackbarContentLayout.setMaxInlineActionWidth(ctVar.getMaxInlineActionWidth());
        }
        ctVar.addView(view);
        WeakHashMap weakHashMap = zz4.a;
        ctVar.setAccessibilityLiveRegion(1);
        ctVar.setImportantForAccessibility(1);
        ctVar.setFitsSystemWindows(true);
        nz4.u(ctVar, new qk5(this, 8));
        zz4.m(ctVar, new zs(this, i));
        this.s = (AccessibilityManager) context.getSystemService("accessibility");
        this.c = o06.c(context, R.attr.motionDurationLong2, 250);
        this.a = o06.c(context, R.attr.motionDurationLong2, 150);
        this.b = o06.c(context, R.attr.motionDurationMedium1, 75);
        this.d = o06.d(context, R.attr.motionEasingEmphasizedInterpolator, v);
        this.f = o06.d(context, R.attr.motionEasingEmphasizedInterpolator, w);
        this.e = o06.d(context, R.attr.motionEasingEmphasizedInterpolator, u);
    }

    public final void a(int i) {
        r74 r74VarU = r74.U();
        at atVar = this.t;
        synchronized (r74VarU.S) {
            try {
                if (r74VarU.a0(atVar)) {
                    r74VarU.B((dx3) r74VarU.U, i);
                } else {
                    dx3 dx3Var = (dx3) r74VarU.V;
                    if (dx3Var != null && dx3Var.a.get() == atVar) {
                        r74VarU.B((dx3) r74VarU.V, i);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b() {
        r74 r74VarU = r74.U();
        at atVar = this.t;
        synchronized (r74VarU.S) {
            try {
                if (r74VarU.a0(atVar)) {
                    r74VarU.U = null;
                    if (((dx3) r74VarU.V) != null) {
                        r74VarU.r0();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        ViewParent parent = this.i.getParent();
        if (parent instanceof ViewGroup) {
            ((ViewGroup) parent).removeView(this.i);
        }
    }

    public final void c() {
        r74 r74VarU = r74.U();
        at atVar = this.t;
        synchronized (r74VarU.S) {
            try {
                if (r74VarU.a0(atVar)) {
                    r74VarU.p0((dx3) r74VarU.U);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void d() {
        List<AccessibilityServiceInfo> enabledAccessibilityServiceList;
        ct ctVar = this.i;
        AccessibilityManager accessibilityManager = this.s;
        if (accessibilityManager == null || ((enabledAccessibilityServiceList = accessibilityManager.getEnabledAccessibilityServiceList(1)) != null && enabledAccessibilityServiceList.isEmpty())) {
            ctVar.post(new ys(this, 2));
            return;
        }
        if (ctVar.getParent() != null) {
            ctVar.setVisibility(0);
        }
        c();
    }

    public final void e() {
        ct ctVar = this.i;
        ViewGroup.LayoutParams layoutParams = ctVar.getLayoutParams();
        if (!(layoutParams instanceof ViewGroup.MarginLayoutParams) || ctVar.d0 == null || ctVar.getParent() == null) {
            return;
        }
        int i = this.m;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        Rect rect = ctVar.d0;
        int i2 = rect.bottom + i;
        int i3 = rect.left + this.n;
        int i4 = rect.right + this.o;
        int i5 = rect.top;
        boolean z = (marginLayoutParams.bottomMargin == i2 && marginLayoutParams.leftMargin == i3 && marginLayoutParams.rightMargin == i4 && marginLayoutParams.topMargin == i5) ? false : true;
        if (z) {
            marginLayoutParams.bottomMargin = i2;
            marginLayoutParams.leftMargin = i3;
            marginLayoutParams.rightMargin = i4;
            marginLayoutParams.topMargin = i5;
            ctVar.requestLayout();
        }
        if ((z || this.q != this.p) && Build.VERSION.SDK_INT >= 29 && this.p > 0) {
            ViewGroup.LayoutParams layoutParams2 = ctVar.getLayoutParams();
            if ((layoutParams2 instanceof ek0) && (((ek0) layoutParams2).a instanceof SwipeDismissBehavior)) {
                ys ysVar = this.l;
                ctVar.removeCallbacks(ysVar);
                ctVar.post(ysVar);
            }
        }
    }
}
