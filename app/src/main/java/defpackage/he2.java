package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.Transformation;
import androidx.mediarouter.app.d;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class he2 extends Animation {
    public final /* synthetic */ int R;
    public final /* synthetic */ int S;
    public final /* synthetic */ int T;
    public final /* synthetic */ View U;

    public /* synthetic */ he2(int i, int i2, int i3, View view) {
        this.R = i3;
        this.S = i;
        this.T = i2;
        this.U = view;
    }

    @Override // android.view.animation.Animation
    public final void applyTransformation(float f, Transformation transformation) {
        int i = this.R;
        int i2 = this.T;
        int i3 = this.S;
        View view = this.U;
        switch (i) {
            case 0:
                d.p(i3 - ((int) ((i3 - i2) * f)), view);
                break;
            case 1:
                int i4 = i2 + ((int) ((i3 - i2) * f));
                int i5 = df2.K0;
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                layoutParams.height = i4;
                view.setLayoutParams(layoutParams);
                break;
            default:
                ((SwipeRefreshLayout) view).t0.setAlpha((int) (((i2 - i3) * f) + i3));
                break;
        }
    }

    public he2(SwipeRefreshLayout swipeRefreshLayout, int i, int i2) {
        this.R = 2;
        this.U = swipeRefreshLayout;
        this.S = i;
        this.T = i2;
    }
}
