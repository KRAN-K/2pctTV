package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.animation.AccelerateInterpolator;
import org.clipbox.player.R;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class oa6 {
    public static void a(View view, bf1 bf1Var) {
        xv1.f(view, "view");
        Object tag = view.getTag(R.id.tv_reveal_dismissing);
        Boolean bool = Boolean.TRUE;
        if (xv1.a(tag, bool)) {
            return;
        }
        view.setTag(R.id.tv_reveal_dismissing, bool);
        ViewGroup viewGroup = view instanceof ViewGroup ? (ViewGroup) view : null;
        if (viewGroup != null) {
            viewGroup.setDescendantFocusability(393216);
        }
        view.setClickable(false);
        final ko4 ko4Var = new ko4(new th3(), bf1Var);
        view.animate().cancel();
        final int i = 0;
        view.animate().alpha(0.0f).scaleX(0.97f).scaleY(0.97f).setDuration(140L).setInterpolator(new AccelerateInterpolator()).withEndAction(new Runnable() { // from class: dr4
            @Override // java.lang.Runnable
            public final void run() {
                switch (i) {
                    case 0:
                        ko4Var.invoke();
                        break;
                    default:
                        ko4Var.invoke();
                        break;
                }
            }
        }).start();
        final int i2 = 1;
        view.postDelayed(new Runnable() { // from class: dr4
            @Override // java.lang.Runnable
            public final void run() {
                switch (i2) {
                    case 0:
                        ko4Var.invoke();
                        break;
                    default:
                        ko4Var.invoke();
                        break;
                }
            }
        }, 220L);
    }

    public static final i41 b(Enum[] enumArr) {
        xv1.f(enumArr, "entries");
        return new i41(enumArr);
    }

    public static void c(View view, bf1 bf1Var) {
        view.setAlpha(0.0f);
        view.setScaleX(0.97f);
        view.setScaleY(0.97f);
        wh3 wh3Var = new wh3();
        wh3Var.R = -1;
        wh3 wh3Var2 = new wh3();
        wh3Var2.R = -1;
        wh3 wh3Var3 = new wh3();
        wh3Var3.R = Integer.MIN_VALUE;
        wh3 wh3Var4 = new wh3();
        wh3Var4.R = Integer.MIN_VALUE;
        wh3 wh3Var5 = new wh3();
        th3 th3Var = new th3();
        ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
        fr4 fr4Var = new fr4(th3Var, view, wh3Var, wh3Var2, wh3Var3, wh3Var4, wh3Var5, bf1Var);
        viewTreeObserver.addOnPreDrawListener(fr4Var);
        view.postDelayed(new p7(th3Var, view, fr4Var, bf1Var, 17), 120L);
    }
}
