package defpackage;

import android.app.Activity;
import android.app.FragmentManager;
import android.os.Build;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class wj3 {
    /* JADX WARN: Multi-variable type inference failed */
    public static void a(Activity activity, q22 q22Var) {
        f32 f32VarE;
        xv1.f(q22Var, "event");
        if (!(activity instanceof d32) || (f32VarE = ((d32) activity).e()) == null) {
            return;
        }
        f32VarE.d(q22Var);
    }

    public static void b(Activity activity) {
        if (Build.VERSION.SDK_INT >= 29) {
            yj3.a.Companion.getClass();
            activity.registerActivityLifecycleCallbacks(new yj3.a());
        }
        FragmentManager fragmentManager = activity.getFragmentManager();
        if (fragmentManager.findFragmentByTag("androidx.lifecycle.LifecycleDispatcher.report_fragment_tag") == null) {
            fragmentManager.beginTransaction().add(new yj3(), "androidx.lifecycle.LifecycleDispatcher.report_fragment_tag").commit();
            fragmentManager.executePendingTransactions();
        }
    }
}
