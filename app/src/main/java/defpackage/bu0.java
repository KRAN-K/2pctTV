package defpackage;

import android.graphics.Rect;
import android.view.View;
import com.google.android.material.button.MaterialButton;
import java.util.List;
import org.clipbox.player.tv.TvAboutActivity;
import org.clipbox.player.ui.DetailActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class bu0 implements View.OnClickListener {
    public final /* synthetic */ int R;
    public final /* synthetic */ int S;
    public final /* synthetic */ int T;
    public final /* synthetic */ zc U;
    public final /* synthetic */ Object V;

    public /* synthetic */ bu0(zc zcVar, int i, int i2, Object obj, int i3) {
        this.R = i3;
        this.U = zcVar;
        this.S = i;
        this.T = i2;
        this.V = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = this.R;
        Object obj = this.V;
        int i2 = this.T;
        int i3 = this.S;
        zc zcVar = this.U;
        switch (i) {
            case 0:
                DetailActivity detailActivity = (DetailActivity) zcVar;
                List list = (List) obj;
                int i4 = DetailActivity.P0;
                xv1.f(detailActivity, "this$0");
                xv1.f(list, "$eps");
                detailActivity.I0 = !detailActivity.I0;
                detailActivity.C(list, i3, i2);
                if (detailActivity.I0) {
                    return;
                }
                a5 a5Var = detailActivity.q0;
                if (a5Var == null) {
                    xv1.q("binding");
                    throw null;
                }
                MaterialButton materialButton = a5Var.t;
                a5 a5Var2 = detailActivity.q0;
                if (a5Var2 == null) {
                    xv1.q("binding");
                    throw null;
                }
                int width = a5Var2.t.getWidth();
                a5 a5Var3 = detailActivity.q0;
                if (a5Var3 != null) {
                    materialButton.requestRectangleOnScreen(new Rect(0, 0, width, a5Var3.t.getHeight()), false);
                    return;
                } else {
                    xv1.q("binding");
                    throw null;
                }
            default:
                TvAboutActivity tvAboutActivity = (TvAboutActivity) zcVar;
                int[] iArr = (int[]) obj;
                xv1.f(tvAboutActivity, "this$0");
                xv1.f(iArr, "$starts");
                int i5 = i2 + 1;
                tvAboutActivity.u0.put(Integer.valueOf(i3), Integer.valueOf(i5 < iArr.length ? i5 : 0));
                xo2 xo2Var = tvAboutActivity.t0;
                if (xo2Var != null) {
                    xo2Var.notifyItemChanged(i3);
                    return;
                } else {
                    xv1.q("listAdapter");
                    throw null;
                }
        }
    }
}
