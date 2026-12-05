package defpackage;

import android.widget.TextView;
import org.clipbox.player.tv.TvPremiumActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class tq4 implements Runnable {
    public final /* synthetic */ int R;
    public final /* synthetic */ TvPremiumActivity S;

    public /* synthetic */ tq4(TvPremiumActivity tvPremiumActivity, int i) {
        this.R = i;
        this.S = tvPremiumActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.R;
        TvPremiumActivity tvPremiumActivity = this.S;
        switch (i) {
            case 0:
                int i2 = TvPremiumActivity.g1;
                xv1.f(tvPremiumActivity, "this$0");
                TextView textView = tvPremiumActivity.B0;
                if (textView != null) {
                    textView.requestFocus();
                    return;
                } else {
                    xv1.q("toggle");
                    throw null;
                }
            default:
                int i3 = TvPremiumActivity.g1;
                xv1.f(tvPremiumActivity, "this$0");
                tvPremiumActivity.D();
                return;
        }
    }
}
