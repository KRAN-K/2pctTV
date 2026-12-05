package defpackage;

import android.app.Activity;
import android.app.Application;
import android.os.Build;
import android.os.Handler;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class y4 implements Runnable {
    public final /* synthetic */ int R;
    public final /* synthetic */ Activity S;

    public /* synthetic */ y4(Activity activity, int i) {
        this.R = i;
        this.S = activity;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    @Override // java.lang.Runnable
    public final void run() {
        Object obj;
        ?? r5;
        ?? r4;
        switch (this.R) {
            case 0:
                Activity activity = this.S;
                if (activity.isFinishing()) {
                    return;
                }
                Handler handler = f5.g;
                Method method = f5.f;
                int i = Build.VERSION.SDK_INT;
                if (i >= 28) {
                    activity.recreate();
                    return;
                }
                e5 e5Var = 27;
                if (((i != 26 && i != 27) || method != null) && (f5.e != null || f5.d != null)) {
                    try {
                        Object obj2 = f5.c.get(activity);
                        if (obj2 != null && (obj = f5.b.get(activity)) != null) {
                            Application application = activity.getApplication();
                            e5Var = new e5(activity);
                            application.registerActivityLifecycleCallbacks(e5Var);
                            handler.post(new lg1(e5Var, obj2, 1));
                            application = (i == 26 || i == 27) ? 1 : 0;
                            try {
                                if (application != 0) {
                                    try {
                                        Boolean bool = Boolean.FALSE;
                                        method.invoke(obj, obj2, null, null, 0, bool, null, null, bool, bool);
                                    } catch (Throwable th) {
                                        th = th;
                                        r4 = application;
                                        r5 = e5Var;
                                        handler.post(new kg1(r4, r5, 2));
                                        throw th;
                                    }
                                } else {
                                    activity.recreate();
                                }
                                handler.post(new kg1(application, e5Var, 2));
                                return;
                            } catch (Throwable th2) {
                                th = th2;
                                r4 = application;
                                r5 = e5Var;
                            }
                        }
                    } catch (Throwable unused) {
                    }
                }
                activity.recreate();
                return;
            default:
                Activity activity2 = this.S;
                xv1.f(activity2, "$activity");
                if (activity2.isFinishing() || activity2.isDestroyed()) {
                    return;
                }
                activity2.finish();
                pa.g(activity2);
                return;
        }
    }
}
