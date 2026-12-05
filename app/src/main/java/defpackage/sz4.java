package defpackage;

import android.view.View;
import java.util.Objects;
import org.clipbox.player.R;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class sz4 {
    public static void a(View view, xz4 xz4Var) {
        vv3 vv3Var = (vv3) view.getTag(R.id.tag_unhandled_key_listeners);
        if (vv3Var == null) {
            vv3Var = new vv3();
            view.setTag(R.id.tag_unhandled_key_listeners, vv3Var);
        }
        Objects.requireNonNull(xz4Var);
        View.OnUnhandledKeyEventListener rz4Var = new rz4();
        vv3Var.put(xz4Var, rz4Var);
        view.addOnUnhandledKeyEventListener(rz4Var);
    }

    public static CharSequence b(View view) {
        return view.getAccessibilityPaneTitle();
    }

    public static boolean c(View view) {
        return view.isAccessibilityHeading();
    }

    public static boolean d(View view) {
        return view.isScreenReaderFocusable();
    }

    public static void e(View view, xz4 xz4Var) {
        View.OnUnhandledKeyEventListener onUnhandledKeyEventListener;
        vv3 vv3Var = (vv3) view.getTag(R.id.tag_unhandled_key_listeners);
        if (vv3Var == null || (onUnhandledKeyEventListener = (View.OnUnhandledKeyEventListener) vv3Var.getOrDefault(xz4Var, null)) == null) {
            return;
        }
        view.removeOnUnhandledKeyEventListener(onUnhandledKeyEventListener);
    }

    public static <T> T f(View view, int i) {
        return (T) view.requireViewById(i);
    }

    public static void g(View view, boolean z) {
        view.setAccessibilityHeading(z);
    }

    public static void h(View view, CharSequence charSequence) {
        view.setAccessibilityPaneTitle(charSequence);
    }

    public static void i(View view, xm xmVar) {
        view.setAutofillId(null);
    }

    public static void j(View view, boolean z) {
        view.setScreenReaderFocusable(z);
    }
}
