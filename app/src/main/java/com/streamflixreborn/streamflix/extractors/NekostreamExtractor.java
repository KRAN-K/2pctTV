package com.streamflixreborn.streamflix.extractors;

import android.net.Uri;
import com.streamflixreborn.streamflix.models.Video;
import com.streamflixreborn.streamflix.utils.DnsResolver;
import defpackage.ae3;
import defpackage.b56;
import defpackage.b92;
import defpackage.c24;
import defpackage.cd2;
import defpackage.ck3;
import defpackage.ic0;
import defpackage.j21;
import defpackage.jc0;
import defpackage.jj;
import defpackage.q82;
import defpackage.qj0;
import defpackage.qw2;
import defpackage.s66;
import defpackage.sc0;
import defpackage.t00;
import defpackage.tp0;
import defpackage.tt2;
import defpackage.ul3;
import defpackage.ut2;
import defpackage.wl3;
import defpackage.xv1;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class NekostreamExtractor extends Extractor {
    private static final Companion Companion = new Companion(null);

    @Deprecated
    public static final String USER_AGENT = "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/131.0.0.0 Safari/537.36";
    private final ut2 client;
    private final String name = "Nekostream";
    private final String mainUrl = "https://vidtube.site";
    private final List<String> aliasUrls = jc0.v("https://megaplay.buzz", "https://vidwish.live");

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class Companion {
        public /* synthetic */ Companion(tp0 tp0Var) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class SourcesResponse {
        private final Sources sources;
        private final List<Track> tracks;

        /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
        public static final class Sources {
            private final String file;

            /* JADX WARN: Multi-variable type inference failed */
            public Sources() {
                this(null, 1, 0 == true ? 1 : 0);
            }

            public static /* synthetic */ Sources copy$default(Sources sources, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = sources.file;
                }
                return sources.copy(str);
            }

            public final String component1() {
                return this.file;
            }

            public final Sources copy(String str) {
                return new Sources(str);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof Sources) && xv1.a(this.file, ((Sources) obj).file);
            }

            public final String getFile() {
                return this.file;
            }

            public int hashCode() {
                String str = this.file;
                if (str == null) {
                    return 0;
                }
                return str.hashCode();
            }

            public String toString() {
                return cd2.p("Sources(file=", this.file, ")");
            }

            public Sources(String str) {
                this.file = str;
            }

            public /* synthetic */ Sources(String str, int i, tp0 tp0Var) {
                this((i & 1) != 0 ? null : str);
            }
        }

        /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
        public static final class Track {

            /* JADX INFO: renamed from: default, reason: not valid java name */
            private final Boolean f0default;
            private final String file;
            private final String kind;
            private final String label;

            public Track() {
                this(null, null, null, null, 15, null);
            }

            public static /* synthetic */ Track copy$default(Track track, String str, String str2, String str3, Boolean bool, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = track.file;
                }
                if ((i & 2) != 0) {
                    str2 = track.label;
                }
                if ((i & 4) != 0) {
                    str3 = track.kind;
                }
                if ((i & 8) != 0) {
                    bool = track.f0default;
                }
                return track.copy(str, str2, str3, bool);
            }

            public final String component1() {
                return this.file;
            }

            public final String component2() {
                return this.label;
            }

            public final String component3() {
                return this.kind;
            }

            public final Boolean component4() {
                return this.f0default;
            }

            public final Track copy(String str, String str2, String str3, Boolean bool) {
                return new Track(str, str2, str3, bool);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof Track)) {
                    return false;
                }
                Track track = (Track) obj;
                return xv1.a(this.file, track.file) && xv1.a(this.label, track.label) && xv1.a(this.kind, track.kind) && xv1.a(this.f0default, track.f0default);
            }

            public final Boolean getDefault() {
                return this.f0default;
            }

            public final String getFile() {
                return this.file;
            }

            public final String getKind() {
                return this.kind;
            }

            public final String getLabel() {
                return this.label;
            }

            public int hashCode() {
                String str = this.file;
                int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
                String str2 = this.label;
                int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
                String str3 = this.kind;
                int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
                Boolean bool = this.f0default;
                return iHashCode3 + (bool != null ? bool.hashCode() : 0);
            }

            public String toString() {
                String str = this.file;
                String str2 = this.label;
                String str3 = this.kind;
                Boolean bool = this.f0default;
                StringBuilder sbT = t00.t("Track(file=", str, ", label=", str2, ", kind=");
                sbT.append(str3);
                sbT.append(", default=");
                sbT.append(bool);
                sbT.append(")");
                return sbT.toString();
            }

            public Track(String str, String str2, String str3, Boolean bool) {
                this.file = str;
                this.label = str2;
                this.kind = str3;
                this.f0default = bool;
            }

            public /* synthetic */ Track(String str, String str2, String str3, Boolean bool, int i, tp0 tp0Var) {
                this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : bool);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public SourcesResponse() {
            this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ SourcesResponse copy$default(SourcesResponse sourcesResponse, Sources sources, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                sources = sourcesResponse.sources;
            }
            if ((i & 2) != 0) {
                list = sourcesResponse.tracks;
            }
            return sourcesResponse.copy(sources, list);
        }

        public final Sources component1() {
            return this.sources;
        }

        public final List<Track> component2() {
            return this.tracks;
        }

        public final SourcesResponse copy(Sources sources, List<Track> list) {
            return new SourcesResponse(sources, list);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof SourcesResponse)) {
                return false;
            }
            SourcesResponse sourcesResponse = (SourcesResponse) obj;
            return xv1.a(this.sources, sourcesResponse.sources) && xv1.a(this.tracks, sourcesResponse.tracks);
        }

        public final Sources getSources() {
            return this.sources;
        }

        public final List<Track> getTracks() {
            return this.tracks;
        }

        public int hashCode() {
            Sources sources = this.sources;
            int iHashCode = (sources == null ? 0 : sources.hashCode()) * 31;
            List<Track> list = this.tracks;
            return iHashCode + (list != null ? list.hashCode() : 0);
        }

        public String toString() {
            return "SourcesResponse(sources=" + this.sources + ", tracks=" + this.tracks + ")";
        }

        public SourcesResponse(Sources sources, List<Track> list) {
            this.sources = sources;
            this.tracks = list;
        }

        public /* synthetic */ SourcesResponse(Sources sources, List list, int i, tp0 tp0Var) {
            this((i & 1) != 0 ? null : sources, (i & 2) != 0 ? null : list);
        }
    }

    public NekostreamExtractor() {
        tt2 tt2VarA = ae3.a();
        tt2VarA.c(DnsResolver.INSTANCE.getDoh());
        TimeUnit timeUnit = TimeUnit.SECONDS;
        tt2VarA.e(30L, timeUnit);
        tt2VarA.b(30L, timeUnit);
        this.client = new ut2(tt2VarA);
    }

    private final String getText(String str, String str2, String str3, String str4, boolean z) {
        ck3 ck3Var = new ck3();
        ck3Var.h(str);
        ck3Var.d("User-Agent", USER_AGENT);
        ck3Var.d("Accept", str4);
        ck3Var.d("Accept-Language", "en-US,en;q=0.9");
        ck3Var.d("Referer", str2);
        ck3Var.d("Origin", str3);
        ck3Var.d("Sec-Fetch-Dest", "empty");
        ck3Var.d("Sec-Fetch-Mode", "cors");
        ck3Var.d("Sec-Fetch-Site", "same-origin");
        if (z) {
            ck3Var.d("X-Requested-With", "XMLHttpRequest");
        }
        ul3 ul3VarG = this.client.b(ck3Var.b()).g();
        try {
            if (ul3VarG.f()) {
                wl3 wl3Var = ul3VarG.X;
                String strQ = wl3Var != null ? wl3Var.q() : null;
                if (strQ == null) {
                    strQ = "";
                }
                ul3VarG.close();
                return strQ;
            }
            throw new Exception("Nekostream request failed " + ul3VarG.U + ": " + str);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                s66.a(ul3VarG, th);
                throw th2;
            }
        }
    }

    public static /* synthetic */ String getText$default(NekostreamExtractor nekostreamExtractor, String str, String str2, String str3, String str4, boolean z, int i, Object obj) {
        if ((i & 16) != 0) {
            z = false;
        }
        return nekostreamExtractor.getText(str, str2, str3, str4, z);
    }

    /* JADX WARN: Code duplicated, block: B:52:0x0141  */
    @Override // com.streamflixreborn.streamflix.extractors.Extractor
    public Object extract(String str, qj0<? super Video> qj0Var) throws Exception {
        String str2;
        String strF;
        String file;
        String strConcat;
        String strI0 = c24.i0(str, "?", str);
        String strF0 = c24.f0(str, "?", "?autostart=true");
        int i = 0;
        if (c24.w(str, "?", false)) {
            strF0 = "?".concat(c24.f0(str, "?", str));
        }
        String str3 = strI0 + ((Object) strF0);
        Uri uri = Uri.parse(str3);
        String strF2 = sc0.f(uri.getScheme(), "://", uri.getHost());
        String text$default = getText$default(this, str3, "https://anikototv.to/", strF2, "text/html,application/xhtml+xml,application/xml;q=0.9,*/*;q=0.8", false, 16, null);
        Matcher matcherY = t00.y("id=[\"']megaplay-player[\"'][^>]*data-id=[\"']([^\"']+)", "compile(...)", text$default, "input", text$default);
        xv1.e(matcherY, "matcher(...)");
        b92 b92VarA = b56.a(matcherY, 0, text$default);
        if (b92VarA == null || (str2 = (String) ic0.W(1, b92VarA.a())) == null) {
            b92 b92VarA2 = b56.a(t00.x("data-id=[\"']([^\"']+)[\"'][^>]*id=[\"']megaplay-player[\"']", "compile(...)", text$default, "matcher(...)"), 0, text$default);
            str2 = b92VarA2 != null ? (String) ic0.W(1, b92VarA2.a()) : null;
            if (str2 == null) {
                throw new Exception("Nekostream player file id not found");
            }
        }
        b92 b92VarA3 = b56.a(t00.x("type:\\s*['\"]([^'\"]+)", "compile(...)", text$default, "matcher(...)"), 0, text$default);
        String str4 = b92VarA3 != null ? (String) ic0.W(1, b92VarA3.a()) : null;
        if (c24.w(text$default, "getSourcesNew", false)) {
            if (str4 == null || (strConcat = "&type=".concat(str4)) == null) {
                strConcat = "";
            }
            strF = cd2.q(strF2, "/stream/getSourcesNew?id=", str2, strConcat);
        } else {
            strF = sc0.f(strF2, "/stream/getSources?id=", str2);
        }
        SourcesResponse sourcesResponse = (SourcesResponse) new jj().d(SourcesResponse.class, getText(strF, str3, strF2, "application/json, text/javascript, */*; q=0.01", true));
        SourcesResponse.Sources sources = sourcesResponse.getSources();
        if (sources == null || (file = sources.getFile()) == null) {
            throw new Exception("Nekostream source not found");
        }
        List<SourcesResponse.Track> tracks = sourcesResponse.getTracks();
        if (tracks == null) {
            tracks = j21.R;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : tracks) {
            SourcesResponse.Track track = (SourcesResponse.Track) obj;
            if (track.getKind() == null || xv1.a(track.getKind(), "captions")) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        while (i < size) {
            Object obj2 = arrayList.get(i);
            i++;
            SourcesResponse.Track track2 = (SourcesResponse.Track) obj2;
            String label = track2.getLabel();
            if (label == null) {
                label = "Subtitle";
            } else {
                if (c24.J(label)) {
                    label = null;
                }
                if (label == null) {
                    label = "Subtitle";
                }
            }
            String str5 = label;
            String file2 = track2.getFile();
            Video.Subtitle subtitle = file2 == null ? null : new Video.Subtitle(str5, file2, xv1.a(track2.getDefault(), Boolean.TRUE), false, 8, null);
            if (subtitle != null) {
                arrayList2.add(subtitle);
            }
        }
        return new Video(file, arrayList2, q82.e(new qw2("User-Agent", USER_AGENT), new qw2("Referer", t00.p(strF2, "/")), new qw2("Origin", strF2), new qw2("Accept", "*/*"), new qw2("Accept-Language", "en-US,en;q=0.9"), new qw2("Connection", "keep-alive"), new qw2("Sec-Fetch-Dest", "empty"), new qw2("Sec-Fetch-Mode", "cors"), new qw2("Sec-Fetch-Site", "cross-site"), new qw2("Sec-GPC", "1")), "application/x-mpegURL", false, false, false, 112, null);
    }

    @Override // com.streamflixreborn.streamflix.extractors.Extractor
    public List<String> getAliasUrls() {
        return this.aliasUrls;
    }

    @Override // com.streamflixreborn.streamflix.extractors.Extractor
    public String getMainUrl() {
        return this.mainUrl;
    }

    @Override // com.streamflixreborn.streamflix.extractors.Extractor
    public String getName() {
        return this.name;
    }
}
