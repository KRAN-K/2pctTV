package com.streamflixreborn.streamflix.providers;

import android.os.Looper;
import android.util.Log;
import com.google.mlkit.nl.translate.TranslateLanguage;
import com.streamflixreborn.streamflix.adapters.AppAdapter;
import com.streamflixreborn.streamflix.models.Category;
import com.streamflixreborn.streamflix.models.Episode;
import com.streamflixreborn.streamflix.models.Genre;
import com.streamflixreborn.streamflix.models.Movie;
import com.streamflixreborn.streamflix.models.People;
import com.streamflixreborn.streamflix.models.Season;
import com.streamflixreborn.streamflix.models.Show;
import com.streamflixreborn.streamflix.models.TvShow;
import com.streamflixreborn.streamflix.models.Video;
import com.streamflixreborn.streamflix.utils.InertiaUtils;
import com.streamflixreborn.streamflix.utils.NetworkClient;
import com.streamflixreborn.streamflix.utils.TMDb3;
import com.streamflixreborn.streamflix.utils.UserPreferences;
import com.tanasi.retrofit_jsoup.converter.JsoupConverterFactory;
import defpackage.bf1;
import defpackage.bt0;
import defpackage.bx0;
import defpackage.c11;
import defpackage.c24;
import defpackage.cd2;
import defpackage.ck3;
import defpackage.cq1;
import defpackage.cu3;
import defpackage.d76;
import defpackage.df1;
import defpackage.dj1;
import defpackage.dk3;
import defpackage.e86;
import defpackage.go2;
import defpackage.gt4;
import defpackage.i24;
import defpackage.ic0;
import defpackage.j21;
import defpackage.j24;
import defpackage.jc0;
import defpackage.jj;
import defpackage.jo2;
import defpackage.k24;
import defpackage.kc0;
import defpackage.kg3;
import defpackage.l46;
import defpackage.ls3;
import defpackage.me3;
import defpackage.mg1;
import defpackage.mk1;
import defpackage.mx2;
import defpackage.o56;
import defpackage.pu4;
import defpackage.pv1;
import defpackage.qj0;
import defpackage.qv1;
import defpackage.qw2;
import defpackage.r74;
import defpackage.rf1;
import defpackage.rn0;
import defpackage.rw1;
import defpackage.s66;
import defpackage.sc0;
import defpackage.sj0;
import defpackage.sk0;
import defpackage.t00;
import defpackage.tk0;
import defpackage.tp0;
import defpackage.tt2;
import defpackage.tw1;
import defpackage.tx2;
import defpackage.ul3;
import defpackage.ut2;
import defpackage.v54;
import defpackage.v66;
import defpackage.wl3;
import defpackage.xv1;
import java.lang.reflect.Type;
import java.security.cert.CertPathValidatorException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import javax.net.ssl.SSLHandshakeException;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class StreamingCommunityProvider implements Provider {
    private final Set<String> BLOCKED_DOMAINS;
    private final String DEFAULT_DOMAIN;
    private final int MAX_SEARCH_RESULTS;
    private String _domain;
    private final String _language;
    private StreamingCommunityService _service;
    private String _serviceDomain;
    private String _serviceLanguage;
    private final String baseUrl;
    private final go2 mutex;
    private final Map<String, Integer> totalCounts;
    private String version;

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class RedirectInterceptor implements qv1 {
        private final bf1 domainProvider;
        private final df1 onDomainChanged;

        public RedirectInterceptor(bf1 bf1Var, df1 df1Var) {
            xv1.f(bf1Var, "domainProvider");
            xv1.f(df1Var, "onDomainChanged");
            this.domainProvider = bf1Var;
            this.onDomainChanged = df1Var;
        }

        /* JADX WARN: Code duplicated, block: B:18:0x0048  */
        /* JADX WARN: Code duplicated, block: B:36:0x0098 A[EDGE_INSN: B:36:0x0098->B:32:0x0098 BREAK  A[LOOP:0: B:3:0x001a->B:31:0x0085], SYNTHETIC] */
        @Override // defpackage.qv1
        public ul3 intercept(pv1 pv1Var) {
            String strI0;
            xv1.f(pv1Var, "chain");
            kg3 kg3Var = (kg3) pv1Var;
            dk3 dk3VarB = kg3Var.e;
            ul3 ul3VarB = kg3Var.b(dk3VarB);
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            String str = (String) this.domainProvider.invoke();
            while (ul3VarB.d()) {
                String strD = ul3VarB.W.d("Location");
                if (strD == null) {
                    strD = null;
                }
                if (strD == null) {
                    break;
                }
                if (!k24.u(strD, "http", false)) {
                    cq1 cq1VarJ = dk3VarB.a.j(strD);
                    if (cq1VarJ == null) {
                        break;
                    }
                    strD = cq1VarJ.i;
                    if (linkedHashSet.add(strD)) {
                        break;
                    }
                    String strF0 = c24.f0(strD, "https://", strD);
                    strI0 = c24.i0(strF0, "/", strF0);
                    if (strI0.length() <= 0 && !strI0.equals(str) && !c24.w(strI0, "streamingcommunityz.green", false) && !c24.w(strI0, "streamingunity.club", false) && !c24.w(strI0, "streamingunity.bike", false) && !c24.w(strI0, "streamingcommunityz.buzz", false)) {
                        this.onDomainChanged.invoke(strI0);
                    }
                    ul3VarB.close();
                    ck3 ck3VarB = dk3VarB.b();
                    ck3VarB.h(strD);
                    dk3VarB = ck3VarB.b();
                    ul3VarB = kg3Var.b(dk3VarB);
                } else {
                    if (linkedHashSet.add(strD)) {
                        break;
                        break;
                    }
                    String strF1 = c24.f0(strD, "https://", strD);
                    strI0 = c24.i0(strF1, "/", strF1);
                    if (strI0.length() <= 0) {
                    }
                    ul3VarB.close();
                    ck3 ck3VarB2 = dk3VarB.b();
                    ck3VarB2.h(strD);
                    dk3VarB = ck3VarB2.b();
                    ul3VarB = kg3Var.b(dk3VarB);
                }
            }
            return ul3VarB;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class RefererInterceptor implements qv1 {
        private final String referer;

        public RefererInterceptor(String str) {
            xv1.f(str, "referer");
            this.referer = str;
        }

        @Override // defpackage.qv1
        public ul3 intercept(pv1 pv1Var) {
            xv1.f(pv1Var, "chain");
            kg3 kg3Var = (kg3) pv1Var;
            ck3 ck3VarB = kg3Var.e.b();
            ck3VarB.d("Referer", this.referer);
            return kg3Var.b(ck3VarB.b());
        }
    }

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public interface StreamingCommunityService {
        public static final Companion Companion = Companion.$$INSTANCE;
        public static final String USER_AGENT = "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/124.0.0.0 Safari/537.36";

        /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
        public static final class Actor {
            private final String id;
            private final String name;

            public Actor(String str, String str2) {
                xv1.f(str, TranslateLanguage.INDONESIAN);
                xv1.f(str2, "name");
                this.id = str;
                this.name = str2;
            }

            public static /* synthetic */ Actor copy$default(Actor actor, String str, String str2, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = actor.id;
                }
                if ((i & 2) != 0) {
                    str2 = actor.name;
                }
                return actor.copy(str, str2);
            }

            public final String component1() {
                return this.id;
            }

            public final String component2() {
                return this.name;
            }

            public final Actor copy(String str, String str2) {
                xv1.f(str, TranslateLanguage.INDONESIAN);
                xv1.f(str2, "name");
                return new Actor(str, str2);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof Actor)) {
                    return false;
                }
                Actor actor = (Actor) obj;
                return xv1.a(this.id, actor.id) && xv1.a(this.name, actor.name);
            }

            public final String getId() {
                return this.id;
            }

            public final String getName() {
                return this.name;
            }

            public int hashCode() {
                return this.name.hashCode() + (this.id.hashCode() * 31);
            }

            public String toString() {
                return cd2.B("Actor(id=", this.id, ", name=", this.name, ")");
            }
        }

        /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
        public static final class ApiArchiveRes {
            private final List<Show> titles;

            public ApiArchiveRes(List<Show> list) {
                xv1.f(list, "titles");
                this.titles = list;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ ApiArchiveRes copy$default(ApiArchiveRes apiArchiveRes, List list, int i, Object obj) {
                if ((i & 1) != 0) {
                    list = apiArchiveRes.titles;
                }
                return apiArchiveRes.copy(list);
            }

            public final List<Show> component1() {
                return this.titles;
            }

            public final ApiArchiveRes copy(List<Show> list) {
                xv1.f(list, "titles");
                return new ApiArchiveRes(list);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof ApiArchiveRes) && xv1.a(this.titles, ((ApiArchiveRes) obj).titles);
            }

            public final List<Show> getTitles() {
                return this.titles;
            }

            public int hashCode() {
                return this.titles.hashCode();
            }

            public String toString() {
                return "ApiArchiveRes(titles=" + this.titles + ")";
            }
        }

        /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
        public static final class ArchivePage {

            @ls3("current_page")
            private final Integer currentPage;
            private final List<Show> data;

            @ls3("last_page")
            private final Integer lastPage;

            public ArchivePage(List<Show> list, Integer num, Integer num2) {
                this.data = list;
                this.currentPage = num;
                this.lastPage = num2;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ ArchivePage copy$default(ArchivePage archivePage, List list, Integer num, Integer num2, int i, Object obj) {
                if ((i & 1) != 0) {
                    list = archivePage.data;
                }
                if ((i & 2) != 0) {
                    num = archivePage.currentPage;
                }
                if ((i & 4) != 0) {
                    num2 = archivePage.lastPage;
                }
                return archivePage.copy(list, num, num2);
            }

            public final List<Show> component1() {
                return this.data;
            }

            public final Integer component2() {
                return this.currentPage;
            }

            public final Integer component3() {
                return this.lastPage;
            }

            public final ArchivePage copy(List<Show> list, Integer num, Integer num2) {
                return new ArchivePage(list, num, num2);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof ArchivePage)) {
                    return false;
                }
                ArchivePage archivePage = (ArchivePage) obj;
                return xv1.a(this.data, archivePage.data) && xv1.a(this.currentPage, archivePage.currentPage) && xv1.a(this.lastPage, archivePage.lastPage);
            }

            public final Integer getCurrentPage() {
                return this.currentPage;
            }

            public final List<Show> getData() {
                return this.data;
            }

            public final Integer getLastPage() {
                return this.lastPage;
            }

            public int hashCode() {
                List<Show> list = this.data;
                int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
                Integer num = this.currentPage;
                int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
                Integer num2 = this.lastPage;
                return iHashCode2 + (num2 != null ? num2.hashCode() : 0);
            }

            public String toString() {
                return "ArchivePage(data=" + this.data + ", currentPage=" + this.currentPage + ", lastPage=" + this.lastPage + ")";
            }
        }

        /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
        public static final class ArchiveProps {
            private final ArchivePage archive;
            private final ArchivePage movies;
            private final ArchivePage titles;
            private final ArchivePage tv;

            @ls3("tv_shows")
            private final ArchivePage tvShows;

            public ArchiveProps(ArchivePage archivePage, ArchivePage archivePage2, ArchivePage archivePage3, ArchivePage archivePage4, ArchivePage archivePage5) {
                this.archive = archivePage;
                this.titles = archivePage2;
                this.movies = archivePage3;
                this.tv = archivePage4;
                this.tvShows = archivePage5;
            }

            public static /* synthetic */ ArchiveProps copy$default(ArchiveProps archiveProps, ArchivePage archivePage, ArchivePage archivePage2, ArchivePage archivePage3, ArchivePage archivePage4, ArchivePage archivePage5, int i, Object obj) {
                if ((i & 1) != 0) {
                    archivePage = archiveProps.archive;
                }
                if ((i & 2) != 0) {
                    archivePage2 = archiveProps.titles;
                }
                if ((i & 4) != 0) {
                    archivePage3 = archiveProps.movies;
                }
                if ((i & 8) != 0) {
                    archivePage4 = archiveProps.tv;
                }
                if ((i & 16) != 0) {
                    archivePage5 = archiveProps.tvShows;
                }
                ArchivePage archivePage6 = archivePage5;
                ArchivePage archivePage7 = archivePage3;
                return archiveProps.copy(archivePage, archivePage2, archivePage7, archivePage4, archivePage6);
            }

            public final ArchivePage component1() {
                return this.archive;
            }

            public final ArchivePage component2() {
                return this.titles;
            }

            public final ArchivePage component3() {
                return this.movies;
            }

            public final ArchivePage component4() {
                return this.tv;
            }

            public final ArchivePage component5() {
                return this.tvShows;
            }

            public final ArchiveProps copy(ArchivePage archivePage, ArchivePage archivePage2, ArchivePage archivePage3, ArchivePage archivePage4, ArchivePage archivePage5) {
                return new ArchiveProps(archivePage, archivePage2, archivePage3, archivePage4, archivePage5);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof ArchiveProps)) {
                    return false;
                }
                ArchiveProps archiveProps = (ArchiveProps) obj;
                return xv1.a(this.archive, archiveProps.archive) && xv1.a(this.titles, archiveProps.titles) && xv1.a(this.movies, archiveProps.movies) && xv1.a(this.tv, archiveProps.tv) && xv1.a(this.tvShows, archiveProps.tvShows);
            }

            public final ArchivePage getArchive() {
                return this.archive;
            }

            public final ArchivePage getMovies() {
                return this.movies;
            }

            public final ArchivePage getTitles() {
                return this.titles;
            }

            public final ArchivePage getTv() {
                return this.tv;
            }

            public final ArchivePage getTvShows() {
                return this.tvShows;
            }

            public int hashCode() {
                ArchivePage archivePage = this.archive;
                int iHashCode = (archivePage == null ? 0 : archivePage.hashCode()) * 31;
                ArchivePage archivePage2 = this.titles;
                int iHashCode2 = (iHashCode + (archivePage2 == null ? 0 : archivePage2.hashCode())) * 31;
                ArchivePage archivePage3 = this.movies;
                int iHashCode3 = (iHashCode2 + (archivePage3 == null ? 0 : archivePage3.hashCode())) * 31;
                ArchivePage archivePage4 = this.tv;
                int iHashCode4 = (iHashCode3 + (archivePage4 == null ? 0 : archivePage4.hashCode())) * 31;
                ArchivePage archivePage5 = this.tvShows;
                return iHashCode4 + (archivePage5 != null ? archivePage5.hashCode() : 0);
            }

            public String toString() {
                return "ArchiveProps(archive=" + this.archive + ", titles=" + this.titles + ", movies=" + this.movies + ", tv=" + this.tv + ", tvShows=" + this.tvShows + ")";
            }
        }

        /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
        public static final class ArchiveRes {
            private final ArchiveProps props;
            private final String version;

            public ArchiveRes(String str, ArchiveProps archiveProps) {
                xv1.f(str, "version");
                this.version = str;
                this.props = archiveProps;
            }

            public static /* synthetic */ ArchiveRes copy$default(ArchiveRes archiveRes, String str, ArchiveProps archiveProps, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = archiveRes.version;
                }
                if ((i & 2) != 0) {
                    archiveProps = archiveRes.props;
                }
                return archiveRes.copy(str, archiveProps);
            }

            public final String component1() {
                return this.version;
            }

            public final ArchiveProps component2() {
                return this.props;
            }

            public final ArchiveRes copy(String str, ArchiveProps archiveProps) {
                xv1.f(str, "version");
                return new ArchiveRes(str, archiveProps);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof ArchiveRes)) {
                    return false;
                }
                ArchiveRes archiveRes = (ArchiveRes) obj;
                return xv1.a(this.version, archiveRes.version) && xv1.a(this.props, archiveRes.props);
            }

            public final ArchiveProps getProps() {
                return this.props;
            }

            public final String getVersion() {
                return this.version;
            }

            public int hashCode() {
                int iHashCode = this.version.hashCode() * 31;
                ArchiveProps archiveProps = this.props;
                return iHashCode + (archiveProps == null ? 0 : archiveProps.hashCode());
            }

            public String toString() {
                return "ArchiveRes(version=" + this.version + ", props=" + this.props + ")";
            }
        }

        /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
        public static final class Companion {
            static final /* synthetic */ Companion $$INSTANCE = new Companion();
            public static final String USER_AGENT = "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/124.0.0.0 Safari/537.36";

            private Companion() {
            }

            public final StreamingCommunityService build(String str, String str2, bf1 bf1Var, df1 df1Var, String str3) {
                xv1.f(str, "baseUrl");
                xv1.f(str2, TMDb3.Params.Key.LANGUAGE);
                xv1.f(bf1Var, "domainProvider");
                xv1.f(df1Var, "onDomainChanged");
                xv1.f(str3, "lang");
                tt2 tt2VarA = NetworkClient.INSTANCE.getDefault().a();
                RefererInterceptor refererInterceptor = new RefererInterceptor(str);
                ArrayList arrayList = tt2VarA.c;
                arrayList.add(refererInterceptor);
                arrayList.add(new UserAgentInterceptor("Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/124.0.0.0 Safari/537.36", new StreamingCommunityProvider$StreamingCommunityService$Companion$build$client$1(str2)));
                arrayList.add(new RedirectInterceptor(bf1Var, df1Var));
                ut2 ut2Var = new ut2(tt2VarA);
                r74 r74Var = new r74(21);
                r74Var.w(str + str3 + "/");
                r74Var.p(JsoupConverterFactory.Companion.create());
                r74Var.p(dj1.a());
                r74Var.S = ut2Var;
                return (StreamingCommunityService) t00.i(r74Var, StreamingCommunityService.class, "create(...)");
            }

            public final StreamingCommunityService buildUnsafe(String str, String str2, String str3) {
                xv1.f(str, "baseUrl");
                xv1.f(str2, TMDb3.Params.Key.LANGUAGE);
                xv1.f(str3, "lang");
                tt2 tt2VarA = NetworkClient.INSTANCE.getTrustAll().a();
                RefererInterceptor refererInterceptor = new RefererInterceptor(str);
                ArrayList arrayList = tt2VarA.c;
                arrayList.add(refererInterceptor);
                arrayList.add(new UserAgentInterceptor("Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/124.0.0.0 Safari/537.36", new StreamingCommunityProvider$StreamingCommunityService$Companion$buildUnsafe$client$1(str2)));
                ut2 ut2Var = new ut2(tt2VarA);
                r74 r74Var = new r74(21);
                r74Var.w(str + str3 + "/");
                r74Var.p(JsoupConverterFactory.Companion.create());
                r74Var.p(dj1.a());
                r74Var.S = ut2Var;
                return (StreamingCommunityService) t00.i(r74Var, StreamingCommunityService.class, "create(...)");
            }

            public final bx0 fetchDocumentWithRedirectsAndSslFallback(String str, String str2, String str3) {
                xv1.f(str, "url");
                xv1.f(str2, "referer");
                xv1.f(str3, TMDb3.Params.Key.LANGUAGE);
                tt2 tt2VarA = NetworkClient.INSTANCE.getDefault().a();
                tt2VarA.h = true;
                tt2VarA.i = true;
                RefererInterceptor refererInterceptor = new RefererInterceptor(str2);
                ArrayList arrayList = tt2VarA.c;
                arrayList.add(refererInterceptor);
                arrayList.add(new UserAgentInterceptor("Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/124.0.0.0 Safari/537.36", new StreamingCommunityProvider$StreamingCommunityService$Companion$fetchDocumentWithRedirectsAndSslFallback$client$1(str3)));
                ut2 ut2Var = new ut2(tt2VarA);
                try {
                    ck3 ck3Var = new ck3();
                    ck3Var.h(str);
                    ck3Var.d("X-Requested-With", "XMLHttpRequest");
                    ck3Var.c();
                    ul3 ul3VarG = ut2Var.b(ck3Var.b()).g();
                    try {
                        wl3 wl3Var = ul3VarG.X;
                        bx0 bx0VarB = mx2.b(wl3Var != null ? wl3Var.q() : "", "");
                        ul3VarG.close();
                        xv1.c(bx0VarB);
                        return bx0VarB;
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            s66.a(ul3VarG, th);
                            throw th2;
                        }
                    }
                } catch (Exception unused) {
                    bx0 bx0VarB2 = mx2.b("", "");
                    xv1.c(bx0VarB2);
                    return bx0VarB2;
                }
            }
        }

        /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
        public static final class DefaultImpls {
            public static /* synthetic */ Object getArchiveApi$default(StreamingCommunityService streamingCommunityService, String str, int i, String str2, String str3, qj0 qj0Var, int i2, Object obj) {
                if (obj != null) {
                    throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getArchiveApi");
                }
                if ((i2 & 4) != 0) {
                    str2 = null;
                }
                if ((i2 & 8) != 0) {
                    str3 = null;
                }
                return streamingCommunityService.getArchiveApi(str, i, str2, str3, qj0Var);
            }

            public static /* synthetic */ Object getDetails$default(StreamingCommunityService streamingCommunityService, String str, String str2, String str3, String str4, String str5, qj0 qj0Var, int i, Object obj) {
                if (obj != null) {
                    throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getDetails");
                }
                if ((i & 2) != 0) {
                    str2 = "true";
                }
                String str6 = str2;
                if ((i & 16) != 0) {
                    str5 = "XMLHttpRequest";
                }
                return streamingCommunityService.getDetails(str, str6, str3, str4, str5, qj0Var);
            }

            public static /* synthetic */ Object getHome$default(StreamingCommunityService streamingCommunityService, String str, String str2, String str3, qj0 qj0Var, int i, Object obj) {
                if (obj != null) {
                    throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getHome");
                }
                if ((i & 1) != 0) {
                    str = "true";
                }
                if ((i & 4) != 0) {
                    str3 = "XMLHttpRequest";
                }
                return streamingCommunityService.getHome(str, str2, str3, qj0Var);
            }

            public static /* synthetic */ Object getSeasonDetails$default(StreamingCommunityService streamingCommunityService, String str, String str2, String str3, String str4, String str5, qj0 qj0Var, int i, Object obj) {
                if (obj != null) {
                    throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getSeasonDetails");
                }
                if ((i & 2) != 0) {
                    str2 = "true";
                }
                String str6 = str2;
                if ((i & 16) != 0) {
                    str5 = "XMLHttpRequest";
                }
                return streamingCommunityService.getSeasonDetails(str, str6, str3, str4, str5, qj0Var);
            }

            public static /* synthetic */ Object search$default(StreamingCommunityService streamingCommunityService, String str, int i, String str2, String str3, qj0 qj0Var, int i2, Object obj) {
                if (obj != null) {
                    throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: search");
                }
                if ((i2 & 2) != 0) {
                    i = 1;
                }
                int i3 = i;
                if ((i2 & 8) != 0) {
                    str3 = "application/json, text/plain, */*";
                }
                return streamingCommunityService.search(str, i3, str2, str3, qj0Var);
            }
        }

        /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
        public static final class Genre {
            private final String id;
            private final String name;

            public Genre(String str, String str2) {
                xv1.f(str, TranslateLanguage.INDONESIAN);
                xv1.f(str2, "name");
                this.id = str;
                this.name = str2;
            }

            public static /* synthetic */ Genre copy$default(Genre genre, String str, String str2, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = genre.id;
                }
                if ((i & 2) != 0) {
                    str2 = genre.name;
                }
                return genre.copy(str, str2);
            }

            public final String component1() {
                return this.id;
            }

            public final String component2() {
                return this.name;
            }

            public final Genre copy(String str, String str2) {
                xv1.f(str, TranslateLanguage.INDONESIAN);
                xv1.f(str2, "name");
                return new Genre(str, str2);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof Genre)) {
                    return false;
                }
                Genre genre = (Genre) obj;
                return xv1.a(this.id, genre.id) && xv1.a(this.name, genre.name);
            }

            public final String getId() {
                return this.id;
            }

            public final String getName() {
                return this.name;
            }

            public int hashCode() {
                return this.name.hashCode() + (this.id.hashCode() * 31);
            }

            public String toString() {
                return cd2.B("Genre(id=", this.id, ", name=", this.name, ")");
            }
        }

        /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
        public static final class HomeRes {
            private final Props props;
            private final String version;

            public HomeRes(String str, Props props) {
                this.version = str;
                this.props = props;
            }

            public static /* synthetic */ HomeRes copy$default(HomeRes homeRes, String str, Props props, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = homeRes.version;
                }
                if ((i & 2) != 0) {
                    props = homeRes.props;
                }
                return homeRes.copy(str, props);
            }

            public final String component1() {
                return this.version;
            }

            public final Props component2() {
                return this.props;
            }

            public final HomeRes copy(String str, Props props) {
                return new HomeRes(str, props);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof HomeRes)) {
                    return false;
                }
                HomeRes homeRes = (HomeRes) obj;
                return xv1.a(this.version, homeRes.version) && xv1.a(this.props, homeRes.props);
            }

            public final Props getProps() {
                return this.props;
            }

            public final String getVersion() {
                return this.version;
            }

            public int hashCode() {
                String str = this.version;
                int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
                Props props = this.props;
                return iHashCode + (props != null ? props.hashCode() : 0);
            }

            public String toString() {
                return "HomeRes(version=" + this.version + ", props=" + this.props + ")";
            }
        }

        /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
        public static final class Image {
            private final String filename;
            private final String type;

            public Image(String str, String str2) {
                xv1.f(str, "filename");
                xv1.f(str2, "type");
                this.filename = str;
                this.type = str2;
            }

            public static /* synthetic */ Image copy$default(Image image, String str, String str2, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = image.filename;
                }
                if ((i & 2) != 0) {
                    str2 = image.type;
                }
                return image.copy(str, str2);
            }

            public final String component1() {
                return this.filename;
            }

            public final String component2() {
                return this.type;
            }

            public final Image copy(String str, String str2) {
                xv1.f(str, "filename");
                xv1.f(str2, "type");
                return new Image(str, str2);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof Image)) {
                    return false;
                }
                Image image = (Image) obj;
                return xv1.a(this.filename, image.filename) && xv1.a(this.type, image.type);
            }

            public final String getFilename() {
                return this.filename;
            }

            public final String getType() {
                return this.type;
            }

            public int hashCode() {
                return this.type.hashCode() + (this.filename.hashCode() * 31);
            }

            public String toString() {
                return cd2.B("Image(filename=", this.filename, ", type=", this.type, ")");
            }
        }

        /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
        public static final class Props {
            private final ArchivePage archive;
            private final List<Genre> genres;

            @ls3("latest_movies")
            private final List<Show> latestMovies;

            @ls3("latest_tv_shows")
            private final List<Show> latestTvShows;
            private final ArchivePage movies;
            private final List<Slider> sliders;
            private final Show title;
            private final ArchivePage titles;

            @ls3("top_10")
            private final List<Show> top10;

            @ls3("top_10_titles")
            private final List<Show> top10Titles;

            @ls3("trending")
            private final List<Show> trending;

            @ls3("trending_titles")
            private final List<Show> trendingTitles;
            private final ArchivePage tv;

            @ls3("tv_shows")
            private final ArchivePage tvShows;

            @ls3("upcoming")
            private final List<Show> upcoming;

            @ls3("upcoming_titles")
            private final List<Show> upcomingTitles;

            public Props(List<Genre> list, List<Slider> list2, ArchivePage archivePage, ArchivePage archivePage2, ArchivePage archivePage3, ArchivePage archivePage4, ArchivePage archivePage5, List<Show> list3, List<Show> list4, List<Show> list5, List<Show> list6, List<Show> list7, List<Show> list8, List<Show> list9, List<Show> list10, Show show) {
                xv1.f(list, "genres");
                xv1.f(show, "title");
                this.genres = list;
                this.sliders = list2;
                this.archive = archivePage;
                this.titles = archivePage2;
                this.movies = archivePage3;
                this.tv = archivePage4;
                this.tvShows = archivePage5;
                this.latestMovies = list3;
                this.latestTvShows = list4;
                this.trendingTitles = list5;
                this.trending = list6;
                this.top10Titles = list7;
                this.top10 = list8;
                this.upcomingTitles = list9;
                this.upcoming = list10;
                this.title = show;
            }

            public final List<Genre> component1() {
                return this.genres;
            }

            public final List<Show> component10() {
                return this.trendingTitles;
            }

            public final List<Show> component11() {
                return this.trending;
            }

            public final List<Show> component12() {
                return this.top10Titles;
            }

            public final List<Show> component13() {
                return this.top10;
            }

            public final List<Show> component14() {
                return this.upcomingTitles;
            }

            public final List<Show> component15() {
                return this.upcoming;
            }

            public final Show component16() {
                return this.title;
            }

            public final List<Slider> component2() {
                return this.sliders;
            }

            public final ArchivePage component3() {
                return this.archive;
            }

            public final ArchivePage component4() {
                return this.titles;
            }

            public final ArchivePage component5() {
                return this.movies;
            }

            public final ArchivePage component6() {
                return this.tv;
            }

            public final ArchivePage component7() {
                return this.tvShows;
            }

            public final List<Show> component8() {
                return this.latestMovies;
            }

            public final List<Show> component9() {
                return this.latestTvShows;
            }

            public final Props copy(List<Genre> list, List<Slider> list2, ArchivePage archivePage, ArchivePage archivePage2, ArchivePage archivePage3, ArchivePage archivePage4, ArchivePage archivePage5, List<Show> list3, List<Show> list4, List<Show> list5, List<Show> list6, List<Show> list7, List<Show> list8, List<Show> list9, List<Show> list10, Show show) {
                xv1.f(list, "genres");
                xv1.f(show, "title");
                return new Props(list, list2, archivePage, archivePage2, archivePage3, archivePage4, archivePage5, list3, list4, list5, list6, list7, list8, list9, list10, show);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof Props)) {
                    return false;
                }
                Props props = (Props) obj;
                return xv1.a(this.genres, props.genres) && xv1.a(this.sliders, props.sliders) && xv1.a(this.archive, props.archive) && xv1.a(this.titles, props.titles) && xv1.a(this.movies, props.movies) && xv1.a(this.tv, props.tv) && xv1.a(this.tvShows, props.tvShows) && xv1.a(this.latestMovies, props.latestMovies) && xv1.a(this.latestTvShows, props.latestTvShows) && xv1.a(this.trendingTitles, props.trendingTitles) && xv1.a(this.trending, props.trending) && xv1.a(this.top10Titles, props.top10Titles) && xv1.a(this.top10, props.top10) && xv1.a(this.upcomingTitles, props.upcomingTitles) && xv1.a(this.upcoming, props.upcoming) && xv1.a(this.title, props.title);
            }

            public final ArchivePage getArchive() {
                return this.archive;
            }

            public final List<Genre> getGenres() {
                return this.genres;
            }

            public final List<Show> getLatestMovies() {
                return this.latestMovies;
            }

            public final List<Show> getLatestTvShows() {
                return this.latestTvShows;
            }

            public final ArchivePage getMovies() {
                return this.movies;
            }

            public final List<Slider> getSliders() {
                return this.sliders;
            }

            public final Show getTitle() {
                return this.title;
            }

            public final ArchivePage getTitles() {
                return this.titles;
            }

            public final List<Show> getTop10() {
                return this.top10;
            }

            public final List<Show> getTop10Titles() {
                return this.top10Titles;
            }

            public final List<Show> getTrending() {
                return this.trending;
            }

            public final List<Show> getTrendingTitles() {
                return this.trendingTitles;
            }

            public final ArchivePage getTv() {
                return this.tv;
            }

            public final ArchivePage getTvShows() {
                return this.tvShows;
            }

            public final List<Show> getUpcoming() {
                return this.upcoming;
            }

            public final List<Show> getUpcomingTitles() {
                return this.upcomingTitles;
            }

            public int hashCode() {
                int iHashCode = this.genres.hashCode() * 31;
                List<Slider> list = this.sliders;
                int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
                ArchivePage archivePage = this.archive;
                int iHashCode3 = (iHashCode2 + (archivePage == null ? 0 : archivePage.hashCode())) * 31;
                ArchivePage archivePage2 = this.titles;
                int iHashCode4 = (iHashCode3 + (archivePage2 == null ? 0 : archivePage2.hashCode())) * 31;
                ArchivePage archivePage3 = this.movies;
                int iHashCode5 = (iHashCode4 + (archivePage3 == null ? 0 : archivePage3.hashCode())) * 31;
                ArchivePage archivePage4 = this.tv;
                int iHashCode6 = (iHashCode5 + (archivePage4 == null ? 0 : archivePage4.hashCode())) * 31;
                ArchivePage archivePage5 = this.tvShows;
                int iHashCode7 = (iHashCode6 + (archivePage5 == null ? 0 : archivePage5.hashCode())) * 31;
                List<Show> list2 = this.latestMovies;
                int iHashCode8 = (iHashCode7 + (list2 == null ? 0 : list2.hashCode())) * 31;
                List<Show> list3 = this.latestTvShows;
                int iHashCode9 = (iHashCode8 + (list3 == null ? 0 : list3.hashCode())) * 31;
                List<Show> list4 = this.trendingTitles;
                int iHashCode10 = (iHashCode9 + (list4 == null ? 0 : list4.hashCode())) * 31;
                List<Show> list5 = this.trending;
                int iHashCode11 = (iHashCode10 + (list5 == null ? 0 : list5.hashCode())) * 31;
                List<Show> list6 = this.top10Titles;
                int iHashCode12 = (iHashCode11 + (list6 == null ? 0 : list6.hashCode())) * 31;
                List<Show> list7 = this.top10;
                int iHashCode13 = (iHashCode12 + (list7 == null ? 0 : list7.hashCode())) * 31;
                List<Show> list8 = this.upcomingTitles;
                int iHashCode14 = (iHashCode13 + (list8 == null ? 0 : list8.hashCode())) * 31;
                List<Show> list9 = this.upcoming;
                return this.title.hashCode() + ((iHashCode14 + (list9 != null ? list9.hashCode() : 0)) * 31);
            }

            public String toString() {
                return "Props(genres=" + this.genres + ", sliders=" + this.sliders + ", archive=" + this.archive + ", titles=" + this.titles + ", movies=" + this.movies + ", tv=" + this.tv + ", tvShows=" + this.tvShows + ", latestMovies=" + this.latestMovies + ", latestTvShows=" + this.latestTvShows + ", trendingTitles=" + this.trendingTitles + ", trending=" + this.trending + ", top10Titles=" + this.top10Titles + ", top10=" + this.top10 + ", upcomingTitles=" + this.upcomingTitles + ", upcoming=" + this.upcoming + ", title=" + this.title + ")";
            }
        }

        /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
        public static final class SearchRes {

            @ls3("current_page")
            private final Integer currentPage;
            private final List<Show> data;

            @ls3("last_page")
            private final Integer lastPage;

            public SearchRes(List<Show> list, Integer num, Integer num2) {
                xv1.f(list, "data");
                this.data = list;
                this.currentPage = num;
                this.lastPage = num2;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ SearchRes copy$default(SearchRes searchRes, List list, Integer num, Integer num2, int i, Object obj) {
                if ((i & 1) != 0) {
                    list = searchRes.data;
                }
                if ((i & 2) != 0) {
                    num = searchRes.currentPage;
                }
                if ((i & 4) != 0) {
                    num2 = searchRes.lastPage;
                }
                return searchRes.copy(list, num, num2);
            }

            public final List<Show> component1() {
                return this.data;
            }

            public final Integer component2() {
                return this.currentPage;
            }

            public final Integer component3() {
                return this.lastPage;
            }

            public final SearchRes copy(List<Show> list, Integer num, Integer num2) {
                xv1.f(list, "data");
                return new SearchRes(list, num, num2);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof SearchRes)) {
                    return false;
                }
                SearchRes searchRes = (SearchRes) obj;
                return xv1.a(this.data, searchRes.data) && xv1.a(this.currentPage, searchRes.currentPage) && xv1.a(this.lastPage, searchRes.lastPage);
            }

            public final Integer getCurrentPage() {
                return this.currentPage;
            }

            public final List<Show> getData() {
                return this.data;
            }

            public final Integer getLastPage() {
                return this.lastPage;
            }

            public int hashCode() {
                int iHashCode = this.data.hashCode() * 31;
                Integer num = this.currentPage;
                int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
                Integer num2 = this.lastPage;
                return iHashCode2 + (num2 != null ? num2.hashCode() : 0);
            }

            public String toString() {
                return "SearchRes(data=" + this.data + ", currentPage=" + this.currentPage + ", lastPage=" + this.lastPage + ")";
            }
        }

        /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
        public static final class Season {
            private final String name;
            private final String number;

            public Season(String str, String str2) {
                xv1.f(str, "number");
                this.number = str;
                this.name = str2;
            }

            public static /* synthetic */ Season copy$default(Season season, String str, String str2, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = season.number;
                }
                if ((i & 2) != 0) {
                    str2 = season.name;
                }
                return season.copy(str, str2);
            }

            public final String component1() {
                return this.number;
            }

            public final String component2() {
                return this.name;
            }

            public final Season copy(String str, String str2) {
                xv1.f(str, "number");
                return new Season(str, str2);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof Season)) {
                    return false;
                }
                Season season = (Season) obj;
                return xv1.a(this.number, season.number) && xv1.a(this.name, season.name);
            }

            public final String getName() {
                return this.name;
            }

            public final String getNumber() {
                return this.number;
            }

            public int hashCode() {
                int iHashCode = this.number.hashCode() * 31;
                String str = this.name;
                return iHashCode + (str == null ? 0 : str.hashCode());
            }

            public String toString() {
                return cd2.B("Season(number=", this.number, ", name=", this.name, ")");
            }
        }

        /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
        public static final class SeasonProps {
            private final SeasonPropsDetails loadedSeason;

            public SeasonProps(SeasonPropsDetails seasonPropsDetails) {
                xv1.f(seasonPropsDetails, "loadedSeason");
                this.loadedSeason = seasonPropsDetails;
            }

            public static /* synthetic */ SeasonProps copy$default(SeasonProps seasonProps, SeasonPropsDetails seasonPropsDetails, int i, Object obj) {
                if ((i & 1) != 0) {
                    seasonPropsDetails = seasonProps.loadedSeason;
                }
                return seasonProps.copy(seasonPropsDetails);
            }

            public final SeasonPropsDetails component1() {
                return this.loadedSeason;
            }

            public final SeasonProps copy(SeasonPropsDetails seasonPropsDetails) {
                xv1.f(seasonPropsDetails, "loadedSeason");
                return new SeasonProps(seasonPropsDetails);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof SeasonProps) && xv1.a(this.loadedSeason, ((SeasonProps) obj).loadedSeason);
            }

            public final SeasonPropsDetails getLoadedSeason() {
                return this.loadedSeason;
            }

            public int hashCode() {
                return this.loadedSeason.hashCode();
            }

            public String toString() {
                return "SeasonProps(loadedSeason=" + this.loadedSeason + ")";
            }
        }

        /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
        public static final class SeasonPropsDetails {
            private final List<SeasonPropsEpisodes> episodes;

            public SeasonPropsDetails(List<SeasonPropsEpisodes> list) {
                xv1.f(list, "episodes");
                this.episodes = list;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ SeasonPropsDetails copy$default(SeasonPropsDetails seasonPropsDetails, List list, int i, Object obj) {
                if ((i & 1) != 0) {
                    list = seasonPropsDetails.episodes;
                }
                return seasonPropsDetails.copy(list);
            }

            public final List<SeasonPropsEpisodes> component1() {
                return this.episodes;
            }

            public final SeasonPropsDetails copy(List<SeasonPropsEpisodes> list) {
                xv1.f(list, "episodes");
                return new SeasonPropsDetails(list);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof SeasonPropsDetails) && xv1.a(this.episodes, ((SeasonPropsDetails) obj).episodes);
            }

            public final List<SeasonPropsEpisodes> getEpisodes() {
                return this.episodes;
            }

            public int hashCode() {
                return this.episodes.hashCode();
            }

            public String toString() {
                return "SeasonPropsDetails(episodes=" + this.episodes + ")";
            }
        }

        /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
        public static final class SeasonPropsEpisodes {
            private final String id;
            private final List<Image> images;
            private final String name;
            private final String number;
            private final String plot;

            public SeasonPropsEpisodes(String str, List<Image> list, String str2, String str3, String str4) {
                xv1.f(str, TranslateLanguage.INDONESIAN);
                xv1.f(list, "images");
                xv1.f(str2, "name");
                xv1.f(str3, "number");
                this.id = str;
                this.images = list;
                this.name = str2;
                this.number = str3;
                this.plot = str4;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ SeasonPropsEpisodes copy$default(SeasonPropsEpisodes seasonPropsEpisodes, String str, List list, String str2, String str3, String str4, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = seasonPropsEpisodes.id;
                }
                if ((i & 2) != 0) {
                    list = seasonPropsEpisodes.images;
                }
                if ((i & 4) != 0) {
                    str2 = seasonPropsEpisodes.name;
                }
                if ((i & 8) != 0) {
                    str3 = seasonPropsEpisodes.number;
                }
                if ((i & 16) != 0) {
                    str4 = seasonPropsEpisodes.plot;
                }
                String str5 = str4;
                String str6 = str2;
                return seasonPropsEpisodes.copy(str, list, str6, str3, str5);
            }

            public final String component1() {
                return this.id;
            }

            public final List<Image> component2() {
                return this.images;
            }

            public final String component3() {
                return this.name;
            }

            public final String component4() {
                return this.number;
            }

            public final String component5() {
                return this.plot;
            }

            public final SeasonPropsEpisodes copy(String str, List<Image> list, String str2, String str3, String str4) {
                xv1.f(str, TranslateLanguage.INDONESIAN);
                xv1.f(list, "images");
                xv1.f(str2, "name");
                xv1.f(str3, "number");
                return new SeasonPropsEpisodes(str, list, str2, str3, str4);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof SeasonPropsEpisodes)) {
                    return false;
                }
                SeasonPropsEpisodes seasonPropsEpisodes = (SeasonPropsEpisodes) obj;
                return xv1.a(this.id, seasonPropsEpisodes.id) && xv1.a(this.images, seasonPropsEpisodes.images) && xv1.a(this.name, seasonPropsEpisodes.name) && xv1.a(this.number, seasonPropsEpisodes.number) && xv1.a(this.plot, seasonPropsEpisodes.plot);
            }

            public final String getId() {
                return this.id;
            }

            public final List<Image> getImages() {
                return this.images;
            }

            public final String getName() {
                return this.name;
            }

            public final String getNumber() {
                return this.number;
            }

            public final String getPlot() {
                return this.plot;
            }

            public int hashCode() {
                int iC = sc0.c(sc0.c(cd2.i(this.images, this.id.hashCode() * 31, 31), 31, this.name), 31, this.number);
                String str = this.plot;
                return iC + (str == null ? 0 : str.hashCode());
            }

            public String toString() {
                String str = this.id;
                List<Image> list = this.images;
                String str2 = this.name;
                String str3 = this.number;
                String str4 = this.plot;
                StringBuilder sb = new StringBuilder("SeasonPropsEpisodes(id=");
                sb.append(str);
                sb.append(", images=");
                sb.append(list);
                sb.append(", name=");
                sc0.u(sb, str2, ", number=", str3, ", plot=");
                return sc0.i(sb, str4, ")");
            }

            public /* synthetic */ SeasonPropsEpisodes(String str, List list, String str2, String str3, String str4, int i, tp0 tp0Var) {
                this(str, list, str2, str3, (i & 16) != 0 ? null : str4);
            }
        }

        /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
        public static final class SeasonRes {
            private final SeasonProps props;
            private final String version;

            public SeasonRes(String str, SeasonProps seasonProps) {
                this.version = str;
                this.props = seasonProps;
            }

            public static /* synthetic */ SeasonRes copy$default(SeasonRes seasonRes, String str, SeasonProps seasonProps, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = seasonRes.version;
                }
                if ((i & 2) != 0) {
                    seasonProps = seasonRes.props;
                }
                return seasonRes.copy(str, seasonProps);
            }

            public final String component1() {
                return this.version;
            }

            public final SeasonProps component2() {
                return this.props;
            }

            public final SeasonRes copy(String str, SeasonProps seasonProps) {
                return new SeasonRes(str, seasonProps);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof SeasonRes)) {
                    return false;
                }
                SeasonRes seasonRes = (SeasonRes) obj;
                return xv1.a(this.version, seasonRes.version) && xv1.a(this.props, seasonRes.props);
            }

            public final SeasonProps getProps() {
                return this.props;
            }

            public final String getVersion() {
                return this.version;
            }

            public int hashCode() {
                String str = this.version;
                int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
                SeasonProps seasonProps = this.props;
                return iHashCode + (seasonProps != null ? seasonProps.hashCode() : 0);
            }

            public String toString() {
                return "SeasonRes(version=" + this.version + ", props=" + this.props + ")";
            }
        }

        /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
        public static final class Show {

            @ls3("main_actors")
            private final List<Actor> actors;
            private final List<Genre> genres;
            private final String id;
            private final List<Image> images;

            @ls3("last_air_date")
            private final String lastAirDate;
            private final String name;
            private final String plot;
            private final String quality;
            private final Integer runtime;
            private final String score;
            private final List<Season> seasons;
            private final String slug;

            @ls3("tmdb_id")
            private final Integer tmdbId;
            private final List<Trailer> trailers;
            private final String type;

            public Show(String str, String str2, String str3, Integer num, String str4, String str5, List<Image> list, String str6, String str7, List<Genre> list2, List<Actor> list3, List<Trailer> list4, List<Season> list5, String str8, Integer num2) {
                xv1.f(str, TranslateLanguage.INDONESIAN);
                xv1.f(str2, "name");
                xv1.f(str3, "type");
                xv1.f(list, "images");
                xv1.f(str6, "slug");
                this.id = str;
                this.name = str2;
                this.type = str3;
                this.tmdbId = num;
                this.score = str4;
                this.lastAirDate = str5;
                this.images = list;
                this.slug = str6;
                this.plot = str7;
                this.genres = list2;
                this.actors = list3;
                this.trailers = list4;
                this.seasons = list5;
                this.quality = str8;
                this.runtime = num2;
            }

            public final String component1() {
                return this.id;
            }

            public final List<Genre> component10() {
                return this.genres;
            }

            public final List<Actor> component11() {
                return this.actors;
            }

            public final List<Trailer> component12() {
                return this.trailers;
            }

            public final List<Season> component13() {
                return this.seasons;
            }

            public final String component14() {
                return this.quality;
            }

            public final Integer component15() {
                return this.runtime;
            }

            public final String component2() {
                return this.name;
            }

            public final String component3() {
                return this.type;
            }

            public final Integer component4() {
                return this.tmdbId;
            }

            public final String component5() {
                return this.score;
            }

            public final String component6() {
                return this.lastAirDate;
            }

            public final List<Image> component7() {
                return this.images;
            }

            public final String component8() {
                return this.slug;
            }

            public final String component9() {
                return this.plot;
            }

            public final Show copy(String str, String str2, String str3, Integer num, String str4, String str5, List<Image> list, String str6, String str7, List<Genre> list2, List<Actor> list3, List<Trailer> list4, List<Season> list5, String str8, Integer num2) {
                xv1.f(str, TranslateLanguage.INDONESIAN);
                xv1.f(str2, "name");
                xv1.f(str3, "type");
                xv1.f(list, "images");
                xv1.f(str6, "slug");
                return new Show(str, str2, str3, num, str4, str5, list, str6, str7, list2, list3, list4, list5, str8, num2);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof Show)) {
                    return false;
                }
                Show show = (Show) obj;
                return xv1.a(this.id, show.id) && xv1.a(this.name, show.name) && xv1.a(this.type, show.type) && xv1.a(this.tmdbId, show.tmdbId) && xv1.a(this.score, show.score) && xv1.a(this.lastAirDate, show.lastAirDate) && xv1.a(this.images, show.images) && xv1.a(this.slug, show.slug) && xv1.a(this.plot, show.plot) && xv1.a(this.genres, show.genres) && xv1.a(this.actors, show.actors) && xv1.a(this.trailers, show.trailers) && xv1.a(this.seasons, show.seasons) && xv1.a(this.quality, show.quality) && xv1.a(this.runtime, show.runtime);
            }

            public final List<Actor> getActors() {
                return this.actors;
            }

            public final List<Genre> getGenres() {
                return this.genres;
            }

            public final String getId() {
                return this.id;
            }

            public final List<Image> getImages() {
                return this.images;
            }

            public final String getLastAirDate() {
                return this.lastAirDate;
            }

            public final String getName() {
                return this.name;
            }

            public final String getPlot() {
                return this.plot;
            }

            public final String getQuality() {
                return this.quality;
            }

            public final Integer getRuntime() {
                return this.runtime;
            }

            public final String getScore() {
                return this.score;
            }

            public final List<Season> getSeasons() {
                return this.seasons;
            }

            public final String getSlug() {
                return this.slug;
            }

            public final Integer getTmdbId() {
                return this.tmdbId;
            }

            public final List<Trailer> getTrailers() {
                return this.trailers;
            }

            public final String getType() {
                return this.type;
            }

            public int hashCode() {
                int iC = sc0.c(sc0.c(this.id.hashCode() * 31, 31, this.name), 31, this.type);
                Integer num = this.tmdbId;
                int iHashCode = (iC + (num == null ? 0 : num.hashCode())) * 31;
                String str = this.score;
                int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
                String str2 = this.lastAirDate;
                int iC2 = sc0.c(cd2.i(this.images, (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31, 31), 31, this.slug);
                String str3 = this.plot;
                int iHashCode3 = (iC2 + (str3 == null ? 0 : str3.hashCode())) * 31;
                List<Genre> list = this.genres;
                int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
                List<Actor> list2 = this.actors;
                int iHashCode5 = (iHashCode4 + (list2 == null ? 0 : list2.hashCode())) * 31;
                List<Trailer> list3 = this.trailers;
                int iHashCode6 = (iHashCode5 + (list3 == null ? 0 : list3.hashCode())) * 31;
                List<Season> list4 = this.seasons;
                int iHashCode7 = (iHashCode6 + (list4 == null ? 0 : list4.hashCode())) * 31;
                String str4 = this.quality;
                int iHashCode8 = (iHashCode7 + (str4 == null ? 0 : str4.hashCode())) * 31;
                Integer num2 = this.runtime;
                return iHashCode8 + (num2 != null ? num2.hashCode() : 0);
            }

            public String toString() {
                String str = this.id;
                String str2 = this.name;
                String str3 = this.type;
                Integer num = this.tmdbId;
                String str4 = this.score;
                String str5 = this.lastAirDate;
                List<Image> list = this.images;
                String str6 = this.slug;
                String str7 = this.plot;
                List<Genre> list2 = this.genres;
                List<Actor> list3 = this.actors;
                List<Trailer> list4 = this.trailers;
                List<Season> list5 = this.seasons;
                String str8 = this.quality;
                Integer num2 = this.runtime;
                StringBuilder sbT = t00.t("Show(id=", str, ", name=", str2, ", type=");
                sbT.append(str3);
                sbT.append(", tmdbId=");
                sbT.append(num);
                sbT.append(", score=");
                sc0.u(sbT, str4, ", lastAirDate=", str5, ", images=");
                sbT.append(list);
                sbT.append(", slug=");
                sbT.append(str6);
                sbT.append(", plot=");
                sbT.append(str7);
                sbT.append(", genres=");
                sbT.append(list2);
                sbT.append(", actors=");
                sbT.append(list3);
                sbT.append(", trailers=");
                sbT.append(list4);
                sbT.append(", seasons=");
                sbT.append(list5);
                sbT.append(", quality=");
                sbT.append(str8);
                sbT.append(", runtime=");
                sbT.append(num2);
                sbT.append(")");
                return sbT.toString();
            }
        }

        /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
        public static final class Slider {
            private final String label;
            private final String name;
            private final List<Show> titles;

            public Slider(String str, String str2, List<Show> list) {
                xv1.f(str2, "name");
                xv1.f(list, "titles");
                this.label = str;
                this.name = str2;
                this.titles = list;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ Slider copy$default(Slider slider, String str, String str2, List list, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = slider.label;
                }
                if ((i & 2) != 0) {
                    str2 = slider.name;
                }
                if ((i & 4) != 0) {
                    list = slider.titles;
                }
                return slider.copy(str, str2, list);
            }

            public final String component1() {
                return this.label;
            }

            public final String component2() {
                return this.name;
            }

            public final List<Show> component3() {
                return this.titles;
            }

            public final Slider copy(String str, String str2, List<Show> list) {
                xv1.f(str2, "name");
                xv1.f(list, "titles");
                return new Slider(str, str2, list);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof Slider)) {
                    return false;
                }
                Slider slider = (Slider) obj;
                return xv1.a(this.label, slider.label) && xv1.a(this.name, slider.name) && xv1.a(this.titles, slider.titles);
            }

            public final String getLabel() {
                return this.label;
            }

            public final String getName() {
                return this.name;
            }

            public final List<Show> getTitles() {
                return this.titles;
            }

            public int hashCode() {
                String str = this.label;
                return this.titles.hashCode() + sc0.c((str == null ? 0 : str.hashCode()) * 31, 31, this.name);
            }

            public String toString() {
                String str = this.label;
                String str2 = this.name;
                List<Show> list = this.titles;
                StringBuilder sbT = t00.t("Slider(label=", str, ", name=", str2, ", titles=");
                sbT.append(list);
                sbT.append(")");
                return sbT.toString();
            }
        }

        /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
        public static final class Trailer {

            @ls3("youtube_id")
            private final String youtubeId;

            public Trailer(String str) {
                this.youtubeId = str;
            }

            public static /* synthetic */ Trailer copy$default(Trailer trailer, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = trailer.youtubeId;
                }
                return trailer.copy(str);
            }

            public final String component1() {
                return this.youtubeId;
            }

            public final Trailer copy(String str) {
                return new Trailer(str);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof Trailer) && xv1.a(this.youtubeId, ((Trailer) obj).youtubeId);
            }

            public final String getYoutubeId() {
                return this.youtubeId;
            }

            public int hashCode() {
                String str = this.youtubeId;
                if (str == null) {
                    return 0;
                }
                return str.hashCode();
            }

            public String toString() {
                return cd2.p("Trailer(youtubeId=", this.youtubeId, ")");
            }
        }

        @mg1("/api/archive")
        Object getArchiveApi(@me3("lang") String str, @me3("offset") int i, @me3("genre[]") String str2, @me3("type") String str3, qj0<? super ApiArchiveRes> qj0Var);

        @mg1("archive")
        Object getArchiveHtml(@me3("genre[]") String str, qj0<? super bx0> qj0Var);

        @mg1("titles/{id}")
        Object getDetails(@tx2(TranslateLanguage.INDONESIAN) String str, @mk1("x-inertia") String str2, @mk1("x-inertia-version") String str3, @me3("lang") String str4, @mk1("X-Requested-With") String str5, qj0<? super HomeRes> qj0Var);

        @mg1("./")
        Object getHome(@mk1("x-inertia") String str, @mk1("x-inertia-version") String str2, @mk1("X-Requested-With") String str3, qj0<? super HomeRes> qj0Var);

        @mg1("./")
        Object getHome(qj0<? super bx0> qj0Var);

        @mg1("archive?type=movie")
        Object getMoviesHtml(qj0<? super bx0> qj0Var);

        @mg1("titles/{id}/")
        Object getSeasonDetails(@tx2(TranslateLanguage.INDONESIAN) String str, @mk1("x-inertia") String str2, @mk1("x-inertia-version") String str3, @me3("lang") String str4, @mk1("X-Requested-With") String str5, qj0<? super SeasonRes> qj0Var);

        @mg1("archive?type=tv")
        Object getTvShowsHtml(qj0<? super bx0> qj0Var);

        @mg1("search")
        Object search(@me3(encoded = true, value = "q") String str, @me3(TMDb3.Params.Key.PAGE) int i, @me3("lang") String str2, @mk1("Accept") String str3, qj0<? super SearchRes> qj0Var);
    }

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class UserAgentInterceptor implements qv1 {
        private final bf1 languageProvider;
        private final String userAgent;

        public UserAgentInterceptor(String str, bf1 bf1Var) {
            xv1.f(str, "userAgent");
            xv1.f(bf1Var, "languageProvider");
            this.userAgent = str;
            this.languageProvider = bf1Var;
        }

        @Override // defpackage.qv1
        public ul3 intercept(pv1 pv1Var) {
            xv1.f(pv1Var, "chain");
            String str = (String) this.languageProvider.invoke();
            kg3 kg3Var = (kg3) pv1Var;
            ck3 ck3VarB = kg3Var.e.b();
            ck3VarB.d("User-Agent", this.userAgent);
            ck3VarB.d("Accept-Language", xv1.a(str, TranslateLanguage.ENGLISH) ? "en-US,en;q=0.9" : "it-IT,it;q=0.9");
            ck3VarB.d("Cookie", "language=" + str);
            return kg3Var.b(ck3VarB.b());
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.StreamingCommunityProvider$ensureVersion$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.StreamingCommunityProvider", f = "StreamingCommunityProvider.kt", l = {195}, m = "ensureVersion")
    public static final class AnonymousClass1 extends sj0 {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(qj0<? super AnonymousClass1> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return StreamingCommunityProvider.this.ensureVersion(this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.StreamingCommunityProvider$getEpisodesBySeason$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.StreamingCommunityProvider", f = "StreamingCommunityProvider.kt", l = {480, 482}, m = "getEpisodesBySeason")
    public static final class C04321 extends sj0 {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C04321(qj0<? super C04321> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return StreamingCommunityProvider.this.getEpisodesBySeason(null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.StreamingCommunityProvider$getGenre$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.StreamingCommunityProvider", f = "StreamingCommunityProvider.kt", l = {509, 517}, m = "getGenre")
    public static final class C04331 extends sj0 {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public C04331(qj0<? super C04331> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return StreamingCommunityProvider.this.getGenre(null, 0, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.StreamingCommunityProvider$getHome$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.StreamingCommunityProvider", f = "StreamingCommunityProvider.kt", l = {212, 218, 222}, m = "getHome")
    public static final class C04341 extends sj0 {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C04341(qj0<? super C04341> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return StreamingCommunityProvider.this.getHome(this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.StreamingCommunityProvider$getMovie$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.StreamingCommunityProvider$getMovie$2", f = "StreamingCommunityProvider.kt", l = {402, 413}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends v54 implements rf1 {
        final /* synthetic */ String $id;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(String str, qj0<? super AnonymousClass2> qj0Var) {
            super(2, qj0Var);
            this.$id = str;
        }

        @Override // defpackage.nr
        public final qj0<pu4> create(Object obj, qj0<?> qj0Var) {
            AnonymousClass2 anonymousClass2 = StreamingCommunityProvider.this.new AnonymousClass2(this.$id, qj0Var);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // defpackage.rf1
        public final Object invoke(sk0 sk0Var, qj0<? super Movie> qj0Var) {
            return ((AnonymousClass2) create(sk0Var, qj0Var)).invokeSuspend(pu4.a);
        }

        /* JADX WARN: Code duplicated, block: B:100:0x0266  */
        /* JADX WARN: Code duplicated, block: B:103:0x0270  */
        /* JADX WARN: Code duplicated, block: B:112:0x0295  */
        /* JADX WARN: Code duplicated, block: B:120:0x02ac  */
        /* JADX WARN: Code duplicated, block: B:131:0x02e0  */
        /* JADX WARN: Code duplicated, block: B:133:0x02f4  */
        /* JADX WARN: Code duplicated, block: B:135:0x030c  */
        /* JADX WARN: Code duplicated, block: B:136:0x0313  */
        /* JADX WARN: Code duplicated, block: B:140:0x0323  */
        /* JADX WARN: Code duplicated, block: B:146:0x033a  */
        /* JADX WARN: Code duplicated, block: B:147:0x033f  */
        /* JADX WARN: Code duplicated, block: B:150:0x036c  */
        /* JADX WARN: Code duplicated, block: B:152:0x0384  */
        /* JADX WARN: Code duplicated, block: B:153:0x038b  */
        /* JADX WARN: Code duplicated, block: B:157:0x039b  */
        /* JADX WARN: Code duplicated, block: B:163:0x03b2  */
        /* JADX WARN: Code duplicated, block: B:164:0x03b7  */
        /* JADX WARN: Code duplicated, block: B:169:0x014c A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:172:0x0181 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:180:0x0282 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:183:0x02be A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:187:0x0335 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:190:0x03ad A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:31:0x00f8  */
        /* JADX WARN: Code duplicated, block: B:37:0x0108  */
        /* JADX WARN: Code duplicated, block: B:40:0x0117  */
        /* JADX WARN: Code duplicated, block: B:41:0x011e  */
        /* JADX WARN: Code duplicated, block: B:45:0x013a  */
        /* JADX WARN: Code duplicated, block: B:51:0x0151  */
        /* JADX WARN: Code duplicated, block: B:52:0x0156  */
        /* JADX WARN: Code duplicated, block: B:56:0x016b  */
        /* JADX WARN: Code duplicated, block: B:63:0x0186  */
        /* JADX WARN: Code duplicated, block: B:64:0x018b  */
        /* JADX WARN: Code duplicated, block: B:67:0x019a  */
        /* JADX WARN: Code duplicated, block: B:70:0x01af A[LOOP:2: B:68:0x01a9->B:70:0x01af, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:72:0x01d1  */
        /* JADX WARN: Code duplicated, block: B:75:0x01db  */
        /* JADX WARN: Code duplicated, block: B:78:0x01ee  */
        /* JADX WARN: Code duplicated, block: B:91:0x022b  */
        /* JADX WARN: Code duplicated, block: B:94:0x023b  */
        /* JADX WARN: Code duplicated, block: B:95:0x0242  */
        /* JADX WARN: Code duplicated, block: B:97:0x025f  */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r21v0 */
        /* JADX WARN: Type inference failed for: r21v1, types: [java.util.List] */
        /* JADX WARN: Type inference failed for: r21v2 */
        /* JADX WARN: Type inference failed for: r23v0, types: [java.util.List] */
        /* JADX WARN: Type inference failed for: r24v0, types: [java.util.List] */
        /* JADX WARN: Type inference failed for: r5v10 */
        /* JADX WARN: Type inference failed for: r5v11 */
        /* JADX WARN: Type inference failed for: r5v12, types: [java.util.ArrayList] */
        /* JADX WARN: Type inference failed for: r7v1, types: [j21] */
        /* JADX WARN: Type inference failed for: r7v2 */
        /* JADX WARN: Type inference failed for: r7v3, types: [java.util.ArrayList] */
        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) throws Throwable {
            sk0 sk0Var;
            Object objT;
            StreamingCommunityService.HomeRes homeRes;
            Object objT2;
            StreamingCommunityService.Show show;
            Movie movie;
            String name;
            String plot;
            String score;
            Double dG;
            Iterator it;
            Object next;
            StreamingCommunityService.Image image;
            String filename;
            Iterator it2;
            Object next2;
            StreamingCommunityService.Image image2;
            String filename2;
            List<StreamingCommunityService.Genre> genres;
            ?? arrayList;
            ?? r21;
            List<StreamingCommunityService.Actor> actors;
            ?? arrayList2;
            List<StreamingCommunityService.Trailer> trailers;
            String strConcat;
            StreamingCommunityService.Props props;
            List<StreamingCommunityService.Slider> sliders;
            Iterator it3;
            Object next3;
            StreamingCommunityService.Slider slider;
            List<StreamingCommunityService.Show> titles;
            StreamingCommunityProvider streamingCommunityProvider;
            Iterator it4;
            StreamingCommunityService.Show show2;
            String score2;
            Double dG2;
            Iterator it5;
            Object next4;
            StreamingCommunityService.Image image3;
            String filename3;
            AppAdapter.Item tvShow;
            String score3;
            Double dG3;
            Iterator it6;
            Object next5;
            StreamingCommunityService.Image image4;
            String filename4;
            Iterator it7;
            Object next6;
            StreamingCommunityService.Trailer trailer;
            String youtubeId;
            Iterator it8;
            Iterator it9;
            People people;
            String image5;
            List<People> cast;
            Object next7;
            ArrayList arrayList3;
            tk0 tk0Var = tk0.R;
            int i = this.label;
            if (i == 0) {
                o56.d(obj);
                sk0Var = (sk0) this.L$0;
                bt0 bt0VarA = l46.a(sk0Var, null, new StreamingCommunityProvider$getMovie$2$resDeferred$1(StreamingCommunityProvider.this, this.$id, null), 3);
                this.L$0 = sk0Var;
                this.label = 1;
                objT = bt0VarA.t(this);
                if (objT != tk0Var) {
                }
                return tk0Var;
            }
            if (i == 1) {
                sk0Var = (sk0) this.L$0;
                o56.d(obj);
                objT = obj;
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                show = (StreamingCommunityService.Show) this.L$1;
                StreamingCommunityService.HomeRes homeRes2 = (StreamingCommunityService.HomeRes) this.L$0;
                o56.d(obj);
                homeRes = homeRes2;
                objT2 = obj;
            }
            movie = (Movie) objT2;
            if (movie != null || (name = movie.getTitle()) == null) {
                name = show.getName();
            }
            String str = name;
            if (movie != null || (plot = movie.getOverview()) == null) {
                plot = show.getPlot();
            }
            String str2 = plot;
            String lastAirDate = show.getLastAirDate();
            score = show.getScore();
            if (score != null) {
                dG = i24.g(score);
            } else {
                dG = null;
            }
            String quality = show.getQuality();
            Integer runtime = show.getRuntime();
            StreamingCommunityProvider streamingCommunityProvider2 = StreamingCommunityProvider.this;
            it = show.getImages().iterator();
            do {
                if (it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!xv1.a(((StreamingCommunityService.Image) next).getType(), "poster"));
            image = (StreamingCommunityService.Image) next;
            if (image != null) {
                filename = image.getFilename();
            } else {
                filename = null;
            }
            String imageLink = streamingCommunityProvider2.getImageLink(filename);
            StreamingCommunityProvider streamingCommunityProvider3 = StreamingCommunityProvider.this;
            it2 = show.getImages().iterator();
            do {
                if (it2.hasNext()) {
                    next2 = null;
                    break;
                }
                next2 = it2.next();
            } while (!xv1.a(((StreamingCommunityService.Image) next2).getType(), "background"));
            image2 = (StreamingCommunityService.Image) next2;
            if (image2 != null) {
                filename2 = image2.getFilename();
            } else {
                filename2 = null;
            }
            String imageLink2 = streamingCommunityProvider3.getImageLink(filename2);
            genres = show.getGenres();
            arrayList = j21.R;
            if (genres != null) {
                arrayList3 = new ArrayList(kc0.B(genres, 10));
                for (StreamingCommunityService.Genre genre : genres) {
                    arrayList3.add(new Genre(genre.getId(), genre.getName(), null, 4, null));
                }
                r21 = arrayList3;
            } else {
                r21 = arrayList;
            }
            actors = show.getActors();
            if (actors != null) {
                arrayList2 = new ArrayList(kc0.B(actors, 10));
                it8 = actors.iterator();
                while (it8.hasNext()) {
                    StreamingCommunityService.Actor actor = (StreamingCommunityService.Actor) it8.next();
                    if (movie != null || (cast = movie.getCast()) == null) {
                        it9 = it8;
                        people = null;
                    } else {
                        Iterator it10 = cast.iterator();
                        while (true) {
                            if (!it10.hasNext()) {
                                it9 = it8;
                                next7 = null;
                                break;
                            }
                            next7 = it10.next();
                            it9 = it8;
                            if (k24.n(((People) next7).getName(), actor.getName())) {
                                break;
                            }
                            it8 = it9;
                        }
                        people = (People) next7;
                    }
                    String name2 = actor.getName();
                    String name3 = actor.getName();
                    if (people != null) {
                        image5 = people.getImage();
                    } else {
                        image5 = null;
                    }
                    arrayList2.add(new People(name2, name3, image5, null, null, null, null, null, 248, null));
                    it8 = it9;
                }
            } else {
                arrayList2 = arrayList;
            }
            trailers = show.getTrailers();
            if (trailers != null) {
                it7 = trailers.iterator();
                do {
                    if (it7.hasNext()) {
                        next6 = null;
                        break;
                    }
                    next6 = it7.next();
                } while (xv1.a(((StreamingCommunityService.Trailer) next6).getYoutubeId(), ""));
                trailer = (StreamingCommunityService.Trailer) next6;
                if (trailer != null || (youtubeId = trailer.getYoutubeId()) == null) {
                    strConcat = null;
                } else {
                    strConcat = "https://youtube.com/watch?v=".concat(youtubeId);
                }
            } else {
                strConcat = null;
            }
            props = homeRes.getProps();
            if (props != null && (sliders = props.getSliders()) != null) {
                it3 = sliders.iterator();
                do {
                    if (it3.hasNext()) {
                        next3 = null;
                        break;
                    }
                    next3 = it3.next();
                } while (((StreamingCommunityService.Slider) next3).getTitles().isEmpty());
                slider = (StreamingCommunityService.Slider) next3;
                if (slider != null && (titles = slider.getTitles()) != null) {
                    streamingCommunityProvider = StreamingCommunityProvider.this;
                    arrayList = new ArrayList(kc0.B(titles, 10));
                    for (it4 = titles.iterator(); it4.hasNext(); it4 = it4) {
                        show2 = (StreamingCommunityService.Show) it4.next();
                        if (xv1.a(show2.getType(), "movie")) {
                            String strF = sc0.f(show2.getId(), "-", show2.getSlug());
                            String name4 = show2.getName();
                            score3 = show2.getScore();
                            if (score3 != null) {
                                dG3 = i24.g(score3);
                            } else {
                                dG3 = null;
                            }
                            it6 = show2.getImages().iterator();
                            do {
                                if (it6.hasNext()) {
                                    next5 = null;
                                    break;
                                }
                                next5 = it6.next();
                            } while (!xv1.a(((StreamingCommunityService.Image) next5).getType(), "poster"));
                            image4 = (StreamingCommunityService.Image) next5;
                            if (image4 != null) {
                                filename4 = image4.getFilename();
                            } else {
                                filename4 = null;
                            }
                            tvShow = new Movie(strF, name4, null, null, null, null, null, dG3, streamingCommunityProvider.getImageLink(filename4), null, null, null, null, null, null, null, false, 130684, null);
                        } else {
                            String strF2 = sc0.f(show2.getId(), "-", show2.getSlug());
                            String name5 = show2.getName();
                            score2 = show2.getScore();
                            if (score2 != null) {
                                dG2 = i24.g(score2);
                            } else {
                                dG2 = null;
                            }
                            it5 = show2.getImages().iterator();
                            do {
                                if (it5.hasNext()) {
                                    next4 = null;
                                    break;
                                }
                                next4 = it5.next();
                            } while (!xv1.a(((StreamingCommunityService.Image) next4).getType(), "poster"));
                            image3 = (StreamingCommunityService.Image) next4;
                            if (image3 != null) {
                                filename3 = image3.getFilename();
                            } else {
                                filename3 = null;
                            }
                            tvShow = new TvShow(strF2, name5, null, null, null, null, null, dG2, streamingCommunityProvider.getImageLink(filename3), null, null, null, null, null, null, null, null, false, 261756, null);
                        }
                        arrayList.add(tvShow);
                    }
                }
            }
            return new Movie(this.$id, str, str2, lastAirDate, runtime, strConcat, quality, dG, imageLink, imageLink2, null, null, r21, null, arrayList2, arrayList, false, 76800, null);
            homeRes = (StreamingCommunityService.HomeRes) objT;
            if (homeRes.getProps() == null) {
                StreamingCommunityProvider.this.getTAG();
                StreamingCommunityService.Companion companion = StreamingCommunityService.Companion;
                String domain = StreamingCommunityProvider.this.getDomain();
                String lang = StreamingCommunityProvider.this.getLANG();
                String str3 = this.$id;
                StringBuilder sbT = t00.t("https://", domain, "/", lang, "/titles/");
                sbT.append(str3);
                Object objD = new jj().d(StreamingCommunityService.HomeRes.class, InertiaUtils.INSTANCE.parseInertiaData(companion.fetchDocumentWithRedirectsAndSslFallback(sbT.toString(), cd2.p("https://", StreamingCommunityProvider.this.getDomain(), "/"), StreamingCommunityProvider.this.getLanguage())).toString());
                StreamingCommunityProvider streamingCommunityProvider4 = StreamingCommunityProvider.this;
                homeRes = (StreamingCommunityService.HomeRes) objD;
                if (!xv1.a(streamingCommunityProvider4.version, homeRes.getVersion())) {
                    String version = homeRes.getVersion();
                    if (version == null) {
                        version = "";
                    }
                    streamingCommunityProvider4.version = version;
                }
            }
            StreamingCommunityService.Props props2 = homeRes.getProps();
            xv1.c(props2);
            StreamingCommunityService.Show title = props2.getTitle();
            bt0 bt0VarA2 = l46.a(sk0Var, null, new StreamingCommunityProvider$getMovie$2$tmdbMovieDeferred$1(title, StreamingCommunityProvider.this, null), 3);
            this.L$0 = homeRes;
            this.L$1 = title;
            this.label = 2;
            objT2 = bt0VarA2.t(this);
            if (objT2 != tk0Var) {
                show = title;
                movie = (Movie) objT2;
                if (movie != null) {
                    name = show.getName();
                } else {
                    name = show.getName();
                }
                String str4 = name;
                if (movie != null) {
                    plot = show.getPlot();
                } else {
                    plot = show.getPlot();
                }
                String str5 = plot;
                String lastAirDate2 = show.getLastAirDate();
                score = show.getScore();
                if (score != null) {
                    dG = i24.g(score);
                } else {
                    dG = null;
                }
                String quality2 = show.getQuality();
                Integer runtime2 = show.getRuntime();
                StreamingCommunityProvider streamingCommunityProvider5 = StreamingCommunityProvider.this;
                it = show.getImages().iterator();
                do {
                    if (it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!xv1.a(((StreamingCommunityService.Image) next).getType(), "poster"));
                image = (StreamingCommunityService.Image) next;
                if (image != null) {
                    filename = image.getFilename();
                } else {
                    filename = null;
                }
                String imageLink3 = streamingCommunityProvider5.getImageLink(filename);
                StreamingCommunityProvider streamingCommunityProvider6 = StreamingCommunityProvider.this;
                it2 = show.getImages().iterator();
                do {
                    if (it2.hasNext()) {
                        next2 = null;
                        break;
                    }
                    next2 = it2.next();
                } while (!xv1.a(((StreamingCommunityService.Image) next2).getType(), "background"));
                image2 = (StreamingCommunityService.Image) next2;
                if (image2 != null) {
                    filename2 = image2.getFilename();
                } else {
                    filename2 = null;
                }
                String imageLink4 = streamingCommunityProvider6.getImageLink(filename2);
                genres = show.getGenres();
                arrayList = j21.R;
                if (genres != null) {
                    arrayList3 = new ArrayList(kc0.B(genres, 10));
                    while (r1.hasNext()) {
                        arrayList3.add(new Genre(genre.getId(), genre.getName(), null, 4, null));
                    }
                    r21 = arrayList3;
                } else {
                    r21 = arrayList;
                }
                actors = show.getActors();
                if (actors != null) {
                    arrayList2 = new ArrayList(kc0.B(actors, 10));
                    it8 = actors.iterator();
                    while (it8.hasNext()) {
                        StreamingCommunityService.Actor actor2 = (StreamingCommunityService.Actor) it8.next();
                        if (movie != null) {
                            it9 = it8;
                            people = null;
                        } else {
                            it9 = it8;
                            people = null;
                        }
                        String name6 = actor2.getName();
                        String name7 = actor2.getName();
                        if (people != null) {
                            image5 = people.getImage();
                        } else {
                            image5 = null;
                        }
                        arrayList2.add(new People(name6, name7, image5, null, null, null, null, null, 248, null));
                        it8 = it9;
                    }
                } else {
                    arrayList2 = arrayList;
                }
                trailers = show.getTrailers();
                if (trailers != null) {
                    it7 = trailers.iterator();
                    do {
                        if (it7.hasNext()) {
                            next6 = null;
                            break;
                        }
                        next6 = it7.next();
                    } while (xv1.a(((StreamingCommunityService.Trailer) next6).getYoutubeId(), ""));
                    trailer = (StreamingCommunityService.Trailer) next6;
                    if (trailer != null) {
                        strConcat = null;
                    } else {
                        strConcat = null;
                    }
                } else {
                    strConcat = null;
                }
                props = homeRes.getProps();
                if (props != null) {
                    it3 = sliders.iterator();
                    do {
                        if (it3.hasNext()) {
                            next3 = null;
                            break;
                        }
                        next3 = it3.next();
                    } while (((StreamingCommunityService.Slider) next3).getTitles().isEmpty());
                    slider = (StreamingCommunityService.Slider) next3;
                    if (slider != null) {
                        streamingCommunityProvider = StreamingCommunityProvider.this;
                        arrayList = new ArrayList(kc0.B(titles, 10));
                        while (it4.hasNext()) {
                            show2 = (StreamingCommunityService.Show) it4.next();
                            if (xv1.a(show2.getType(), "movie")) {
                                String strF3 = sc0.f(show2.getId(), "-", show2.getSlug());
                                String name8 = show2.getName();
                                score3 = show2.getScore();
                                if (score3 != null) {
                                    dG3 = i24.g(score3);
                                } else {
                                    dG3 = null;
                                }
                                it6 = show2.getImages().iterator();
                                do {
                                    if (it6.hasNext()) {
                                        next5 = null;
                                        break;
                                    }
                                    next5 = it6.next();
                                } while (!xv1.a(((StreamingCommunityService.Image) next5).getType(), "poster"));
                                image4 = (StreamingCommunityService.Image) next5;
                                if (image4 != null) {
                                    filename4 = image4.getFilename();
                                } else {
                                    filename4 = null;
                                }
                                tvShow = new Movie(strF3, name8, null, null, null, null, null, dG3, streamingCommunityProvider.getImageLink(filename4), null, null, null, null, null, null, null, false, 130684, null);
                            } else {
                                String strF4 = sc0.f(show2.getId(), "-", show2.getSlug());
                                String name9 = show2.getName();
                                score2 = show2.getScore();
                                if (score2 != null) {
                                    dG2 = i24.g(score2);
                                } else {
                                    dG2 = null;
                                }
                                it5 = show2.getImages().iterator();
                                do {
                                    if (it5.hasNext()) {
                                        next4 = null;
                                        break;
                                    }
                                    next4 = it5.next();
                                } while (!xv1.a(((StreamingCommunityService.Image) next4).getType(), "poster"));
                                image3 = (StreamingCommunityService.Image) next4;
                                if (image3 != null) {
                                    filename3 = image3.getFilename();
                                } else {
                                    filename3 = null;
                                }
                                tvShow = new TvShow(strF4, name9, null, null, null, null, null, dG2, streamingCommunityProvider.getImageLink(filename3), null, null, null, null, null, null, null, null, false, 261756, null);
                            }
                            arrayList.add(tvShow);
                        }
                    }
                }
                return new Movie(this.$id, str4, str5, lastAirDate2, runtime2, strConcat, quality2, dG, imageLink3, imageLink4, null, null, r21, null, arrayList2, arrayList, false, 76800, null);
            }
            return tk0Var;
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.StreamingCommunityProvider$getMovies$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.StreamingCommunityProvider", f = "StreamingCommunityProvider.kt", l = {350, 353}, m = "getMovies")
    public static final class C04351 extends sj0 {
        int I$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C04351(qj0<? super C04351> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return StreamingCommunityProvider.this.getMovies(0, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.StreamingCommunityProvider$getPeople$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.StreamingCommunityProvider", f = "StreamingCommunityProvider.kt", l = {532}, m = "getPeople")
    public static final class C04361 extends sj0 {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C04361(qj0<? super C04361> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return StreamingCommunityProvider.this.getPeople(null, 0, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.StreamingCommunityProvider$getService$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.StreamingCommunityProvider", f = "StreamingCommunityProvider.kt", l = {729}, m = "getService")
    public static final class C04371 extends sj0 {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C04371(qj0<? super C04371> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return StreamingCommunityProvider.this.getService(this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.StreamingCommunityProvider$getTvShow$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.StreamingCommunityProvider$getTvShow$2", f = "StreamingCommunityProvider.kt", l = {448, 459}, m = "invokeSuspend")
    public static final class C04382 extends v54 implements rf1 {
        final /* synthetic */ String $id;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C04382(String str, qj0<? super C04382> qj0Var) {
            super(2, qj0Var);
            this.$id = str;
        }

        @Override // defpackage.nr
        public final qj0<pu4> create(Object obj, qj0<?> qj0Var) {
            C04382 c04382 = StreamingCommunityProvider.this.new C04382(this.$id, qj0Var);
            c04382.L$0 = obj;
            return c04382;
        }

        @Override // defpackage.rf1
        public final Object invoke(sk0 sk0Var, qj0<? super TvShow> qj0Var) {
            return ((C04382) create(sk0Var, qj0Var)).invokeSuspend(pu4.a);
        }

        /* JADX WARN: Code duplicated, block: B:101:0x0261  */
        /* JADX WARN: Code duplicated, block: B:104:0x026b  */
        /* JADX WARN: Code duplicated, block: B:113:0x0290  */
        /* JADX WARN: Code duplicated, block: B:169:0x03e2  */
        /* JADX WARN: Code duplicated, block: B:172:0x03ea  */
        /* JADX WARN: Code duplicated, block: B:175:0x0401  */
        /* JADX WARN: Code duplicated, block: B:177:0x0411  */
        /* JADX WARN: Code duplicated, block: B:178:0x0416  */
        /* JADX WARN: Code duplicated, block: B:193:0x045a  */
        /* JADX WARN: Code duplicated, block: B:197:0x0148 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:200:0x017b A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:209:0x027d A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:31:0x00f8  */
        /* JADX WARN: Code duplicated, block: B:37:0x0108  */
        /* JADX WARN: Code duplicated, block: B:40:0x0117  */
        /* JADX WARN: Code duplicated, block: B:41:0x011e  */
        /* JADX WARN: Code duplicated, block: B:45:0x0136  */
        /* JADX WARN: Code duplicated, block: B:51:0x014d  */
        /* JADX WARN: Code duplicated, block: B:52:0x0152  */
        /* JADX WARN: Code duplicated, block: B:56:0x0167  */
        /* JADX WARN: Code duplicated, block: B:62:0x0180  */
        /* JADX WARN: Code duplicated, block: B:63:0x0185  */
        /* JADX WARN: Code duplicated, block: B:66:0x0194  */
        /* JADX WARN: Code duplicated, block: B:69:0x01a7 A[LOOP:2: B:67:0x01a1->B:69:0x01a7, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:71:0x01c9  */
        /* JADX WARN: Code duplicated, block: B:74:0x01d1  */
        /* JADX WARN: Code duplicated, block: B:77:0x01e4  */
        /* JADX WARN: Code duplicated, block: B:90:0x0220  */
        /* JADX WARN: Code duplicated, block: B:93:0x0230  */
        /* JADX WARN: Code duplicated, block: B:94:0x0237  */
        /* JADX WARN: Code duplicated, block: B:98:0x0258  */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r22v0, types: [java.util.List] */
        /* JADX WARN: Type inference failed for: r23v0 */
        /* JADX WARN: Type inference failed for: r23v1, types: [java.util.List] */
        /* JADX WARN: Type inference failed for: r23v2 */
        /* JADX WARN: Type inference failed for: r25v0 */
        /* JADX WARN: Type inference failed for: r25v1, types: [java.util.List] */
        /* JADX WARN: Type inference failed for: r25v2 */
        /* JADX WARN: Type inference failed for: r26v0 */
        /* JADX WARN: Type inference failed for: r26v1, types: [java.util.List] */
        /* JADX WARN: Type inference failed for: r26v2 */
        /* JADX WARN: Type inference failed for: r5v10 */
        /* JADX WARN: Type inference failed for: r5v11, types: [java.util.ArrayList] */
        /* JADX WARN: Type inference failed for: r5v9, types: [j21] */
        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) throws Throwable {
            sk0 sk0Var;
            Object objT;
            StreamingCommunityService.HomeRes homeRes;
            Object objT2;
            StreamingCommunityService.Show show;
            TvShow tvShow;
            String name;
            String plot;
            String score;
            Double dG;
            Iterator it;
            Object next;
            StreamingCommunityService.Image image;
            String filename;
            Iterator it2;
            Object next2;
            StreamingCommunityService.Image image2;
            String filename2;
            List<StreamingCommunityService.Genre> genres;
            ?? arrayList;
            ?? r23;
            List<StreamingCommunityService.Actor> actors;
            ?? r25;
            List<StreamingCommunityService.Trailer> trailers;
            String strConcat;
            StreamingCommunityService.Props props;
            ?? r26;
            List<StreamingCommunityService.Season> seasons;
            String str;
            Integer numK;
            int iIndexOf;
            String poster;
            List<Season> seasons2;
            Object next3;
            List<StreamingCommunityService.Slider> sliders;
            Object next4;
            List<StreamingCommunityService.Show> titles;
            Object next5;
            AppAdapter.Item tvShow2;
            Object next6;
            Iterator it3;
            Object next7;
            StreamingCommunityService.Trailer trailer;
            String youtubeId;
            ArrayList arrayList2;
            boolean z;
            People people;
            String image3;
            List<People> cast;
            Object next8;
            ArrayList arrayList3;
            tk0 tk0Var = tk0.R;
            int i = this.label;
            boolean z2 = true;
            if (i == 0) {
                o56.d(obj);
                sk0Var = (sk0) this.L$0;
                bt0 bt0VarA = l46.a(sk0Var, null, new StreamingCommunityProvider$getTvShow$2$resDeferred$1(StreamingCommunityProvider.this, this.$id, null), 3);
                this.L$0 = sk0Var;
                this.label = 1;
                objT = bt0VarA.t(this);
                if (objT != tk0Var) {
                }
                return tk0Var;
            }
            if (i == 1) {
                sk0Var = (sk0) this.L$0;
                o56.d(obj);
                objT = obj;
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                show = (StreamingCommunityService.Show) this.L$1;
                StreamingCommunityService.HomeRes homeRes2 = (StreamingCommunityService.HomeRes) this.L$0;
                o56.d(obj);
                homeRes = homeRes2;
                objT2 = obj;
            }
            tvShow = (TvShow) objT2;
            if (tvShow != null || (name = tvShow.getTitle()) == null) {
                name = show.getName();
            }
            String str2 = name;
            if (tvShow != null || (plot = tvShow.getOverview()) == null) {
                plot = show.getPlot();
            }
            String str3 = plot;
            String lastAirDate = show.getLastAirDate();
            score = show.getScore();
            if (score != null) {
                dG = i24.g(score);
            } else {
                dG = null;
            }
            String quality = show.getQuality();
            StreamingCommunityProvider streamingCommunityProvider = StreamingCommunityProvider.this;
            it = show.getImages().iterator();
            do {
                if (it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!xv1.a(((StreamingCommunityService.Image) next).getType(), "poster"));
            image = (StreamingCommunityService.Image) next;
            if (image != null) {
                filename = image.getFilename();
            } else {
                filename = null;
            }
            String imageLink = streamingCommunityProvider.getImageLink(filename);
            StreamingCommunityProvider streamingCommunityProvider2 = StreamingCommunityProvider.this;
            it2 = show.getImages().iterator();
            do {
                if (it2.hasNext()) {
                    next2 = null;
                    break;
                }
                next2 = it2.next();
            } while (!xv1.a(((StreamingCommunityService.Image) next2).getType(), "background"));
            image2 = (StreamingCommunityService.Image) next2;
            if (image2 != null) {
                filename2 = image2.getFilename();
            } else {
                filename2 = null;
            }
            String imageLink2 = streamingCommunityProvider2.getImageLink(filename2);
            genres = show.getGenres();
            arrayList = j21.R;
            if (genres != null) {
                arrayList3 = new ArrayList(kc0.B(genres, 10));
                for (StreamingCommunityService.Genre genre : genres) {
                    arrayList3.add(new Genre(genre.getId(), genre.getName(), null, 4, null));
                }
                r23 = arrayList3;
            } else {
                r23 = arrayList;
            }
            actors = show.getActors();
            if (actors != null) {
                arrayList2 = new ArrayList(kc0.B(actors, 10));
                for (StreamingCommunityService.Actor actor : actors) {
                    if (tvShow != null || (cast = tvShow.getCast()) == null) {
                        z = z2;
                        people = null;
                    } else {
                        Iterator it4 = cast.iterator();
                        while (true) {
                            if (!it4.hasNext()) {
                                z = z2;
                                next8 = null;
                                break;
                            }
                            next8 = it4.next();
                            z = z2;
                            if (k24.n(((People) next8).getName(), actor.getName())) {
                                break;
                            }
                            z2 = z;
                        }
                        people = (People) next8;
                    }
                    String name2 = actor.getName();
                    String name3 = actor.getName();
                    if (people != null) {
                        image3 = people.getImage();
                    } else {
                        image3 = null;
                    }
                    arrayList2.add(new People(name2, name3, image3, null, null, null, null, null, 248, null));
                    z2 = z;
                }
                r25 = arrayList2;
            } else {
                r25 = arrayList;
            }
            trailers = show.getTrailers();
            if (trailers != null) {
                it3 = trailers.iterator();
                do {
                    if (it3.hasNext()) {
                        next7 = null;
                        break;
                    }
                    next7 = it3.next();
                } while (xv1.a(((StreamingCommunityService.Trailer) next7).getYoutubeId(), ""));
                trailer = (StreamingCommunityService.Trailer) next7;
                if (trailer != null || (youtubeId = trailer.getYoutubeId()) == null) {
                    strConcat = null;
                } else {
                    strConcat = "https://youtube.com/watch?v=".concat(youtubeId);
                }
            } else {
                strConcat = null;
            }
            props = homeRes.getProps();
            if (props != null || (sliders = props.getSliders()) == null) {
                r26 = arrayList;
            } else {
                Iterator it5 = sliders.iterator();
                do {
                    if (!it5.hasNext()) {
                        next4 = null;
                        break;
                    }
                    next4 = it5.next();
                } while (((StreamingCommunityService.Slider) next4).getTitles().isEmpty());
                StreamingCommunityService.Slider slider = (StreamingCommunityService.Slider) next4;
                if (slider == null || (titles = slider.getTitles()) == null) {
                    r26 = arrayList;
                } else {
                    StreamingCommunityProvider streamingCommunityProvider3 = StreamingCommunityProvider.this;
                    ArrayList arrayList4 = new ArrayList(kc0.B(titles, 10));
                    for (StreamingCommunityService.Show show2 : titles) {
                        if (xv1.a(show2.getType(), "movie")) {
                            String strF = sc0.f(show2.getId(), "-", show2.getSlug());
                            String name4 = show2.getName();
                            String score2 = show2.getScore();
                            Double dG2 = score2 != null ? i24.g(score2) : null;
                            Iterator it6 = show2.getImages().iterator();
                            do {
                                if (!it6.hasNext()) {
                                    next6 = null;
                                    break;
                                }
                                next6 = it6.next();
                            } while (!xv1.a(((StreamingCommunityService.Image) next6).getType(), "poster"));
                            StreamingCommunityService.Image image4 = (StreamingCommunityService.Image) next6;
                            tvShow2 = new Movie(strF, name4, null, null, null, null, null, dG2, streamingCommunityProvider3.getImageLink(image4 != null ? image4.getFilename() : null), null, null, null, null, null, null, null, false, 130684, null);
                        } else {
                            String strF2 = sc0.f(show2.getId(), "-", show2.getSlug());
                            String name5 = show2.getName();
                            String score3 = show2.getScore();
                            Double dG3 = score3 != null ? i24.g(score3) : null;
                            Iterator it7 = show2.getImages().iterator();
                            do {
                                if (!it7.hasNext()) {
                                    next5 = null;
                                    break;
                                }
                                next5 = it7.next();
                            } while (!xv1.a(((StreamingCommunityService.Image) next5).getType(), "poster"));
                            StreamingCommunityService.Image image5 = (StreamingCommunityService.Image) next5;
                            tvShow2 = new TvShow(strF2, name5, null, null, null, null, null, dG3, streamingCommunityProvider3.getImageLink(image5 != null ? image5.getFilename() : null), null, null, null, null, null, null, null, null, false, 261756, null);
                        }
                        arrayList4.add(tvShow2);
                    }
                    r26 = arrayList4;
                }
            }
            seasons = show.getSeasons();
            if (seasons != null) {
                str = this.$id;
                arrayList = new ArrayList(kc0.B(seasons, 10));
                for (StreamingCommunityService.Season season : seasons) {
                    numK = j24.k(season.getNumber());
                    if (numK != null) {
                        iIndexOf = numK.intValue();
                    } else {
                        iIndexOf = show.getSeasons().indexOf(season) + 1;
                    }
                    String strF3 = sc0.f(str, "/season-", season.getNumber());
                    String name6 = season.getName();
                    if (tvShow != null || (seasons2 = tvShow.getSeasons()) == null) {
                        poster = null;
                    } else {
                        Iterator it8 = seasons2.iterator();
                        do {
                            if (!it8.hasNext()) {
                                next3 = null;
                                break;
                            }
                            next3 = it8.next();
                        } while (((Season) next3).getNumber() != iIndexOf);
                        Season season2 = (Season) next3;
                        if (season2 != null) {
                            poster = season2.getPoster();
                        } else {
                            poster = null;
                        }
                    }
                    arrayList.add(new Season(strF3, iIndexOf, name6, poster, null, null, 48, null));
                }
            }
            return new TvShow(this.$id, str2, str3, lastAirDate, null, strConcat, quality, dG, imageLink, imageLink2, null, null, arrayList, r23, null, r25, r26, false, 150544, null);
            homeRes = (StreamingCommunityService.HomeRes) objT;
            if (homeRes.getProps() == null) {
                StreamingCommunityProvider.this.getTAG();
                StreamingCommunityService.Companion companion = StreamingCommunityService.Companion;
                String domain = StreamingCommunityProvider.this.getDomain();
                String lang = StreamingCommunityProvider.this.getLANG();
                String str4 = this.$id;
                StringBuilder sbT = t00.t("https://", domain, "/", lang, "/titles/");
                sbT.append(str4);
                Object objD = new jj().d(StreamingCommunityService.HomeRes.class, InertiaUtils.INSTANCE.parseInertiaData(companion.fetchDocumentWithRedirectsAndSslFallback(sbT.toString(), cd2.p("https://", StreamingCommunityProvider.this.getDomain(), "/"), StreamingCommunityProvider.this.getLanguage())).toString());
                StreamingCommunityProvider streamingCommunityProvider4 = StreamingCommunityProvider.this;
                homeRes = (StreamingCommunityService.HomeRes) objD;
                if (!xv1.a(streamingCommunityProvider4.version, homeRes.getVersion())) {
                    String version = homeRes.getVersion();
                    if (version == null) {
                        version = "";
                    }
                    streamingCommunityProvider4.version = version;
                }
            }
            StreamingCommunityService.Props props2 = homeRes.getProps();
            xv1.c(props2);
            StreamingCommunityService.Show title = props2.getTitle();
            bt0 bt0VarA2 = l46.a(sk0Var, null, new StreamingCommunityProvider$getTvShow$2$tmdbShowDeferred$1(title, StreamingCommunityProvider.this, null), 3);
            this.L$0 = homeRes;
            this.L$1 = title;
            this.label = 2;
            objT2 = bt0VarA2.t(this);
            if (objT2 != tk0Var) {
                show = title;
                tvShow = (TvShow) objT2;
                if (tvShow != null) {
                    name = show.getName();
                } else {
                    name = show.getName();
                }
                String str5 = name;
                if (tvShow != null) {
                    plot = show.getPlot();
                } else {
                    plot = show.getPlot();
                }
                String str6 = plot;
                String lastAirDate2 = show.getLastAirDate();
                score = show.getScore();
                if (score != null) {
                    dG = i24.g(score);
                } else {
                    dG = null;
                }
                String quality2 = show.getQuality();
                StreamingCommunityProvider streamingCommunityProvider5 = StreamingCommunityProvider.this;
                it = show.getImages().iterator();
                do {
                    if (it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!xv1.a(((StreamingCommunityService.Image) next).getType(), "poster"));
                image = (StreamingCommunityService.Image) next;
                if (image != null) {
                    filename = image.getFilename();
                } else {
                    filename = null;
                }
                String imageLink3 = streamingCommunityProvider5.getImageLink(filename);
                StreamingCommunityProvider streamingCommunityProvider6 = StreamingCommunityProvider.this;
                it2 = show.getImages().iterator();
                do {
                    if (it2.hasNext()) {
                        next2 = null;
                        break;
                    }
                    next2 = it2.next();
                } while (!xv1.a(((StreamingCommunityService.Image) next2).getType(), "background"));
                image2 = (StreamingCommunityService.Image) next2;
                if (image2 != null) {
                    filename2 = image2.getFilename();
                } else {
                    filename2 = null;
                }
                String imageLink4 = streamingCommunityProvider6.getImageLink(filename2);
                genres = show.getGenres();
                arrayList = j21.R;
                if (genres != null) {
                    arrayList3 = new ArrayList(kc0.B(genres, 10));
                    while (r3.hasNext()) {
                        arrayList3.add(new Genre(genre.getId(), genre.getName(), null, 4, null));
                    }
                    r23 = arrayList3;
                } else {
                    r23 = arrayList;
                }
                actors = show.getActors();
                if (actors != null) {
                    arrayList2 = new ArrayList(kc0.B(actors, 10));
                    while (r3.hasNext()) {
                        if (tvShow != null) {
                            z = z2;
                            people = null;
                        } else {
                            z = z2;
                            people = null;
                        }
                        String name7 = actor.getName();
                        String name8 = actor.getName();
                        if (people != null) {
                            image3 = people.getImage();
                        } else {
                            image3 = null;
                        }
                        arrayList2.add(new People(name7, name8, image3, null, null, null, null, null, 248, null));
                        z2 = z;
                    }
                    r25 = arrayList2;
                } else {
                    r25 = arrayList;
                }
                trailers = show.getTrailers();
                if (trailers != null) {
                    it3 = trailers.iterator();
                    do {
                        if (it3.hasNext()) {
                            next7 = null;
                            break;
                        }
                        next7 = it3.next();
                    } while (xv1.a(((StreamingCommunityService.Trailer) next7).getYoutubeId(), ""));
                    trailer = (StreamingCommunityService.Trailer) next7;
                    if (trailer != null) {
                        strConcat = null;
                    } else {
                        strConcat = null;
                    }
                } else {
                    strConcat = null;
                }
                props = homeRes.getProps();
                if (props != null) {
                    r26 = arrayList;
                } else {
                    r26 = arrayList;
                }
                seasons = show.getSeasons();
                if (seasons != null) {
                    str = this.$id;
                    arrayList = new ArrayList(kc0.B(seasons, 10));
                    while (r3.hasNext()) {
                        numK = j24.k(season.getNumber());
                        if (numK != null) {
                            iIndexOf = numK.intValue();
                        } else {
                            iIndexOf = show.getSeasons().indexOf(season) + 1;
                        }
                        String strF4 = sc0.f(str, "/season-", season.getNumber());
                        String name9 = season.getName();
                        if (tvShow != null) {
                            poster = null;
                        } else {
                            poster = null;
                        }
                        arrayList.add(new Season(strF4, iIndexOf, name9, poster, null, null, 48, null));
                    }
                }
                return new TvShow(this.$id, str5, str6, lastAirDate2, null, strConcat, quality2, dG, imageLink3, imageLink4, null, null, arrayList, r23, null, r25, r26, false, 150544, null);
            }
            return tk0Var;
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.StreamingCommunityProvider$getTvShows$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.StreamingCommunityProvider", f = "StreamingCommunityProvider.kt", l = {369, 372}, m = "getTvShows")
    public static final class C04391 extends sj0 {
        int I$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C04391(qj0<? super C04391> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return StreamingCommunityProvider.this.getTvShows(0, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.StreamingCommunityProvider$getVideo$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.StreamingCommunityProvider", f = "StreamingCommunityProvider.kt", l = {577, 584}, m = "getVideo")
    public static final class C04401 extends sj0 {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C04401(qj0<? super C04401> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return StreamingCommunityProvider.this.getVideo(null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.StreamingCommunityProvider$rebuildService$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.StreamingCommunityProvider", f = "StreamingCommunityProvider.kt", l = {729}, m = "rebuildService")
    public static final class C04411 extends sj0 {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C04411(qj0<? super C04411> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return StreamingCommunityProvider.this.rebuildService(null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.StreamingCommunityProvider$search$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.StreamingCommunityProvider", f = "StreamingCommunityProvider.kt", l = {309, 311, 313, 319}, m = "search")
    public static final class C04421 extends sj0 {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C04421(qj0<? super C04421> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return StreamingCommunityProvider.this.search(null, 0, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.StreamingCommunityProvider$withSslFallback$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.StreamingCommunityProvider", f = "StreamingCommunityProvider.kt", l = {174, 174, 729, 186, 186}, m = "withSslFallback")
    public static final class C04431<T> extends sj0 {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C04431(qj0<? super C04431> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return StreamingCommunityProvider.this.withSslFallback(null, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public StreamingCommunityProvider() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object ensureVersion(qj0<? super String> qj0Var) throws Exception {
        AnonymousClass1 anonymousClass1;
        InertiaUtils inertiaUtils;
        StreamingCommunityProvider streamingCommunityProvider;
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
        Object obj = anonymousClass1.result;
        tk0 tk0Var = tk0.R;
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            o56.d(obj);
            String str = this.version;
            if (str != null) {
                if (str.length() <= 0) {
                    str = null;
                }
                if (str != null) {
                    return str;
                }
            }
            InertiaUtils inertiaUtils2 = InertiaUtils.INSTANCE;
            StreamingCommunityProvider$ensureVersion$json$1 streamingCommunityProvider$ensureVersion$json$1 = new StreamingCommunityProvider$ensureVersion$json$1(null);
            anonymousClass1.L$0 = this;
            anonymousClass1.L$1 = inertiaUtils2;
            anonymousClass1.label = 1;
            Object objWithSslFallback = withSslFallback(streamingCommunityProvider$ensureVersion$json$1, anonymousClass1);
            if (objWithSslFallback == tk0Var) {
                return tk0Var;
            }
            inertiaUtils = inertiaUtils2;
            obj = objWithSslFallback;
            streamingCommunityProvider = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            inertiaUtils = (InertiaUtils) anonymousClass1.L$1;
            streamingCommunityProvider = (StreamingCommunityProvider) anonymousClass1.L$0;
            o56.d(obj);
        }
        String version = ((StreamingCommunityService.HomeRes) new jj().d(StreamingCommunityService.HomeRes.class, inertiaUtils.parseInertiaData((bx0) obj).toString())).getVersion();
        if (version == null) {
            version = "";
        }
        streamingCommunityProvider.version = version;
        return version;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getDomain() {
        String str = this._domain;
        if (str != null && str.length() != 0) {
            String str2 = this._domain;
            xv1.c(str2);
            return str2;
        }
        String streamingcommunityDomain = UserPreferences.INSTANCE.getStreamingcommunityDomain();
        if (streamingcommunityDomain == null || streamingcommunityDomain.length() == 0) {
            if (streamingcommunityDomain != null && streamingcommunityDomain.length() != 0) {
                UserPreferences.INSTANCE.setStreamingcommunityDomain(this.DEFAULT_DOMAIN);
            }
            this._domain = this.DEFAULT_DOMAIN;
        } else {
            Set<String> set = this.BLOCKED_DOMAINS;
            if (set == null || !set.isEmpty()) {
                Iterator<T> it = set.iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (c24.w(streamingcommunityDomain, (String) it.next(), false)) {
                            if (streamingcommunityDomain != null) {
                                UserPreferences.INSTANCE.setStreamingcommunityDomain(this.DEFAULT_DOMAIN);
                            }
                            this._domain = this.DEFAULT_DOMAIN;
                        }
                    }
                }
            }
            this._domain = streamingcommunityDomain;
        }
        String str3 = this._domain;
        xv1.c(str3);
        return str3;
    }

    private static final List<Show> getHome$mapTitles(StreamingCommunityProvider streamingCommunityProvider, List<StreamingCommunityService.Show> list) {
        Object next;
        Object next2;
        AppAdapter.Item tvShow;
        Object next3;
        Object next4;
        ArrayList arrayList = new ArrayList(kc0.B(list, 10));
        for (StreamingCommunityService.Show show : list) {
            if (xv1.a(show.getType(), "movie")) {
                String strF = sc0.f(show.getId(), "-", show.getSlug());
                String name = show.getName();
                String lastAirDate = show.getLastAirDate();
                String score = show.getScore();
                Double dG = score != null ? i24.g(score) : null;
                Iterator<T> it = show.getImages().iterator();
                do {
                    if (!it.hasNext()) {
                        next3 = null;
                        break;
                    }
                    next3 = it.next();
                } while (!xv1.a(((StreamingCommunityService.Image) next3).getType(), "poster"));
                StreamingCommunityService.Image image = (StreamingCommunityService.Image) next3;
                String imageLink = streamingCommunityProvider.getImageLink(image != null ? image.getFilename() : null);
                Iterator<T> it2 = show.getImages().iterator();
                do {
                    if (!it2.hasNext()) {
                        next4 = null;
                        break;
                    }
                    next4 = it2.next();
                } while (!xv1.a(((StreamingCommunityService.Image) next4).getType(), "background"));
                StreamingCommunityService.Image image2 = (StreamingCommunityService.Image) next4;
                tvShow = new Movie(strF, name, null, lastAirDate, null, null, null, dG, imageLink, streamingCommunityProvider.getImageLink(image2 != null ? image2.getFilename() : null), null, null, null, null, null, null, false, 130164, null);
            } else {
                String strF2 = sc0.f(show.getId(), "-", show.getSlug());
                String name2 = show.getName();
                String lastAirDate2 = show.getLastAirDate();
                String score2 = show.getScore();
                Double dG2 = score2 != null ? i24.g(score2) : null;
                Iterator<T> it3 = show.getImages().iterator();
                do {
                    if (!it3.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it3.next();
                } while (!xv1.a(((StreamingCommunityService.Image) next).getType(), "poster"));
                StreamingCommunityService.Image image3 = (StreamingCommunityService.Image) next;
                String imageLink2 = streamingCommunityProvider.getImageLink(image3 != null ? image3.getFilename() : null);
                Iterator<T> it4 = show.getImages().iterator();
                do {
                    if (!it4.hasNext()) {
                        next2 = null;
                        break;
                    }
                    next2 = it4.next();
                } while (!xv1.a(((StreamingCommunityService.Image) next2).getType(), "background"));
                StreamingCommunityService.Image image4 = (StreamingCommunityService.Image) next2;
                tvShow = new TvShow(strF2, name2, null, lastAirDate2, null, null, null, dG2, imageLink2, streamingCommunityProvider.getImageLink(image4 != null ? image4.getFilename() : null), null, null, null, null, null, null, null, false, 261236, null);
            }
            arrayList.add(tvShow);
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getImageLink(String str) {
        if (str == null || str.length() == 0) {
            return null;
        }
        return sc0.g("https://cdn.", getDomain(), "/images/", str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getLANG() {
        return xv1.a(getLanguage(), TranslateLanguage.ENGLISH) ? TranslateLanguage.ENGLISH : TranslateLanguage.ITALIAN;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object getService(qj0<? super StreamingCommunityService> qj0Var) {
        C04371 c04371;
        StreamingCommunityProvider streamingCommunityProvider;
        go2 go2Var;
        if (qj0Var instanceof C04371) {
            c04371 = (C04371) qj0Var;
            int i = c04371.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c04371.label = i - Integer.MIN_VALUE;
            } else {
                c04371 = new C04371(qj0Var);
            }
        } else {
            c04371 = new C04371(qj0Var);
        }
        Object obj = c04371.result;
        tk0 tk0Var = tk0.R;
        int i2 = c04371.label;
        if (i2 == 0) {
            o56.d(obj);
            go2 go2Var2 = this.mutex;
            c04371.L$0 = this;
            c04371.L$1 = go2Var2;
            c04371.label = 1;
            jo2 jo2Var = (jo2) go2Var2;
            if (jo2Var.d(c04371) == tk0Var) {
                return tk0Var;
            }
            streamingCommunityProvider = this;
            go2Var = jo2Var;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            go2Var = (go2) c04371.L$1;
            streamingCommunityProvider = (StreamingCommunityProvider) c04371.L$0;
            o56.d(obj);
        }
        try {
            String language = streamingCommunityProvider.getLanguage();
            String domain = streamingCommunityProvider.getDomain();
            if (streamingCommunityProvider._service == null || !xv1.a(streamingCommunityProvider._serviceLanguage, language) || !xv1.a(streamingCommunityProvider._serviceDomain, domain)) {
                streamingCommunityProvider.getTAG();
                String strResolveFinalBaseUrl = streamingCommunityProvider.resolveFinalBaseUrl("https://" + domain + "/");
                String strF0 = c24.f0(strResolveFinalBaseUrl, "https://", strResolveFinalBaseUrl);
                String strI0 = c24.i0(strF0, "/", strF0);
                streamingCommunityProvider._serviceLanguage = language;
                streamingCommunityProvider._serviceDomain = strI0;
                streamingCommunityProvider._domain = strI0;
                streamingCommunityProvider._service = StreamingCommunityService.Companion.build(strResolveFinalBaseUrl, language, new StreamingCommunityProvider$getService$2$1(streamingCommunityProvider), new StreamingCommunityProvider$getService$2$2(streamingCommunityProvider), streamingCommunityProvider.getLANG());
            }
            StreamingCommunityService streamingCommunityService = streamingCommunityProvider._service;
            xv1.c(streamingCommunityService);
            return streamingCommunityService;
        } finally {
            ((jo2) go2Var).e(null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getTAG() {
        return cd2.p("SCProviderDebug[", getLANG(), "]");
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0078 A[PHI: r0
  0x0078: PHI (r0v14 java.util.List<com.streamflixreborn.streamflix.providers.StreamingCommunityProvider$StreamingCommunityService$Show>) = 
  (r0v4 java.util.List<com.streamflixreborn.streamflix.providers.StreamingCommunityProvider$StreamingCommunityService$Show>)
  (r0v7 java.util.List<com.streamflixreborn.streamflix.providers.StreamingCommunityProvider$StreamingCommunityService$Show>)
  (r0v10 java.util.List<com.streamflixreborn.streamflix.providers.StreamingCommunityProvider$StreamingCommunityService$Show>)
  (r0v15 java.util.List<com.streamflixreborn.streamflix.providers.StreamingCommunityProvider$StreamingCommunityService$Show>)
 binds: [B:39:0x0086, B:44:0x0094, B:49:0x00a2, B:32:0x0075] A[DONT_GENERATE, DONT_INLINE]] */
    private final List<StreamingCommunityService.Show> getTitlesFromInertiaJson(tw1 tw1Var) {
        StreamingCommunityService.ArchiveRes archiveRes;
        StreamingCommunityService.ArchiveProps props;
        List<StreamingCommunityService.Show> data;
        String version;
        String string;
        jj jjVar = new jj();
        Type type = new gt4() { // from class: com.streamflixreborn.streamflix.providers.StreamingCommunityProvider$getTitlesFromInertiaJson$showListType$1
        }.getType();
        xv1.e(type, "getType(...)");
        tw1 tw1VarT = tw1Var.t("props");
        j21 j21Var = j21.R;
        if (tw1VarT != null) {
            if (!tw1VarT.a.containsKey("titles") || tw1VarT.s("titles") == null) {
                List<StreamingCommunityService.Show> data2 = null;
                try {
                    archiveRes = (StreamingCommunityService.ArchiveRes) jjVar.d(StreamingCommunityService.ArchiveRes.class, tw1Var.toString());
                } catch (Exception unused) {
                    archiveRes = null;
                }
                if (archiveRes != null && (version = archiveRes.getVersion()) != null) {
                    this.version = version;
                }
                if (archiveRes == null || (props = archiveRes.getProps()) == null) {
                    return j21Var;
                }
                StreamingCommunityService.ArchivePage archive = props.getArchive();
                if (archive == null || (data = archive.getData()) == null) {
                    StreamingCommunityService.ArchivePage titles = props.getTitles();
                    data = titles != null ? titles.getData() : null;
                    if (data != null) {
                        data2 = data;
                    } else {
                        StreamingCommunityService.ArchivePage movies = props.getMovies();
                        data = movies != null ? movies.getData() : null;
                        if (data != null) {
                            data2 = data;
                        } else {
                            StreamingCommunityService.ArchivePage tv = props.getTv();
                            data = tv != null ? tv.getData() : null;
                            if (data == null) {
                                StreamingCommunityService.ArchivePage tvShows = props.getTvShows();
                                if (tvShows != null) {
                                    data2 = tvShows.getData();
                                }
                            } else {
                                data2 = data;
                            }
                        }
                    }
                } else {
                    data2 = data;
                }
                return data2 == null ? j21Var : data2;
            }
            rw1 rw1VarS = tw1VarT.s("titles");
            if (rw1VarS == null || (string = rw1VarS.toString()) == null) {
                string = "[]";
            }
            List<StreamingCommunityService.Show> list = (List) jjVar.e(string, gt4.get(type));
            if (list != null) {
                return list;
            }
        }
        return j21Var;
    }

    private final void invalidateService() {
        this._service = null;
        this._serviceLanguage = null;
        this._serviceDomain = null;
        this.version = "";
    }

    public static /* synthetic */ Object rebuildService$default(StreamingCommunityProvider streamingCommunityProvider, String str, qj0 qj0Var, int i, Object obj) {
        if ((i & 1) != 0) {
            str = streamingCommunityProvider.getDomain();
        }
        return streamingCommunityProvider.rebuildService(str, qj0Var);
    }

    private final String resolveFinalBaseUrl(String str) {
        if (xv1.a(Looper.myLooper(), Looper.getMainLooper())) {
            return str;
        }
        try {
            tt2 tt2VarA = NetworkClient.INSTANCE.getDefault().a();
            ArrayList arrayList = tt2VarA.c;
            tt2VarA.h = true;
            tt2VarA.i = true;
            arrayList.add(new RefererInterceptor(str));
            arrayList.add(new UserAgentInterceptor("Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/124.0.0.0 Safari/537.36", new StreamingCommunityProvider$resolveFinalBaseUrl$client$1(this)));
            ut2 ut2Var = new ut2(tt2VarA);
            ck3 ck3Var = new ck3();
            ck3Var.h(str);
            ck3Var.c();
            ul3 ul3VarG = ut2Var.b(ck3Var.b()).g();
            try {
                cq1 cq1Var = ul3VarG.R.a;
                String str2 = cq1Var.a + "://" + cq1Var.d + "/";
                ul3VarG.close();
                return str2;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    s66.a(ul3VarG, th);
                    throw th2;
                }
            }
        } catch (Exception e) {
            sc0.r("Error resolving final URL: ", e.getMessage(), getTAG());
            return str;
        }
    }

    private final void setDomain(String str) {
        String streamingcommunityDomain = this._domain;
        if (streamingcommunityDomain == null) {
            streamingcommunityDomain = UserPreferences.INSTANCE.getStreamingcommunityDomain();
            if (streamingcommunityDomain.length() == 0) {
                streamingcommunityDomain = this.DEFAULT_DOMAIN;
            }
        }
        if (xv1.a(str, streamingcommunityDomain)) {
            return;
        }
        getTAG();
        UserPreferences userPreferences = UserPreferences.INSTANCE;
        userPreferences.clearProviderCache(getName());
        this._domain = str;
        userPreferences.setStreamingcommunityDomain(str);
        invalidateService();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:39:0x00a1 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:44:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:51:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:56:0x010b  */
    /* JADX WARN: Code duplicated, block: B:60:0x0117 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final <T> Object withSslFallback(rf1 rf1Var, qj0<? super T> qj0Var) throws Exception {
        C04431 c04431;
        StreamingCommunityProvider streamingCommunityProvider;
        rf1 rf1Var2;
        Object objInvoke;
        jo2 jo2Var;
        rf1 rf1Var3;
        go2 go2Var;
        StreamingCommunityProvider streamingCommunityProvider2;
        rf1 rf1Var4;
        Object objInvoke2;
        if (qj0Var instanceof C04431) {
            c04431 = (C04431) qj0Var;
            int i = c04431.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c04431.label = i - Integer.MIN_VALUE;
            } else {
                c04431 = new C04431(qj0Var);
            }
        } else {
            c04431 = new C04431(qj0Var);
        }
        Object service = c04431.result;
        tk0 tk0Var = tk0.R;
        int i2 = c04431.label;
        if (i2 == 0) {
            o56.d(service);
            try {
                c04431.L$0 = this;
                c04431.L$1 = rf1Var;
                c04431.L$2 = rf1Var;
                c04431.label = 1;
                service = getService(c04431);
                if (service != tk0Var) {
                    streamingCommunityProvider = this;
                    rf1Var2 = rf1Var;
                    c04431.L$0 = streamingCommunityProvider;
                    c04431.L$1 = rf1Var2;
                    c04431.L$2 = null;
                    c04431.label = 2;
                    objInvoke = rf1Var.invoke(service, c04431);
                    if (objInvoke == tk0Var) {
                        return objInvoke;
                    }
                }
            } catch (Exception e) {
                e = e;
                streamingCommunityProvider = this;
                if (e instanceof SSLHandshakeException) {
                }
                go2 go2Var2 = streamingCommunityProvider.mutex;
                c04431.L$0 = streamingCommunityProvider;
                c04431.L$1 = rf1Var;
                c04431.L$2 = go2Var2;
                c04431.label = 3;
                jo2Var = (jo2) go2Var2;
                if (jo2Var.d(c04431) != tk0Var) {
                    rf1Var3 = rf1Var;
                    go2Var = jo2Var;
                    streamingCommunityProvider2 = streamingCommunityProvider;
                    String strResolveFinalBaseUrl = streamingCommunityProvider2.resolveFinalBaseUrl("https://" + streamingCommunityProvider2.getDomain() + "/");
                    String strF0 = c24.f0(strResolveFinalBaseUrl, "https://", strResolveFinalBaseUrl);
                    String strI0 = c24.i0(strF0, "/", strF0);
                    streamingCommunityProvider2._domain = strI0;
                    streamingCommunityProvider2._serviceDomain = strI0;
                    streamingCommunityProvider2._service = StreamingCommunityService.Companion.buildUnsafe(strResolveFinalBaseUrl, streamingCommunityProvider2.getLanguage(), streamingCommunityProvider2.getLANG());
                    ((jo2) go2Var).e(null);
                    c04431.L$0 = rf1Var3;
                    c04431.L$1 = null;
                    c04431.L$2 = null;
                    c04431.label = 4;
                    service = streamingCommunityProvider2.getService(c04431);
                    if (service != tk0Var) {
                        rf1Var4 = rf1Var3;
                        c04431.L$0 = null;
                        c04431.label = 5;
                        objInvoke2 = rf1Var4.invoke(service, c04431);
                        if (objInvoke2 == tk0Var) {
                            return objInvoke2;
                        }
                    }
                }
            }
        } else if (i2 == 1) {
            rf1Var = (rf1) c04431.L$2;
            rf1Var2 = (rf1) c04431.L$1;
            streamingCommunityProvider = (StreamingCommunityProvider) c04431.L$0;
            try {
                o56.d(service);
                c04431.L$0 = streamingCommunityProvider;
                c04431.L$1 = rf1Var2;
                c04431.L$2 = null;
                c04431.label = 2;
                objInvoke = rf1Var.invoke(service, c04431);
                if (objInvoke == tk0Var) {
                    return objInvoke;
                }
            } catch (Exception e2) {
                e = e2;
                rf1Var = rf1Var2;
                if ((e instanceof SSLHandshakeException) && !(e instanceof CertPathValidatorException)) {
                    throw e;
                }
                go2 go2Var3 = streamingCommunityProvider.mutex;
                c04431.L$0 = streamingCommunityProvider;
                c04431.L$1 = rf1Var;
                c04431.L$2 = go2Var3;
                c04431.label = 3;
                jo2Var = (jo2) go2Var3;
                if (jo2Var.d(c04431) != tk0Var) {
                    rf1Var3 = rf1Var;
                    go2Var = jo2Var;
                    streamingCommunityProvider2 = streamingCommunityProvider;
                    String strResolveFinalBaseUrl2 = streamingCommunityProvider2.resolveFinalBaseUrl("https://" + streamingCommunityProvider2.getDomain() + "/");
                    String strF1 = c24.f0(strResolveFinalBaseUrl2, "https://", strResolveFinalBaseUrl2);
                    String strI1 = c24.i0(strF1, "/", strF1);
                    streamingCommunityProvider2._domain = strI1;
                    streamingCommunityProvider2._serviceDomain = strI1;
                    streamingCommunityProvider2._service = StreamingCommunityService.Companion.buildUnsafe(strResolveFinalBaseUrl2, streamingCommunityProvider2.getLanguage(), streamingCommunityProvider2.getLANG());
                    ((jo2) go2Var).e(null);
                    c04431.L$0 = rf1Var3;
                    c04431.L$1 = null;
                    c04431.L$2 = null;
                    c04431.label = 4;
                    service = streamingCommunityProvider2.getService(c04431);
                    if (service != tk0Var) {
                        rf1Var4 = rf1Var3;
                        c04431.L$0 = null;
                        c04431.label = 5;
                        objInvoke2 = rf1Var4.invoke(service, c04431);
                        if (objInvoke2 == tk0Var) {
                            return objInvoke2;
                        }
                    }
                }
            }
        } else {
            if (i2 == 2) {
                rf1Var = (rf1) c04431.L$1;
                StreamingCommunityProvider streamingCommunityProvider3 = (StreamingCommunityProvider) c04431.L$0;
                try {
                    o56.d(service);
                    return service;
                } catch (Exception e3) {
                    e = e3;
                    streamingCommunityProvider = streamingCommunityProvider3;
                    if (e instanceof SSLHandshakeException) {
                    }
                    go2 go2Var4 = streamingCommunityProvider.mutex;
                    c04431.L$0 = streamingCommunityProvider;
                    c04431.L$1 = rf1Var;
                    c04431.L$2 = go2Var4;
                    c04431.label = 3;
                    jo2Var = (jo2) go2Var4;
                    if (jo2Var.d(c04431) != tk0Var) {
                        rf1Var3 = rf1Var;
                        go2Var = jo2Var;
                        streamingCommunityProvider2 = streamingCommunityProvider;
                        String strResolveFinalBaseUrl3 = streamingCommunityProvider2.resolveFinalBaseUrl("https://" + streamingCommunityProvider2.getDomain() + "/");
                        String strF2 = c24.f0(strResolveFinalBaseUrl3, "https://", strResolveFinalBaseUrl3);
                        String strI2 = c24.i0(strF2, "/", strF2);
                        streamingCommunityProvider2._domain = strI2;
                        streamingCommunityProvider2._serviceDomain = strI2;
                        streamingCommunityProvider2._service = StreamingCommunityService.Companion.buildUnsafe(strResolveFinalBaseUrl3, streamingCommunityProvider2.getLanguage(), streamingCommunityProvider2.getLANG());
                        ((jo2) go2Var).e(null);
                        c04431.L$0 = rf1Var3;
                        c04431.L$1 = null;
                        c04431.L$2 = null;
                        c04431.label = 4;
                        service = streamingCommunityProvider2.getService(c04431);
                        if (service != tk0Var) {
                            rf1Var4 = rf1Var3;
                            c04431.L$0 = null;
                            c04431.label = 5;
                            objInvoke2 = rf1Var4.invoke(service, c04431);
                            if (objInvoke2 == tk0Var) {
                                return objInvoke2;
                            }
                        }
                    }
                    return tk0Var;
                }
            }
            if (i2 == 3) {
                go2Var = (go2) c04431.L$2;
                rf1Var3 = (rf1) c04431.L$1;
                streamingCommunityProvider2 = (StreamingCommunityProvider) c04431.L$0;
                o56.d(service);
                try {
                    String strResolveFinalBaseUrl4 = streamingCommunityProvider2.resolveFinalBaseUrl("https://" + streamingCommunityProvider2.getDomain() + "/");
                    String strF3 = c24.f0(strResolveFinalBaseUrl4, "https://", strResolveFinalBaseUrl4);
                    String strI3 = c24.i0(strF3, "/", strF3);
                    streamingCommunityProvider2._domain = strI3;
                    streamingCommunityProvider2._serviceDomain = strI3;
                    streamingCommunityProvider2._service = StreamingCommunityService.Companion.buildUnsafe(strResolveFinalBaseUrl4, streamingCommunityProvider2.getLanguage(), streamingCommunityProvider2.getLANG());
                    ((jo2) go2Var).e(null);
                    c04431.L$0 = rf1Var3;
                    c04431.L$1 = null;
                    c04431.L$2 = null;
                    c04431.label = 4;
                    service = streamingCommunityProvider2.getService(c04431);
                    if (service != tk0Var) {
                        rf1Var4 = rf1Var3;
                    }
                } catch (Throwable th) {
                    ((jo2) go2Var).e(null);
                    throw th;
                }
            } else {
                if (i2 != 4) {
                    if (i2 != 5) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    o56.d(service);
                    return service;
                }
                rf1Var4 = (rf1) c04431.L$0;
                o56.d(service);
            }
            c04431.L$0 = null;
            c04431.label = 5;
            objInvoke2 = rf1Var4.invoke(service, c04431);
            if (objInvoke2 == tk0Var) {
                return objInvoke2;
            }
        }
        return tk0Var;
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public String getBaseUrl() {
        return this.baseUrl;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x008a A[Catch: Exception -> 0x0039, TryCatch #0 {Exception -> 0x0039, blocks: (B:13:0x0035, B:29:0x007b, B:31:0x008a, B:34:0x0091, B:35:0x0093), top: B:68:0x0035 }] */
    /* JADX WARN: Code duplicated, block: B:33:0x0090  */
    /* JADX WARN: Code duplicated, block: B:41:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:44:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:50:0x0121  */
    /* JADX WARN: Code duplicated, block: B:52:0x0141  */
    /* JADX WARN: Code duplicated, block: B:54:0x0147  */
    /* JADX WARN: Code duplicated, block: B:58:0x016e  */
    /* JADX WARN: Code duplicated, block: B:64:0x0187  */
    /* JADX WARN: Code duplicated, block: B:65:0x018c  */
    /* JADX WARN: Code duplicated, block: B:75:0x0182 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getEpisodesBySeason(String str, qj0<? super List<Episode>> qj0Var) throws Exception {
        C04321 c04321;
        String str2;
        StreamingCommunityProvider streamingCommunityProvider;
        String str3;
        StreamingCommunityProvider streamingCommunityProvider2;
        StreamingCommunityService.SeasonRes seasonRes;
        StreamingCommunityService.SeasonRes seasonRes2;
        ArrayList arrayList;
        Integer numK;
        int iIndexOf;
        Iterator<T> it;
        Object next;
        StreamingCommunityService.Image image;
        String filename;
        StreamingCommunityService.SeasonRes seasonRes3;
        String version;
        if (qj0Var instanceof C04321) {
            c04321 = (C04321) qj0Var;
            int i = c04321.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c04321.label = i - Integer.MIN_VALUE;
            } else {
                c04321 = new C04321(qj0Var);
            }
        } else {
            c04321 = new C04321(qj0Var);
        }
        Object objWithSslFallback = c04321.result;
        tk0 tk0Var = tk0.R;
        int i2 = c04321.label;
        try {
            if (i2 == 0) {
                o56.d(objWithSslFallback);
                c04321.L$0 = this;
                c04321.L$1 = str;
                c04321.label = 1;
                Object objEnsureVersion = ensureVersion(c04321);
                if (objEnsureVersion != tk0Var) {
                    str2 = str;
                    objWithSslFallback = objEnsureVersion;
                    streamingCommunityProvider = this;
                }
                return tk0Var;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str3 = (String) c04321.L$1;
                streamingCommunityProvider2 = (StreamingCommunityProvider) c04321.L$0;
                try {
                    o56.d(objWithSslFallback);
                    seasonRes3 = (StreamingCommunityService.SeasonRes) objWithSslFallback;
                    if (!xv1.a(streamingCommunityProvider2.version, seasonRes3.getVersion())) {
                        version = seasonRes3.getVersion();
                        if (version == null) {
                            version = "";
                        }
                        streamingCommunityProvider2.version = version;
                    }
                    seasonRes2 = (StreamingCommunityService.SeasonRes) objWithSslFallback;
                } catch (Exception e) {
                    e = e;
                    streamingCommunityProvider2.getTAG();
                    e.toString();
                    StreamingCommunityService.Companion companion = StreamingCommunityService.Companion;
                    StringBuilder sbT = t00.t("https://", streamingCommunityProvider2.getDomain(), "/", streamingCommunityProvider2.getLANG(), "/titles/");
                    sbT.append(str3);
                    Object objD = new jj().d(StreamingCommunityService.SeasonRes.class, InertiaUtils.INSTANCE.parseInertiaData(companion.fetchDocumentWithRedirectsAndSslFallback(sbT.toString(), cd2.p("https://", streamingCommunityProvider2.getDomain(), "/"), streamingCommunityProvider2.getLanguage())).toString());
                    seasonRes = (StreamingCommunityService.SeasonRes) objD;
                    if (!xv1.a(streamingCommunityProvider2.version, seasonRes.getVersion())) {
                        String version2 = seasonRes.getVersion();
                        streamingCommunityProvider2.version = version2 != null ? version2 : "";
                    }
                    xv1.c(objD);
                    seasonRes2 = (StreamingCommunityService.SeasonRes) objD;
                }
                StreamingCommunityService.SeasonProps props = seasonRes2.getProps();
                xv1.c(props);
                List<StreamingCommunityService.SeasonPropsEpisodes> episodes = props.getLoadedSeason().getEpisodes();
                arrayList = new ArrayList(kc0.B(episodes, 10));
                for (StreamingCommunityService.SeasonPropsEpisodes seasonPropsEpisodes : episodes) {
                    String strF = sc0.f(c24.i0(str3, "-", str3), "?episode_id=", seasonPropsEpisodes.getId());
                    numK = j24.k(seasonPropsEpisodes.getNumber());
                    if (numK != null) {
                        iIndexOf = numK.intValue();
                    } else {
                        StreamingCommunityService.SeasonProps props2 = seasonRes2.getProps();
                        xv1.c(props2);
                        iIndexOf = props2.getLoadedSeason().getEpisodes().indexOf(seasonPropsEpisodes) + 1;
                    }
                    int i3 = iIndexOf;
                    String name = seasonPropsEpisodes.getName();
                    it = seasonPropsEpisodes.getImages().iterator();
                    do {
                        if (it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                    } while (!xv1.a(((StreamingCommunityService.Image) next).getType(), "cover"));
                    image = (StreamingCommunityService.Image) next;
                    if (image != null) {
                        filename = image.getFilename();
                    } else {
                        filename = null;
                    }
                    arrayList.add(new Episode(strF, i3, name, null, streamingCommunityProvider2.getImageLink(filename), seasonPropsEpisodes.getPlot(), null, null, 200, null));
                }
                return arrayList;
            }
            str2 = (String) c04321.L$1;
            streamingCommunityProvider = (StreamingCommunityProvider) c04321.L$0;
            o56.d(objWithSslFallback);
            StreamingCommunityProvider$getEpisodesBySeason$res$1 streamingCommunityProvider$getEpisodesBySeason$res$1 = new StreamingCommunityProvider$getEpisodesBySeason$res$1(str2, (String) objWithSslFallback, streamingCommunityProvider, null);
            c04321.L$0 = streamingCommunityProvider;
            c04321.L$1 = str2;
            c04321.label = 2;
            objWithSslFallback = streamingCommunityProvider.withSslFallback(streamingCommunityProvider$getEpisodesBySeason$res$1, c04321);
            if (objWithSslFallback != tk0Var) {
                str3 = str2;
                streamingCommunityProvider2 = streamingCommunityProvider;
                seasonRes3 = (StreamingCommunityService.SeasonRes) objWithSslFallback;
                if (!xv1.a(streamingCommunityProvider2.version, seasonRes3.getVersion())) {
                    version = seasonRes3.getVersion();
                    if (version == null) {
                        version = "";
                    }
                    streamingCommunityProvider2.version = version;
                }
                seasonRes2 = (StreamingCommunityService.SeasonRes) objWithSslFallback;
                StreamingCommunityService.SeasonProps props3 = seasonRes2.getProps();
                xv1.c(props3);
                List<StreamingCommunityService.SeasonPropsEpisodes> episodes2 = props3.getLoadedSeason().getEpisodes();
                arrayList = new ArrayList(kc0.B(episodes2, 10));
                while (r4.hasNext()) {
                    String strF2 = sc0.f(c24.i0(str3, "-", str3), "?episode_id=", seasonPropsEpisodes.getId());
                    numK = j24.k(seasonPropsEpisodes.getNumber());
                    if (numK != null) {
                        iIndexOf = numK.intValue();
                    } else {
                        StreamingCommunityService.SeasonProps props4 = seasonRes2.getProps();
                        xv1.c(props4);
                        iIndexOf = props4.getLoadedSeason().getEpisodes().indexOf(seasonPropsEpisodes) + 1;
                    }
                    int i4 = iIndexOf;
                    String name2 = seasonPropsEpisodes.getName();
                    it = seasonPropsEpisodes.getImages().iterator();
                    do {
                        if (it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                    } while (!xv1.a(((StreamingCommunityService.Image) next).getType(), "cover"));
                    image = (StreamingCommunityService.Image) next;
                    if (image != null) {
                        filename = image.getFilename();
                    } else {
                        filename = null;
                    }
                    arrayList.add(new Episode(strF2, i4, name2, null, streamingCommunityProvider2.getImageLink(filename), seasonPropsEpisodes.getPlot(), null, null, 200, null));
                }
                return arrayList;
            }
            return tk0Var;
        } catch (Exception e2) {
            e = e2;
            str3 = str2;
            streamingCommunityProvider2 = streamingCommunityProvider;
            streamingCommunityProvider2.getTAG();
            e.toString();
            StreamingCommunityService.Companion companion2 = StreamingCommunityService.Companion;
            StringBuilder sbT2 = t00.t("https://", streamingCommunityProvider2.getDomain(), "/", streamingCommunityProvider2.getLANG(), "/titles/");
            sbT2.append(str3);
            Object objD2 = new jj().d(StreamingCommunityService.SeasonRes.class, InertiaUtils.INSTANCE.parseInertiaData(companion2.fetchDocumentWithRedirectsAndSslFallback(sbT2.toString(), cd2.p("https://", streamingCommunityProvider2.getDomain(), "/"), streamingCommunityProvider2.getLanguage())).toString());
            seasonRes = (StreamingCommunityService.SeasonRes) objD2;
            if (!xv1.a(streamingCommunityProvider2.version, seasonRes.getVersion())) {
                String version3 = seasonRes.getVersion();
                streamingCommunityProvider2.version = version3 != null ? version3 : "";
            }
            xv1.c(objD2);
            seasonRes2 = (StreamingCommunityService.SeasonRes) objD2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getGenre(String str, int i, qj0<? super Genre> qj0Var) {
        C04331 c04331;
        String str2;
        StreamingCommunityProvider streamingCommunityProvider;
        InertiaUtils inertiaUtils;
        StreamingCommunityProvider streamingCommunityProvider2;
        String str3;
        tw1 tw1VarT;
        List<StreamingCommunityService.Show> titlesFromInertiaJson;
        int iR;
        Object next;
        AppAdapter.Item tvShow;
        String str4 = str;
        int i2 = i;
        if (qj0Var instanceof C04331) {
            c04331 = (C04331) qj0Var;
            int i3 = c04331.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c04331.label = i3 - Integer.MIN_VALUE;
            } else {
                c04331 = new C04331(qj0Var);
            }
        } else {
            c04331 = new C04331(qj0Var);
        }
        Object objWithSslFallback = c04331.result;
        tk0 tk0Var = tk0.R;
        int i4 = c04331.label;
        List<StreamingCommunityService.Show> list = j21.R;
        if (i4 != 0) {
            if (i4 == 1) {
                int i5 = c04331.I$0;
                InertiaUtils inertiaUtils2 = (InertiaUtils) c04331.L$3;
                str3 = (String) c04331.L$2;
                String str5 = (String) c04331.L$1;
                streamingCommunityProvider = (StreamingCommunityProvider) c04331.L$0;
                try {
                    o56.d(objWithSslFallback);
                    i2 = i5;
                    str4 = str5;
                    streamingCommunityProvider2 = streamingCommunityProvider;
                    inertiaUtils = inertiaUtils2;
                    try {
                        tw1 inertiaData = inertiaUtils.parseInertiaData((bx0) objWithSslFallback);
                        tw1VarT = inertiaData.t("props");
                        if (tw1VarT != null && (iR = tw1VarT.r(0, "totalCount")) > 0) {
                            streamingCommunityProvider2.totalCounts.put(str4, new Integer(iR));
                        }
                        titlesFromInertiaJson = streamingCommunityProvider2.getTitlesFromInertiaJson(inertiaData);
                        list = titlesFromInertiaJson;
                    } catch (Exception e) {
                        e = e;
                        str2 = str3;
                        streamingCommunityProvider = streamingCommunityProvider2;
                        String tag = streamingCommunityProvider.getTAG();
                        String message = e.getMessage();
                        StringBuilder sbM = sc0.m("Error fetching genre ", str4, " page ", ": ", i2);
                        sbM.append(message);
                        Log.e(tag, sbM.toString());
                        streamingCommunityProvider2 = streamingCommunityProvider;
                        str3 = str2;
                    }
                } catch (Exception e2) {
                    e = e2;
                    i2 = i5;
                    str2 = str3;
                    str4 = str5;
                }
            } else {
                if (i4 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                int i6 = c04331.I$0;
                String str6 = (String) c04331.L$2;
                String str7 = (String) c04331.L$1;
                streamingCommunityProvider = (StreamingCommunityProvider) c04331.L$0;
                try {
                    o56.d(objWithSslFallback);
                    str2 = str6;
                    i2 = i6;
                    str4 = str7;
                    try {
                        titlesFromInertiaJson = ((StreamingCommunityService.ApiArchiveRes) objWithSslFallback).getTitles();
                        streamingCommunityProvider2 = streamingCommunityProvider;
                        str3 = str2;
                        list = titlesFromInertiaJson;
                    } catch (Exception e3) {
                        e = e3;
                        String tag2 = streamingCommunityProvider.getTAG();
                        String message2 = e.getMessage();
                        StringBuilder sbM2 = sc0.m("Error fetching genre ", str4, " page ", ": ", i2);
                        sbM2.append(message2);
                        Log.e(tag2, sbM2.toString());
                        streamingCommunityProvider2 = streamingCommunityProvider;
                        str3 = str2;
                    }
                } catch (Exception e4) {
                    e = e4;
                    str2 = str6;
                    i2 = i6;
                    str4 = str7;
                }
            }
            String tag3 = streamingCommunityProvider.getTAG();
            String message3 = e.getMessage();
            StringBuilder sbM3 = sc0.m("Error fetching genre ", str4, " page ", ": ", i2);
            sbM3.append(message3);
            Log.e(tag3, sbM3.toString());
            streamingCommunityProvider2 = streamingCommunityProvider;
            str3 = str2;
        } else {
            o56.d(objWithSslFallback);
            int i7 = (i2 - 1) * 60;
            Integer num = this.totalCounts.get(str4);
            str2 = "";
            if (num != null && i7 >= num.intValue()) {
                return new Genre(str4, "", list);
            }
            try {
                if (i2 == 1) {
                    InertiaUtils inertiaUtils3 = InertiaUtils.INSTANCE;
                    StreamingCommunityProvider$getGenre$shows$json$1 streamingCommunityProvider$getGenre$shows$json$1 = new StreamingCommunityProvider$getGenre$shows$json$1(str4, null);
                    c04331.L$0 = this;
                    c04331.L$1 = str4;
                    c04331.L$2 = "";
                    c04331.L$3 = inertiaUtils3;
                    c04331.I$0 = i2;
                    c04331.label = 1;
                    Object objWithSslFallback2 = withSslFallback(streamingCommunityProvider$getGenre$shows$json$1, c04331);
                    if (objWithSslFallback2 != tk0Var) {
                        inertiaUtils = inertiaUtils3;
                        objWithSslFallback = objWithSslFallback2;
                        streamingCommunityProvider2 = this;
                        str3 = "";
                        tw1 inertiaData2 = inertiaUtils.parseInertiaData((bx0) objWithSslFallback);
                        tw1VarT = inertiaData2.t("props");
                        if (tw1VarT != null) {
                            streamingCommunityProvider2.totalCounts.put(str4, new Integer(iR));
                        }
                        titlesFromInertiaJson = streamingCommunityProvider2.getTitlesFromInertiaJson(inertiaData2);
                        list = titlesFromInertiaJson;
                    }
                } else {
                    StreamingCommunityProvider$getGenre$shows$1 streamingCommunityProvider$getGenre$shows$1 = new StreamingCommunityProvider$getGenre$shows$1(this, i7, str4, null);
                    c04331.L$0 = this;
                    c04331.L$1 = str4;
                    c04331.L$2 = "";
                    c04331.I$0 = i2;
                    c04331.label = 2;
                    objWithSslFallback = withSslFallback(streamingCommunityProvider$getGenre$shows$1, c04331);
                    if (objWithSslFallback != tk0Var) {
                        streamingCommunityProvider = this;
                        titlesFromInertiaJson = ((StreamingCommunityService.ApiArchiveRes) objWithSslFallback).getTitles();
                        streamingCommunityProvider2 = streamingCommunityProvider;
                        str3 = str2;
                        list = titlesFromInertiaJson;
                    }
                }
                return tk0Var;
            } catch (Exception e5) {
                e = e5;
                streamingCommunityProvider = this;
            }
        }
        ArrayList arrayList = new ArrayList(kc0.B(list, 10));
        for (StreamingCommunityService.Show show : list) {
            Iterator<T> it = show.getImages().iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!xv1.a(((StreamingCommunityService.Image) next).getType(), "poster"));
            StreamingCommunityService.Image image = (StreamingCommunityService.Image) next;
            String imageLink = streamingCommunityProvider2.getImageLink(image != null ? image.getFilename() : null);
            if (xv1.a(show.getType(), "movie")) {
                String strF = sc0.f(show.getId(), "-", show.getSlug());
                String name = show.getName();
                String lastAirDate = show.getLastAirDate();
                String score = show.getScore();
                tvShow = new Movie(strF, name, null, lastAirDate, null, null, null, score != null ? i24.g(score) : null, imageLink, null, null, null, null, null, null, null, false, 130676, null);
            } else {
                String strF2 = sc0.f(show.getId(), "-", show.getSlug());
                String name2 = show.getName();
                String lastAirDate2 = show.getLastAirDate();
                String score2 = show.getScore();
                tvShow = new TvShow(strF2, name2, null, lastAirDate2, null, null, null, score2 != null ? i24.g(score2) : null, imageLink, null, null, null, null, null, null, null, null, false, 261748, null);
            }
            arrayList.add(tvShow);
        }
        return new Genre(str4, str3, arrayList);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:102:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:104:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:110:0x0223  */
    /* JADX WARN: Code duplicated, block: B:112:0x0229  */
    /* JADX WARN: Code duplicated, block: B:113:0x022e  */
    /* JADX WARN: Code duplicated, block: B:116:0x023a  */
    /* JADX WARN: Code duplicated, block: B:117:0x023f  */
    /* JADX WARN: Code duplicated, block: B:120:0x024b  */
    /* JADX WARN: Code duplicated, block: B:121:0x0250  */
    /* JADX WARN: Code duplicated, block: B:126:0x0262  */
    /* JADX WARN: Code duplicated, block: B:128:0x0268  */
    /* JADX WARN: Code duplicated, block: B:129:0x026d  */
    /* JADX WARN: Code duplicated, block: B:134:0x027f  */
    /* JADX WARN: Code duplicated, block: B:136:0x0285  */
    /* JADX WARN: Code duplicated, block: B:137:0x028a  */
    /* JADX WARN: Code duplicated, block: B:141:0x02a2  */
    /* JADX WARN: Code duplicated, block: B:149:0x02cf  */
    /* JADX WARN: Code duplicated, block: B:159:0x030a  */
    /* JADX WARN: Code duplicated, block: B:160:0x030f  */
    /* JADX WARN: Code duplicated, block: B:163:0x031d  */
    /* JADX WARN: Code duplicated, block: B:164:0x0322  */
    /* JADX WARN: Code duplicated, block: B:167:0x0330  */
    /* JADX WARN: Code duplicated, block: B:168:0x0335  */
    /* JADX WARN: Code duplicated, block: B:171:0x0343  */
    /* JADX WARN: Code duplicated, block: B:172:0x0348  */
    /* JADX WARN: Code duplicated, block: B:175:0x0356  */
    /* JADX WARN: Code duplicated, block: B:176:0x035b  */
    /* JADX WARN: Code duplicated, block: B:180:0x0375  */
    /* JADX WARN: Code duplicated, block: B:189:0x03ab  */
    /* JADX WARN: Code duplicated, block: B:194:0x03d2  */
    /* JADX WARN: Code duplicated, block: B:203:0x0152 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:206:0x0217 A[EDGE_INSN: B:206:0x0217->B:106:0x0217 BREAK  A[LOOP:1: B:80:0x0188->B:105:0x0212], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:208:0x0212 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:209:0x0212 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:234:0x03be A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:236:0x03a9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:239:0x03f8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:241:0x03d0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:31:0x008c A[Catch: Exception -> 0x009a, TryCatch #0 {Exception -> 0x009a, blocks: (B:17:0x004b, B:29:0x007d, B:31:0x008c, B:34:0x0093, B:35:0x0095), top: B:199:0x004b }] */
    /* JADX WARN: Code duplicated, block: B:33:0x0092  */
    /* JADX WARN: Code duplicated, block: B:41:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:44:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:46:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:54:0x0114  */
    /* JADX WARN: Code duplicated, block: B:56:0x011a  */
    /* JADX WARN: Code duplicated, block: B:63:0x012d  */
    /* JADX WARN: Code duplicated, block: B:67:0x013e  */
    /* JADX WARN: Code duplicated, block: B:73:0x0157  */
    /* JADX WARN: Code duplicated, block: B:75:0x0160  */
    /* JADX WARN: Code duplicated, block: B:78:0x017d  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:82:0x0198  */
    /* JADX WARN: Code duplicated, block: B:84:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:86:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:87:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:89:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:90:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:92:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:93:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:95:0x01de  */
    /* JADX WARN: Code duplicated, block: B:96:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:99:0x01ed  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getHome(qj0<? super List<Category>> qj0Var) throws Exception {
        C04341 c04341;
        InertiaUtils inertiaUtils;
        StreamingCommunityProvider streamingCommunityProvider;
        StreamingCommunityProvider streamingCommunityProvider2;
        StreamingCommunityService.HomeRes homeRes;
        String version;
        InertiaUtils inertiaUtils2;
        Object objWithSslFallback;
        InertiaUtils inertiaUtils3;
        StreamingCommunityService.HomeRes homeRes2;
        String version2;
        StreamingCommunityService.Props props;
        List<StreamingCommunityService.Slider> sliders;
        ArrayList arrayList;
        Iterator<T> it;
        Object next;
        StreamingCommunityService.Slider slider;
        LinkedHashSet linkedHashSet;
        Iterator<T> it2;
        String str;
        StreamingCommunityService.Props props2;
        StreamingCommunityService.Props props3;
        List<StreamingCommunityService.Show> trending;
        StreamingCommunityService.Props props4;
        List<StreamingCommunityService.Show> latestMovies;
        StreamingCommunityService.Props props5;
        List<StreamingCommunityService.Show> latestTvShows;
        StreamingCommunityService.Props props6;
        StreamingCommunityService.Props props7;
        List<StreamingCommunityService.Show> top10;
        StreamingCommunityService.Props props8;
        StreamingCommunityService.Props props9;
        List<StreamingCommunityService.Show> upcoming;
        StreamingCommunityService.Props props10;
        StreamingCommunityService.ArchivePage movies;
        StreamingCommunityService.Props props11;
        StreamingCommunityService.ArchivePage tvShows;
        StreamingCommunityService.Props props12;
        StreamingCommunityService.ArchivePage titles;
        StreamingCommunityService.Props props13;
        StreamingCommunityService.ArchivePage tv;
        StreamingCommunityService.Props props14;
        StreamingCommunityService.ArchivePage archive;
        ArrayList arrayList2;
        int size;
        int i;
        int i2;
        HashSet hashSet;
        ArrayList arrayList3;
        int size2;
        Object obj;
        String lowerCase;
        Object obj2;
        StreamingCommunityService.ArchivePage archivePage;
        List<StreamingCommunityService.Show> data;
        List list;
        StreamingCommunityService.Slider slider2;
        List<StreamingCommunityService.Show> titles2;
        String version3;
        if (qj0Var instanceof C04341) {
            c04341 = (C04341) qj0Var;
            int i3 = c04341.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c04341.label = i3 - Integer.MIN_VALUE;
            } else {
                c04341 = new C04341(qj0Var);
            }
        } else {
            c04341 = new C04341(qj0Var);
        }
        Object objWithSslFallback2 = c04341.result;
        tk0 tk0Var = tk0.R;
        int i4 = c04341.label;
        if (i4 == 0) {
            o56.d(objWithSslFallback2);
            String str2 = this.version;
            if (str2 == null || str2.length() == 0) {
                InertiaUtils inertiaUtils4 = InertiaUtils.INSTANCE;
                StreamingCommunityProvider$getHome$res$json$1 streamingCommunityProvider$getHome$res$json$1 = new StreamingCommunityProvider$getHome$res$json$1(null);
                c04341.L$0 = this;
                c04341.L$1 = inertiaUtils4;
                c04341.label = 1;
                Object objWithSslFallback3 = withSslFallback(streamingCommunityProvider$getHome$res$json$1, c04341);
                if (objWithSslFallback3 != tk0Var) {
                    inertiaUtils = inertiaUtils4;
                    objWithSslFallback2 = objWithSslFallback3;
                    streamingCommunityProvider = this;
                    homeRes = (StreamingCommunityService.HomeRes) new jj().d(StreamingCommunityService.HomeRes.class, inertiaUtils.parseInertiaData((bx0) objWithSslFallback2).toString());
                    if (!xv1.a(streamingCommunityProvider.version, homeRes.getVersion())) {
                        version = homeRes.getVersion();
                        if (version == null) {
                            version = "";
                        }
                        streamingCommunityProvider.version = version;
                    }
                    streamingCommunityProvider2 = streamingCommunityProvider;
                }
            } else {
                try {
                    StreamingCommunityProvider$getHome$res$2 streamingCommunityProvider$getHome$res$2 = new StreamingCommunityProvider$getHome$res$2(this, null);
                    c04341.L$0 = this;
                    c04341.label = 2;
                    objWithSslFallback2 = withSslFallback(streamingCommunityProvider$getHome$res$2, c04341);
                    if (objWithSslFallback2 != tk0Var) {
                        streamingCommunityProvider2 = this;
                        homeRes2 = (StreamingCommunityService.HomeRes) objWithSslFallback2;
                        if (!xv1.a(streamingCommunityProvider2.version, homeRes2.getVersion())) {
                            version2 = homeRes2.getVersion();
                            if (version2 == null) {
                                version2 = "";
                            }
                            streamingCommunityProvider2.version = version2;
                        }
                        homeRes = (StreamingCommunityService.HomeRes) objWithSslFallback2;
                    }
                } catch (Exception unused) {
                    streamingCommunityProvider2 = this;
                    inertiaUtils2 = InertiaUtils.INSTANCE;
                    StreamingCommunityProvider$getHome$res$json$2 streamingCommunityProvider$getHome$res$json$2 = new StreamingCommunityProvider$getHome$res$json$2(null);
                    c04341.L$0 = streamingCommunityProvider2;
                    c04341.L$1 = inertiaUtils2;
                    c04341.label = 3;
                    objWithSslFallback = streamingCommunityProvider2.withSslFallback(streamingCommunityProvider$getHome$res$json$2, c04341);
                    if (objWithSslFallback != tk0Var) {
                        inertiaUtils3 = inertiaUtils2;
                        objWithSslFallback2 = objWithSslFallback;
                        streamingCommunityProvider = streamingCommunityProvider2;
                        homeRes = (StreamingCommunityService.HomeRes) new jj().d(StreamingCommunityService.HomeRes.class, inertiaUtils3.parseInertiaData((bx0) objWithSslFallback2).toString());
                        if (!xv1.a(streamingCommunityProvider.version, homeRes.getVersion())) {
                            version3 = homeRes.getVersion();
                            if (version3 == null) {
                                version3 = "";
                            }
                            streamingCommunityProvider.version = version3;
                        }
                        streamingCommunityProvider2 = streamingCommunityProvider;
                        xv1.c(homeRes);
                        props = homeRes.getProps();
                        if (props != null) {
                            sliders = j21.R;
                        } else {
                            sliders = j21.R;
                        }
                        arrayList = new ArrayList();
                        it = sliders.iterator();
                        do {
                            if (it.hasNext()) {
                                next = null;
                                break;
                            }
                            next = it.next();
                        } while (!xv1.a(((StreamingCommunityService.Slider) next).getName(), "hero"));
                        slider = (StreamingCommunityService.Slider) next;
                        if (slider == null) {
                            slider = (StreamingCommunityService.Slider) ic0.V(sliders);
                        }
                        if (slider != null) {
                            arrayList.add(new Category("", ic0.p0(getHome$mapTitles(streamingCommunityProvider2, slider.getTitles()), 10)));
                        }
                        linkedHashSet = new LinkedHashSet();
                        if (slider != null) {
                            linkedHashSet.add(slider.getName());
                        }
                        it2 = sliders.iterator();
                        while (true) {
                            str = "In arrivo";
                            if (it2.hasNext()) {
                                break;
                            }
                            slider2 = (StreamingCommunityService.Slider) it2.next();
                            titles2 = slider2.getTitles();
                            if (titles2.isEmpty()) {
                                if (c24.w(slider2.getName(), "trending", true)) {
                                    str = "I titoli del momento";
                                } else if (c24.w(slider2.getName(), "latest-movies", true)) {
                                    str = "Film aggiunti di recente";
                                } else if (c24.w(slider2.getName(), "latest-tv-shows", true)) {
                                    str = "Serie TV aggiunte di recente";
                                } else if (c24.w(slider2.getName(), "top-10", true)) {
                                    str = "Top 10 titoli di oggi";
                                } else if (!c24.w(slider2.getName(), "upcoming", true)) {
                                    if (c24.w(slider2.getName(), "new-releases", true)) {
                                        str = "Nuove uscite";
                                    } else {
                                        str = null;
                                    }
                                }
                                if (str != null) {
                                    arrayList.add(new Category(str, getHome$mapTitles(streamingCommunityProvider2, titles2)));
                                    linkedHashSet.add(slider2.getName());
                                }
                            }
                        }
                        props2 = homeRes.getProps();
                        if (props2 != null) {
                            props3 = homeRes.getProps();
                            if (props3 != null) {
                                trending = props3.getTrending();
                            } else {
                                trending = null;
                            }
                        } else {
                            props3 = homeRes.getProps();
                            if (props3 != null) {
                                trending = props3.getTrending();
                            } else {
                                trending = null;
                            }
                        }
                        qw2 qw2Var = new qw2("I titoli del momento", trending);
                        props4 = homeRes.getProps();
                        if (props4 != null) {
                            latestMovies = props4.getLatestMovies();
                        } else {
                            latestMovies = null;
                        }
                        qw2 qw2Var2 = new qw2("Film aggiunti di recente", latestMovies);
                        props5 = homeRes.getProps();
                        if (props5 != null) {
                            latestTvShows = props5.getLatestTvShows();
                        } else {
                            latestTvShows = null;
                        }
                        qw2 qw2Var3 = new qw2("Serie TV aggiunte di recente", latestTvShows);
                        props6 = homeRes.getProps();
                        if (props6 != null) {
                            props7 = homeRes.getProps();
                            if (props7 != null) {
                                top10 = props7.getTop10();
                            } else {
                                top10 = null;
                            }
                        } else {
                            props7 = homeRes.getProps();
                            if (props7 != null) {
                                top10 = props7.getTop10();
                            } else {
                                top10 = null;
                            }
                        }
                        qw2 qw2Var4 = new qw2("Top 10 titoli di oggi", top10);
                        props8 = homeRes.getProps();
                        if (props8 != null) {
                            props9 = homeRes.getProps();
                            if (props9 != null) {
                                upcoming = props9.getUpcoming();
                            } else {
                                upcoming = null;
                            }
                        } else {
                            props9 = homeRes.getProps();
                            if (props9 != null) {
                                upcoming = props9.getUpcoming();
                            } else {
                                upcoming = null;
                            }
                        }
                        for (qw2 qw2Var5 : jc0.v(qw2Var, qw2Var2, qw2Var3, qw2Var4, new qw2("In arrivo", upcoming))) {
                            String str3 = (String) qw2Var5.R;
                            list = (List) qw2Var5.S;
                            if (list == null) {
                            }
                        }
                        for (StreamingCommunityService.Slider slider3 : sliders) {
                            if (linkedHashSet.contains(slider3.getName())) {
                            }
                        }
                        props10 = homeRes.getProps();
                        if (props10 != null) {
                            movies = props10.getMovies();
                        } else {
                            movies = null;
                        }
                        qw2 qw2Var6 = new qw2("Film", movies);
                        props11 = homeRes.getProps();
                        if (props11 != null) {
                            tvShows = props11.getTvShows();
                        } else {
                            tvShows = null;
                        }
                        qw2 qw2Var7 = new qw2("Serie TV", tvShows);
                        props12 = homeRes.getProps();
                        if (props12 != null) {
                            titles = props12.getTitles();
                        } else {
                            titles = null;
                        }
                        qw2 qw2Var8 = new qw2("Titoli", titles);
                        props13 = homeRes.getProps();
                        if (props13 != null) {
                            tv = props13.getTv();
                        } else {
                            tv = null;
                        }
                        qw2 qw2Var9 = new qw2("TV", tv);
                        props14 = homeRes.getProps();
                        if (props14 != null) {
                            archive = props14.getArchive();
                        } else {
                            archive = null;
                        }
                        for (qw2 qw2Var10 : jc0.v(qw2Var6, qw2Var7, qw2Var8, qw2Var9, new qw2("Archivio", archive))) {
                            String str4 = (String) qw2Var10.R;
                            archivePage = (StreamingCommunityService.ArchivePage) qw2Var10.S;
                            if (archivePage == null) {
                            }
                        }
                        arrayList2 = new ArrayList();
                        size = arrayList.size();
                        i = 0;
                        i2 = 0;
                        while (i2 < size) {
                            obj2 = arrayList.get(i2);
                            i2++;
                            if (!((Category) obj2).getList().isEmpty()) {
                                arrayList2.add(obj2);
                            }
                        }
                        hashSet = new HashSet();
                        arrayList3 = new ArrayList();
                        size2 = arrayList2.size();
                        while (i < size2) {
                            obj = arrayList2.get(i);
                            i++;
                            lowerCase = ((Category) obj).getName().toLowerCase(Locale.ROOT);
                            xv1.e(lowerCase, "toLowerCase(...)");
                            if (hashSet.add(c24.p0(lowerCase).toString())) {
                                arrayList3.add(obj);
                            }
                        }
                        return arrayList3;
                    }
                }
            }
            return tk0Var;
        }
        if (i4 == 1) {
            inertiaUtils = (InertiaUtils) c04341.L$1;
            streamingCommunityProvider = (StreamingCommunityProvider) c04341.L$0;
            o56.d(objWithSslFallback2);
            homeRes = (StreamingCommunityService.HomeRes) new jj().d(StreamingCommunityService.HomeRes.class, inertiaUtils.parseInertiaData((bx0) objWithSslFallback2).toString());
            if (!xv1.a(streamingCommunityProvider.version, homeRes.getVersion())) {
                version = homeRes.getVersion();
                if (version == null) {
                    version = "";
                }
                streamingCommunityProvider.version = version;
            }
            streamingCommunityProvider2 = streamingCommunityProvider;
        } else if (i4 == 2) {
            streamingCommunityProvider2 = (StreamingCommunityProvider) c04341.L$0;
            try {
                o56.d(objWithSslFallback2);
                homeRes2 = (StreamingCommunityService.HomeRes) objWithSslFallback2;
                if (!xv1.a(streamingCommunityProvider2.version, homeRes2.getVersion())) {
                    version2 = homeRes2.getVersion();
                    if (version2 == null) {
                        version2 = "";
                    }
                    streamingCommunityProvider2.version = version2;
                }
                homeRes = (StreamingCommunityService.HomeRes) objWithSslFallback2;
            } catch (Exception unused2) {
                inertiaUtils2 = InertiaUtils.INSTANCE;
                StreamingCommunityProvider$getHome$res$json$2 streamingCommunityProvider$getHome$res$json$3 = new StreamingCommunityProvider$getHome$res$json$2(null);
                c04341.L$0 = streamingCommunityProvider2;
                c04341.L$1 = inertiaUtils2;
                c04341.label = 3;
                objWithSslFallback = streamingCommunityProvider2.withSslFallback(streamingCommunityProvider$getHome$res$json$3, c04341);
                if (objWithSslFallback != tk0Var) {
                    inertiaUtils3 = inertiaUtils2;
                    objWithSslFallback2 = objWithSslFallback;
                    streamingCommunityProvider = streamingCommunityProvider2;
                    homeRes = (StreamingCommunityService.HomeRes) new jj().d(StreamingCommunityService.HomeRes.class, inertiaUtils3.parseInertiaData((bx0) objWithSslFallback2).toString());
                    if (!xv1.a(streamingCommunityProvider.version, homeRes.getVersion())) {
                        version3 = homeRes.getVersion();
                        if (version3 == null) {
                            version3 = "";
                        }
                        streamingCommunityProvider.version = version3;
                    }
                    streamingCommunityProvider2 = streamingCommunityProvider;
                }
                return tk0Var;
            }
        } else {
            if (i4 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            inertiaUtils3 = (InertiaUtils) c04341.L$1;
            streamingCommunityProvider = (StreamingCommunityProvider) c04341.L$0;
            o56.d(objWithSslFallback2);
            homeRes = (StreamingCommunityService.HomeRes) new jj().d(StreamingCommunityService.HomeRes.class, inertiaUtils3.parseInertiaData((bx0) objWithSslFallback2).toString());
            if (!xv1.a(streamingCommunityProvider.version, homeRes.getVersion())) {
                version3 = homeRes.getVersion();
                if (version3 == null) {
                    version3 = "";
                }
                streamingCommunityProvider.version = version3;
            }
            streamingCommunityProvider2 = streamingCommunityProvider;
        }
        xv1.c(homeRes);
        props = homeRes.getProps();
        if (props != null || (sliders = props.getSliders()) == null) {
            sliders = j21.R;
        }
        arrayList = new ArrayList();
        it = sliders.iterator();
        do {
            if (it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!xv1.a(((StreamingCommunityService.Slider) next).getName(), "hero"));
        slider = (StreamingCommunityService.Slider) next;
        if (slider == null) {
            slider = (StreamingCommunityService.Slider) ic0.V(sliders);
        }
        if (slider != null) {
            arrayList.add(new Category("", ic0.p0(getHome$mapTitles(streamingCommunityProvider2, slider.getTitles()), 10)));
        }
        linkedHashSet = new LinkedHashSet();
        if (slider != null) {
            linkedHashSet.add(slider.getName());
        }
        it2 = sliders.iterator();
        while (true) {
            str = "In arrivo";
            if (it2.hasNext()) {
                break;
                break;
            }
            slider2 = (StreamingCommunityService.Slider) it2.next();
            titles2 = slider2.getTitles();
            if (titles2.isEmpty()) {
                if (c24.w(slider2.getName(), "trending", true)) {
                    str = "I titoli del momento";
                } else if (c24.w(slider2.getName(), "latest-movies", true)) {
                    str = "Film aggiunti di recente";
                } else if (c24.w(slider2.getName(), "latest-tv-shows", true)) {
                    str = "Serie TV aggiunte di recente";
                } else if (c24.w(slider2.getName(), "top-10", true)) {
                    str = "Top 10 titoli di oggi";
                } else if (!c24.w(slider2.getName(), "upcoming", true)) {
                    if (c24.w(slider2.getName(), "new-releases", true)) {
                        str = "Nuove uscite";
                    } else {
                        str = null;
                    }
                }
                if (str != null) {
                    arrayList.add(new Category(str, getHome$mapTitles(streamingCommunityProvider2, titles2)));
                    linkedHashSet.add(slider2.getName());
                }
            }
        }
        props2 = homeRes.getProps();
        if (props2 != null || (trending = props2.getTrendingTitles()) == null) {
            props3 = homeRes.getProps();
            if (props3 != null) {
                trending = props3.getTrending();
            } else {
                trending = null;
            }
        }
        qw2 qw2Var11 = new qw2("I titoli del momento", trending);
        props4 = homeRes.getProps();
        if (props4 != null) {
            latestMovies = props4.getLatestMovies();
        } else {
            latestMovies = null;
        }
        qw2 qw2Var12 = new qw2("Film aggiunti di recente", latestMovies);
        props5 = homeRes.getProps();
        if (props5 != null) {
            latestTvShows = props5.getLatestTvShows();
        } else {
            latestTvShows = null;
        }
        qw2 qw2Var13 = new qw2("Serie TV aggiunte di recente", latestTvShows);
        props6 = homeRes.getProps();
        if (props6 != null || (top10 = props6.getTop10Titles()) == null) {
            props7 = homeRes.getProps();
            if (props7 != null) {
                top10 = props7.getTop10();
            } else {
                top10 = null;
            }
        }
        qw2 qw2Var14 = new qw2("Top 10 titoli di oggi", top10);
        props8 = homeRes.getProps();
        if (props8 != null || (upcoming = props8.getUpcomingTitles()) == null) {
            props9 = homeRes.getProps();
            if (props9 != null) {
                upcoming = props9.getUpcoming();
            } else {
                upcoming = null;
            }
        }
        while (r0.hasNext()) {
            String str5 = (String) qw2Var5.R;
            list = (List) qw2Var5.S;
            if (list == null && !list.isEmpty()) {
                arrayList.add(new Category(str5, getHome$mapTitles(streamingCommunityProvider2, list)));
            }
        }
        while (r0.hasNext()) {
            if (linkedHashSet.contains(slider3.getName()) && !slider3.getTitles().isEmpty()) {
                String label = slider3.getLabel();
                if (label == null) {
                    label = slider3.getName();
                }
                arrayList.add(new Category(label, getHome$mapTitles(streamingCommunityProvider2, slider3.getTitles())));
            }
        }
        props10 = homeRes.getProps();
        if (props10 != null) {
            movies = props10.getMovies();
        } else {
            movies = null;
        }
        qw2 qw2Var15 = new qw2("Film", movies);
        props11 = homeRes.getProps();
        if (props11 != null) {
            tvShows = props11.getTvShows();
        } else {
            tvShows = null;
        }
        qw2 qw2Var16 = new qw2("Serie TV", tvShows);
        props12 = homeRes.getProps();
        if (props12 != null) {
            titles = props12.getTitles();
        } else {
            titles = null;
        }
        qw2 qw2Var17 = new qw2("Titoli", titles);
        props13 = homeRes.getProps();
        if (props13 != null) {
            tv = props13.getTv();
        } else {
            tv = null;
        }
        qw2 qw2Var18 = new qw2("TV", tv);
        props14 = homeRes.getProps();
        if (props14 != null) {
            archive = props14.getArchive();
        } else {
            archive = null;
        }
        while (r0.hasNext()) {
            String str6 = (String) qw2Var10.R;
            archivePage = (StreamingCommunityService.ArchivePage) qw2Var10.S;
            if (archivePage == null && (data = archivePage.getData()) != null && !data.isEmpty()) {
                arrayList.add(new Category(str6, getHome$mapTitles(streamingCommunityProvider2, data)));
            }
        }
        arrayList2 = new ArrayList();
        size = arrayList.size();
        i = 0;
        i2 = 0;
        while (i2 < size) {
            obj2 = arrayList.get(i2);
            i2++;
            if (!((Category) obj2).getList().isEmpty()) {
                arrayList2.add(obj2);
            }
        }
        hashSet = new HashSet();
        arrayList3 = new ArrayList();
        size2 = arrayList2.size();
        while (i < size2) {
            obj = arrayList2.get(i);
            i++;
            lowerCase = ((Category) obj).getName().toLowerCase(Locale.ROOT);
            xv1.e(lowerCase, "toLowerCase(...)");
            if (hashSet.add(c24.p0(lowerCase).toString())) {
                arrayList3.add(obj);
            }
        }
        return arrayList3;
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public String getLanguage() {
        String str = this._language;
        if (str != null) {
            return str;
        }
        String providerLanguage = UserPreferences.INSTANCE.getProviderLanguage();
        return providerLanguage == null ? TranslateLanguage.ITALIAN : providerLanguage;
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public String getLogo() {
        String domain = getDomain();
        if (domain.length() == 0) {
            domain = this.DEFAULT_DOMAIN;
        }
        return "https://" + ((Object) domain) + "/apple-touch-icon.png";
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getMovie(String str, qj0<? super Movie> qj0Var) {
        return e86.b(new AnonymousClass2(str, null), qj0Var);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r3v19 */
    /* JADX WARN: Type inference failed for: r3v2, types: [com.streamflixreborn.streamflix.providers.StreamingCommunityProvider$getMovies$1, qj0] */
    /* JADX WARN: Type inference failed for: r3v6 */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getMovies(int i, qj0<? super List<Movie>> qj0Var) {
        StreamingCommunityProvider c04351;
        List<StreamingCommunityService.Show> titlesFromInertiaJson;
        StreamingCommunityProvider streamingCommunityProvider;
        Object next;
        StreamingCommunityProvider streamingCommunityProvider2;
        InertiaUtils inertiaUtils;
        StreamingCommunityProvider streamingCommunityProvider3;
        if (qj0Var instanceof C04351) {
            C04351 c04352 = (C04351) qj0Var;
            int i2 = c04352.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c04352.label = i2 - Integer.MIN_VALUE;
                c04351 = c04352;
            } else {
                c04351 = new C04351(qj0Var);
            }
        } else {
            c04351 = new C04351(qj0Var);
        }
        Object objWithSslFallback = c04351.result;
        Object obj = tk0.R;
        int i3 = c04351.label;
        try {
            if (i3 == 0) {
                o56.d(objWithSslFallback);
                int i4 = (i - 1) * 60;
                try {
                    if (i == 1) {
                        InertiaUtils inertiaUtils2 = InertiaUtils.INSTANCE;
                        rf1 streamingCommunityProvider$getMovies$shows$json$1 = new StreamingCommunityProvider$getMovies$shows$json$1(null);
                        c04351.L$0 = this;
                        c04351.L$1 = inertiaUtils2;
                        c04351.I$0 = i;
                        c04351.label = 1;
                        Object objWithSslFallback2 = withSslFallback(streamingCommunityProvider$getMovies$shows$json$1, c04351);
                        if (objWithSslFallback2 != obj) {
                            inertiaUtils = inertiaUtils2;
                            objWithSslFallback = objWithSslFallback2;
                            streamingCommunityProvider3 = this;
                            titlesFromInertiaJson = streamingCommunityProvider3.getTitlesFromInertiaJson(inertiaUtils.parseInertiaData((bx0) objWithSslFallback));
                            streamingCommunityProvider = streamingCommunityProvider3;
                        }
                    } else {
                        rf1 streamingCommunityProvider$getMovies$shows$1 = new StreamingCommunityProvider$getMovies$shows$1(this, i4, null);
                        c04351.L$0 = this;
                        c04351.I$0 = i;
                        c04351.label = 2;
                        objWithSslFallback = withSslFallback(streamingCommunityProvider$getMovies$shows$1, c04351);
                        if (objWithSslFallback != obj) {
                            streamingCommunityProvider2 = this;
                            titlesFromInertiaJson = ((StreamingCommunityService.ApiArchiveRes) objWithSslFallback).getTitles();
                            streamingCommunityProvider = streamingCommunityProvider2;
                        }
                    }
                    return obj;
                } catch (Exception e) {
                    e = e;
                    c04351 = this;
                    Log.e(c04351.getTAG(), "Error fetching movies page " + i + ": " + e.getMessage());
                    titlesFromInertiaJson = j21.R;
                    streamingCommunityProvider = c04351;
                }
            } else if (i3 == 1) {
                int i5 = c04351.I$0;
                inertiaUtils = (InertiaUtils) c04351.L$1;
                StreamingCommunityProvider streamingCommunityProvider4 = (StreamingCommunityProvider) c04351.L$0;
                o56.d(objWithSslFallback);
                streamingCommunityProvider3 = streamingCommunityProvider4;
                titlesFromInertiaJson = streamingCommunityProvider3.getTitlesFromInertiaJson(inertiaUtils.parseInertiaData((bx0) objWithSslFallback));
                streamingCommunityProvider = streamingCommunityProvider3;
            } else {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                int i6 = c04351.I$0;
                StreamingCommunityProvider streamingCommunityProvider5 = (StreamingCommunityProvider) c04351.L$0;
                o56.d(objWithSslFallback);
                streamingCommunityProvider2 = streamingCommunityProvider5;
                titlesFromInertiaJson = ((StreamingCommunityService.ApiArchiveRes) objWithSslFallback).getTitles();
                streamingCommunityProvider = streamingCommunityProvider2;
            }
        } catch (Exception e2) {
            e = e2;
        }
        ArrayList arrayList = new ArrayList(kc0.B(titlesFromInertiaJson, 10));
        for (StreamingCommunityService.Show show : titlesFromInertiaJson) {
            String strF = sc0.f(show.getId(), "-", show.getSlug());
            String name = show.getName();
            String lastAirDate = show.getLastAirDate();
            String score = show.getScore();
            Double dG = score != null ? i24.g(score) : null;
            Iterator<T> it = show.getImages().iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!xv1.a(((StreamingCommunityService.Image) next).getType(), "poster"));
            StreamingCommunityService.Image image = (StreamingCommunityService.Image) next;
            arrayList.add(new Movie(strF, name, null, lastAirDate, null, null, null, dG, streamingCommunityProvider.getImageLink(image != null ? image.getFilename() : null), null, null, null, null, null, null, null, false, 130676, null));
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i7 = 0;
        while (i7 < size) {
            Object obj2 = arrayList.get(i7);
            i7++;
            if (hashSet.add(((Movie) obj2).getId())) {
                arrayList2.add(obj2);
            }
        }
        return arrayList2;
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public String getName() {
        return xv1.a(getLanguage(), TranslateLanguage.ITALIAN) ? "StreamingCommunity" : "StreamingCommunity (EN)";
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getPeople(String str, int i, qj0<? super People> qj0Var) throws Exception {
        C04361 c04361;
        StreamingCommunityProvider streamingCommunityProvider;
        Object next;
        AppAdapter.Item tvShow;
        String str2 = str;
        if (qj0Var instanceof C04361) {
            c04361 = (C04361) qj0Var;
            int i2 = c04361.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c04361.label = i2 - Integer.MIN_VALUE;
            } else {
                c04361 = new C04361(qj0Var);
            }
        } else {
            c04361 = new C04361(qj0Var);
        }
        Object objWithSslFallback = c04361.result;
        tk0 tk0Var = tk0.R;
        int i3 = c04361.label;
        if (i3 == 0) {
            o56.d(objWithSslFallback);
            StreamingCommunityProvider$getPeople$res$1 streamingCommunityProvider$getPeople$res$1 = new StreamingCommunityProvider$getPeople$res$1(str2, i, this, null);
            c04361.L$0 = this;
            c04361.L$1 = str2;
            c04361.label = 1;
            objWithSslFallback = withSslFallback(streamingCommunityProvider$getPeople$res$1, c04361);
            if (objWithSslFallback == tk0Var) {
                return tk0Var;
            }
            streamingCommunityProvider = this;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str2 = (String) c04361.L$1;
            streamingCommunityProvider = (StreamingCommunityProvider) c04361.L$0;
            o56.d(objWithSslFallback);
        }
        String str3 = str2;
        StreamingCommunityService.SearchRes searchRes = (StreamingCommunityService.SearchRes) objWithSslFallback;
        if (searchRes.getCurrentPage() == null || (searchRes.getLastPage() != null && searchRes.getCurrentPage().intValue() > searchRes.getLastPage().intValue())) {
            return new People(str3, str3, null, null, null, null, null, null, 252, null);
        }
        List<StreamingCommunityService.Show> data = searchRes.getData();
        ArrayList arrayList = new ArrayList(kc0.B(data, 10));
        for (StreamingCommunityService.Show show : data) {
            Iterator<T> it = show.getImages().iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!xv1.a(((StreamingCommunityService.Image) next).getType(), "poster"));
            StreamingCommunityService.Image image = (StreamingCommunityService.Image) next;
            String imageLink = streamingCommunityProvider.getImageLink(image != null ? image.getFilename() : null);
            if (xv1.a(show.getType(), "movie")) {
                String strF = sc0.f(show.getId(), "-", show.getSlug());
                String name = show.getName();
                String lastAirDate = show.getLastAirDate();
                String score = show.getScore();
                tvShow = new Movie(strF, name, null, lastAirDate, null, null, null, score != null ? i24.g(score) : null, imageLink, null, null, null, null, null, null, null, false, 130676, null);
            } else {
                String strF2 = sc0.f(show.getId(), "-", show.getSlug());
                String name2 = show.getName();
                String lastAirDate2 = show.getLastAirDate();
                String score2 = show.getScore();
                tvShow = new TvShow(strF2, name2, null, lastAirDate2, null, null, null, score2 != null ? i24.g(score2) : null, imageLink, null, null, null, null, null, null, null, null, false, 261748, null);
            }
            arrayList.add(tvShow);
        }
        return new People(str3, str3, null, null, null, null, null, arrayList, 124, null);
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getServers(String str, Video.Type type, qj0<? super List<Video.Server>> qj0Var) {
        String string;
        String strP = cd2.p("https://", getDomain(), "/");
        if ((type instanceof Video.Type.Episode) || c24.w(str, "?episode_id=", false)) {
            String lang = getLANG();
            String strI0 = c24.i0(str, "?", str);
            String strF0 = c24.f0(str, "episode_id=", str);
            String strI1 = c24.i0(strF0, "&", strF0);
            String lang2 = getLANG();
            StringBuilder sbU = cd2.u(strP, lang, "/iframe/", strI0, "?episode_id=");
            sbU.append(strI1);
            sbU.append("&next_episode=1&language=");
            sbU.append(lang2);
            string = sbU.toString();
        } else {
            String lang3 = getLANG();
            String strI2 = c24.i0(str, "-", str);
            String lang4 = getLANG();
            StringBuilder sbU2 = cd2.u(strP, lang3, "/iframe/", strI2, "?language=");
            sbU2.append(lang4);
            string = sbU2.toString();
        }
        getTAG();
        c11 c11VarB0 = StreamingCommunityService.Companion.fetchDocumentWithRedirectsAndSslFallback(string, strP, getLanguage()).b0("iframe");
        String strH = c11VarB0 != null ? c11VarB0.h("src") : null;
        if (strH == null) {
            strH = "";
        }
        if (strH.length() != 0) {
            return v66.p(new Video.Server(str, "Vixcloud", strH));
        }
        Log.e(getTAG(), "No iframe found in /iframe/ endpoint");
        return j21.R;
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getTvShow(String str, qj0<? super TvShow> qj0Var) {
        return e86.b(new C04382(str, null), qj0Var);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r3v19 */
    /* JADX WARN: Type inference failed for: r3v2, types: [com.streamflixreborn.streamflix.providers.StreamingCommunityProvider$getTvShows$1, qj0] */
    /* JADX WARN: Type inference failed for: r3v6 */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getTvShows(int i, qj0<? super List<TvShow>> qj0Var) {
        StreamingCommunityProvider c04391;
        List<StreamingCommunityService.Show> titlesFromInertiaJson;
        StreamingCommunityProvider streamingCommunityProvider;
        Object next;
        StreamingCommunityProvider streamingCommunityProvider2;
        InertiaUtils inertiaUtils;
        StreamingCommunityProvider streamingCommunityProvider3;
        if (qj0Var instanceof C04391) {
            C04391 c04392 = (C04391) qj0Var;
            int i2 = c04392.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c04392.label = i2 - Integer.MIN_VALUE;
                c04391 = c04392;
            } else {
                c04391 = new C04391(qj0Var);
            }
        } else {
            c04391 = new C04391(qj0Var);
        }
        Object objWithSslFallback = c04391.result;
        Object obj = tk0.R;
        int i3 = c04391.label;
        try {
            if (i3 == 0) {
                o56.d(objWithSslFallback);
                int i4 = (i - 1) * 60;
                try {
                    if (i == 1) {
                        InertiaUtils inertiaUtils2 = InertiaUtils.INSTANCE;
                        rf1 streamingCommunityProvider$getTvShows$shows$json$1 = new StreamingCommunityProvider$getTvShows$shows$json$1(null);
                        c04391.L$0 = this;
                        c04391.L$1 = inertiaUtils2;
                        c04391.I$0 = i;
                        c04391.label = 1;
                        Object objWithSslFallback2 = withSslFallback(streamingCommunityProvider$getTvShows$shows$json$1, c04391);
                        if (objWithSslFallback2 != obj) {
                            inertiaUtils = inertiaUtils2;
                            objWithSslFallback = objWithSslFallback2;
                            streamingCommunityProvider3 = this;
                            titlesFromInertiaJson = streamingCommunityProvider3.getTitlesFromInertiaJson(inertiaUtils.parseInertiaData((bx0) objWithSslFallback));
                            streamingCommunityProvider = streamingCommunityProvider3;
                        }
                    } else {
                        rf1 streamingCommunityProvider$getTvShows$shows$1 = new StreamingCommunityProvider$getTvShows$shows$1(this, i4, null);
                        c04391.L$0 = this;
                        c04391.I$0 = i;
                        c04391.label = 2;
                        objWithSslFallback = withSslFallback(streamingCommunityProvider$getTvShows$shows$1, c04391);
                        if (objWithSslFallback != obj) {
                            streamingCommunityProvider2 = this;
                            titlesFromInertiaJson = ((StreamingCommunityService.ApiArchiveRes) objWithSslFallback).getTitles();
                            streamingCommunityProvider = streamingCommunityProvider2;
                        }
                    }
                    return obj;
                } catch (Exception e) {
                    e = e;
                    c04391 = this;
                    Log.e(c04391.getTAG(), "Error fetching tv shows page " + i + ": " + e.getMessage());
                    titlesFromInertiaJson = j21.R;
                    streamingCommunityProvider = c04391;
                }
            } else if (i3 == 1) {
                int i5 = c04391.I$0;
                inertiaUtils = (InertiaUtils) c04391.L$1;
                StreamingCommunityProvider streamingCommunityProvider4 = (StreamingCommunityProvider) c04391.L$0;
                o56.d(objWithSslFallback);
                streamingCommunityProvider3 = streamingCommunityProvider4;
                titlesFromInertiaJson = streamingCommunityProvider3.getTitlesFromInertiaJson(inertiaUtils.parseInertiaData((bx0) objWithSslFallback));
                streamingCommunityProvider = streamingCommunityProvider3;
            } else {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                int i6 = c04391.I$0;
                StreamingCommunityProvider streamingCommunityProvider5 = (StreamingCommunityProvider) c04391.L$0;
                o56.d(objWithSslFallback);
                streamingCommunityProvider2 = streamingCommunityProvider5;
                titlesFromInertiaJson = ((StreamingCommunityService.ApiArchiveRes) objWithSslFallback).getTitles();
                streamingCommunityProvider = streamingCommunityProvider2;
            }
        } catch (Exception e2) {
            e = e2;
        }
        ArrayList arrayList = new ArrayList(kc0.B(titlesFromInertiaJson, 10));
        for (StreamingCommunityService.Show show : titlesFromInertiaJson) {
            String strF = sc0.f(show.getId(), "-", show.getSlug());
            String name = show.getName();
            String lastAirDate = show.getLastAirDate();
            String score = show.getScore();
            Double dG = score != null ? i24.g(score) : null;
            Iterator<T> it = show.getImages().iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!xv1.a(((StreamingCommunityService.Image) next).getType(), "poster"));
            StreamingCommunityService.Image image = (StreamingCommunityService.Image) next;
            arrayList.add(new TvShow(strF, name, null, lastAirDate, null, null, null, dG, streamingCommunityProvider.getImageLink(image != null ? image.getFilename() : null), null, null, null, null, null, null, null, null, false, 261748, null));
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i7 = 0;
        while (i7 < size) {
            Object obj2 = arrayList.get(i7);
            i7++;
            if (hashSet.add(((TvShow) obj2).getId())) {
                arrayList2.add(obj2);
            }
        }
        return arrayList2;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x012b, code lost:
    
        if (r13 == r1) goto L43;
     */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object getVideo(com.streamflixreborn.streamflix.models.Video.Server r12, defpackage.qj0<? super com.streamflixreborn.streamflix.models.Video> r13) throws java.lang.Exception {
        /*
            Method dump skipped, instruction units count: 307
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.streamflixreborn.streamflix.providers.StreamingCommunityProvider.getVideo(com.streamflixreborn.streamflix.models.Video$Server, qj0):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object rebuildService(String str, qj0<? super pu4> qj0Var) {
        C04411 c04411;
        StreamingCommunityProvider streamingCommunityProvider;
        go2 go2Var;
        if (qj0Var instanceof C04411) {
            c04411 = (C04411) qj0Var;
            int i = c04411.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c04411.label = i - Integer.MIN_VALUE;
            } else {
                c04411 = new C04411(qj0Var);
            }
        } else {
            c04411 = new C04411(qj0Var);
        }
        Object obj = c04411.result;
        tk0 tk0Var = tk0.R;
        int i2 = c04411.label;
        if (i2 == 0) {
            o56.d(obj);
            go2 go2Var2 = this.mutex;
            c04411.L$0 = this;
            c04411.L$1 = str;
            c04411.L$2 = go2Var2;
            c04411.label = 1;
            jo2 jo2Var = (jo2) go2Var2;
            if (jo2Var.d(c04411) == tk0Var) {
                return tk0Var;
            }
            streamingCommunityProvider = this;
            go2Var = jo2Var;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            go2 go2Var3 = (go2) c04411.L$2;
            String str2 = (String) c04411.L$1;
            streamingCommunityProvider = (StreamingCommunityProvider) c04411.L$0;
            o56.d(obj);
            go2Var = go2Var3;
            str = str2;
        }
        try {
            UserPreferences userPreferences = UserPreferences.INSTANCE;
            String streamingcommunityDomain = userPreferences.getStreamingcommunityDomain();
            if (streamingcommunityDomain != null && streamingcommunityDomain.length() != 0 && !streamingcommunityDomain.equals(streamingCommunityProvider.getDomain()) && !streamingcommunityDomain.equals(str)) {
                str = streamingcommunityDomain;
            }
            streamingCommunityProvider.getTAG();
            String strResolveFinalBaseUrl = streamingCommunityProvider.resolveFinalBaseUrl("https://" + str + "/");
            String strF0 = c24.f0(strResolveFinalBaseUrl, "https://", strResolveFinalBaseUrl);
            String strI0 = c24.i0(strF0, "/", strF0);
            streamingCommunityProvider._domain = strI0;
            userPreferences.setStreamingcommunityDomain(strI0);
            streamingCommunityProvider._serviceLanguage = streamingCommunityProvider.getLanguage();
            streamingCommunityProvider._serviceDomain = strI0;
            streamingCommunityProvider._service = StreamingCommunityService.Companion.build(strResolveFinalBaseUrl, streamingCommunityProvider.getLanguage(), new StreamingCommunityProvider$rebuildService$2$1(streamingCommunityProvider), new StreamingCommunityProvider$rebuildService$2$2(streamingCommunityProvider), streamingCommunityProvider.getLANG());
            return pu4.a;
        } finally {
            ((jo2) go2Var).e(null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0089  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r4v0, types: [int] */
    /* JADX WARN: Type inference failed for: r4v1, types: [com.streamflixreborn.streamflix.providers.StreamingCommunityProvider, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v2, types: [com.streamflixreborn.streamflix.providers.StreamingCommunityProvider] */
    /* JADX WARN: Type inference failed for: r4v24 */
    /* JADX WARN: Type inference failed for: r4v25 */
    /* JADX WARN: Type inference failed for: r4v26 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v9 */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object search(String str, int i, qj0<? super List<? extends AppAdapter.Item>> qj0Var) throws Exception {
        C04421 c04421;
        InertiaUtils inertiaUtils;
        ?? r2;
        ?? r4;
        StreamingCommunityService.HomeRes homeRes;
        List<StreamingCommunityService.Genre> genres;
        StreamingCommunityProvider streamingCommunityProvider;
        StreamingCommunityProvider streamingCommunityProvider2;
        StreamingCommunityService.SearchRes searchRes;
        Object next;
        AppAdapter.Item tvShow;
        if (qj0Var instanceof C04421) {
            c04421 = (C04421) qj0Var;
            int i2 = c04421.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c04421.label = i2 - Integer.MIN_VALUE;
            } else {
                c04421 = new C04421(qj0Var);
            }
        } else {
            c04421 = new C04421(qj0Var);
        }
        Object objWithSslFallback = c04421.result;
        tk0 tk0Var = tk0.R;
        ?? r5 = c04421.label;
        j21 j21Var = j21.R;
        try {
            if (r5 == 0) {
                o56.d(objWithSslFallback);
                if (str.length() == 0) {
                    c04421.L$0 = this;
                    c04421.label = 1;
                    objWithSslFallback = ensureVersion(c04421);
                    if (objWithSslFallback != tk0Var) {
                        streamingCommunityProvider2 = this;
                        StreamingCommunityProvider$search$res$1 streamingCommunityProvider$search$res$1 = new StreamingCommunityProvider$search$res$1((String) objWithSslFallback, null);
                        c04421.L$0 = streamingCommunityProvider2;
                        c04421.label = 2;
                        objWithSslFallback = streamingCommunityProvider2.withSslFallback(streamingCommunityProvider$search$res$1, c04421);
                        r5 = streamingCommunityProvider2;
                        if (objWithSslFallback == tk0Var) {
                        }
                        homeRes = (StreamingCommunityService.HomeRes) objWithSslFallback;
                        r4 = r5;
                    }
                } else {
                    StreamingCommunityProvider$search$res$2 streamingCommunityProvider$search$res$2 = new StreamingCommunityProvider$search$res$2(str, i, this, null);
                    c04421.L$0 = this;
                    c04421.label = 4;
                    objWithSslFallback = withSslFallback(streamingCommunityProvider$search$res$2, c04421);
                    if (objWithSslFallback != tk0Var) {
                        streamingCommunityProvider = this;
                        searchRes = (StreamingCommunityService.SearchRes) objWithSslFallback;
                        if (searchRes.getCurrentPage() != null) {
                        }
                        return j21Var;
                    }
                }
                return tk0Var;
            }
            if (r5 == 1) {
                StreamingCommunityProvider streamingCommunityProvider3 = (StreamingCommunityProvider) c04421.L$0;
                o56.d(objWithSslFallback);
                streamingCommunityProvider2 = streamingCommunityProvider3;
                StreamingCommunityProvider$search$res$1 streamingCommunityProvider$search$res$3 = new StreamingCommunityProvider$search$res$1((String) objWithSslFallback, null);
                c04421.L$0 = streamingCommunityProvider2;
                c04421.label = 2;
                objWithSslFallback = streamingCommunityProvider2.withSslFallback(streamingCommunityProvider$search$res$3, c04421);
                r5 = streamingCommunityProvider2;
                if (objWithSslFallback == tk0Var) {
                    return tk0Var;
                }
            } else if (r5 == 2) {
                StreamingCommunityProvider streamingCommunityProvider4 = (StreamingCommunityProvider) c04421.L$0;
                o56.d(objWithSslFallback);
                r5 = streamingCommunityProvider4;
            } else {
                if (r5 != 3) {
                    if (r5 != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    streamingCommunityProvider = (StreamingCommunityProvider) c04421.L$0;
                    o56.d(objWithSslFallback);
                    searchRes = (StreamingCommunityService.SearchRes) objWithSslFallback;
                    if (searchRes.getCurrentPage() != null || (searchRes.getLastPage() != null && searchRes.getCurrentPage().intValue() > searchRes.getLastPage().intValue())) {
                        return j21Var;
                    }
                    List<StreamingCommunityService.Show> data = searchRes.getData();
                    ArrayList arrayList = new ArrayList(kc0.B(data, 10));
                    for (StreamingCommunityService.Show show : data) {
                        Iterator it = show.getImages().iterator();
                        do {
                            if (!it.hasNext()) {
                                next = null;
                                break;
                            }
                            next = it.next();
                        } while (!xv1.a(((StreamingCommunityService.Image) next).getType(), "poster"));
                        StreamingCommunityService.Image image = (StreamingCommunityService.Image) next;
                        String imageLink = streamingCommunityProvider.getImageLink(image != null ? image.getFilename() : null);
                        if (xv1.a(show.getType(), "movie")) {
                            String strF = sc0.f(show.getId(), "-", show.getSlug());
                            String name = show.getName();
                            String lastAirDate = show.getLastAirDate();
                            String score = show.getScore();
                            tvShow = new Movie(strF, name, null, lastAirDate, null, null, null, score != null ? i24.g(score) : null, imageLink, null, null, null, null, null, null, null, false, 130676, null);
                        } else {
                            String strF2 = sc0.f(show.getId(), "-", show.getSlug());
                            String name2 = show.getName();
                            String lastAirDate2 = show.getLastAirDate();
                            String score2 = show.getScore();
                            tvShow = new TvShow(strF2, name2, null, lastAirDate2, null, null, null, score2 != null ? i24.g(score2) : null, imageLink, null, null, null, null, null, null, null, null, false, 261748, null);
                        }
                        arrayList.add(tvShow);
                    }
                    return arrayList;
                }
                inertiaUtils = (InertiaUtils) c04421.L$1;
                StreamingCommunityProvider streamingCommunityProvider5 = (StreamingCommunityProvider) c04421.L$0;
                o56.d(objWithSslFallback);
                r2 = streamingCommunityProvider5;
                homeRes = (StreamingCommunityService.HomeRes) new jj().d(StreamingCommunityService.HomeRes.class, inertiaUtils.parseInertiaData((bx0) objWithSslFallback).toString());
                r4 = r2;
            }
            homeRes = (StreamingCommunityService.HomeRes) objWithSslFallback;
            r4 = r5;
        } catch (Exception unused) {
            InertiaUtils inertiaUtils2 = InertiaUtils.INSTANCE;
            StreamingCommunityProvider$search$res$json$1 streamingCommunityProvider$search$res$json$1 = new StreamingCommunityProvider$search$res$json$1(null);
            c04421.L$0 = r5;
            c04421.L$1 = inertiaUtils2;
            c04421.label = 3;
            Object objWithSslFallback2 = r5.withSslFallback(streamingCommunityProvider$search$res$json$1, c04421);
            if (objWithSslFallback2 != tk0Var) {
                inertiaUtils = inertiaUtils2;
                objWithSslFallback = objWithSslFallback2;
                r2 = r5;
            }
            return tk0Var;
        }
        if (!xv1.a(r4.version, homeRes.getVersion())) {
            String version = homeRes.getVersion();
            if (version == null) {
                version = "";
            }
            r4.version = version;
        }
        StreamingCommunityService.Props props = homeRes.getProps();
        if (props == null || (genres = props.getGenres()) == null) {
            return j21Var;
        }
        ArrayList arrayList2 = new ArrayList(kc0.B(genres, 10));
        for (StreamingCommunityService.Genre genre : genres) {
            arrayList2.add(new Genre(genre.getId(), genre.getName(), null, 4, null));
        }
        return ic0.o0(new Comparator() { // from class: com.streamflixreborn.streamflix.providers.StreamingCommunityProvider$search$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return d76.b(((Genre) t).getName(), ((Genre) t2).getName());
            }
        }, arrayList2);
    }

    public StreamingCommunityProvider(String str) {
        this._language = str;
        this.mutex = new jo2();
        this.totalCounts = new LinkedHashMap();
        this.DEFAULT_DOMAIN = "streamingunity.cc";
        this.BLOCKED_DOMAINS = cu3.i("streamingcommunityz.green", "streamingunity.club", "streamingunity.bike", "streamingcommunityz.buzz");
        this.baseUrl = "streamingunity.cc";
        this.MAX_SEARCH_RESULTS = 60;
        this.version = "";
    }

    public /* synthetic */ StreamingCommunityProvider(String str, int i, tp0 tp0Var) {
        this((i & 1) != 0 ? null : str);
    }
}
