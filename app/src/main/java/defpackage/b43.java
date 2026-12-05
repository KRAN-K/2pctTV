package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.clipbox.player.scraper.MovieInfo;
import org.clipbox.player.scraper.StreamSource;
import org.clipbox.player.tv.TvCategoryActivity;
import org.clipbox.player.ui.PlayerActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class b43 extends v54 implements rf1 {
    public final /* synthetic */ int R = 1;
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ String U;
    public final /* synthetic */ int V;
    public final /* synthetic */ Object W;
    public final /* synthetic */ Object X;
    public final /* synthetic */ Object Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b43(List list, TvCategoryActivity tvCategoryActivity, qw2 qw2Var, String str, int i, qj0 qj0Var) {
        super(2, qj0Var);
        this.W = list;
        this.X = tvCategoryActivity;
        this.Y = qw2Var;
        this.U = str;
        this.V = i;
    }

    @Override // defpackage.nr
    public final qj0 create(Object obj, qj0 qj0Var) {
        switch (this.R) {
            case 0:
                b43 b43Var = new b43((PlayerActivity) this.W, this.U, (MovieInfo) this.X, this.V, (StreamSource) this.Y, qj0Var);
                b43Var.T = obj;
                return b43Var;
            default:
                b43 b43Var2 = new b43((List) this.W, (TvCategoryActivity) this.X, (qw2) this.Y, this.U, this.V, qj0Var);
                b43Var2.T = obj;
                return b43Var2;
        }
    }

    @Override // defpackage.rf1
    public final Object invoke(Object obj, Object obj2) {
        sk0 sk0Var = (sk0) obj;
        qj0 qj0Var = (qj0) obj2;
        switch (this.R) {
            case 0:
                break;
        }
        return ((b43) create(sk0Var, qj0Var)).invokeSuspend(pu4.a);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x007c  */
    /* JADX WARN: Code duplicated, block: B:66:0x011f  */
    /* JADX WARN: Code duplicated, block: B:69:0x0124  */
    /* JADX WARN: Code duplicated, block: B:72:0x0144  */
    /* JADX WARN: Code duplicated, block: B:75:0x014c  */
    /* JADX WARN: Code duplicated, block: B:92:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:93:? A[RETURN, SYNTHETIC] */
    @Override // defpackage.nr
    public final Object invokeSuspend(Object obj) {
        Object objA;
        Map map;
        Object objG;
        Map map2;
        vj1 vj1Var;
        q3 q3Var;
        Integer numK;
        Object objB0;
        String strF0;
        String str;
        int i = this.R;
        Object obj2 = this.Y;
        Object obj3 = this.X;
        Object obj4 = this.W;
        switch (i) {
            case 0:
                PlayerActivity playerActivity = (PlayerActivity) obj4;
                MovieInfo movieInfo = (MovieInfo) obj3;
                tk0 tk0Var = tk0.R;
                int i2 = this.S;
                String str2 = this.U;
                try {
                    if (i2 != 0) {
                        if (i2 == 1) {
                            o56.d(obj);
                            objB0 = obj;
                        } else if (i2 == 2) {
                            o56.d(obj);
                            objG = obj;
                            hd3 hd3Var = (hd3) objG;
                            yr0 yr0Var = jw0.a;
                            vj1Var = r72.a;
                            q3Var = new q3(this.V, playerActivity, hd3Var, str2, (StreamSource) obj2, (qj0) null);
                            this.S = 3;
                            if (l46.g(vj1Var, q3Var, this) == tk0Var) {
                                return tk0Var;
                            }
                        } else {
                            if (i2 != 3) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            o56.d(obj);
                        }
                        return pu4.a;
                    }
                    o56.d(obj);
                    if (playerActivity.w1 == null) {
                        String tmdbId = movieInfo.getTmdbId();
                        if (tmdbId == null || (numK = j24.k(tmdbId)) == null) {
                            objA = null;
                        } else {
                            int iIntValue = numK.intValue();
                            me4 me4Var = me4.a;
                            String str3 = xv1.a(movieInfo.getType(), "tv") ? "tv" : "movie";
                            this.S = 1;
                            objB0 = me4Var.b0(iIntValue, this, str3);
                            if (objB0 == tk0Var) {
                                return tk0Var;
                            }
                        }
                        if (objA instanceof dm3) {
                            objA = null;
                        }
                        map2 = (Map) objA;
                        if (map2 != null) {
                            playerActivity.w1 = map2;
                        }
                    }
                    zd3 zd3Var = zd3.a;
                    String title = movieInfo.getTitle();
                    String year = movieInfo.getYear();
                    boolean zA = xv1.a(movieInfo.getType(), "tv");
                    Integer season = movieInfo.getSeason();
                    Integer episode = movieInfo.getEpisode();
                    map = playerActivity.w1;
                    if (map == null) {
                        map = k21.R;
                    }
                    Map map3 = map;
                    MovieInfo movieInfo2 = playerActivity.c3;
                    Integer runtimeMinutes = movieInfo2 != null ? movieInfo2.getRuntimeMinutes() : null;
                    this.S = 2;
                    objG = l46.g(jw0.b, new wd3(true, str2, title, year, zA, map3, season, episode, runtimeMinutes, null), this);
                    if (objG == tk0Var) {
                        return tk0Var;
                    }
                    hd3 hd3Var2 = (hd3) objG;
                    yr0 yr0Var2 = jw0.a;
                    vj1Var = r72.a;
                    q3Var = new q3(this.V, playerActivity, hd3Var2, str2, (StreamSource) obj2, (qj0) null);
                    this.S = 3;
                    if (l46.g(vj1Var, q3Var, this) == tk0Var) {
                        return tk0Var;
                    }
                    return pu4.a;
                    objA = (Map) objB0;
                    break;
                } catch (Throwable th) {
                    objA = o56.a(th);
                }
                if (objA instanceof dm3) {
                    objA = null;
                }
                map2 = (Map) objA;
                if (map2 != null) {
                    playerActivity.w1 = map2;
                }
                zd3 zd3Var2 = zd3.a;
                String title2 = movieInfo.getTitle();
                String year2 = movieInfo.getYear();
                boolean zA2 = xv1.a(movieInfo.getType(), "tv");
                Integer season2 = movieInfo.getSeason();
                Integer episode2 = movieInfo.getEpisode();
                map = playerActivity.w1;
                if (map == null) {
                    map = k21.R;
                }
                Map map4 = map;
                MovieInfo movieInfo3 = playerActivity.c3;
                if (movieInfo3 != null) {
                }
                this.S = 2;
                objG = l46.g(jw0.b, new wd3(true, str2, title2, year2, zA2, map4, season2, episode2, runtimeMinutes, null), this);
                if (objG == tk0Var) {
                    return tk0Var;
                }
                hd3 hd3Var3 = (hd3) objG;
                yr0 yr0Var3 = jw0.a;
                vj1Var = r72.a;
                q3Var = new q3(this.V, playerActivity, hd3Var3, str2, (StreamSource) obj2, (qj0) null);
                this.S = 3;
                if (l46.g(vj1Var, q3Var, this) == tk0Var) {
                    return tk0Var;
                }
                return pu4.a;
            default:
                tk0 tk0Var2 = tk0.R;
                int i3 = this.S;
                if (i3 != 0) {
                    if (i3 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    o56.d(obj);
                    return obj;
                }
                o56.d(obj);
                sk0 sk0Var = (sk0) this.T;
                List<qw2> list = (List) obj4;
                TvCategoryActivity tvCategoryActivity = (TvCategoryActivity) obj3;
                qw2 qw2Var = (qw2) obj2;
                ArrayList arrayList = new ArrayList(kc0.B(list, 10));
                for (qw2 qw2Var2 : list) {
                    String str4 = (String) qw2Var2.R;
                    int iIntValue2 = ((Number) qw2Var2.S).intValue();
                    if (tvCategoryActivity.p1 == null) {
                        if (xv1.a(str4, ((qw2) qw2Var.R).R)) {
                            strF0 = tvCategoryActivity.K0;
                        } else {
                            String str5 = tvCategoryActivity.K0;
                            if (str5 != null) {
                                me4 me4Var2 = me4.a;
                                strF0 = me4.F0(str5);
                            } else {
                                str = null;
                            }
                        }
                        str = strF0;
                    } else {
                        strF0 = tvCategoryActivity.K0;
                        if (list.size() == 1 && xv1.a(tvCategoryActivity.p1, str4)) {
                            str = strF0;
                        } else {
                            str = null;
                        }
                    }
                    arrayList.add(l46.a(sk0Var, null, new rc4(this.U, str4, iIntValue2, this.V, str, tvCategoryActivity, null), 3));
                }
                this.S = 1;
                Object objC = x26.c(arrayList, this);
                return objC == tk0Var2 ? tk0Var2 : objC;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b43(PlayerActivity playerActivity, String str, MovieInfo movieInfo, int i, StreamSource streamSource, qj0 qj0Var) {
        super(2, qj0Var);
        this.W = playerActivity;
        this.U = str;
        this.X = movieInfo;
        this.V = i;
        this.Y = streamSource;
    }
}
