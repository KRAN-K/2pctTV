package defpackage;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.os.Build;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.animation.AccelerateInterpolator;
import java.lang.reflect.Method;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public abstract class pa {
    public static final f74 a = di5.e(l3.V);
    public static final f74 b = di5.e(l3.U);

    public static void a(Activity activity) {
        xv1.f(activity, "activity");
        g(activity);
        View viewFindViewById = activity.findViewById(R.id.content);
        if (viewFindViewById == null) {
            return;
        }
        viewFindViewById.animate().cancel();
        viewFindViewById.setAlpha(0.0f);
        ViewTreeObserver viewTreeObserver = viewFindViewById.getViewTreeObserver();
        viewTreeObserver.addOnPreDrawListener(new oa(viewTreeObserver, viewFindViewById));
    }

    public static long b(long j) {
        Object objA;
        e();
        try {
            Method method = (Method) b.getValue();
            Object objInvoke = method != null ? method.invoke(null, null) : null;
            objA = objInvoke instanceof Float ? (Float) objInvoke : null;
        } catch (Throwable th) {
            objA = o56.a(th);
        }
        Float f = (Float) (objA instanceof dm3 ? null : objA);
        float fFloatValue = f != null ? f.floatValue() : 1.0f;
        if (fFloatValue < 0.01f) {
            fFloatValue = 0.01f;
        }
        long j2 = (long) (j / fFloatValue);
        if (j2 < 1) {
            return 1L;
        }
        return j2;
    }

    public static Activity c(Context context) {
        xv1.f(context, "context");
        while (context instanceof ContextWrapper) {
            if (context instanceof Activity) {
                return (Activity) context;
            }
            context = ((ContextWrapper) context).getBaseContext();
            xv1.e(context, "getBaseContext(...)");
        }
        return null;
    }

    public static void d(Activity activity) {
        xv1.f(activity, "activity");
        if (activity.isFinishing()) {
            return;
        }
        View viewFindViewById = activity.findViewById(R.id.content);
        if (viewFindViewById == null) {
            activity.finish();
            g(activity);
            return;
        }
        y4 y4Var = new y4(activity, 1);
        long jB = b(130L);
        viewFindViewById.animate().cancel();
        viewFindViewById.animate().alpha(0.0f).setDuration(jB).setInterpolator(new AccelerateInterpolator()).withEndAction(y4Var).start();
        viewFindViewById.postDelayed(y4Var, jB + ((long) 100));
    }

    public static void e() {
        try {
            Method method = (Method) a.getValue();
            if (method != null) {
                method.invoke(null, Float.valueOf(1.0f));
            }
        } catch (Throwable th) {
            o56.a(th);
        }
    }

    public static void f(Activity activity, Intent intent) {
        xv1.f(activity, "activity");
        intent.addFlags(65536);
        try {
            activity.startActivity(intent);
            g(activity);
        } catch (RuntimeException e) {
            Object component = intent.getComponent();
            if (component == null) {
                component = intent.getAction();
            }
            e.getMessage();
            Objects.toString(component);
        }
    }

    public static void g(Activity activity) {
        if (Build.VERSION.SDK_INT >= 34) {
            try {
                activity.overrideActivityTransition(0, 0, 0);
                activity.overrideActivityTransition(1, 0, 0);
            } catch (Throwable th) {
                o56.a(th);
            }
        }
        activity.overridePendingTransition(0, 0);
    }
}
