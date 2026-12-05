package com.streamflixreborn.streamflix.extractors;

import android.net.Uri;
import com.google.ads.interactivemedia.v3.impl.data.zzck;
import com.streamflixreborn.streamflix.models.Video;
import com.streamflixreborn.streamflix.utils.DnsResolver;
import com.streamflixreborn.streamflix.utils.TMDb3;
import defpackage.ae3;
import defpackage.c24;
import defpackage.ck3;
import defpackage.ic0;
import defpackage.jc0;
import defpackage.k24;
import defpackage.kc0;
import defpackage.ke0;
import defpackage.q82;
import defpackage.qj0;
import defpackage.qw2;
import defpackage.sc0;
import defpackage.t00;
import defpackage.tp0;
import defpackage.tt2;
import defpackage.ut2;
import defpackage.wl3;
import defpackage.xv1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class AfterDarkExtractor extends Extractor {
    public static final Companion Companion = new Companion(null);
    private static final List<qw2> PROVIDER_HASHES = jc0.v(new qw2("Premium", "aa86800c3ec95e610210f8378c316734ee92a09ee00f8c708c1a06c616651e8f"), new qw2("Raven (fdla)", "63e997074c73a7b57239e53ac7618f3e1ef81bda3f0ab47ee0ecc82bf0493904"), new qw2("Willow (zekd)", "ffe22be1dcd9d941bd4d09121338c70500fc067dcd94b1168079ba789e7c46c4"), new qw2("Alpha (lkua)", "d7ae23a39378ba1864d998d52c010e969f8344ebaebf97436d9c7bf3b592667d"), new qw2("Yuna (msfu)", "24758778992d2473ae2618adf856f8902a675718eef18169c854d07d1fcad298"), new qw2("Ive (iodv)", "70b726570a3111d2c6d51ae57139e4af4b69392ebbf32293c5d7f7ec53922cd5"), new qw2("Lumi (redu)", "e818c6028fbd6b8c58ce3cdb1d8be2972ffa0a486361fc07b7e9d2bd0c2d95f2"), new qw2("Beta (zele)", "e89c6cdf5d5296dd5f0e864a030efdfcaa1896773fb9f0d7e6926acaed7f4a86"), new qw2("Bunny (ofsa)", "dc4cc6245be6fec3d7ea391bfac09cb5d4090e5135629b0e6e81bacd3d10e8dc"), new qw2("Gamma (offi)", "c3ce337885c3aae80534c9fa298aae6a4b37fa0188c09238610beeacd553caf1"));
    public static final String USER_AGENT = "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/91.0.4472.124 Safari/537.36";
    private static final ut2 client;
    private final String defaultUrl;
    private String mainUrl;
    private final String name;
    private String newUrl;

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class Companion {
        public /* synthetic */ Companion(tp0 tp0Var) {
            this();
        }

        private Companion() {
        }
    }

    static {
        tt2 tt2VarA = ae3.a();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        tt2VarA.e(15L, timeUnit);
        tt2VarA.b(15L, timeUnit);
        client = t00.e(DnsResolver.INSTANCE, tt2VarA, tt2VarA);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AfterDarkExtractor() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    private final String buildPayload(String str, String str2, String str3, String str4, String str5, int i, int i2) {
        StringBuilder sbT = t00.t("{\"t\":{\"t\":10,\"i\":0,\"p\":{\"k\":[\"data\"],\"v\":[{\"t\":10,\"i\":1,\"p\":{\"k\":[\"title\",\"type\",\"tmdbId\",\"imdbId\",\"releaseYear\",\"season\",\"episode\"],\"v\":[{\"t\":1,\"s\":\"", str, "\"},{\"t\":1,\"s\":\"", str2, "\"},{\"t\":1,\"s\":\"");
        sc0.u(sbT, str3, "\"},{\"t\":1,\"s\":\"", str4, "\"},{\"t\":1,\"s\":\"");
        sbT.append(str5);
        sbT.append("\"},{\"t\":2,\"s\":");
        sbT.append(i);
        sbT.append("},{\"t\":2,\"s\":");
        return sc0.h(sbT, i2, "}]},\"o\":0}]},\"o\":0},\"f\":63,\"m\":[]}");
    }

    public static /* synthetic */ String buildPayload$default(AfterDarkExtractor afterDarkExtractor, String str, String str2, String str3, String str4, String str5, int i, int i2, int i3, Object obj) {
        if ((i3 & 32) != 0) {
            i = 1;
        }
        if ((i3 & 64) != 0) {
            i2 = 1;
        }
        return afterDarkExtractor.buildPayload(str, str2, str3, str4, str5, i, i2);
    }

    @Override // com.streamflixreborn.streamflix.extractors.Extractor
    public Object extract(String str, qj0<? super Video> qj0Var) throws Exception {
        throw new Exception("Direct extraction not supported. Use servers(videoType).");
    }

    public final String getDefaultUrl() {
        return this.defaultUrl;
    }

    @Override // com.streamflixreborn.streamflix.extractors.Extractor
    public String getMainUrl() {
        return this.mainUrl;
    }

    @Override // com.streamflixreborn.streamflix.extractors.Extractor
    public String getName() {
        return this.name;
    }

    public final String getNewUrl() {
        return this.newUrl;
    }

    public final Object servers(Video.Type type, qj0<? super List<Video.Server>> qj0Var) {
        String strBuildPayload;
        String str;
        Iterator<qw2> it;
        boolean z;
        String lowerCase;
        char c;
        ArrayList arrayList = new ArrayList();
        int i = 6;
        boolean z2 = false;
        if (type instanceof Video.Type.Movie) {
            Video.Type.Movie movie = (Video.Type.Movie) type;
            String title = movie.getTitle();
            String id = movie.getId();
            String imdbId = movie.getImdbId();
            String str2 = imdbId == null ? "0" : imdbId;
            String str3 = (String) ic0.V(c24.a0(movie.getReleaseDate(), new String[]{"-"}, 0, 6));
            strBuildPayload = buildPayload$default(this, title, "movie", id, str2, str3 == null ? "" : str3, 0, 0, 96, null);
        } else {
            if (!(type instanceof Video.Type.Episode)) {
                throw new ke0();
            }
            Video.Type.Episode episode = (Video.Type.Episode) type;
            String title2 = episode.getTvShow().getTitle();
            String id2 = episode.getTvShow().getId();
            String imdbId2 = episode.getTvShow().getImdbId();
            String str4 = imdbId2 == null ? "0" : imdbId2;
            String releaseDate = episode.getTvShow().getReleaseDate();
            strBuildPayload = buildPayload(title2, "tv", id2, str4, (releaseDate == null || (str = (String) ic0.V(c24.a0(releaseDate, new String[]{"-"}, 0, 6))) == null) ? "" : str, episode.getSeason().getNumber(), episode.getNumber());
        }
        String strEncode = Uri.encode(strBuildPayload);
        Iterator<qw2> it2 = PROVIDER_HASHES.iterator();
        while (it2.hasNext()) {
            qw2 next = it2.next();
            String str5 = (String) next.R;
            String str6 = (String) next.S;
            String str7 = getMainUrl() + "/_serverFn/" + str6 + "?payload=" + strEncode;
            try {
                ck3 ck3Var = new ck3();
                ck3Var.h(str7);
                ck3Var.d("User-Agent", USER_AGENT);
                ck3Var.d("Referer", getMainUrl() + "/");
                ck3Var.d("X-Requested-With", "XMLHttpRequest");
                ck3Var.d("x-tsr-serverfn", "true");
                wl3 wl3Var = client.b(ck3Var.b()).g().X;
                if (wl3Var != null) {
                    String strQ = wl3Var.q();
                    if (!c24.w(strQ, "\"error\":", z2) || !c24.w(strQ, "\"details\":", z2)) {
                        Matcher matcher = Pattern.compile("\"k\":\\[([^\\]]+)\\],\"v\":\\[([^\\]]+)\\]").matcher(strQ);
                        while (matcher.find()) {
                            String strGroup = matcher.group(1);
                            if (strGroup == null) {
                                strGroup = "";
                            }
                            String strGroup2 = matcher.group(2);
                            if (strGroup2 == null) {
                                strGroup2 = "";
                            }
                            List listA0 = c24.a0(strGroup, new String[]{","}, z2 ? 1 : 0, i);
                            try {
                                ArrayList arrayList2 = new ArrayList(kc0.B(listA0, 10));
                                Iterator it3 = listA0.iterator();
                                while (it3.hasNext()) {
                                    String string = c24.p0((String) it3.next()).toString();
                                    strEncode = strEncode;
                                    z2 = z2 ? 1 : 0;
                                    try {
                                        char[] cArr = new char[1];
                                        cArr[z2 ? 1 : 0] = '\"';
                                        arrayList2.add(c24.q0(string, cArr));
                                        z2 = z2 ? 1 : 0;
                                        strEncode = strEncode;
                                    } catch (Exception unused) {
                                        it = it2;
                                        z = z2;
                                        i = 6;
                                        z2 = z;
                                        strEncode = strEncode;
                                        it2 = it;
                                    }
                                }
                                strEncode = strEncode;
                                z2 = z2 ? 1 : 0;
                                ArrayList arrayList3 = new ArrayList();
                                Matcher matcher2 = Pattern.compile("\"s\":\"([^\"]*)\"").matcher(strGroup2);
                                while (matcher2.find()) {
                                    String strGroup3 = matcher2.group(1);
                                    if (strGroup3 == null) {
                                        strGroup3 = "";
                                    }
                                    arrayList3.add(strGroup3);
                                }
                                if (arrayList2.size() == arrayList3.size()) {
                                    Map mapK = q82.k(ic0.E0(arrayList3, arrayList2));
                                    String str8 = (String) mapK.get("service");
                                    if (str8 != null) {
                                        lowerCase = str8.toLowerCase(Locale.ROOT);
                                        xv1.e(lowerCase, "toLowerCase(...)");
                                    } else {
                                        lowerCase = "";
                                    }
                                    it = it2;
                                    try {
                                        Matcher matcher3 = matcher;
                                        Map mapE = q82.e(new qw2("voe", "https://proxy.afterdark.baby/boom-clap?url="), new qw2("vidmoly", "https://proxy.afterdark.baby/elizabeth-taylor?url="), new qw2("uqload", "https://proxy.afterdark.baby/alejandro?url="), new qw2("vidzy", "https://proxy.afterdark.baby/rolly?url="));
                                        String str9 = (String) mapK.get("url");
                                        if (str9 != null || (str9 = (String) mapK.get("embedUrl")) != null) {
                                            String str10 = (String) mapE.get(lowerCase);
                                            if (xv1.a(str5, "Premium")) {
                                                c = 1;
                                            } else {
                                                if (str10 != null) {
                                                    str9 = str10 + Uri.encode(str9);
                                                } else if (!lowerCase.equals(zzck.UNKNOWN_CONTENT_TYPE) && !c24.J(lowerCase)) {
                                                    c = z2 ? 1 : 0;
                                                }
                                                c = 1;
                                            }
                                            if (c != 0) {
                                                String str11 = (String) mapK.get("provider");
                                                if (str11 == null) {
                                                    try {
                                                        String[] strArr = {" "};
                                                        z2 = z2 ? 1 : 0;
                                                        i = 6;
                                                        try {
                                                            try {
                                                                str11 = (String) c24.a0(str5, strArr, z2 ? 1 : 0, 6).get(z2 ? 1 : 0);
                                                            } catch (Exception unused2) {
                                                                z = false;
                                                                z2 = z;
                                                                strEncode = strEncode;
                                                                it2 = it;
                                                            }
                                                        } catch (Exception unused3) {
                                                            z = z2;
                                                            z2 = z;
                                                            strEncode = strEncode;
                                                            it2 = it;
                                                        }
                                                    } catch (Exception unused4) {
                                                        i = 6;
                                                    }
                                                } else {
                                                    i = 6;
                                                }
                                                String str12 = (String) mapK.get("quality");
                                                if (str12 == null) {
                                                    str12 = "hd";
                                                }
                                                String str13 = (String) mapK.get(TMDb3.Params.Key.LANGUAGE);
                                                if (str13 == null) {
                                                    str13 = "vf";
                                                }
                                                z = false;
                                                try {
                                                    if (k24.u(str9, "http", false)) {
                                                        String str14 = str11 + " • " + str12 + " • " + str13;
                                                        if (!arrayList.isEmpty()) {
                                                            int size = arrayList.size();
                                                            int i2 = 0;
                                                            while (true) {
                                                                if (i2 < size) {
                                                                    Object obj = arrayList.get(i2);
                                                                    i2++;
                                                                    Video video = ((Video.Server) obj).getVideo();
                                                                    if (xv1.a(video != null ? video.getSource() : null, str9)) {
                                                                    }
                                                                }
                                                            }
                                                        }
                                                        Video.Server server = new Video.Server("afd_" + arrayList.size(), str14, null, 4, null);
                                                        z = false;
                                                        String str15 = c24.w(str9, ".m3u8", false) ? "application/x-mpegURL" : "application/mp4";
                                                        server.setVideo(new Video(str9, null, q82.e(new qw2("Referer", getMainUrl() + "/"), new qw2("User-Agent", USER_AGENT)), str15, false, false, false, 114, null));
                                                        arrayList.add(server);
                                                        z2 = false;
                                                        strEncode = strEncode;
                                                        it2 = it;
                                                        matcher = matcher3;
                                                    }
                                                    strEncode = strEncode;
                                                    it2 = it;
                                                    matcher = matcher3;
                                                    z2 = false;
                                                } catch (Exception unused5) {
                                                    z2 = z;
                                                    strEncode = strEncode;
                                                    it2 = it;
                                                }
                                            }
                                        }
                                        it2 = it;
                                        matcher = matcher3;
                                    } catch (Exception unused6) {
                                        z = z2;
                                        i = 6;
                                        z2 = z;
                                        strEncode = strEncode;
                                        it2 = it;
                                    }
                                }
                                i = 6;
                            } catch (Exception unused7) {
                                strEncode = strEncode;
                                it = it2;
                                z = z2;
                            }
                        }
                    }
                }
            } catch (Exception unused8) {
                strEncode = strEncode;
                it = it2;
            }
        }
        return arrayList;
    }

    public void setMainUrl(String str) {
        xv1.f(str, "<set-?>");
        this.mainUrl = str;
    }

    public final void setNewUrl(String str) {
        xv1.f(str, "<set-?>");
        this.newUrl = str;
    }

    public AfterDarkExtractor(String str) {
        xv1.f(str, "newUrl");
        this.newUrl = str;
        this.defaultUrl = "https://afterdark.best";
        this.mainUrl = c24.J(str) ? "https://afterdark.best" : str;
        this.name = "AfterDark";
    }

    public /* synthetic */ AfterDarkExtractor(String str, int i, tp0 tp0Var) {
        this((i & 1) != 0 ? "" : str);
    }
}
