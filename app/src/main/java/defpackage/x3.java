package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOverlay;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import com.google.android.material.behavior.HideBottomViewOnScrollBehavior;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.sidesheet.SideSheetBehavior;
import com.google.android.tv.ads.controls.SideDrawerFragment;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import org.clipbox.player.tv.TvDetailActivity;
import org.clipbox.player.ui.PlayerActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class x3 extends AnimatorListenerAdapter {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ x3(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 0:
                ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) this.b;
                actionBarOverlayLayout.q0 = null;
                actionBarOverlayLayout.d0 = false;
                break;
            case 7:
                xv1.f(animator, "a");
                ((PlayerActivity) this.b).R3 = true;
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
                ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) this.b;
                actionBarOverlayLayout.q0 = null;
                actionBarOverlayLayout.d0 = false;
                break;
            case 1:
                xa xaVar = (xa) this.b;
                ArrayList arrayList = new ArrayList(xaVar.V);
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    ((ks) arrayList.get(i)).a(xaVar);
                }
                break;
            case 2:
                super.onAnimationEnd(animator);
                ss ssVar = (ss) this.b;
                ViewGroup viewGroupC = sc6.c(ssVar);
                f34 f34Var = viewGroupC == null ? null : new f34(viewGroupC);
                ArrayList arrayList2 = ssVar.f0;
                int size2 = arrayList2.size();
                int i2 = 0;
                while (i2 < size2) {
                    Object obj = arrayList2.get(i2);
                    i2++;
                    ((ViewOverlay) f34Var.S).remove((pi4) obj);
                }
                break;
            case 3:
                BottomSheetBehavior bottomSheetBehavior = (BottomSheetBehavior) this.b;
                bottomSheetBehavior.L(5);
                WeakReference weakReference = bottomSheetBehavior.L0;
                if (weakReference != null && weakReference.get() != null) {
                    ((View) bottomSheetBehavior.L0.get()).requestLayout();
                    break;
                }
                break;
            case 4:
                jz0 jz0Var = (jz0) this.b;
                jz0Var.p();
                jz0Var.r.start();
                break;
            case 5:
                ((HideBottomViewOnScrollBehavior) this.b).Y = null;
                break;
            case 6:
                k92 k92Var = (k92) this.b;
                k92Var.b.setTranslationY(0.0f);
                k92Var.b(0.0f);
                break;
            case 7:
                xv1.f(animator, "a");
                PlayerActivity playerActivity = (PlayerActivity) this.b;
                if (!playerActivity.R3) {
                    playerActivity.I5();
                }
                break;
            case 8:
                SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) this.b;
                sideSheetBehavior.x(5);
                WeakReference weakReference2 = sideSheetBehavior.g0;
                if (weakReference2 != null && weakReference2.get() != null) {
                    ((View) sideSheetBehavior.g0.get()).requestLayout();
                    break;
                }
                break;
            case 9:
                ((ak4) this.b).o();
                animator.removeListener(this);
                break;
            case 10:
                xv1.f(animator, "a");
                TvDetailActivity tvDetailActivity = (TvDetailActivity) this.b;
                if (tvDetailActivity.O0 == 0) {
                    tvDetailActivity.R();
                }
                break;
            default:
                ((SideDrawerFragment) this.b).D().finish();
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 1:
                xa xaVar = (xa) this.b;
                ArrayList arrayList = new ArrayList(xaVar.V);
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    ((ks) arrayList.get(i)).b(xaVar);
                }
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }
}
