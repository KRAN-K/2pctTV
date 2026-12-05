package defpackage;

import android.view.View;
import org.clipbox.player.ui.BrowseActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class qv implements Runnable {
    public final /* synthetic */ int R;
    public final /* synthetic */ BrowseActivity S;
    public final /* synthetic */ View T;

    public /* synthetic */ qv(BrowseActivity browseActivity, View view, int i) {
        this.R = i;
        this.S = browseActivity;
        this.T = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.R;
        View view = this.T;
        BrowseActivity browseActivity = this.S;
        switch (i) {
            case 0:
                int i2 = BrowseActivity.p1;
                xv1.f(browseActivity, "this$0");
                xv1.f(view, "$candidate");
                if (!browseActivity.isFinishing() && !browseActivity.isDestroyed() && BrowseActivity.P(view)) {
                    view.requestFocus();
                    break;
                }
                break;
            default:
                int i3 = BrowseActivity.p1;
                xv1.f(browseActivity, "this$0");
                xv1.f(view, "$header");
                if (!browseActivity.isFinishing()) {
                    browseActivity.T(view);
                }
                break;
        }
    }
}
