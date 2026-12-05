package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.view.ViewPropertyAnimator;
import com.google.android.material.snackbar.SnackbarContentLayout;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class vs extends AnimatorListenerAdapter {
    public final /* synthetic */ int a;
    public final /* synthetic */ dt b;

    public /* synthetic */ vs(dt dtVar, int i) {
        this.a = i;
        this.b = dtVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        switch (this.a) {
            case 0:
                this.b.b();
                break;
            case 1:
                this.b.c();
                break;
            case 2:
                this.b.b();
                break;
            default:
                this.b.c();
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 1:
                dt dtVar = this.b;
                dj0 dj0Var = dtVar.j;
                int i = dtVar.c;
                int i2 = dtVar.a;
                int i3 = i - i2;
                SnackbarContentLayout snackbarContentLayout = (SnackbarContentLayout) dj0Var;
                snackbarContentLayout.R.setAlpha(0.0f);
                long j = i2;
                ViewPropertyAnimator duration = snackbarContentLayout.R.animate().alpha(1.0f).setDuration(j);
                TimeInterpolator timeInterpolator = snackbarContentLayout.T;
                long j2 = i3;
                duration.setInterpolator(timeInterpolator).setStartDelay(j2).start();
                if (snackbarContentLayout.S.getVisibility() == 0) {
                    snackbarContentLayout.S.setAlpha(0.0f);
                    snackbarContentLayout.S.animate().alpha(1.0f).setDuration(j).setInterpolator(timeInterpolator).setStartDelay(j2).start();
                }
                break;
            case 2:
                dt dtVar2 = this.b;
                dj0 dj0Var2 = dtVar2.j;
                int i4 = dtVar2.b;
                SnackbarContentLayout snackbarContentLayout2 = (SnackbarContentLayout) dj0Var2;
                snackbarContentLayout2.R.setAlpha(1.0f);
                long j3 = i4;
                ViewPropertyAnimator duration2 = snackbarContentLayout2.R.animate().alpha(0.0f).setDuration(j3);
                TimeInterpolator timeInterpolator2 = snackbarContentLayout2.T;
                long j4 = 0;
                duration2.setInterpolator(timeInterpolator2).setStartDelay(j4).start();
                if (snackbarContentLayout2.S.getVisibility() == 0) {
                    snackbarContentLayout2.S.setAlpha(1.0f);
                    snackbarContentLayout2.S.animate().alpha(0.0f).setDuration(j3).setInterpolator(timeInterpolator2).setStartDelay(j4).start();
                }
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }

    public /* synthetic */ vs(dt dtVar, int i, int i2) {
        this.a = i2;
        this.b = dtVar;
    }
}
