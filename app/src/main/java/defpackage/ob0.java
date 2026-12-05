package defpackage;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import com.streamflixreborn.streamflix.utils.TMDb3;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;
import org.clipbox.player.ClipBoxApplication;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class ob0 implements Application.ActivityLifecycleCallbacks {
    public final /* synthetic */ ClipBoxApplication R;

    public ob0(ClipBoxApplication clipBoxApplication) {
        this.R = clipBoxApplication;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        xv1.f(activity, "a");
        pa.e();
        WeakHashMap weakHashMap = g62.c;
        String string = activity.getSharedPreferences("clipbox_prefs", 0).getString(TMDb3.Params.Key.LANGUAGE, "system");
        weakHashMap.put(activity, string != null ? string : "system");
        ClipBoxApplication clipBoxApplication = ClipBoxApplication.Z;
        this.R.a(activity);
        if (Build.VERSION.SDK_INT >= 29 || !c96.c(activity) || activity.getRequestedOrientation() == 0) {
            return;
        }
        activity.setRequestedOrientation(0);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        xv1.f(activity, "a");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        xv1.f(activity, "a");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPreCreated(Activity activity, Bundle bundle) {
        xv1.f(activity, "a");
        ClipBoxApplication clipBoxApplication = ClipBoxApplication.Z;
        if (c96.c(activity) && activity.getRequestedOrientation() != 0) {
            activity.setRequestedOrientation(0);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        xv1.f(activity, "a");
        this.R.Y = new WeakReference(activity);
        v01.X = activity.getClass().getSimpleName();
        WeakHashMap weakHashMap = g62.c;
        String str = (String) weakHashMap.get(activity);
        if (str != null) {
            String string = activity.getSharedPreferences("clipbox_prefs", 0).getString(TMDb3.Params.Key.LANGUAGE, "system");
            String str2 = string != null ? string : "system";
            if (!str.equals(str2)) {
                weakHashMap.put(activity, str2);
                if (!activity.isFinishing() && !activity.isDestroyed()) {
                    activity.recreate();
                }
            }
        }
        pa.e();
        this.R.a(activity);
        nj0 nj0Var = mj3.a;
        Context applicationContext = this.R.getApplicationContext();
        xv1.e(applicationContext, "getApplicationContext(...)");
        s sVar = new s(this.R, activity, 4);
        if (System.currentTimeMillis() - mj3.c < 30000) {
            sVar.invoke();
        } else {
            mj3.b(applicationContext, new y(sVar, 14));
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        xv1.f(activity, "a");
        xv1.f(bundle, "b");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        xv1.f(activity, "a");
        pa.e();
        ClipBoxApplication clipBoxApplication = this.R;
        int i = clipBoxApplication.T;
        clipBoxApplication.T = i + 1;
        if (i == 0) {
            tz3 tz3Var = clipBoxApplication.U;
            qj0 qj0Var = null;
            if (tz3Var != null) {
                tz3Var.d(null);
            }
            clipBoxApplication.U = l46.c(clipBoxApplication.S, null, new j3(clipBoxApplication, qj0Var, 7), 3);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        xv1.f(activity, "a");
        ClipBoxApplication clipBoxApplication = this.R;
        int i = clipBoxApplication.T - 1;
        clipBoxApplication.T = i;
        if (i <= 0) {
            clipBoxApplication.T = 0;
            tz3 tz3Var = clipBoxApplication.U;
            if (tz3Var != null) {
                tz3Var.d(null);
            }
            clipBoxApplication.U = null;
        }
    }
}
