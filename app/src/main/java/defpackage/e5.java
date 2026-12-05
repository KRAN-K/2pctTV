package defpackage;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class e5 implements Application.ActivityLifecycleCallbacks {
    public Object R;
    public Activity S;
    public final int T;
    public boolean U = false;
    public boolean V = false;
    public boolean W = false;

    public e5(Activity activity) {
        this.S = activity;
        this.T = activity.hashCode();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        if (this.S == activity) {
            this.S = null;
            this.V = true;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        if (!this.V || this.W || this.U) {
            return;
        }
        Object obj = this.R;
        try {
            Object obj2 = f5.c.get(activity);
            if (obj2 == obj && activity.hashCode() == this.T) {
                f5.g.postAtFrontOfQueue(new lg1(f5.b.get(activity), obj2, 2));
                this.W = true;
                this.R = null;
            }
        } catch (Throwable th) {
            Log.e("ActivityRecreator", "Exception while fetching field values", th);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        if (this.S == activity) {
            this.U = true;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }
}
