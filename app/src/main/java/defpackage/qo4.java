package defpackage;

import android.view.View;
import androidx.leanback.widget.HorizontalGridView;
import androidx.leanback.widget.VerticalGridView;
import java.util.ArrayList;
import org.clipbox.player.R;
import org.clipbox.player.api.TmdbMovie;
import org.clipbox.player.tv.TvHomeActivity;
import org.clipbox.player.tv.widget.TvNavBar;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class qo4 extends u02 implements bf1 {
    public final /* synthetic */ int R;
    public final /* synthetic */ TvHomeActivity S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ qo4(TvHomeActivity tvHomeActivity, int i) {
        super(0);
        this.R = i;
        this.S = tvHomeActivity;
    }

    @Override // defpackage.bf1
    public final Object invoke() {
        View view;
        TmdbMovie tmdbMovieA;
        TvNavBar tvNavBar;
        HorizontalGridView horizontalGridView;
        int i = this.R;
        boolean z = true;
        z = true;
        int selectedPosition = 0;
        pu4 pu4Var = pu4.a;
        TvHomeActivity tvHomeActivity = this.S;
        switch (i) {
            case 0:
                int i2 = TvHomeActivity.V0;
                if (!tvHomeActivity.C() && !tvHomeActivity.B()) {
                    z = false;
                }
                return Boolean.valueOf(z);
            case 1:
                if (!tvHomeActivity.isFinishing() && !tvHomeActivity.isDestroyed() && (view = tvHomeActivity.H0) != null && (tmdbMovieA = tvHomeActivity.A()) != null) {
                    tvHomeActivity.x(view, tmdbMovieA);
                }
                return pu4Var;
            case 2:
                if (!tvHomeActivity.isFinishing() && (tvNavBar = tvHomeActivity.s0) != null) {
                    tvNavBar.i();
                }
                return pu4Var;
            case 3:
                tvHomeActivity.U0 = false;
                ArrayList arrayList = tvHomeActivity.B0;
                int size = arrayList.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj = arrayList.get(i3);
                    i3++;
                    gr4 gr4Var = (gr4) obj;
                    gr4Var.g = false;
                    tz3 tz3Var = gr4Var.h;
                    if (tz3Var != null) {
                        tz3Var.d(null);
                    }
                    gr4Var.h = null;
                }
                int size2 = arrayList.size();
                while (selectedPosition < size2) {
                    Object obj2 = arrayList.get(selectedPosition);
                    selectedPosition++;
                    TvHomeActivity.w(tvHomeActivity, (gr4) obj2);
                }
                return pu4Var;
            case 4:
                return tvHomeActivity.findViewById(R.id.tvScrimBottom);
            case 5:
                return tvHomeActivity.findViewById(R.id.tvScrimSide);
            case 6:
                j93 j93Var = j93.a;
                return Integer.valueOf(j93.D(tvHomeActivity));
            default:
                if (xv1.a(tvHomeActivity.D0, "home")) {
                    VerticalGridView verticalGridView = tvHomeActivity.r0;
                    if (verticalGridView == null) {
                        xv1.q("rowsView");
                        throw null;
                    }
                    int selectedPosition2 = verticalGridView.getSelectedPosition();
                    View currentFocus = tvHomeActivity.getCurrentFocus();
                    if (currentFocus != null && (horizontalGridView = (HorizontalGridView) as3.g(as3.e(as3.i(currentFocus.getParent(), uc4.Z), uc4.a0))) != null) {
                        selectedPosition = horizontalGridView.getSelectedPosition();
                    }
                    tvHomeActivity.z("home");
                    VerticalGridView verticalGridView2 = tvHomeActivity.r0;
                    if (verticalGridView2 == null) {
                        xv1.q("rowsView");
                        throw null;
                    }
                    verticalGridView2.post(new oo4(tvHomeActivity, selectedPosition2, selectedPosition, z ? 1 : 0));
                }
                return pu4Var;
        }
    }
}
