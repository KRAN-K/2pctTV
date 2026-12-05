package defpackage;

import android.app.Activity;
import android.app.Fragment;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class za3 extends g21 {
    final /* synthetic */ ab3 this$0;

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class a extends g21 {
        final /* synthetic */ ab3 this$0;

        public a(ab3 ab3Var) {
            this.this$0 = ab3Var;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostResumed(Activity activity) {
            xv1.f(activity, "activity");
            this.this$0.a();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostStarted(Activity activity) {
            xv1.f(activity, "activity");
            ab3 ab3Var = this.this$0;
            int i = ab3Var.R + 1;
            ab3Var.R = i;
            if (i == 1 && ab3Var.U) {
                ab3Var.W.d(q22.ON_START);
                ab3Var.U = false;
            }
        }
    }

    public za3(ab3 ab3Var) {
        this.this$0 = ab3Var;
    }

    @Override // defpackage.g21, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        xv1.f(activity, "activity");
        if (Build.VERSION.SDK_INT < 29) {
            int i = yj3.S;
            Fragment fragmentFindFragmentByTag = activity.getFragmentManager().findFragmentByTag("androidx.lifecycle.LifecycleDispatcher.report_fragment_tag");
            xv1.d(fragmentFindFragmentByTag, "null cannot be cast to non-null type androidx.lifecycle.ReportFragment");
            ((yj3) fragmentFindFragmentByTag).R = this.this$0.Y;
        }
    }

    @Override // defpackage.g21, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        xv1.f(activity, "activity");
        ab3 ab3Var = this.this$0;
        int i = ab3Var.S - 1;
        ab3Var.S = i;
        if (i == 0) {
            Handler handler = ab3Var.V;
            xv1.c(handler);
            handler.postDelayed(ab3Var.X, 700L);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPreCreated(Activity activity, Bundle bundle) {
        xv1.f(activity, "activity");
        ya3.a(activity, new a(this.this$0));
    }

    @Override // defpackage.g21, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        xv1.f(activity, "activity");
        ab3 ab3Var = this.this$0;
        int i = ab3Var.R - 1;
        ab3Var.R = i;
        if (i == 0 && ab3Var.T) {
            ab3Var.W.d(q22.ON_STOP);
            ab3Var.U = true;
        }
    }
}
