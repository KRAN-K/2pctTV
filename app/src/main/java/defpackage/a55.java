package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.PathInterpolator;
import java.util.List;
import org.clipbox.player.R;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class a55 extends d55 {
    public static final PathInterpolator e = new PathInterpolator(0.0f, 1.1f, 0.0f, 1.0f);
    public static final a91 f = new a91(0);
    public static final DecelerateInterpolator g = new DecelerateInterpolator();

    public static void e(View view) {
        zi0 zi0VarJ = j(view);
        if (zi0VarJ != null) {
            ((View) zi0VarJ.V).setTranslationY(0.0f);
            return;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                e(viewGroup.getChildAt(i));
            }
        }
    }

    public static void f(View view, WindowInsets windowInsets, boolean z) {
        zi0 zi0VarJ = j(view);
        if (zi0VarJ != null) {
            zi0VarJ.S = windowInsets;
            if (!z) {
                View view2 = (View) zi0VarJ.V;
                int[] iArr = (int[]) zi0VarJ.W;
                view2.getLocationOnScreen(iArr);
                z = true;
                zi0VarJ.T = iArr[1];
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                f(viewGroup.getChildAt(i), windowInsets, z);
            }
        }
    }

    public static void g(View view, r55 r55Var, List list) {
        zi0 zi0VarJ = j(view);
        if (zi0VarJ != null) {
            zi0VarJ.a(r55Var, list);
            return;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                g(viewGroup.getChildAt(i), r55Var, list);
            }
        }
    }

    public static void h(View view, rt0 rt0Var) {
        zi0 zi0VarJ = j(view);
        if (zi0VarJ != null) {
            View view2 = (View) zi0VarJ.V;
            int[] iArr = (int[]) zi0VarJ.W;
            view2.getLocationOnScreen(iArr);
            int i = zi0VarJ.T - iArr[1];
            zi0VarJ.U = i;
            view2.setTranslationY(i);
            return;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                h(viewGroup.getChildAt(i2), rt0Var);
            }
        }
    }

    public static WindowInsets i(View view, WindowInsets windowInsets) {
        return view.getTag(R.id.tag_on_apply_window_listener) != null ? windowInsets : view.onApplyWindowInsets(windowInsets);
    }

    public static zi0 j(View view) {
        Object tag = view.getTag(R.id.tag_window_insets_animation_callback);
        if (tag instanceof z45) {
            return ((z45) tag).a;
        }
        return null;
    }
}
