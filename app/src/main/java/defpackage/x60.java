package defpackage;

import android.view.View;
import androidx.leanback.widget.VerticalGridView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.e;
import java.util.ArrayList;
import org.clipbox.player.R;
import org.clipbox.player.tv.TvAboutActivity;
import org.clipbox.player.tv.TvDetailActivity;
import org.clipbox.player.tv.TvHomeActivity;
import org.clipbox.player.tv.widget.TvNavBar;
import org.clipbox.player.ui.CategoryActivity;
import org.clipbox.player.ui.HistoryActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class x60 extends fh3 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ x60(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // defpackage.fh3
    public final void b(int i, RecyclerView recyclerView, int i2) {
        int i3 = this.a;
        Object obj = this.b;
        switch (i3) {
            case 0:
                CategoryActivity categoryActivity = (CategoryActivity) obj;
                ArrayList arrayList = CategoryActivity.Z0;
                categoryActivity.T();
                if (i2 <= 0 || categoryActivity.s0 || categoryActivity.V0 >= categoryActivity.W0) {
                    return;
                }
                e layoutManager = recyclerView.getLayoutManager();
                xv1.d(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.GridLayoutManager");
                if (((GridLayoutManager) layoutManager).d1() >= categoryActivity.q0.size() - categoryActivity.T0) {
                    categoryActivity.r0++;
                    p60 p60Var = categoryActivity.C0;
                    if (p60Var != null) {
                        categoryActivity.F(p60Var);
                        return;
                    } else {
                        xv1.q("gridAdapter");
                        throw null;
                    }
                }
                return;
            case 1:
                d91 d91Var = (d91) obj;
                int iComputeHorizontalScrollOffset = recyclerView.computeHorizontalScrollOffset();
                int iComputeVerticalScrollOffset = recyclerView.computeVerticalScrollOffset();
                int i4 = d91Var.a;
                int iComputeVerticalScrollRange = d91Var.s.computeVerticalScrollRange();
                int i5 = d91Var.r;
                d91Var.t = iComputeVerticalScrollRange - i5 > 0 && i5 >= i4;
                int iComputeHorizontalScrollRange = d91Var.s.computeHorizontalScrollRange();
                int i6 = d91Var.q;
                boolean z = iComputeHorizontalScrollRange - i6 > 0 && i6 >= i4;
                d91Var.u = z;
                boolean z2 = d91Var.t;
                if (!z2 && !z) {
                    if (d91Var.v != 0) {
                        d91Var.g(0);
                        return;
                    }
                    return;
                }
                if (z2) {
                    float f = i5;
                    d91Var.l = (int) ((((f / 2.0f) + iComputeVerticalScrollOffset) * f) / iComputeVerticalScrollRange);
                    d91Var.k = Math.min(i5, (i5 * i5) / iComputeVerticalScrollRange);
                }
                if (d91Var.u) {
                    float f2 = i6;
                    d91Var.o = (int) ((((f2 / 2.0f) + iComputeHorizontalScrollOffset) * f2) / iComputeHorizontalScrollRange);
                    d91Var.n = Math.min(i6, (i6 * i6) / iComputeHorizontalScrollRange);
                }
                int i7 = d91Var.v;
                if (i7 == 0 || i7 == 1) {
                    d91Var.g(1);
                    return;
                }
                return;
            case 2:
                int i8 = HistoryActivity.C0;
                ((HistoryActivity) obj).z();
                return;
            case 3:
                TvAboutActivity tvAboutActivity = (TvAboutActivity) obj;
                View view = tvAboutActivity.r0;
                if (view == null) {
                    xv1.q("topScrim");
                    throw null;
                }
                VerticalGridView verticalGridView = tvAboutActivity.q0;
                if (verticalGridView != null) {
                    view.setAlpha(verticalGridView.getSelectedPosition() <= 0 ? 0.0f : 1.0f);
                    return;
                } else {
                    xv1.q("list");
                    throw null;
                }
            case 4:
                int i9 = TvDetailActivity.Y0;
                ((TvDetailActivity) obj).V();
                return;
            case 5:
                ((lo4) obj).h0();
                return;
            default:
                TvHomeActivity tvHomeActivity = (TvHomeActivity) obj;
                View view2 = tvHomeActivity.H0;
                if (view2 == null && (view2 = tvHomeActivity.r0) == null) {
                    xv1.q("rowsView");
                    throw null;
                }
                int height = view2.getHeight();
                if (height <= 0) {
                    return;
                }
                View view3 = tvHomeActivity.H0;
                int i10 = -(view3 != null ? view3.getTop() : 0);
                if (i10 < 0) {
                    i10 = 0;
                }
                float fC = q46.c(i10 / height, 0.0f, 1.0f);
                View view4 = tvHomeActivity.v0;
                if (view4 == null) {
                    xv1.q("pageFade");
                    throw null;
                }
                view4.setAlpha(0.94f * fC);
                boolean z3 = fC >= 0.999f;
                ((View) tvHomeActivity.w0.getValue()).setVisibility(z3 ? 4 : 0);
                ((View) tvHomeActivity.x0.getValue()).setVisibility(z3 ? 4 : 0);
                float fC2 = q46.c(1.0f - (fC * 2.4f), 0.0f, 1.0f);
                View view5 = tvHomeActivity.H0;
                View viewFindViewById = view5 != null ? view5.findViewById(R.id.tvHeroContent) : null;
                if (viewFindViewById != null) {
                    viewFindViewById.setAlpha(fC2);
                }
                View view6 = tvHomeActivity.H0;
                View viewFindViewById2 = view6 != null ? view6.findViewById(R.id.tvHeroDots) : null;
                if (viewFindViewById2 != null) {
                    viewFindViewById2.setAlpha(fC2);
                }
                View view7 = tvHomeActivity.z0;
                if (view7 == null) {
                    xv1.q("brand");
                    throw null;
                }
                view7.setAlpha(fC2);
                View view8 = tvHomeActivity.y0;
                if (view8 == null) {
                    xv1.q("topScrim");
                    throw null;
                }
                TvNavBar tvNavBar = tvHomeActivity.s0;
                if (tvNavBar == null) {
                    xv1.q("nav");
                    throw null;
                }
                view8.setAlpha(tvNavBar.s0 ? 0.0f : 1.0f - fC2);
                View view9 = tvHomeActivity.A0;
                if (view9 == null) {
                    return;
                }
                View view10 = tvHomeActivity.v0;
                if (view10 != null) {
                    view9.setAlpha(view10.getAlpha());
                    return;
                } else {
                    xv1.q("pageFade");
                    throw null;
                }
        }
    }
}
