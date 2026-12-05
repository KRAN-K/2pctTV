package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.clipbox.player.R;
import org.clipbox.player.tv.TvCategoryActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class km4 extends u02 implements bf1 {
    public final /* synthetic */ int R;
    public final /* synthetic */ TvCategoryActivity S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ km4(TvCategoryActivity tvCategoryActivity, int i) {
        super(0);
        this.R = i;
        this.S = tvCategoryActivity;
    }

    @Override // defpackage.bf1
    public final Object invoke() {
        int i = this.R;
        TvCategoryActivity tvCategoryActivity = this.S;
        switch (i) {
            case 0:
                String stringExtra = tvCategoryActivity.getIntent().getStringExtra("tv_category_kind");
                if (stringExtra == null) {
                    stringExtra = "";
                }
                return new gm4(stringExtra, tvCategoryActivity.getIntent().getIntExtra("tv_category_id", 0));
            case 1:
                e60 e60Var = e60.a;
                int i2 = TvCategoryActivity.q1;
                String str = tvCategoryActivity.M0().a;
                xv1.f(str, "kind");
                return Boolean.valueOf(str.equals("trending"));
            case 2:
                me4 me4Var = me4.a;
                int i3 = TvCategoryActivity.q1;
                return me4.I0(tvCategoryActivity.M0().b, tvCategoryActivity.M0().a);
            case 3:
                if (tvCategoryActivity.K()) {
                    e60 e60Var2 = e60.a;
                    String str2 = tvCategoryActivity.M0().a;
                    int i4 = tvCategoryActivity.M0().b;
                    xv1.f(str2, "kind");
                    ConcurrentHashMap concurrentHashMap = e60.d;
                    List list = (List) concurrentHashMap.get(e60.b(i4, str2));
                    if (list != null) {
                        return list;
                    }
                    me4 me4Var2 = me4.a;
                    lc4 lc4VarS = me4.s(i4, str2);
                    if (lc4VarS != null) {
                        Map mapG = me4.G(lc4VarS.a ? "tv" : "movie");
                        if (!mapG.isEmpty()) {
                            ArrayList arrayListA = e60.a(tvCategoryActivity, str2, lc4VarS, mapG);
                            if (arrayListA.size() <= 2) {
                                return arrayListA;
                            }
                            concurrentHashMap.put(e60.b(i4, str2), arrayListA);
                            return arrayListA;
                        }
                    }
                } else {
                    e60 e60Var3 = e60.a;
                    String str3 = tvCategoryActivity.M0().a;
                    xv1.f(str3, "kind");
                    if (str3.equals("trending")) {
                        String string = tvCategoryActivity.getString(R.string.search_filter_all);
                        xv1.e(string, "getString(...)");
                        c60 c60Var = new c60("all", string, null, 12);
                        String string2 = tvCategoryActivity.getString(R.string.search_filter_movies);
                        xv1.e(string2, "getString(...)");
                        c60 c60Var2 = new c60("movie", string2, null, 12);
                        String string3 = tvCategoryActivity.getString(R.string.search_filter_series);
                        xv1.e(string3, "getString(...)");
                        return jc0.v(c60Var, c60Var2, new c60("tv", string3, null, 12));
                    }
                }
                return j21.R;
            default:
                String stringExtra2 = tvCategoryActivity.getIntent().getStringExtra("tv_category_side");
                if (stringExtra2 == null) {
                    return null;
                }
                if (stringExtra2.equals("movies") || stringExtra2.equals("tv")) {
                    return stringExtra2;
                }
                return null;
        }
    }
}
