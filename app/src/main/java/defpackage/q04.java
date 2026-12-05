package defpackage;

import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import java.util.ArrayList;
import org.clipbox.player.scraper.MovieInfo;
import org.clipbox.player.tv.widget.TvNavBar;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class q04 extends u02 implements df1 {
    public final /* synthetic */ int R;
    public final /* synthetic */ boolean S;
    public final /* synthetic */ Object T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q04(lo4 lo4Var, boolean z) {
        super(1);
        this.R = 3;
        this.T = lo4Var;
        this.S = z;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0067  */
    /* JADX WARN: Code duplicated, block: B:31:0x006d  */
    /* JADX WARN: Code duplicated, block: B:32:0x0074  */
    /* JADX WARN: Code duplicated, block: B:34:0x0080  */
    /* JADX WARN: Code duplicated, block: B:36:0x0088  */
    /* JADX WARN: Code duplicated, block: B:40:0x008d  */
    @Override // defpackage.df1
    public final Object invoke(Object obj) {
        Object obj2;
        int iT;
        int i;
        boolean z = false;
        switch (this.R) {
            case 0:
                String str = (String) obj;
                MovieInfo movieInfo = (MovieInfo) this.T;
                xv1.f(str, "vid");
                k24.u(str, "tt", false);
                if (!this.S) {
                    return cd2.B("https://", ez3.a("vidcore"), "/movie/", str, "?autoPlay=true");
                }
                String strA = ez3.a("vidcore");
                Integer season = movieInfo.getSeason();
                Integer episode = movieInfo.getEpisode();
                StringBuilder sbT = t00.t("https://", strA, "/tv/", str, "/");
                sbT.append(season);
                sbT.append("/");
                sbT.append(episode);
                sbT.append("?autoPlay=true");
                return sbT.toString();
            case 1:
                String str2 = (String) obj;
                MovieInfo movieInfo2 = (MovieInfo) this.T;
                xv1.f(str2, "vid");
                if (!this.S) {
                    return sc0.g("https://www.", ez3.a("videasy"), "/movie/", str2);
                }
                String strA2 = ez3.a("videasy");
                Integer season2 = movieInfo2.getSeason();
                Integer episode2 = movieInfo2.getEpisode();
                StringBuilder sbT2 = t00.t("https://www.", strA2, "/tv/", str2, "/");
                sbT2.append(season2);
                sbT2.append("/");
                sbT2.append(episode2);
                return sbT2.toString();
            case 2:
                String str3 = (String) obj;
                MovieInfo movieInfo3 = (MovieInfo) this.T;
                xv1.f(str3, "vid");
                if (!this.S) {
                    return cd2.B("https://", ez3.a("vidlink"), "/movie/", str3, "?autoplay=true&primaryColor=C8102F");
                }
                String strA3 = ez3.a("vidlink");
                Integer season3 = movieInfo3.getSeason();
                Integer episode3 = movieInfo3.getEpisode();
                StringBuilder sbT3 = t00.t("https://", strA3, "/tv/", str3, "/");
                sbT3.append(season3);
                sbT3.append("/");
                sbT3.append(episode3);
                sbT3.append("?autoplay=true&primaryColor=C8102F");
                return sbT3.toString();
            default:
                View view = (View) obj;
                xv1.f(view, "v");
                lo4 lo4Var = (lo4) this.T;
                EditText editText = lo4Var.E0;
                ArrayList arrayList = lo4Var.M0;
                if (view == editText) {
                    z = lo4.E(view);
                } else if (arrayList == null || !arrayList.isEmpty()) {
                    int size = arrayList.size();
                    int i2 = 0;
                    while (true) {
                        if (i2 < size) {
                            Object obj3 = arrayList.get(i2);
                            i2++;
                            if (((TextView) obj3) == view) {
                                EditText editText2 = lo4Var.E0;
                                if (editText2 == null || !editText2.isShown()) {
                                    int size2 = arrayList.size();
                                    int i3 = 0;
                                    do {
                                        if (i3 < size2) {
                                            obj2 = arrayList.get(i3);
                                            i3++;
                                        } else {
                                            obj2 = null;
                                        }
                                        if (obj2 == view) {
                                            z = true;
                                        }
                                    } while (!((TextView) obj2).isShown());
                                    if (obj2 == view) {
                                        z = true;
                                    }
                                }
                            }
                        } else if (this.S) {
                            int i4 = TvNavBar.C0;
                            z = ga6.a(view);
                        } else {
                            boolean z2 = xn4.a;
                            if (xn4.o(view, lo4Var.U())) {
                                iT = lo4Var.T();
                                i = lo4Var.V0;
                                if (i < 1) {
                                    i = 1;
                                }
                                if (iT % i == 0) {
                                    z = true;
                                }
                            } else {
                                z = lo4Var.z(view);
                            }
                        }
                    }
                } else if (this.S) {
                    int i5 = TvNavBar.C0;
                    z = ga6.a(view);
                } else {
                    boolean z3 = xn4.a;
                    if (xn4.o(view, lo4Var.U())) {
                        iT = lo4Var.T();
                        i = lo4Var.V0;
                        if (i < 1) {
                            i = 1;
                        }
                        if (iT % i == 0) {
                            z = true;
                        }
                    } else {
                        z = lo4Var.z(view);
                    }
                }
                return Boolean.valueOf(z);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ q04(boolean z, MovieInfo movieInfo, int i) {
        super(1);
        this.R = i;
        this.S = z;
        this.T = movieInfo;
    }
}
