package defpackage;

import android.content.Context;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.view.FocusFinder;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.ViewParent;
import android.view.ViewPropertyAnimator;
import android.view.Window;
import android.widget.EditText;
import android.widget.HorizontalScrollView;
import android.widget.ScrollView;
import androidx.appcompat.widget.Toolbar;
import androidx.cardview.widget.CardView;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c;
import androidx.recyclerview.widget.e;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.button.MaterialButton;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.clipbox.player.R;
import org.clipbox.player.tv.widget.TvPanel;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class xn4 {
    public static volatile boolean a = false;
    public static volatile boolean b = true;
    public static final HashMap c = new HashMap();

    public static void a(View view, final float f, final boolean z, final df1 df1Var) {
        xv1.f(view, "view");
        final Context context = view.getContext();
        xv1.c(context);
        if (!m(context) && view.getTag(R.id.tv_focus_applied) == null) {
            Boolean bool = Boolean.TRUE;
            view.setTag(R.id.tv_focus_applied, bool);
            view.setFocusable(true);
            view.setFocusableInTouchMode(false);
            if ((view instanceof ViewGroup) && p((ViewGroup) view)) {
                e(view, f);
                return;
            }
            y(view);
            view.addOnAttachStateChangeListener(new wn4(0));
            final yh3 yh3Var = new yh3();
            final boolean z2 = b;
            view.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: sn4
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view2, boolean z3) {
                    ViewPropertyAnimator viewPropertyAnimatorAnimate = view2.animate();
                    boolean z4 = z;
                    float f2 = 1.0f;
                    ViewPropertyAnimator viewPropertyAnimatorScaleX = viewPropertyAnimatorAnimate.scaleX((z3 && z4) ? 1.08f : 1.0f);
                    if (z3 && z4) {
                        f2 = 1.08f;
                    }
                    viewPropertyAnimatorScaleX.scaleY(f2).setDuration(120L).start();
                    view2.setTranslationZ(z3 ? 8.0f : 0.0f);
                    view2.setForeground(z3 ? xn4.c(yh3Var, context, f, z2, view2) : null);
                    df1 df1Var2 = df1Var;
                    if (df1Var2 != null) {
                        df1Var2.invoke(Boolean.valueOf(z3));
                    }
                }
            });
            if (view.isFocused()) {
                Drawable drawableC = c(yh3Var, context, f, z2, view);
                if (z) {
                    view.setScaleX(1.08f);
                    view.setScaleY(1.08f);
                }
                view.setTranslationZ(8.0f);
                view.setForeground(drawableC);
                if (df1Var != null) {
                    df1Var.invoke(bool);
                }
            }
        }
    }

    public static /* synthetic */ void b(View view, float f, boolean z, int i) {
        if ((i & 2) != 0) {
            f = 8.0f;
        }
        if ((i & 4) != 0) {
            z = true;
        }
        a(view, f, z, null);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0060 A[PHI: r10
  0x0060: PHI (r10v10 float) = (r10v6 float), (r10v8 float), (r10v11 float) binds: [B:41:0x009a, B:36:0x008a, B:25:0x005d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:46:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:48:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:49:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:51:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:52:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:54:0x00be  */
    /* JADX WARN: Code duplicated, block: B:59:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:61:0x00db  */
    public static final Drawable c(yh3 yh3Var, Context context, float f, boolean z, View view) {
        CardView cardView;
        TvPanel tvPanel;
        Float fS;
        float fFloatValue;
        int height;
        float cornerRadius;
        Drawable drawable = (Drawable) yh3Var.R;
        if (drawable != null) {
            return drawable;
        }
        float f2 = view.getResources().getDisplayMetrics().density;
        if (f != -1.0f) {
            MaterialButton materialButton = view instanceof MaterialButton ? (MaterialButton) view : null;
            if (materialButton == null) {
                if (view instanceof CardView) {
                    cardView = (CardView) view;
                } else {
                    cardView = null;
                }
                if (cardView != null) {
                    fFloatValue = cardView.getRadius();
                } else {
                    tvPanel = view instanceof TvPanel ? (TvPanel) view : null;
                    if (tvPanel != null || tvPanel.getCornerRadius() <= 0.0f) {
                        fS = s(view.getBackground());
                        if (fS != null) {
                            fFloatValue = fS.floatValue();
                        }
                    } else {
                        fFloatValue = tvPanel.getCornerRadius();
                    }
                }
                f = fFloatValue / f2;
            } else {
                float height2 = materialButton.getHeight() > 0 ? materialButton.getHeight() / 2.0f : Float.MAX_VALUE;
                hk0 hk0Var = materialButton.getShapeAppearanceModel().e;
                xv1.e(hk0Var, "getTopLeftCornerSize(...)");
                if (hk0Var instanceof x) {
                    cornerRadius = ((x) hk0Var).a;
                    if (cornerRadius <= height2) {
                        height2 = cornerRadius;
                    }
                } else if ((hk0Var instanceof kj3) && materialButton.getHeight() > 0 && materialButton.getWidth() > 0) {
                    cornerRadius = hk0Var.a(new RectF(0.0f, 0.0f, materialButton.getWidth(), materialButton.getHeight()));
                    if (cornerRadius <= height2) {
                        height2 = cornerRadius;
                    }
                } else if (materialButton.getCornerRadius() > 0) {
                    cornerRadius = materialButton.getCornerRadius();
                    if (cornerRadius <= height2) {
                        height2 = cornerRadius;
                    }
                } else if (materialButton.getHeight() > 0) {
                    height = materialButton.getHeight();
                    fFloatValue = height / 2.0f;
                    f = fFloatValue / f2;
                } else {
                    if (view instanceof CardView) {
                        cardView = (CardView) view;
                    } else {
                        cardView = null;
                    }
                    if (cardView != null) {
                        fFloatValue = cardView.getRadius();
                    } else {
                        if (view instanceof TvPanel) {
                        }
                        if (tvPanel != null) {
                            fS = s(view.getBackground());
                            if (fS != null) {
                                fFloatValue = fS.floatValue();
                            }
                        } else {
                            fS = s(view.getBackground());
                            if (fS != null) {
                                fFloatValue = fS.floatValue();
                            }
                        }
                    }
                    f = fFloatValue / f2;
                }
                f = height2 / f2;
            }
        } else if (view.getHeight() > 0) {
            height = view.getHeight();
            fFloatValue = height / 2.0f;
            f = fFloatValue / f2;
        } else {
            f = 8.0f;
        }
        Drawable drawableQ = q(context, f, z);
        yh3Var.R = drawableQ;
        return drawableQ;
    }

    public static void d(View view) {
        if (view == null) {
            return;
        }
        Context context = view.getContext();
        xv1.e(context, "getContext(...)");
        if (!m(context) && view.getTag(R.id.tv_overscan_applied) == null) {
            view.setTag(R.id.tv_overscan_applied, Boolean.TRUE);
            int i = (int) (12 * view.getContext().getResources().getDisplayMetrics().density);
            view.setPadding(view.getPaddingLeft() + i, view.getPaddingTop() + i, view.getPaddingRight() + i, view.getPaddingBottom() + i);
        }
    }

    public static void e(View view, float f) {
        xv1.f(view, "view");
        Context context = view.getContext();
        xv1.e(context, "getContext(...)");
        if (m(context)) {
            return;
        }
        r(view);
        if (view.getTag(R.id.tv_focus_applied) != null) {
            return;
        }
        view.setTag(R.id.tv_focus_applied, Boolean.TRUE);
        Context context2 = view.getContext();
        xv1.e(context2, "getContext(...)");
        Drawable drawableQ = q(context2, f, b);
        view.setOnFocusChangeListener(new tn4(drawableQ, view.getOnFocusChangeListener(), 0));
        if (view.isFocused()) {
            view.setForeground(drawableQ);
        }
    }

    public static void f(View view, float f) {
        xv1.f(view, "view");
        Context context = view.getContext();
        xv1.c(context);
        if (!m(context) && view.getTag(R.id.tv_focus_applied) == null) {
            view.setTag(R.id.tv_focus_applied, Boolean.TRUE);
            y(view);
            Drawable drawableQ = q(context, f, b);
            view.setOnFocusChangeListener(new tn4(drawableQ, view.getOnFocusChangeListener(), 1));
            if (view.isFocused()) {
                view.setForeground(drawableQ);
            }
        }
    }

    public static void g(View view, float f) {
        xv1.f(view, "root");
        Context context = view.getContext();
        xv1.e(context, "getContext(...)");
        if (m(context)) {
            return;
        }
        boolean z = view instanceof EditText;
        x(view);
        boolean z2 = view instanceof ViewGroup;
        boolean z3 = z2 && n((ViewGroup) view);
        if (!z && !z3 && (view.isClickable() || view.isFocusable())) {
            b(view, f, false, 8);
        }
        if (!(view instanceof RecyclerView) && z2) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = viewGroup.getChildAt(i);
                xv1.e(childAt, "getChildAt(...)");
                g(childAt, f);
            }
        }
    }

    public static /* synthetic */ void h(View view, float f, int i) {
        if ((i & 2) != 0) {
            f = 8.0f;
        }
        g(view, f);
    }

    public static RecyclerView i(View view) {
        if (view instanceof RecyclerView) {
            RecyclerView recyclerView = (RecyclerView) view;
            e layoutManager = recyclerView.getLayoutManager();
            LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
            if (linearLayoutManager != null && linearLayoutManager.p == 0) {
                return recyclerView;
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = viewGroup.getChildAt(i);
                xv1.e(childAt, "getChildAt(...)");
                RecyclerView recyclerViewI = i(childAt);
                if (recyclerViewI != null) {
                    return recyclerViewI;
                }
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0043  */
    /* JADX WARN: Code duplicated, block: B:24:0x0054  */
    /* JADX WARN: Code duplicated, block: B:32:0x006f  */
    /* JADX WARN: Code duplicated, block: B:38:0x006a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:39:0x0063 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:42:0x0052 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    public static boolean j(int i, View view) {
        ArrayList<View> arrayList;
        int size;
        int i2;
        View view2;
        View view3;
        View view4;
        View viewS;
        RecyclerView recyclerViewI = i(view);
        if (recyclerViewI == null) {
            arrayList = new ArrayList<>();
            view.addFocusables(arrayList, 130, 0);
            size = arrayList.size();
            i2 = 0;
            while (true) {
                if (i2 >= size) {
                    view2 = null;
                    break;
                }
                view2 = arrayList.get(i2);
                i2++;
                view4 = view2;
                if (!view4.isShown() && view4.isFocusable()) {
                    break;
                }
            }
            view3 = view2;
            if (view3 != null || !view3.requestFocus()) {
                return false;
            }
        } else {
            c adapter = recyclerViewI.getAdapter();
            int itemCount = adapter != null ? adapter.getItemCount() : 0;
            if (itemCount <= 0) {
                arrayList = new ArrayList<>();
                view.addFocusables(arrayList, 130, 0);
                size = arrayList.size();
                i2 = 0;
                while (true) {
                    if (i2 >= size) {
                        view2 = null;
                        break;
                    }
                    view2 = arrayList.get(i2);
                    i2++;
                    view4 = view2;
                    if (!view4.isShown()) {
                    }
                }
                view3 = view2;
                if (view3 != null) {
                }
                return false;
            }
            int iD = q46.d(i, 0, itemCount - 1);
            e layoutManager = recyclerViewI.getLayoutManager();
            if (layoutManager == null || (viewS = layoutManager.s(iD)) == null || !viewS.requestFocus()) {
                int childCount = recyclerViewI.getChildCount();
                for (int i3 = 0; i3 < childCount; i3++) {
                    if (!recyclerViewI.getChildAt(i3).requestFocus()) {
                    }
                }
                arrayList = new ArrayList<>();
                view.addFocusables(arrayList, 130, 0);
                size = arrayList.size();
                i2 = 0;
                while (true) {
                    if (i2 >= size) {
                        view2 = null;
                        break;
                    }
                    view2 = arrayList.get(i2);
                    i2++;
                    view4 = view2;
                    if (!view4.isShown()) {
                    }
                }
                view3 = view2;
                if (view3 != null) {
                }
                return false;
            }
        }
        return true;
    }

    public static boolean k(RecyclerView recyclerView) {
        Object obj;
        int i = 0;
        if (recyclerView == null || !recyclerView.isShown()) {
            return false;
        }
        mv1 mv1VarH = q46.h(0, recyclerView.getChildCount());
        ArrayList arrayList = new ArrayList(kc0.B(mv1VarH, 10));
        Iterator it = mv1VarH.iterator();
        while (true) {
            lv1 lv1Var = (lv1) it;
            if (!lv1Var.T) {
                break;
            }
            arrayList.add(recyclerView.getChildAt(lv1Var.nextInt()));
        }
        int size = arrayList.size();
        while (true) {
            if (i >= size) {
                obj = null;
                break;
            }
            obj = arrayList.get(i);
            i++;
            View view = (View) obj;
            if (view.isShown() && view.hasFocusable()) {
                break;
            }
        }
        View view2 = (View) obj;
        return view2 == null ? recyclerView.requestFocus(130) : view2.requestFocus();
    }

    public static boolean l(View view) {
        if (view != null && view.isShown()) {
            x(view);
            ArrayList<View> arrayList = new ArrayList<>();
            view.addFocusables(arrayList, 130, 0);
            ArrayList arrayList2 = new ArrayList();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                View view2 = arrayList.get(i);
                i++;
                View view3 = view2;
                if (view3.isShown() && view3.getWidth() > 0) {
                    arrayList2.add(view2);
                }
            }
            if (!arrayList2.isEmpty()) {
                int[] iArr = new int[2];
                List<View> listO0 = ic0.o0(new dx(iArr, 17), arrayList2);
                for (View view4 : listO0) {
                    if (view4.getId() == -1) {
                        view4.setId(View.generateViewId());
                    }
                }
                Iterator it = listO0.iterator();
                int i2 = 0;
                while (true) {
                    Object obj = null;
                    if (!it.hasNext()) {
                        view.getLocationOnScreen(iArr);
                        int width = (view.getWidth() / 2) + iArr[0];
                        for (Object obj2 : listO0) {
                            ((View) obj2).getLocationOnScreen(iArr);
                            if (iArr[0] > width) {
                                obj = obj2;
                                break;
                            }
                        }
                        View view5 = (View) obj;
                        if (view5 == null) {
                            view5 = (View) ic0.U(listO0);
                        }
                        view5.setFocusable(true);
                        view5.setFocusableInTouchMode(true);
                        return view5.requestFocus();
                    }
                    Object next = it.next();
                    int i3 = i2 + 1;
                    if (i2 < 0) {
                        jc0.A();
                        throw null;
                    }
                    View view6 = (View) next;
                    View view7 = (View) ic0.W(i3, listO0);
                    if (view7 == null) {
                        view7 = view6;
                    }
                    view6.setNextFocusRightId(view7.getId());
                    View view8 = (View) ic0.W(i2 - 1, listO0);
                    if (view8 == null) {
                        view8 = view6;
                    }
                    view6.setNextFocusLeftId(view8.getId());
                    i2 = i3;
                }
            }
        }
        return false;
    }

    public static boolean m(Context context) {
        return (a || c96.c(context)) ? false : true;
    }

    public static boolean n(ViewGroup viewGroup) {
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            if (childAt.getVisibility() == 0) {
                if ((childAt instanceof EditText) || childAt.isFocusable() || childAt.isClickable()) {
                    return true;
                }
                if ((childAt instanceof ViewGroup) && n((ViewGroup) childAt)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean o(View view, View view2) {
        if (view == null || view2 == null) {
            return false;
        }
        for (ViewParent parent = view.getParent(); parent != null; parent = parent.getParent()) {
            if (parent == view2) {
                return true;
            }
        }
        return false;
    }

    public static boolean p(ViewGroup viewGroup) {
        return (viewGroup instanceof RecyclerView) || (viewGroup instanceof ScrollView) || (viewGroup instanceof HorizontalScrollView) || (viewGroup instanceof NestedScrollView) || (viewGroup instanceof ViewPager2);
    }

    public static Drawable q(Context context, float f, boolean z) {
        float f2 = context.getResources().getDisplayMetrics().density;
        float f3 = f * f2;
        j93 j93Var = j93.a;
        int i = j93.v(context).getInt("tv_focus_color", -1);
        int i2 = (int) (3.0f * f2);
        int i3 = (int) (f2 * 5.0f);
        if (!z) {
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setShape(0);
            float f4 = f3 - (i2 / 2.0f);
            gradientDrawable.setCornerRadius(f4 >= 0.0f ? f4 : 0.0f);
            gradientDrawable.setStroke(i2, i);
            gradientDrawable.setColor(0);
            return gradientDrawable;
        }
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setShape(0);
        float f5 = f3 - (i3 / 2.0f);
        if (f5 < 0.0f) {
            f5 = 0.0f;
        }
        gradientDrawable2.setCornerRadius(f5);
        gradientDrawable2.setStroke(i3, -1728053248);
        gradientDrawable2.setColor(0);
        GradientDrawable gradientDrawable3 = new GradientDrawable();
        gradientDrawable3.setShape(0);
        float f6 = f3 - (i2 / 2.0f);
        gradientDrawable3.setCornerRadius(f6 >= 0.0f ? f6 : 0.0f);
        gradientDrawable3.setStroke(i2, i);
        gradientDrawable3.setColor(0);
        return new LayerDrawable(new GradientDrawable[]{gradientDrawable2, gradientDrawable3});
    }

    public static void r(View view) {
        xv1.f(view, "view");
        if (view.getClipToOutline()) {
            return;
        }
        view.setOutlineProvider(ViewOutlineProvider.BOUNDS);
        view.setClipToOutline(true);
    }

    public static Float s(Drawable drawable) {
        float[] cornerRadii;
        Object objA;
        if (!(drawable instanceof GradientDrawable)) {
            if (drawable instanceof RippleDrawable ? true : drawable instanceof LayerDrawable) {
                xv1.d(drawable, "null cannot be cast to non-null type android.graphics.drawable.LayerDrawable");
                LayerDrawable layerDrawable = (LayerDrawable) drawable;
                if (layerDrawable.getNumberOfLayers() > 0 && layerDrawable.getLayerInsetLeft(0) == 0 && layerDrawable.getLayerInsetTop(0) == 0) {
                    return s(layerDrawable.getDrawable(0));
                }
            }
            return null;
        }
        try {
            cornerRadii = ((GradientDrawable) drawable).getCornerRadii();
        } catch (Throwable unused) {
            cornerRadii = null;
        }
        if (cornerRadii != null) {
            return null;
        }
        try {
            objA = Float.valueOf(((GradientDrawable) drawable).getCornerRadius());
        } catch (Throwable th) {
            objA = o56.a(th);
        }
        if (objA instanceof dm3) {
            objA = null;
        }
        Float f = (Float) objA;
        if (f == null || f.floatValue() <= 0.0f) {
            return null;
        }
        return f;
    }

    /* JADX WARN: Code duplicated, block: B:61:0x009f  */
    public static boolean t(View view, boolean z) {
        RecyclerView recyclerView;
        View viewE;
        int iL;
        int width;
        View viewS;
        if (view != null) {
            Context context = view.getContext();
            xv1.e(context, "getContext(...)");
            if (c96.c(context)) {
                Object parent = view.getParent();
                while (true) {
                    if (!(parent instanceof View)) {
                        recyclerView = null;
                        break;
                    }
                    recyclerView = parent instanceof RecyclerView ? (RecyclerView) parent : null;
                    e layoutManager = recyclerView != null ? recyclerView.getLayoutManager() : null;
                    LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
                    if (recyclerView != null && linearLayoutManager != null && linearLayoutManager.p == 0) {
                        break;
                    }
                    parent = ((View) parent).getParent();
                }
                if (recyclerView != null && (viewE = recyclerView.E(view)) != null && (iL = RecyclerView.L(viewE)) != -1) {
                    int i = z ? iL + 1 : iL - 1;
                    c adapter = recyclerView.getAdapter();
                    if (adapter != null) {
                        int itemCount = adapter.getItemCount();
                        recyclerView.toString();
                        if (i >= 0 && i < itemCount) {
                            e layoutManager2 = recyclerView.getLayoutManager();
                            if (layoutManager2 != null && (viewS = layoutManager2.s(i)) != null && viewS.requestFocus()) {
                                return true;
                            }
                            View childAt = recyclerView.getChildAt(0);
                            if (childAt != null) {
                                int width2 = childAt.getWidth();
                                Integer numValueOf = width2 > 0 ? Integer.valueOf(width2) : null;
                                if (numValueOf != null) {
                                    width = numValueOf.intValue();
                                } else {
                                    width = recyclerView.getWidth() / 4;
                                }
                            } else {
                                width = recyclerView.getWidth() / 4;
                            }
                            if (!z) {
                                width = -width;
                            }
                            recyclerView.k0(width, 0);
                            recyclerView.post(new oj(recyclerView, i, 7));
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public static final void u(int i, RecyclerView recyclerView, int i2) {
        e layoutManager = recyclerView.getLayoutManager();
        View viewS = layoutManager != null ? layoutManager.s(i) : null;
        if ((viewS == null || !viewS.requestFocus()) && i2 < 12) {
            recyclerView.postDelayed(new rn4(i2, recyclerView, i), 16L);
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0041  */
    public static boolean v(RecyclerView recyclerView, View view, boolean z) {
        View viewE;
        int iL;
        Integer numValueOf;
        View viewE2;
        if (view != null) {
            Context context = view.getContext();
            xv1.e(context, "getContext(...)");
            if (c96.c(context) && (viewE = recyclerView.E(view)) != null && (iL = RecyclerView.L(viewE)) != -1) {
                RecyclerView recyclerViewI = i(viewE);
                if (recyclerViewI == null || (viewE2 = recyclerViewI.E(view)) == null) {
                    numValueOf = null;
                } else {
                    int iL2 = RecyclerView.L(viewE2);
                    numValueOf = Integer.valueOf(iL2);
                    if (iL2 == -1) {
                        numValueOf = null;
                    }
                }
                if (numValueOf != null) {
                    c.put(Integer.valueOf(iL), Integer.valueOf(numValueOf.intValue()));
                }
                int i = z ? iL + 1 : iL - 1;
                if (i >= 0) {
                    c adapter = recyclerView.getAdapter();
                    if (i < (adapter != null ? adapter.getItemCount() : 0)) {
                        if (w(i, recyclerView, iL)) {
                            return true;
                        }
                        int height = viewE.getHeight();
                        Integer numValueOf2 = height > 0 ? Integer.valueOf(height) : null;
                        int iIntValue = numValueOf2 != null ? numValueOf2.intValue() : recyclerView.getHeight() / 3;
                        if (!z) {
                            iIntValue = -iIntValue;
                        }
                        recyclerView.k0(0, iIntValue);
                        recyclerView.post(new rn4(recyclerView, i, iL));
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static final boolean w(int i, RecyclerView recyclerView, int i2) {
        View viewS;
        e layoutManager = recyclerView.getLayoutManager();
        if (layoutManager == null || (viewS = layoutManager.s(i)) == null) {
            return false;
        }
        Integer numValueOf = Integer.valueOf(i);
        HashMap map = c;
        Integer num = (Integer) map.get(numValueOf);
        if (num == null && (num = (Integer) map.get(Integer.valueOf(i2))) == null) {
            num = 0;
        }
        return j(num.intValue(), viewS);
    }

    public static void x(View view) {
        if (view == null) {
            return;
        }
        Context context = view.getContext();
        xv1.e(context, "getContext(...)");
        if (c96.c(context) && (view instanceof Toolbar)) {
            ((Toolbar) view).setTouchscreenBlocksFocus(false);
        }
    }

    public static void y(View view) {
        ViewParent parent = view.getParent();
        for (int i = 0; (parent instanceof ViewGroup) && i < 4; i++) {
            ViewGroup viewGroup = (ViewGroup) parent;
            if (p(viewGroup)) {
                return;
            }
            viewGroup.setClipChildren(false);
            viewGroup.setClipToPadding(false);
            int childCount = viewGroup.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = viewGroup.getChildAt(i2);
                if ((childAt instanceof ViewGroup) && p((ViewGroup) childAt)) {
                    r(childAt);
                }
            }
            parent = viewGroup.getParent();
        }
    }

    public static boolean z(zc zcVar, View view) {
        View currentFocus;
        if (!c96.c(zcVar) || view == null || !view.isShown() || (currentFocus = zcVar.getCurrentFocus()) == null || o(currentFocus, view)) {
            return false;
        }
        Window window = zcVar.getWindow();
        View decorView = window != null ? window.getDecorView() : null;
        ViewGroup viewGroup = decorView instanceof ViewGroup ? (ViewGroup) decorView : null;
        if (viewGroup == null) {
            return false;
        }
        View viewFindNextFocus = FocusFinder.getInstance().findNextFocus(viewGroup, currentFocus, 33);
        if (viewFindNextFocus == null || o(viewFindNextFocus, view)) {
            return l(view);
        }
        return false;
    }
}
