package defpackage;

import android.view.View;
import org.clipbox.player.tv.TvAboutActivity;
import org.clipbox.player.tv.TvSettingsActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class l41 implements View.OnLongClickListener {
    public final /* synthetic */ int R;
    public final /* synthetic */ Object S;

    public /* synthetic */ l41(Object obj, int i) {
        this.R = i;
        this.S = obj;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        switch (this.R) {
            case 0:
                n41 n41Var = (n41) this.S;
                view.performHapticFeedback(0);
                n41Var.invoke();
                break;
            case 1:
                TvAboutActivity tvAboutActivity = (TvAboutActivity) this.S;
                view.performHapticFeedback(0);
                aa6.b(tvAboutActivity);
                break;
            default:
                TvSettingsActivity tvSettingsActivity = (TvSettingsActivity) this.S;
                tvSettingsActivity.u0 = 0;
                aa6.b(tvSettingsActivity);
                break;
        }
        return true;
    }
}
