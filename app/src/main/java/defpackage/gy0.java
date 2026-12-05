package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import androidx.drawerlayout.widget.DrawerLayout;
import com.google.android.material.navigation.NavigationView;
import org.clipbox.player.ui.PlayerActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class gy0 extends AnimatorListenerAdapter {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ gy0(Object obj, View view, int i) {
        this.a = i;
        this.b = obj;
        this.c = view;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 3:
                ((h15) this.b).a();
                break;
            default:
                super.onAnimationCancel(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        switch (this.a) {
            case 0:
                DrawerLayout drawerLayout = (DrawerLayout) this.b;
                drawerLayout.c((NavigationView) this.c, false);
                drawerLayout.setScrimColor(-1728053248);
                break;
            case 1:
                FrameLayout frameLayout = (FrameLayout) this.c;
                xv1.f(animator, "a");
                if (((PlayerActivity) this.b).a2) {
                    frameLayout.setScaleX(1.1f);
                    frameLayout.setScaleY(1.1f);
                    frameLayout.animate().scaleX(1.0f).scaleY(1.0f).setDuration(180L).setInterpolator(new DecelerateInterpolator()).start();
                    frameLayout.performHapticFeedback(1);
                    break;
                }
                break;
            case 2:
                ((tg) this.b).remove(animator);
                ((ak4) this.c).e0.remove(animator);
                break;
            case 3:
                ((h15) this.b).c();
                break;
            default:
                ((e55) this.b).a.d(1.0f);
                a55.e((View) this.c);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 2:
                ((ak4) this.c).e0.add(animator);
                break;
            case 3:
                ((h15) this.b).b();
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }

    public gy0(ak4 ak4Var, tg tgVar) {
        this.a = 2;
        this.c = ak4Var;
        this.b = tgVar;
    }
}
