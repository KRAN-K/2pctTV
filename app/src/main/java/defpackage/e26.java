package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import java.text.SimpleDateFormat;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class e26 {
    public static final ViewPropertyAnimator a(ViewPropertyAnimator viewPropertyAnimator, long j) {
        ViewPropertyAnimator duration = viewPropertyAnimator.setDuration(pa.b(j));
        xv1.e(duration, "setDuration(...)");
        return duration;
    }

    public static final ViewPropertyAnimator b(ViewPropertyAnimator viewPropertyAnimator, View view, long j) {
        ViewPropertyAnimator duration = viewPropertyAnimator.setDuration(pa.b(j));
        xv1.e(duration, "setDuration(...)");
        return duration;
    }

    public static SimpleDateFormat c(int i, int i2) {
        String str;
        String str2;
        StringBuilder sb = new StringBuilder();
        if (i == 0) {
            str = "EEEE, MMMM d, yyyy";
        } else if (i == 1) {
            str = "MMMM d, yyyy";
        } else if (i == 2) {
            str = "MMM d, yyyy";
        } else {
            if (i != 3) {
                throw new IllegalArgumentException(cd2.l(i, "Unknown DateFormat style: "));
            }
            str = "M/d/yy";
        }
        sb.append(str);
        sb.append(" ");
        if (i2 == 0 || i2 == 1) {
            str2 = "h:mm:ss a z";
        } else if (i2 == 2) {
            str2 = "h:mm:ss a";
        } else {
            if (i2 != 3) {
                throw new IllegalArgumentException(cd2.l(i2, "Unknown DateFormat style: "));
            }
            str2 = "h:mm a";
        }
        sb.append(str2);
        return new SimpleDateFormat(sb.toString(), Locale.US);
    }

    public static void d(View view, final bf1 bf1Var) {
        xv1.f(view, "<this>");
        Context context = view.getContext();
        xv1.e(context, "getContext(...)");
        if (c96.c(context)) {
            view.setLongClickable(true);
            view.setOnLongClickListener(new qa(view, bf1Var));
            return;
        }
        final th3 th3Var = new th3();
        final yh3 yh3Var = new yh3();
        final vh3 vh3Var = new vh3();
        final vh3 vh3Var2 = new vh3();
        view.setOnTouchListener(new View.OnTouchListener(vh3Var, vh3Var2, yh3Var, bf1Var) { // from class: ra
            public final /* synthetic */ vh3 S;
            public final /* synthetic */ vh3 T;
            public final /* synthetic */ yh3 U;
            public final /* synthetic */ u02 V;

            /* JADX WARN: Multi-variable type inference failed */
            {
                this.V = (u02) bf1Var;
            }

            /* JADX WARN: Code duplicated, block: B:19:0x004a  */
            /* JADX WARN: Code duplicated, block: B:21:0x0050  */
            /* JADX WARN: Code duplicated, block: B:24:0x007a A[RETURN] */
            /* JADX WARN: Type inference failed for: r0v4, types: [bf1, u02] */
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view2, MotionEvent motionEvent) {
                Runnable runnable;
                Runnable runnable2;
                int actionMasked = motionEvent.getActionMasked();
                th3 th3Var2 = this.R;
                vh3 vh3Var3 = this.S;
                vh3 vh3Var4 = this.T;
                yh3 yh3Var2 = this.U;
                if (actionMasked == 0) {
                    th3Var2.R = false;
                    vh3Var3.R = motionEvent.getRawX();
                    vh3Var4.R = motionEvent.getRawY();
                    ViewPropertyAnimator viewPropertyAnimatorScaleY = view2.animate().scaleX(0.94f).scaleY(0.94f);
                    xv1.e(viewPropertyAnimatorScaleY, "scaleY(...)");
                    e26.a(viewPropertyAnimatorScaleY, 120L).setInterpolator(new DecelerateInterpolator()).start();
                    q7 q7Var = new q7(th3Var2, (bf1) this.V, view2);
                    view2.postDelayed(q7Var, 300L);
                    yh3Var2.R = q7Var;
                    return false;
                }
                if (actionMasked == 1) {
                    runnable = (Runnable) yh3Var2.R;
                    if (runnable != null) {
                        view2.removeCallbacks(runnable);
                        yh3Var2.R = null;
                    }
                    ViewPropertyAnimator viewPropertyAnimatorScaleY2 = view2.animate().scaleX(1.0f).scaleY(1.0f);
                    xv1.e(viewPropertyAnimatorScaleY2, "scaleY(...)");
                    e26.a(viewPropertyAnimatorScaleY2, 120L).setInterpolator(new AccelerateInterpolator()).start();
                    if (th3Var2.R) {
                        return true;
                    }
                } else if (actionMasked == 2) {
                    float fAbs = Math.abs(motionEvent.getRawX() - vh3Var3.R);
                    float fAbs2 = Math.abs(motionEvent.getRawY() - vh3Var4.R);
                    if ((fAbs > 20.0f || fAbs2 > 20.0f) && (runnable2 = (Runnable) yh3Var2.R) != null) {
                        view2.removeCallbacks(runnable2);
                        yh3Var2.R = null;
                        return false;
                    }
                } else if (actionMasked == 3) {
                    runnable = (Runnable) yh3Var2.R;
                    if (runnable != null) {
                        view2.removeCallbacks(runnable);
                        yh3Var2.R = null;
                    }
                    ViewPropertyAnimator viewPropertyAnimatorScaleY3 = view2.animate().scaleX(1.0f).scaleY(1.0f);
                    xv1.e(viewPropertyAnimatorScaleY3, "scaleY(...)");
                    e26.a(viewPropertyAnimatorScaleY3, 120L).setInterpolator(new AccelerateInterpolator()).start();
                    if (th3Var2.R) {
                        return true;
                    }
                }
                return false;
            }
        });
    }
}
