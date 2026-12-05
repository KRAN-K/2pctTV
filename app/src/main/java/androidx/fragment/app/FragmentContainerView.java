package androidx.fragment.app;

import android.animation.LayoutTransition;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import defpackage.cd2;
import defpackage.ce1;
import defpackage.ed1;
import defpackage.gd1;
import defpackage.if3;
import defpackage.ln;
import defpackage.lz4;
import defpackage.od1;
import defpackage.r55;
import defpackage.ud1;
import defpackage.xv1;
import defpackage.zc;
import defpackage.zz4;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.WeakHashMap;
import org.clipbox.player.R;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class FragmentContainerView extends FrameLayout {
    public final ArrayList R;
    public final ArrayList S;
    public View.OnApplyWindowInsetsListener T;
    public boolean U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FragmentContainerView(Context context, AttributeSet attributeSet) {
        String str;
        super(context, attributeSet, 0);
        xv1.f(context, "context");
        this.R = new ArrayList();
        this.S = new ArrayList();
        this.U = true;
        if (attributeSet != null) {
            String classAttribute = attributeSet.getClassAttribute();
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, if3.b, 0, 0);
            if (classAttribute == null) {
                classAttribute = typedArrayObtainStyledAttributes.getString(0);
                str = "android:name";
            } else {
                str = "class";
            }
            typedArrayObtainStyledAttributes.recycle();
            if (classAttribute == null || isInEditMode()) {
                return;
            }
            throw new UnsupportedOperationException("FragmentContainerView must be within a FragmentActivity to use " + str + "=\"" + classAttribute + '\"');
        }
    }

    public final void a(View view) {
        if (this.S.contains(view)) {
            this.R.add(view);
        }
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        xv1.f(view, "child");
        Object tag = view.getTag(R.id.fragment_container_view_tag);
        if ((tag instanceof ed1 ? (ed1) tag : null) != null) {
            super.addView(view, i, layoutParams);
            return;
        }
        throw new IllegalStateException(("Views added to a FragmentContainerView must be associated with a Fragment. View " + view + " is not associated with a Fragment.").toString());
    }

    @Override // android.view.ViewGroup, android.view.View
    public final WindowInsets dispatchApplyWindowInsets(WindowInsets windowInsets) {
        r55 r55VarH;
        xv1.f(windowInsets, "insets");
        r55 r55VarH2 = r55.h(null, windowInsets);
        View.OnApplyWindowInsetsListener onApplyWindowInsetsListener = this.T;
        if (onApplyWindowInsetsListener != null) {
            WindowInsets windowInsetsOnApplyWindowInsets = onApplyWindowInsetsListener.onApplyWindowInsets(this, windowInsets);
            xv1.e(windowInsetsOnApplyWindowInsets, "onApplyWindowInsetsListe…lyWindowInsets(v, insets)");
            r55VarH = r55.h(null, windowInsetsOnApplyWindowInsets);
        } else {
            WeakHashMap weakHashMap = zz4.a;
            WindowInsets windowInsetsG = r55VarH2.g();
            if (windowInsetsG != null) {
                WindowInsets windowInsetsB = lz4.b(this, windowInsetsG);
                if (!windowInsetsB.equals(windowInsetsG)) {
                    r55VarH2 = r55.h(this, windowInsetsB);
                }
            }
            r55VarH = r55VarH2;
        }
        if (!r55VarH.a.m()) {
            int childCount = getChildCount();
            for (int i = 0; i < childCount; i++) {
                zz4.b(getChildAt(i), r55VarH);
            }
        }
        return windowInsets;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        xv1.f(canvas, "canvas");
        if (this.U) {
            ArrayList arrayList = this.R;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                super.drawChild(canvas, (View) obj, getDrawingTime());
            }
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        xv1.f(canvas, "canvas");
        xv1.f(view, "child");
        if (this.U) {
            ArrayList arrayList = this.R;
            if (!arrayList.isEmpty() && arrayList.contains(view)) {
                return false;
            }
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // android.view.ViewGroup
    public final void endViewTransition(View view) {
        xv1.f(view, "view");
        this.S.remove(view);
        if (this.R.remove(view)) {
            this.U = true;
        }
        super.endViewTransition(view);
    }

    public final <F extends ed1> F getFragment() {
        zc zcVar;
        ed1 ed1Var;
        ud1 ud1VarN;
        View view = this;
        while (true) {
            zcVar = null;
            if (view == null) {
                ed1Var = null;
                break;
            }
            Object tag = view.getTag(R.id.fragment_container_view_tag);
            ed1Var = tag instanceof ed1 ? (ed1) tag : null;
            if (ed1Var != null) {
                break;
            }
            Object parent = view.getParent();
            view = parent instanceof View ? (View) parent : null;
        }
        if (ed1Var == null) {
            for (Context context = getContext(); context instanceof ContextWrapper; context = ((ContextWrapper) context).getBaseContext()) {
                if (context instanceof zc) {
                    zcVar = (zc) context;
                    break;
                }
            }
            if (zcVar == null) {
                throw new IllegalStateException("View " + this + " is not within a subclass of FragmentActivity.");
            }
            ud1VarN = zcVar.n();
        } else {
            if (!ed1Var.m()) {
                throw new IllegalStateException("The Fragment " + ed1Var + " that owns View " + this + " has already been destroyed. Nested fragments should always use the child FragmentManager.");
            }
            ud1VarN = ed1Var.g();
        }
        return (F) ud1VarN.A(getId());
    }

    @Override // android.view.View
    public final WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
        xv1.f(windowInsets, "insets");
        return windowInsets;
    }

    @Override // android.view.ViewGroup
    public final void removeAllViewsInLayout() {
        int childCount = getChildCount();
        while (true) {
            childCount--;
            if (-1 >= childCount) {
                super.removeAllViewsInLayout();
                return;
            } else {
                View childAt = getChildAt(childCount);
                xv1.e(childAt, "view");
                a(childAt);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void removeView(View view) {
        xv1.f(view, "view");
        a(view);
        super.removeView(view);
    }

    @Override // android.view.ViewGroup
    public final void removeViewAt(int i) {
        View childAt = getChildAt(i);
        xv1.e(childAt, "view");
        a(childAt);
        super.removeViewAt(i);
    }

    @Override // android.view.ViewGroup
    public final void removeViewInLayout(View view) {
        xv1.f(view, "view");
        a(view);
        super.removeViewInLayout(view);
    }

    @Override // android.view.ViewGroup
    public final void removeViews(int i, int i2) {
        int i3 = i + i2;
        for (int i4 = i; i4 < i3; i4++) {
            View childAt = getChildAt(i4);
            xv1.e(childAt, "view");
            a(childAt);
        }
        super.removeViews(i, i2);
    }

    @Override // android.view.ViewGroup
    public final void removeViewsInLayout(int i, int i2) {
        int i3 = i + i2;
        for (int i4 = i; i4 < i3; i4++) {
            View childAt = getChildAt(i4);
            xv1.e(childAt, "view");
            a(childAt);
        }
        super.removeViewsInLayout(i, i2);
    }

    public final void setDrawDisappearingViewsLast(boolean z) {
        this.U = z;
    }

    @Override // android.view.ViewGroup
    public void setLayoutTransition(LayoutTransition layoutTransition) {
        throw new UnsupportedOperationException("FragmentContainerView does not support Layout Transitions or animateLayoutChanges=\"true\".");
    }

    @Override // android.view.View
    public void setOnApplyWindowInsetsListener(View.OnApplyWindowInsetsListener onApplyWindowInsetsListener) {
        xv1.f(onApplyWindowInsetsListener, "listener");
        this.T = onApplyWindowInsetsListener;
    }

    @Override // android.view.ViewGroup
    public final void startViewTransition(View view) {
        xv1.f(view, "view");
        if (view.getParent() == this) {
            this.S.add(view);
        }
        super.startViewTransition(view);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FragmentContainerView(Context context, AttributeSet attributeSet, ud1 ud1Var) {
        View view;
        super(context, attributeSet);
        xv1.f(context, "context");
        xv1.f(attributeSet, "attrs");
        this.R = new ArrayList();
        this.S = new ArrayList();
        this.U = true;
        String classAttribute = attributeSet.getClassAttribute();
        int i = 0;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, if3.b, 0, 0);
        classAttribute = classAttribute == null ? typedArrayObtainStyledAttributes.getString(0) : classAttribute;
        String string = typedArrayObtainStyledAttributes.getString(1);
        typedArrayObtainStyledAttributes.recycle();
        int id = getId();
        ed1 ed1VarA = ud1Var.A(id);
        if (classAttribute != null && ed1VarA == null) {
            if (id == -1) {
                throw new IllegalStateException(cd2.p("FragmentContainerView must have an android:id to add Fragment ", classAttribute, string != null ? " with tag ".concat(string) : ""));
            }
            od1 od1VarD = ud1Var.D();
            context.getClassLoader();
            ed1 ed1VarA2 = od1VarD.a(classAttribute);
            xv1.e(ed1VarA2, "fm.fragmentFactory.insta…ontext.classLoader, name)");
            ed1VarA2.t0 = true;
            gd1 gd1Var = ed1VarA2.j0;
            if ((gd1Var == null ? null : gd1Var.R) != null) {
                ed1VarA2.t0 = true;
            }
            ln lnVar = new ln(ud1Var);
            lnVar.q = true;
            ed1VarA2.u0 = this;
            lnVar.e(getId(), ed1VarA2, string, 1);
            if (!lnVar.i) {
                ud1 ud1Var2 = lnVar.r;
                if (ud1Var2.u != null && !ud1Var2.H) {
                    ud1Var2.x(true);
                    lnVar.a(ud1Var2.J, ud1Var2.K);
                    ud1Var2.b = true;
                    try {
                        ud1Var2.Q(ud1Var2.J, ud1Var2.K);
                        ud1Var2.d();
                        ud1Var2.a0();
                        if (ud1Var2.I) {
                            ud1Var2.I = false;
                            ud1Var2.Y();
                        }
                        ((HashMap) ud1Var2.c.T).values().removeAll(Collections.singleton(null));
                    } catch (Throwable th) {
                        ud1Var2.d();
                        throw th;
                    }
                }
            } else {
                throw new IllegalStateException("This transaction is already being added to the back stack");
            }
        }
        ArrayList arrayListN = ud1Var.c.N();
        int size = arrayListN.size();
        while (i < size) {
            Object obj = arrayListN.get(i);
            i++;
            ce1 ce1Var = (ce1) obj;
            ed1 ed1Var = ce1Var.c;
            if (ed1Var.n0 == getId() && (view = ed1Var.v0) != null && view.getParent() == null) {
                ed1Var.u0 = this;
                ce1Var.b();
            }
        }
    }
}
