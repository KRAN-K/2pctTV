package com.streamflixreborn.streamflix.extractors;

import com.google.mlkit.nl.translate.TranslateLanguage;
import com.streamflixreborn.streamflix.models.Video;
import com.streamflixreborn.streamflix.utils.TMDb3;
import defpackage.c24;
import defpackage.cd2;
import defpackage.ck3;
import defpackage.gk3;
import defpackage.ic0;
import defpackage.im0;
import defpackage.j21;
import defpackage.jc0;
import defpackage.ke0;
import defpackage.ok5;
import defpackage.qj0;
import defpackage.rw1;
import defpackage.sc0;
import defpackage.t00;
import defpackage.tj2;
import defpackage.tp0;
import defpackage.tw1;
import defpackage.ut2;
import defpackage.v66;
import defpackage.wl3;
import defpackage.xv1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class VideasyExtractor extends Extractor {
    private final String name = "Videasy";
    private final String mainUrl = "https://api.speedracelight.com";
    private final List<ServerConfig> englishServers = jc0.v(new ServerConfig("Yoru", "cdn", false, 4, null), new ServerConfig("Cypher", "downloader2", false, 4, null), new ServerConfig("Breach", "m4uhd", false, 4, null), new ServerConfig("Neon", "vsrc", false, 4, null), new ServerConfig("Vyse", "hdmovie", false, 4, null));

    /* JADX WARN: Code duplicated, block: B:44:0x014f  */
    @Override // com.streamflixreborn.streamflix.extractors.Extractor
    public Object extract(String str, qj0<? super Video> qj0Var) throws Exception {
        String str2;
        Object next;
        String str3;
        ut2 ut2Var = new ut2();
        ck3 ck3Var = new ck3();
        ck3Var.h(str);
        ck3Var.d("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/137.0.0.0 Safari/537.36");
        wl3 wl3Var = ut2Var.b(ck3Var.b()).g().X;
        if (wl3Var == null) {
            throw new Exception("Failed to get encrypted data");
        }
        String strQ = wl3Var.q();
        String str4 = (String) ic0.W(1, c24.a0(str, new String[]{"tmdbId="}, 0, 6));
        if (str4 == null || (str2 = (String) ic0.W(0, c24.a0(str4, new String[]{"&"}, 0, 6))) == null) {
            str2 = "";
        }
        tw1 tw1Var = new tw1();
        tw1Var.y(strQ, "text");
        tw1Var.y(str2, TranslateLanguage.INDONESIAN);
        String string = tw1Var.toString();
        xv1.e(string, "toString(...)");
        Pattern pattern = tj2.d;
        gk3 gk3VarN = im0.n(string, ok5.a("application/json"));
        ck3 ck3Var2 = new ck3();
        ck3Var2.h("https://enc-dec.app/api/dec-videasy");
        ck3Var2.f("POST", gk3VarN);
        wl3 wl3Var2 = ut2Var.b(ck3Var2.b()).g().X;
        tw1 tw1Var2 = new tw1(new tw1(wl3Var2 != null ? wl3Var2.q() : "{}").w("result", ""));
        rw1 rw1VarS = tw1Var2.s("sources");
        ArrayList arrayList = new ArrayList();
        rw1 rw1VarS2 = tw1Var2.s("subtitles");
        if (rw1VarS2 != null) {
            int size = rw1VarS2.R.size();
            for (int i = 0; i < size; i++) {
                tw1 tw1VarF = rw1VarS2.f(i);
                String strW = tw1VarF.w("lang", "Unknown");
                String strW2 = tw1VarF.w("url", "");
                xv1.c(strW2);
                if (strW2.length() > 0) {
                    xv1.c(strW);
                    arrayList.add(new Video.Subtitle(strW, strW2, false, false, 12, null));
                }
            }
        }
        if (rw1VarS == null || rw1VarS.R.size() <= 0) {
            throw new Exception("No video source found");
        }
        tw1 tw1VarF2 = rw1VarS.f(0);
        Iterator<T> it = this.englishServers.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!c24.w(str, ((ServerConfig) next).getEndpoint(), false));
        ServerConfig serverConfig = (ServerConfig) next;
        if (xv1.a(serverConfig != null ? serverConfig.getName() : null, "Reyna")) {
            str3 = "video/mp4";
        } else if (xv1.a(serverConfig != null ? serverConfig.getName() : null, "Cypher")) {
            str3 = "video/mp4";
        } else {
            str3 = "application/x-mpegURL";
        }
        String str5 = str3;
        String strW3 = tw1VarF2.w("url", "");
        Map mapV = t00.v("Referer", "https://player.videasy.net/");
        xv1.c(strW3);
        return new Video(strW3, arrayList, mapV, str5, false, false, false, 112, null);
    }

    @Override // com.streamflixreborn.streamflix.extractors.Extractor
    public String getMainUrl() {
        return this.mainUrl;
    }

    @Override // com.streamflixreborn.streamflix.extractors.Extractor
    public String getName() {
        return this.name;
    }

    public final Video.Server server(Video.Type type, String str) {
        xv1.f(type, "videoType");
        xv1.f(str, TMDb3.Params.Key.LANGUAGE);
        return (Video.Server) ic0.V(servers(type, str));
    }

    public final List<Video.Server> servers(Video.Type type, String str) {
        String str2;
        String string;
        String str3;
        String str4;
        ServerConfig serverConfig;
        String str5;
        String string2;
        Video.Server server;
        Video.Type type2 = type;
        xv1.f(type2, "videoType");
        xv1.f(str, TMDb3.Params.Key.LANGUAGE);
        String str6 = "&mediaType=movie&year=";
        String str7 = "-";
        String str8 = "";
        if (!str.equals(TranslateLanguage.ENGLISH)) {
            if (!str.equals(TranslateLanguage.GERMAN) || !str.equals(TranslateLanguage.GERMAN)) {
                return j21.R;
            }
            if (type instanceof Video.Type.Movie) {
                Video.Type.Movie movie = (Video.Type.Movie) type;
                String str9 = (String) ic0.V(c24.a0(movie.getReleaseDate(), new String[]{"-"}, 0, 6));
                if (str9 == null) {
                    str9 = "";
                }
                String mainUrl = getMainUrl();
                String title = movie.getTitle();
                String id = movie.getId();
                String imdbId = movie.getImdbId();
                String str10 = imdbId == null ? "" : imdbId;
                StringBuilder sbU = cd2.u(mainUrl, "/meine/sources-with-title?title=", title, "&mediaType=movie&year=", str9);
                sc0.u(sbU, "&tmdbId=", id, "&imdbId=", str10);
                sbU.append("&language=german");
                string = sbU.toString();
            } else {
                if (!(type instanceof Video.Type.Episode)) {
                    throw new ke0();
                }
                Video.Type.Episode episode = (Video.Type.Episode) type;
                String releaseDate = episode.getTvShow().getReleaseDate();
                if (releaseDate == null || (str2 = (String) ic0.V(c24.a0(releaseDate, new String[]{"-"}, 0, 6))) == null) {
                    str2 = "";
                }
                String mainUrl2 = getMainUrl();
                String title2 = episode.getTvShow().getTitle();
                String id2 = episode.getTvShow().getId();
                String imdbId2 = episode.getTvShow().getImdbId();
                if (imdbId2 == null) {
                    imdbId2 = "";
                }
                int number = episode.getNumber();
                int number2 = episode.getSeason().getNumber();
                StringBuilder sbU2 = cd2.u(mainUrl2, "/meine/sources-with-title?title=", title2, "&mediaType=tv&year=", str2);
                sc0.u(sbU2, "&tmdbId=", id2, "&imdbId=", imdbId2);
                sbU2.append("&episodeId=");
                sbU2.append(number);
                sbU2.append("&seasonId=");
                sbU2.append(number2);
                sbU2.append("&language=german");
                string = sbU2.toString();
            }
            return v66.p(new Video.Server("Killjoy (Videasy)", "Killjoy (Videasy)", string));
        }
        List<ServerConfig> list = this.englishServers;
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ServerConfig serverConfig2 = (ServerConfig) it.next();
            if (!serverConfig2.getMovieOnly() || (type2 instanceof Video.Type.Movie)) {
                if (type2 instanceof Video.Type.Movie) {
                    Video.Type.Movie movie2 = (Video.Type.Movie) type2;
                    str3 = str7;
                    str4 = str8;
                    String str11 = (String) ic0.V(c24.a0(movie2.getReleaseDate(), new String[]{str7}, 0, 6));
                    if (str11 == null) {
                        str11 = str4;
                    }
                    String mainUrl3 = getMainUrl();
                    String endpoint = serverConfig2.getEndpoint();
                    String title3 = movie2.getTitle();
                    serverConfig = serverConfig2;
                    String id3 = movie2.getId();
                    String imdbId3 = movie2.getImdbId();
                    if (imdbId3 == null) {
                        imdbId3 = str4;
                    }
                    StringBuilder sbU3 = cd2.u(mainUrl3, "/", endpoint, "/sources-with-title?title=", title3);
                    sc0.u(sbU3, str6, str11, "&tmdbId=", id3);
                    string2 = sc0.i(sbU3, "&imdbId=", imdbId3);
                } else {
                    str3 = str7;
                    str4 = str8;
                    serverConfig = serverConfig2;
                    if (!(type2 instanceof Video.Type.Episode)) {
                        throw new ke0();
                    }
                    Video.Type.Episode episode2 = (Video.Type.Episode) type2;
                    String releaseDate2 = episode2.getTvShow().getReleaseDate();
                    if (releaseDate2 == null || (str5 = (String) ic0.V(c24.a0(releaseDate2, new String[]{str3}, 0, 6))) == null) {
                        str5 = str4;
                    }
                    String mainUrl4 = getMainUrl();
                    String endpoint2 = serverConfig.getEndpoint();
                    String title4 = episode2.getTvShow().getTitle();
                    String id4 = episode2.getTvShow().getId();
                    String imdbId4 = episode2.getTvShow().getImdbId();
                    String str12 = imdbId4 == null ? str4 : imdbId4;
                    int number3 = episode2.getNumber();
                    int number4 = episode2.getSeason().getNumber();
                    StringBuilder sbU4 = cd2.u(mainUrl4, "/", endpoint2, "/sources-with-title?title=", title4);
                    sc0.u(sbU4, "&mediaType=tv&year=", str5, "&tmdbId=", id4);
                    sbU4.append("&imdbId=");
                    sbU4.append(str12);
                    sbU4.append("&episodeId=");
                    sbU4.append(number3);
                    sbU4.append("&seasonId=");
                    sbU4.append(number4);
                    string2 = sbU4.toString();
                }
                server = new Video.Server(t00.p(serverConfig.getName(), " (Videasy)"), t00.p(serverConfig.getName(), " (Videasy)"), string2);
            } else {
                server = null;
                it = it;
                str6 = str6;
                str3 = str7;
                str4 = str8;
            }
            if (server != null) {
                arrayList.add(server);
            }
            type2 = type;
            it = it;
            str7 = str3;
            str8 = str4;
            str6 = str6;
        }
        return arrayList;
    }

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class ServerConfig {
        private final String endpoint;
        private final boolean movieOnly;
        private final String name;

        public ServerConfig(String str, String str2, boolean z) {
            xv1.f(str, "name");
            xv1.f(str2, "endpoint");
            this.name = str;
            this.endpoint = str2;
            this.movieOnly = z;
        }

        public static /* synthetic */ ServerConfig copy$default(ServerConfig serverConfig, String str, String str2, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                str = serverConfig.name;
            }
            if ((i & 2) != 0) {
                str2 = serverConfig.endpoint;
            }
            if ((i & 4) != 0) {
                z = serverConfig.movieOnly;
            }
            return serverConfig.copy(str, str2, z);
        }

        public final String component1() {
            return this.name;
        }

        public final String component2() {
            return this.endpoint;
        }

        public final boolean component3() {
            return this.movieOnly;
        }

        public final ServerConfig copy(String str, String str2, boolean z) {
            xv1.f(str, "name");
            xv1.f(str2, "endpoint");
            return new ServerConfig(str, str2, z);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ServerConfig)) {
                return false;
            }
            ServerConfig serverConfig = (ServerConfig) obj;
            return xv1.a(this.name, serverConfig.name) && xv1.a(this.endpoint, serverConfig.endpoint) && this.movieOnly == serverConfig.movieOnly;
        }

        public final String getEndpoint() {
            return this.endpoint;
        }

        public final boolean getMovieOnly() {
            return this.movieOnly;
        }

        public final String getName() {
            return this.name;
        }

        public int hashCode() {
            return Boolean.hashCode(this.movieOnly) + sc0.c(this.name.hashCode() * 31, 31, this.endpoint);
        }

        public String toString() {
            String str = this.name;
            String str2 = this.endpoint;
            return t00.q(")", t00.t("ServerConfig(name=", str, ", endpoint=", str2, ", movieOnly="), this.movieOnly);
        }

        public /* synthetic */ ServerConfig(String str, String str2, boolean z, int i, tp0 tp0Var) {
            this(str, str2, (i & 4) != 0 ? false : z);
        }
    }
}
