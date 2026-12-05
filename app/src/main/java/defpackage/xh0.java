package defpackage;

import android.animation.ValueAnimator;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.view.View;
import android.widget.OverScroller;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.work.impl.background.systemalarm.ConstraintProxy$BatteryChargingProxy;
import androidx.work.impl.background.systemalarm.ConstraintProxy$BatteryNotLowProxy;
import androidx.work.impl.background.systemalarm.ConstraintProxy$NetworkStateProxy;
import androidx.work.impl.background.systemalarm.ConstraintProxy$StorageNotLowProxy;
import androidx.work.impl.background.systemalarm.ConstraintProxyUpdateReceiver;
import com.google.android.material.appbar.AppBarLayout;
import java.util.HashMap;
import org.clipbox.player.tv.TvDetailActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class xh0 implements Runnable {
    public final /* synthetic */ int R;
    public Object S;
    public Object T;
    public Object U;

    public /* synthetic */ xh0() {
        this.R = 2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object objCall;
        OverScroller overScroller;
        g50 g50Var;
        g50 g50Var2;
        switch (this.R) {
            case 0:
                BroadcastReceiver.PendingResult pendingResult = (BroadcastReceiver.PendingResult) this.U;
                Context context = (Context) this.T;
                Intent intent = (Intent) this.S;
                try {
                    boolean booleanExtra = intent.getBooleanExtra("KEY_BATTERY_NOT_LOW_PROXY_ENABLED", false);
                    boolean booleanExtra2 = intent.getBooleanExtra("KEY_BATTERY_CHARGING_PROXY_ENABLED", false);
                    boolean booleanExtra3 = intent.getBooleanExtra("KEY_STORAGE_NOT_LOW_PROXY_ENABLED", false);
                    boolean booleanExtra4 = intent.getBooleanExtra("KEY_NETWORK_STATE_PROXY_ENABLED", false);
                    z62 z62VarD = z62.d();
                    int i = ConstraintProxyUpdateReceiver.a;
                    z62VarD.getClass();
                    hw2.a(context, ConstraintProxy$BatteryNotLowProxy.class, booleanExtra);
                    hw2.a(context, ConstraintProxy$BatteryChargingProxy.class, booleanExtra2);
                    hw2.a(context, ConstraintProxy$StorageNotLowProxy.class, booleanExtra3);
                    hw2.a(context, ConstraintProxy$NetworkStateProxy.class, booleanExtra4);
                    return;
                } finally {
                    pendingResult.finish();
                }
            case 1:
                CoordinatorLayout coordinatorLayout = (CoordinatorLayout) this.S;
                ok1 ok1Var = (ok1) this.U;
                View view = (View) this.T;
                if (view == null || (overScroller = ok1Var.U) == null) {
                    return;
                }
                if (overScroller.computeScrollOffset()) {
                    ok1Var.A(coordinatorLayout, view, ok1Var.U.getCurrY());
                    view.postOnAnimation(this);
                    return;
                }
                AppBarLayout appBarLayout = (AppBarLayout) view;
                ((AppBarLayout.BaseBehavior) ok1Var).G(coordinatorLayout, appBarLayout);
                if (appBarLayout.e0) {
                    appBarLayout.e(appBarLayout.f(AppBarLayout.BaseBehavior.D(coordinatorLayout)));
                    return;
                }
                return;
            case 2:
                try {
                    objCall = ((ub1) this.S).call();
                    break;
                } catch (Exception unused) {
                    objCall = null;
                }
                ((Handler) this.U).post(new kg1((s01) this.T, objCall, 8));
                return;
            case 3:
                ((eb3) this.S).h((a04) this.T, (k65) this.U);
                return;
            case 4:
                TvDetailActivity tvDetailActivity = (TvDetailActivity) this.T;
                View view2 = (View) this.U;
                int i2 = TvDetailActivity.Y0;
                tvDetailActivity.E(view2);
                return;
            case 5:
                a55.h((View) this.S, (rt0) this.T);
                ((ValueAnimator) this.U).start();
                return;
            case 6:
                ii5 ii5Var = (ii5) this.S;
                HashMap map = ii5Var.f.s;
                String str = (String) this.T;
                synchronized (map) {
                    g50Var = (g50) ii5Var.f.s.get(str);
                    break;
                }
                if (g50Var != null) {
                    ((sj3) g50Var).o((String) this.U);
                    return;
                } else {
                    mi5.w.a("Discarded message for unknown namespace '%s'", str);
                    return;
                }
            default:
                synchronized (((ni6) this.S).U) {
                    g50Var2 = (g50) ((ni6) this.S).U.get((String) this.T);
                    break;
                }
                if (g50Var2 != null) {
                    ((sj3) g50Var2).o((String) this.U);
                    return;
                } else {
                    ni6.k0.a("Discarded message for unknown namespace '%s'", (String) this.T);
                    return;
                }
        }
    }

    public /* synthetic */ xh0(Object obj, Object obj2, Object obj3, int i) {
        this.R = i;
        this.S = obj;
        this.T = obj2;
        this.U = obj3;
    }

    public xh0(eb3 eb3Var, a04 a04Var, k65 k65Var) {
        this.R = 3;
        xv1.f(eb3Var, "processor");
        this.S = eb3Var;
        this.T = a04Var;
        this.U = k65Var;
    }

    public xh0(ok1 ok1Var, CoordinatorLayout coordinatorLayout, View view) {
        this.R = 1;
        this.U = ok1Var;
        this.S = coordinatorLayout;
        this.T = view;
    }

    public xh0(View view, e55 e55Var, rt0 rt0Var, ValueAnimator valueAnimator) {
        this.R = 5;
        this.S = view;
        this.T = rt0Var;
        this.U = valueAnimator;
    }
}
