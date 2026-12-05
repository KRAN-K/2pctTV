package defpackage;

import android.content.Intent;
import org.clipbox.player.api.TmdbMovie;
import org.clipbox.player.tv.TvCategoryActivity;
import org.clipbox.player.tv.TvHomeActivity;
import org.clipbox.player.tv.TvMyListActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class vo4 extends u02 implements rf1 {
    public final /* synthetic */ int R;
    public final /* synthetic */ TvHomeActivity S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ vo4(TvHomeActivity tvHomeActivity, int i) {
        super(2);
        this.R = i;
        this.S = tvHomeActivity;
    }

    @Override // defpackage.rf1
    public final Object invoke(Object obj, Object obj2) {
        int i = this.R;
        pu4 pu4Var = pu4.a;
        TvHomeActivity tvHomeActivity = this.S;
        switch (i) {
            case 0:
                String str = (String) obj;
                gm4 gm4Var = (gm4) obj2;
                xv1.f(str, "title");
                xv1.f(gm4Var, "feed");
                int i2 = TvHomeActivity.V0;
                tvHomeActivity.getClass();
                String str2 = gm4Var.a;
                int i3 = gm4Var.b;
                if (!xv1.a(str2, "userlist")) {
                    Intent intent = new Intent(tvHomeActivity, (Class<?>) TvCategoryActivity.class);
                    intent.putExtra("tv_category_title", str);
                    intent.putExtra("tv_category_kind", str2);
                    intent.putExtra("tv_category_id", i3);
                    String str3 = tvHomeActivity.D0;
                    String str4 = xv1.a(str3, "movies") ? "movies" : xv1.a(str3, "shows") ? "tv" : null;
                    if (str4 != null) {
                        intent.putExtra("tv_category_side", str4);
                    }
                    tvHomeActivity.startActivity(intent);
                } else {
                    tvHomeActivity.startActivity(new Intent(tvHomeActivity, (Class<?>) TvMyListActivity.class).putExtra("tv_mylist_user_list", i3));
                }
                break;
            default:
                TmdbMovie tmdbMovie = (TmdbMovie) obj;
                gr4 gr4Var = (gr4) obj2;
                xv1.f(tmdbMovie, "m");
                xv1.f(gr4Var, "row");
                v01.z(tvHomeActivity, tmdbMovie, gr4Var.c.equals("continue"), new qo4(tvHomeActivity, 7), 56);
                break;
        }
        return pu4Var;
    }
}
