package com.streamflixreborn.streamflix.extractors;

import com.streamflixreborn.streamflix.providers.MStreamProvider;
import defpackage.dj1;
import defpackage.mg1;
import defpackage.mk1;
import defpackage.qj0;
import defpackage.qv4;
import defpackage.r74;
import defpackage.rn0;
import defpackage.sc0;
import defpackage.sj0;
import defpackage.t00;
import defpackage.tp0;
import defpackage.v66;
import defpackage.xv1;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class MoflixExtractor extends Extractor {
    private final String name = "Moflix";
    private final List<String> aliasUrls = v66.p("https://moflix-stream.xyz");

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class MoflixPlaybackResponse {
        private final String src;
        private final String status;
        private final String type;

        public MoflixPlaybackResponse() {
            this(null, null, null, 7, null);
        }

        public static /* synthetic */ MoflixPlaybackResponse copy$default(MoflixPlaybackResponse moflixPlaybackResponse, String str, String str2, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                str = moflixPlaybackResponse.src;
            }
            if ((i & 2) != 0) {
                str2 = moflixPlaybackResponse.type;
            }
            if ((i & 4) != 0) {
                str3 = moflixPlaybackResponse.status;
            }
            return moflixPlaybackResponse.copy(str, str2, str3);
        }

        public final String component1() {
            return this.src;
        }

        public final String component2() {
            return this.type;
        }

        public final String component3() {
            return this.status;
        }

        public final MoflixPlaybackResponse copy(String str, String str2, String str3) {
            return new MoflixPlaybackResponse(str, str2, str3);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof MoflixPlaybackResponse)) {
                return false;
            }
            MoflixPlaybackResponse moflixPlaybackResponse = (MoflixPlaybackResponse) obj;
            return xv1.a(this.src, moflixPlaybackResponse.src) && xv1.a(this.type, moflixPlaybackResponse.type) && xv1.a(this.status, moflixPlaybackResponse.status);
        }

        public final String getSrc() {
            return this.src;
        }

        public final String getStatus() {
            return this.status;
        }

        public final String getType() {
            return this.type;
        }

        public int hashCode() {
            String str = this.src;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.type;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.status;
            return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
        }

        public String toString() {
            String str = this.src;
            String str2 = this.type;
            return sc0.i(t00.t("MoflixPlaybackResponse(src=", str, ", type=", str2, ", status="), this.status, ")");
        }

        public MoflixPlaybackResponse(String str, String str2, String str3) {
            this.src = str;
            this.type = str2;
            this.status = str3;
        }

        public /* synthetic */ MoflixPlaybackResponse(String str, String str2, String str3, int i, tp0 tp0Var) {
            this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class MoflixResponse {
        private final Episode episode;
        private final Title title;
        private final List<VideoItem> videos;

        /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
        public static final class Episode {
            private final String id;
            private final List<VideoItem> videos;

            /* JADX WARN: Multi-variable type inference failed */
            public Episode() {
                this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ Episode copy$default(Episode episode, String str, List list, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = episode.id;
                }
                if ((i & 2) != 0) {
                    list = episode.videos;
                }
                return episode.copy(str, list);
            }

            public final String component1() {
                return this.id;
            }

            public final List<VideoItem> component2() {
                return this.videos;
            }

            public final Episode copy(String str, List<VideoItem> list) {
                return new Episode(str, list);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof Episode)) {
                    return false;
                }
                Episode episode = (Episode) obj;
                return xv1.a(this.id, episode.id) && xv1.a(this.videos, episode.videos);
            }

            public final String getId() {
                return this.id;
            }

            public final List<VideoItem> getVideos() {
                return this.videos;
            }

            public int hashCode() {
                String str = this.id;
                int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
                List<VideoItem> list = this.videos;
                return iHashCode + (list != null ? list.hashCode() : 0);
            }

            public String toString() {
                return "Episode(id=" + this.id + ", videos=" + this.videos + ")";
            }

            public Episode(String str, List<VideoItem> list) {
                this.id = str;
                this.videos = list;
            }

            public /* synthetic */ Episode(String str, List list, int i, tp0 tp0Var) {
                this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : list);
            }
        }

        /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
        public static final class Title {
            private final String id;
            private final List<VideoItem> videos;

            /* JADX WARN: Multi-variable type inference failed */
            public Title() {
                this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ Title copy$default(Title title, String str, List list, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = title.id;
                }
                if ((i & 2) != 0) {
                    list = title.videos;
                }
                return title.copy(str, list);
            }

            public final String component1() {
                return this.id;
            }

            public final List<VideoItem> component2() {
                return this.videos;
            }

            public final Title copy(String str, List<VideoItem> list) {
                return new Title(str, list);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof Title)) {
                    return false;
                }
                Title title = (Title) obj;
                return xv1.a(this.id, title.id) && xv1.a(this.videos, title.videos);
            }

            public final String getId() {
                return this.id;
            }

            public final List<VideoItem> getVideos() {
                return this.videos;
            }

            public int hashCode() {
                String str = this.id;
                int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
                List<VideoItem> list = this.videos;
                return iHashCode + (list != null ? list.hashCode() : 0);
            }

            public String toString() {
                return "Title(id=" + this.id + ", videos=" + this.videos + ")";
            }

            public Title(String str, List<VideoItem> list) {
                this.id = str;
                this.videos = list;
            }

            public /* synthetic */ Title(String str, List list, int i, tp0 tp0Var) {
                this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : list);
            }
        }

        /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
        public static final class VideoItem {
            private final Integer id;
            private final String name;
            private final String playback_resolve_url;
            private final Boolean premium_locked;
            private final String src;
            private final String type;

            public VideoItem() {
                this(null, null, null, null, null, null, 63, null);
            }

            public static /* synthetic */ VideoItem copy$default(VideoItem videoItem, Integer num, String str, String str2, String str3, String str4, Boolean bool, int i, Object obj) {
                if ((i & 1) != 0) {
                    num = videoItem.id;
                }
                if ((i & 2) != 0) {
                    str = videoItem.name;
                }
                if ((i & 4) != 0) {
                    str2 = videoItem.src;
                }
                if ((i & 8) != 0) {
                    str3 = videoItem.type;
                }
                if ((i & 16) != 0) {
                    str4 = videoItem.playback_resolve_url;
                }
                if ((i & 32) != 0) {
                    bool = videoItem.premium_locked;
                }
                String str5 = str4;
                Boolean bool2 = bool;
                return videoItem.copy(num, str, str2, str3, str5, bool2);
            }

            public final Integer component1() {
                return this.id;
            }

            public final String component2() {
                return this.name;
            }

            public final String component3() {
                return this.src;
            }

            public final String component4() {
                return this.type;
            }

            public final String component5() {
                return this.playback_resolve_url;
            }

            public final Boolean component6() {
                return this.premium_locked;
            }

            public final VideoItem copy(Integer num, String str, String str2, String str3, String str4, Boolean bool) {
                return new VideoItem(num, str, str2, str3, str4, bool);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof VideoItem)) {
                    return false;
                }
                VideoItem videoItem = (VideoItem) obj;
                return xv1.a(this.id, videoItem.id) && xv1.a(this.name, videoItem.name) && xv1.a(this.src, videoItem.src) && xv1.a(this.type, videoItem.type) && xv1.a(this.playback_resolve_url, videoItem.playback_resolve_url) && xv1.a(this.premium_locked, videoItem.premium_locked);
            }

            public final Integer getId() {
                return this.id;
            }

            public final String getName() {
                return this.name;
            }

            public final String getPlayback_resolve_url() {
                return this.playback_resolve_url;
            }

            public final Boolean getPremium_locked() {
                return this.premium_locked;
            }

            public final String getSrc() {
                return this.src;
            }

            public final String getType() {
                return this.type;
            }

            public int hashCode() {
                Integer num = this.id;
                int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
                String str = this.name;
                int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
                String str2 = this.src;
                int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
                String str3 = this.type;
                int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
                String str4 = this.playback_resolve_url;
                int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
                Boolean bool = this.premium_locked;
                return iHashCode5 + (bool != null ? bool.hashCode() : 0);
            }

            public String toString() {
                Integer num = this.id;
                String str = this.name;
                String str2 = this.src;
                String str3 = this.type;
                String str4 = this.playback_resolve_url;
                Boolean bool = this.premium_locked;
                StringBuilder sb = new StringBuilder("VideoItem(id=");
                sb.append(num);
                sb.append(", name=");
                sb.append(str);
                sb.append(", src=");
                sc0.u(sb, str2, ", type=", str3, ", playback_resolve_url=");
                sb.append(str4);
                sb.append(", premium_locked=");
                sb.append(bool);
                sb.append(")");
                return sb.toString();
            }

            public VideoItem(Integer num, String str, String str2, String str3, String str4, Boolean bool) {
                this.id = num;
                this.name = str;
                this.src = str2;
                this.type = str3;
                this.playback_resolve_url = str4;
                this.premium_locked = bool;
            }

            public /* synthetic */ VideoItem(Integer num, String str, String str2, String str3, String str4, Boolean bool, int i, tp0 tp0Var) {
                this((i & 1) != 0 ? null : num, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? null : str3, (i & 16) != 0 ? null : str4, (i & 32) != 0 ? null : bool);
            }
        }

        public MoflixResponse() {
            this(null, null, null, 7, null);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ MoflixResponse copy$default(MoflixResponse moflixResponse, Title title, Episode episode, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                title = moflixResponse.title;
            }
            if ((i & 2) != 0) {
                episode = moflixResponse.episode;
            }
            if ((i & 4) != 0) {
                list = moflixResponse.videos;
            }
            return moflixResponse.copy(title, episode, list);
        }

        public final Title component1() {
            return this.title;
        }

        public final Episode component2() {
            return this.episode;
        }

        public final List<VideoItem> component3() {
            return this.videos;
        }

        public final MoflixResponse copy(Title title, Episode episode, List<VideoItem> list) {
            return new MoflixResponse(title, episode, list);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof MoflixResponse)) {
                return false;
            }
            MoflixResponse moflixResponse = (MoflixResponse) obj;
            return xv1.a(this.title, moflixResponse.title) && xv1.a(this.episode, moflixResponse.episode) && xv1.a(this.videos, moflixResponse.videos);
        }

        public final Episode getEpisode() {
            return this.episode;
        }

        public final Title getTitle() {
            return this.title;
        }

        public final List<VideoItem> getVideos() {
            return this.videos;
        }

        public int hashCode() {
            Title title = this.title;
            int iHashCode = (title == null ? 0 : title.hashCode()) * 31;
            Episode episode = this.episode;
            int iHashCode2 = (iHashCode + (episode == null ? 0 : episode.hashCode())) * 31;
            List<VideoItem> list = this.videos;
            return iHashCode2 + (list != null ? list.hashCode() : 0);
        }

        public String toString() {
            return "MoflixResponse(title=" + this.title + ", episode=" + this.episode + ", videos=" + this.videos + ")";
        }

        public MoflixResponse(Title title, Episode episode, List<VideoItem> list) {
            this.title = title;
            this.episode = episode;
            this.videos = list;
        }

        public /* synthetic */ MoflixResponse(Title title, Episode episode, List list, int i, tp0 tp0Var) {
            this((i & 1) != 0 ? null : title, (i & 2) != 0 ? null : episode, (i & 4) != 0 ? null : list);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public interface Service {
        public static final Companion Companion = Companion.$$INSTANCE;

        /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
        public static final class Companion {
            static final /* synthetic */ Companion $$INSTANCE = new Companion();
            private static final String DEFAULT_USER_AGENT = "Mozilla/5.0 (Windows NT 10.0; Win64; x64; rv:109.0) Gecko/20100101 Firefox/115.0";

            private Companion() {
            }

            public final Service build(String str) {
                r74 r74VarG = t00.g(str, "baseUrl", str);
                r74VarG.p(dj1.a());
                Object objB = r74VarG.z().b(Service.class);
                xv1.e(objB, "create(...)");
                return (Service) objB;
            }
        }

        /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
        public static final class DefaultImpls {
            public static /* synthetic */ Object getPlayback$default(Service service, String str, String str2, String str3, qj0 qj0Var, int i, Object obj) {
                if (obj != null) {
                    throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getPlayback");
                }
                if ((i & 4) != 0) {
                    str3 = VeevExtractor.DEFAULT_USER_AGENT;
                }
                return service.getPlayback(str, str2, str3, qj0Var);
            }

            public static /* synthetic */ Object getResponse$default(Service service, String str, String str2, String str3, String str4, String str5, String str6, qj0 qj0Var, int i, Object obj) {
                if (obj != null) {
                    throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getResponse");
                }
                if ((i & 4) != 0) {
                    str3 = VeevExtractor.DEFAULT_USER_AGENT;
                }
                String str7 = str3;
                if ((i & 8) != 0) {
                    str4 = "text/html,application/xhtml+xml,application/xml;q=0.9,*/*;q=0.8";
                }
                String str8 = str4;
                if ((i & 16) != 0) {
                    str5 = "en-US,en;q=0.5";
                }
                String str9 = str5;
                if ((i & 32) != 0) {
                    str6 = "keep-alive";
                }
                return service.getResponse(str, str2, str7, str8, str9, str6, qj0Var);
            }
        }

        @mg1
        Object getPlayback(@qv4 String str, @mk1("Referer") String str2, @mk1("User-Agent") String str3, qj0<? super MoflixPlaybackResponse> qj0Var);

        @mg1
        Object getResponse(@qv4 String str, @mk1("Referer") String str2, @mk1("User-Agent") String str3, @mk1("Accept") String str4, @mk1("Accept-Language") String str5, @mk1("Connection") String str6, qj0<? super MoflixResponse> qj0Var);
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.extractors.MoflixExtractor$extract$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.extractors.MoflixExtractor", f = "MoflixExtractor.kt", l = {74, 88}, m = "extract")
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
            return MoflixExtractor.this.extract(null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.extractors.MoflixExtractor$servers$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.extractors.MoflixExtractor", f = "MoflixExtractor.kt", l = {29, 45}, m = "servers")
    public static final class C00061 extends sj0 {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public C00061(qj0<? super C00061> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MoflixExtractor.this.servers(null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x009e, code lost:
    
        if (r13 == r0) goto L33;
     */
    @Override // com.streamflixreborn.streamflix.extractors.Extractor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object extract(java.lang.String r12, defpackage.qj0<? super com.streamflixreborn.streamflix.models.Video> r13) {
        /*
            r11 = this;
            boolean r0 = r13 instanceof com.streamflixreborn.streamflix.extractors.MoflixExtractor.AnonymousClass1
            if (r0 == 0) goto L14
            r0 = r13
            com.streamflixreborn.streamflix.extractors.MoflixExtractor$extract$1 r0 = (com.streamflixreborn.streamflix.extractors.MoflixExtractor.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.label = r1
        L12:
            r4 = r0
            goto L1a
        L14:
            com.streamflixreborn.streamflix.extractors.MoflixExtractor$extract$1 r0 = new com.streamflixreborn.streamflix.extractors.MoflixExtractor$extract$1
            r0.<init>(r13)
            goto L12
        L1a:
            java.lang.Object r13 = r4.result
            tk0 r0 = defpackage.tk0.R
            int r1 = r4.label
            java.lang.String r8 = ""
            r2 = 1
            r3 = 2
            if (r1 == 0) goto L3a
            if (r1 == r2) goto L36
            if (r1 != r3) goto L2e
            defpackage.o56.d(r13)
            return r13
        L2e:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r13)
            throw r12
        L36:
            defpackage.o56.d(r13)     // Catch: java.lang.Exception -> Lab
            goto La1
        L3a:
            defpackage.o56.d(r13)
            java.lang.String r13 = "/playback"
            r1 = 0
            boolean r5 = defpackage.c24.w(r12, r13, r1)
            if (r5 != 0) goto L4e
            java.lang.String r5 = ".m3u8"
            boolean r5 = defpackage.c24.w(r12, r5, r1)
            if (r5 == 0) goto L52
        L4e:
            r10 = r2
            r2 = r12
            r12 = r10
            goto L62
        L52:
            com.streamflixreborn.streamflix.extractors.Extractor$Companion r1 = com.streamflixreborn.streamflix.extractors.Extractor.Companion
            r4.label = r3
            r3 = 0
            r5 = 2
            r6 = 0
            r2 = r12
            java.lang.Object r12 = com.streamflixreborn.streamflix.extractors.Extractor.Companion.extract$default(r1, r2, r3, r4, r5, r6)
            if (r12 != r0) goto L61
            goto La0
        L61:
            return r12
        L62:
            boolean r1 = defpackage.c24.w(r2, r13, r1)
            if (r1 == 0) goto Lae
            java.lang.String r1 = "videos/"
            java.lang.String r1 = defpackage.c24.f0(r2, r1, r2)
            java.lang.String r13 = defpackage.c24.i0(r1, r13, r1)
            com.streamflixreborn.streamflix.extractors.MoflixExtractor$Service$Companion r1 = com.streamflixreborn.streamflix.extractors.MoflixExtractor.Service.Companion     // Catch: java.lang.Exception -> Lab
            java.lang.String r3 = r11.getMainUrl()     // Catch: java.lang.Exception -> Lab
            com.streamflixreborn.streamflix.extractors.MoflixExtractor$Service r1 = r1.build(r3)     // Catch: java.lang.Exception -> Lab
            java.lang.String r3 = r11.getMainUrl()     // Catch: java.lang.Exception -> Lab
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> Lab
            r5.<init>()     // Catch: java.lang.Exception -> Lab
            r5.append(r3)     // Catch: java.lang.Exception -> Lab
            java.lang.String r3 = "/watch/"
            r5.append(r3)     // Catch: java.lang.Exception -> Lab
            r5.append(r13)     // Catch: java.lang.Exception -> Lab
            java.lang.String r3 = r5.toString()     // Catch: java.lang.Exception -> Lab
            r4.label = r12     // Catch: java.lang.Exception -> Lab
            r5 = r4
            r4 = 0
            r6 = 4
            r7 = 0
            java.lang.Object r13 = com.streamflixreborn.streamflix.extractors.MoflixExtractor.Service.DefaultImpls.getPlayback$default(r1, r2, r3, r4, r5, r6, r7)     // Catch: java.lang.Exception -> Lab
            if (r13 != r0) goto La1
        La0:
            return r0
        La1:
            com.streamflixreborn.streamflix.extractors.MoflixExtractor$MoflixPlaybackResponse r13 = (com.streamflixreborn.streamflix.extractors.MoflixExtractor.MoflixPlaybackResponse) r13     // Catch: java.lang.Exception -> Lab
            java.lang.String r12 = r13.getSrc()     // Catch: java.lang.Exception -> Lab
            if (r12 != 0) goto Laa
            goto Lab
        Laa:
            r8 = r12
        Lab:
            r12 = r8
            r1 = r12
            goto Laf
        Lae:
            r1 = r2
        Laf:
            com.streamflixreborn.streamflix.models.Video r0 = new com.streamflixreborn.streamflix.models.Video
            r8 = 118(0x76, float:1.65E-43)
            r9 = 0
            r2 = 0
            r3 = 0
            java.lang.String r4 = "application/x-mpegURL"
            r5 = 0
            r6 = 0
            r7 = 0
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.streamflixreborn.streamflix.extractors.MoflixExtractor.extract(java.lang.String, qj0):java.lang.Object");
    }

    @Override // com.streamflixreborn.streamflix.extractors.Extractor
    public List<String> getAliasUrls() {
        return this.aliasUrls;
    }

    @Override // com.streamflixreborn.streamflix.extractors.Extractor
    public String getMainUrl() {
        return MStreamProvider.INSTANCE.getBaseUrl();
    }

    @Override // com.streamflixreborn.streamflix.extractors.Extractor
    public String getName() {
        return this.name;
    }

    /* JADX WARN: Code duplicated, block: B:64:0x01b0 A[PHI: r7
  0x01b0: PHI (r7v17 java.util.List<com.streamflixreborn.streamflix.extractors.MoflixExtractor$MoflixResponse$VideoItem>) = 
  (r7v16 java.util.List<com.streamflixreborn.streamflix.extractors.MoflixExtractor$MoflixResponse$VideoItem>)
  (r7v19 java.util.List<com.streamflixreborn.streamflix.extractors.MoflixExtractor$MoflixResponse$VideoItem>)
 binds: [B:57:0x019e, B:62:0x01ac] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0187, code lost:
    
        if (r2 == r3) goto L50;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object servers(com.streamflixreborn.streamflix.models.Video.Type r19, defpackage.qj0<? super java.util.List<com.streamflixreborn.streamflix.models.Video.Server>> r20) {
        /*
            Method dump skipped, instruction units count: 594
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.streamflixreborn.streamflix.extractors.MoflixExtractor.servers(com.streamflixreborn.streamflix.models.Video$Type, qj0):java.lang.Object");
    }
}
