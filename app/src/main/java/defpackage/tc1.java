package defpackage;

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class tc1 implements Runnable {
    public final /* synthetic */ int R;
    public final /* synthetic */ uc1 S;

    public /* synthetic */ tc1(uc1 uc1Var, int i) {
        this.R = i;
        this.S = uc1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.R) {
            case 0:
                ViewParent parent = this.S.U.getParent();
                if (parent != null) {
                    parent.requestDisallowInterceptTouchEvent(true);
                }
                break;
            default:
                uc1 uc1Var = this.S;
                uc1Var.a();
                View view = uc1Var.U;
                if (view.isEnabled() && !view.isLongClickable() && uc1Var.c()) {
                    view.getParent().requestDisallowInterceptTouchEvent(true);
                    long jUptimeMillis = SystemClock.uptimeMillis();
                    MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                    view.onTouchEvent(motionEventObtain);
                    motionEventObtain.recycle();
                    uc1Var.X = true;
                    break;
                }
                break;
        }
    }
}
