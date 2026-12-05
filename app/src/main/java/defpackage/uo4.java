package defpackage;

import android.view.View;
import android.view.ViewGroup;
import androidx.leanback.widget.VerticalGridView;
import androidx.recyclerview.widget.RecyclerView;
import com.google.mlkit.nl.translate.TranslateLanguage;
import org.clipbox.player.R;
import org.clipbox.player.api.TmdbMovie;
import org.clipbox.player.tv.TvHomeActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class uo4 extends u02 implements df1 {
    public final /* synthetic */ int R;
    public final /* synthetic */ TvHomeActivity S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ uo4(TvHomeActivity tvHomeActivity, int i) {
        super(1);
        this.R = i;
        this.S = tvHomeActivity;
    }

    /* JADX WARN: Code duplicated, block: B:44:0x0105  */
    @Override // defpackage.df1
    public final Object invoke(Object obj) {
        final int i = 0;
        switch (this.R) {
            case 0:
                String str = (String) obj;
                xv1.f(str, "selected");
                TvHomeActivity tvHomeActivity = this.S;
                if (str.equals(tvHomeActivity.D0)) {
                    String string = tvHomeActivity.getString(R.string.tv_refreshing);
                    xv1.e(string, "getString(...)");
                    df6.n(tvHomeActivity, string, false);
                    tvHomeActivity.E0.remove(tvHomeActivity.D0);
                    tvHomeActivity.z(tvHomeActivity.D0);
                    VerticalGridView verticalGridView = tvHomeActivity.r0;
                    if (verticalGridView == null) {
                        xv1.q("rowsView");
                        throw null;
                    }
                    verticalGridView.setSelectedPosition(0);
                    tvHomeActivity.D(tvHomeActivity.D0);
                }
                return pu4.a;
            case 1:
                String str2 = (String) obj;
                TvHomeActivity tvHomeActivity2 = this.S;
                xv1.f(str2, "selected");
                int iHashCode = str2.hashCode();
                if (iHashCode == -1068259517 ? str2.equals("movies") : iHashCode == 3208415 ? str2.equals("home") : iHashCode == 109413654 && str2.equals("shows")) {
                    int i2 = TvHomeActivity.V0;
                    tvHomeActivity2.I(str2);
                } else {
                    ea6.d(tvHomeActivity2, str2);
                }
                return pu4.a;
            case 2:
                TmdbMovie tmdbMovie = (TmdbMovie) obj;
                xv1.f(tmdbMovie, TranslateLanguage.ITALIAN);
                TvHomeActivity tvHomeActivity3 = this.S;
                int i3 = TvHomeActivity.V0;
                tvHomeActivity3.E(tmdbMovie);
                return pu4.a;
            case 3:
                View view = (View) obj;
                xv1.f(view, TranslateLanguage.ITALIAN);
                final TvHomeActivity tvHomeActivity4 = this.S;
                tvHomeActivity4.H0 = view;
                VerticalGridView verticalGridView2 = tvHomeActivity4.r0;
                if (verticalGridView2 == null) {
                    xv1.q("rowsView");
                    throw null;
                }
                int height = verticalGridView2.getHeight();
                Integer numValueOf = Integer.valueOf(height);
                if (height <= 0) {
                    numValueOf = null;
                }
                int iIntValue = (int) ((numValueOf != null ? numValueOf.intValue() : tvHomeActivity4.getResources().getDisplayMetrics().heightPixels) * 0.86f);
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                if (layoutParams == null || layoutParams.height != iIntValue) {
                    ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
                    if (layoutParams2 == null) {
                        layoutParams2 = new dh3(-1, iIntValue);
                    }
                    layoutParams2.height = iIntValue;
                    view.setLayoutParams(layoutParams2);
                }
                TmdbMovie tmdbMovieA = tvHomeActivity4.A();
                if (tmdbMovieA != null) {
                    tvHomeActivity4.x(view, tmdbMovieA);
                }
                View viewFindViewById = view.findViewById(R.id.tvHeroPlay);
                View viewFindViewById2 = view.findViewById(R.id.tvHeroAdd);
                View viewFindViewById3 = view.findViewById(R.id.tvHeroInfo);
                boolean z = xn4.a;
                xv1.c(viewFindViewById);
                xn4.b(viewFindViewById, 28.0f, false, 8);
                xv1.c(viewFindViewById2);
                xn4.b(viewFindViewById2, 22.0f, false, 8);
                xv1.c(viewFindViewById3);
                xn4.b(viewFindViewById3, 22.0f, false, 8);
                final int i4 = 2;
                viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: no4
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        qw2 qw2Var;
                        int i5 = i4;
                        TvHomeActivity tvHomeActivity5 = tvHomeActivity4;
                        switch (i5) {
                            case 0:
                                int i6 = TvHomeActivity.V0;
                                xv1.f(tvHomeActivity5, "this$0");
                                TmdbMovie tmdbMovieA2 = tvHomeActivity5.A();
                                if (tmdbMovieA2 != null) {
                                    tvHomeActivity5.E(tmdbMovieA2);
                                }
                                break;
                            case 1:
                                int i7 = TvHomeActivity.V0;
                                TmdbMovie tmdbMovieA3 = tvHomeActivity5.A();
                                if (tmdbMovieA3 != null) {
                                    oo2 oo2Var = oo2.a;
                                    df6.m(tvHomeActivity5, oo2.i(tvHomeActivity5, new mo2(tmdbMovieA3.getId(), tmdbMovieA3.getMediaType(), tmdbMovieA3.getTitle(), tmdbMovieA3.getPosterPath(), tmdbMovieA3.getBackdropPath(), tmdbMovieA3.getYear(), tmdbMovieA3.getVoteAverage())) ? R.string.added_to_my_list : R.string.removed_from_my_list, false);
                                    tvHomeActivity5.y();
                                    break;
                                }
                                break;
                            default:
                                int i8 = TvHomeActivity.V0;
                                TvHomeActivity tvHomeActivity6 = tvHomeActivity4;
                                TmdbMovie tmdbMovieA4 = tvHomeActivity6.A();
                                if (tmdbMovieA4 != null && ye6.a(tvHomeActivity6)) {
                                    if (xv1.a(tmdbMovieA4.getMediaType(), "tv")) {
                                        j93 j93Var = j93.a;
                                        qw2 qw2VarC = j93.C(tvHomeActivity6, tmdbMovieA4.getId());
                                        int iIntValue2 = ((Number) qw2VarC.R).intValue();
                                        int iIntValue3 = ((Number) qw2VarC.S).intValue();
                                        Integer numValueOf2 = Integer.valueOf(iIntValue2);
                                        if (iIntValue2 <= 0) {
                                            numValueOf2 = null;
                                        }
                                        Integer numValueOf3 = Integer.valueOf(numValueOf2 != null ? numValueOf2.intValue() : 1);
                                        Integer numValueOf4 = Integer.valueOf(iIntValue3);
                                        if (iIntValue3 <= 0) {
                                            numValueOf4 = null;
                                        }
                                        qw2Var = new qw2(numValueOf3, Integer.valueOf(numValueOf4 != null ? numValueOf4.intValue() : 1));
                                    } else {
                                        qw2Var = new qw2(null, null);
                                    }
                                    l46.c(pi5.a(tvHomeActivity6), null, new n3(tvHomeActivity6, tmdbMovieA4, (Integer) qw2Var.R, (Integer) qw2Var.S, (qj0) null, 10), 3);
                                    break;
                                }
                                break;
                        }
                    }
                });
                viewFindViewById3.setOnClickListener(new View.OnClickListener() { // from class: no4
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        qw2 qw2Var;
                        int i5 = i;
                        TvHomeActivity tvHomeActivity5 = tvHomeActivity4;
                        switch (i5) {
                            case 0:
                                int i6 = TvHomeActivity.V0;
                                xv1.f(tvHomeActivity5, "this$0");
                                TmdbMovie tmdbMovieA2 = tvHomeActivity5.A();
                                if (tmdbMovieA2 != null) {
                                    tvHomeActivity5.E(tmdbMovieA2);
                                }
                                break;
                            case 1:
                                int i7 = TvHomeActivity.V0;
                                TmdbMovie tmdbMovieA3 = tvHomeActivity5.A();
                                if (tmdbMovieA3 != null) {
                                    oo2 oo2Var = oo2.a;
                                    df6.m(tvHomeActivity5, oo2.i(tvHomeActivity5, new mo2(tmdbMovieA3.getId(), tmdbMovieA3.getMediaType(), tmdbMovieA3.getTitle(), tmdbMovieA3.getPosterPath(), tmdbMovieA3.getBackdropPath(), tmdbMovieA3.getYear(), tmdbMovieA3.getVoteAverage())) ? R.string.added_to_my_list : R.string.removed_from_my_list, false);
                                    tvHomeActivity5.y();
                                    break;
                                }
                                break;
                            default:
                                int i8 = TvHomeActivity.V0;
                                TvHomeActivity tvHomeActivity6 = tvHomeActivity4;
                                TmdbMovie tmdbMovieA4 = tvHomeActivity6.A();
                                if (tmdbMovieA4 != null && ye6.a(tvHomeActivity6)) {
                                    if (xv1.a(tmdbMovieA4.getMediaType(), "tv")) {
                                        j93 j93Var = j93.a;
                                        qw2 qw2VarC = j93.C(tvHomeActivity6, tmdbMovieA4.getId());
                                        int iIntValue2 = ((Number) qw2VarC.R).intValue();
                                        int iIntValue3 = ((Number) qw2VarC.S).intValue();
                                        Integer numValueOf2 = Integer.valueOf(iIntValue2);
                                        if (iIntValue2 <= 0) {
                                            numValueOf2 = null;
                                        }
                                        Integer numValueOf3 = Integer.valueOf(numValueOf2 != null ? numValueOf2.intValue() : 1);
                                        Integer numValueOf4 = Integer.valueOf(iIntValue3);
                                        if (iIntValue3 <= 0) {
                                            numValueOf4 = null;
                                        }
                                        qw2Var = new qw2(numValueOf3, Integer.valueOf(numValueOf4 != null ? numValueOf4.intValue() : 1));
                                    } else {
                                        qw2Var = new qw2(null, null);
                                    }
                                    l46.c(pi5.a(tvHomeActivity6), null, new n3(tvHomeActivity6, tmdbMovieA4, (Integer) qw2Var.R, (Integer) qw2Var.S, (qj0) null, 10), 3);
                                    break;
                                }
                                break;
                        }
                    }
                });
                final int i5 = 1;
                viewFindViewById2.setOnClickListener(new View.OnClickListener() { // from class: no4
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        qw2 qw2Var;
                        int i6 = i5;
                        TvHomeActivity tvHomeActivity5 = tvHomeActivity4;
                        switch (i6) {
                            case 0:
                                int i7 = TvHomeActivity.V0;
                                xv1.f(tvHomeActivity5, "this$0");
                                TmdbMovie tmdbMovieA2 = tvHomeActivity5.A();
                                if (tmdbMovieA2 != null) {
                                    tvHomeActivity5.E(tmdbMovieA2);
                                }
                                break;
                            case 1:
                                int i8 = TvHomeActivity.V0;
                                TmdbMovie tmdbMovieA3 = tvHomeActivity5.A();
                                if (tmdbMovieA3 != null) {
                                    oo2 oo2Var = oo2.a;
                                    df6.m(tvHomeActivity5, oo2.i(tvHomeActivity5, new mo2(tmdbMovieA3.getId(), tmdbMovieA3.getMediaType(), tmdbMovieA3.getTitle(), tmdbMovieA3.getPosterPath(), tmdbMovieA3.getBackdropPath(), tmdbMovieA3.getYear(), tmdbMovieA3.getVoteAverage())) ? R.string.added_to_my_list : R.string.removed_from_my_list, false);
                                    tvHomeActivity5.y();
                                    break;
                                }
                                break;
                            default:
                                int i9 = TvHomeActivity.V0;
                                TvHomeActivity tvHomeActivity6 = tvHomeActivity4;
                                TmdbMovie tmdbMovieA4 = tvHomeActivity6.A();
                                if (tmdbMovieA4 != null && ye6.a(tvHomeActivity6)) {
                                    if (xv1.a(tmdbMovieA4.getMediaType(), "tv")) {
                                        j93 j93Var = j93.a;
                                        qw2 qw2VarC = j93.C(tvHomeActivity6, tmdbMovieA4.getId());
                                        int iIntValue2 = ((Number) qw2VarC.R).intValue();
                                        int iIntValue3 = ((Number) qw2VarC.S).intValue();
                                        Integer numValueOf2 = Integer.valueOf(iIntValue2);
                                        if (iIntValue2 <= 0) {
                                            numValueOf2 = null;
                                        }
                                        Integer numValueOf3 = Integer.valueOf(numValueOf2 != null ? numValueOf2.intValue() : 1);
                                        Integer numValueOf4 = Integer.valueOf(iIntValue3);
                                        if (iIntValue3 <= 0) {
                                            numValueOf4 = null;
                                        }
                                        qw2Var = new qw2(numValueOf3, Integer.valueOf(numValueOf4 != null ? numValueOf4.intValue() : 1));
                                    } else {
                                        qw2Var = new qw2(null, null);
                                    }
                                    l46.c(pi5.a(tvHomeActivity6), null, new n3(tvHomeActivity6, tmdbMovieA4, (Integer) qw2Var.R, (Integer) qw2Var.S, (qj0) null, 10), 3);
                                    break;
                                }
                                break;
                        }
                    }
                });
                tvHomeActivity4.y();
                if (tvHomeActivity4.getCurrentFocus() != null) {
                    View currentFocus = tvHomeActivity4.getCurrentFocus();
                    VerticalGridView verticalGridView3 = tvHomeActivity4.r0;
                    if (verticalGridView3 == null) {
                        xv1.q("rowsView");
                        throw null;
                    }
                    if (!xn4.o(currentFocus, verticalGridView3)) {
                        tvHomeActivity4.C();
                    }
                } else {
                    tvHomeActivity4.C();
                }
                return pu4.a;
            case 4:
                gr4 gr4Var = (gr4) obj;
                xv1.f(gr4Var, TranslateLanguage.ITALIAN);
                TvHomeActivity.w(this.S, gr4Var);
                return pu4.a;
            case 5:
                int iIntValue2 = ((Number) obj).intValue();
                VerticalGridView verticalGridView4 = this.S.r0;
                if (verticalGridView4 != null) {
                    return (RecyclerView) verticalGridView4.getChildAt(iIntValue2).findViewById(R.id.tvRailList);
                }
                xv1.q("rowsView");
                throw null;
            default:
                ((Boolean) obj).getClass();
                TvHomeActivity tvHomeActivity5 = this.S;
                tvHomeActivity5.runOnUiThread(new mo4(tvHomeActivity5, 7));
                return pu4.a;
        }
    }
}
