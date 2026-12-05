package defpackage;

import android.content.Intent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.g;
import com.google.android.material.appbar.MaterialToolbar;
import com.google.mlkit.nl.translate.TranslateLanguage;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import org.clipbox.player.R;
import org.clipbox.player.api.TmdbMovie;
import org.clipbox.player.ui.CategoryActivity;
import org.clipbox.player.ui.DetailActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class v60 extends u02 implements df1 {
    public final /* synthetic */ int R;
    public final /* synthetic */ CategoryActivity S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ v60(CategoryActivity categoryActivity, int i) {
        super(1);
        this.R = i;
        this.S = categoryActivity;
    }

    /* JADX WARN: Code duplicated, block: B:45:0x00f7  */
    @Override // defpackage.df1
    public final Object invoke(Object obj) {
        RecyclerView recyclerView;
        g gVarM;
        View view;
        int i = this.R;
        int top = 0;
        boolean z = false;
        top = 0;
        int i2 = 2;
        qj0 qj0Var = null;
        int i3 = 1;
        pu4 pu4Var = pu4.a;
        CategoryActivity categoryActivity = this.S;
        switch (i) {
            case 0:
                TmdbMovie tmdbMovie = (TmdbMovie) obj;
                xv1.f(tmdbMovie, TranslateLanguage.ITALIAN);
                ArrayList arrayList = CategoryActivity.Z0;
                if (c96.c(categoryActivity) && (recyclerView = categoryActivity.D0) != null) {
                    View viewFindFocus = recyclerView.findFocus();
                    if (viewFindFocus == null) {
                        gVarM = null;
                    } else {
                        RecyclerView recyclerView2 = categoryActivity.D0;
                        if (recyclerView2 == null) {
                            xv1.q("rv");
                            throw null;
                        }
                        View viewE = recyclerView2.E(viewFindFocus);
                        if (viewE == null) {
                            gVarM = null;
                        } else {
                            gVarM = recyclerView2.M(viewE);
                        }
                    }
                    categoryActivity.P0 = gVarM != null ? gVarM.getBindingAdapterPosition() : -1;
                    if (gVarM != null && (view = gVarM.itemView) != null) {
                        top = view.getTop();
                    }
                    categoryActivity.Q0 = top;
                }
                l46.c(pi5.a(categoryActivity), jw0.b, new tw(tmdbMovie, qj0Var, i3), 2);
                Intent intent = new Intent(categoryActivity, (Class<?>) DetailActivity.class);
                intent.putExtra(TranslateLanguage.INDONESIAN, tmdbMovie.getId());
                intent.putExtra("type", tmdbMovie.getMediaType());
                intent.putExtra("title", tmdbMovie.getTitle());
                String backdropUrl = tmdbMovie.getBackdropUrl();
                if (backdropUrl == null) {
                    backdropUrl = tmdbMovie.getPosterUrl();
                }
                intent.putExtra("backdrop", backdropUrl);
                intent.putExtra("poster", tmdbMovie.getPosterUrl());
                pa.f(categoryActivity, intent);
                return pu4Var;
            case 1:
                TmdbMovie tmdbMovie2 = (TmdbMovie) obj;
                xv1.f(tmdbMovie2, TranslateLanguage.ITALIAN);
                return Boolean.valueOf(categoryActivity.y0.contains(tmdbMovie2.getId() + "_" + tmdbMovie2.getMediaType()));
            case 2:
                TmdbMovie tmdbMovie3 = (TmdbMovie) obj;
                xv1.f(tmdbMovie3, TranslateLanguage.ITALIAN);
                LinkedHashSet linkedHashSet = categoryActivity.y0;
                if (categoryActivity.x0) {
                    String strL = t00.l(tmdbMovie3.getId(), "_", tmdbMovie3.getMediaType());
                    if (!linkedHashSet.add(strL)) {
                        linkedHashSet.remove(strL);
                    }
                    MaterialToolbar materialToolbar = (MaterialToolbar) categoryActivity.findViewById(R.id.toolbar);
                    if (materialToolbar != null) {
                        materialToolbar.setTitle(categoryActivity.L());
                    }
                    p60 p60Var = categoryActivity.C0;
                    if (p60Var == null) {
                        xv1.q("gridAdapter");
                        throw null;
                    }
                    p60Var.notifyDataSetChanged();
                    z = true;
                }
                return Boolean.valueOf(z);
            case 3:
                TmdbMovie tmdbMovie4 = (TmdbMovie) obj;
                xv1.f(tmdbMovie4, "removed");
                String strL2 = t00.l(tmdbMovie4.getId(), "_", tmdbMovie4.getMediaType());
                oc0.H(categoryActivity.q0, new hp(strL2, i3));
                oc0.H(categoryActivity.F0, new hp(strL2, i2));
                p60 p60Var2 = categoryActivity.C0;
                if (p60Var2 != null) {
                    p60Var2.notifyDataSetChanged();
                    return pu4Var;
                }
                xv1.q("gridAdapter");
                throw null;
            default:
                categoryActivity.G0 = ax.values()[((Number) obj).intValue()];
                categoryActivity.H();
                categoryActivity.x();
                return pu4Var;
        }
    }
}
