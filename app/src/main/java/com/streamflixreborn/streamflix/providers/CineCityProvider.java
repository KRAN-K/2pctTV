package com.streamflixreborn.streamflix.providers;

import android.util.Base64;
import android.util.Log;
import com.google.mlkit.nl.translate.TranslateLanguage;
import com.streamflixreborn.streamflix.adapters.AppAdapter;
import com.streamflixreborn.streamflix.models.Category;
import com.streamflixreborn.streamflix.models.Episode;
import com.streamflixreborn.streamflix.models.Genre;
import com.streamflixreborn.streamflix.models.Movie;
import com.streamflixreborn.streamflix.models.People;
import com.streamflixreborn.streamflix.models.Season;
import com.streamflixreborn.streamflix.models.TvShow;
import com.streamflixreborn.streamflix.models.Video;
import defpackage.ae3;
import defpackage.b56;
import defpackage.b92;
import defpackage.c24;
import defpackage.cd2;
import defpackage.ck3;
import defpackage.cq1;
import defpackage.d76;
import defpackage.ic0;
import defpackage.j21;
import defpackage.jc0;
import defpackage.k21;
import defpackage.k24;
import defpackage.kc0;
import defpackage.kg3;
import defpackage.pv1;
import defpackage.q82;
import defpackage.qj0;
import defpackage.qv1;
import defpackage.qw2;
import defpackage.sc0;
import defpackage.t00;
import defpackage.tp0;
import defpackage.tt2;
import defpackage.u80;
import defpackage.u95;
import defpackage.ul3;
import defpackage.ut2;
import defpackage.v66;
import defpackage.vk4;
import defpackage.wl3;
import defpackage.xv1;
import defpackage.yj0;
import defpackage.z82;
import defpackage.zj0;
import fi.iki.elonen.NanoHTTPD;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class CineCityProvider implements IptvProvider {
    private static final int CACHE_DURATION = 1800000;
    private static final String FALLBACK_VIDEO_URL = "https://raw.githubusercontent.com/NANDOFS/ModoPrueba/main/VIDEO/SIN-SE%C3%91AL.mp4";
    private static final String OBFUSCATED_PLAYLIST = "aHR0cHM6Ly9yYXcuZ2l0aHVidXNlcmNvbnRlbnQuY29tL0NJTkVDSVRZMjAyMy9jaW5lY2l0eS9jaW5lY2l0eS5uZXQvcHJpbmNpcGFsLm0zdQ==";
    private static final String TAG = "CineCityProvider";
    private static List<M3UChannel> cachedChannels;
    private static final ut2 client;
    private static long lastFetchTime;
    public static final CineCityProvider INSTANCE = new CineCityProvider();
    private static final String name = "MAGISTV";
    private static final String baseUrl = "https://raw.githubusercontent.com";
    private static final String logo = "https://i.ibb.co/39Ld2wbt/MAGISTV.png";
    private static final String language = TranslateLanguage.SPANISH;

    static {
        tt2 tt2VarA = ae3.a();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        tt2VarA.b(15L, timeUnit);
        tt2VarA.e(15L, timeUnit);
        tt2VarA.j = new zj0() { // from class: com.streamflixreborn.streamflix.providers.CineCityProvider$client$1
            private final Map<String, List<yj0>> cookieStore = new LinkedHashMap();

            @Override // defpackage.zj0
            public List<yj0> loadForRequest(cq1 cq1Var) {
                xv1.f(cq1Var, "url");
                List<yj0> list = this.cookieStore.get(cq1Var.d);
                return list == null ? j21.R : list;
            }

            @Override // defpackage.zj0
            public void saveFromResponse(cq1 cq1Var, List<yj0> list) {
                xv1.f(cq1Var, "url");
                xv1.f(list, "cookies");
                this.cookieStore.put(cq1Var.d, list);
            }
        };
        tt2VarA.c.add(new qv1() { // from class: com.streamflixreborn.streamflix.providers.CineCityProvider$special$$inlined$-addInterceptor$1
            @Override // defpackage.qv1
            public final ul3 intercept(pv1 pv1Var) {
                xv1.f(pv1Var, "chain");
                kg3 kg3Var = (kg3) pv1Var;
                ck3 ck3VarB = kg3Var.e.b();
                ck3VarB.d("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/118.0.0.0 Safari/537.36");
                return kg3Var.b(ck3VarB.b());
            }
        });
        client = new ut2(tt2VarA);
    }

    private CineCityProvider() {
    }

    private final String createId(M3UChannel m3UChannel) {
        String url = m3UChannel.getUrl();
        String name2 = m3UChannel.getName();
        String logo2 = m3UChannel.getLogo();
        if (logo2 == null) {
            logo2 = "";
        }
        String userAgent = m3UChannel.getUserAgent();
        if (userAgent == null) {
            userAgent = "";
        }
        String referrer = m3UChannel.getReferrer();
        byte[] bytes = u95.g(cd2.u(url, "|", name2, "|", logo2), "|", userAgent, "|", referrer != null ? referrer : "").getBytes(u80.a);
        xv1.e(bytes, "getBytes(...)");
        String strEncodeToString = Base64.encodeToString(bytes, 2);
        xv1.e(strEncodeToString, "encodeToString(...)");
        return strEncodeToString;
    }

    private final vk4 decodeId(String str) {
        if (xv1.a(str, "creador-info") || xv1.a(str, "apoyo-nando")) {
            return new vk4(str, "", "");
        }
        try {
            byte[] bArrDecode = Base64.decode(str, 0);
            xv1.e(bArrDecode, "decode(...)");
            List listA0 = c24.a0(new String(bArrDecode, u80.a), new String[]{"|"}, 0, 6);
            Object obj = listA0.get(0);
            Object obj2 = listA0.get(1);
            String str2 = (String) ic0.W(2, listA0);
            if (str2 == null) {
                str2 = "";
            }
            return new vk4(obj, obj2, str2);
        } catch (Exception unused) {
            return new vk4(str, "Canal Desconocido", "");
        }
    }

    private final List<M3UChannel> getAllChannels() {
        j21 j21Var = j21.R;
        long jCurrentTimeMillis = System.currentTimeMillis();
        List<M3UChannel> list = cachedChannels;
        if (list != null && jCurrentTimeMillis - lastFetchTime < 1800000) {
            return list;
        }
        try {
            byte[] bArrDecode = Base64.decode(OBFUSCATED_PLAYLIST, 0);
            xv1.e(bArrDecode, "decode(...)");
            String str = new String(bArrDecode, u80.a);
            ck3 ck3Var = new ck3();
            ck3Var.h(str);
            wl3 wl3Var = client.b(ck3Var.b()).g().X;
            if (wl3Var == null) {
                return j21Var;
            }
            List<M3UChannel> m3u = parseM3U(wl3Var.q());
            cachedChannels = m3u;
            lastFetchTime = jCurrentTimeMillis;
            return m3u;
        } catch (Exception e) {
            sc0.r("❌ Error obteniendo M3U de CineCity: ", e.getMessage(), TAG);
            List<M3UChannel> list2 = cachedChannels;
            return list2 == null ? j21Var : list2;
        }
    }

    private final TvShow getInfoItem(String str) {
        boolean zA = xv1.a(str, "creador-info");
        return new TvShow(str, zA ? "Reportar problemas" : "Apoya al Proveedor", zA ? "Si algún canal no funciona, por favor repórtalo en Telegram." : "Donación voluntaria para los servidores.", null, null, null, null, null, zA ? "https://i.ibb.co/dsknGBHT/Imagen-de-Whats-App-2025-09-06-a-las-19-00-50-e8e5bcaa.jpg" : "https://i.ibb.co/B5gKLkqS/nuevo-formato-2-K-202604112205.jpg", zA ? "https://i.ibb.co/dsknGBHT/Imagen-de-Whats-App-2025-09-06-a-las-19-00-50-e8e5bcaa.jpg" : "https://i.ibb.co/B5gKLkqS/nuevo-formato-2-K-202604112205.jpg", null, null, j21.R, null, null, null, null, false, 257272, null);
    }

    private final Map<String, String> getMetadataFromId(String str) {
        try {
            byte[] bArrDecode = Base64.decode(str, 0);
            xv1.e(bArrDecode, "decode(...)");
            List listA0 = c24.a0(new String(bArrDecode, u80.a), new String[]{"|"}, 0, 6);
            Object objW = ic0.W(3, listA0);
            String str2 = (String) objW;
            Object obj = null;
            if (str2 == null || str2.length() <= 0) {
                objW = null;
            }
            qw2 qw2Var = new qw2("ua", objW);
            Object objW2 = ic0.W(4, listA0);
            String str3 = (String) objW2;
            if (str3 != null && str3.length() > 0) {
                obj = objW2;
            }
            return q82.e(qw2Var, new qw2("referer", obj));
        } catch (Exception unused) {
            return k21.R;
        }
    }

    private final List<M3UChannel> parseM3U(String str) {
        String str2;
        String str3;
        ArrayList arrayList = new ArrayList();
        Iterator it = c24.N(str).iterator();
        while (true) {
            String string = "";
            String str4 = string;
            String str5 = str4;
            String string2 = null;
            String string3 = null;
            while (it.hasNext()) {
                String string4 = c24.p0((String) it.next()).toString();
                if (k24.u(string4, "#EXTINF", false)) {
                    string = c24.p0(c24.h0(string4, ",")).toString();
                    b92 b92VarA = b56.a(t00.x("tvg-logo=\"([^\"]+)\"", "compile(...)", string4, "matcher(...)"), 0, string4);
                    if (b92VarA == null || (str2 = (String) ((z82) b92VarA.a()).get(1)) == null) {
                        str2 = "";
                    }
                    b92 b92VarA2 = b56.a(t00.x("group-title=\"([^\"]+)\"", "compile(...)", string4, "matcher(...)"), 0, string4);
                    if (b92VarA2 == null || (str3 = (String) ((z82) b92VarA2.a()).get(1)) == null) {
                        str3 = "";
                    }
                    b92 b92VarA3 = b56.a(t00.x("http-user-agent=\"([^\"]+)\"", "compile(...)", string4, "matcher(...)"), 0, string4);
                    String str6 = b92VarA3 != null ? (String) ((z82) b92VarA3.a()).get(1) : null;
                    b92 b92VarA4 = b56.a(t00.x("http-referrer=\"([^\"]+)\"", "compile(...)", string4, "matcher(...)"), 0, string4);
                    str4 = str2;
                    str5 = str3;
                    string2 = str6;
                    string3 = b92VarA4 != null ? (String) ((z82) b92VarA4.a()).get(1) : null;
                } else if (k24.u(string4, "#EXTVLCOPT:", false)) {
                    if (c24.w(string4, "http-user-agent=", false)) {
                        string2 = c24.p0(c24.f0(string4, "http-user-agent=", string4)).toString();
                    }
                    if (c24.w(string4, "http-referrer=", false)) {
                        string3 = c24.p0(c24.f0(string4, "http-referrer=", string4)).toString();
                    }
                } else if (k24.u(string4, "http", false) && string.length() > 0) {
                    arrayList.add(new M3UChannel(string, string4, str4, str5, string2, string3));
                }
            }
            return arrayList;
        }
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public String getBaseUrl() {
        return baseUrl;
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getEpisodesBySeason(String str, qj0<? super List<Episode>> qj0Var) {
        return (xv1.a(str, "creador-info") || xv1.a(str, "apoyo-nando")) ? j21.R : v66.p(new Episode(str, 1, "Ver Ahora", null, null, null, null, null, 120, null));
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getGenre(String str, int i, qj0<? super Genre> qj0Var) {
        int i2;
        List<M3UChannel> allChannels = getAllChannels();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = allChannels.iterator();
        while (true) {
            i2 = 0;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            String group = ((M3UChannel) next).getGroup();
            if (group != null ? c24.w(group, str, true) : false) {
                arrayList.add(next);
            }
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            if (hashSet.add(((M3UChannel) obj).getName())) {
                arrayList2.add(obj);
            }
        }
        List<M3UChannel> listP0 = ic0.p0(ic0.P(arrayList2, (i - 1) * 40), 40);
        ArrayList arrayList3 = new ArrayList(kc0.B(listP0, 10));
        for (M3UChannel m3UChannel : listP0) {
            String strCreateId = INSTANCE.createId(m3UChannel);
            String name2 = m3UChannel.getName();
            String logo2 = m3UChannel.getLogo();
            if (logo2 == null) {
                logo2 = "";
            }
            arrayList3.add(new TvShow(strCreateId, name2, null, null, null, null, null, null, logo2, null, null, null, null, null, null, null, null, false, 261884, null));
        }
        return new Genre(str, str, arrayList3);
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getHome(qj0<? super List<Category>> qj0Var) {
        List<M3UChannel> allChannels = getAllChannels();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : allChannels) {
            M3UChannel m3UChannel = (M3UChannel) obj;
            if (m3UChannel.getGroup() != null && m3UChannel.getGroup().length() > 0) {
                arrayList2.add(obj);
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int size = arrayList2.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj2 = arrayList2.get(i2);
            i2++;
            String group = ((M3UChannel) obj2).getGroup();
            xv1.c(group);
            Object arrayList3 = linkedHashMap.get(group);
            if (arrayList3 == null) {
                arrayList3 = new ArrayList();
                linkedHashMap.put(group, arrayList3);
            }
            ((List) arrayList3).add(obj2);
        }
        ArrayList arrayList4 = new ArrayList(linkedHashMap.size());
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            String str = (String) entry.getKey();
            List list = (List) entry.getValue();
            HashSet hashSet = new HashSet();
            ArrayList arrayList5 = new ArrayList();
            for (Object obj3 : list) {
                if (hashSet.add(((M3UChannel) obj3).getName())) {
                    arrayList5.add(obj3);
                }
            }
            List<M3UChannel> listP0 = ic0.p0(arrayList5, 30);
            ArrayList arrayList6 = new ArrayList(kc0.B(listP0, 10));
            for (M3UChannel m3UChannel2 : listP0) {
                String strCreateId = INSTANCE.createId(m3UChannel2);
                String name2 = m3UChannel2.getName();
                String logo2 = m3UChannel2.getLogo();
                String str2 = logo2 == null ? "" : logo2;
                String logo3 = m3UChannel2.getLogo();
                arrayList6.add(new TvShow(strCreateId, name2, null, null, null, null, null, null, str2, logo3 == null ? "" : logo3, null, null, null, null, null, null, null, false, 261372, null));
            }
            arrayList4.add(new Category(str, arrayList6));
        }
        arrayList.addAll(ic0.o0(new Comparator() { // from class: com.streamflixreborn.streamflix.providers.CineCityProvider$getHome$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return d76.b(((Category) t).getName(), ((Category) t2).getName());
            }
        }, arrayList4));
        ArrayList arrayList7 = new ArrayList();
        for (Object obj4 : allChannels) {
            String group2 = ((M3UChannel) obj4).getGroup();
            if (group2 == null || group2.length() == 0) {
                arrayList7.add(obj4);
            }
        }
        if (!arrayList7.isEmpty()) {
            HashSet hashSet2 = new HashSet();
            ArrayList arrayList8 = new ArrayList();
            int size2 = arrayList7.size();
            while (i < size2) {
                Object obj5 = arrayList7.get(i);
                i++;
                if (hashSet2.add(((M3UChannel) obj5).getName())) {
                    arrayList8.add(obj5);
                }
            }
            List<M3UChannel> listP1 = ic0.p0(arrayList8, 30);
            ArrayList arrayList9 = new ArrayList(kc0.B(listP1, 10));
            for (M3UChannel m3UChannel3 : listP1) {
                String strCreateId2 = INSTANCE.createId(m3UChannel3);
                String name3 = m3UChannel3.getName();
                String logo4 = m3UChannel3.getLogo();
                String str3 = logo4 == null ? "" : logo4;
                String logo5 = m3UChannel3.getLogo();
                arrayList9.add(new TvShow(strCreateId2, name3, null, null, null, null, null, null, str3, logo5 == null ? "" : logo5, null, null, null, null, null, null, null, false, 261372, null));
            }
            arrayList.add(new Category("General / Sin Categoría", arrayList9));
        }
        arrayList.add(new Category("Soporte y Ayuda", jc0.v(getInfoItem("creador-info"), getInfoItem("apoyo-nando"))));
        return arrayList;
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public String getLanguage() {
        return language;
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public String getLogo() {
        return logo;
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getMovie(String str, qj0<? super Movie> qj0Var) {
        return new Movie(str, "Live", null, null, null, null, null, null, "", null, null, null, null, null, null, null, false, 130812, null);
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getMovies(int i, qj0<? super List<Movie>> qj0Var) {
        return j21.R;
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public String getName() {
        return name;
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getPeople(String str, int i, qj0<? super People> qj0Var) {
        return new People(str, "CineCity", getLogo(), "", "", "", "", null, 128, null);
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getServers(String str, Video.Type type, qj0<? super List<Video.Server>> qj0Var) {
        return (xv1.a(str, "creador-info") || xv1.a(str, "apoyo-nando")) ? j21.R : v66.p(new Video.Server(str, "CineCity Stream", null, 4, null));
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getTvShow(String str, qj0<? super TvShow> qj0Var) {
        if (xv1.a(str, "creador-info") || xv1.a(str, "apoyo-nando")) {
            return getInfoItem(str);
        }
        vk4 vk4VarDecodeId = decodeId(str);
        String str2 = (String) vk4VarDecodeId.S;
        String str3 = (String) vk4VarDecodeId.T;
        return new TvShow(str, str2, cd2.p("Transmisión: ", str2, "\nFuente: CineCity M3U."), null, null, null, null, null, str3, str3, null, null, v66.p(new Season(str, 1, "Reproducir", null, null, null, 56, null)), null, null, null, null, false, 257272, null);
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getTvShows(int i, qj0<? super List<TvShow>> qj0Var) {
        List<M3UChannel> allChannels = getAllChannels();
        int i2 = (i - 1) * 50;
        if (i2 >= allChannels.size()) {
            return j21.R;
        }
        List<M3UChannel> listP0 = ic0.p0(ic0.P(allChannels, i2), 50);
        ArrayList arrayList = new ArrayList(kc0.B(listP0, 10));
        for (M3UChannel m3UChannel : listP0) {
            String strCreateId = INSTANCE.createId(m3UChannel);
            String name2 = m3UChannel.getName();
            String logo2 = m3UChannel.getLogo();
            if (logo2 == null) {
                logo2 = "";
            }
            arrayList.add(new TvShow(strCreateId, name2, null, null, null, null, null, null, logo2, null, null, null, null, null, null, null, null, false, 261884, null));
        }
        return arrayList;
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getVideo(Video.Server server, qj0<? super Video> qj0Var) {
        j21 j21Var = j21.R;
        String str = (String) decodeId(server.getId()).R;
        Map<String, String> metadataFromId = getMetadataFromId(server.getId());
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String str2 = metadataFromId.get("ua");
        if (str2 != null) {
            linkedHashMap.put("User-Agent", str2);
        }
        String str3 = metadataFromId.get("referer");
        if (str3 != null) {
            linkedHashMap.put("Referer", str3);
        }
        try {
            ck3 ck3Var = new ck3();
            ck3Var.h(str);
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                ck3Var.a((String) entry.getKey(), (String) entry.getValue());
            }
            ul3 ul3VarG = client.b(ck3Var.b()).g();
            boolean zF = ul3VarG.f();
            if (zF) {
                String strD = ul3VarG.W.d("Content-Type");
                if (strD == null) {
                    strD = null;
                }
                if (strD == null) {
                    strD = "";
                }
                if (c24.w(strD, NanoHTTPD.MIME_HTML, true)) {
                    Log.e(TAG, "🔴 Falso Positivo: El servidor devolvió una página web (HTML), no un video.");
                } else if (c24.w(str, ".mpd", false) || c24.w(str, ".m3u8", false)) {
                    String strQ = ul3VarG.n(15360L).q();
                    if (c24.w(str, ".mpd", false)) {
                        if (!c24.w(strQ, "<MPD", true)) {
                            Log.e(TAG, "🔴 MPD Falso: No contiene etiqueta XML.");
                        } else if (c24.w(strQ, "ContentProtection", true) || c24.w(strQ, "cenc:pssh", true)) {
                            Log.e(TAG, "🔴 ALERTA DRM: MPD Encriptado detectado. ExoPlayer crashearía sin llaves. ¡Activando Salvavidas!");
                        }
                    } else if (c24.w(str, ".m3u8", false) && !c24.w(strQ, "#EXTM3U", true)) {
                        Log.e(TAG, "🔴 M3U8 Falso: No contiene la cabecera válida.");
                    }
                }
                zF = false;
            }
            ul3VarG.close();
            if (zF) {
                return new Video(str, j21Var, !linkedHashMap.isEmpty() ? linkedHashMap : null, null, false, false, false, 120, null);
            }
            Log.e(TAG, "🔴 Canal Muerto o Encriptado. ¡Activando Video Salvavidas!");
            return new Video(FALLBACK_VIDEO_URL, j21Var, null, null, false, false, false, 124, null);
        } catch (Exception e) {
            Log.e(TAG, "🔴 Timeout de Red o Error Grave. ¡Activando Video Salvavidas! Detalle: " + e.getMessage());
            return new Video(FALLBACK_VIDEO_URL, j21Var, null, null, false, false, false, 124, null);
        }
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object search(String str, int i, qj0<? super List<? extends AppAdapter.Item>> qj0Var) {
        String group;
        if (i > 1) {
            return j21.R;
        }
        List<M3UChannel> allChannels = getAllChannels();
        ArrayList arrayList = new ArrayList();
        for (Object obj : allChannels) {
            M3UChannel m3UChannel = (M3UChannel) obj;
            if (c24.w(m3UChannel.getName(), str, true) || ((group = m3UChannel.getGroup()) != null && c24.w(group, str, true))) {
                arrayList.add(obj);
            }
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj2 = arrayList.get(i2);
            i2++;
            if (hashSet.add(((M3UChannel) obj2).getName())) {
                arrayList2.add(obj2);
            }
        }
        List<M3UChannel> listP0 = ic0.p0(arrayList2, 80);
        ArrayList arrayList3 = new ArrayList(kc0.B(listP0, 10));
        for (M3UChannel m3UChannel2 : listP0) {
            String strCreateId = INSTANCE.createId(m3UChannel2);
            String name2 = m3UChannel2.getName();
            String logo2 = m3UChannel2.getLogo();
            if (logo2 == null) {
                logo2 = "";
            }
            arrayList3.add(new TvShow(strCreateId, name2, null, null, null, null, null, null, logo2, null, null, null, null, null, null, null, null, false, 261884, null));
        }
        return arrayList3;
    }

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class M3UChannel {
        private final String group;
        private final String logo;
        private final String name;
        private final String referrer;
        private final String url;
        private final String userAgent;

        public M3UChannel(String str, String str2, String str3, String str4, String str5, String str6) {
            xv1.f(str, "name");
            xv1.f(str2, "url");
            this.name = str;
            this.url = str2;
            this.logo = str3;
            this.group = str4;
            this.userAgent = str5;
            this.referrer = str6;
        }

        public static /* synthetic */ M3UChannel copy$default(M3UChannel m3UChannel, String str, String str2, String str3, String str4, String str5, String str6, int i, Object obj) {
            if ((i & 1) != 0) {
                str = m3UChannel.name;
            }
            if ((i & 2) != 0) {
                str2 = m3UChannel.url;
            }
            if ((i & 4) != 0) {
                str3 = m3UChannel.logo;
            }
            if ((i & 8) != 0) {
                str4 = m3UChannel.group;
            }
            if ((i & 16) != 0) {
                str5 = m3UChannel.userAgent;
            }
            if ((i & 32) != 0) {
                str6 = m3UChannel.referrer;
            }
            String str7 = str5;
            String str8 = str6;
            return m3UChannel.copy(str, str2, str3, str4, str7, str8);
        }

        public final String component1() {
            return this.name;
        }

        public final String component2() {
            return this.url;
        }

        public final String component3() {
            return this.logo;
        }

        public final String component4() {
            return this.group;
        }

        public final String component5() {
            return this.userAgent;
        }

        public final String component6() {
            return this.referrer;
        }

        public final M3UChannel copy(String str, String str2, String str3, String str4, String str5, String str6) {
            xv1.f(str, "name");
            xv1.f(str2, "url");
            return new M3UChannel(str, str2, str3, str4, str5, str6);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof M3UChannel)) {
                return false;
            }
            M3UChannel m3UChannel = (M3UChannel) obj;
            return xv1.a(this.name, m3UChannel.name) && xv1.a(this.url, m3UChannel.url) && xv1.a(this.logo, m3UChannel.logo) && xv1.a(this.group, m3UChannel.group) && xv1.a(this.userAgent, m3UChannel.userAgent) && xv1.a(this.referrer, m3UChannel.referrer);
        }

        public final String getGroup() {
            return this.group;
        }

        public final String getLogo() {
            return this.logo;
        }

        public final String getName() {
            return this.name;
        }

        public final String getReferrer() {
            return this.referrer;
        }

        public final String getUrl() {
            return this.url;
        }

        public final String getUserAgent() {
            return this.userAgent;
        }

        public int hashCode() {
            int iC = sc0.c(this.name.hashCode() * 31, 31, this.url);
            String str = this.logo;
            int iHashCode = (iC + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.group;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.userAgent;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.referrer;
            return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
        }

        public String toString() {
            String str = this.name;
            String str2 = this.url;
            String str3 = this.logo;
            String str4 = this.group;
            String str5 = this.userAgent;
            String str6 = this.referrer;
            StringBuilder sbT = t00.t("M3UChannel(name=", str, ", url=", str2, ", logo=");
            sc0.u(sbT, str3, ", group=", str4, ", userAgent=");
            return u95.g(sbT, str5, ", referrer=", str6, ")");
        }

        public /* synthetic */ M3UChannel(String str, String str2, String str3, String str4, String str5, String str6, int i, tp0 tp0Var) {
            this(str, str2, str3, str4, (i & 16) != 0 ? null : str5, (i & 32) != 0 ? null : str6);
        }
    }
}
