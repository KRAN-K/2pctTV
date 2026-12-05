package defpackage;

import android.view.View;
import androidx.leanback.widget.VerticalGridView;
import androidx.recyclerview.widget.g;
import org.clipbox.player.R;
import org.clipbox.player.tv.TvSettingsActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class as4 implements Runnable {
    public final /* synthetic */ int R;
    public final /* synthetic */ TvSettingsActivity S;
    public final /* synthetic */ int T;

    public /* synthetic */ as4(int i, int i2, TvSettingsActivity tvSettingsActivity) {
        this.R = i2;
        this.S = tvSettingsActivity;
        this.T = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View view;
        View viewFindViewById;
        View view2;
        int i = this.R;
        View viewFindViewById2 = null;
        int i2 = this.T;
        TvSettingsActivity tvSettingsActivity = this.S;
        switch (i) {
            case 0:
                Integer num = TvSettingsActivity.H0;
                VerticalGridView verticalGridView = tvSettingsActivity.q0;
                if (verticalGridView == null) {
                    xv1.q("list");
                    throw null;
                }
                g gVarI = verticalGridView.I(i2);
                if (gVarI == null || (view = gVarI.itemView) == null || (viewFindViewById = view.findViewById(R.id.tvCell)) == null) {
                    return;
                }
                viewFindViewById.requestFocus();
                return;
            default:
                Integer num2 = TvSettingsActivity.H0;
                VerticalGridView verticalGridView2 = tvSettingsActivity.q0;
                if (verticalGridView2 == null) {
                    xv1.q("list");
                    throw null;
                }
                g gVarI2 = verticalGridView2.I(i2);
                if (gVarI2 != null && (view2 = gVarI2.itemView) != null) {
                    viewFindViewById2 = view2.findViewById(R.id.tvCell);
                }
                if (viewFindViewById2 == null || !viewFindViewById2.requestFocus()) {
                    tvSettingsActivity.C();
                    return;
                }
                return;
        }
    }
}
