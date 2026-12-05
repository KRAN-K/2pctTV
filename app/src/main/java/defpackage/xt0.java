package defpackage;

import androidx.core.widget.NestedScrollView;
import org.clipbox.player.ui.DetailActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class xt0 implements wp2, th2 {
    public final /* synthetic */ float R;
    public final /* synthetic */ Object S;

    public /* synthetic */ xt0(float f, DetailActivity detailActivity) {
        this.R = f;
        this.S = detailActivity;
    }

    @Override // defpackage.th2
    public void a(gg2 gg2Var) {
        ((uh2) this.S).h.s.d(this.R);
    }

    @Override // defpackage.wp2
    public void f(NestedScrollView nestedScrollView, int i) {
        DetailActivity detailActivity = (DetailActivity) this.S;
        int i2 = DetailActivity.P0;
        float fC = q46.c(i / this.R, 0.0f, 1.0f);
        a5 a5Var = detailActivity.q0;
        if (a5Var == null) {
            xv1.q("binding");
            throw null;
        }
        a5Var.A.setAlpha(fC);
        a5 a5Var2 = detailActivity.q0;
        if (a5Var2 != null) {
            a5Var2.z.setTitle(fC > 0.85f ? detailActivity.w0 : "");
        } else {
            xv1.q("binding");
            throw null;
        }
    }

    public /* synthetic */ xt0(uh2 uh2Var, float f) {
        this.S = uh2Var;
        this.R = f;
    }
}
