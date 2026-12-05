package defpackage;

import android.view.ViewGroup;
import android.widget.LinearLayout;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class rb3 implements Runnable {
    public final /* synthetic */ int R = 1;
    public final /* synthetic */ ViewGroup S;
    public final /* synthetic */ LinearLayout T;

    public /* synthetic */ rb3(ViewGroup viewGroup, LinearLayout linearLayout) {
        this.S = viewGroup;
        this.T = linearLayout;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.R) {
            case 0:
                LinearLayout linearLayout = this.T;
                linearLayout.animate().alpha(0.0f).setStartDelay(1900L).setDuration(320L).withEndAction(new rb3(this.S, linearLayout)).start();
                break;
            default:
                ViewGroup viewGroup = this.S;
                xv1.f(viewGroup, "$decor");
                LinearLayout linearLayout2 = this.T;
                xv1.f(linearLayout2, "$card");
                viewGroup.removeView(linearLayout2);
                break;
        }
    }

    public /* synthetic */ rb3(LinearLayout linearLayout, ViewGroup viewGroup) {
        this.T = linearLayout;
        this.S = viewGroup;
    }
}
