package defpackage;

import android.content.Context;
import com.streamflixreborn.streamflix.providers.Provider;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.regex.Pattern;
import org.clipbox.player.scraper.MovieInfo;
import org.clipbox.player.scraper.StreamSource;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public abstract class r04 {
    public static final LinkedHashSet a;

    static {
        Set setI = cu3.i("ZokoAnime", "AniLight", "YumeZone", "Miruro");
        Set setKeySet = kb.a.keySet();
        xv1.e(setKeySet, "<get-keys>(...)");
        a = cu3.g(setI, setKeySet);
    }

    /* JADX WARN: Code duplicated, block: B:143:0x0532  */
    /* JADX WARN: Code duplicated, block: B:192:0x0656  */
    /* JADX WARN: Code duplicated, block: B:268:0x0845  */
    /* JADX WARN: Code duplicated, block: B:271:0x0862  */
    /* JADX WARN: Code duplicated, block: B:346:0x0a07 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:348:0x08be A[SYNTHETIC] */
    public static ArrayList a(Context context, MovieInfo movieInfo) {
        String strB;
        String strG;
        String strB2;
        String strG2;
        String str;
        String strB3;
        String strB4;
        String strG3;
        String strB5;
        String strG4;
        StreamSource streamSource;
        Iterable iterableF;
        boolean z;
        String lowerCase;
        String string;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        List<String> listW0;
        boolean zB;
        String imdbId = movieInfo.getImdbId();
        if (imdbId == null && (imdbId = movieInfo.getTmdbId()) == null) {
            iterableF = j21.R;
        } else {
            String tmdbId = movieInfo.getTmdbId();
            String str2 = tmdbId == null ? imdbId : tmdbId;
            String imdbId2 = movieInfo.getImdbId();
            String str3 = (imdbId2 == null || imdbId2.equals(str2)) ? null : imdbId2;
            boolean z6 = (!xv1.a(movieInfo.getType(), "tv") || movieInfo.getSeason() == null || movieInfo.getEpisode() == null) ? false : true;
            ArrayList arrayList = new ArrayList();
            if (movieInfo.isAnime()) {
                Map mapE = q82.e(new qw2("ZokoAnime", "zokoweb"), new qw2("AniLight", "mega"), new qw2("YumeZone", "salt"));
                b41 b41VarD = c41.d();
                ql2 ql2VarA = b41VarD != null ? b41VarD.a() : null;
                LinkedHashMap linkedHashMapH = q82.h(mapE, ql2VarA != null ? ql2VarA.available() : false ? t00.v("Miruro", "miruro") : k21.R);
                LinkedHashMap linkedHashMap = kb.a;
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                for (Map.Entry entry : linkedHashMap.entrySet()) {
                    String str4 = (String) entry.getKey();
                    LinkedHashMap linkedHashMap3 = kb.a;
                    xv1.f(str4, "name");
                    b41 b41VarD2 = c41.d();
                    lb lbVarK = b41VarD2 != null ? b41VarD2.k() : null;
                    if (lbVarK != null ? lbVarK.a(str4) : false) {
                        linkedHashMap2.put(entry.getKey(), entry.getValue());
                    }
                }
                LinkedHashMap linkedHashMap4 = new LinkedHashMap(q82.c(linkedHashMap2.size()));
                for (Map.Entry entry2 : linkedHashMap2.entrySet()) {
                    linkedHashMap4.put(entry2.getKey(), (String) ((qw2) entry2.getValue()).R);
                }
                LinkedHashMap linkedHashMapH2 = q82.h(linkedHashMapH, linkedHashMap4);
                List list = mj3.d(context).E;
                if (list.isEmpty()) {
                    listW0 = ic0.w0(linkedHashMapH2.keySet());
                } else {
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj : list) {
                        if (linkedHashMapH2.keySet().contains((String) obj)) {
                            arrayList2.add(obj);
                        }
                    }
                    listW0 = arrayList2;
                }
                for (String str5 : listW0) {
                    String str6 = (String) linkedHashMapH2.get(str5);
                    if (str6 != null) {
                        arrayList.add(new StreamSource(str5, sc0.g("pending:anime:", str6, "|", str5), null, "Hls", null, null, 0, 116, null));
                    }
                }
            }
            if (z6) {
                String strA = ez3.a("cineby");
                String tmdbId2 = movieInfo.getTmdbId();
                String str7 = tmdbId2 == null ? imdbId : tmdbId2;
                Integer season = movieInfo.getSeason();
                Integer episode = movieInfo.getEpisode();
                StringBuilder sbT = t00.t("https://www.", strA, "/tv/", str7, "/");
                sbT.append(season);
                sbT.append("/");
                sbT.append(episode);
                sbT.append("?play=true");
                strB = sbT.toString();
            } else {
                String strA2 = ez3.a("cineby");
                String tmdbId3 = movieInfo.getTmdbId();
                if (tmdbId3 == null) {
                    tmdbId3 = imdbId;
                }
                strB = cd2.B("https://www.", strA2, "/movie/", tmdbId3, "?play=true");
            }
            arrayList.add(new StreamSource("Cineby", t00.z("pending:cineby:", strB), null, "Hls", null, null, 0, 116, null));
            if (z6) {
                String strA3 = ez3.a("cinejoy");
                String tmdbId4 = movieInfo.getTmdbId();
                if (tmdbId4 == null) {
                    tmdbId4 = imdbId;
                }
                Integer season2 = movieInfo.getSeason();
                Integer episode2 = movieInfo.getEpisode();
                StringBuilder sbT2 = t00.t("https://", strA3, "/watch/tv/", tmdbId4, "/");
                sbT2.append(season2);
                sbT2.append("/");
                sbT2.append(episode2);
                strG = sbT2.toString();
            } else {
                String strA4 = ez3.a("cinejoy");
                String tmdbId5 = movieInfo.getTmdbId();
                if (tmdbId5 == null) {
                    tmdbId5 = imdbId;
                }
                strG = sc0.g("https://", strA4, "/watch/movie/", tmdbId5);
            }
            StreamSource streamSource2 = new StreamSource("Cinejoy", t00.z("pending:cinejoy:", strG), null, "Hls", null, null, 0, 116, null);
            if (z6) {
                String strA5 = ez3.a("vidup");
                Integer season3 = movieInfo.getSeason();
                Integer episode3 = movieInfo.getEpisode();
                StringBuilder sbT3 = t00.t("https://", strA5, "/tv/", str2, "/");
                sbT3.append(season3);
                sbT3.append("/");
                sbT3.append(episode3);
                sbT3.append("?autoPlay=true");
                strB2 = sbT3.toString();
            } else {
                strB2 = cd2.B("https://", ez3.a("vidup"), "/movie/", str2, "?autoPlay=true");
            }
            arrayList.add(new StreamSource("VidUp", t00.z("pending:generic:VidUp|", strB2), null, "Hls", null, null, 0, 116, null));
            arrayList.add(new StreamSource("VixSrc", "pending:vixsrc:", null, "Hls", null, null, 0, 116, null));
            b(arrayList, str2, str3, "VidCore", "vidcore", new q04(z6, movieInfo, 0));
            b(arrayList, str2, str3, "Videasy", "videasy", new q04(z6, movieInfo, 1));
            if (z6) {
                String strA6 = ez3.a("vidrock");
                Integer season4 = movieInfo.getSeason();
                Integer episode4 = movieInfo.getEpisode();
                StringBuilder sbT4 = t00.t("https://", strA6, "/tv/", str2, "/");
                sbT4.append(season4);
                sbT4.append("/");
                sbT4.append(episode4);
                strG2 = sbT4.toString();
            } else {
                strG2 = sc0.g("https://", ez3.a("vidrock"), "/movie/", str2);
            }
            arrayList.add(new StreamSource("VidRock", t00.z("pending:generic:VidRock|", strG2), null, "Hls", null, null, 0, 116, null));
            if (z6) {
                String strA7 = ez3.a("vidfast");
                String tmdbId6 = movieInfo.getTmdbId();
                if (tmdbId6 == null) {
                    tmdbId6 = imdbId;
                }
                Integer season5 = movieInfo.getSeason();
                str = imdbId;
                Integer episode5 = movieInfo.getEpisode();
                StringBuilder sbT5 = t00.t("https://", strA7, "/tv/", tmdbId6, "/");
                sbT5.append(season5);
                sbT5.append("/");
                sbT5.append(episode5);
                sbT5.append("?autoPlay=true");
                strB3 = sbT5.toString();
            } else {
                str = imdbId;
                String strA8 = ez3.a("vidfast");
                String tmdbId7 = movieInfo.getTmdbId();
                if (tmdbId7 == null) {
                    tmdbId7 = str;
                }
                strB3 = cd2.B("https://", strA8, "/movie/", tmdbId7, "?autoPlay=true");
            }
            arrayList.add(new StreamSource("VidFast", t00.z("pending:generic:VidFast|", strB3), null, "Hls", null, null, 0, 116, null));
            b(arrayList, str2, str3, "VidLink", "vidlink", new q04(z6, movieInfo, 2));
            String lowerCase2 = movieInfo.getTitle().toLowerCase(Locale.ROOT);
            xv1.e(lowerCase2, "toLowerCase(...)");
            Pattern patternCompile = Pattern.compile("[^a-z0-9]+");
            xv1.e(patternCompile, "compile(...)");
            String strReplaceAll = patternCompile.matcher(lowerCase2).replaceAll("-");
            xv1.e(strReplaceAll, "replaceAll(...)");
            String strQ0 = c24.q0(strReplaceAll, '-');
            arrayList.add(new StreamSource("VidNest", t00.z("pending:vidnest:", c(str2, movieInfo, z6)), null, "Hls", null, null, 0, 116, null));
            if (!c24.J(strQ0)) {
                arrayList.add(new StreamSource("VidNest", t00.z("pending:vidnest:", c(str2 + "-" + strQ0, movieInfo, z6)), null, "Hls", null, null, 0, 116, null));
            }
            arrayList.add(streamSource2);
            String tmdbId8 = movieInfo.getTmdbId();
            if (tmdbId8 == null) {
                tmdbId8 = str;
            }
            if (z6) {
                String strA9 = ez3.a("vidlove");
                Integer season6 = movieInfo.getSeason();
                Integer episode6 = movieInfo.getEpisode();
                StringBuilder sbT6 = t00.t("https://", strA9, "/embed/tv/", tmdbId8, "/");
                sbT6.append(season6);
                sbT6.append("/");
                sbT6.append(episode6);
                sbT6.append("?autoplay=true&q=2160");
                strB4 = sbT6.toString();
            } else {
                strB4 = cd2.B("https://", ez3.a("vidlove"), "/embed/movie/", tmdbId8, "?autoplay=true&q=2160");
            }
            arrayList.add(new StreamSource("VidLove", t00.z("pending:generic:VidLove|", strB4), null, "Hls", null, null, 0, 116, null));
            if (z6) {
                String strA10 = ez3.a("vidrocknet");
                Integer season7 = movieInfo.getSeason();
                Integer episode7 = movieInfo.getEpisode();
                StringBuilder sbT7 = t00.t("https://", strA10, "/tv/", tmdbId8, "/");
                sbT7.append(season7);
                sbT7.append("/");
                sbT7.append(episode7);
                strG3 = sbT7.toString();
            } else {
                strG3 = sc0.g("https://", ez3.a("vidrocknet"), "/movie/", tmdbId8);
            }
            arrayList.add(new StreamSource("VidRockNet", t00.z("pending:generic:VidRockNet|", strG3), null, "Hls", null, null, 0, 116, null));
            if (z6) {
                String strA11 = ez3.a("cinesrc");
                Integer season8 = movieInfo.getSeason();
                Integer episode8 = movieInfo.getEpisode();
                StringBuilder sbT8 = t00.t("https://", strA11, "/embed/tv/", tmdbId8, "?s=");
                sbT8.append(season8);
                sbT8.append("&e=");
                sbT8.append(episode8);
                sbT8.append("&autoplay=true");
                strB5 = sbT8.toString();
            } else {
                strB5 = cd2.B("https://", ez3.a("cinesrc"), "/embed/movie/", tmdbId8, "?autoplay=true");
            }
            arrayList.add(new StreamSource("CineSrc", t00.z("pending:generic:CineSrc|", strB5), null, "Hls", null, null, 0, 116, null));
            boolean z7 = mj3.d(context).L;
            if (z7 && !z6) {
                String tmdbId9 = movieInfo.getTmdbId();
                if (tmdbId9 != null) {
                    int i = 0;
                    while (true) {
                        if (i >= tmdbId9.length()) {
                            z5 = true;
                            break;
                        }
                        if (!Character.isDigit(tmdbId9.charAt(i))) {
                            z5 = false;
                            break;
                        }
                        i++;
                    }
                    if (z5) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                } else {
                    z4 = false;
                }
                if (z4) {
                    arrayList.add(new StreamSource("MeowTV", "pending:meowtv:", null, "Hls", null, null, 0, 116, null));
                }
            }
            b41 b41VarD3 = c41.d();
            e82 e82VarL = b41VarD3 != null ? b41VarD3.l() : null;
            if (e82VarL != null ? e82VarL.a(movieInfo) : false) {
                arrayList.add(new StreamSource("Mapple", "pending:mapple:", null, "Hls", null, null, 0, 116, null));
            }
            b41 b41VarD4 = c41.d();
            uv3 uv3VarQ = b41VarD4 != null ? b41VarD4.q() : null;
            if (uv3VarQ != null ? uv3VarQ.a(movieInfo) : false) {
                arrayList.add(new StreamSource("Cno", "pending:cno:", null, "Hls", null, null, 0, 116, null));
            }
            b41 b41VarD5 = c41.d();
            v90 v90VarU = b41VarD5 != null ? b41VarD5.u() : null;
            if (v90VarU != null ? v90VarU.i(movieInfo) : false) {
                arrayList.add(new StreamSource("CineX", "pending:cinex:", null, "Hls", null, null, 0, 116, null));
            }
            if (z6) {
                String strA12 = ez3.a("vidzee");
                Integer season9 = movieInfo.getSeason();
                Integer episode9 = movieInfo.getEpisode();
                StringBuilder sbT9 = t00.t("https://", strA12, "/embed/tv/", tmdbId8, "/");
                sbT9.append(season9);
                sbT9.append("/");
                sbT9.append(episode9);
                strG4 = sbT9.toString();
            } else {
                strG4 = sc0.g("https://", ez3.a("vidzee"), "/embed/movie/", tmdbId8);
            }
            arrayList.add(new StreamSource("VidZee", t00.z("pending:generic:VidZee|", strG4), null, "Hls", null, null, 0, 116, null));
            if (z7) {
                String tmdbId10 = movieInfo.getTmdbId();
                if (tmdbId10 != null) {
                    int i2 = 0;
                    while (true) {
                        if (i2 >= tmdbId10.length()) {
                            z3 = true;
                            break;
                        }
                        if (!Character.isDigit(tmdbId10.charAt(i2))) {
                            z3 = false;
                            break;
                        }
                        i2++;
                    }
                    if (z3) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                } else {
                    z2 = false;
                }
                if (z2) {
                    arrayList.add(new StreamSource("Nexa", "pending:nexa:", null, "Hls", null, null, 0, 116, null));
                }
            }
            b41 b41VarD6 = c41.d();
            o12 o12VarT = b41VarD6 != null ? b41VarD6.t() : null;
            if (o12VarT != null ? o12VarT.a(movieInfo) : false) {
                arrayList.add(new StreamSource("Citadel", "pending:citadel:", null, "Hls", null, null, 0, 116, null));
            }
            b41 b41VarD7 = c41.d();
            o12 o12VarI = b41VarD7 != null ? b41VarD7.i() : null;
            if (o12VarI != null ? o12VarI.a(movieInfo) : false) {
                arrayList.add(new StreamSource("VidSrcBuzz", "pending:vidsrcbuzz:", null, "Hls", null, null, 0, 116, null));
            }
            b41 b41VarD8 = c41.d();
            o70 o70VarC = b41VarD8 != null ? b41VarD8.c() : null;
            if (o70VarC != null ? o70VarC.a(movieInfo) : false) {
                arrayList.add(new StreamSource("LookMovie", "pending:lookmovie:", null, "Hls", null, null, 0, 116, null));
            }
            b41 b41VarD9 = c41.d();
            uv3 uv3VarF = b41VarD9 != null ? b41VarD9.f() : null;
            if (uv3VarF != null ? uv3VarF.a(movieInfo) : false) {
                arrayList.add(new StreamSource("FsOnline", "pending:fsonline:", null, "Hls", null, null, 0, 116, null));
            }
            b41 b41VarD10 = c41.d();
            uv3 uv3VarJ = b41VarD10 != null ? b41VarD10.j() : null;
            if (uv3VarJ != null ? uv3VarJ.a(movieInfo) : false) {
                arrayList.add(new StreamSource("Archive", "pending:archive:", null, "Mp4", null, null, 0, 116, null));
            }
            b41 b41VarD11 = c41.d();
            jw2 jw2VarS = b41VarD11 != null ? b41VarD11.s() : null;
            if (jw2VarS != null ? jw2VarS.a(movieInfo) : false) {
                arrayList.add(new StreamSource("XPass", "pending:xpass:", null, "Hls", null, null, 0, 116, null));
            }
            zd3 zd3Var = zd3.a;
            ArrayList arrayListH = zd3.h();
            int size = arrayListH.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj2 = arrayListH.get(i3);
                i3++;
                Provider provider = (Provider) obj2;
                zd3 zd3Var2 = zd3.a;
                arrayList.add(new StreamSource(zd3.i(provider), t00.z("pending:sfx:", provider.getName()), null, "Hls", null, null, 0, 116, null));
            }
            for (String str8 : z02.d) {
                z02 z02Var = z02.a;
                arrayList.add(new StreamSource(z02.b(str8), "pending:lampac:".concat(str8), null, "Hls", null, null, 0, 116, null));
            }
            if (z7) {
                Set set = q21.a;
                if (movieInfo.isAnime()) {
                    z = false;
                } else {
                    Set set2 = q21.a;
                    String originalLanguage = movieInfo.getOriginalLanguage();
                    if (originalLanguage == null || (string = c24.p0(originalLanguage).toString()) == null) {
                        lowerCase = null;
                    } else {
                        lowerCase = string.toLowerCase(Locale.ROOT);
                        xv1.e(lowerCase, "toLowerCase(...)");
                    }
                    if (ic0.N(set2, lowerCase)) {
                        z = true;
                    } else {
                        z = false;
                    }
                }
                if (z) {
                    streamSource = new StreamSource("KissKH", "pending:kisskh:", null, "Hls", null, null, 0, 116, null);
                } else {
                    streamSource = null;
                }
            } else {
                streamSource = null;
            }
            List list2 = mj3.d(context).C;
            if (list2.isEmpty()) {
                iterableF = f(arrayList, streamSource);
            } else {
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                int size2 = arrayList.size();
                int i4 = 0;
                while (i4 < size2) {
                    Object obj3 = arrayList.get(i4);
                    i4++;
                    if (a.contains(((StreamSource) obj3).getProvider())) {
                        arrayList3.add(obj3);
                    } else {
                        arrayList4.add(obj3);
                    }
                }
                iterableF = f(ic0.i0(ic0.o0(new dx(list2, 15), arrayList4), arrayList3), streamSource);
            }
        }
        ArrayList arrayList5 = new ArrayList();
        for (Object obj4 : iterableF) {
            String url = ((StreamSource) obj4).getUrl();
            if (k24.u(url, "pending:anime:", false)) {
                String strE0 = c24.e0(url, '|', "");
                LinkedHashMap linkedHashMap5 = kb.a;
                if (kb.a.containsKey(strE0)) {
                    b41 b41VarD12 = c41.d();
                    lb lbVarK2 = b41VarD12 != null ? b41VarD12.k() : null;
                    zB = lbVarK2 != null ? lbVarK2.a(strE0) : false;
                } else {
                    zB = c24.w(url, ":zokoweb|", false) ? ez3.b("zokoanime") : ez3.b("yumezone");
                }
            } else if (k24.u(url, "pending:vixsrc:", false)) {
                zB = ez3.b("vixsrc");
            } else if (k24.u(url, "pending:kisskh:", false)) {
                zB = ez3.b("kisskh");
            } else if (k24.u(url, "pending:meowtv:", false)) {
                zB = ez3.b("meowtv");
            } else if (k24.u(url, "pending:nexa:", false)) {
                zB = ez3.b("nexa");
            } else if (k24.u(url, "pending:cno:", false)) {
                zB = ez3.b("cno");
            } else if (k24.u(url, "pending:cinex:", false)) {
                zB = ez3.b("cinex");
            } else if (k24.u(url, "pending:citadel:", false)) {
                zB = ez3.b("thugtv");
            } else if (k24.u(url, "pending:vidsrcbuzz:", false)) {
                zB = ez3.b("vidsrcbuzz");
            } else if (k24.u(url, "pending:lookmovie:", false)) {
                zB = ez3.b("lookmovie");
            } else if (k24.u(url, "pending:fsonline:", false)) {
                zB = ez3.b("fsonline");
            } else if (k24.u(url, "pending:archive:", false)) {
                zB = ez3.b("archive");
            } else if (k24.u(url, "pending:xpass:", false)) {
                zB = ez3.b("xpass");
            } else {
                int iH = c24.H(url, "://", 0, false, 6);
                if (iH < 0) {
                    zB = true;
                } else {
                    String strSubstring = url.substring(iH + 3);
                    xv1.e(strSubstring, "substring(...)");
                    zB = !c24.J(c24.j0(c24.j0(c24.S(strSubstring, "www."), '/'), '?'));
                }
                if (zB) {
                    arrayList5.add(obj4);
                }
            }
            if (zB) {
                arrayList5.add(obj4);
            }
        }
        return arrayList5;
    }

    public static final void b(ArrayList arrayList, String str, String str2, String str3, String str4, df1 df1Var) {
        arrayList.add(new StreamSource(str3, "pending:" + str4 + ":" + df1Var.invoke(str), null, "Hls", null, null, 0, 116, null));
        if (str2 != null) {
            arrayList.add(new StreamSource(str3, "pending:" + str4 + ":" + df1Var.invoke(str2), null, "Hls", null, null, 0, 116, null));
        }
    }

    public static final String c(String str, MovieInfo movieInfo, boolean z) {
        if (!z) {
            return sc0.g("https://", ez3.a("vidnest"), "/movie/", str);
        }
        String strA = ez3.a("vidnest");
        Integer season = movieInfo.getSeason();
        Integer episode = movieInfo.getEpisode();
        StringBuilder sbT = t00.t("https://", strA, "/tv/", str, "/");
        sbT.append(season);
        sbT.append("/");
        sbT.append(episode);
        return sbT.toString();
    }

    public static List d(zc zcVar) {
        return ic0.O(ic0.i0(e(zcVar, new MovieInfo("", null, "tv", null, "1399", 1, 1, null, null, false, 906, null)), e(zcVar, new MovieInfo("", null, "movie", null, "693134", null, null, null, null, false, 1002, null))));
    }

    public static final ArrayList e(zc zcVar, MovieInfo movieInfo) {
        ArrayList arrayListA = a(zcVar, movieInfo);
        ArrayList arrayList = new ArrayList(kc0.B(arrayListA, 10));
        int size = arrayListA.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayListA.get(i2);
            i2++;
            arrayList.add(((StreamSource) obj).getProvider());
        }
        ArrayList arrayList2 = new ArrayList();
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj2 = arrayList.get(i);
            i++;
            String str = (String) obj2;
            Pattern patternCompile = Pattern.compile("\\[[A-Z]{2}\\]");
            xv1.e(patternCompile, "compile(...)");
            xv1.f(str, "input");
            if (!patternCompile.matcher(str).find()) {
                arrayList2.add(obj2);
            }
        }
        return arrayList2;
    }

    public static List f(ArrayList arrayList, StreamSource streamSource) {
        if (streamSource == null) {
            return arrayList;
        }
        HashSet hashSet = new HashSet();
        int size = arrayList.size();
        Iterator it = arrayList.iterator();
        int i = 0;
        while (it.hasNext()) {
            int i2 = i + 1;
            StreamSource streamSource2 = (StreamSource) it.next();
            if (!a.contains(streamSource2.getProvider()) && hashSet.add(streamSource2.getProvider()) && hashSet.size() > 3) {
                size = i;
                break;
            }
            i = i2;
        }
        ArrayList arrayListY0 = ic0.y0(arrayList);
        arrayListY0.add(size, streamSource);
        return arrayListY0;
    }
}
