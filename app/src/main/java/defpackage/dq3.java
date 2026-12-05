package defpackage;

import android.view.View;
import androidx.core.widget.NestedScrollView;
import org.clipbox.player.ui.SettingsActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class dq3 implements View.OnClickListener {
    public final /* synthetic */ int R;
    public final /* synthetic */ NestedScrollView S;

    public /* synthetic */ dq3(NestedScrollView nestedScrollView, int i) {
        this.R = i;
        this.S = nestedScrollView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = this.R;
        NestedScrollView nestedScrollView = this.S;
        switch (i) {
            case 0:
                nestedScrollView.u(0, (int) (nestedScrollView.getHeight() * 0.7f), false);
                break;
            default:
                int i2 = SettingsActivity.z0;
                nestedScrollView.u(0, (int) (nestedScrollView.getHeight() * 0.7f), false);
                break;
        }
    }
}
