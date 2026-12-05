package com.streamflixreborn.streamflix.extractors;

import com.streamflixreborn.streamflix.models.Video;
import defpackage.ae3;
import defpackage.dj1;
import defpackage.j21;
import defpackage.ke0;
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
import defpackage.ut2;
import defpackage.xv1;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class VidflixExtractor extends Extractor {
    private final String name = "Vidflix";
    private final String mainUrl = "https://vidflix.club";

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public interface Service {
        public static final Companion Companion = Companion.$$INSTANCE;

        /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
        public static final class Companion {
            static final /* synthetic */ Companion $$INSTANCE = new Companion();

            private Companion() {
            }

            public final Service build(String str) {
                xv1.f(str, "baseUrl");
                ut2 ut2Var = new ut2(ae3.a());
                r74 r74VarF = t00.f(str);
                r74VarF.S = ut2Var;
                r74VarF.p(dj1.a());
                Object objB = r74VarF.z().b(Service.class);
                xv1.e(objB, "create(...)");
                return (Service) objB;
            }
        }

        @mg1
        Object getVideoData(@qv4 String str, @mk1("Referer") String str2, qj0<? super Response> qj0Var);
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.extractors.VidflixExtractor$extract$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.extractors.VidflixExtractor", f = "VidflixExtractor.kt", l = {34, 38}, m = "extract")
    public static final class AnonymousClass1 extends sj0 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(qj0<? super AnonymousClass1> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return VidflixExtractor.this.extract(null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x006d, code lost:
    
        if (r12 == r1) goto L21;
     */
    @Override // com.streamflixreborn.streamflix.extractors.Extractor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object extract(java.lang.String r11, defpackage.qj0<? super com.streamflixreborn.streamflix.models.Video> r12) throws java.lang.Exception {
        /*
            r10 = this;
            boolean r0 = r12 instanceof com.streamflixreborn.streamflix.extractors.VidflixExtractor.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r12
            com.streamflixreborn.streamflix.extractors.VidflixExtractor$extract$1 r0 = (com.streamflixreborn.streamflix.extractors.VidflixExtractor.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.streamflixreborn.streamflix.extractors.VidflixExtractor$extract$1 r0 = new com.streamflixreborn.streamflix.extractors.VidflixExtractor$extract$1
            r0.<init>(r12)
        L18:
            java.lang.Object r12 = r0.result
            tk0 r1 = defpackage.tk0.R
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3a
            if (r2 == r4) goto L36
            if (r2 != r3) goto L2e
            java.lang.Object r11 = r0.L$0
            com.streamflixreborn.streamflix.extractors.VidflixExtractor$Response r11 = (com.streamflixreborn.streamflix.extractors.VidflixExtractor.Response) r11
            defpackage.o56.d(r12)
            goto L70
        L2e:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L36:
            defpackage.o56.d(r12)
            goto L59
        L3a:
            defpackage.o56.d(r12)
            com.streamflixreborn.streamflix.extractors.VidflixExtractor$Service$Companion r12 = com.streamflixreborn.streamflix.extractors.VidflixExtractor.Service.Companion
            java.lang.String r2 = r10.getMainUrl()
            com.streamflixreborn.streamflix.extractors.VidflixExtractor$Service r12 = r12.build(r2)
            java.lang.String r2 = "/"
            r5 = 0
            java.lang.String r6 = "/api/"
            java.lang.String r2 = defpackage.k24.q(r11, r6, r2, r5)
            r0.label = r4
            java.lang.Object r12 = r12.getVideoData(r11, r2, r0)
            if (r12 != r1) goto L59
            goto L6f
        L59:
            r11 = r12
            com.streamflixreborn.streamflix.extractors.VidflixExtractor$Response r11 = (com.streamflixreborn.streamflix.extractors.VidflixExtractor.Response) r11
            java.lang.String r12 = r11.getVideo_url()
            com.streamflixreborn.streamflix.extractors.RpmvidExtractor r2 = new com.streamflixreborn.streamflix.extractors.RpmvidExtractor
            r2.<init>()
            r0.L$0 = r11
            r0.label = r3
            java.lang.Object r12 = r2.extract(r12, r0)
            if (r12 != r1) goto L70
        L6f:
            return r1
        L70:
            r0 = r12
            com.streamflixreborn.streamflix.models.Video r0 = (com.streamflixreborn.streamflix.models.Video) r0
            java.util.List r11 = r11.getSubtitles()
            java.util.ArrayList r2 = new java.util.ArrayList
            r12 = 10
            int r12 = defpackage.kc0.B(r11, r12)
            r2.<init>(r12)
            java.util.Iterator r11 = r11.iterator()
        L86:
            boolean r12 = r11.hasNext()
            if (r12 == 0) goto Lab
            java.lang.Object r12 = r11.next()
            com.streamflixreborn.streamflix.extractors.VidflixExtractor$Subtitle r12 = (com.streamflixreborn.streamflix.extractors.VidflixExtractor.Subtitle) r12
            com.streamflixreborn.streamflix.models.Video$Subtitle r3 = new com.streamflixreborn.streamflix.models.Video$Subtitle
            java.lang.String r4 = r12.getLabel()
            java.lang.String r5 = r12.getUrl()
            boolean r6 = r12.getDefault()
            r8 = 8
            r9 = 0
            r7 = 0
            r3.<init>(r4, r5, r6, r7, r8, r9)
            r2.add(r3)
            goto L86
        Lab:
            r8 = 125(0x7d, float:1.75E-43)
            r9 = 0
            r1 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            com.streamflixreborn.streamflix.models.Video r11 = com.streamflixreborn.streamflix.models.Video.copy$default(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9)
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.streamflixreborn.streamflix.extractors.VidflixExtractor.extract(java.lang.String, qj0):java.lang.Object");
    }

    @Override // com.streamflixreborn.streamflix.extractors.Extractor
    public String getMainUrl() {
        return this.mainUrl;
    }

    @Override // com.streamflixreborn.streamflix.extractors.Extractor
    public String getName() {
        return this.name;
    }

    public final Video.Server server(Video.Type type) {
        String strF;
        xv1.f(type, "videoType");
        String name = getName();
        String name2 = getName();
        if (type instanceof Video.Type.Episode) {
            Video.Type.Episode episode = (Video.Type.Episode) type;
            strF = getMainUrl() + "/api/tv/" + episode.getTvShow().getId() + "/" + episode.getSeason().getNumber() + "/" + episode.getNumber();
        } else {
            if (!(type instanceof Video.Type.Movie)) {
                throw new ke0();
            }
            strF = sc0.f(getMainUrl(), "/api/movie/", ((Video.Type.Movie) type).getId());
        }
        return new Video.Server(name, name2, strF);
    }

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class Response {
        private final List<Subtitle> subtitles;
        private final String video_url;

        public Response(String str, List<Subtitle> list) {
            xv1.f(str, "video_url");
            xv1.f(list, "subtitles");
            this.video_url = str;
            this.subtitles = list;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Response copy$default(Response response, String str, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                str = response.video_url;
            }
            if ((i & 2) != 0) {
                list = response.subtitles;
            }
            return response.copy(str, list);
        }

        public final String component1() {
            return this.video_url;
        }

        public final List<Subtitle> component2() {
            return this.subtitles;
        }

        public final Response copy(String str, List<Subtitle> list) {
            xv1.f(str, "video_url");
            xv1.f(list, "subtitles");
            return new Response(str, list);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Response)) {
                return false;
            }
            Response response = (Response) obj;
            return xv1.a(this.video_url, response.video_url) && xv1.a(this.subtitles, response.subtitles);
        }

        public final List<Subtitle> getSubtitles() {
            return this.subtitles;
        }

        public final String getVideo_url() {
            return this.video_url;
        }

        public int hashCode() {
            return this.subtitles.hashCode() + (this.video_url.hashCode() * 31);
        }

        public String toString() {
            return "Response(video_url=" + this.video_url + ", subtitles=" + this.subtitles + ")";
        }

        public /* synthetic */ Response(String str, List list, int i, tp0 tp0Var) {
            this(str, (i & 2) != 0 ? j21.R : list);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class Subtitle {

        /* JADX INFO: renamed from: default, reason: not valid java name */
        private final boolean f2default;
        private final String label;
        private final String url;

        public Subtitle(String str, String str2, boolean z) {
            xv1.f(str, "label");
            xv1.f(str2, "url");
            this.label = str;
            this.url = str2;
            this.f2default = z;
        }

        public static /* synthetic */ Subtitle copy$default(Subtitle subtitle, String str, String str2, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                str = subtitle.label;
            }
            if ((i & 2) != 0) {
                str2 = subtitle.url;
            }
            if ((i & 4) != 0) {
                z = subtitle.f2default;
            }
            return subtitle.copy(str, str2, z);
        }

        public final String component1() {
            return this.label;
        }

        public final String component2() {
            return this.url;
        }

        public final boolean component3() {
            return this.f2default;
        }

        public final Subtitle copy(String str, String str2, boolean z) {
            xv1.f(str, "label");
            xv1.f(str2, "url");
            return new Subtitle(str, str2, z);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Subtitle)) {
                return false;
            }
            Subtitle subtitle = (Subtitle) obj;
            return xv1.a(this.label, subtitle.label) && xv1.a(this.url, subtitle.url) && this.f2default == subtitle.f2default;
        }

        public final boolean getDefault() {
            return this.f2default;
        }

        public final String getLabel() {
            return this.label;
        }

        public final String getUrl() {
            return this.url;
        }

        public int hashCode() {
            return Boolean.hashCode(this.f2default) + sc0.c(this.label.hashCode() * 31, 31, this.url);
        }

        public String toString() {
            String str = this.label;
            String str2 = this.url;
            return t00.q(")", t00.t("Subtitle(label=", str, ", url=", str2, ", default="), this.f2default);
        }

        public /* synthetic */ Subtitle(String str, String str2, boolean z, int i, tp0 tp0Var) {
            this(str, str2, (i & 4) != 0 ? false : z);
        }
    }
}
