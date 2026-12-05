package defpackage;

import android.view.View;
import com.google.android.material.behavior.SwipeDismissBehavior;
import java.util.WeakHashMap;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class v00 implements Runnable {
    public final /* synthetic */ int R;
    public boolean S;
    public final Object T;
    public final Object U;

    public v00(f32 f32Var, q22 q22Var) {
        this.R = 1;
        xv1.f(f32Var, "registry");
        xv1.f(q22Var, "event");
        this.T = f32Var;
        this.U = q22Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        hn3 hn3Var;
        int i = this.R;
        Object obj = this.U;
        Object obj2 = this.T;
        switch (i) {
            case 0:
                ((Executor) obj2).execute(new d3(this, 11));
                break;
            case 1:
                if (!this.S) {
                    ((f32) obj2).d((q22) obj);
                    this.S = true;
                }
                break;
            default:
                View view = (View) obj2;
                SwipeDismissBehavior swipeDismissBehavior = (SwipeDismissBehavior) obj;
                e05 e05Var = swipeDismissBehavior.R;
                if (e05Var != null && e05Var.g()) {
                    WeakHashMap weakHashMap = zz4.a;
                    view.postOnAnimation(this);
                    break;
                } else if (this.S && (hn3Var = swipeDismissBehavior.S) != null) {
                    hn3Var.v(view);
                    break;
                }
                break;
        }
    }

    public v00(SwipeDismissBehavior swipeDismissBehavior, View view, boolean z) {
        this.R = 2;
        this.U = swipeDismissBehavior;
        this.T = view;
        this.S = z;
    }

    public v00(w00 w00Var, ds3 ds3Var) {
        this.R = 0;
        this.U = w00Var;
        this.S = false;
        this.T = ds3Var;
    }
}
