package defpackage;

import android.app.Activity;
import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import java.io.IOException;
import org.clipbox.player.ui.SpotlightView;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class el1 implements Runnable {
    public final /* synthetic */ int R;
    public final /* synthetic */ boolean S;
    public final /* synthetic */ Object T;
    public final /* synthetic */ Object U;
    public final /* synthetic */ Object V;
    public final /* synthetic */ Object W;
    public final /* synthetic */ Object X;

    public /* synthetic */ el1(ViewGroup viewGroup, SpotlightView spotlightView, boolean z, Activity activity, View view, bf1 bf1Var) {
        this.R = 0;
        this.T = viewGroup;
        this.U = spotlightView;
        this.S = z;
        this.V = activity;
        this.W = view;
        this.X = bf1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.R) {
            case 0:
                ViewGroup viewGroup = (ViewGroup) this.T;
                SpotlightView spotlightView = (SpotlightView) this.U;
                Activity activity = (Activity) this.V;
                View view = (View) this.W;
                bf1 bf1Var = (bf1) this.X;
                xv1.f(spotlightView, "$overlay");
                xv1.f(activity, "$activity");
                xv1.f(view, "$targetView");
                xv1.f(bf1Var, "$action");
                viewGroup.removeView(spotlightView);
                if (this.S && c96.c(activity) && view.isAttachedToWindow() && view.isShown()) {
                    view.requestFocus();
                }
                bf1Var.invoke();
                break;
            case 1:
                fj2 fj2Var = (fj2) this.T;
                ((gj2) this.U).j(fj2Var.a, fj2Var.b, (r52) this.V, (xc2) this.W, (IOException) this.X, this.S);
                break;
            default:
                rt0 rt0Var = (rt0) this.T;
                Pair pair = (Pair) this.U;
                ((ap0) ((oj2) rt0Var.T).i).j(((Integer) pair.first).intValue(), (aj2) pair.second, (r52) this.V, (xc2) this.W, (IOException) this.X, this.S);
                break;
        }
    }

    public /* synthetic */ el1(Object obj, Object obj2, r52 r52Var, xc2 xc2Var, IOException iOException, boolean z, int i) {
        this.R = i;
        this.T = obj;
        this.U = obj2;
        this.V = r52Var;
        this.W = xc2Var;
        this.X = iOException;
        this.S = z;
    }
}
