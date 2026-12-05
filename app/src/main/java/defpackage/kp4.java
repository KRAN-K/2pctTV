package defpackage;

import android.widget.TextView;
import org.clipbox.player.tv.widget.TvNavBar;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class kp4 implements Runnable {
    public final /* synthetic */ int R;
    public final /* synthetic */ TvNavBar S;
    public final /* synthetic */ TextView T;
    public final /* synthetic */ int U;

    public /* synthetic */ kp4(TvNavBar tvNavBar, TextView textView, int i, int i2) {
        this.R = i2;
        this.S = tvNavBar;
        this.T = textView;
        this.U = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.R;
        int i2 = this.U;
        TextView textView = this.T;
        TvNavBar tvNavBar = this.S;
        switch (i) {
            case 0:
                int i3 = TvNavBar.C0;
                xv1.f(textView, "$title");
                TvNavBar.k(i2, textView, tvNavBar);
                break;
            default:
                xv1.f(textView, "$title");
                TvNavBar.k(i2, textView, tvNavBar);
                break;
        }
    }
}
