package defpackage;

import android.view.View;
import androidx.leanback.widget.VerticalGridView;
import androidx.recyclerview.widget.g;
import org.clipbox.player.R;
import org.clipbox.player.tv.TvPluginsActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class gq4 implements Runnable {
    public final /* synthetic */ int R;
    public final /* synthetic */ TvPluginsActivity S;

    public /* synthetic */ gq4(TvPluginsActivity tvPluginsActivity, int i) {
        this.R = i;
        this.S = tvPluginsActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View view;
        View viewFindViewById;
        int i = this.R;
        TvPluginsActivity tvPluginsActivity = this.S;
        switch (i) {
            case 0:
                int i2 = TvPluginsActivity.v0;
                xv1.f(tvPluginsActivity, "this$0");
                tvPluginsActivity.x();
                return;
            default:
                int i3 = TvPluginsActivity.v0;
                xv1.f(tvPluginsActivity, "this$0");
                VerticalGridView verticalGridView = tvPluginsActivity.q0;
                if (verticalGridView == null) {
                    xv1.q("list");
                    throw null;
                }
                g gVarI = verticalGridView.I(1);
                if (gVarI == null || (view = gVarI.itemView) == null || (viewFindViewById = view.findViewById(R.id.tvCell)) == null) {
                    return;
                }
                viewFindViewById.requestFocus();
                return;
        }
    }
}
