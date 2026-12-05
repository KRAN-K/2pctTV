package defpackage;

import com.google.mlkit.nl.translate.TranslateLanguage;
import java.util.Locale;
import java.util.Map;
import org.clipbox.player.api.TmdbMovie;
import org.clipbox.player.ui.PlayerActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class hp extends u02 implements df1 {
    public final /* synthetic */ int R;
    public final /* synthetic */ String S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ hp(int i, String str, PlayerActivity playerActivity) {
        super(1);
        this.R = i;
        this.S = str;
    }

    /* JADX WARN: Code duplicated, block: B:68:0x019f  */
    @Override // defpackage.df1
    public final Object invoke(Object obj) {
        String str;
        switch (this.R) {
            case 0:
                tw1 tw1Var = (tw1) obj;
                xv1.f(tw1Var, "json");
                String strW = tw1Var.w("token", "");
                String str2 = this.S;
                xv1.c(strW);
                if (c24.J(strW) || strW.equals(str2)) {
                    strW = null;
                }
                if (strW != null) {
                    String str3 = this.S;
                    try {
                        cr crVar = cr.a;
                        nb0 nb0Var = cr.k;
                        if (nb0Var != null) {
                            nb0Var.invoke(str3, strW);
                        }
                    } catch (Throwable th) {
                        o56.a(th);
                    }
                    break;
                }
                int iG = tw1Var.g(TranslateLanguage.INDONESIAN);
                String strK = tw1Var.k("username");
                boolean z = tw1Var.r(0, "vip") == 1;
                long j = tw1Var.j("created_at");
                if (tw1Var.m("avatar")) {
                    str = null;
                } else {
                    String strW2 = tw1Var.w("avatar", "");
                    xv1.c(strW2);
                    if (c24.J(strW2)) {
                        str = null;
                    } else {
                        str = strW2;
                    }
                }
                int iR = tw1Var.r(0, "vipPaid");
                boolean z2 = tw1Var.r(0, "vipAdmin") == 1;
                boolean zP = tw1Var.p("deviceLimit", false);
                String strW3 = tw1Var.w("tier", "");
                xv1.e(strW3, "optString(...)");
                String strW4 = tw1Var.m("displayName") ? "" : tw1Var.w("displayName", "");
                xv1.c(strW4);
                return new oo(iG, strK, z, j, str, iR, z2, zP, strW3, strW4);
            case 1:
                TmdbMovie tmdbMovie = (TmdbMovie) obj;
                xv1.f(tmdbMovie, TranslateLanguage.ITALIAN);
                return Boolean.valueOf(xv1.a(t00.l(tmdbMovie.getId(), "_", tmdbMovie.getMediaType()), this.S));
            case 2:
                TmdbMovie tmdbMovie2 = (TmdbMovie) obj;
                xv1.f(tmdbMovie2, TranslateLanguage.ITALIAN);
                return Boolean.valueOf(xv1.a(t00.l(tmdbMovie2.getId(), "_", tmdbMovie2.getMediaType()), this.S));
            case 3:
                xv1.f((y82) obj, TranslateLanguage.ITALIAN);
                return cd2.p("/t/p/", this.S, "/");
            case 4:
                Map.Entry entry = (Map.Entry) obj;
                xv1.f(entry, TranslateLanguage.ITALIAN);
                String strY2 = PlayerActivity.y2((String) entry.getKey());
                return (strY2 != null ? strY2 : "").equals(this.S) ? 0 : 1;
            case 5:
                Map.Entry entry2 = (Map.Entry) obj;
                xv1.f(entry2, TranslateLanguage.ITALIAN);
                String strY3 = PlayerActivity.y2((String) entry2.getKey());
                return (strY3 != null ? strY3 : "").equals(this.S) ? 0 : 1;
            case 6:
                w90 w90Var = (w90) obj;
                xv1.f(w90Var, TranslateLanguage.ITALIAN);
                String str4 = w90Var.a;
                if (c24.j0(str4, '-').equals(this.S)) {
                    return 0;
                }
                return str4.equals(TranslateLanguage.ENGLISH) ? 1 : 2;
            case 7:
                h81 h81Var = (h81) obj;
                xv1.f(h81Var, TranslateLanguage.ITALIAN);
                return Boolean.valueOf(xv1.a(h81Var.a.getUrl(), this.S));
            case 8:
                TmdbMovie tmdbMovie3 = (TmdbMovie) obj;
                xv1.f(tmdbMovie3, TranslateLanguage.ITALIAN);
                String lowerCase = tmdbMovie3.getTitle().toLowerCase(Locale.ROOT);
                xv1.e(lowerCase, "toLowerCase(...)");
                return k24.u(lowerCase, this.S, false) ? 0 : 1;
            default:
                TmdbMovie tmdbMovie4 = (TmdbMovie) obj;
                xv1.f(tmdbMovie4, TranslateLanguage.ITALIAN);
                String lowerCase2 = tmdbMovie4.getTitle().toLowerCase(Locale.ROOT);
                xv1.e(lowerCase2, "toLowerCase(...)");
                if (k24.u(lowerCase2, this.S, false)) {
                    return Integer.valueOf(-tmdbMovie4.getVoteCount());
                }
                return 0;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ hp(String str, int i) {
        super(1);
        this.R = i;
        this.S = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hp(String str, sk0 sk0Var) {
        super(1);
        this.R = 0;
        this.S = str;
    }
}
