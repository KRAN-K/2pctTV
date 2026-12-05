package defpackage;

import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.TextView;
import org.clipbox.player.tv.TvVpnActivity;
import org.clipbox.player.ui.PlayerActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class yc0 implements Runnable {
    public final /* synthetic */ int R;
    public final /* synthetic */ TextView S;

    public /* synthetic */ yc0(TextView textView, int i) {
        this.R = i;
        this.S = textView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.R;
        TextView textView = this.S;
        switch (i) {
            case 0:
                textView.setFocusableInTouchMode(true);
                textView.requestFocus();
                break;
            case 1:
                mi3 mi3Var = PlayerActivity.b9;
                xv1.f(textView, "$tv");
                textView.setVisibility(8);
                break;
            case 2:
                textView.animate().alpha(0.0f).setDuration(220L).withEndAction(new yc0(textView, 3)).start();
                break;
            case 3:
                xv1.f(textView, "$view");
                ViewParent parent = textView.getParent();
                ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                if (viewGroup != null) {
                    viewGroup.removeView(textView);
                }
                break;
            default:
                int i2 = TvVpnActivity.x0;
                textView.setFocusableInTouchMode(true);
                textView.requestFocus();
                break;
        }
    }
}
