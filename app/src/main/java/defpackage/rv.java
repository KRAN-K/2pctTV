package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import androidx.leanback.widget.VerticalGridView;
import androidx.recyclerview.widget.g;
import org.clipbox.player.R;
import org.clipbox.player.tv.TvDetailActivity;
import org.clipbox.player.tv.widget.TvNavBar;
import org.clipbox.player.ui.BrowseActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class rv implements ViewTreeObserver.OnGlobalFocusChangeListener {
    public final /* synthetic */ int R;
    public final /* synthetic */ Object S;

    public /* synthetic */ rv(Object obj, int i) {
        this.R = i;
        this.S = obj;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x0077  */
    @Override // android.view.ViewTreeObserver.OnGlobalFocusChangeListener
    public final void onGlobalFocusChanged(View view, View view2) {
        int i;
        FrameLayout frameLayout;
        boolean z;
        ValueAnimator valueAnimator;
        View viewFindViewById;
        int iIntValue;
        g gVarI;
        View view3;
        switch (this.R) {
            case 0:
                BrowseActivity browseActivity = (BrowseActivity) this.S;
                int i2 = BrowseActivity.p1;
                x4 x4Var = browseActivity.q0;
                if (x4Var == null) {
                    xv1.q("binding");
                    throw null;
                }
                if (view2 != x4Var.b && (frameLayout = browseActivity.V0) != null) {
                    frameLayout.setFocusable(false);
                    frameLayout.setFocusableInTouchMode(false);
                }
                if (!browseActivity.m1 && view2 != null && c96.c(browseActivity) && view2.getId() != R.id.heroPlay && view2.getId() != R.id.heroInfo && (i = browseActivity.n1) < 12) {
                    browseActivity.n1 = i + 1;
                    x4 x4Var2 = browseActivity.q0;
                    if (x4Var2 == null) {
                        xv1.q("binding");
                        throw null;
                    }
                    x4Var2.h.post(new mv(browseActivity, 3));
                }
                if (view2 == null && view != null && c96.c(browseActivity)) {
                    x4 x4Var3 = browseActivity.q0;
                    if (x4Var3 != null) {
                        x4Var3.h.post(new mv(browseActivity, 4));
                        return;
                    } else {
                        xv1.q("binding");
                        throw null;
                    }
                }
                return;
            case 1:
                TvDetailActivity tvDetailActivity = (TvDetailActivity) this.S;
                int i3 = TvDetailActivity.Y0;
                View view4 = tvDetailActivity.x0;
                if (view4 == null || view2 == null) {
                    z = false;
                } else {
                    boolean z2 = xn4.a;
                    if (xn4.o(view2, view4)) {
                        z = true;
                    } else {
                        z = false;
                    }
                }
                if (tvDetailActivity.J0 && view2 != null && view2.getId() == R.id.tvDetailReadMore) {
                    if (view4 != null) {
                        VerticalGridView verticalGridView = tvDetailActivity.q0;
                        if (verticalGridView != null) {
                            verticalGridView.postDelayed(new zm4(tvDetailActivity, view4, 2), 60L);
                            return;
                        } else {
                            xv1.q("rowsView");
                            throw null;
                        }
                    }
                    return;
                }
                if (tvDetailActivity.J0 && z) {
                    if (view4 == null || (viewFindViewById = view4.findViewById(R.id.tvDetailReadMore)) == null) {
                        return;
                    }
                    viewFindViewById.performClick();
                    return;
                }
                if (tvDetailActivity.O0 != 0 || ((valueAnimator = tvDetailActivity.P0) != null && valueAnimator.isRunning())) {
                    if (view2 == null || view2.getId() != R.id.tvDetailReadMore) {
                        if (z) {
                            tvDetailActivity.H(0);
                            return;
                        } else {
                            tvDetailActivity.R();
                            return;
                        }
                    }
                    return;
                }
                return;
            case 2:
                TvNavBar.a((TvNavBar) this.S, view, view2);
                return;
            default:
                yr4 yr4Var = (yr4) this.S;
                as asVar = yr4Var.d;
                if (asVar == null || view2 == null || asVar.E(view2) == null) {
                    return;
                }
                if (view == null || asVar.E(view) == null) {
                    int iIndexOf = yr4Var.a.indexOf(Integer.valueOf(yr4Var.b));
                    Integer numValueOf = iIndexOf >= 0 ? Integer.valueOf(iIndexOf) : null;
                    if (numValueOf == null || (gVarI = asVar.I((iIntValue = numValueOf.intValue()))) == null || (view3 = gVarI.itemView) == null || view3 == asVar.E(view2)) {
                        return;
                    }
                    asVar.post(new qh2(yr4Var, asVar, iIntValue, view3, 2));
                    return;
                }
                return;
        }
    }
}
