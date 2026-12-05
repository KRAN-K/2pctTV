package defpackage;

import android.widget.TextView;
import com.google.mlkit.nl.translate.TranslateLanguage;
import java.util.Set;
import org.clipbox.player.R;
import org.clipbox.player.api.TmdbMovie;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class jo4 extends u02 implements df1 {
    public final /* synthetic */ int R;
    public final /* synthetic */ lo4 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ jo4(lo4 lo4Var, int i) {
        super(1);
        this.R = i;
        this.S = lo4Var;
    }

    @Override // defpackage.df1
    public final Object invoke(Object obj) {
        switch (this.R) {
            case 0:
                int iIntValue = ((Number) obj).intValue();
                lo4 lo4Var = this.S;
                if (iIntValue != lo4Var.H0.ordinal()) {
                    lo4Var.H0 = ax.values()[iIntValue];
                    TextView textView = lo4Var.G0;
                    if (textView != null) {
                        textView.setText((CharSequence) ex.e(lo4Var).get(lo4Var.H0.ordinal()));
                    }
                    lo4Var.C(lo4Var.B(), false);
                }
                return pu4.a;
            case 1:
                TmdbMovie tmdbMovie = (TmdbMovie) obj;
                xv1.f(tmdbMovie, "m");
                lo4 lo4Var2 = this.S;
                if (lo4Var2.g1 != null || !lo4Var2.l0(tmdbMovie)) {
                    if (lo4Var2.g1 != null) {
                        lo4Var2.C0();
                    } else {
                        v01.w(lo4Var2, tmdbMovie, lo4Var2.k0(), lo4Var2.x0(tmdbMovie), lo4Var2.F0() ? new ko4(lo4Var2, tmdbMovie, 0) : null, lo4Var2.I(tmdbMovie), new fo4(lo4Var2, 4));
                    }
                }
                return pu4.a;
            case 2:
                TmdbMovie tmdbMovie2 = (TmdbMovie) obj;
                xv1.f(tmdbMovie2, "m");
                lo4 lo4Var3 = this.S;
                Set set = lo4Var3.g1;
                if (set != null) {
                    String strC0 = lo4.c0(tmdbMovie2);
                    if (!set.remove(strC0)) {
                        set.add(strC0);
                    }
                    if (set.isEmpty()) {
                        lo4Var3.G();
                    } else {
                        rq4 rq4Var = lo4Var3.S0;
                        if (rq4Var == null) {
                            xv1.q("adapter");
                            throw null;
                        }
                        rq4Var.c = set;
                        rq4Var.notifyDataSetChanged();
                        lo4Var3.s0();
                    }
                } else {
                    lo4Var3.p0(tmdbMovie2);
                }
                return pu4.a;
            case 3:
                String str = (String) obj;
                xv1.f(str, "selected");
                lo4 lo4Var4 = this.S;
                if (str.equals(lo4Var4.j0())) {
                    String string = lo4Var4.getString(R.string.tv_refreshing);
                    xv1.e(string, "getString(...)");
                    df6.n(lo4Var4, string, false);
                    lo4Var4.w0();
                }
                return pu4.a;
            case 4:
                String str2 = (String) obj;
                xv1.f(str2, "selected");
                lo4 lo4Var5 = this.S;
                if (str2.equals(lo4Var5.j0())) {
                    lo4Var5.U().setSelectedPosition(0);
                    lo4Var5.N(0);
                } else {
                    ea6.d(lo4Var5, str2);
                }
                return pu4.a;
            case 5:
                String str3 = (String) obj;
                xv1.f(str3, TranslateLanguage.ITALIAN);
                return Integer.valueOf(this.S.H0(str3));
            case 6:
                String str4 = (String) obj;
                xv1.f(str4, TranslateLanguage.ITALIAN);
                this.S.o0(str4);
                return pu4.a;
            default:
                String str5 = (String) obj;
                xv1.f(str5, "chosen");
                lo4 lo4Var6 = this.S;
                if (!str5.equals(lo4Var6.U0)) {
                    lo4Var6.U0 = str5;
                    TextView textView2 = lo4Var6.t0;
                    if (textView2 == null) {
                        xv1.q("titleView");
                        throw null;
                    }
                    textView2.setText(lo4Var6.q0());
                    String strJ0 = lo4Var6.j0();
                    if (strJ0 != null) {
                        lo4Var6.W().setActive(strJ0);
                    }
                    lo4Var6.K0();
                    lo4Var6.y();
                    lo4Var6.w0();
                }
                return pu4.a;
        }
    }
}
