package defpackage;

import android.view.View;
import androidx.leanback.widget.VerticalGridView;
import org.clipbox.player.R;
import org.clipbox.player.tv.TvSettingsActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class zr4 implements Runnable {
    public final /* synthetic */ int R;
    public final /* synthetic */ TvSettingsActivity S;

    public /* synthetic */ zr4(TvSettingsActivity tvSettingsActivity, int i) {
        this.R = i;
        this.S = tvSettingsActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.R;
        TvSettingsActivity tvSettingsActivity = this.S;
        switch (i) {
            case 0:
                Integer num = TvSettingsActivity.H0;
                tvSettingsActivity.C();
                return;
            default:
                Integer num2 = TvSettingsActivity.H0;
                VerticalGridView verticalGridView = tvSettingsActivity.q0;
                if (verticalGridView == null) {
                    xv1.q("list");
                    throw null;
                }
                int childCount = verticalGridView.getChildCount();
                for (int i2 = 0; i2 < childCount; i2++) {
                    VerticalGridView verticalGridView2 = tvSettingsActivity.q0;
                    if (verticalGridView2 == null) {
                        xv1.q("list");
                        throw null;
                    }
                    View childAt = verticalGridView2.getChildAt(i2);
                    View viewFindViewById = childAt != null ? childAt.findViewById(R.id.tvCell) : null;
                    if (viewFindViewById != null) {
                        viewFindViewById.requestFocus();
                        return;
                    }
                }
                return;
        }
    }
}
