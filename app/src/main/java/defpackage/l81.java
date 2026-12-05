package defpackage;

import java.util.ArrayList;
import java.util.Map;
import java.util.Set;
import org.clipbox.player.scraper.MovieInfo;
import org.clipbox.player.scraper.StreamSource;
import org.clipbox.player.scraper.Subtitle;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class l81 extends v54 implements rf1 {
    public final /* synthetic */ int R;
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ String U;
    public final /* synthetic */ String V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ l81(int i, String str, String str2, qj0 qj0Var) {
        super(2, qj0Var);
        this.R = i;
        this.U = str;
        this.V = str2;
    }

    @Override // defpackage.nr
    public final qj0 create(Object obj, qj0 qj0Var) {
        int i = this.R;
        String str = this.V;
        String str2 = this.U;
        switch (i) {
            case 0:
                l81 l81Var = new l81(0, str2, str, qj0Var);
                l81Var.T = obj;
                return l81Var;
            case 1:
                l81 l81Var2 = new l81(1, str2, str, qj0Var);
                l81Var2.T = obj;
                return l81Var2;
            case 2:
                l81 l81Var3 = new l81(2, str2, str, qj0Var);
                l81Var3.T = obj;
                return l81Var3;
            case 3:
                zd3 zd3Var = zd3.a;
                l81 l81Var4 = new l81(str2, str, qj0Var);
                l81Var4.T = obj;
                return l81Var4;
            default:
                l81 l81Var5 = new l81(4, str2, str, qj0Var);
                l81Var5.T = obj;
                return l81Var5;
        }
    }

    @Override // defpackage.rf1
    public final Object invoke(Object obj, Object obj2) {
        MovieInfo movieInfo = (MovieInfo) obj;
        qj0 qj0Var = (qj0) obj2;
        switch (this.R) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
            case 3:
                break;
        }
        return ((l81) create(movieInfo, qj0Var)).invokeSuspend(pu4.a);
    }

    /* JADX WARN: Code duplicated, block: B:126:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:48:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:51:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:57:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:59:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:61:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:65:0x0116 A[LOOP:0: B:63:0x0110->B:65:0x0116, LOOP_END] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v28, types: [java.lang.Iterable, java.lang.Object] */
    @Override // defpackage.nr
    public final Object invokeSuspend(Object obj) {
        Object objA;
        MovieInfo movieInfo;
        Map map;
        Object objM;
        hd3 hd3Var;
        String str;
        String str2;
        ArrayList arrayList;
        Integer numK;
        Object objB0;
        int i = this.R;
        String str3 = this.V;
        String str4 = this.U;
        StreamSource streamSource = null;
        Object obj2 = "call to 'resume' before 'invoke' with coroutine";
        switch (i) {
            case 0:
                tk0 tk0Var = tk0.R;
                int i2 = this.S;
                if (i2 != 0) {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    o56.d(obj);
                    return obj;
                }
                o56.d(obj);
                MovieInfo movieInfo2 = (MovieInfo) this.T;
                this.S = 1;
                b41 b41VarD = c41.d();
                o12 o12VarT = b41VarD != null ? b41VarD.t() : null;
                Object objB = o12VarT != null ? o12VarT.b(movieInfo2, str4, str3, this) : null;
                return objB == tk0Var ? tk0Var : objB;
            case 1:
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
                MovieInfo movieInfo3 = (MovieInfo) this.T;
                this.S = 1;
                b41 b41VarD2 = c41.d();
                zx4 zx4VarE = b41VarD2 != null ? b41VarD2.e() : null;
                Object objB2 = zx4VarE != null ? zx4VarE.b(movieInfo3, str4, str3, this) : null;
                return objB2 == tk0Var2 ? tk0Var2 : objB2;
            case 2:
                tk0 tk0Var3 = tk0.R;
                int i4 = this.S;
                if (i4 != 0) {
                    if (i4 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    o56.d(obj);
                    return obj;
                }
                o56.d(obj);
                MovieInfo movieInfo4 = (MovieInfo) this.T;
                this.S = 1;
                b41 b41VarD3 = c41.d();
                o12 o12VarI = b41VarD3 != null ? b41VarD3.i() : null;
                Object objB3 = o12VarI != null ? o12VarI.b(movieInfo4, str4, str3, this) : null;
                return objB3 == tk0Var3 ? tk0Var3 : objB3;
            case 3:
                tk0 tk0Var4 = tk0.R;
                int i5 = this.S;
                try {
                    if (i5 != 0) {
                        if (i5 == 1) {
                            Object obj3 = (MovieInfo) this.T;
                            o56.d(obj);
                            objB0 = obj;
                            obj2 = obj3;
                        } else {
                            if (i5 != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            o56.d(obj);
                            objM = obj;
                        }
                        hd3Var = (hd3) objM;
                        if (hd3Var != null) {
                            str = hd3Var.a;
                            if (k24.m(c24.j0(str, '?'), ".mp4", true)) {
                                str2 = "Mp4";
                            } else {
                                str2 = "Hls";
                            }
                            String str5 = str2;
                            Map map2 = hd3Var.b;
                            ?? r0 = hd3Var.c;
                            arrayList = new ArrayList(kc0.B(r0, 10));
                            for (qw2 qw2Var : r0) {
                                String str6 = (String) qw2Var.R;
                                arrayList.add(new Subtitle((String) qw2Var.S, str6, str6));
                            }
                            streamSource = new StreamSource(this.V, str, null, str5, map2, arrayList, 0, 68, null);
                        }
                        return streamSource;
                    }
                    o56.d(obj);
                    MovieInfo movieInfo5 = (MovieInfo) this.T;
                    z81 z81Var = z81.a;
                    String tmdbId = movieInfo5.getTmdbId();
                    if (tmdbId == null || (numK = j24.k(tmdbId)) == null) {
                        objA = null;
                        movieInfo = movieInfo5;
                    } else {
                        int iIntValue = numK.intValue();
                        me4 me4Var = me4.a;
                        String str7 = xv1.a(movieInfo5.getType(), "tv") ? "tv" : "movie";
                        this.T = movieInfo5;
                        this.S = 1;
                        objB0 = me4Var.b0(iIntValue, this, str7);
                        obj2 = movieInfo5;
                        if (objB0 == tk0Var4) {
                            return tk0Var4;
                        }
                    }
                    if (objA instanceof dm3) {
                        objA = null;
                    }
                    map = (Map) objA;
                    if (map == null) {
                        map = k21.R;
                    }
                    Map map3 = map;
                    zd3 zd3Var = zd3.a;
                    String title = movieInfo.getTitle();
                    String year = movieInfo.getYear();
                    boolean zA = xv1.a(movieInfo.getType(), "tv");
                    Integer season = movieInfo.getSeason();
                    Integer episode = movieInfo.getEpisode();
                    Integer runtimeMinutes = movieInfo.getRuntimeMinutes();
                    this.T = null;
                    this.S = 2;
                    objM = zd3.m(this.U, title, year, zA, season, episode, map3, runtimeMinutes, this);
                    if (objM == tk0Var4) {
                        return tk0Var4;
                    }
                    hd3Var = (hd3) objM;
                    if (hd3Var != null) {
                        str = hd3Var.a;
                        if (k24.m(c24.j0(str, '?'), ".mp4", true)) {
                            str2 = "Mp4";
                        } else {
                            str2 = "Hls";
                        }
                        String str8 = str2;
                        Map map4 = hd3Var.b;
                        ?? r1 = hd3Var.c;
                        arrayList = new ArrayList(kc0.B(r1, 10));
                        while (r0.hasNext()) {
                            String str9 = (String) qw2Var.R;
                            arrayList.add(new Subtitle((String) qw2Var.S, str9, str9));
                        }
                        streamSource = new StreamSource(this.V, str, null, str8, map4, arrayList, 0, 68, null);
                    }
                    return streamSource;
                    objA = (Map) objB0;
                    movieInfo = obj2;
                    break;
                } catch (Throwable th) {
                    objA = o56.a(th);
                    movieInfo = obj2;
                }
                if (objA instanceof dm3) {
                    objA = null;
                }
                map = (Map) objA;
                if (map == null) {
                    map = k21.R;
                }
                Map map5 = map;
                zd3 zd3Var2 = zd3.a;
                String title2 = movieInfo.getTitle();
                String year2 = movieInfo.getYear();
                boolean zA2 = xv1.a(movieInfo.getType(), "tv");
                Integer season2 = movieInfo.getSeason();
                Integer episode2 = movieInfo.getEpisode();
                Integer runtimeMinutes2 = movieInfo.getRuntimeMinutes();
                this.T = null;
                this.S = 2;
                objM = zd3.m(this.U, title2, year2, zA2, season2, episode2, map5, runtimeMinutes2, this);
                if (objM == tk0Var4) {
                    return tk0Var4;
                }
                hd3Var = (hd3) objM;
                if (hd3Var != null) {
                    str = hd3Var.a;
                    if (k24.m(c24.j0(str, '?'), ".mp4", true)) {
                        str2 = "Mp4";
                    } else {
                        str2 = "Hls";
                    }
                    String str10 = str2;
                    Map map6 = hd3Var.b;
                    ?? r2 = hd3Var.c;
                    arrayList = new ArrayList(kc0.B(r2, 10));
                    while (r0.hasNext()) {
                        String str11 = (String) qw2Var.R;
                        arrayList.add(new Subtitle((String) qw2Var.S, str11, str11));
                    }
                    streamSource = new StreamSource(this.V, str, null, str10, map6, arrayList, 0, 68, null);
                }
                return streamSource;
            default:
                tk0 tk0Var5 = tk0.R;
                int i6 = this.S;
                if (i6 != 0) {
                    if (i6 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    o56.d(obj);
                    return obj;
                }
                o56.d(obj);
                MovieInfo movieInfo6 = (MovieInfo) this.T;
                Set set = q21.a;
                this.S = 1;
                p21 p21VarA = q21.a();
                Object objH = p21VarA != null ? p21VarA.h(movieInfo6, str4, str3, this) : null;
                return objH == tk0Var5 ? tk0Var5 : objH;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l81(String str, String str2, qj0 qj0Var) {
        super(2, qj0Var);
        this.R = 3;
        zd3 zd3Var = zd3.a;
        this.U = str;
        this.V = str2;
    }
}
