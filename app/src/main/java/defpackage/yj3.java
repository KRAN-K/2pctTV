package defpackage;

import android.app.Activity;
import android.app.Application;
import android.app.Fragment;
import android.os.Build;
import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public class yj3 extends Fragment {
    public static final /* synthetic */ int S = 0;
    public b11 R;

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class a implements Application.ActivityLifecycleCallbacks {
        public static final xj3 Companion = new xj3();

        public static final void registerIn(Activity activity) {
            Companion.getClass();
            xv1.f(activity, "activity");
            activity.registerActivityLifecycleCallbacks(new a());
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
            xv1.f(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
            xv1.f(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
            xv1.f(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostCreated(Activity activity, Bundle bundle) {
            xv1.f(activity, "activity");
            int i = yj3.S;
            wj3.a(activity, q22.ON_CREATE);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostResumed(Activity activity) {
            xv1.f(activity, "activity");
            int i = yj3.S;
            wj3.a(activity, q22.ON_RESUME);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostStarted(Activity activity) {
            xv1.f(activity, "activity");
            int i = yj3.S;
            wj3.a(activity, q22.ON_START);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPreDestroyed(Activity activity) {
            xv1.f(activity, "activity");
            int i = yj3.S;
            wj3.a(activity, q22.ON_DESTROY);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPrePaused(Activity activity) {
            xv1.f(activity, "activity");
            int i = yj3.S;
            wj3.a(activity, q22.ON_PAUSE);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPreStopped(Activity activity) {
            xv1.f(activity, "activity");
            int i = yj3.S;
            wj3.a(activity, q22.ON_STOP);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
            xv1.f(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
            xv1.f(activity, "activity");
            xv1.f(bundle, "bundle");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
            xv1.f(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
            xv1.f(activity, "activity");
        }
    }

    public final void a(q22 q22Var) {
        if (Build.VERSION.SDK_INT < 29) {
            Activity activity = getActivity();
            xv1.e(activity, "getActivity(...)");
            wj3.a(activity, q22Var);
        }
    }

    @Override // android.app.Fragment
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        a(q22.ON_CREATE);
    }

    @Override // android.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        a(q22.ON_DESTROY);
        this.R = null;
    }

    @Override // android.app.Fragment
    public final void onPause() {
        super.onPause();
        a(q22.ON_PAUSE);
    }

    @Override // android.app.Fragment
    public final void onResume() {
        super.onResume();
        b11 b11Var = this.R;
        if (b11Var != null) {
            ((ab3) b11Var.S).a();
        }
        a(q22.ON_RESUME);
    }

    @Override // android.app.Fragment
    public final void onStart() {
        super.onStart();
        b11 b11Var = this.R;
        if (b11Var != null) {
            ab3 ab3Var = (ab3) b11Var.S;
            int i = ab3Var.R + 1;
            ab3Var.R = i;
            if (i == 1 && ab3Var.U) {
                ab3Var.W.d(q22.ON_START);
                ab3Var.U = false;
            }
        }
        a(q22.ON_START);
    }

    @Override // android.app.Fragment
    public final void onStop() {
        super.onStop();
        a(q22.ON_STOP);
    }
}
