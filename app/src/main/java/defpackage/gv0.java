package defpackage;

import android.app.Dialog;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.HorizontalScrollView;
import android.widget.ListView;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.appcompat.app.AlertController$RecycleListView;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.slider.Slider;
import java.lang.reflect.Method;
import java.util.ArrayList;
import org.clipbox.player.R;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class gv0 {
    public static final int a = Color.parseColor("#E4E4E7");
    public static final int b = Color.parseColor("#9A9AA0");

    public static void a(ViewGroup viewGroup) {
        xv1.f(viewGroup, "v");
        viewGroup.setVerticalScrollBarEnabled(true);
        viewGroup.setScrollbarFadingEnabled(false);
        viewGroup.setScrollBarFadeDuration(0);
        try {
            viewGroup.setScrollBarDefaultDelayBeforeFade(Integer.MAX_VALUE);
        } catch (Throwable th) {
            o56.a(th);
        }
    }

    public static void b(k9 k9Var) {
        AlertController$RecycleListView alertController$RecycleListView = k9Var.W.f;
        if (alertController$RecycleListView != null) {
            a(alertController$RecycleListView);
        }
    }

    public static void c(t83 t83Var) {
        Object objA;
        try {
            Method declaredMethod = t83.class.getDeclaredMethod("getMenuListView", null);
            declaredMethod.setAccessible(true);
            Object objInvoke = declaredMethod.invoke(t83Var, null);
            objA = objInvoke instanceof ListView ? (ListView) objInvoke : null;
        } catch (Throwable th) {
            objA = o56.a(th);
        }
        ListView listView = (ListView) (objA instanceof dm3 ? null : objA);
        if (listView != null) {
            a(listView);
        }
    }

    public static void d(View view, ArrayList arrayList) {
        if ((view instanceof ScrollView) || (view instanceof HorizontalScrollView) || (view instanceof NestedScrollView) || (view instanceof RecyclerView)) {
            arrayList.add((ViewGroup) view);
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = viewGroup.getChildAt(i);
                xv1.e(childAt, "getChildAt(...)");
                d(childAt, arrayList);
            }
        }
    }

    public static View e(View view) {
        if ((view instanceof ScrollView) || (view instanceof NestedScrollView)) {
            return view;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = viewGroup.getChildAt(i);
                xv1.e(childAt, "getChildAt(...)");
                View viewE = e(childAt);
                if (viewE != null) {
                    return viewE;
                }
            }
        }
        return null;
    }

    public static ScrollView f(Context context, String str) {
        float f = context.getResources().getDisplayMetrics().density;
        TextView textView = new TextView(context);
        textView.setText(str);
        textView.setTextSize(15.0f);
        textView.setTextColor(context.getResources().getColor(R.color.text_secondary, context.getTheme()));
        textView.setLineSpacing(0.0f, 1.25f);
        int i = (int) (24 * f);
        int i2 = (int) (8 * f);
        textView.setPadding(i, i2, i, i2);
        ScrollView scrollView = new ScrollView(context);
        scrollView.addView(textView);
        a(scrollView);
        return scrollView;
    }

    public static void g(k9 k9Var) {
        q(k9Var.getWindow(), 0.62f);
        int[] iArr = {-1, -2, -3};
        for (int i = 0; i < 3; i++) {
            try {
                Button buttonG = k9Var.g(iArr[i]);
                if (buttonG != null) {
                    buttonG.setTextColor(a);
                }
            } catch (Throwable th) {
                o56.a(th);
            }
        }
        Window window = k9Var.getWindow();
        l(window != null ? window.getDecorView() : null);
    }

    public static void h(Slider slider) {
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(a);
        xv1.e(colorStateListValueOf, "valueOf(...)");
        try {
            slider.setThumbTintList(colorStateListValueOf);
            slider.setTrackActiveTintList(colorStateListValueOf);
            slider.setTrackInactiveTintList(ColorStateList.valueOf(Color.parseColor("#3A3A3E")));
            slider.setHaloTintList(ColorStateList.valueOf(Color.parseColor("#33E4E4E7")));
            slider.setTickActiveTintList(colorStateListValueOf);
            slider.setTickInactiveTintList(ColorStateList.valueOf(b));
        } catch (Throwable th) {
            o56.a(th);
        }
    }

    public static void i(View view) {
        int[] iArr = {android.R.id.button1, android.R.id.button2, android.R.id.button3};
        for (int i = 0; i < 3; i++) {
            View viewFindViewById = view.findViewById(iArr[i]);
            if (viewFindViewById != null && viewFindViewById.isShown()) {
                viewFindViewById.setTag(R.id.tv_focus_applied, null);
                xn4.b(viewFindViewById, -1.0f, false, 8);
            }
        }
    }

    public static GradientDrawable j(Context context, int i, int i2, boolean z) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadius(i * context.getResources().getDisplayMetrics().density);
        gradientDrawable.setColor(i2);
        if (z) {
            gradientDrawable.setStroke((int) (1 * context.getResources().getDisplayMetrics().density), Color.parseColor("#33FFFFFF"));
        }
        return gradientDrawable;
    }

    public static void l(View view) {
        if (view == null) {
            return;
        }
        Context context = view.getContext();
        xv1.e(context, "getContext(...)");
        if (c96.c(context)) {
            view.post(new w5(4, view));
        }
    }

    public static void m(k9 k9Var) {
        xv1.f(k9Var, "dialog");
        q(k9Var.getWindow(), 0.62f);
        Window window = k9Var.getWindow();
        Object obj = null;
        View decorView = window != null ? window.getDecorView() : null;
        if (decorView == null) {
            return;
        }
        Context context = decorView.getContext();
        xv1.e(context, "getContext(...)");
        if (c96.c(context)) {
            decorView.post(new g(decorView, obj, 27));
        }
    }

    public static void n(Dialog dialog, View view, boolean z, int i) {
        if ((i & 4) != 0) {
            z = true;
        }
        float f = (i & 8) != 0 ? 0.62f : 0.92f;
        xv1.f(dialog, "dialog");
        if (z) {
            q(dialog.getWindow(), f);
        }
        Window window = dialog.getWindow();
        View decorView = window != null ? window.getDecorView() : null;
        if (decorView == null) {
            return;
        }
        Context context = decorView.getContext();
        xv1.e(context, "getContext(...)");
        if (c96.c(context)) {
            decorView.post(new g(decorView, view, 27));
        }
    }

    public static void o(k9 k9Var) {
        q(k9Var.getWindow(), 0.62f);
        Window window = k9Var.getWindow();
        View decorView = window != null ? window.getDecorView() : null;
        if (decorView == null) {
            return;
        }
        Context context = decorView.getContext();
        xv1.e(context, "getContext(...)");
        if (c96.c(context)) {
            decorView.post(new w5(5, decorView));
        }
    }

    public static void p(zc zcVar) {
        View decorView;
        Window window = zcVar.getWindow();
        if (window == null || (decorView = window.getDecorView()) == null || !c96.c(zcVar)) {
            return;
        }
        decorView.post(new g(zcVar, decorView, 28));
    }

    public static void q(Window window, float f) {
        if (window == null) {
            return;
        }
        Context context = window.getContext();
        xv1.c(context);
        if (wa6.b(context)) {
            View decorView = window.getDecorView();
            xv1.e(decorView, "getDecorView(...)");
            oa6.c(decorView, null);
            window.setBackgroundDrawable(j(context, 20, hj0.a(context, R.color.tv_dialog_surface), false));
            DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
            window.setLayout((int) (displayMetrics.widthPixels * f), -2);
            window.getDecorView().post(new ev0(displayMetrics, window, f, 0));
        }
    }
}
