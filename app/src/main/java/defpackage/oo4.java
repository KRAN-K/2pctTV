package defpackage;

import androidx.leanback.widget.HorizontalGridView;
import androidx.leanback.widget.VerticalGridView;
import androidx.recyclerview.widget.c;
import androidx.recyclerview.widget.g;
import org.clipbox.player.R;
import org.clipbox.player.tv.TvHomeActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class oo4 implements Runnable {
    public final /* synthetic */ int R;
    public final /* synthetic */ TvHomeActivity S;
    public final /* synthetic */ int T;
    public final /* synthetic */ int U;

    public /* synthetic */ oo4(TvHomeActivity tvHomeActivity, int i, int i2, int i3) {
        this.R = i3;
        this.S = tvHomeActivity;
        this.T = i;
        this.U = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        HorizontalGridView horizontalGridView;
        int i = this.R;
        int i2 = 0;
        int i3 = this.U;
        int i4 = this.T;
        TvHomeActivity tvHomeActivity = this.S;
        switch (i) {
            case 0:
                int i5 = TvHomeActivity.V0;
                VerticalGridView verticalGridView = tvHomeActivity.r0;
                if (verticalGridView == null) {
                    xv1.q("rowsView");
                    throw null;
                }
                g gVarI = verticalGridView.I(i4);
                if (gVarI == null || (horizontalGridView = (HorizontalGridView) gVarI.itemView.findViewById(R.id.tvRailList)) == null) {
                    return;
                }
                c adapter = horizontalGridView.getAdapter();
                int itemCount = adapter != null ? adapter.getItemCount() : 0;
                if (itemCount <= 0) {
                    return;
                }
                int iD = q46.d(i3, 0, itemCount - 1);
                horizontalGridView.setSelectedPosition(iD);
                horizontalGridView.post(new oj(horizontalGridView, iD, 8));
                return;
            default:
                int i6 = TvHomeActivity.V0;
                if (tvHomeActivity.isFinishing() || tvHomeActivity.isDestroyed()) {
                    return;
                }
                VerticalGridView verticalGridView2 = tvHomeActivity.r0;
                if (verticalGridView2 == null) {
                    xv1.q("rowsView");
                    throw null;
                }
                verticalGridView2.setSelectedPosition(i4);
                VerticalGridView verticalGridView3 = tvHomeActivity.r0;
                if (verticalGridView3 != null) {
                    verticalGridView3.post(new oo4(tvHomeActivity, i4, i3, i2));
                    return;
                } else {
                    xv1.q("rowsView");
                    throw null;
                }
        }
    }
}
