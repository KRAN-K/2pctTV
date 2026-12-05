package com.streamflixreborn.streamflix.providers;

import com.google.mlkit.nl.translate.TranslateLanguage;
import com.streamflixreborn.streamflix.adapters.AppAdapter;
import com.streamflixreborn.streamflix.extractors.Extractor;
import com.streamflixreborn.streamflix.models.Category;
import com.streamflixreborn.streamflix.models.Episode;
import com.streamflixreborn.streamflix.models.Genre;
import com.streamflixreborn.streamflix.models.Movie;
import com.streamflixreborn.streamflix.models.People;
import com.streamflixreborn.streamflix.models.Season;
import com.streamflixreborn.streamflix.models.TvShow;
import com.streamflixreborn.streamflix.models.Video;
import com.streamflixreborn.streamflix.utils.DnsResolver;
import com.streamflixreborn.streamflix.utils.TMDb3;
import com.tanasi.retrofit_jsoup.converter.JsoupConverterFactory;
import defpackage.ae3;
import defpackage.bx0;
import defpackage.c11;
import defpackage.c24;
import defpackage.cd2;
import defpackage.dj1;
import defpackage.f11;
import defpackage.i24;
import defpackage.j21;
import defpackage.j24;
import defpackage.jc0;
import defpackage.kc0;
import defpackage.me3;
import defpackage.mg1;
import defpackage.o56;
import defpackage.qj0;
import defpackage.qv4;
import defpackage.r74;
import defpackage.rn0;
import defpackage.sc0;
import defpackage.sj0;
import defpackage.t00;
import defpackage.tk0;
import defpackage.tp0;
import defpackage.tt2;
import defpackage.tx2;
import defpackage.ut2;
import defpackage.v66;
import defpackage.xv1;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class SflixProvider implements Provider {
    public static final SflixProvider INSTANCE = new SflixProvider();
    private static final String URL = "https://sflix.to/";
    private static final String baseUrl = URL;
    private static final String name = "SFlix";
    private static final String logo = "https://img.sflix.to/xxrz/400x400/100/66/35/66356c25ce98cb12993249e21742b129/66356c25ce98cb12993249e21742b129.png";
    private static final String language = TranslateLanguage.ENGLISH;
    private static final SflixService service = SflixService.Companion.build();

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public interface SflixService {
        public static final Companion Companion = Companion.$$INSTANCE;

        /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
        public static final class Companion {
            static final /* synthetic */ Companion $$INSTANCE = new Companion();

            private Companion() {
            }

            public final SflixService build() {
                tt2 tt2VarA = ae3.a();
                TimeUnit timeUnit = TimeUnit.SECONDS;
                tt2VarA.e(30L, timeUnit);
                tt2VarA.b(30L, timeUnit);
                ut2 ut2VarE = t00.e(DnsResolver.INSTANCE, tt2VarA, tt2VarA);
                r74 r74VarF = t00.f(SflixProvider.URL);
                r74VarF.p(JsoupConverterFactory.Companion.create());
                r74VarF.p(dj1.a());
                r74VarF.S = ut2VarE;
                return (SflixService) t00.i(r74VarF, SflixService.class, "create(...)");
            }
        }

        /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
        public static final class Embed {
            private final int server;
            private final List<Source> sources;
            private final int t;
            private final List<Track> tracks;

            /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
            public static final class Source {
                private final String file;
                private final String type;

                public Source(String str, String str2) {
                    xv1.f(str, "file");
                    xv1.f(str2, "type");
                    this.file = str;
                    this.type = str2;
                }

                public static /* synthetic */ Source copy$default(Source source, String str, String str2, int i, Object obj) {
                    if ((i & 1) != 0) {
                        str = source.file;
                    }
                    if ((i & 2) != 0) {
                        str2 = source.type;
                    }
                    return source.copy(str, str2);
                }

                public final String component1() {
                    return this.file;
                }

                public final String component2() {
                    return this.type;
                }

                public final Source copy(String str, String str2) {
                    xv1.f(str, "file");
                    xv1.f(str2, "type");
                    return new Source(str, str2);
                }

                public boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    if (!(obj instanceof Source)) {
                        return false;
                    }
                    Source source = (Source) obj;
                    return xv1.a(this.file, source.file) && xv1.a(this.type, source.type);
                }

                public final String getFile() {
                    return this.file;
                }

                public final String getType() {
                    return this.type;
                }

                public int hashCode() {
                    return this.type.hashCode() + (this.file.hashCode() * 31);
                }

                public String toString() {
                    return cd2.B("Source(file=", this.file, ", type=", this.type, ")");
                }
            }

            /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
            public static final class Track {

                /* JADX INFO: renamed from: default, reason: not valid java name */
                private final Boolean f6default;
                private final String file;
                private final String kind;
                private final String label;

                public Track(String str, String str2, String str3, Boolean bool) {
                    xv1.f(str, "file");
                    xv1.f(str2, "label");
                    xv1.f(str3, "kind");
                    this.file = str;
                    this.label = str2;
                    this.kind = str3;
                    this.f6default = bool;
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
                        bool = track.f6default;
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
                    return this.f6default;
                }

                public final Track copy(String str, String str2, String str3, Boolean bool) {
                    xv1.f(str, "file");
                    xv1.f(str2, "label");
                    xv1.f(str3, "kind");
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
                    return xv1.a(this.file, track.file) && xv1.a(this.label, track.label) && xv1.a(this.kind, track.kind) && xv1.a(this.f6default, track.f6default);
                }

                public final Boolean getDefault() {
                    return this.f6default;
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
                    int iC = sc0.c(sc0.c(this.file.hashCode() * 31, 31, this.label), 31, this.kind);
                    Boolean bool = this.f6default;
                    return iC + (bool == null ? 0 : bool.hashCode());
                }

                public String toString() {
                    String str = this.file;
                    String str2 = this.label;
                    String str3 = this.kind;
                    Boolean bool = this.f6default;
                    StringBuilder sbT = t00.t("Track(file=", str, ", label=", str2, ", kind=");
                    sbT.append(str3);
                    sbT.append(", default=");
                    sbT.append(bool);
                    sbT.append(")");
                    return sbT.toString();
                }
            }

            public Embed(List<Source> list, List<Track> list2, int i, int i2) {
                xv1.f(list, "sources");
                xv1.f(list2, "tracks");
                this.sources = list;
                this.tracks = list2;
                this.t = i;
                this.server = i2;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ Embed copy$default(Embed embed, List list, List list2, int i, int i2, int i3, Object obj) {
                if ((i3 & 1) != 0) {
                    list = embed.sources;
                }
                if ((i3 & 2) != 0) {
                    list2 = embed.tracks;
                }
                if ((i3 & 4) != 0) {
                    i = embed.t;
                }
                if ((i3 & 8) != 0) {
                    i2 = embed.server;
                }
                return embed.copy(list, list2, i, i2);
            }

            public final List<Source> component1() {
                return this.sources;
            }

            public final List<Track> component2() {
                return this.tracks;
            }

            public final int component3() {
                return this.t;
            }

            public final int component4() {
                return this.server;
            }

            public final Embed copy(List<Source> list, List<Track> list2, int i, int i2) {
                xv1.f(list, "sources");
                xv1.f(list2, "tracks");
                return new Embed(list, list2, i, i2);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof Embed)) {
                    return false;
                }
                Embed embed = (Embed) obj;
                return xv1.a(this.sources, embed.sources) && xv1.a(this.tracks, embed.tracks) && this.t == embed.t && this.server == embed.server;
            }

            public final int getServer() {
                return this.server;
            }

            public final List<Source> getSources() {
                return this.sources;
            }

            public final int getT() {
                return this.t;
            }

            public final List<Track> getTracks() {
                return this.tracks;
            }

            public int hashCode() {
                return Integer.hashCode(this.server) + cd2.e(this.t, cd2.i(this.tracks, this.sources.hashCode() * 31, 31), 31);
            }

            public String toString() {
                return "Embed(sources=" + this.sources + ", tracks=" + this.tracks + ", t=" + this.t + ", server=" + this.server + ")";
            }
        }

        /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
        public static final class Link {
            private final String link;
            private final List<String> sources;
            private final String title;
            private final List<String> tracks;
            private final String type;

            public Link() {
                this(null, null, null, null, null, 31, null);
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ Link copy$default(Link link, String str, String str2, List list, List list2, String str3, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = link.type;
                }
                if ((i & 2) != 0) {
                    str2 = link.link;
                }
                if ((i & 4) != 0) {
                    list = link.sources;
                }
                if ((i & 8) != 0) {
                    list2 = link.tracks;
                }
                if ((i & 16) != 0) {
                    str3 = link.title;
                }
                String str4 = str3;
                List list3 = list;
                return link.copy(str, str2, list3, list2, str4);
            }

            public final String component1() {
                return this.type;
            }

            public final String component2() {
                return this.link;
            }

            public final List<String> component3() {
                return this.sources;
            }

            public final List<String> component4() {
                return this.tracks;
            }

            public final String component5() {
                return this.title;
            }

            public final Link copy(String str, String str2, List<String> list, List<String> list2, String str3) {
                xv1.f(str, "type");
                xv1.f(str2, "link");
                xv1.f(list, "sources");
                xv1.f(list2, "tracks");
                xv1.f(str3, "title");
                return new Link(str, str2, list, list2, str3);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof Link)) {
                    return false;
                }
                Link link = (Link) obj;
                return xv1.a(this.type, link.type) && xv1.a(this.link, link.link) && xv1.a(this.sources, link.sources) && xv1.a(this.tracks, link.tracks) && xv1.a(this.title, link.title);
            }

            public final String getLink() {
                return this.link;
            }

            public final List<String> getSources() {
                return this.sources;
            }

            public final String getTitle() {
                return this.title;
            }

            public final List<String> getTracks() {
                return this.tracks;
            }

            public final String getType() {
                return this.type;
            }

            public int hashCode() {
                return this.title.hashCode() + cd2.i(this.tracks, cd2.i(this.sources, sc0.c(this.type.hashCode() * 31, 31, this.link), 31), 31);
            }

            public String toString() {
                String str = this.type;
                String str2 = this.link;
                List<String> list = this.sources;
                List<String> list2 = this.tracks;
                String str3 = this.title;
                StringBuilder sbT = t00.t("Link(type=", str, ", link=", str2, ", sources=");
                sbT.append(list);
                sbT.append(", tracks=");
                sbT.append(list2);
                sbT.append(", title=");
                return sc0.i(sbT, str3, ")");
            }

            public Link(String str, String str2, List<String> list, List<String> list2, String str3) {
                xv1.f(str, "type");
                xv1.f(str2, "link");
                xv1.f(list, "sources");
                xv1.f(list2, "tracks");
                xv1.f(str3, "title");
                this.type = str;
                this.link = str2;
                this.sources = list;
                this.tracks = list2;
                this.title = str3;
            }

            /* JADX WARN: Illegal instructions before constructor call */
            public /* synthetic */ Link(String str, String str2, List list, List list2, String str3, int i, tp0 tp0Var) {
                str = (i & 1) != 0 ? "" : str;
                str2 = (i & 2) != 0 ? "" : str2;
                int i2 = i & 4;
                j21 j21Var = j21.R;
                this(str, str2, i2 != 0 ? j21Var : list, (i & 8) != 0 ? j21Var : list2, (i & 16) != 0 ? "" : str3);
            }
        }

        @mg1
        Object getEmbed(@qv4 String str, qj0<? super Embed> qj0Var);

        @mg1("ajax/episode/servers/{id}")
        Object getEpisodeServers(@tx2(TranslateLanguage.INDONESIAN) String str, qj0<? super bx0> qj0Var);

        @mg1("genre/{id}")
        Object getGenre(@tx2(TranslateLanguage.INDONESIAN) String str, @me3(TMDb3.Params.Key.PAGE) int i, qj0<? super bx0> qj0Var);

        @mg1("home")
        Object getHome(qj0<? super bx0> qj0Var);

        @mg1("ajax/episode/sources/{id}")
        Object getLink(@tx2(TranslateLanguage.INDONESIAN) String str, qj0<? super Link> qj0Var);

        @mg1("{id}")
        Object getMovie(@tx2(TranslateLanguage.INDONESIAN) String str, qj0<? super bx0> qj0Var);

        @mg1("ajax/episode/list/{id}")
        Object getMovieServers(@tx2(TranslateLanguage.INDONESIAN) String str, qj0<? super bx0> qj0Var);

        @mg1("movie")
        Object getMovies(@me3(TMDb3.Params.Key.PAGE) int i, qj0<? super bx0> qj0Var);

        @mg1("cast/{id}")
        Object getPeople(@tx2(TranslateLanguage.INDONESIAN) String str, @me3(TMDb3.Params.Key.PAGE) int i, qj0<? super bx0> qj0Var);

        @mg1("ajax/season/episodes/{id}")
        Object getSeasonEpisodes(@tx2(TranslateLanguage.INDONESIAN) String str, qj0<? super bx0> qj0Var);

        @mg1("{id}")
        Object getTvShow(@tx2(TranslateLanguage.INDONESIAN) String str, qj0<? super bx0> qj0Var);

        @mg1("ajax/season/list/{id}")
        Object getTvShowSeasons(@tx2(TranslateLanguage.INDONESIAN) String str, qj0<? super bx0> qj0Var);

        @mg1("tv-show")
        Object getTvShows(@me3(TMDb3.Params.Key.PAGE) int i, qj0<? super bx0> qj0Var);

        @mg1("search/{query}")
        Object search(@tx2("query") String str, @me3(TMDb3.Params.Key.PAGE) int i, qj0<? super bx0> qj0Var);
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.SflixProvider$getEpisodesBySeason$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.SflixProvider", f = "SflixProvider.kt", l = {549}, m = "getEpisodesBySeason")
    public static final class AnonymousClass1 extends sj0 {
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(qj0<? super AnonymousClass1> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SflixProvider.this.getEpisodesBySeason(null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.SflixProvider$getGenre$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.SflixProvider", f = "SflixProvider.kt", l = {570}, m = "getGenre")
    public static final class C04121 extends sj0 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C04121(qj0<? super C04121> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SflixProvider.this.getGenre(null, 0, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.SflixProvider$getHome$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.SflixProvider", f = "SflixProvider.kt", l = {42}, m = "getHome")
    public static final class C04131 extends sj0 {
        int label;
        /* synthetic */ Object result;

        public C04131(qj0<? super C04131> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SflixProvider.this.getHome(this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.SflixProvider$getMovie$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.SflixProvider", f = "SflixProvider.kt", l = {355}, m = "getMovie")
    public static final class C04141 extends sj0 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C04141(qj0<? super C04141> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SflixProvider.this.getMovie(null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.SflixProvider$getMovies$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.SflixProvider", f = "SflixProvider.kt", l = {295}, m = "getMovies")
    public static final class C04151 extends sj0 {
        int label;
        /* synthetic */ Object result;

        public C04151(qj0<? super C04151> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SflixProvider.this.getMovies(0, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.SflixProvider$getPeople$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.SflixProvider", f = "SflixProvider.kt", l = {628}, m = "getPeople")
    public static final class C04161 extends sj0 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C04161(qj0<? super C04161> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SflixProvider.this.getPeople(null, 0, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.SflixProvider$getServers$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.SflixProvider", f = "SflixProvider.kt", l = {686, 687}, m = "getServers")
    public static final class C04171 extends sj0 {
        int label;
        /* synthetic */ Object result;

        public C04171(qj0<? super C04171> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SflixProvider.this.getServers(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.SflixProvider$getTvShow$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.SflixProvider", f = "SflixProvider.kt", l = {448, 474}, m = "getTvShow")
    public static final class C04181 extends sj0 {
        Object L$0;
        Object L$1;
        Object L$10;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        Object L$9;
        int label;
        /* synthetic */ Object result;

        public C04181(qj0<? super C04181> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SflixProvider.this.getTvShow(null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.SflixProvider$getTvShows$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.SflixProvider", f = "SflixProvider.kt", l = {317}, m = "getTvShows")
    public static final class C04191 extends sj0 {
        int label;
        /* synthetic */ Object result;

        public C04191(qj0<? super C04191> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SflixProvider.this.getTvShows(0, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.SflixProvider$getVideo$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.SflixProvider", f = "SflixProvider.kt", l = {702, 704}, m = "getVideo")
    public static final class C04201 extends sj0 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C04201(qj0<? super C04201> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SflixProvider.this.getVideo(null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.SflixProvider$search$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.SflixProvider", f = "SflixProvider.kt", l = {229, 244}, m = "search")
    public static final class C04211 extends sj0 {
        int label;
        /* synthetic */ Object result;

        public C04211(qj0<? super C04211> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SflixProvider.this.search(null, 0, this);
        }
    }

    private SflixProvider() {
    }

    private final boolean isMovie(c11 c11Var) {
        String strH;
        c11 c11VarB0 = c11Var.b0("a");
        if (c11VarB0 == null || (strH = c11VarB0.h("href")) == null) {
            return false;
        }
        return c24.w(strH, "/movie/", false);
    }

    private final SflixProvider$toInfo$2$1 toInfo(f11 f11Var) {
        ArrayList arrayList = new ArrayList(kc0.B(f11Var, 10));
        int size = f11Var.size();
        int i = 0;
        while (i < size) {
            Object obj = f11Var.get(i);
            i++;
            arrayList.add(((c11) obj).d0());
        }
        return new SflixProvider$toInfo$2$1(arrayList);
    }

    private final String toNumericalId(String str) {
        return c24.h0(str, "-");
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public String getBaseUrl() {
        return baseUrl;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getEpisodesBySeason(String str, qj0<? super List<Episode>> qj0Var) {
        AnonymousClass1 anonymousClass1;
        String strD0;
        if (qj0Var instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) qj0Var;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(qj0Var);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(qj0Var);
        }
        Object seasonEpisodes = anonymousClass1.result;
        tk0 tk0Var = tk0.R;
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            o56.d(seasonEpisodes);
            SflixService sflixService = service;
            anonymousClass1.label = 1;
            seasonEpisodes = sflixService.getSeasonEpisodes(str, anonymousClass1);
            if (seasonEpisodes == tk0Var) {
                return tk0Var;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o56.d(seasonEpisodes);
        }
        f11 f11VarA0 = ((bx0) seasonEpisodes).a0("div.flw-item.film_single-item.episode-item.eps-item");
        xv1.e(f11VarA0, "select(...)");
        ArrayList arrayList = new ArrayList(kc0.B(f11VarA0, 10));
        int size = f11VarA0.size();
        int iIntValue = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = f11VarA0.get(i3);
            i3++;
            int i4 = iIntValue + 1;
            String strH = null;
            if (iIntValue < 0) {
                jc0.A();
                throw null;
            }
            c11 c11Var = (c11) obj;
            String strH2 = c11Var.h("data-id");
            xv1.e(strH2, "attr(...)");
            c11 c11VarB0 = c11Var.b0("div.episode-number");
            if (c11VarB0 != null && (strD0 = c11VarB0.d0()) != null) {
                String strF0 = c24.f0(strD0, "Episode ", strD0);
                Integer numK = j24.k(c24.i0(strF0, ":", strF0));
                if (numK != null) {
                    iIntValue = numK.intValue();
                }
            }
            int i5 = iIntValue;
            c11 c11VarB1 = c11Var.b0("h3.film-name");
            String strD1 = c11VarB1 != null ? c11VarB1.d0() : null;
            c11 c11VarB2 = c11Var.b0("img");
            if (c11VarB2 != null) {
                strH = c11VarB2.h("src");
            }
            arrayList.add(new Episode(strH2, i5, strD1, null, strH, null, null, null, 232, null));
            iIntValue = i4;
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getGenre(String str, int i, qj0<? super Genre> qj0Var) {
        C04121 c04121;
        AppAdapter.Item tvShow;
        String strD0;
        String str2 = str;
        if (qj0Var instanceof C04121) {
            c04121 = (C04121) qj0Var;
            int i2 = c04121.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c04121.label = i2 - Integer.MIN_VALUE;
            } else {
                c04121 = new C04121(qj0Var);
            }
        } else {
            c04121 = new C04121(qj0Var);
        }
        Object genre = c04121.result;
        tk0 tk0Var = tk0.R;
        int i3 = c04121.label;
        if (i3 == 0) {
            o56.d(genre);
            SflixService sflixService = service;
            c04121.L$0 = str2;
            c04121.label = 1;
            genre = sflixService.getGenre(str2, i, c04121);
            if (genre == tk0Var) {
                return tk0Var;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str2 = (String) c04121.L$0;
            o56.d(genre);
        }
        bx0 bx0Var = (bx0) genre;
        c11 c11VarB0 = bx0Var.b0("h2.cat-heading");
        String strT = (c11VarB0 == null || (strD0 = c11VarB0.d0()) == null) ? "" : c24.T(strD0, " Movies and TV Shows");
        f11 f11VarA0 = bx0Var.a0("div.flw-item");
        xv1.e(f11VarA0, "select(...)");
        ArrayList arrayList = new ArrayList(kc0.B(f11VarA0, 10));
        int size = f11VarA0.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj = f11VarA0.get(i4);
            i4++;
            c11 c11Var = (c11) obj;
            c11 c11VarB1 = c11Var.b0("a");
            String strH = c11VarB1 != null ? c11VarB1.h("href") : null;
            String str3 = strH == null ? "" : strH;
            c11 c11VarB2 = c11Var.b0("h2.film-name");
            String strD1 = c11VarB2 != null ? c11VarB2.d0() : null;
            String str4 = strD1 == null ? "" : strD1;
            SflixProvider sflixProvider = INSTANCE;
            f11 f11VarA1 = c11Var.a0("div.film-detail > div.fd-infor > span");
            xv1.e(f11VarA1, "select(...)");
            SflixProvider$toInfo$2$1 info = sflixProvider.toInfo(f11VarA1);
            c11 c11VarB3 = c11Var.b0("div.film-poster > img.film-poster-img");
            String strH2 = c11VarB3 != null ? c11VarB3.h("data-src") : null;
            if (sflixProvider.isMovie(c11Var)) {
                tvShow = new Movie(str3, str4, null, info.getReleased(), null, null, info.getQuality(), info.getRating(), strH2, null, null, null, null, null, null, null, false, 130612, null);
            } else {
                String quality = info.getQuality();
                Double rating = info.getRating();
                SflixProvider$toInfo$2$1$lastEpisode$2$1 lastEpisode = info.getLastEpisode();
                tvShow = new TvShow(str3, str4, null, null, null, null, quality, rating, strH2, null, null, null, lastEpisode != null ? v66.p(new Season("", lastEpisode.getSeason(), null, null, null, v66.p(new Episode("", lastEpisode.getEpisode(), null, null, null, null, null, null, 252, null)), 28, null)) : j21.R, null, null, null, null, false, 257596, null);
            }
            arrayList.add(tvShow);
        }
        return new Genre(str2, strT, arrayList);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getHome(qj0<? super List<Category>> qj0Var) {
        C04131 c04131;
        List listP;
        List list;
        Object obj;
        String str;
        List arrayList;
        Object obj2;
        List list2;
        f11 f11VarA0;
        c11 c11VarB0;
        f11 f11VarA1;
        AppAdapter.Item tvShow;
        if (qj0Var instanceof C04131) {
            c04131 = (C04131) qj0Var;
            int i = c04131.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c04131.label = i - Integer.MIN_VALUE;
            } else {
                c04131 = new C04131(qj0Var);
            }
        } else {
            c04131 = new C04131(qj0Var);
        }
        Object home = c04131.result;
        tk0 tk0Var = tk0.R;
        int i2 = c04131.label;
        if (i2 == 0) {
            o56.d(home);
            SflixService sflixService = service;
            c04131.label = 1;
            home = sflixService.getHome(c04131);
            if (home == tk0Var) {
                return tk0Var;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o56.d(home);
        }
        bx0 bx0Var = (bx0) home;
        ArrayList arrayList2 = new ArrayList();
        f11 f11VarA2 = bx0Var.a0("div.swiper-wrapper > div.swiper-slide");
        xv1.e(f11VarA2, "select(...)");
        ArrayList arrayList3 = new ArrayList(kc0.B(f11VarA2, 10));
        int size = f11VarA2.size();
        int i3 = 0;
        while (true) {
            listP = j21.R;
            if (i3 >= size) {
                break;
            }
            Object obj3 = f11VarA2.get(i3);
            i3++;
            c11 c11Var = (c11) obj3;
            c11 c11VarB1 = c11Var.b0("a");
            String strH = c11VarB1 != null ? c11VarB1.h("href") : null;
            String str2 = strH == null ? "" : strH;
            c11 c11VarB2 = c11Var.b0("h2.film-title");
            String strD0 = c11VarB2 != null ? c11VarB2.d0() : null;
            String str3 = strD0 == null ? "" : strD0;
            c11 c11VarB3 = c11Var.b0("p.sc-desc");
            String strD1 = c11VarB3 != null ? c11VarB3.d0() : null;
            SflixProvider sflixProvider = INSTANCE;
            f11 f11VarA3 = c11Var.a0("div.sc-detail > div.scd-item");
            xv1.e(f11VarA3, "select(...)");
            SflixProvider$toInfo$2$1 info = sflixProvider.toInfo(f11VarA3);
            c11 c11VarB4 = c11Var.b0("img.film-poster-img");
            String strH2 = c11VarB4 != null ? c11VarB4.h("src") : null;
            c11 c11VarB5 = c11Var.b0("div.slide-photo img");
            String strH3 = c11VarB5 != null ? c11VarB5.h("src") : null;
            if (sflixProvider.isMovie(c11Var)) {
                tvShow = new Movie(str2, str3, strD1, info.getReleased(), null, null, info.getQuality(), info.getRating(), strH2, strH3, null, null, null, null, null, null, false, 130096, null);
            } else {
                String quality = info.getQuality();
                Double rating = info.getRating();
                SflixProvider$toInfo$2$1$lastEpisode$2$1 lastEpisode = info.getLastEpisode();
                if (lastEpisode != null) {
                    listP = v66.p(new Season("", lastEpisode.getSeason(), null, null, null, v66.p(new Episode("", lastEpisode.getEpisode(), null, null, null, null, null, null, 252, null)), 28, null));
                }
                tvShow = new TvShow(str2, str3, strD1, null, null, null, quality, rating, strH2, strH3, null, null, listP, null, null, null, null, false, 257080, null);
            }
            arrayList3.add(tvShow);
        }
        arrayList2.add(new Category("", arrayList3));
        f11 f11VarA4 = bx0Var.a0("div#trending-movies div.flw-item");
        xv1.e(f11VarA4, "select(...)");
        ArrayList arrayList4 = new ArrayList(kc0.B(f11VarA4, 10));
        int size2 = f11VarA4.size();
        int i4 = 0;
        while (i4 < size2) {
            Object obj4 = f11VarA4.get(i4);
            i4++;
            c11 c11Var2 = (c11) obj4;
            f11 f11Var = f11VarA4;
            SflixProvider sflixProvider2 = INSTANCE;
            f11 f11VarA5 = c11Var2.a0("div.film-detail > div.fd-infor > span");
            xv1.e(f11VarA5, "select(...)");
            SflixProvider$toInfo$2$1 info2 = sflixProvider2.toInfo(f11VarA5);
            c11 c11VarB6 = c11Var2.b0("a");
            String strH4 = c11VarB6 != null ? c11VarB6.h("href") : null;
            String str4 = strH4 == null ? "" : strH4;
            c11 c11VarB7 = c11Var2.b0("h3.film-name");
            String strD2 = c11VarB7 != null ? c11VarB7.d0() : null;
            String str5 = strD2 == null ? "" : strD2;
            String released = info2.getReleased();
            String quality2 = info2.getQuality();
            Double rating2 = info2.getRating();
            c11 c11VarB8 = c11Var2.b0("div.film-poster > img.film-poster-img");
            arrayList4.add(new Movie(str4, str5, null, released, null, null, quality2, rating2, c11VarB8 != null ? c11VarB8.h("data-src") : null, null, null, null, null, null, null, null, false, 130612, null));
            f11VarA4 = f11Var;
        }
        arrayList2.add(new Category("Trending Movies", arrayList4));
        f11 f11VarA6 = bx0Var.a0("div#trending-tv div.flw-item");
        xv1.e(f11VarA6, "select(...)");
        ArrayList arrayList5 = new ArrayList(kc0.B(f11VarA6, 10));
        int size3 = f11VarA6.size();
        int i5 = 0;
        while (i5 < size3) {
            Object obj5 = f11VarA6.get(i5);
            i5++;
            c11 c11Var3 = (c11) obj5;
            f11 f11Var2 = f11VarA6;
            SflixProvider sflixProvider3 = INSTANCE;
            int i6 = size3;
            f11 f11VarA7 = c11Var3.a0("div.film-detail > div.fd-infor > span");
            xv1.e(f11VarA7, "select(...)");
            SflixProvider$toInfo$2$1 info3 = sflixProvider3.toInfo(f11VarA7);
            c11 c11VarB9 = c11Var3.b0("a");
            String strH5 = c11VarB9 != null ? c11VarB9.h("href") : null;
            String str6 = strH5 == null ? "" : strH5;
            c11 c11VarB10 = c11Var3.b0("h3.film-name");
            String strD3 = c11VarB10 != null ? c11VarB10.d0() : null;
            String str7 = strD3 == null ? "" : strD3;
            String quality3 = info3.getQuality();
            Double rating3 = info3.getRating();
            c11 c11VarB11 = c11Var3.b0("div.film-poster > img.film-poster-img");
            String strH6 = c11VarB11 != null ? c11VarB11.h("data-src") : null;
            SflixProvider$toInfo$2$1$lastEpisode$2$1 lastEpisode2 = info3.getLastEpisode();
            arrayList5.add(new TvShow(str6, str7, null, null, null, null, quality3, rating3, strH6, null, null, null, lastEpisode2 != null ? v66.p(new Season("", lastEpisode2.getSeason(), null, null, null, v66.p(new Episode("", lastEpisode2.getEpisode(), null, null, null, null, null, null, 252, null)), 28, null)) : listP, null, null, null, null, false, 257596, null));
            f11VarA6 = f11Var2;
            size3 = i6;
        }
        arrayList2.add(new Category("Trending TV Shows", arrayList5));
        f11 f11VarA8 = bx0Var.a0("section.section-id-02");
        xv1.e(f11VarA8, "select(...)");
        int size4 = f11VarA8.size();
        int i7 = 0;
        while (true) {
            list = listP;
            if (i7 >= size4) {
                obj = null;
                break;
            }
            obj = f11VarA8.get(i7);
            i7++;
            f11 f11Var3 = f11VarA8;
            c11 c11VarB12 = ((c11) obj).b0("h2.cat-heading");
            if (xv1.a(c11VarB12 != null ? c11VarB12.X() : null, "Latest Movies")) {
                break;
            }
            listP = list;
            f11VarA8 = f11Var3;
        }
        c11 c11Var4 = (c11) obj;
        if (c11Var4 == null || (f11VarA1 = c11Var4.a0("div.flw-item")) == null) {
            str = "";
            arrayList = list;
        } else {
            str = "";
            arrayList = new ArrayList(kc0.B(f11VarA1, 10));
            int size5 = f11VarA1.size();
            int i8 = 0;
            while (i8 < size5) {
                Object obj6 = f11VarA1.get(i8);
                int i9 = i8 + 1;
                f11 f11Var4 = f11VarA1;
                c11 c11Var5 = (c11) obj6;
                int i10 = size5;
                SflixProvider sflixProvider4 = INSTANCE;
                f11 f11VarA9 = c11Var5.a0("div.film-detail > div.fd-infor > span");
                xv1.e(f11VarA9, "select(...)");
                SflixProvider$toInfo$2$1 info4 = sflixProvider4.toInfo(f11VarA9);
                c11 c11VarB13 = c11Var5.b0("a");
                String strH7 = c11VarB13 != null ? c11VarB13.h("href") : null;
                String str8 = strH7 == null ? str : strH7;
                c11 c11VarB14 = c11Var5.b0("h3.film-name");
                String strD4 = c11VarB14 != null ? c11VarB14.d0() : null;
                String str9 = strD4 == null ? str : strD4;
                String released2 = info4.getReleased();
                String quality4 = info4.getQuality();
                Double rating4 = info4.getRating();
                c11 c11VarB15 = c11Var5.b0("div.film-poster > img.film-poster-img");
                arrayList.add(new Movie(str8, str9, null, released2, null, null, quality4, rating4, c11VarB15 != null ? c11VarB15.h("data-src") : null, null, null, null, null, null, null, null, false, 130612, null));
                size5 = i10;
                f11VarA1 = f11Var4;
                i8 = i9;
            }
        }
        arrayList2.add(new Category("Latest Movies", arrayList));
        f11 f11VarA10 = bx0Var.a0("section.section-id-02");
        xv1.e(f11VarA10, "select(...)");
        int size6 = f11VarA10.size();
        int i11 = 0;
        do {
            if (i11 >= size6) {
                obj2 = null;
                break;
            }
            obj2 = f11VarA10.get(i11);
            i11++;
            c11VarB0 = ((c11) obj2).b0("h2.cat-heading");
        } while (!xv1.a(c11VarB0 != null ? c11VarB0.X() : null, "Latest TV Shows"));
        c11 c11Var6 = (c11) obj2;
        if (c11Var6 == null || (f11VarA0 = c11Var6.a0("div.flw-item")) == null) {
            list2 = list;
        } else {
            ArrayList arrayList6 = new ArrayList(kc0.B(f11VarA0, 10));
            int size7 = f11VarA0.size();
            int i12 = 0;
            while (i12 < size7) {
                Object obj7 = f11VarA0.get(i12);
                i12++;
                c11 c11Var7 = (c11) obj7;
                SflixProvider sflixProvider5 = INSTANCE;
                f11 f11VarA11 = c11Var7.a0("div.film-detail > div.fd-infor > span");
                xv1.e(f11VarA11, "select(...)");
                SflixProvider$toInfo$2$1 info5 = sflixProvider5.toInfo(f11VarA11);
                c11 c11VarB16 = c11Var7.b0("a");
                String strH8 = c11VarB16 != null ? c11VarB16.h("href") : null;
                String str10 = strH8 == null ? str : strH8;
                c11 c11VarB17 = c11Var7.b0("h3.film-name");
                String strD5 = c11VarB17 != null ? c11VarB17.d0() : null;
                String str11 = strD5 == null ? str : strD5;
                String quality5 = info5.getQuality();
                Double rating5 = info5.getRating();
                c11 c11VarB18 = c11Var7.b0("div.film-poster > img.film-poster-img");
                String strH9 = c11VarB18 != null ? c11VarB18.h("data-src") : null;
                SflixProvider$toInfo$2$1$lastEpisode$2$1 lastEpisode3 = info5.getLastEpisode();
                arrayList6.add(new TvShow(str10, str11, null, null, null, null, quality5, rating5, strH9, null, null, null, lastEpisode3 != null ? v66.p(new Season("", lastEpisode3.getSeason(), null, null, null, v66.p(new Episode("", lastEpisode3.getEpisode(), null, null, null, null, null, null, 252, null)), 28, null)) : list, null, null, null, null, false, 257596, null));
            }
            list2 = arrayList6;
        }
        arrayList2.add(new Category("Latest TV Shows", list2));
        return arrayList2;
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public String getLanguage() {
        return language;
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public String getLogo() {
        return logo;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r18v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r20v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r28v0 */
    /* JADX WARN: Type inference failed for: r28v1 */
    /* JADX WARN: Type inference failed for: r28v2 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v15, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r7v17 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v4 */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getMovie(String str, qj0<? super Movie> qj0Var) {
        C04141 c04141;
        Object obj;
        String str2;
        Object obj2;
        String strI0;
        Object obj3;
        ?? arrayList;
        ?? r28;
        int i;
        Object obj4;
        ?? arrayList2;
        AppAdapter.Item tvShow;
        f11 f11VarA0;
        f11 f11VarA1;
        String strH;
        String strD0;
        String string;
        String strD1;
        String strH2;
        String strX;
        String string2;
        String strX2;
        String strL;
        String str3 = str;
        if (qj0Var instanceof C04141) {
            c04141 = (C04141) qj0Var;
            int i2 = c04141.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c04141.label = i2 - Integer.MIN_VALUE;
            } else {
                c04141 = new C04141(qj0Var);
            }
        } else {
            c04141 = new C04141(qj0Var);
        }
        Object movie = c04141.result;
        tk0 tk0Var = tk0.R;
        int i3 = c04141.label;
        if (i3 == 0) {
            o56.d(movie);
            SflixService sflixService = service;
            c04141.L$0 = str3;
            c04141.label = 1;
            movie = sflixService.getMovie(str3, c04141);
            if (movie == tk0Var) {
                return tk0Var;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str3 = (String) c04141.L$0;
            o56.d(movie);
        }
        String str4 = str3;
        bx0 bx0Var = (bx0) movie;
        c11 c11VarB0 = bx0Var.b0("h2.heading-name");
        String strD2 = c11VarB0 != null ? c11VarB0.d0() : null;
        String str5 = strD2 == null ? "" : strD2;
        c11 c11VarB1 = bx0Var.b0("div.description");
        String strX3 = c11VarB1 != null ? c11VarB1.X() : null;
        f11 f11VarA2 = bx0Var.a0("div.elements > .row > div > .row-line");
        xv1.e(f11VarA2, "select(...)");
        int size = f11VarA2.size();
        int i4 = 0;
        do {
            if (i4 >= size) {
                obj = null;
                break;
            }
            obj = f11VarA2.get(i4);
            i4++;
            strL = ((c11) obj).a0(".type").l();
            xv1.e(strL, "text(...)");
        } while (!c24.w(strL, "Released", false));
        c11 c11Var = (c11) obj;
        String string3 = (c11Var == null || (strX2 = c11Var.X()) == null) ? null : c24.p0(strX2).toString();
        f11 f11VarA3 = bx0Var.a0("div.elements > .row > div > .row-line");
        xv1.e(f11VarA3, "select(...)");
        int size2 = f11VarA3.size();
        int i5 = 0;
        while (true) {
            if (i5 >= size2) {
                str2 = string3;
                obj2 = null;
                break;
            }
            obj2 = f11VarA3.get(i5);
            i5++;
            String strL2 = ((c11) obj2).a0(".type").l();
            xv1.e(strL2, "text(...)");
            str2 = string3;
            if (c24.w(strL2, "Duration", false)) {
                break;
            }
            string3 = str2;
        }
        c11 c11Var2 = (c11) obj2;
        Integer numK = (c11Var2 == null || (strX = c11Var2.X()) == null || (string2 = c24.p0(c24.T(strX, "min")).toString()) == null) ? null : j24.k(string2);
        c11 c11VarB2 = bx0Var.b0("iframe#iframe-trailer");
        String strConcat = (c11VarB2 == null || (strH2 = c11VarB2.h("data-src")) == null) ? null : "https://www.youtube.com/watch?v=".concat(c24.h0(strH2, "/"));
        c11 c11VarB3 = bx0Var.b0(".fs-item > .quality");
        String string4 = (c11VarB3 == null || (strD1 = c11VarB3.d0()) == null) ? null : c24.p0(strD1).toString();
        c11 c11VarB4 = bx0Var.b0(".fs-item > .imdb");
        Double dG = (c11VarB4 == null || (strD0 = c11VarB4.d0()) == null || (string = c24.p0(strD0).toString()) == null) ? null : i24.g(c24.S(string, "IMDB:"));
        c11 c11VarB5 = bx0Var.b0("div.detail_page-watch img.film-poster-img");
        String strH3 = c11VarB5 != null ? c11VarB5.h("src") : null;
        c11 c11VarB6 = bx0Var.b0("div.detail-container > div.cover_follow");
        String str6 = strConcat;
        if (c11VarB6 == null || (strH = c11VarB6.h("style")) == null) {
            strI0 = null;
        } else {
            String strF0 = c24.f0(strH, "background-image: url(", strH);
            strI0 = c24.i0(strF0, ");", strF0);
        }
        f11 f11VarA4 = bx0Var.a0("div.elements > .row > div > .row-line");
        xv1.e(f11VarA4, "select(...)");
        int size3 = f11VarA4.size();
        Double d = dG;
        int i6 = 0;
        while (true) {
            if (i6 >= size3) {
                obj3 = null;
                break;
            }
            obj3 = f11VarA4.get(i6);
            int i7 = i6 + 1;
            f11 f11Var = f11VarA4;
            String strL3 = ((c11) obj3).a0(".type").l();
            xv1.e(strL3, "text(...)");
            int i8 = size3;
            if (c24.w(strL3, "Genre", false)) {
                break;
            }
            f11VarA4 = f11Var;
            size3 = i8;
            i6 = i7;
        }
        c11 c11Var3 = (c11) obj3;
        j21 j21Var = j21.R;
        if (c11Var3 == null || (f11VarA1 = c11Var3.a0("a")) == null) {
            arrayList = j21Var;
        } else {
            arrayList = new ArrayList(kc0.B(f11VarA1, 10));
            int size4 = f11VarA1.size();
            int i9 = 0;
            while (i9 < size4) {
                Object obj5 = f11VarA1.get(i9);
                i9++;
                f11 f11Var2 = f11VarA1;
                c11 c11Var4 = (c11) obj5;
                int i10 = size4;
                String strH4 = c11Var4.h("href");
                xv1.e(strH4, "attr(...)");
                String strF1 = c24.f0(strH4, "/genre/", strH4);
                String strD3 = c11Var4.d0();
                xv1.e(strD3, "text(...)");
                arrayList.add(new Genre(strF1, strD3, null, 4, null));
                size4 = i10;
                f11VarA1 = f11Var2;
            }
        }
        f11 f11VarA5 = bx0Var.a0("div.elements > .row > div > .row-line");
        xv1.e(f11VarA5, "select(...)");
        int size5 = f11VarA5.size();
        int i11 = 0;
        ?? r7 = arrayList;
        while (true) {
            if (i11 >= size5) {
                r28 = r7;
                i = 0;
                obj4 = null;
                break;
            }
            obj4 = f11VarA5.get(i11);
            i11++;
            f11 f11Var3 = f11VarA5;
            String strL4 = ((c11) obj4).a0(".type").l();
            xv1.e(strL4, "text(...)");
            int i12 = size5;
            r28 = r7;
            i = 0;
            if (c24.w(strL4, "Cast", false)) {
                break;
            }
            f11VarA5 = f11Var3;
            size5 = i12;
            r7 = r28;
        }
        c11 c11Var5 = (c11) obj4;
        if (c11Var5 == null || (f11VarA0 = c11Var5.a0("a")) == null) {
            arrayList2 = j21Var;
        } else {
            arrayList2 = new ArrayList(kc0.B(f11VarA0, 10));
            int size6 = f11VarA0.size();
            int i13 = i;
            while (i13 < size6) {
                Object obj6 = f11VarA0.get(i13);
                i13++;
                c11 c11Var6 = (c11) obj6;
                String strH5 = c11Var6.h("href");
                xv1.e(strH5, "attr(...)");
                f11 f11Var4 = f11VarA0;
                String strF2 = c24.f0(strH5, "/cast/", strH5);
                String strD4 = c11Var6.d0();
                xv1.e(strD4, "text(...)");
                arrayList2.add(new People(strF2, strD4, null, null, null, null, null, null, 252, null));
                f11VarA0 = f11Var4;
            }
        }
        f11 f11VarA6 = bx0Var.a0("div.film_related div.flw-item");
        xv1.e(f11VarA6, "select(...)");
        ArrayList arrayList3 = new ArrayList(kc0.B(f11VarA6, 10));
        int size7 = f11VarA6.size();
        int i14 = 0;
        while (i14 < size7) {
            Object obj7 = f11VarA6.get(i14);
            i14++;
            c11 c11Var7 = (c11) obj7;
            SflixProvider sflixProvider = INSTANCE;
            f11 f11VarA7 = c11Var7.a0("div.film-detail > div.fd-infor > span");
            xv1.e(f11VarA7, "select(...)");
            SflixProvider$toInfo$2$1 info = sflixProvider.toInfo(f11VarA7);
            f11 f11Var5 = f11VarA6;
            if (sflixProvider.isMovie(c11Var7)) {
                c11 c11VarB7 = c11Var7.b0("a");
                String strH6 = c11VarB7 != null ? c11VarB7.h("href") : null;
                String str7 = strH6 == null ? "" : strH6;
                c11 c11VarB8 = c11Var7.b0("h3.film-name");
                String strD5 = c11VarB8 != null ? c11VarB8.d0() : null;
                String str8 = strD5 == null ? "" : strD5;
                String released = info.getReleased();
                String quality = info.getQuality();
                Double rating = info.getRating();
                c11 c11VarB9 = c11Var7.b0("div.film-poster > img.film-poster-img");
                tvShow = new Movie(str7, str8, null, released, null, null, quality, rating, c11VarB9 != null ? c11VarB9.h("data-src") : null, null, null, null, null, null, null, null, false, 130612, null);
            } else {
                c11 c11VarB10 = c11Var7.b0("a");
                String strH7 = c11VarB10 != null ? c11VarB10.h("href") : null;
                String str9 = strH7 == null ? "" : strH7;
                c11 c11VarB11 = c11Var7.b0("h3.film-name");
                String strD6 = c11VarB11 != null ? c11VarB11.d0() : null;
                String str10 = strD6 == null ? "" : strD6;
                String quality2 = info.getQuality();
                Double rating2 = info.getRating();
                c11 c11VarB12 = c11Var7.b0("div.film-poster > img.film-poster-img");
                String strH8 = c11VarB12 != null ? c11VarB12.h("data-src") : null;
                SflixProvider$toInfo$2$1$lastEpisode$2$1 lastEpisode = info.getLastEpisode();
                tvShow = new TvShow(str9, str10, null, null, null, null, quality2, rating2, strH8, null, null, null, lastEpisode != null ? v66.p(new Season("", lastEpisode.getSeason(), null, null, null, v66.p(new Episode("", lastEpisode.getEpisode(), null, null, null, null, null, null, 252, null)), 28, null)) : j21Var, null, null, null, null, false, 257596, null);
            }
            arrayList3.add(tvShow);
            f11VarA6 = f11Var5;
        }
        return new Movie(str4, str5, strX3, str2, numK, str6, string4, d, strH3, strI0, null, null, r28, null, arrayList2, arrayList3, false, 76800, null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getMovies(int i, qj0<? super List<Movie>> qj0Var) {
        C04151 c04151;
        if (qj0Var instanceof C04151) {
            c04151 = (C04151) qj0Var;
            int i2 = c04151.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c04151.label = i2 - Integer.MIN_VALUE;
            } else {
                c04151 = new C04151(qj0Var);
            }
        } else {
            c04151 = new C04151(qj0Var);
        }
        Object movies = c04151.result;
        tk0 tk0Var = tk0.R;
        int i3 = c04151.label;
        if (i3 == 0) {
            o56.d(movies);
            SflixService sflixService = service;
            c04151.label = 1;
            movies = sflixService.getMovies(i, c04151);
            if (movies == tk0Var) {
                return tk0Var;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o56.d(movies);
        }
        f11 f11VarA0 = ((bx0) movies).a0("div.flw-item");
        xv1.e(f11VarA0, "select(...)");
        ArrayList arrayList = new ArrayList(kc0.B(f11VarA0, 10));
        int size = f11VarA0.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj = f11VarA0.get(i4);
            i4++;
            c11 c11Var = (c11) obj;
            SflixProvider sflixProvider = INSTANCE;
            f11 f11VarA1 = c11Var.a0("div.film-detail > div.fd-infor > span");
            xv1.e(f11VarA1, "select(...)");
            SflixProvider$toInfo$2$1 info = sflixProvider.toInfo(f11VarA1);
            c11 c11VarB0 = c11Var.b0("a");
            String strH = null;
            String strH2 = c11VarB0 != null ? c11VarB0.h("href") : null;
            if (strH2 == null) {
                strH2 = "";
            }
            c11 c11VarB1 = c11Var.b0("h2.film-name");
            String strD0 = c11VarB1 != null ? c11VarB1.d0() : null;
            String str = strD0 != null ? strD0 : "";
            String released = info.getReleased();
            String quality = info.getQuality();
            Double rating = info.getRating();
            c11 c11VarB2 = c11Var.b0("div.film-poster > img.film-poster-img");
            if (c11VarB2 != null) {
                strH = c11VarB2.h("data-src");
            }
            arrayList.add(new Movie(strH2, str, null, released, null, null, quality, rating, strH, null, null, null, null, null, null, null, false, 130612, null));
        }
        return arrayList;
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public String getName() {
        return name;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getPeople(String str, int i, qj0<? super People> qj0Var) {
        C04161 c04161;
        AppAdapter.Item tvShow;
        String str2 = str;
        if (qj0Var instanceof C04161) {
            c04161 = (C04161) qj0Var;
            int i2 = c04161.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c04161.label = i2 - Integer.MIN_VALUE;
            } else {
                c04161 = new C04161(qj0Var);
            }
        } else {
            c04161 = new C04161(qj0Var);
        }
        Object people = c04161.result;
        tk0 tk0Var = tk0.R;
        int i3 = c04161.label;
        if (i3 == 0) {
            o56.d(people);
            SflixService sflixService = service;
            c04161.L$0 = str2;
            c04161.label = 1;
            people = sflixService.getPeople(str2, i, c04161);
            if (people == tk0Var) {
                return tk0Var;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str2 = (String) c04161.L$0;
            o56.d(people);
        }
        String str3 = str2;
        bx0 bx0Var = (bx0) people;
        c11 c11VarB0 = bx0Var.b0("h2.cat-heading");
        String strD0 = c11VarB0 != null ? c11VarB0.d0() : null;
        String str4 = strD0 == null ? "" : strD0;
        f11 f11VarA0 = bx0Var.a0("div.flw-item");
        xv1.e(f11VarA0, "select(...)");
        ArrayList arrayList = new ArrayList(kc0.B(f11VarA0, 10));
        int size = f11VarA0.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj = f11VarA0.get(i4);
            i4++;
            c11 c11Var = (c11) obj;
            c11 c11VarB1 = c11Var.b0("a");
            String strH = c11VarB1 != null ? c11VarB1.h("href") : null;
            String str5 = strH == null ? "" : strH;
            c11 c11VarB2 = c11Var.b0("h2.film-name");
            String strD1 = c11VarB2 != null ? c11VarB2.d0() : null;
            String str6 = strD1 == null ? "" : strD1;
            SflixProvider sflixProvider = INSTANCE;
            f11 f11VarA1 = c11Var.a0("div.film-detail > div.fd-infor > span");
            xv1.e(f11VarA1, "select(...)");
            SflixProvider$toInfo$2$1 info = sflixProvider.toInfo(f11VarA1);
            c11 c11VarB3 = c11Var.b0("div.film-poster > img.film-poster-img");
            String strH2 = c11VarB3 != null ? c11VarB3.h("data-src") : null;
            if (sflixProvider.isMovie(c11Var)) {
                tvShow = new Movie(str5, str6, null, info.getReleased(), null, null, info.getQuality(), info.getRating(), strH2, null, null, null, null, null, null, null, false, 130612, null);
            } else {
                String quality = info.getQuality();
                Double rating = info.getRating();
                SflixProvider$toInfo$2$1$lastEpisode$2$1 lastEpisode = info.getLastEpisode();
                tvShow = new TvShow(str5, str6, null, null, null, null, quality, rating, strH2, null, null, null, lastEpisode != null ? v66.p(new Season("", lastEpisode.getSeason(), null, null, null, v66.p(new Episode("", lastEpisode.getEpisode(), null, null, null, null, null, null, 252, null)), 28, null)) : j21.R, null, null, null, null, false, 257596, null);
            }
            arrayList.add(tvShow);
        }
        return new People(str3, str4, null, null, null, null, null, arrayList, 124, null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0049, code lost:
    
        if (r11 == r1) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x005b, code lost:
    
        if (r11 == r1) goto L26;
     */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object getServers(java.lang.String r9, com.streamflixreborn.streamflix.models.Video.Type r10, defpackage.qj0<? super java.util.List<com.streamflixreborn.streamflix.models.Video.Server>> r11) throws java.lang.Exception {
        /*
            Method dump skipped, instruction units count: 207
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.streamflixreborn.streamflix.providers.SflixProvider.getServers(java.lang.String, com.streamflixreborn.streamflix.models.Video$Type, qj0):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:104:0x02c5  */
    /* JADX WARN: Code duplicated, block: B:107:0x02e7 A[LOOP:1: B:103:0x02c3->B:107:0x02e7, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:117:0x034c  */
    /* JADX WARN: Code duplicated, block: B:120:0x035e  */
    /* JADX WARN: Code duplicated, block: B:132:0x03d7  */
    /* JADX WARN: Code duplicated, block: B:135:0x03f4  */
    /* JADX WARN: Code duplicated, block: B:137:0x0415  */
    /* JADX WARN: Code duplicated, block: B:139:0x041d  */
    /* JADX WARN: Code duplicated, block: B:140:0x0422  */
    /* JADX WARN: Code duplicated, block: B:142:0x0426  */
    /* JADX WARN: Code duplicated, block: B:143:0x0429  */
    /* JADX WARN: Code duplicated, block: B:146:0x0431  */
    /* JADX WARN: Code duplicated, block: B:147:0x0436  */
    /* JADX WARN: Code duplicated, block: B:149:0x043a  */
    /* JADX WARN: Code duplicated, block: B:150:0x043d  */
    /* JADX WARN: Code duplicated, block: B:153:0x0453  */
    /* JADX WARN: Code duplicated, block: B:154:0x045a  */
    /* JADX WARN: Code duplicated, block: B:157:0x047e  */
    /* JADX WARN: Code duplicated, block: B:159:0x0486  */
    /* JADX WARN: Code duplicated, block: B:160:0x048b  */
    /* JADX WARN: Code duplicated, block: B:162:0x048f  */
    /* JADX WARN: Code duplicated, block: B:163:0x0492  */
    /* JADX WARN: Code duplicated, block: B:166:0x049a  */
    /* JADX WARN: Code duplicated, block: B:167:0x049f  */
    /* JADX WARN: Code duplicated, block: B:169:0x04a3  */
    /* JADX WARN: Code duplicated, block: B:170:0x04a6  */
    /* JADX WARN: Code duplicated, block: B:173:0x04b6  */
    /* JADX WARN: Code duplicated, block: B:174:0x04bd  */
    /* JADX WARN: Code duplicated, block: B:177:0x04c5  */
    /* JADX WARN: Code duplicated, block: B:178:0x04fe  */
    /* JADX WARN: Code duplicated, block: B:184:0x02b1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:185:0x02ec A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:186:0x02f2 A[EDGE_INSN: B:186:0x02f2->B:109:0x02f2 BREAK  A[LOOP:1: B:103:0x02c3->B:107:0x02e7], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:188:0x037c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code duplicated, block: B:97:0x027f  */
    /* JADX WARN: Code duplicated, block: B:99:0x0289 A[LOOP:0: B:95:0x027b->B:99:0x0289, LOOP_END] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getTvShow(String str, qj0<? super TvShow> qj0Var) throws Throwable {
        C04181 c04181;
        Throwable th;
        SflixProvider sflixProvider;
        String str2;
        Object obj;
        Object obj2;
        Object objK;
        Object string;
        Object objI0;
        String str3;
        bx0 bx0Var;
        Double d;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String strH;
        String strD0;
        String string2;
        String strD1;
        String strH2;
        String strX;
        String string3;
        String strX2;
        f11 f11VarA0;
        ArrayList arrayList;
        int size;
        int i;
        int i2;
        f11 f11VarA1;
        int size2;
        int i3;
        String str9;
        String str10;
        Object obj3;
        c11 c11Var;
        j21 j21Var;
        ArrayList arrayList2;
        List list;
        f11 f11VarA2;
        int size3;
        int i4;
        int i5;
        Object obj4;
        c11 c11Var2;
        List list2;
        f11 f11VarA3;
        ArrayList arrayList3;
        int size4;
        int i6;
        c11 c11Var3;
        SflixProvider sflixProvider2;
        SflixProvider$toInfo$2$1 info;
        String str11;
        c11 c11VarB0;
        Object objH;
        String str12;
        c11 c11VarB1;
        Object objD0;
        String str13;
        c11 c11VarB2;
        String strH3;
        SflixProvider$toInfo$2$1$lastEpisode$2$1 lastEpisode;
        List listP;
        AppAdapter.Item tvShow;
        c11 c11VarB3;
        Object objH2;
        String str14;
        c11 c11VarB4;
        Object objD1;
        String str15;
        c11 c11VarB5;
        String strH4;
        f11 f11VarA4;
        String strL;
        f11 f11VarA5;
        String strL2;
        Object obj5;
        int i7;
        String str16 = str;
        if (qj0Var instanceof C04181) {
            c04181 = (C04181) qj0Var;
            int i8 = c04181.label;
            if ((i8 & Integer.MIN_VALUE) != 0) {
                c04181.label = i8 - Integer.MIN_VALUE;
            } else {
                c04181 = new C04181(qj0Var);
            }
        } else {
            c04181 = new C04181(qj0Var);
        }
        Object tvShow2 = c04181.result;
        tk0 tk0Var = tk0.R;
        int i9 = c04181.label;
        String str17 = "data-src";
        String str18 = ".type";
        String str19 = "";
        String str20 = "text(...)";
        if (i9 == 0) {
            th = null;
            o56.d(tvShow2);
            SflixService sflixService = service;
            c04181.L$0 = this;
            c04181.L$1 = str16;
            c04181.label = 1;
            tvShow2 = sflixService.getTvShow(str16, c04181);
            if (tvShow2 != tk0Var) {
                sflixProvider = this;
            }
            return tk0Var;
        }
        if (i9 == 1) {
            th = null;
            str16 = (String) c04181.L$1;
            sflixProvider = (SflixProvider) c04181.L$0;
            o56.d(tvShow2);
        } else {
            if (i9 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            String str21 = (String) c04181.L$10;
            String str22 = (String) c04181.L$9;
            Double d2 = (Double) c04181.L$8;
            string = (String) c04181.L$7;
            String str23 = (String) c04181.L$6;
            th = null;
            objK = (Integer) c04181.L$5;
            String str24 = (String) c04181.L$4;
            String str25 = (String) c04181.L$3;
            String str26 = (String) c04181.L$2;
            str16 = (String) c04181.L$1;
            bx0Var = (bx0) c04181.L$0;
            o56.d(tvShow2);
            str5 = str21;
            str4 = str22;
            d = d2;
            str2 = "";
            str20 = "text(...)";
            str6 = str23;
            str3 = str24;
            str8 = str25;
            str7 = str26;
        }
        String str27 = str16;
        String str28 = string;
        Integer num = objK;
        f11VarA0 = ((bx0) tvShow2).a0("div.dropdown-menu.dropdown-menu-model > a");
        xv1.e(f11VarA0, "select(...)");
        arrayList = new ArrayList(kc0.B(f11VarA0, 10));
        size = f11VarA0.size();
        i = 0;
        i2 = 0;
        while (i2 < size) {
            obj5 = f11VarA0.get(i2);
            i2++;
            i7 = i + 1;
            if (i >= 0) {
                jc0.A();
                throw th;
            }
            c11 c11Var4 = (c11) obj5;
            String strH5 = c11Var4.h("data-id");
            xv1.e(strH5, "attr(...)");
            arrayList.add(new Season(strH5, i7, c11Var4.d0(), null, null, null, 56, null));
            i = i7;
        }
        f11VarA1 = bx0Var.a0("div.elements > .row > div > .row-line");
        xv1.e(f11VarA1, "select(...)");
        size2 = f11VarA1.size();
        i3 = 0;
        while (true) {
            if (i3 < size2) {
                str9 = str20;
                str10 = str18;
                obj3 = th;
                break;
            }
            obj3 = f11VarA1.get(i3);
            i3++;
            str10 = str18;
            strL2 = ((c11) obj3).a0(str10).l();
            str9 = str20;
            xv1.e(strL2, str9);
            if (c24.w(strL2, "Genre", false)) {
                break;
            }
            str18 = str10;
            str20 = str9;
        }
        c11Var = (c11) obj3;
        j21Var = j21.R;
        if (c11Var != null || (f11VarA5 = c11Var.a0("a")) == null) {
            arrayList2 = arrayList;
            list = j21Var;
        } else {
            ArrayList arrayList4 = new ArrayList(kc0.B(f11VarA5, 10));
            int size5 = f11VarA5.size();
            int i10 = 0;
            while (i10 < size5) {
                Object obj6 = f11VarA5.get(i10);
                i10++;
                c11 c11Var5 = (c11) obj6;
                String strH6 = c11Var5.h("href");
                xv1.e(strH6, "attr(...)");
                ArrayList arrayList5 = arrayList;
                String strF0 = c24.f0(strH6, "/genre/", strH6);
                String strD2 = c11Var5.d0();
                xv1.e(strD2, str9);
                arrayList4.add(new Genre(strF0, strD2, null, 4, null));
                arrayList = arrayList5;
            }
            arrayList2 = arrayList;
            list = arrayList4;
        }
        f11VarA2 = bx0Var.a0("div.elements > .row > div > .row-line");
        xv1.e(f11VarA2, "select(...)");
        size3 = f11VarA2.size();
        i4 = 0;
        do {
            if (i4 < size3) {
                i5 = 0;
                obj4 = th;
                break;
            }
            obj4 = f11VarA2.get(i4);
            i4++;
            strL = ((c11) obj4).a0(str10).l();
            xv1.e(strL, str9);
            i5 = 0;
        } while (!c24.w(strL, "Cast", false));
        c11Var2 = (c11) obj4;
        if (c11Var2 != null || (f11VarA4 = c11Var2.a0("a")) == null) {
            list2 = j21Var;
        } else {
            ArrayList arrayList6 = new ArrayList(kc0.B(f11VarA4, 10));
            int size6 = f11VarA4.size();
            int i11 = i5;
            while (i11 < size6) {
                Object obj7 = f11VarA4.get(i11);
                i11++;
                c11 c11Var6 = (c11) obj7;
                String strH7 = c11Var6.h("href");
                xv1.e(strH7, "attr(...)");
                String strF1 = c24.f0(strH7, "/cast/", strH7);
                String strD3 = c11Var6.d0();
                xv1.e(strD3, str9);
                arrayList6.add(new People(strF1, strD3, null, null, null, null, null, null, 252, null));
            }
            list2 = arrayList6;
        }
        f11VarA3 = bx0Var.a0("div.film_related div.flw-item");
        xv1.e(f11VarA3, "select(...)");
        arrayList3 = new ArrayList(kc0.B(f11VarA3, 10));
        size4 = f11VarA3.size();
        i6 = i5;
        while (i6 < size4) {
            Object obj8 = f11VarA3.get(i6);
            i6++;
            c11Var3 = (c11) obj8;
            sflixProvider2 = INSTANCE;
            f11 f11VarA6 = c11Var3.a0("div.film-detail > div.fd-infor > span");
            xv1.e(f11VarA6, "select(...)");
            info = sflixProvider2.toInfo(f11VarA6);
            if (sflixProvider2.isMovie(c11Var3)) {
                c11VarB3 = c11Var3.b0("a");
                if (c11VarB3 != null) {
                    objH2 = c11VarB3.h("href");
                } else {
                    objH2 = th;
                }
                if (objH2 == null) {
                    str14 = str2;
                } else {
                    str14 = objH2;
                }
                c11VarB4 = c11Var3.b0("h3.film-name");
                if (c11VarB4 != null) {
                    objD1 = c11VarB4.d0();
                } else {
                    objD1 = th;
                }
                if (objD1 == null) {
                    str15 = str2;
                } else {
                    str15 = objD1;
                }
                String released = info.getReleased();
                String quality = info.getQuality();
                Double rating = info.getRating();
                c11VarB5 = c11Var3.b0("div.film-poster > img.film-poster-img");
                str11 = str17;
                if (c11VarB5 != null) {
                    strH4 = c11VarB5.h(str11);
                } else {
                    strH4 = th;
                }
                tvShow = new Movie(str14, str15, null, released, null, null, quality, rating, strH4, null, null, null, null, null, null, null, false, 130612, null);
            } else {
                str11 = str17;
                c11VarB0 = c11Var3.b0("a");
                if (c11VarB0 != null) {
                    objH = c11VarB0.h("href");
                } else {
                    objH = th;
                }
                if (objH == null) {
                    str12 = str2;
                } else {
                    str12 = objH;
                }
                c11VarB1 = c11Var3.b0("h3.film-name");
                if (c11VarB1 != null) {
                    objD0 = c11VarB1.d0();
                } else {
                    objD0 = th;
                }
                if (objD0 == null) {
                    str13 = str2;
                } else {
                    str13 = objD0;
                }
                String quality2 = info.getQuality();
                Double rating2 = info.getRating();
                c11VarB2 = c11Var3.b0("div.film-poster > img.film-poster-img");
                if (c11VarB2 != null) {
                    strH3 = c11VarB2.h(str11);
                } else {
                    strH3 = th;
                }
                lastEpisode = info.getLastEpisode();
                if (lastEpisode != null) {
                    listP = v66.p(new Season("", lastEpisode.getSeason(), null, null, null, v66.p(new Episode("", lastEpisode.getEpisode(), null, null, null, null, null, null, 252, null)), 28, null));
                } else {
                    listP = j21Var;
                }
                tvShow = new TvShow(str12, str13, null, null, null, null, quality2, rating2, strH3, null, null, null, listP, null, null, null, null, false, 257596, null);
            }
            arrayList3.add(tvShow);
            str17 = str11;
        }
        return new TvShow(str27, str7, str8, str3, num, str6, str28, d, str4, str5, null, null, arrayList2, list, null, list2, arrayList3, false, 150528, null);
        bx0 bx0Var2 = (bx0) tvShow2;
        c11 c11VarB6 = bx0Var2.b0("h2.heading-name");
        Object objD2 = c11VarB6 != null ? c11VarB6.d0() : th;
        if (objD2 == null) {
            objD2 = "";
        }
        c11 c11VarB7 = bx0Var2.b0("div.description");
        Object objX = c11VarB7 != null ? c11VarB7.X() : th;
        f11 f11VarA7 = bx0Var2.a0("div.elements > .row > div > .row-line");
        xv1.e(f11VarA7, "select(...)");
        int size7 = f11VarA7.size();
        int i12 = 0;
        while (true) {
            if (i12 >= size7) {
                str2 = str19;
                obj = th;
                break;
            }
            obj = f11VarA7.get(i12);
            int i13 = i12 + 1;
            String strL3 = ((c11) obj).a0(".type").l();
            xv1.e(strL3, "text(...)");
            str2 = str19;
            int i14 = size7;
            if (c24.w(strL3, "Released", false)) {
                break;
            }
            i12 = i13;
            str19 = str2;
            size7 = i14;
        }
        c11 c11Var7 = (c11) obj;
        Object string4 = (c11Var7 == null || (strX2 = c11Var7.X()) == null) ? th : c24.p0(strX2).toString();
        f11 f11VarA8 = bx0Var2.a0("div.elements > .row > div > .row-line");
        xv1.e(f11VarA8, "select(...)");
        int size8 = f11VarA8.size();
        int i15 = 0;
        while (true) {
            if (i15 >= size8) {
                obj2 = th;
                break;
            }
            obj2 = f11VarA8.get(i15);
            int i16 = i15 + 1;
            f11 f11Var = f11VarA8;
            String strL4 = ((c11) obj2).a0(".type").l();
            xv1.e(strL4, "text(...)");
            int i17 = size8;
            if (c24.w(strL4, "Duration", false)) {
                break;
            }
            f11VarA8 = f11Var;
            size8 = i17;
            i15 = i16;
        }
        c11 c11Var8 = (c11) obj2;
        objK = (c11Var8 == null || (strX = c11Var8.X()) == null || (string3 = c24.p0(c24.T(strX, "min")).toString()) == null) ? th : j24.k(string3);
        c11 c11VarB8 = bx0Var2.b0("iframe#iframe-trailer");
        Object objConcat = (c11VarB8 == null || (strH2 = c11VarB8.h("data-src")) == null) ? th : "https://www.youtube.com/watch?v=".concat(c24.h0(strH2, "/"));
        c11 c11VarB9 = bx0Var2.b0(".fs-item > .quality");
        string = (c11VarB9 == null || (strD1 = c11VarB9.d0()) == null) ? th : c24.p0(strD1).toString();
        c11 c11VarB10 = bx0Var2.b0(".fs-item > .imdb");
        Object objG = (c11VarB10 == null || (strD0 = c11VarB10.d0()) == null || (string2 = c24.p0(strD0).toString()) == null) ? th : i24.g(c24.S(string2, "IMDB:"));
        c11 c11VarB11 = bx0Var2.b0("div.detail_page-watch img.film-poster-img");
        Object objH3 = c11VarB11 != null ? c11VarB11.h("src") : th;
        c11 c11VarB12 = bx0Var2.b0("div.detail-container > div.cover_follow");
        if (c11VarB12 == null || (strH = c11VarB12.h("style")) == null) {
            objI0 = th;
        } else {
            String strF2 = c24.f0(strH, "background-image: url(", strH);
            objI0 = c24.i0(strF2, ");", strF2);
        }
        SflixService sflixService2 = service;
        String numericalId = sflixProvider.toNumericalId(str16);
        c04181.L$0 = bx0Var2;
        c04181.L$1 = str16;
        c04181.L$2 = objD2;
        c04181.L$3 = objX;
        c04181.L$4 = string4;
        c04181.L$5 = objK;
        c04181.L$6 = objConcat;
        c04181.L$7 = string;
        c04181.L$8 = objG;
        c04181.L$9 = objH3;
        c04181.L$10 = objI0;
        Object obj9 = string4;
        c04181.label = 2;
        Object tvShowSeasons = sflixService2.getTvShowSeasons(numericalId, c04181);
        if (tvShowSeasons != tk0Var) {
            str3 = obj9;
            bx0Var = bx0Var2;
            d = objG;
            str4 = objH3;
            str5 = objI0;
            str6 = objConcat;
            str7 = objD2;
            str8 = objX;
            tvShow2 = tvShowSeasons;
            String str29 = str16;
            String str210 = string;
            Integer num2 = objK;
            f11VarA0 = ((bx0) tvShow2).a0("div.dropdown-menu.dropdown-menu-model > a");
            xv1.e(f11VarA0, "select(...)");
            arrayList = new ArrayList(kc0.B(f11VarA0, 10));
            size = f11VarA0.size();
            i = 0;
            i2 = 0;
            while (i2 < size) {
                obj5 = f11VarA0.get(i2);
                i2++;
                i7 = i + 1;
                if (i >= 0) {
                    jc0.A();
                    throw th;
                }
                c11 c11Var9 = (c11) obj5;
                String strH8 = c11Var9.h("data-id");
                xv1.e(strH8, "attr(...)");
                arrayList.add(new Season(strH8, i7, c11Var9.d0(), null, null, null, 56, null));
                i = i7;
            }
            f11VarA1 = bx0Var.a0("div.elements > .row > div > .row-line");
            xv1.e(f11VarA1, "select(...)");
            size2 = f11VarA1.size();
            i3 = 0;
            while (true) {
                if (i3 < size2) {
                    str9 = str20;
                    str10 = str18;
                    obj3 = th;
                    break;
                }
                obj3 = f11VarA1.get(i3);
                i3++;
                str10 = str18;
                strL2 = ((c11) obj3).a0(str10).l();
                str9 = str20;
                xv1.e(strL2, str9);
                if (c24.w(strL2, "Genre", false)) {
                    break;
                    break;
                }
                str18 = str10;
                str20 = str9;
            }
            c11Var = (c11) obj3;
            j21Var = j21.R;
            if (c11Var != null) {
                arrayList2 = arrayList;
                list = j21Var;
            } else {
                arrayList2 = arrayList;
                list = j21Var;
            }
            f11VarA2 = bx0Var.a0("div.elements > .row > div > .row-line");
            xv1.e(f11VarA2, "select(...)");
            size3 = f11VarA2.size();
            i4 = 0;
            do {
                if (i4 < size3) {
                    i5 = 0;
                    obj4 = th;
                    break;
                }
                obj4 = f11VarA2.get(i4);
                i4++;
                strL = ((c11) obj4).a0(str10).l();
                xv1.e(strL, str9);
                i5 = 0;
            } while (!c24.w(strL, "Cast", false));
            c11Var2 = (c11) obj4;
            if (c11Var2 != null) {
                list2 = j21Var;
            } else {
                list2 = j21Var;
            }
            f11VarA3 = bx0Var.a0("div.film_related div.flw-item");
            xv1.e(f11VarA3, "select(...)");
            arrayList3 = new ArrayList(kc0.B(f11VarA3, 10));
            size4 = f11VarA3.size();
            i6 = i5;
            while (i6 < size4) {
                Object obj10 = f11VarA3.get(i6);
                i6++;
                c11Var3 = (c11) obj10;
                sflixProvider2 = INSTANCE;
                f11 f11VarA9 = c11Var3.a0("div.film-detail > div.fd-infor > span");
                xv1.e(f11VarA9, "select(...)");
                info = sflixProvider2.toInfo(f11VarA9);
                if (sflixProvider2.isMovie(c11Var3)) {
                    c11VarB3 = c11Var3.b0("a");
                    if (c11VarB3 != null) {
                        objH2 = c11VarB3.h("href");
                    } else {
                        objH2 = th;
                    }
                    if (objH2 == null) {
                        str14 = str2;
                    } else {
                        str14 = objH2;
                    }
                    c11VarB4 = c11Var3.b0("h3.film-name");
                    if (c11VarB4 != null) {
                        objD1 = c11VarB4.d0();
                    } else {
                        objD1 = th;
                    }
                    if (objD1 == null) {
                        str15 = str2;
                    } else {
                        str15 = objD1;
                    }
                    String released2 = info.getReleased();
                    String quality3 = info.getQuality();
                    Double rating3 = info.getRating();
                    c11VarB5 = c11Var3.b0("div.film-poster > img.film-poster-img");
                    str11 = str17;
                    if (c11VarB5 != null) {
                        strH4 = c11VarB5.h(str11);
                    } else {
                        strH4 = th;
                    }
                    tvShow = new Movie(str14, str15, null, released2, null, null, quality3, rating3, strH4, null, null, null, null, null, null, null, false, 130612, null);
                } else {
                    str11 = str17;
                    c11VarB0 = c11Var3.b0("a");
                    if (c11VarB0 != null) {
                        objH = c11VarB0.h("href");
                    } else {
                        objH = th;
                    }
                    if (objH == null) {
                        str12 = str2;
                    } else {
                        str12 = objH;
                    }
                    c11VarB1 = c11Var3.b0("h3.film-name");
                    if (c11VarB1 != null) {
                        objD0 = c11VarB1.d0();
                    } else {
                        objD0 = th;
                    }
                    if (objD0 == null) {
                        str13 = str2;
                    } else {
                        str13 = objD0;
                    }
                    String quality4 = info.getQuality();
                    Double rating4 = info.getRating();
                    c11VarB2 = c11Var3.b0("div.film-poster > img.film-poster-img");
                    if (c11VarB2 != null) {
                        strH3 = c11VarB2.h(str11);
                    } else {
                        strH3 = th;
                    }
                    lastEpisode = info.getLastEpisode();
                    if (lastEpisode != null) {
                        listP = v66.p(new Season("", lastEpisode.getSeason(), null, null, null, v66.p(new Episode("", lastEpisode.getEpisode(), null, null, null, null, null, null, 252, null)), 28, null));
                    } else {
                        listP = j21Var;
                    }
                    tvShow = new TvShow(str12, str13, null, null, null, null, quality4, rating4, strH3, null, null, null, listP, null, null, null, null, false, 257596, null);
                }
                arrayList3.add(tvShow);
                str17 = str11;
            }
            return new TvShow(str29, str7, str8, str3, num2, str6, str210, d, str4, str5, null, null, arrayList2, list, null, list2, arrayList3, false, 150528, null);
        }
        return tk0Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getTvShows(int i, qj0<? super List<TvShow>> qj0Var) {
        C04191 c04191;
        if (qj0Var instanceof C04191) {
            c04191 = (C04191) qj0Var;
            int i2 = c04191.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c04191.label = i2 - Integer.MIN_VALUE;
            } else {
                c04191 = new C04191(qj0Var);
            }
        } else {
            c04191 = new C04191(qj0Var);
        }
        Object tvShows = c04191.result;
        tk0 tk0Var = tk0.R;
        int i3 = c04191.label;
        if (i3 == 0) {
            o56.d(tvShows);
            SflixService sflixService = service;
            c04191.label = 1;
            tvShows = sflixService.getTvShows(i, c04191);
            if (tvShows == tk0Var) {
                return tk0Var;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o56.d(tvShows);
        }
        f11 f11VarA0 = ((bx0) tvShows).a0("div.flw-item");
        xv1.e(f11VarA0, "select(...)");
        ArrayList arrayList = new ArrayList(kc0.B(f11VarA0, 10));
        int size = f11VarA0.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj = f11VarA0.get(i4);
            i4++;
            c11 c11Var = (c11) obj;
            SflixProvider sflixProvider = INSTANCE;
            f11 f11VarA1 = c11Var.a0("div.film-detail > div.fd-infor > span");
            xv1.e(f11VarA1, "select(...)");
            SflixProvider$toInfo$2$1 info = sflixProvider.toInfo(f11VarA1);
            c11 c11VarB0 = c11Var.b0("a");
            String strH = c11VarB0 != null ? c11VarB0.h("href") : null;
            String str = strH == null ? "" : strH;
            c11 c11VarB1 = c11Var.b0("h2.film-name");
            String strD0 = c11VarB1 != null ? c11VarB1.d0() : null;
            String str2 = strD0 == null ? "" : strD0;
            String quality = info.getQuality();
            Double rating = info.getRating();
            c11 c11VarB2 = c11Var.b0("div.film-poster > img.film-poster-img");
            String strH2 = c11VarB2 != null ? c11VarB2.h("data-src") : null;
            SflixProvider$toInfo$2$1$lastEpisode$2$1 lastEpisode = info.getLastEpisode();
            arrayList.add(new TvShow(str, str2, null, null, null, null, quality, rating, strH2, null, null, null, lastEpisode != null ? v66.p(new Season("", lastEpisode.getSeason(), null, null, null, v66.p(new Episode("", lastEpisode.getEpisode(), null, null, null, null, null, null, 252, null)), 28, null)) : j21.R, null, null, null, null, false, 257596, null));
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getVideo(Video.Server server, qj0<? super Video> qj0Var) throws Exception {
        C04201 c04201;
        if (qj0Var instanceof C04201) {
            c04201 = (C04201) qj0Var;
            int i = c04201.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c04201.label = i - Integer.MIN_VALUE;
            } else {
                c04201 = new C04201(qj0Var);
            }
        } else {
            c04201 = new C04201(qj0Var);
        }
        Object link = c04201.result;
        tk0 tk0Var = tk0.R;
        int i2 = c04201.label;
        if (i2 == 0) {
            o56.d(link);
            SflixService sflixService = service;
            String id = server.getId();
            c04201.L$0 = server;
            c04201.label = 1;
            link = sflixService.getLink(id, c04201);
            if (link != tk0Var) {
            }
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o56.d(link);
            return link;
        }
        server = (Video.Server) c04201.L$0;
        o56.d(link);
        Extractor.Companion companion = Extractor.Companion;
        String link2 = ((SflixService.Link) link).getLink();
        c04201.L$0 = null;
        c04201.label = 2;
        Object objExtract = companion.extract(link2, server, c04201);
        return objExtract == tk0Var ? tk0Var : objExtract;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0055, code lost:
    
        if (r0 == r3) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x00bc, code lost:
    
        if (r0 == r3) goto L28;
     */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object search(java.lang.String r36, int r37, defpackage.qj0<? super java.util.List<? extends com.streamflixreborn.streamflix.adapters.AppAdapter.Item>> r38) {
        /*
            Method dump skipped, instruction units count: 459
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.streamflixreborn.streamflix.providers.SflixProvider.search(java.lang.String, int, qj0):java.lang.Object");
    }
}
