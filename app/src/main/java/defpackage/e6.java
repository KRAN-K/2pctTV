package defpackage;

import android.view.ViewTreeObserver;
import com.google.android.material.slider.Slider;
import org.clipbox.player.tv.widget.TvPanel;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class e6 implements ViewTreeObserver.OnScrollChangedListener {
    public final /* synthetic */ int R;
    public final /* synthetic */ Object S;

    public /* synthetic */ e6(Object obj, int i) {
        this.R = i;
        this.S = obj;
    }

    @Override // android.view.ViewTreeObserver.OnScrollChangedListener
    public final void onScrollChanged() {
        int i = this.R;
        Object obj = this.S;
        switch (i) {
            case 0:
                q6 q6Var = (q6) obj;
                xv1.f(q6Var, "this$0");
                q6Var.h();
                break;
            case 1:
                ((Slider) obj).x();
                break;
            default:
                int i2 = TvPanel.r0;
                ((TvPanel) obj).invalidate();
                break;
        }
    }
}
