package com.streamflixreborn.streamflix.providers;

import android.util.Log;
import androidx.media3.ui.DefaultTimeBar;
import com.google.mlkit.nl.translate.TranslateLanguage;
import com.streamflixreborn.streamflix.adapters.AppAdapter;
import com.streamflixreborn.streamflix.extractors.Extractor;
import com.streamflixreborn.streamflix.models.Category;
import com.streamflixreborn.streamflix.models.Episode;
import com.streamflixreborn.streamflix.models.Genre;
import com.streamflixreborn.streamflix.models.Movie;
import com.streamflixreborn.streamflix.models.People;
import com.streamflixreborn.streamflix.models.Season;
import com.streamflixreborn.streamflix.models.Show;
import com.streamflixreborn.streamflix.models.TvShow;
import com.streamflixreborn.streamflix.models.Video;
import com.streamflixreborn.streamflix.utils.DnsResolver;
import com.streamflixreborn.streamflix.utils.TMDb3;
import com.streamflixreborn.streamflix.utils.TmdbUtils;
import com.streamflixreborn.streamflix.utils.UserPreferences;
import com.tanasi.retrofit_jsoup.converter.JsoupConverterFactory;
import defpackage.ae3;
import defpackage.at0;
import defpackage.b56;
import defpackage.b92;
import defpackage.bq1;
import defpackage.bt0;
import defpackage.bx0;
import defpackage.c11;
import defpackage.c24;
import defpackage.cd2;
import defpackage.ck3;
import defpackage.cq1;
import defpackage.d76;
import defpackage.df1;
import defpackage.dk3;
import defpackage.dz;
import defpackage.e02;
import defpackage.e86;
import defpackage.es3;
import defpackage.f11;
import defpackage.hl0;
import defpackage.i24;
import defpackage.ic0;
import defpackage.ic1;
import defpackage.if0;
import defpackage.ig5;
import defpackage.is3;
import defpackage.j21;
import defpackage.j24;
import defpackage.j5;
import defpackage.jc0;
import defpackage.jw0;
import defpackage.jy1;
import defpackage.k24;
import defpackage.kc0;
import defpackage.kg3;
import defpackage.l46;
import defpackage.mg1;
import defpackage.ni3;
import defpackage.nv1;
import defpackage.o56;
import defpackage.og;
import defpackage.oy1;
import defpackage.pu4;
import defpackage.pv1;
import defpackage.q82;
import defpackage.qj0;
import defpackage.qv1;
import defpackage.qv4;
import defpackage.qw2;
import defpackage.qx1;
import defpackage.r73;
import defpackage.r74;
import defpackage.rf1;
import defpackage.rn0;
import defpackage.sc0;
import defpackage.sj0;
import defpackage.sk0;
import defpackage.t00;
import defpackage.tk0;
import defpackage.tp0;
import defpackage.tt2;
import defpackage.u02;
import defpackage.u95;
import defpackage.ul3;
import defpackage.ut2;
import defpackage.v06;
import defpackage.v54;
import defpackage.vk4;
import defpackage.w14;
import defpackage.xv1;
import defpackage.yg;
import defpackage.yh3;
import defpackage.z82;
import defpackage.zq0;
import java.io.File;
import java.net.URL;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class CuevanaEuProvider implements Provider {
    private static final String TAG = "CuevanaEuProvider";
    private static ut2 _client;
    private static CuevanaEuService _service;
    public static final CuevanaEuProvider INSTANCE = new CuevanaEuProvider();
    private static final String name = "Cuevana 3";
    private static final String language = TranslateLanguage.SPANISH;
    private static final qx1 json = ig5.a(CuevanaEuProvider$json$1.INSTANCE);

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class CuevanaEpisode {
        public static final Companion Companion = new Companion(null);

        /* JADX INFO: renamed from: enum, reason: not valid java name */
        private final int f5enum;
        private final String name;
        private final int snum;
        private final String still_path;

        /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
        public static final class Companion {
            public /* synthetic */ Companion(tp0 tp0Var) {
                this();
            }

            public final e02 serializer() {
                return CuevanaEuProvider$CuevanaEpisode$$serializer.INSTANCE;
            }

            private Companion() {
            }
        }

        public /* synthetic */ CuevanaEpisode(int i, int i2, int i3, String str, String str2, is3 is3Var) {
            if (7 != (i & 7)) {
                j5.b(i, 7, CuevanaEuProvider$CuevanaEpisode$$serializer.INSTANCE.getDescriptor());
                throw null;
            }
            this.snum = i2;
            this.f5enum = i3;
            this.name = str;
            if ((i & 8) == 0) {
                this.still_path = null;
            } else {
                this.still_path = str2;
            }
        }

        public static /* synthetic */ CuevanaEpisode copy$default(CuevanaEpisode cuevanaEpisode, int i, int i2, String str, String str2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                i = cuevanaEpisode.snum;
            }
            if ((i3 & 2) != 0) {
                i2 = cuevanaEpisode.f5enum;
            }
            if ((i3 & 4) != 0) {
                str = cuevanaEpisode.name;
            }
            if ((i3 & 8) != 0) {
                str2 = cuevanaEpisode.still_path;
            }
            return cuevanaEpisode.copy(i, i2, str, str2);
        }

        public static final /* synthetic */ void write$Self$app_release(CuevanaEpisode cuevanaEpisode, if0 if0Var, es3 es3Var) {
            int i = cuevanaEpisode.snum;
            if0Var.b();
            if0Var.b();
            if0Var.d();
            if (!if0Var.f() && cuevanaEpisode.still_path == null) {
                return;
            }
            w14 w14Var = w14.a;
            if0Var.e();
        }

        public final int component1() {
            return this.snum;
        }

        public final int component2() {
            return this.f5enum;
        }

        public final String component3() {
            return this.name;
        }

        public final String component4() {
            return this.still_path;
        }

        public final CuevanaEpisode copy(int i, int i2, String str, String str2) {
            xv1.f(str, "name");
            return new CuevanaEpisode(i, i2, str, str2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof CuevanaEpisode)) {
                return false;
            }
            CuevanaEpisode cuevanaEpisode = (CuevanaEpisode) obj;
            return this.snum == cuevanaEpisode.snum && this.f5enum == cuevanaEpisode.f5enum && xv1.a(this.name, cuevanaEpisode.name) && xv1.a(this.still_path, cuevanaEpisode.still_path);
        }

        public final int getEnum() {
            return this.f5enum;
        }

        public final String getName() {
            return this.name;
        }

        public final int getSnum() {
            return this.snum;
        }

        public final String getStill_path() {
            return this.still_path;
        }

        public int hashCode() {
            int iC = sc0.c(cd2.e(this.f5enum, Integer.hashCode(this.snum) * 31, 31), 31, this.name);
            String str = this.still_path;
            return iC + (str == null ? 0 : str.hashCode());
        }

        public String toString() {
            int i = this.snum;
            int i2 = this.f5enum;
            return u95.g(sc0.k(i, i2, "CuevanaEpisode(snum=", ", enum=", ", name="), this.name, ", still_path=", this.still_path, ")");
        }

        public CuevanaEpisode(int i, int i2, String str, String str2) {
            xv1.f(str, "name");
            this.snum = i;
            this.f5enum = i2;
            this.name = str;
            this.still_path = str2;
        }

        public /* synthetic */ CuevanaEpisode(int i, int i2, String str, String str2, int i3, tp0 tp0Var) {
            this(i, i2, str, (i3 & 8) != 0 ? null : str2);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class CuevanaEpisodesResponse {
        private final List<CuevanaEpisode> episodes;
        private final int season;
        public static final Companion Companion = new Companion(null);
        private static final e02[] $childSerializers = {null, new og(CuevanaEuProvider$CuevanaEpisode$$serializer.INSTANCE)};

        /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
        public static final class Companion {
            public /* synthetic */ Companion(tp0 tp0Var) {
                this();
            }

            public final e02 serializer() {
                return CuevanaEuProvider$CuevanaEpisodesResponse$$serializer.INSTANCE;
            }

            private Companion() {
            }
        }

        public /* synthetic */ CuevanaEpisodesResponse(int i, int i2, List list, is3 is3Var) {
            if (3 != (i & 3)) {
                j5.b(i, 3, CuevanaEuProvider$CuevanaEpisodesResponse$$serializer.INSTANCE.getDescriptor());
                throw null;
            }
            this.season = i2;
            this.episodes = list;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ CuevanaEpisodesResponse copy$default(CuevanaEpisodesResponse cuevanaEpisodesResponse, int i, List list, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = cuevanaEpisodesResponse.season;
            }
            if ((i2 & 2) != 0) {
                list = cuevanaEpisodesResponse.episodes;
            }
            return cuevanaEpisodesResponse.copy(i, list);
        }

        public static final /* synthetic */ void write$Self$app_release(CuevanaEpisodesResponse cuevanaEpisodesResponse, if0 if0Var, es3 es3Var) {
            e02[] e02VarArr = $childSerializers;
            int i = cuevanaEpisodesResponse.season;
            if0Var.b();
            e02 e02Var = e02VarArr[1];
            if0Var.a();
        }

        public final int component1() {
            return this.season;
        }

        public final List<CuevanaEpisode> component2() {
            return this.episodes;
        }

        public final CuevanaEpisodesResponse copy(int i, List<CuevanaEpisode> list) {
            xv1.f(list, "episodes");
            return new CuevanaEpisodesResponse(i, list);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof CuevanaEpisodesResponse)) {
                return false;
            }
            CuevanaEpisodesResponse cuevanaEpisodesResponse = (CuevanaEpisodesResponse) obj;
            return this.season == cuevanaEpisodesResponse.season && xv1.a(this.episodes, cuevanaEpisodesResponse.episodes);
        }

        public final List<CuevanaEpisode> getEpisodes() {
            return this.episodes;
        }

        public final int getSeason() {
            return this.season;
        }

        public int hashCode() {
            return this.episodes.hashCode() + (Integer.hashCode(this.season) * 31);
        }

        public String toString() {
            return "CuevanaEpisodesResponse(season=" + this.season + ", episodes=" + this.episodes + ")";
        }

        public CuevanaEpisodesResponse(int i, List<CuevanaEpisode> list) {
            xv1.f(list, "episodes");
            this.season = i;
            this.episodes = list;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public interface CuevanaEuService {
        @mg1
        Object getPage(@qv4 String str, qj0<? super bx0> qj0Var);
    }

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class FastApiEnvelope<T> {
        private static final es3 $cachedDescriptor;
        public static final Companion Companion = new Companion(null);
        private final T data;
        private final boolean error;
        private final String message;

        /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
        public static final class Companion {
            public /* synthetic */ Companion(tp0 tp0Var) {
                this();
            }

            public final <T0> e02 serializer(e02 e02Var) {
                xv1.f(e02Var, "typeSerial0");
                return new CuevanaEuProvider$FastApiEnvelope$$serializer(e02Var);
            }

            private Companion() {
            }
        }

        static {
            r73 r73Var = new r73("com.streamflixreborn.streamflix.providers.CuevanaEuProvider.FastApiEnvelope", null, 3);
            r73Var.j("error", true);
            r73Var.j("message", true);
            r73Var.j("data", true);
            $cachedDescriptor = r73Var;
        }

        public FastApiEnvelope() {
            this(false, (String) null, (Object) null, 7, (tp0) null);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ FastApiEnvelope copy$default(FastApiEnvelope fastApiEnvelope, boolean z, String str, Object obj, int i, Object obj2) {
            if ((i & 1) != 0) {
                z = fastApiEnvelope.error;
            }
            if ((i & 2) != 0) {
                str = fastApiEnvelope.message;
            }
            if ((i & 4) != 0) {
                obj = fastApiEnvelope.data;
            }
            return fastApiEnvelope.copy(z, str, obj);
        }

        public static final /* synthetic */ void write$Self$app_release(FastApiEnvelope fastApiEnvelope, if0 if0Var, es3 es3Var, e02 e02Var) {
            if (if0Var.f() || fastApiEnvelope.error) {
                boolean z = fastApiEnvelope.error;
                if0Var.c();
            }
            if (if0Var.f() || fastApiEnvelope.message != null) {
                w14 w14Var = w14.a;
                String str = fastApiEnvelope.message;
                if0Var.e();
            }
            if (!if0Var.f() && fastApiEnvelope.data == null) {
                return;
            }
            T t = fastApiEnvelope.data;
            if0Var.e();
        }

        public final boolean component1() {
            return this.error;
        }

        public final String component2() {
            return this.message;
        }

        public final T component3() {
            return this.data;
        }

        public final FastApiEnvelope<T> copy(boolean z, String str, T t) {
            return new FastApiEnvelope<>(z, str, t);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof FastApiEnvelope)) {
                return false;
            }
            FastApiEnvelope fastApiEnvelope = (FastApiEnvelope) obj;
            return this.error == fastApiEnvelope.error && xv1.a(this.message, fastApiEnvelope.message) && xv1.a(this.data, fastApiEnvelope.data);
        }

        public final T getData() {
            return this.data;
        }

        public final boolean getError() {
            return this.error;
        }

        public final String getMessage() {
            return this.message;
        }

        public int hashCode() {
            int iHashCode = Boolean.hashCode(this.error) * 31;
            String str = this.message;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            T t = this.data;
            return iHashCode2 + (t != null ? t.hashCode() : 0);
        }

        public String toString() {
            return "FastApiEnvelope(error=" + this.error + ", message=" + this.message + ", data=" + this.data + ")";
        }

        /* JADX WARN: Multi-variable type inference failed */
        public /* synthetic */ FastApiEnvelope(int i, boolean z, String str, Object obj, is3 is3Var) {
            this.error = (i & 1) == 0 ? false : z;
            if ((i & 2) == 0) {
                this.message = null;
            } else {
                this.message = str;
            }
            if ((i & 4) == 0) {
                this.data = null;
            } else {
                this.data = obj;
            }
        }

        public FastApiEnvelope(boolean z, String str, T t) {
            this.error = z;
            this.message = str;
            this.data = t;
        }

        public /* synthetic */ FastApiEnvelope(boolean z, String str, Object obj, int i, tp0 tp0Var) {
            this((i & 1) != 0 ? false : z, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : obj);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class FastApiEpisodeListData {
        private final FastApiPagination pagination;
        private final List<FastApiEpisodeSummary> posts;
        private final List<String> seasons;
        public static final Companion Companion = new Companion(null);
        private static final e02[] $childSerializers = {new og(CuevanaEuProvider$FastApiEpisodeSummary$$serializer.INSTANCE), new og(w14.a), null};

        /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
        public static final class Companion {
            public /* synthetic */ Companion(tp0 tp0Var) {
                this();
            }

            public final e02 serializer() {
                return CuevanaEuProvider$FastApiEpisodeListData$$serializer.INSTANCE;
            }

            private Companion() {
            }
        }

        public FastApiEpisodeListData() {
            this((List) null, (List) null, (FastApiPagination) null, 7, (tp0) null);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ FastApiEpisodeListData copy$default(FastApiEpisodeListData fastApiEpisodeListData, List list, List list2, FastApiPagination fastApiPagination, int i, Object obj) {
            if ((i & 1) != 0) {
                list = fastApiEpisodeListData.posts;
            }
            if ((i & 2) != 0) {
                list2 = fastApiEpisodeListData.seasons;
            }
            if ((i & 4) != 0) {
                fastApiPagination = fastApiEpisodeListData.pagination;
            }
            return fastApiEpisodeListData.copy(list, list2, fastApiPagination);
        }

        public static final /* synthetic */ void write$Self$app_release(FastApiEpisodeListData fastApiEpisodeListData, if0 if0Var, es3 es3Var) {
            e02[] e02VarArr = $childSerializers;
            boolean zF = if0Var.f();
            j21 j21Var = j21.R;
            if (zF || !xv1.a(fastApiEpisodeListData.posts, j21Var)) {
                e02 e02Var = e02VarArr[0];
                List<FastApiEpisodeSummary> list = fastApiEpisodeListData.posts;
                if0Var.a();
            }
            if (if0Var.f() || !xv1.a(fastApiEpisodeListData.seasons, j21Var)) {
                e02 e02Var2 = e02VarArr[1];
                List<String> list2 = fastApiEpisodeListData.seasons;
                if0Var.a();
            }
            if (!if0Var.f() && fastApiEpisodeListData.pagination == null) {
                return;
            }
            CuevanaEuProvider$FastApiPagination$$serializer cuevanaEuProvider$FastApiPagination$$serializer = CuevanaEuProvider$FastApiPagination$$serializer.INSTANCE;
            FastApiPagination fastApiPagination = fastApiEpisodeListData.pagination;
            if0Var.e();
        }

        public final List<FastApiEpisodeSummary> component1() {
            return this.posts;
        }

        public final List<String> component2() {
            return this.seasons;
        }

        public final FastApiPagination component3() {
            return this.pagination;
        }

        public final FastApiEpisodeListData copy(List<FastApiEpisodeSummary> list, List<String> list2, FastApiPagination fastApiPagination) {
            xv1.f(list, "posts");
            xv1.f(list2, "seasons");
            return new FastApiEpisodeListData(list, list2, fastApiPagination);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof FastApiEpisodeListData)) {
                return false;
            }
            FastApiEpisodeListData fastApiEpisodeListData = (FastApiEpisodeListData) obj;
            return xv1.a(this.posts, fastApiEpisodeListData.posts) && xv1.a(this.seasons, fastApiEpisodeListData.seasons) && xv1.a(this.pagination, fastApiEpisodeListData.pagination);
        }

        public final FastApiPagination getPagination() {
            return this.pagination;
        }

        public final List<FastApiEpisodeSummary> getPosts() {
            return this.posts;
        }

        public final List<String> getSeasons() {
            return this.seasons;
        }

        public int hashCode() {
            int i = cd2.i(this.seasons, this.posts.hashCode() * 31, 31);
            FastApiPagination fastApiPagination = this.pagination;
            return i + (fastApiPagination == null ? 0 : fastApiPagination.hashCode());
        }

        public String toString() {
            return "FastApiEpisodeListData(posts=" + this.posts + ", seasons=" + this.seasons + ", pagination=" + this.pagination + ")";
        }

        public /* synthetic */ FastApiEpisodeListData(int i, List list, List list2, FastApiPagination fastApiPagination, is3 is3Var) {
            int i2 = i & 1;
            j21 j21Var = j21.R;
            if (i2 == 0) {
                this.posts = j21Var;
            } else {
                this.posts = list;
            }
            if ((i & 2) == 0) {
                this.seasons = j21Var;
            } else {
                this.seasons = list2;
            }
            if ((i & 4) == 0) {
                this.pagination = null;
            } else {
                this.pagination = fastApiPagination;
            }
        }

        public FastApiEpisodeListData(List<FastApiEpisodeSummary> list, List<String> list2, FastApiPagination fastApiPagination) {
            xv1.f(list, "posts");
            xv1.f(list2, "seasons");
            this.posts = list;
            this.seasons = list2;
            this.pagination = fastApiPagination;
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public /* synthetic */ FastApiEpisodeListData(List list, List list2, FastApiPagination fastApiPagination, int i, tp0 tp0Var) {
            int i2 = i & 1;
            j21 j21Var = j21.R;
            this(i2 != 0 ? j21Var : list, (i & 2) != 0 ? j21Var : list2, (i & 4) != 0 ? null : fastApiPagination);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class FastApiEpisodeSingleData {
        public static final Companion Companion = new Companion(null);
        private final FastApiEpisodeSummary episode;
        private final FastApiSinglePost serie;

        /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
        public static final class Companion {
            public /* synthetic */ Companion(tp0 tp0Var) {
                this();
            }

            public final e02 serializer() {
                return CuevanaEuProvider$FastApiEpisodeSingleData$$serializer.INSTANCE;
            }

            private Companion() {
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public FastApiEpisodeSingleData() {
            this((FastApiEpisodeSummary) null, (FastApiSinglePost) (0 == true ? 1 : 0), 3, (tp0) (0 == true ? 1 : 0));
        }

        public static /* synthetic */ FastApiEpisodeSingleData copy$default(FastApiEpisodeSingleData fastApiEpisodeSingleData, FastApiEpisodeSummary fastApiEpisodeSummary, FastApiSinglePost fastApiSinglePost, int i, Object obj) {
            if ((i & 1) != 0) {
                fastApiEpisodeSummary = fastApiEpisodeSingleData.episode;
            }
            if ((i & 2) != 0) {
                fastApiSinglePost = fastApiEpisodeSingleData.serie;
            }
            return fastApiEpisodeSingleData.copy(fastApiEpisodeSummary, fastApiSinglePost);
        }

        public static final /* synthetic */ void write$Self$app_release(FastApiEpisodeSingleData fastApiEpisodeSingleData, if0 if0Var, es3 es3Var) {
            if (if0Var.f() || fastApiEpisodeSingleData.episode != null) {
                CuevanaEuProvider$FastApiEpisodeSummary$$serializer cuevanaEuProvider$FastApiEpisodeSummary$$serializer = CuevanaEuProvider$FastApiEpisodeSummary$$serializer.INSTANCE;
                FastApiEpisodeSummary fastApiEpisodeSummary = fastApiEpisodeSingleData.episode;
                if0Var.e();
            }
            if (!if0Var.f() && fastApiEpisodeSingleData.serie == null) {
                return;
            }
            CuevanaEuProvider$FastApiSinglePost$$serializer cuevanaEuProvider$FastApiSinglePost$$serializer = CuevanaEuProvider$FastApiSinglePost$$serializer.INSTANCE;
            FastApiSinglePost fastApiSinglePost = fastApiEpisodeSingleData.serie;
            if0Var.e();
        }

        public final FastApiEpisodeSummary component1() {
            return this.episode;
        }

        public final FastApiSinglePost component2() {
            return this.serie;
        }

        public final FastApiEpisodeSingleData copy(FastApiEpisodeSummary fastApiEpisodeSummary, FastApiSinglePost fastApiSinglePost) {
            return new FastApiEpisodeSingleData(fastApiEpisodeSummary, fastApiSinglePost);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof FastApiEpisodeSingleData)) {
                return false;
            }
            FastApiEpisodeSingleData fastApiEpisodeSingleData = (FastApiEpisodeSingleData) obj;
            return xv1.a(this.episode, fastApiEpisodeSingleData.episode) && xv1.a(this.serie, fastApiEpisodeSingleData.serie);
        }

        public final FastApiEpisodeSummary getEpisode() {
            return this.episode;
        }

        public final FastApiSinglePost getSerie() {
            return this.serie;
        }

        public int hashCode() {
            FastApiEpisodeSummary fastApiEpisodeSummary = this.episode;
            int iHashCode = (fastApiEpisodeSummary == null ? 0 : fastApiEpisodeSummary.hashCode()) * 31;
            FastApiSinglePost fastApiSinglePost = this.serie;
            return iHashCode + (fastApiSinglePost != null ? fastApiSinglePost.hashCode() : 0);
        }

        public String toString() {
            return "FastApiEpisodeSingleData(episode=" + this.episode + ", serie=" + this.serie + ")";
        }

        public /* synthetic */ FastApiEpisodeSingleData(int i, FastApiEpisodeSummary fastApiEpisodeSummary, FastApiSinglePost fastApiSinglePost, is3 is3Var) {
            if ((i & 1) == 0) {
                this.episode = null;
            } else {
                this.episode = fastApiEpisodeSummary;
            }
            if ((i & 2) == 0) {
                this.serie = null;
            } else {
                this.serie = fastApiSinglePost;
            }
        }

        public FastApiEpisodeSingleData(FastApiEpisodeSummary fastApiEpisodeSummary, FastApiSinglePost fastApiSinglePost) {
            this.episode = fastApiEpisodeSummary;
            this.serie = fastApiSinglePost;
        }

        public /* synthetic */ FastApiEpisodeSingleData(FastApiEpisodeSummary fastApiEpisodeSummary, FastApiSinglePost fastApiSinglePost, int i, tp0 tp0Var) {
            this((i & 1) != 0 ? null : fastApiEpisodeSummary, (i & 2) != 0 ? null : fastApiSinglePost);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class FastApiEpisodeSummary {
        public static final Companion Companion = new Companion(null);
        private final int _id;
        private final String date;
        private final int episode_number;
        private final String episode_type;
        private final String overview;
        private final String runtime;
        private final int season_number;
        private final String show_id;
        private final String slug;
        private final String still_path;
        private final String title;
        private final String type;
        private final String vote_average;
        private final String vote_count;

        /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
        public static final class Companion {
            public /* synthetic */ Companion(tp0 tp0Var) {
                this();
            }

            public final e02 serializer() {
                return CuevanaEuProvider$FastApiEpisodeSummary$$serializer.INSTANCE;
            }

            private Companion() {
            }
        }

        public /* synthetic */ FastApiEpisodeSummary(int i, int i2, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, int i3, int i4, is3 is3Var) {
            if (12315 != (i & 12315)) {
                j5.b(i, 12315, CuevanaEuProvider$FastApiEpisodeSummary$$serializer.INSTANCE.getDescriptor());
                throw null;
            }
            this._id = i2;
            this.title = str;
            if ((i & 4) == 0) {
                this.date = null;
            } else {
                this.date = str2;
            }
            this.slug = str3;
            this.type = str4;
            if ((i & 32) == 0) {
                this.episode_type = null;
            } else {
                this.episode_type = str5;
            }
            if ((i & 64) == 0) {
                this.overview = null;
            } else {
                this.overview = str6;
            }
            if ((i & 128) == 0) {
                this.runtime = null;
            } else {
                this.runtime = str7;
            }
            if ((i & 256) == 0) {
                this.show_id = null;
            } else {
                this.show_id = str8;
            }
            if ((i & 512) == 0) {
                this.still_path = null;
            } else {
                this.still_path = str9;
            }
            if ((i & 1024) == 0) {
                this.vote_average = null;
            } else {
                this.vote_average = str10;
            }
            if ((i & 2048) == 0) {
                this.vote_count = null;
            } else {
                this.vote_count = str11;
            }
            this.season_number = i3;
            this.episode_number = i4;
        }

        public static final /* synthetic */ void write$Self$app_release(FastApiEpisodeSummary fastApiEpisodeSummary, if0 if0Var, es3 es3Var) {
            int i = fastApiEpisodeSummary._id;
            if0Var.b();
            if0Var.d();
            if (if0Var.f() || fastApiEpisodeSummary.date != null) {
                w14 w14Var = w14.a;
                if0Var.e();
            }
            if0Var.d();
            if0Var.d();
            if (if0Var.f() || fastApiEpisodeSummary.episode_type != null) {
                w14 w14Var2 = w14.a;
                if0Var.e();
            }
            if (if0Var.f() || fastApiEpisodeSummary.overview != null) {
                w14 w14Var3 = w14.a;
                if0Var.e();
            }
            if (if0Var.f() || fastApiEpisodeSummary.runtime != null) {
                w14 w14Var4 = w14.a;
                if0Var.e();
            }
            if (if0Var.f() || fastApiEpisodeSummary.show_id != null) {
                w14 w14Var5 = w14.a;
                if0Var.e();
            }
            if (if0Var.f() || fastApiEpisodeSummary.still_path != null) {
                w14 w14Var6 = w14.a;
                if0Var.e();
            }
            if (if0Var.f() || fastApiEpisodeSummary.vote_average != null) {
                w14 w14Var7 = w14.a;
                if0Var.e();
            }
            if (if0Var.f() || fastApiEpisodeSummary.vote_count != null) {
                w14 w14Var8 = w14.a;
                if0Var.e();
            }
            if0Var.b();
            if0Var.b();
        }

        public final int component1() {
            return this._id;
        }

        public final String component10() {
            return this.still_path;
        }

        public final String component11() {
            return this.vote_average;
        }

        public final String component12() {
            return this.vote_count;
        }

        public final int component13() {
            return this.season_number;
        }

        public final int component14() {
            return this.episode_number;
        }

        public final String component2() {
            return this.title;
        }

        public final String component3() {
            return this.date;
        }

        public final String component4() {
            return this.slug;
        }

        public final String component5() {
            return this.type;
        }

        public final String component6() {
            return this.episode_type;
        }

        public final String component7() {
            return this.overview;
        }

        public final String component8() {
            return this.runtime;
        }

        public final String component9() {
            return this.show_id;
        }

        public final FastApiEpisodeSummary copy(int i, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, int i2, int i3) {
            xv1.f(str, "title");
            xv1.f(str3, "slug");
            xv1.f(str4, "type");
            return new FastApiEpisodeSummary(i, str, str2, str3, str4, str5, str6, str7, str8, str9, str10, str11, i2, i3);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof FastApiEpisodeSummary)) {
                return false;
            }
            FastApiEpisodeSummary fastApiEpisodeSummary = (FastApiEpisodeSummary) obj;
            return this._id == fastApiEpisodeSummary._id && xv1.a(this.title, fastApiEpisodeSummary.title) && xv1.a(this.date, fastApiEpisodeSummary.date) && xv1.a(this.slug, fastApiEpisodeSummary.slug) && xv1.a(this.type, fastApiEpisodeSummary.type) && xv1.a(this.episode_type, fastApiEpisodeSummary.episode_type) && xv1.a(this.overview, fastApiEpisodeSummary.overview) && xv1.a(this.runtime, fastApiEpisodeSummary.runtime) && xv1.a(this.show_id, fastApiEpisodeSummary.show_id) && xv1.a(this.still_path, fastApiEpisodeSummary.still_path) && xv1.a(this.vote_average, fastApiEpisodeSummary.vote_average) && xv1.a(this.vote_count, fastApiEpisodeSummary.vote_count) && this.season_number == fastApiEpisodeSummary.season_number && this.episode_number == fastApiEpisodeSummary.episode_number;
        }

        public final String getDate() {
            return this.date;
        }

        public final int getEpisode_number() {
            return this.episode_number;
        }

        public final String getEpisode_type() {
            return this.episode_type;
        }

        public final String getOverview() {
            return this.overview;
        }

        public final String getRuntime() {
            return this.runtime;
        }

        public final int getSeason_number() {
            return this.season_number;
        }

        public final String getShow_id() {
            return this.show_id;
        }

        public final String getSlug() {
            return this.slug;
        }

        public final String getStill_path() {
            return this.still_path;
        }

        public final String getTitle() {
            return this.title;
        }

        public final String getType() {
            return this.type;
        }

        public final String getVote_average() {
            return this.vote_average;
        }

        public final String getVote_count() {
            return this.vote_count;
        }

        public final int get_id() {
            return this._id;
        }

        public int hashCode() {
            int iC = sc0.c(Integer.hashCode(this._id) * 31, 31, this.title);
            String str = this.date;
            int iC2 = sc0.c(sc0.c((iC + (str == null ? 0 : str.hashCode())) * 31, 31, this.slug), 31, this.type);
            String str2 = this.episode_type;
            int iHashCode = (iC2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.overview;
            int iHashCode2 = (iHashCode + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.runtime;
            int iHashCode3 = (iHashCode2 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.show_id;
            int iHashCode4 = (iHashCode3 + (str5 == null ? 0 : str5.hashCode())) * 31;
            String str6 = this.still_path;
            int iHashCode5 = (iHashCode4 + (str6 == null ? 0 : str6.hashCode())) * 31;
            String str7 = this.vote_average;
            int iHashCode6 = (iHashCode5 + (str7 == null ? 0 : str7.hashCode())) * 31;
            String str8 = this.vote_count;
            return Integer.hashCode(this.episode_number) + cd2.e(this.season_number, (iHashCode6 + (str8 != null ? str8.hashCode() : 0)) * 31, 31);
        }

        public String toString() {
            int i = this._id;
            String str = this.title;
            String str2 = this.date;
            String str3 = this.slug;
            String str4 = this.type;
            String str5 = this.episode_type;
            String str6 = this.overview;
            String str7 = this.runtime;
            String str8 = this.show_id;
            String str9 = this.still_path;
            String str10 = this.vote_average;
            String str11 = this.vote_count;
            int i2 = this.season_number;
            int i3 = this.episode_number;
            StringBuilder sbH = u95.h("FastApiEpisodeSummary(_id=", ", title=", str, ", date=", i);
            sc0.u(sbH, str2, ", slug=", str3, ", type=");
            sc0.u(sbH, str4, ", episode_type=", str5, ", overview=");
            sc0.u(sbH, str6, ", runtime=", str7, ", show_id=");
            sc0.u(sbH, str8, ", still_path=", str9, ", vote_average=");
            sc0.u(sbH, str10, ", vote_count=", str11, ", season_number=");
            sbH.append(i2);
            sbH.append(", episode_number=");
            sbH.append(i3);
            sbH.append(")");
            return sbH.toString();
        }

        public FastApiEpisodeSummary(int i, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, int i2, int i3) {
            xv1.f(str, "title");
            xv1.f(str3, "slug");
            xv1.f(str4, "type");
            this._id = i;
            this.title = str;
            this.date = str2;
            this.slug = str3;
            this.type = str4;
            this.episode_type = str5;
            this.overview = str6;
            this.runtime = str7;
            this.show_id = str8;
            this.still_path = str9;
            this.vote_average = str10;
            this.vote_count = str11;
            this.season_number = i2;
            this.episode_number = i3;
        }

        public /* synthetic */ FastApiEpisodeSummary(int i, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, int i2, int i3, int i4, tp0 tp0Var) {
            this(i, str, (i4 & 4) != 0 ? null : str2, str3, str4, (i4 & 32) != 0 ? null : str5, (i4 & 64) != 0 ? null : str6, (i4 & 128) != 0 ? null : str7, (i4 & 256) != 0 ? null : str8, (i4 & 512) != 0 ? null : str9, (i4 & 1024) != 0 ? null : str10, (i4 & 2048) != 0 ? null : str11, i2, i3);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class FastApiImages {
        public static final Companion Companion = new Companion(null);
        private final String backdrop;
        private final String logo;
        private final String poster;

        /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
        public static final class Companion {
            public /* synthetic */ Companion(tp0 tp0Var) {
                this();
            }

            public final e02 serializer() {
                return CuevanaEuProvider$FastApiImages$$serializer.INSTANCE;
            }

            private Companion() {
            }
        }

        public FastApiImages() {
            this((String) null, (String) null, (String) null, 7, (tp0) null);
        }

        public static /* synthetic */ FastApiImages copy$default(FastApiImages fastApiImages, String str, String str2, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                str = fastApiImages.poster;
            }
            if ((i & 2) != 0) {
                str2 = fastApiImages.backdrop;
            }
            if ((i & 4) != 0) {
                str3 = fastApiImages.logo;
            }
            return fastApiImages.copy(str, str2, str3);
        }

        public static final /* synthetic */ void write$Self$app_release(FastApiImages fastApiImages, if0 if0Var, es3 es3Var) {
            if (if0Var.f() || fastApiImages.poster != null) {
                w14 w14Var = w14.a;
                String str = fastApiImages.poster;
                if0Var.e();
            }
            if (if0Var.f() || fastApiImages.backdrop != null) {
                w14 w14Var2 = w14.a;
                String str2 = fastApiImages.backdrop;
                if0Var.e();
            }
            if (!if0Var.f() && fastApiImages.logo == null) {
                return;
            }
            w14 w14Var3 = w14.a;
            String str3 = fastApiImages.logo;
            if0Var.e();
        }

        public final String component1() {
            return this.poster;
        }

        public final String component2() {
            return this.backdrop;
        }

        public final String component3() {
            return this.logo;
        }

        public final FastApiImages copy(String str, String str2, String str3) {
            return new FastApiImages(str, str2, str3);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof FastApiImages)) {
                return false;
            }
            FastApiImages fastApiImages = (FastApiImages) obj;
            return xv1.a(this.poster, fastApiImages.poster) && xv1.a(this.backdrop, fastApiImages.backdrop) && xv1.a(this.logo, fastApiImages.logo);
        }

        public final String getBackdrop() {
            return this.backdrop;
        }

        public final String getLogo() {
            return this.logo;
        }

        public final String getPoster() {
            return this.poster;
        }

        public int hashCode() {
            String str = this.poster;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.backdrop;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.logo;
            return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
        }

        public String toString() {
            String str = this.poster;
            String str2 = this.backdrop;
            return sc0.i(t00.t("FastApiImages(poster=", str, ", backdrop=", str2, ", logo="), this.logo, ")");
        }

        public /* synthetic */ FastApiImages(int i, String str, String str2, String str3, is3 is3Var) {
            if ((i & 1) == 0) {
                this.poster = null;
            } else {
                this.poster = str;
            }
            if ((i & 2) == 0) {
                this.backdrop = null;
            } else {
                this.backdrop = str2;
            }
            if ((i & 4) == 0) {
                this.logo = null;
            } else {
                this.logo = str3;
            }
        }

        public FastApiImages(String str, String str2, String str3) {
            this.poster = str;
            this.backdrop = str2;
            this.logo = str3;
        }

        public /* synthetic */ FastApiImages(String str, String str2, String str3, int i, tp0 tp0Var) {
            this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class FastApiPageData {
        private final FastApiPagination pagination;
        private final List<FastApiSinglePost> posts;
        public static final Companion Companion = new Companion(null);
        private static final e02[] $childSerializers = {new og(CuevanaEuProvider$FastApiSinglePost$$serializer.INSTANCE), null};

        /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
        public static final class Companion {
            public /* synthetic */ Companion(tp0 tp0Var) {
                this();
            }

            public final e02 serializer() {
                return CuevanaEuProvider$FastApiPageData$$serializer.INSTANCE;
            }

            private Companion() {
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public FastApiPageData() {
            this((List) null, (FastApiPagination) (0 == true ? 1 : 0), 3, (tp0) (0 == true ? 1 : 0));
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ FastApiPageData copy$default(FastApiPageData fastApiPageData, List list, FastApiPagination fastApiPagination, int i, Object obj) {
            if ((i & 1) != 0) {
                list = fastApiPageData.posts;
            }
            if ((i & 2) != 0) {
                fastApiPagination = fastApiPageData.pagination;
            }
            return fastApiPageData.copy(list, fastApiPagination);
        }

        public static final /* synthetic */ void write$Self$app_release(FastApiPageData fastApiPageData, if0 if0Var, es3 es3Var) {
            e02[] e02VarArr = $childSerializers;
            if (if0Var.f() || !xv1.a(fastApiPageData.posts, j21.R)) {
                e02 e02Var = e02VarArr[0];
                List<FastApiSinglePost> list = fastApiPageData.posts;
                if0Var.a();
            }
            if (!if0Var.f() && fastApiPageData.pagination == null) {
                return;
            }
            CuevanaEuProvider$FastApiPagination$$serializer cuevanaEuProvider$FastApiPagination$$serializer = CuevanaEuProvider$FastApiPagination$$serializer.INSTANCE;
            FastApiPagination fastApiPagination = fastApiPageData.pagination;
            if0Var.e();
        }

        public final List<FastApiSinglePost> component1() {
            return this.posts;
        }

        public final FastApiPagination component2() {
            return this.pagination;
        }

        public final FastApiPageData copy(List<FastApiSinglePost> list, FastApiPagination fastApiPagination) {
            xv1.f(list, "posts");
            return new FastApiPageData(list, fastApiPagination);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof FastApiPageData)) {
                return false;
            }
            FastApiPageData fastApiPageData = (FastApiPageData) obj;
            return xv1.a(this.posts, fastApiPageData.posts) && xv1.a(this.pagination, fastApiPageData.pagination);
        }

        public final FastApiPagination getPagination() {
            return this.pagination;
        }

        public final List<FastApiSinglePost> getPosts() {
            return this.posts;
        }

        public int hashCode() {
            int iHashCode = this.posts.hashCode() * 31;
            FastApiPagination fastApiPagination = this.pagination;
            return iHashCode + (fastApiPagination == null ? 0 : fastApiPagination.hashCode());
        }

        public String toString() {
            return "FastApiPageData(posts=" + this.posts + ", pagination=" + this.pagination + ")";
        }

        public /* synthetic */ FastApiPageData(int i, List list, FastApiPagination fastApiPagination, is3 is3Var) {
            this.posts = (i & 1) == 0 ? j21.R : list;
            if ((i & 2) == 0) {
                this.pagination = null;
            } else {
                this.pagination = fastApiPagination;
            }
        }

        public FastApiPageData(List<FastApiSinglePost> list, FastApiPagination fastApiPagination) {
            xv1.f(list, "posts");
            this.posts = list;
            this.pagination = fastApiPagination;
        }

        public /* synthetic */ FastApiPageData(List list, FastApiPagination fastApiPagination, int i, tp0 tp0Var) {
            this((i & 1) != 0 ? j21.R : list, (i & 2) != 0 ? null : fastApiPagination);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class FastApiPagination {
        public static final Companion Companion = new Companion(null);
        private final int current_page;
        private final int last_page;
        private final int per_page;
        private final int total;

        /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
        public static final class Companion {
            public /* synthetic */ Companion(tp0 tp0Var) {
                this();
            }

            public final e02 serializer() {
                return CuevanaEuProvider$FastApiPagination$$serializer.INSTANCE;
            }

            private Companion() {
            }
        }

        public FastApiPagination() {
            this(0, 0, 0, 0, 15, (tp0) null);
        }

        public static /* synthetic */ FastApiPagination copy$default(FastApiPagination fastApiPagination, int i, int i2, int i3, int i4, int i5, Object obj) {
            if ((i5 & 1) != 0) {
                i = fastApiPagination.current_page;
            }
            if ((i5 & 2) != 0) {
                i2 = fastApiPagination.last_page;
            }
            if ((i5 & 4) != 0) {
                i3 = fastApiPagination.per_page;
            }
            if ((i5 & 8) != 0) {
                i4 = fastApiPagination.total;
            }
            return fastApiPagination.copy(i, i2, i3, i4);
        }

        public static final /* synthetic */ void write$Self$app_release(FastApiPagination fastApiPagination, if0 if0Var, es3 es3Var) {
            if (if0Var.f() || fastApiPagination.current_page != 0) {
                int i = fastApiPagination.current_page;
                if0Var.b();
            }
            if (if0Var.f() || fastApiPagination.last_page != 0) {
                int i2 = fastApiPagination.last_page;
                if0Var.b();
            }
            if (if0Var.f() || fastApiPagination.per_page != 0) {
                int i3 = fastApiPagination.per_page;
                if0Var.b();
            }
            if (!if0Var.f() && fastApiPagination.total == 0) {
                return;
            }
            int i4 = fastApiPagination.total;
            if0Var.b();
        }

        public final int component1() {
            return this.current_page;
        }

        public final int component2() {
            return this.last_page;
        }

        public final int component3() {
            return this.per_page;
        }

        public final int component4() {
            return this.total;
        }

        public final FastApiPagination copy(int i, int i2, int i3, int i4) {
            return new FastApiPagination(i, i2, i3, i4);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof FastApiPagination)) {
                return false;
            }
            FastApiPagination fastApiPagination = (FastApiPagination) obj;
            return this.current_page == fastApiPagination.current_page && this.last_page == fastApiPagination.last_page && this.per_page == fastApiPagination.per_page && this.total == fastApiPagination.total;
        }

        public final int getCurrent_page() {
            return this.current_page;
        }

        public final int getLast_page() {
            return this.last_page;
        }

        public final int getPer_page() {
            return this.per_page;
        }

        public final int getTotal() {
            return this.total;
        }

        public int hashCode() {
            return Integer.hashCode(this.total) + cd2.e(this.per_page, cd2.e(this.last_page, Integer.hashCode(this.current_page) * 31, 31), 31);
        }

        public String toString() {
            int i = this.current_page;
            int i2 = this.last_page;
            int i3 = this.per_page;
            int i4 = this.total;
            StringBuilder sbK = sc0.k(i, i2, "FastApiPagination(current_page=", ", last_page=", ", per_page=");
            sbK.append(i3);
            sbK.append(", total=");
            sbK.append(i4);
            sbK.append(")");
            return sbK.toString();
        }

        public FastApiPagination(int i, int i2, int i3, int i4) {
            this.current_page = i;
            this.last_page = i2;
            this.per_page = i3;
            this.total = i4;
        }

        public /* synthetic */ FastApiPagination(int i, int i2, int i3, int i4, int i5, is3 is3Var) {
            if ((i & 1) == 0) {
                this.current_page = 0;
            } else {
                this.current_page = i2;
            }
            if ((i & 2) == 0) {
                this.last_page = 0;
            } else {
                this.last_page = i3;
            }
            if ((i & 4) == 0) {
                this.per_page = 0;
            } else {
                this.per_page = i4;
            }
            if ((i & 8) == 0) {
                this.total = 0;
            } else {
                this.total = i5;
            }
        }

        public /* synthetic */ FastApiPagination(int i, int i2, int i3, int i4, int i5, tp0 tp0Var) {
            this((i5 & 1) != 0 ? 0 : i, (i5 & 2) != 0 ? 0 : i2, (i5 & 4) != 0 ? 0 : i3, (i5 & 8) != 0 ? 0 : i4);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class FastApiPlayerData {
        private static final e02[] $childSerializers;
        public static final Companion Companion = new Companion(null);
        private final List<FastApiPlayerEntry> downloads;
        private final List<FastApiPlayerEntry> embeds;

        /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
        public static final class Companion {
            public /* synthetic */ Companion(tp0 tp0Var) {
                this();
            }

            public final e02 serializer() {
                return CuevanaEuProvider$FastApiPlayerData$$serializer.INSTANCE;
            }

            private Companion() {
            }
        }

        static {
            CuevanaEuProvider$FastApiPlayerEntry$$serializer cuevanaEuProvider$FastApiPlayerEntry$$serializer = CuevanaEuProvider$FastApiPlayerEntry$$serializer.INSTANCE;
            $childSerializers = new e02[]{new og(cuevanaEuProvider$FastApiPlayerEntry$$serializer), new og(cuevanaEuProvider$FastApiPlayerEntry$$serializer)};
        }

        /* JADX WARN: Multi-variable type inference failed */
        public FastApiPlayerData() {
            this((List) null, (List) (0 == true ? 1 : 0), 3, (tp0) (0 == true ? 1 : 0));
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ FastApiPlayerData copy$default(FastApiPlayerData fastApiPlayerData, List list, List list2, int i, Object obj) {
            if ((i & 1) != 0) {
                list = fastApiPlayerData.embeds;
            }
            if ((i & 2) != 0) {
                list2 = fastApiPlayerData.downloads;
            }
            return fastApiPlayerData.copy(list, list2);
        }

        public static final /* synthetic */ void write$Self$app_release(FastApiPlayerData fastApiPlayerData, if0 if0Var, es3 es3Var) {
            e02[] e02VarArr = $childSerializers;
            boolean zF = if0Var.f();
            j21 j21Var = j21.R;
            if (zF || !xv1.a(fastApiPlayerData.embeds, j21Var)) {
                e02 e02Var = e02VarArr[0];
                List<FastApiPlayerEntry> list = fastApiPlayerData.embeds;
                if0Var.a();
            }
            if (!if0Var.f() && xv1.a(fastApiPlayerData.downloads, j21Var)) {
                return;
            }
            e02 e02Var2 = e02VarArr[1];
            List<FastApiPlayerEntry> list2 = fastApiPlayerData.downloads;
            if0Var.a();
        }

        public final List<FastApiPlayerEntry> component1() {
            return this.embeds;
        }

        public final List<FastApiPlayerEntry> component2() {
            return this.downloads;
        }

        public final FastApiPlayerData copy(List<FastApiPlayerEntry> list, List<FastApiPlayerEntry> list2) {
            xv1.f(list, "embeds");
            xv1.f(list2, "downloads");
            return new FastApiPlayerData(list, list2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof FastApiPlayerData)) {
                return false;
            }
            FastApiPlayerData fastApiPlayerData = (FastApiPlayerData) obj;
            return xv1.a(this.embeds, fastApiPlayerData.embeds) && xv1.a(this.downloads, fastApiPlayerData.downloads);
        }

        public final List<FastApiPlayerEntry> getDownloads() {
            return this.downloads;
        }

        public final List<FastApiPlayerEntry> getEmbeds() {
            return this.embeds;
        }

        public int hashCode() {
            return this.downloads.hashCode() + (this.embeds.hashCode() * 31);
        }

        public String toString() {
            return "FastApiPlayerData(embeds=" + this.embeds + ", downloads=" + this.downloads + ")";
        }

        public /* synthetic */ FastApiPlayerData(int i, List list, List list2, is3 is3Var) {
            int i2 = i & 1;
            j21 j21Var = j21.R;
            if (i2 == 0) {
                this.embeds = j21Var;
            } else {
                this.embeds = list;
            }
            if ((i & 2) == 0) {
                this.downloads = j21Var;
            } else {
                this.downloads = list2;
            }
        }

        public FastApiPlayerData(List<FastApiPlayerEntry> list, List<FastApiPlayerEntry> list2) {
            xv1.f(list, "embeds");
            xv1.f(list2, "downloads");
            this.embeds = list;
            this.downloads = list2;
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public /* synthetic */ FastApiPlayerData(List list, List list2, int i, tp0 tp0Var) {
            int i2 = i & 1;
            j21 j21Var = j21.R;
            this(i2 != 0 ? j21Var : list, (i & 2) != 0 ? j21Var : list2);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class FastApiPlayerEntry {
        public static final Companion Companion = new Companion(null);
        private final String format;
        private final String lang;
        private final String quality;
        private final String resolution;
        private final String server;
        private final String size;
        private final jy1 subtitle;
        private final String url;

        /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
        public static final class Companion {
            public /* synthetic */ Companion(tp0 tp0Var) {
                this();
            }

            public final e02 serializer() {
                return CuevanaEuProvider$FastApiPlayerEntry$$serializer.INSTANCE;
            }

            private Companion() {
            }
        }

        public /* synthetic */ FastApiPlayerEntry(int i, String str, String str2, String str3, String str4, String str5, jy1 jy1Var, String str6, String str7, is3 is3Var) {
            if (1 != (i & 1)) {
                j5.b(i, 1, CuevanaEuProvider$FastApiPlayerEntry$$serializer.INSTANCE.getDescriptor());
                throw null;
            }
            this.url = str;
            if ((i & 2) == 0) {
                this.server = null;
            } else {
                this.server = str2;
            }
            if ((i & 4) == 0) {
                this.lang = null;
            } else {
                this.lang = str3;
            }
            if ((i & 8) == 0) {
                this.quality = null;
            } else {
                this.quality = str4;
            }
            if ((i & 16) == 0) {
                this.size = null;
            } else {
                this.size = str5;
            }
            if ((i & 32) == 0) {
                this.subtitle = null;
            } else {
                this.subtitle = jy1Var;
            }
            if ((i & 64) == 0) {
                this.format = null;
            } else {
                this.format = str6;
            }
            if ((i & 128) == 0) {
                this.resolution = null;
            } else {
                this.resolution = str7;
            }
        }

        public static /* synthetic */ FastApiPlayerEntry copy$default(FastApiPlayerEntry fastApiPlayerEntry, String str, String str2, String str3, String str4, String str5, jy1 jy1Var, String str6, String str7, int i, Object obj) {
            if ((i & 1) != 0) {
                str = fastApiPlayerEntry.url;
            }
            if ((i & 2) != 0) {
                str2 = fastApiPlayerEntry.server;
            }
            if ((i & 4) != 0) {
                str3 = fastApiPlayerEntry.lang;
            }
            if ((i & 8) != 0) {
                str4 = fastApiPlayerEntry.quality;
            }
            if ((i & 16) != 0) {
                str5 = fastApiPlayerEntry.size;
            }
            if ((i & 32) != 0) {
                jy1Var = fastApiPlayerEntry.subtitle;
            }
            if ((i & 64) != 0) {
                str6 = fastApiPlayerEntry.format;
            }
            if ((i & 128) != 0) {
                str7 = fastApiPlayerEntry.resolution;
            }
            String str8 = str6;
            String str9 = str7;
            String str10 = str5;
            jy1 jy1Var2 = jy1Var;
            return fastApiPlayerEntry.copy(str, str2, str3, str4, str10, jy1Var2, str8, str9);
        }

        public static final /* synthetic */ void write$Self$app_release(FastApiPlayerEntry fastApiPlayerEntry, if0 if0Var, es3 es3Var) {
            String str = fastApiPlayerEntry.url;
            if0Var.d();
            if (if0Var.f() || fastApiPlayerEntry.server != null) {
                w14 w14Var = w14.a;
                if0Var.e();
            }
            if (if0Var.f() || fastApiPlayerEntry.lang != null) {
                w14 w14Var2 = w14.a;
                if0Var.e();
            }
            if (if0Var.f() || fastApiPlayerEntry.quality != null) {
                w14 w14Var3 = w14.a;
                if0Var.e();
            }
            if (if0Var.f() || fastApiPlayerEntry.size != null) {
                w14 w14Var4 = w14.a;
                if0Var.e();
            }
            if (if0Var.f() || fastApiPlayerEntry.subtitle != null) {
                oy1 oy1Var = oy1.a;
                if0Var.e();
            }
            if (if0Var.f() || fastApiPlayerEntry.format != null) {
                w14 w14Var5 = w14.a;
                if0Var.e();
            }
            if (!if0Var.f() && fastApiPlayerEntry.resolution == null) {
                return;
            }
            w14 w14Var6 = w14.a;
            if0Var.e();
        }

        public final String component1() {
            return this.url;
        }

        public final String component2() {
            return this.server;
        }

        public final String component3() {
            return this.lang;
        }

        public final String component4() {
            return this.quality;
        }

        public final String component5() {
            return this.size;
        }

        public final jy1 component6() {
            return this.subtitle;
        }

        public final String component7() {
            return this.format;
        }

        public final String component8() {
            return this.resolution;
        }

        public final FastApiPlayerEntry copy(String str, String str2, String str3, String str4, String str5, jy1 jy1Var, String str6, String str7) {
            xv1.f(str, "url");
            return new FastApiPlayerEntry(str, str2, str3, str4, str5, jy1Var, str6, str7);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof FastApiPlayerEntry)) {
                return false;
            }
            FastApiPlayerEntry fastApiPlayerEntry = (FastApiPlayerEntry) obj;
            return xv1.a(this.url, fastApiPlayerEntry.url) && xv1.a(this.server, fastApiPlayerEntry.server) && xv1.a(this.lang, fastApiPlayerEntry.lang) && xv1.a(this.quality, fastApiPlayerEntry.quality) && xv1.a(this.size, fastApiPlayerEntry.size) && xv1.a(this.subtitle, fastApiPlayerEntry.subtitle) && xv1.a(this.format, fastApiPlayerEntry.format) && xv1.a(this.resolution, fastApiPlayerEntry.resolution);
        }

        public final String getFormat() {
            return this.format;
        }

        public final String getLang() {
            return this.lang;
        }

        public final String getQuality() {
            return this.quality;
        }

        public final String getResolution() {
            return this.resolution;
        }

        public final String getServer() {
            return this.server;
        }

        public final String getSize() {
            return this.size;
        }

        public final jy1 getSubtitle() {
            return this.subtitle;
        }

        public final String getUrl() {
            return this.url;
        }

        public int hashCode() {
            int iHashCode = this.url.hashCode() * 31;
            String str = this.server;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.lang;
            int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.quality;
            int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.size;
            int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
            jy1 jy1Var = this.subtitle;
            int iHashCode6 = (iHashCode5 + (jy1Var == null ? 0 : jy1Var.hashCode())) * 31;
            String str5 = this.format;
            int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
            String str6 = this.resolution;
            return iHashCode7 + (str6 != null ? str6.hashCode() : 0);
        }

        public String toString() {
            String str = this.url;
            String str2 = this.server;
            String str3 = this.lang;
            String str4 = this.quality;
            String str5 = this.size;
            jy1 jy1Var = this.subtitle;
            String str6 = this.format;
            String str7 = this.resolution;
            StringBuilder sbT = t00.t("FastApiPlayerEntry(url=", str, ", server=", str2, ", lang=");
            sc0.u(sbT, str3, ", quality=", str4, ", size=");
            sbT.append(str5);
            sbT.append(", subtitle=");
            sbT.append(jy1Var);
            sbT.append(", format=");
            return u95.g(sbT, str6, ", resolution=", str7, ")");
        }

        public FastApiPlayerEntry(String str, String str2, String str3, String str4, String str5, jy1 jy1Var, String str6, String str7) {
            xv1.f(str, "url");
            this.url = str;
            this.server = str2;
            this.lang = str3;
            this.quality = str4;
            this.size = str5;
            this.subtitle = jy1Var;
            this.format = str6;
            this.resolution = str7;
        }

        public /* synthetic */ FastApiPlayerEntry(String str, String str2, String str3, String str4, String str5, jy1 jy1Var, String str6, String str7, int i, tp0 tp0Var) {
            this(str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? null : str5, (i & 32) != 0 ? null : jy1Var, (i & 64) != 0 ? null : str6, (i & 128) != 0 ? null : str7);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class FastApiSinglePost {
        private static final e02[] $childSerializers;
        public static final Companion Companion = new Companion(null);
        private final int _id;
        private final String backdrop;
        private final String community_rating;
        private final Integer community_vote_count;
        private final String gallery;
        private final List<Integer> genres;
        private final FastApiImages images;
        private final String last_update;
        private final String original_title;
        private final String overview;
        private final String poster;
        private final List<Integer> quality;
        private final String rating;
        private final String release_date;
        private final String runtime;
        private final String slug;
        private final String tagline;
        private final String title;
        private final String trailer;
        private final String type;
        private final String vote_count;
        private final List<Integer> years;

        /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
        public static final class Companion {
            public /* synthetic */ Companion(tp0 tp0Var) {
                this();
            }

            public final e02 serializer() {
                return CuevanaEuProvider$FastApiSinglePost$$serializer.INSTANCE;
            }

            private Companion() {
            }
        }

        static {
            nv1 nv1Var = nv1.a;
            $childSerializers = new e02[]{null, null, null, null, null, null, null, null, null, new og(nv1Var), new og(nv1Var), new og(nv1Var), null, null, null, null, null, null, null, null, null, null};
        }

        public /* synthetic */ FastApiSinglePost(int i, int i2, String str, String str2, String str3, FastApiImages fastApiImages, String str4, String str5, String str6, Integer num, List list, List list2, List list3, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, is3 is3Var) {
            if (4107 != (i & 4107)) {
                j5.b(i, 4107, CuevanaEuProvider$FastApiSinglePost$$serializer.INSTANCE.getDescriptor());
                throw null;
            }
            this._id = i2;
            this.title = str;
            if ((i & 4) == 0) {
                this.overview = null;
            } else {
                this.overview = str2;
            }
            this.slug = str3;
            if ((i & 16) == 0) {
                this.images = null;
            } else {
                this.images = fastApiImages;
            }
            if ((i & 32) == 0) {
                this.trailer = null;
            } else {
                this.trailer = str4;
            }
            if ((i & 64) == 0) {
                this.rating = null;
            } else {
                this.rating = str5;
            }
            if ((i & 128) == 0) {
                this.community_rating = null;
            } else {
                this.community_rating = str6;
            }
            if ((i & 256) == 0) {
                this.community_vote_count = null;
            } else {
                this.community_vote_count = num;
            }
            int i3 = i & 512;
            j21 j21Var = j21.R;
            if (i3 == 0) {
                this.genres = j21Var;
            } else {
                this.genres = list;
            }
            if ((i & 1024) == 0) {
                this.quality = j21Var;
            } else {
                this.quality = list2;
            }
            if ((i & 2048) == 0) {
                this.years = j21Var;
            } else {
                this.years = list3;
            }
            this.type = str7;
            if ((i & 8192) == 0) {
                this.release_date = null;
            } else {
                this.release_date = str8;
            }
            if ((i & 16384) == 0) {
                this.last_update = null;
            } else {
                this.last_update = str9;
            }
            if ((32768 & i) == 0) {
                this.vote_count = null;
            } else {
                this.vote_count = str10;
            }
            if ((65536 & i) == 0) {
                this.runtime = null;
            } else {
                this.runtime = str11;
            }
            if ((131072 & i) == 0) {
                this.original_title = null;
            } else {
                this.original_title = str12;
            }
            if ((262144 & i) == 0) {
                this.gallery = null;
            } else {
                this.gallery = str13;
            }
            if ((524288 & i) == 0) {
                this.poster = null;
            } else {
                this.poster = str14;
            }
            if ((1048576 & i) == 0) {
                this.backdrop = null;
            } else {
                this.backdrop = str15;
            }
            if ((i & 2097152) == 0) {
                this.tagline = null;
            } else {
                this.tagline = str16;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ FastApiSinglePost copy$default(FastApiSinglePost fastApiSinglePost, int i, String str, String str2, String str3, FastApiImages fastApiImages, String str4, String str5, String str6, Integer num, List list, List list2, List list3, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, int i2, Object obj) {
            String str17;
            String str18;
            int i3 = (i2 & 1) != 0 ? fastApiSinglePost._id : i;
            String str19 = (i2 & 2) != 0 ? fastApiSinglePost.title : str;
            String str20 = (i2 & 4) != 0 ? fastApiSinglePost.overview : str2;
            String str21 = (i2 & 8) != 0 ? fastApiSinglePost.slug : str3;
            FastApiImages fastApiImages2 = (i2 & 16) != 0 ? fastApiSinglePost.images : fastApiImages;
            String str22 = (i2 & 32) != 0 ? fastApiSinglePost.trailer : str4;
            String str23 = (i2 & 64) != 0 ? fastApiSinglePost.rating : str5;
            String str24 = (i2 & 128) != 0 ? fastApiSinglePost.community_rating : str6;
            Integer num2 = (i2 & 256) != 0 ? fastApiSinglePost.community_vote_count : num;
            List list4 = (i2 & 512) != 0 ? fastApiSinglePost.genres : list;
            List list5 = (i2 & 1024) != 0 ? fastApiSinglePost.quality : list2;
            List list6 = (i2 & 2048) != 0 ? fastApiSinglePost.years : list3;
            String str25 = (i2 & 4096) != 0 ? fastApiSinglePost.type : str7;
            String str26 = (i2 & 8192) != 0 ? fastApiSinglePost.release_date : str8;
            int i4 = i3;
            String str27 = (i2 & 16384) != 0 ? fastApiSinglePost.last_update : str9;
            String str28 = (i2 & 32768) != 0 ? fastApiSinglePost.vote_count : str10;
            String str29 = (i2 & 65536) != 0 ? fastApiSinglePost.runtime : str11;
            String str30 = (i2 & 131072) != 0 ? fastApiSinglePost.original_title : str12;
            String str31 = (i2 & 262144) != 0 ? fastApiSinglePost.gallery : str13;
            String str32 = (i2 & 524288) != 0 ? fastApiSinglePost.poster : str14;
            String str33 = (i2 & 1048576) != 0 ? fastApiSinglePost.backdrop : str15;
            if ((i2 & 2097152) != 0) {
                str18 = str33;
                str17 = fastApiSinglePost.tagline;
            } else {
                str17 = str16;
                str18 = str33;
            }
            return fastApiSinglePost.copy(i4, str19, str20, str21, fastApiImages2, str22, str23, str24, num2, list4, list5, list6, str25, str26, str27, str28, str29, str30, str31, str32, str18, str17);
        }

        public static final /* synthetic */ void write$Self$app_release(FastApiSinglePost fastApiSinglePost, if0 if0Var, es3 es3Var) {
            e02[] e02VarArr = $childSerializers;
            int i = fastApiSinglePost._id;
            if0Var.b();
            if0Var.d();
            if (if0Var.f() || fastApiSinglePost.overview != null) {
                w14 w14Var = w14.a;
                if0Var.e();
            }
            if0Var.d();
            if (if0Var.f() || fastApiSinglePost.images != null) {
                CuevanaEuProvider$FastApiImages$$serializer cuevanaEuProvider$FastApiImages$$serializer = CuevanaEuProvider$FastApiImages$$serializer.INSTANCE;
                if0Var.e();
            }
            if (if0Var.f() || fastApiSinglePost.trailer != null) {
                w14 w14Var2 = w14.a;
                if0Var.e();
            }
            if (if0Var.f() || fastApiSinglePost.rating != null) {
                w14 w14Var3 = w14.a;
                if0Var.e();
            }
            if (if0Var.f() || fastApiSinglePost.community_rating != null) {
                w14 w14Var4 = w14.a;
                if0Var.e();
            }
            if (if0Var.f() || fastApiSinglePost.community_vote_count != null) {
                nv1 nv1Var = nv1.a;
                if0Var.e();
            }
            boolean zF = if0Var.f();
            j21 j21Var = j21.R;
            if (zF || !xv1.a(fastApiSinglePost.genres, j21Var)) {
                e02 e02Var = e02VarArr[9];
                if0Var.a();
            }
            if (if0Var.f() || !xv1.a(fastApiSinglePost.quality, j21Var)) {
                e02 e02Var2 = e02VarArr[10];
                if0Var.a();
            }
            if (if0Var.f() || !xv1.a(fastApiSinglePost.years, j21Var)) {
                e02 e02Var3 = e02VarArr[11];
                if0Var.a();
            }
            if0Var.d();
            if (if0Var.f() || fastApiSinglePost.release_date != null) {
                w14 w14Var5 = w14.a;
                if0Var.e();
            }
            if (if0Var.f() || fastApiSinglePost.last_update != null) {
                w14 w14Var6 = w14.a;
                if0Var.e();
            }
            if (if0Var.f() || fastApiSinglePost.vote_count != null) {
                w14 w14Var7 = w14.a;
                if0Var.e();
            }
            if (if0Var.f() || fastApiSinglePost.runtime != null) {
                w14 w14Var8 = w14.a;
                if0Var.e();
            }
            if (if0Var.f() || fastApiSinglePost.original_title != null) {
                w14 w14Var9 = w14.a;
                if0Var.e();
            }
            if (if0Var.f() || fastApiSinglePost.gallery != null) {
                w14 w14Var10 = w14.a;
                if0Var.e();
            }
            if (if0Var.f() || fastApiSinglePost.poster != null) {
                w14 w14Var11 = w14.a;
                if0Var.e();
            }
            if (if0Var.f() || fastApiSinglePost.backdrop != null) {
                w14 w14Var12 = w14.a;
                if0Var.e();
            }
            if (!if0Var.f() && fastApiSinglePost.tagline == null) {
                return;
            }
            w14 w14Var13 = w14.a;
            if0Var.e();
        }

        public final int component1() {
            return this._id;
        }

        public final List<Integer> component10() {
            return this.genres;
        }

        public final List<Integer> component11() {
            return this.quality;
        }

        public final List<Integer> component12() {
            return this.years;
        }

        public final String component13() {
            return this.type;
        }

        public final String component14() {
            return this.release_date;
        }

        public final String component15() {
            return this.last_update;
        }

        public final String component16() {
            return this.vote_count;
        }

        public final String component17() {
            return this.runtime;
        }

        public final String component18() {
            return this.original_title;
        }

        public final String component19() {
            return this.gallery;
        }

        public final String component2() {
            return this.title;
        }

        public final String component20() {
            return this.poster;
        }

        public final String component21() {
            return this.backdrop;
        }

        public final String component22() {
            return this.tagline;
        }

        public final String component3() {
            return this.overview;
        }

        public final String component4() {
            return this.slug;
        }

        public final FastApiImages component5() {
            return this.images;
        }

        public final String component6() {
            return this.trailer;
        }

        public final String component7() {
            return this.rating;
        }

        public final String component8() {
            return this.community_rating;
        }

        public final Integer component9() {
            return this.community_vote_count;
        }

        public final FastApiSinglePost copy(int i, String str, String str2, String str3, FastApiImages fastApiImages, String str4, String str5, String str6, Integer num, List<Integer> list, List<Integer> list2, List<Integer> list3, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16) {
            xv1.f(str, "title");
            xv1.f(str3, "slug");
            xv1.f(list, "genres");
            xv1.f(list2, "quality");
            xv1.f(list3, "years");
            xv1.f(str7, "type");
            return new FastApiSinglePost(i, str, str2, str3, fastApiImages, str4, str5, str6, num, list, list2, list3, str7, str8, str9, str10, str11, str12, str13, str14, str15, str16);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof FastApiSinglePost)) {
                return false;
            }
            FastApiSinglePost fastApiSinglePost = (FastApiSinglePost) obj;
            return this._id == fastApiSinglePost._id && xv1.a(this.title, fastApiSinglePost.title) && xv1.a(this.overview, fastApiSinglePost.overview) && xv1.a(this.slug, fastApiSinglePost.slug) && xv1.a(this.images, fastApiSinglePost.images) && xv1.a(this.trailer, fastApiSinglePost.trailer) && xv1.a(this.rating, fastApiSinglePost.rating) && xv1.a(this.community_rating, fastApiSinglePost.community_rating) && xv1.a(this.community_vote_count, fastApiSinglePost.community_vote_count) && xv1.a(this.genres, fastApiSinglePost.genres) && xv1.a(this.quality, fastApiSinglePost.quality) && xv1.a(this.years, fastApiSinglePost.years) && xv1.a(this.type, fastApiSinglePost.type) && xv1.a(this.release_date, fastApiSinglePost.release_date) && xv1.a(this.last_update, fastApiSinglePost.last_update) && xv1.a(this.vote_count, fastApiSinglePost.vote_count) && xv1.a(this.runtime, fastApiSinglePost.runtime) && xv1.a(this.original_title, fastApiSinglePost.original_title) && xv1.a(this.gallery, fastApiSinglePost.gallery) && xv1.a(this.poster, fastApiSinglePost.poster) && xv1.a(this.backdrop, fastApiSinglePost.backdrop) && xv1.a(this.tagline, fastApiSinglePost.tagline);
        }

        public final String getBackdrop() {
            return this.backdrop;
        }

        public final String getCommunity_rating() {
            return this.community_rating;
        }

        public final Integer getCommunity_vote_count() {
            return this.community_vote_count;
        }

        public final String getGallery() {
            return this.gallery;
        }

        public final List<Integer> getGenres() {
            return this.genres;
        }

        public final FastApiImages getImages() {
            return this.images;
        }

        public final String getLast_update() {
            return this.last_update;
        }

        public final String getOriginal_title() {
            return this.original_title;
        }

        public final String getOverview() {
            return this.overview;
        }

        public final String getPoster() {
            return this.poster;
        }

        public final List<Integer> getQuality() {
            return this.quality;
        }

        public final String getRating() {
            return this.rating;
        }

        public final String getRelease_date() {
            return this.release_date;
        }

        public final String getRuntime() {
            return this.runtime;
        }

        public final String getSlug() {
            return this.slug;
        }

        public final String getTagline() {
            return this.tagline;
        }

        public final String getTitle() {
            return this.title;
        }

        public final String getTrailer() {
            return this.trailer;
        }

        public final String getType() {
            return this.type;
        }

        public final String getVote_count() {
            return this.vote_count;
        }

        public final List<Integer> getYears() {
            return this.years;
        }

        public final int get_id() {
            return this._id;
        }

        public int hashCode() {
            int iC = sc0.c(Integer.hashCode(this._id) * 31, 31, this.title);
            String str = this.overview;
            int iC2 = sc0.c((iC + (str == null ? 0 : str.hashCode())) * 31, 31, this.slug);
            FastApiImages fastApiImages = this.images;
            int iHashCode = (iC2 + (fastApiImages == null ? 0 : fastApiImages.hashCode())) * 31;
            String str2 = this.trailer;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.rating;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.community_rating;
            int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
            Integer num = this.community_vote_count;
            int iC3 = sc0.c(cd2.i(this.years, cd2.i(this.quality, cd2.i(this.genres, (iHashCode4 + (num == null ? 0 : num.hashCode())) * 31, 31), 31), 31), 31, this.type);
            String str5 = this.release_date;
            int iHashCode5 = (iC3 + (str5 == null ? 0 : str5.hashCode())) * 31;
            String str6 = this.last_update;
            int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
            String str7 = this.vote_count;
            int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
            String str8 = this.runtime;
            int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
            String str9 = this.original_title;
            int iHashCode9 = (iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
            String str10 = this.gallery;
            int iHashCode10 = (iHashCode9 + (str10 == null ? 0 : str10.hashCode())) * 31;
            String str11 = this.poster;
            int iHashCode11 = (iHashCode10 + (str11 == null ? 0 : str11.hashCode())) * 31;
            String str12 = this.backdrop;
            int iHashCode12 = (iHashCode11 + (str12 == null ? 0 : str12.hashCode())) * 31;
            String str13 = this.tagline;
            return iHashCode12 + (str13 != null ? str13.hashCode() : 0);
        }

        public String toString() {
            int i = this._id;
            String str = this.title;
            String str2 = this.overview;
            String str3 = this.slug;
            FastApiImages fastApiImages = this.images;
            String str4 = this.trailer;
            String str5 = this.rating;
            String str6 = this.community_rating;
            Integer num = this.community_vote_count;
            List<Integer> list = this.genres;
            List<Integer> list2 = this.quality;
            List<Integer> list3 = this.years;
            String str7 = this.type;
            String str8 = this.release_date;
            String str9 = this.last_update;
            String str10 = this.vote_count;
            String str11 = this.runtime;
            String str12 = this.original_title;
            String str13 = this.gallery;
            String str14 = this.poster;
            String str15 = this.backdrop;
            String str16 = this.tagline;
            StringBuilder sbH = u95.h("FastApiSinglePost(_id=", ", title=", str, ", overview=", i);
            sc0.u(sbH, str2, ", slug=", str3, ", images=");
            sbH.append(fastApiImages);
            sbH.append(", trailer=");
            sbH.append(str4);
            sbH.append(", rating=");
            sc0.u(sbH, str5, ", community_rating=", str6, ", community_vote_count=");
            sbH.append(num);
            sbH.append(", genres=");
            sbH.append(list);
            sbH.append(", quality=");
            sbH.append(list2);
            sbH.append(", years=");
            sbH.append(list3);
            sbH.append(", type=");
            sc0.u(sbH, str7, ", release_date=", str8, ", last_update=");
            sc0.u(sbH, str9, ", vote_count=", str10, ", runtime=");
            sc0.u(sbH, str11, ", original_title=", str12, ", gallery=");
            sc0.u(sbH, str13, ", poster=", str14, ", backdrop=");
            return u95.g(sbH, str15, ", tagline=", str16, ")");
        }

        public FastApiSinglePost(int i, String str, String str2, String str3, FastApiImages fastApiImages, String str4, String str5, String str6, Integer num, List<Integer> list, List<Integer> list2, List<Integer> list3, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16) {
            xv1.f(str, "title");
            xv1.f(str3, "slug");
            xv1.f(list, "genres");
            xv1.f(list2, "quality");
            xv1.f(list3, "years");
            xv1.f(str7, "type");
            this._id = i;
            this.title = str;
            this.overview = str2;
            this.slug = str3;
            this.images = fastApiImages;
            this.trailer = str4;
            this.rating = str5;
            this.community_rating = str6;
            this.community_vote_count = num;
            this.genres = list;
            this.quality = list2;
            this.years = list3;
            this.type = str7;
            this.release_date = str8;
            this.last_update = str9;
            this.vote_count = str10;
            this.runtime = str11;
            this.original_title = str12;
            this.gallery = str13;
            this.poster = str14;
            this.backdrop = str15;
            this.tagline = str16;
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public /* synthetic */ FastApiSinglePost(int i, String str, String str2, String str3, FastApiImages fastApiImages, String str4, String str5, String str6, Integer num, List list, List list2, List list3, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, int i2, tp0 tp0Var) {
            String str17 = (i2 & 4) != 0 ? null : str2;
            FastApiImages fastApiImages2 = (i2 & 16) != 0 ? null : fastApiImages;
            String str18 = (i2 & 32) != 0 ? null : str4;
            String str19 = (i2 & 64) != 0 ? null : str5;
            String str20 = (i2 & 128) != 0 ? null : str6;
            Integer num2 = (i2 & 256) != 0 ? null : num;
            int i3 = i2 & 512;
            j21 j21Var = j21.R;
            this(i, str, str17, str3, fastApiImages2, str18, str19, str20, num2, i3 != 0 ? j21Var : list, (i2 & 1024) != 0 ? j21Var : list2, (i2 & 2048) != 0 ? j21Var : list3, str7, (i2 & 8192) != 0 ? null : str8, (i2 & 16384) != 0 ? null : str9, (32768 & i2) != 0 ? null : str10, (65536 & i2) != 0 ? null : str11, (131072 & i2) != 0 ? null : str12, (262144 & i2) != 0 ? null : str13, (524288 & i2) != 0 ? null : str14, (1048576 & i2) != 0 ? null : str15, (i2 & 2097152) != 0 ? null : str16);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class RyusakiServer {
        public static final Companion Companion = new Companion(null);
        private final String id;
        private final String language;
        private final String serverName;
        private final String type;
        private final String url;

        /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
        public static final class Companion {
            public /* synthetic */ Companion(tp0 tp0Var) {
                this();
            }

            public final e02 serializer() {
                return CuevanaEuProvider$RyusakiServer$$serializer.INSTANCE;
            }

            private Companion() {
            }
        }

        public /* synthetic */ RyusakiServer(int i, String str, String str2, String str3, String str4, String str5, is3 is3Var) {
            if (15 != (i & 15)) {
                j5.b(i, 15, CuevanaEuProvider$RyusakiServer$$serializer.INSTANCE.getDescriptor());
                throw null;
            }
            this.id = str;
            this.serverName = str2;
            this.language = str3;
            this.type = str4;
            if ((i & 16) == 0) {
                this.url = null;
            } else {
                this.url = str5;
            }
        }

        public static /* synthetic */ RyusakiServer copy$default(RyusakiServer ryusakiServer, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
            if ((i & 1) != 0) {
                str = ryusakiServer.id;
            }
            if ((i & 2) != 0) {
                str2 = ryusakiServer.serverName;
            }
            if ((i & 4) != 0) {
                str3 = ryusakiServer.language;
            }
            if ((i & 8) != 0) {
                str4 = ryusakiServer.type;
            }
            if ((i & 16) != 0) {
                str5 = ryusakiServer.url;
            }
            String str6 = str5;
            String str7 = str3;
            return ryusakiServer.copy(str, str2, str7, str4, str6);
        }

        public static final /* synthetic */ void write$Self$app_release(RyusakiServer ryusakiServer, if0 if0Var, es3 es3Var) {
            String str = ryusakiServer.id;
            if0Var.d();
            if0Var.d();
            if0Var.d();
            if0Var.d();
            if (!if0Var.f() && ryusakiServer.url == null) {
                return;
            }
            w14 w14Var = w14.a;
            if0Var.e();
        }

        public final String component1() {
            return this.id;
        }

        public final String component2() {
            return this.serverName;
        }

        public final String component3() {
            return this.language;
        }

        public final String component4() {
            return this.type;
        }

        public final String component5() {
            return this.url;
        }

        public final RyusakiServer copy(String str, String str2, String str3, String str4, String str5) {
            xv1.f(str, TranslateLanguage.INDONESIAN);
            xv1.f(str2, "serverName");
            xv1.f(str3, TMDb3.Params.Key.LANGUAGE);
            xv1.f(str4, "type");
            return new RyusakiServer(str, str2, str3, str4, str5);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof RyusakiServer)) {
                return false;
            }
            RyusakiServer ryusakiServer = (RyusakiServer) obj;
            return xv1.a(this.id, ryusakiServer.id) && xv1.a(this.serverName, ryusakiServer.serverName) && xv1.a(this.language, ryusakiServer.language) && xv1.a(this.type, ryusakiServer.type) && xv1.a(this.url, ryusakiServer.url);
        }

        public final String getId() {
            return this.id;
        }

        public final String getLanguage() {
            return this.language;
        }

        public final String getServerName() {
            return this.serverName;
        }

        public final String getType() {
            return this.type;
        }

        public final String getUrl() {
            return this.url;
        }

        public int hashCode() {
            int iC = sc0.c(sc0.c(sc0.c(this.id.hashCode() * 31, 31, this.serverName), 31, this.language), 31, this.type);
            String str = this.url;
            return iC + (str == null ? 0 : str.hashCode());
        }

        public String toString() {
            String str = this.id;
            String str2 = this.serverName;
            String str3 = this.language;
            String str4 = this.type;
            String str5 = this.url;
            StringBuilder sbT = t00.t("RyusakiServer(id=", str, ", serverName=", str2, ", language=");
            sc0.u(sbT, str3, ", type=", str4, ", url=");
            return sc0.i(sbT, str5, ")");
        }

        public RyusakiServer(String str, String str2, String str3, String str4, String str5) {
            xv1.f(str, TranslateLanguage.INDONESIAN);
            xv1.f(str2, "serverName");
            xv1.f(str3, TMDb3.Params.Key.LANGUAGE);
            xv1.f(str4, "type");
            this.id = str;
            this.serverName = str2;
            this.language = str3;
            this.type = str4;
            this.url = str5;
        }

        public /* synthetic */ RyusakiServer(String str, String str2, String str3, String str4, String str5, int i, tp0 tp0Var) {
            this(str, str2, str3, str4, (i & 16) != 0 ? null : str5);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class RyusakiServersResponse {
        private final List<RyusakiServer> servers;
        private final boolean success;
        public static final Companion Companion = new Companion(null);
        private static final e02[] $childSerializers = {null, new og(CuevanaEuProvider$RyusakiServer$$serializer.INSTANCE)};

        /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
        public static final class Companion {
            public /* synthetic */ Companion(tp0 tp0Var) {
                this();
            }

            public final e02 serializer() {
                return CuevanaEuProvider$RyusakiServersResponse$$serializer.INSTANCE;
            }

            private Companion() {
            }
        }

        public /* synthetic */ RyusakiServersResponse(int i, boolean z, List list, is3 is3Var) {
            if (1 != (i & 1)) {
                j5.b(i, 1, CuevanaEuProvider$RyusakiServersResponse$$serializer.INSTANCE.getDescriptor());
                throw null;
            }
            this.success = z;
            if ((i & 2) == 0) {
                this.servers = null;
            } else {
                this.servers = list;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ RyusakiServersResponse copy$default(RyusakiServersResponse ryusakiServersResponse, boolean z, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                z = ryusakiServersResponse.success;
            }
            if ((i & 2) != 0) {
                list = ryusakiServersResponse.servers;
            }
            return ryusakiServersResponse.copy(z, list);
        }

        public static final /* synthetic */ void write$Self$app_release(RyusakiServersResponse ryusakiServersResponse, if0 if0Var, es3 es3Var) {
            e02[] e02VarArr = $childSerializers;
            boolean z = ryusakiServersResponse.success;
            if0Var.c();
            if (!if0Var.f() && ryusakiServersResponse.servers == null) {
                return;
            }
            e02 e02Var = e02VarArr[1];
            if0Var.e();
        }

        public final boolean component1() {
            return this.success;
        }

        public final List<RyusakiServer> component2() {
            return this.servers;
        }

        public final RyusakiServersResponse copy(boolean z, List<RyusakiServer> list) {
            return new RyusakiServersResponse(z, list);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof RyusakiServersResponse)) {
                return false;
            }
            RyusakiServersResponse ryusakiServersResponse = (RyusakiServersResponse) obj;
            return this.success == ryusakiServersResponse.success && xv1.a(this.servers, ryusakiServersResponse.servers);
        }

        public final List<RyusakiServer> getServers() {
            return this.servers;
        }

        public final boolean getSuccess() {
            return this.success;
        }

        public int hashCode() {
            int iHashCode = Boolean.hashCode(this.success) * 31;
            List<RyusakiServer> list = this.servers;
            return iHashCode + (list == null ? 0 : list.hashCode());
        }

        public String toString() {
            return "RyusakiServersResponse(success=" + this.success + ", servers=" + this.servers + ")";
        }

        public RyusakiServersResponse(boolean z, List<RyusakiServer> list) {
            this.success = z;
            this.servers = list;
        }

        public /* synthetic */ RyusakiServersResponse(boolean z, List list, int i, tp0 tp0Var) {
            this(z, (i & 2) != 0 ? null : list);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class RyusakiStreamResponse {
        public static final Companion Companion = new Companion(null);
        private final String streamUrl;
        private final boolean success;

        /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
        public static final class Companion {
            public /* synthetic */ Companion(tp0 tp0Var) {
                this();
            }

            public final e02 serializer() {
                return CuevanaEuProvider$RyusakiStreamResponse$$serializer.INSTANCE;
            }

            private Companion() {
            }
        }

        public /* synthetic */ RyusakiStreamResponse(int i, boolean z, String str, is3 is3Var) {
            if (1 != (i & 1)) {
                j5.b(i, 1, CuevanaEuProvider$RyusakiStreamResponse$$serializer.INSTANCE.getDescriptor());
                throw null;
            }
            this.success = z;
            if ((i & 2) == 0) {
                this.streamUrl = null;
            } else {
                this.streamUrl = str;
            }
        }

        public static /* synthetic */ RyusakiStreamResponse copy$default(RyusakiStreamResponse ryusakiStreamResponse, boolean z, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                z = ryusakiStreamResponse.success;
            }
            if ((i & 2) != 0) {
                str = ryusakiStreamResponse.streamUrl;
            }
            return ryusakiStreamResponse.copy(z, str);
        }

        public static final /* synthetic */ void write$Self$app_release(RyusakiStreamResponse ryusakiStreamResponse, if0 if0Var, es3 es3Var) {
            boolean z = ryusakiStreamResponse.success;
            if0Var.c();
            if (!if0Var.f() && ryusakiStreamResponse.streamUrl == null) {
                return;
            }
            w14 w14Var = w14.a;
            if0Var.e();
        }

        public final boolean component1() {
            return this.success;
        }

        public final String component2() {
            return this.streamUrl;
        }

        public final RyusakiStreamResponse copy(boolean z, String str) {
            return new RyusakiStreamResponse(z, str);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof RyusakiStreamResponse)) {
                return false;
            }
            RyusakiStreamResponse ryusakiStreamResponse = (RyusakiStreamResponse) obj;
            return this.success == ryusakiStreamResponse.success && xv1.a(this.streamUrl, ryusakiStreamResponse.streamUrl);
        }

        public final String getStreamUrl() {
            return this.streamUrl;
        }

        public final boolean getSuccess() {
            return this.success;
        }

        public int hashCode() {
            int iHashCode = Boolean.hashCode(this.success) * 31;
            String str = this.streamUrl;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        public String toString() {
            return "RyusakiStreamResponse(success=" + this.success + ", streamUrl=" + this.streamUrl + ")";
        }

        public RyusakiStreamResponse(boolean z, String str) {
            this.success = z;
            this.streamUrl = str;
        }

        public /* synthetic */ RyusakiStreamResponse(boolean z, String str, int i, tp0 tp0Var) {
            this(z, (i & 2) != 0 ? null : str);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.CuevanaEuProvider$fallbackGetEpisodesBySeason$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.CuevanaEuProvider", f = "CuevanaEuProvider.kt", l = {945, 959}, m = "fallbackGetEpisodesBySeason")
    public static final class AnonymousClass1 extends sj0 {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(qj0<? super AnonymousClass1> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CuevanaEuProvider.this.fallbackGetEpisodesBySeason(null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.CuevanaEuProvider$fetchRyusakiStreamUrl$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.CuevanaEuProvider", f = "CuevanaEuProvider.kt", l = {1102}, m = "fetchRyusakiStreamUrl")
    public static final class C01361 extends sj0 {
        int label;
        /* synthetic */ Object result;

        public C01361(qj0<? super C01361> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CuevanaEuProvider.this.fetchRyusakiStreamUrl(null, null, null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.CuevanaEuProvider$getCuevanaFastApiHome$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.CuevanaEuProvider$getCuevanaFastApiHome$2", f = "CuevanaEuProvider.kt", l = {1369, 1370, 1371, 1372, 1373}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends v54 implements rf1 {
        int I$0;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;

        public AnonymousClass2(qj0<? super AnonymousClass2> qj0Var) {
            super(2, qj0Var);
        }

        @Override // defpackage.nr
        public final qj0<pu4> create(Object obj, qj0<?> qj0Var) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(qj0Var);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // defpackage.rf1
        public final Object invoke(sk0 sk0Var, qj0<? super List<Category>> qj0Var) {
            return ((AnonymousClass2) create(sk0Var, qj0Var)).invokeSuspend(pu4.a);
        }

        /* JADX WARN: Code duplicated, block: B:27:0x012f  */
        /* JADX WARN: Code duplicated, block: B:31:0x0146  */
        /* JADX WARN: Code duplicated, block: B:35:0x015a  */
        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object[] objArr;
            Object objT;
            at0 at0Var;
            at0 at0Var2;
            at0 at0Var3;
            int i;
            at0 at0Var4;
            Object[] objArr2;
            Object objL;
            Object[] objArr3;
            Object objL2;
            Object[] objArr4;
            at0 at0Var5;
            Object objL3;
            Object[] objArr5;
            Object objL4;
            Object[] objArr6;
            tk0 tk0Var = tk0.R;
            int i2 = this.label;
            int i3 = 4;
            int i4 = 3;
            int i5 = 2;
            int i6 = 1;
            if (i2 == 0) {
                o56.d(obj);
                sk0 sk0Var = (sk0) this.L$0;
                bt0 bt0VarA = l46.a(sk0Var, null, new CuevanaEuProvider$getCuevanaFastApiHome$2$episodes$1(null), 3);
                bt0 bt0VarA2 = l46.a(sk0Var, null, new CuevanaEuProvider$getCuevanaFastApiHome$2$movies$1(null), 3);
                bt0 bt0VarA3 = l46.a(sk0Var, null, new CuevanaEuProvider$getCuevanaFastApiHome$2$tvShows$1(null), 3);
                bt0 bt0VarA4 = l46.a(sk0Var, null, new CuevanaEuProvider$getCuevanaFastApiHome$2$anime$1(null), 3);
                bt0 bt0VarA5 = l46.a(sk0Var, null, new CuevanaEuProvider$getCuevanaFastApiHome$2$mostViewedMovies$1(null), 3);
                objArr = new Category[5];
                this.L$0 = bt0VarA2;
                this.L$1 = bt0VarA3;
                this.L$2 = bt0VarA4;
                this.L$3 = bt0VarA5;
                this.L$4 = objArr;
                this.L$5 = objArr;
                this.I$0 = 0;
                this.label = 1;
                objT = bt0VarA.t(this);
                if (objT != tk0Var) {
                    at0Var = bt0VarA2;
                    at0Var2 = bt0VarA4;
                    at0Var3 = bt0VarA5;
                    i = 0;
                    at0Var4 = bt0VarA3;
                    objArr2 = objArr;
                }
                return tk0Var;
            }
            if (i2 == 1) {
                i = this.I$0;
                Category[] categoryArr = (Category[]) this.L$5;
                objArr2 = (Category[]) this.L$4;
                at0 at0Var6 = (at0) this.L$3;
                at0 at0Var7 = (at0) this.L$2;
                at0Var4 = (at0) this.L$1;
                at0 at0Var8 = (at0) this.L$0;
                o56.d(obj);
                at0Var = at0Var8;
                at0Var2 = at0Var7;
                at0Var3 = at0Var6;
                objArr = categoryArr;
                objT = obj;
            } else {
                if (i2 == 2) {
                    i6 = this.I$0;
                    Category[] categoryArr2 = (Category[]) this.L$4;
                    objArr3 = (Category[]) this.L$3;
                    at0 at0Var9 = (at0) this.L$2;
                    at0 at0Var10 = (at0) this.L$1;
                    at0 at0Var11 = (at0) this.L$0;
                    o56.d(obj);
                    at0Var2 = at0Var10;
                    at0Var4 = at0Var11;
                    at0Var3 = at0Var9;
                    objArr2 = categoryArr2;
                    objL = obj;
                    objArr2[i6] = objL;
                    this.L$0 = at0Var2;
                    this.L$1 = at0Var3;
                    this.L$2 = objArr3;
                    this.L$3 = objArr3;
                    this.L$4 = null;
                    this.I$0 = 2;
                    this.label = 3;
                    objL2 = at0Var4.L(this);
                    if (objL2 != tk0Var) {
                        objArr4 = objArr3;
                        at0Var5 = at0Var2;
                        objArr3[i5] = objL2;
                        this.L$0 = at0Var3;
                        this.L$1 = objArr4;
                        this.L$2 = objArr4;
                        this.L$3 = null;
                        this.I$0 = 3;
                        this.label = 4;
                        objL3 = at0Var5.L(this);
                        if (objL3 != tk0Var) {
                            objArr5 = objArr4;
                            objArr4[i4] = objL3;
                            this.L$0 = objArr5;
                            this.L$1 = objArr5;
                            this.L$2 = null;
                            this.I$0 = 4;
                            this.label = 5;
                            objL4 = at0Var3.L(this);
                            if (objL4 != tk0Var) {
                                objArr6 = objArr5;
                            }
                        }
                    }
                    return tk0Var;
                }
                if (i2 == 3) {
                    i5 = this.I$0;
                    Category[] categoryArr3 = (Category[]) this.L$3;
                    objArr4 = (Category[]) this.L$2;
                    at0 at0Var12 = (at0) this.L$1;
                    at0Var5 = (at0) this.L$0;
                    o56.d(obj);
                    at0Var3 = at0Var12;
                    objArr3 = categoryArr3;
                    objL2 = obj;
                    objArr3[i5] = objL2;
                    this.L$0 = at0Var3;
                    this.L$1 = objArr4;
                    this.L$2 = objArr4;
                    this.L$3 = null;
                    this.I$0 = 3;
                    this.label = 4;
                    objL3 = at0Var5.L(this);
                    if (objL3 != tk0Var) {
                        objArr5 = objArr4;
                        objArr4[i4] = objL3;
                        this.L$0 = objArr5;
                        this.L$1 = objArr5;
                        this.L$2 = null;
                        this.I$0 = 4;
                        this.label = 5;
                        objL4 = at0Var3.L(this);
                        if (objL4 != tk0Var) {
                            objArr6 = objArr5;
                        }
                    }
                    return tk0Var;
                }
                if (i2 == 4) {
                    i4 = this.I$0;
                    Category[] categoryArr4 = (Category[]) this.L$2;
                    objArr5 = (Category[]) this.L$1;
                    at0 at0Var13 = (at0) this.L$0;
                    o56.d(obj);
                    at0Var3 = at0Var13;
                    objArr4 = categoryArr4;
                    objL3 = obj;
                    objArr4[i4] = objL3;
                    this.L$0 = objArr5;
                    this.L$1 = objArr5;
                    this.L$2 = null;
                    this.I$0 = 4;
                    this.label = 5;
                    objL4 = at0Var3.L(this);
                    if (objL4 != tk0Var) {
                        objArr6 = objArr5;
                    }
                    return tk0Var;
                }
                if (i2 != 5) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i3 = this.I$0;
                objArr6 = (Category[]) this.L$1;
                Category[] categoryArr5 = (Category[]) this.L$0;
                o56.d(obj);
                objArr5 = categoryArr5;
                objL4 = obj;
            }
            objArr6[i3] = objL4;
            xv1.f(objArr5, "elements");
            return yg.v(objArr5);
            objArr[i] = objT;
            this.L$0 = at0Var4;
            this.L$1 = at0Var2;
            this.L$2 = at0Var3;
            this.L$3 = objArr2;
            this.L$4 = objArr2;
            this.L$5 = null;
            this.I$0 = 1;
            this.label = 2;
            objL = at0Var.L(this);
            if (objL != tk0Var) {
                objArr3 = objArr2;
                objArr2[i6] = objL;
                this.L$0 = at0Var2;
                this.L$1 = at0Var3;
                this.L$2 = objArr3;
                this.L$3 = objArr3;
                this.L$4 = null;
                this.I$0 = 2;
                this.label = 3;
                objL2 = at0Var4.L(this);
                if (objL2 != tk0Var) {
                    objArr4 = objArr3;
                    at0Var5 = at0Var2;
                    objArr3[i5] = objL2;
                    this.L$0 = at0Var3;
                    this.L$1 = objArr4;
                    this.L$2 = objArr4;
                    this.L$3 = null;
                    this.I$0 = 3;
                    this.label = 4;
                    objL3 = at0Var5.L(this);
                    if (objL3 != tk0Var) {
                        objArr5 = objArr4;
                        objArr4[i4] = objL3;
                        this.L$0 = objArr5;
                        this.L$1 = objArr5;
                        this.L$2 = null;
                        this.I$0 = 4;
                        this.label = 5;
                        objL4 = at0Var3.L(this);
                        if (objL4 != tk0Var) {
                            objArr6 = objArr5;
                            objArr6[i3] = objL4;
                            xv1.f(objArr5, "elements");
                            return yg.v(objArr5);
                        }
                    }
                }
            }
            return tk0Var;
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.CuevanaEuProvider$getCuevanaSeasons$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.CuevanaEuProvider", f = "CuevanaEuProvider.kt", l = {1569}, m = "getCuevanaSeasons")
    public static final class C01371 extends sj0 {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C01371(qj0<? super C01371> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CuevanaEuProvider.this.getCuevanaSeasons(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.CuevanaEuProvider$getEpisodesBySeason$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.CuevanaEuProvider", f = "CuevanaEuProvider.kt", l = {1569, 821, 829, 1594, 870, 881, 886, 904, 926}, m = "getEpisodesBySeason")
    public static final class C01381 extends sj0 {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        public C01381(qj0<? super C01381> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CuevanaEuProvider.this.getEpisodesBySeason(null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.CuevanaEuProvider$getFastApiHomeCategory$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.CuevanaEuProvider", f = "CuevanaEuProvider.kt", l = {1569}, m = "getFastApiHomeCategory")
    public static final class C01391<T extends AppAdapter.Item> extends sj0 {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C01391(qj0<? super C01391> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CuevanaEuProvider.this.getFastApiHomeCategory(null, null, null, 0, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.CuevanaEuProvider$getGenre$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.CuevanaEuProvider", f = "CuevanaEuProvider.kt", l = {1569, 1529}, m = "getGenre")
    public static final class C01401 extends sj0 {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C01401(qj0<? super C01401> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CuevanaEuProvider.this.getGenre(null, 0, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.CuevanaEuProvider$getHome$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.CuevanaEuProvider", f = "CuevanaEuProvider.kt", l = {252}, m = "getHome")
    public static final class C01411 extends sj0 {
        int label;
        /* synthetic */ Object result;

        public C01411(qj0<? super C01411> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CuevanaEuProvider.this.getHome(this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.CuevanaEuProvider$getHome$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.CuevanaEuProvider$getHome$2", f = "CuevanaEuProvider.kt", l = {253, 257, 307, 310}, m = "invokeSuspend")
    public static final class C01422 extends v54 implements rf1 {
        int I$0;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        int label;

        public C01422(qj0<? super C01422> qj0Var) {
            super(2, qj0Var);
        }

        /* JADX WARN: Code duplicated, block: B:17:0x0070  */
        /* JADX WARN: Code duplicated, block: B:24:0x009f  */
        private static final Category invokeSuspend$parseSection(bx0 bx0Var, String str, String str2) {
            c11 c11VarB0;
            String strH;
            String strH2;
            b92 b92VarA;
            Object tvShow;
            f11 f11VarA0 = bx0Var.a0(str + " article");
            xv1.e(f11VarA0, "select(...)");
            ArrayList arrayList = new ArrayList();
            int size = f11VarA0.size();
            int i = 0;
            while (true) {
                Object obj = null;
                if (i >= size) {
                    break;
                }
                Object obj2 = f11VarA0.get(i);
                i++;
                c11 c11Var = (c11) obj2;
                c11 c11VarB1 = c11Var.b0("h2 a");
                if (c11VarB1 != null) {
                    String strD0 = c11VarB1.d0();
                    String strH3 = c11VarB1.h("href");
                    c11 c11VarB2 = c11Var.b0("img");
                    if (c11VarB2 != null) {
                        strH = c11VarB2.h("data-src");
                        if (strH.length() == 0) {
                            strH = c11VarB2.h("src");
                        }
                        if (strH.length() == 0) {
                            strH = c11VarB2.h("data-lazy-src");
                        }
                        if (strH == null) {
                            c11VarB0 = c11Var.b0(".backdrop");
                            if (c11VarB0 != null || (strH2 = c11VarB0.h("style")) == null || (b92VarA = b56.a(t00.x("url\\(['\"]?(.*?)['\"]?\\)", "compile(...)", strH2, "matcher(...)"), 0, strH2)) == null) {
                                strH = null;
                            } else {
                                strH = (String) ((z82) b92VarA.a()).get(1);
                            }
                        }
                    } else {
                        c11VarB0 = c11Var.b0(".backdrop");
                        if (c11VarB0 != null) {
                            strH = null;
                        } else {
                            strH = null;
                        }
                    }
                    String strFixImageUrl = strH != null ? CuevanaEuProvider.INSTANCE.fixImageUrl(strH) : null;
                    CuevanaEuProvider cuevanaEuProvider = CuevanaEuProvider.INSTANCE;
                    xv1.c(strH3);
                    if (cuevanaEuProvider.isMovieHref(strH3)) {
                        String strExtractId = cuevanaEuProvider.extractId(strH3);
                        xv1.c(strD0);
                        tvShow = new Movie(strExtractId, strD0, null, null, null, null, null, null, strFixImageUrl, null, null, null, null, null, null, null, false, 130812, null);
                    } else if (cuevanaEuProvider.isTvShowHref(strH3)) {
                        String strExtractId2 = cuevanaEuProvider.extractId(strH3);
                        xv1.c(strD0);
                        tvShow = new TvShow(strExtractId2, strD0, null, null, null, null, null, null, strFixImageUrl, null, null, null, null, null, null, null, null, false, 261884, null);
                    }
                    obj = tvShow;
                }
                if (obj != null) {
                    arrayList.add(obj);
                }
            }
            if (arrayList.isEmpty()) {
                return null;
            }
            return new Category(str2, arrayList);
        }

        @Override // defpackage.nr
        public final qj0<pu4> create(Object obj, qj0<?> qj0Var) {
            C01422 c01422 = new C01422(qj0Var);
            c01422.L$0 = obj;
            return c01422;
        }

        @Override // defpackage.rf1
        public final Object invoke(sk0 sk0Var, qj0<? super List<Category>> qj0Var) {
            return ((C01422) create(sk0Var, qj0Var)).invokeSuspend(pu4.a);
        }

        /* JADX WARN: Code duplicated, block: B:30:0x00b4  */
        /* JADX WARN: Code duplicated, block: B:33:0x00cd  */
        /* JADX WARN: Code duplicated, block: B:36:0x00da  */
        /* JADX WARN: Code duplicated, block: B:39:0x00e7  */
        /* JADX WARN: Code duplicated, block: B:42:0x00f2  */
        /* JADX WARN: Code duplicated, block: B:45:0x00ff  */
        /* JADX WARN: Code duplicated, block: B:48:0x010c  */
        /* JADX WARN: Code duplicated, block: B:51:0x0115 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:52:0x0116  */
        /* JADX WARN: Code duplicated, block: B:55:0x013c  */
        /* JADX WARN: Code duplicated, block: B:59:0x0147  */
        /* JADX WARN: Code duplicated, block: B:62:0x014c  */
        /* JADX WARN: Code duplicated, block: B:63:0x0156  */
        /* JADX WARN: Code duplicated, block: B:67:0x016a  */
        /* JADX WARN: Code duplicated, block: B:71:0x0175  */
        /* JADX WARN: Code duplicated, block: B:74:0x017a  */
        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) throws Throwable {
            sk0 sk0Var;
            bx0 bx0Var;
            ArrayList arrayList;
            Category categoryInvokeSuspend$parseSection;
            Category categoryInvokeSuspend$parseSection2;
            Category categoryInvokeSuspend$parseSection3;
            Category categoryInvokeSuspend$parseSection4;
            Category categoryInvokeSuspend$parseSection5;
            Category categoryInvokeSuspend$parseSection6;
            at0 at0VarA;
            Category[] categoryArr;
            int i;
            Category[] categoryArr2;
            List list;
            Category category;
            Category[] categoryArr3;
            tk0 tk0Var = tk0.R;
            int i2 = this.label;
            int i3 = 1;
            if (i2 == 0) {
                o56.d(obj);
                sk0 sk0Var2 = (sk0) this.L$0;
                CuevanaEuProvider cuevanaEuProvider = CuevanaEuProvider.INSTANCE;
                this.L$0 = sk0Var2;
                this.label = 1;
                Object cuevanaFastApiHome = cuevanaEuProvider.getCuevanaFastApiHome(this);
                if (cuevanaFastApiHome != tk0Var) {
                    sk0Var = sk0Var2;
                    obj = cuevanaFastApiHome;
                }
                return tk0Var;
            }
            if (i2 == 1) {
                sk0Var = (sk0) this.L$0;
                o56.d(obj);
            } else {
                if (i2 == 2) {
                    sk0Var = (sk0) this.L$0;
                    o56.d(obj);
                    bx0Var = (bx0) obj;
                    CuevanaEuProvider.INSTANCE.getBaseUrl();
                    bx0Var.V().getClass();
                    if (bx0Var.V().length() > 1000) {
                        String strV = bx0Var.V();
                        xv1.e(strV, "toString(...)");
                        c24.m0(1000, strV);
                    }
                    arrayList = new ArrayList();
                    categoryInvokeSuspend$parseSection = invokeSuspend$parseSection(bx0Var, "#last-movies", "Últimas Películas");
                    if (categoryInvokeSuspend$parseSection != null) {
                        arrayList.add(categoryInvokeSuspend$parseSection);
                    }
                    categoryInvokeSuspend$parseSection2 = invokeSuspend$parseSection(bx0Var, "#premiere-movies", "Estrenos Películas");
                    if (categoryInvokeSuspend$parseSection2 != null) {
                        arrayList.add(categoryInvokeSuspend$parseSection2);
                    }
                    categoryInvokeSuspend$parseSection3 = invokeSuspend$parseSection(bx0Var, "#trend-movies", "Tendencias Películas");
                    if (categoryInvokeSuspend$parseSection3 != null) {
                        arrayList.add(categoryInvokeSuspend$parseSection3);
                    }
                    categoryInvokeSuspend$parseSection4 = invokeSuspend$parseSection(bx0Var, "#last-series", "Últimas Series");
                    if (categoryInvokeSuspend$parseSection4 != null) {
                        arrayList.add(categoryInvokeSuspend$parseSection4);
                    }
                    categoryInvokeSuspend$parseSection5 = invokeSuspend$parseSection(bx0Var, "#premiere-series", "Estrenos Series");
                    if (categoryInvokeSuspend$parseSection5 != null) {
                        arrayList.add(categoryInvokeSuspend$parseSection5);
                    }
                    categoryInvokeSuspend$parseSection6 = invokeSuspend$parseSection(bx0Var, "#trend-series", "Tendencias Series");
                    if (categoryInvokeSuspend$parseSection6 != null) {
                        arrayList.add(categoryInvokeSuspend$parseSection6);
                    }
                    if (!arrayList.isEmpty()) {
                        return arrayList;
                    }
                    bt0 bt0VarA = l46.a(sk0Var, null, new CuevanaEuProvider$getHome$2$movies$1(null), 3);
                    at0VarA = l46.a(sk0Var, null, new CuevanaEuProvider$getHome$2$tvShows$1(null), 3);
                    categoryArr = new Category[2];
                    this.L$0 = at0VarA;
                    this.L$1 = categoryArr;
                    this.L$2 = categoryArr;
                    i = 0;
                    this.I$0 = 0;
                    this.label = 3;
                    obj = bt0VarA.t(this);
                    if (obj != tk0Var) {
                        categoryArr2 = categoryArr;
                        if (((List) obj).isEmpty()) {
                            obj = null;
                        }
                        list = (List) obj;
                        if (list != null) {
                            category = new Category("Últimas Películas", ic0.p0(list, 20));
                        } else {
                            category = null;
                        }
                        categoryArr2[i] = category;
                        this.L$0 = categoryArr;
                        this.L$1 = categoryArr;
                        this.L$2 = null;
                        this.I$0 = 1;
                        this.label = 4;
                        obj = at0VarA.L(this);
                        if (obj != tk0Var) {
                            categoryArr3 = categoryArr;
                        }
                    }
                    return tk0Var;
                }
                if (i2 == 3) {
                    int i4 = this.I$0;
                    categoryArr2 = (Category[]) this.L$2;
                    Category[] categoryArr4 = (Category[]) this.L$1;
                    at0VarA = (at0) this.L$0;
                    o56.d(obj);
                    i = i4;
                    categoryArr = categoryArr4;
                    if (((List) obj).isEmpty()) {
                        obj = null;
                    }
                    list = (List) obj;
                    if (list != null) {
                        category = new Category("Últimas Películas", ic0.p0(list, 20));
                    } else {
                        category = null;
                    }
                    categoryArr2[i] = category;
                    this.L$0 = categoryArr;
                    this.L$1 = categoryArr;
                    this.L$2 = null;
                    this.I$0 = 1;
                    this.label = 4;
                    obj = at0VarA.L(this);
                    if (obj != tk0Var) {
                        categoryArr3 = categoryArr;
                    }
                    return tk0Var;
                }
                if (i2 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i3 = this.I$0;
                categoryArr3 = (Category[]) this.L$1;
                categoryArr = (Category[]) this.L$0;
                o56.d(obj);
            }
            if (((List) obj).isEmpty()) {
                obj = null;
            }
            List list2 = (List) obj;
            categoryArr3[i3] = list2 != null ? new Category("Últimas Series", ic0.p0(list2, 20)) : null;
            xv1.f(categoryArr, "elements");
            return yg.v(categoryArr);
            if (((List) obj).isEmpty()) {
                obj = null;
            }
            List list3 = (List) obj;
            if (list3 != null) {
                return list3;
            }
            CuevanaEuProvider cuevanaEuProvider2 = CuevanaEuProvider.INSTANCE;
            CuevanaEuService service = cuevanaEuProvider2.getService();
            String strP = t00.p(cuevanaEuProvider2.getBaseUrl(), "/");
            this.L$0 = sk0Var;
            this.label = 2;
            obj = service.getPage(strP, this);
            if (obj != tk0Var) {
                bx0Var = (bx0) obj;
                CuevanaEuProvider.INSTANCE.getBaseUrl();
                bx0Var.V().getClass();
                if (bx0Var.V().length() > 1000) {
                    String strV2 = bx0Var.V();
                    xv1.e(strV2, "toString(...)");
                    c24.m0(1000, strV2);
                }
                arrayList = new ArrayList();
                categoryInvokeSuspend$parseSection = invokeSuspend$parseSection(bx0Var, "#last-movies", "Últimas Películas");
                if (categoryInvokeSuspend$parseSection != null) {
                    arrayList.add(categoryInvokeSuspend$parseSection);
                }
                categoryInvokeSuspend$parseSection2 = invokeSuspend$parseSection(bx0Var, "#premiere-movies", "Estrenos Películas");
                if (categoryInvokeSuspend$parseSection2 != null) {
                    arrayList.add(categoryInvokeSuspend$parseSection2);
                }
                categoryInvokeSuspend$parseSection3 = invokeSuspend$parseSection(bx0Var, "#trend-movies", "Tendencias Películas");
                if (categoryInvokeSuspend$parseSection3 != null) {
                    arrayList.add(categoryInvokeSuspend$parseSection3);
                }
                categoryInvokeSuspend$parseSection4 = invokeSuspend$parseSection(bx0Var, "#last-series", "Últimas Series");
                if (categoryInvokeSuspend$parseSection4 != null) {
                    arrayList.add(categoryInvokeSuspend$parseSection4);
                }
                categoryInvokeSuspend$parseSection5 = invokeSuspend$parseSection(bx0Var, "#premiere-series", "Estrenos Series");
                if (categoryInvokeSuspend$parseSection5 != null) {
                    arrayList.add(categoryInvokeSuspend$parseSection5);
                }
                categoryInvokeSuspend$parseSection6 = invokeSuspend$parseSection(bx0Var, "#trend-series", "Tendencias Series");
                if (categoryInvokeSuspend$parseSection6 != null) {
                    arrayList.add(categoryInvokeSuspend$parseSection6);
                }
                if (!arrayList.isEmpty()) {
                    return arrayList;
                }
                bt0 bt0VarA2 = l46.a(sk0Var, null, new CuevanaEuProvider$getHome$2$movies$1(null), 3);
                at0VarA = l46.a(sk0Var, null, new CuevanaEuProvider$getHome$2$tvShows$1(null), 3);
                categoryArr = new Category[2];
                this.L$0 = at0VarA;
                this.L$1 = categoryArr;
                this.L$2 = categoryArr;
                i = 0;
                this.I$0 = 0;
                this.label = 3;
                obj = bt0VarA2.t(this);
                if (obj != tk0Var) {
                    categoryArr2 = categoryArr;
                    if (((List) obj).isEmpty()) {
                        obj = null;
                    }
                    list = (List) obj;
                    if (list != null) {
                        category = new Category("Últimas Películas", ic0.p0(list, 20));
                    } else {
                        category = null;
                    }
                    categoryArr2[i] = category;
                    this.L$0 = categoryArr;
                    this.L$1 = categoryArr;
                    this.L$2 = null;
                    this.I$0 = 1;
                    this.label = 4;
                    obj = at0VarA.L(this);
                    if (obj != tk0Var) {
                        categoryArr3 = categoryArr;
                        if (((List) obj).isEmpty()) {
                            obj = null;
                        }
                        List list4 = (List) obj;
                        categoryArr3[i3] = list4 != null ? new Category("Últimas Series", ic0.p0(list4, 20)) : null;
                        xv1.f(categoryArr, "elements");
                        return yg.v(categoryArr);
                    }
                }
            }
            return tk0Var;
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.CuevanaEuProvider$getMovie$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.CuevanaEuProvider", f = "CuevanaEuProvider.kt", l = {1569, 480, 513, 521}, m = "getMovie")
    public static final class C01431 extends sj0 {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        public C01431(qj0<? super C01431> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CuevanaEuProvider.this.getMovie(null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.CuevanaEuProvider$getMovies$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.CuevanaEuProvider", f = "CuevanaEuProvider.kt", l = {1569, 394}, m = "getMovies")
    public static final class C01441 extends sj0 {
        int I$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C01441(qj0<? super C01441> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CuevanaEuProvider.this.getMovies(0, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.CuevanaEuProvider$getMovies$5, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class AnonymousClass5 extends u02 implements df1 {
        public static final AnonymousClass5 INSTANCE = new AnonymousClass5();

        public AnonymousClass5() {
            super(1);
        }

        @Override // defpackage.df1
        public final List<Movie> invoke(bx0 bx0Var) {
            xv1.f(bx0Var, "document");
            List<vk4> articles = CuevanaEuProvider.INSTANCE.parseArticles(bx0Var);
            ArrayList arrayList = new ArrayList();
            for (vk4 vk4Var : articles) {
                c11 c11Var = (c11) vk4Var.R;
                c11 c11Var2 = (c11) vk4Var.S;
                String str = (String) vk4Var.T;
                CuevanaEuProvider cuevanaEuProvider = CuevanaEuProvider.INSTANCE;
                Movie movie = cuevanaEuProvider.isMovieHref(str) ? new Movie(cuevanaEuProvider.extractId(str), cuevanaEuProvider.extractTitle(c11Var, c11Var2), null, null, null, null, null, null, cuevanaEuProvider.extractPoster(c11Var), null, null, null, null, null, null, null, false, 130812, null) : null;
                if (movie != null) {
                    arrayList.add(movie);
                }
            }
            return arrayList;
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.CuevanaEuProvider$getServers$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.CuevanaEuProvider", f = "CuevanaEuProvider.kt", l = {1569, 1593, 1617, 1641, 1667}, m = "getServers")
    public static final class C01451 extends sj0 {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public C01451(qj0<? super C01451> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CuevanaEuProvider.this.getServers(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.CuevanaEuProvider$getTvShow$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.CuevanaEuProvider", f = "CuevanaEuProvider.kt", l = {1569, 623, 626, 672, 684, 706}, m = "getTvShow")
    public static final class C01461 extends sj0 {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;
        /* synthetic */ Object result;

        public C01461(qj0<? super C01461> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CuevanaEuProvider.this.getTvShow(null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.CuevanaEuProvider$getTvShows$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.CuevanaEuProvider", f = "CuevanaEuProvider.kt", l = {1569, 1606, 447}, m = "getTvShows")
    public static final class C01471 extends sj0 {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C01471(qj0<? super C01471> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CuevanaEuProvider.this.getTvShows(0, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.CuevanaEuProvider$getTvShows$5, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class C01485 extends u02 implements df1 {
        public static final C01485 INSTANCE = new C01485();

        public C01485() {
            super(1);
        }

        @Override // defpackage.df1
        public final List<TvShow> invoke(bx0 bx0Var) {
            xv1.f(bx0Var, "document");
            List<vk4> articles = CuevanaEuProvider.INSTANCE.parseArticles(bx0Var);
            ArrayList arrayList = new ArrayList();
            for (vk4 vk4Var : articles) {
                c11 c11Var = (c11) vk4Var.R;
                c11 c11Var2 = (c11) vk4Var.S;
                String str = (String) vk4Var.T;
                CuevanaEuProvider cuevanaEuProvider = CuevanaEuProvider.INSTANCE;
                TvShow tvShow = !cuevanaEuProvider.isTvShowHref(str) ? null : new TvShow(cuevanaEuProvider.extractId(str), cuevanaEuProvider.extractTitle(c11Var, c11Var2), null, null, null, null, null, null, cuevanaEuProvider.extractPoster(c11Var), null, null, null, null, null, null, null, null, false, 261884, null);
                if (tvShow != null) {
                    arrayList.add(tvShow);
                }
            }
            return arrayList;
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.CuevanaEuProvider$getVideo$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.CuevanaEuProvider", f = "CuevanaEuProvider.kt", l = {1119, 1135, 1146}, m = "getVideo")
    public static final class C01491 extends sj0 {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C01491(qj0<? super C01491> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CuevanaEuProvider.this.getVideo(null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.CuevanaEuProvider$loadFirstNonEmptyCatalog$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.CuevanaEuProvider", f = "CuevanaEuProvider.kt", l = {1463}, m = "loadFirstNonEmptyCatalog")
    public static final class C01501<T> extends sj0 {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C01501(qj0<? super C01501> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CuevanaEuProvider.this.loadFirstNonEmptyCatalog(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.CuevanaEuProvider$search$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.CuevanaEuProvider", f = "CuevanaEuProvider.kt", l = {1569, 354}, m = "search")
    public static final class C01511 extends sj0 {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C01511(qj0<? super C01511> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CuevanaEuProvider.this.search(null, 0, this);
        }
    }

    private CuevanaEuProvider() {
    }

    /* JADX WARN: Code duplicated, block: B:14:0x002c  */
    /* JADX WARN: Code duplicated, block: B:24:0x0054  */
    /* JADX WARN: Code duplicated, block: B:26:0x0057  */
    /* JADX WARN: Code duplicated, block: B:31:0x0064  */
    /* JADX WARN: Code duplicated, block: B:33:0x0067  */
    private final String buildCuevanaServerName(FastApiPlayerEntry fastApiPlayerEntry) {
        cq1 cq1VarC;
        cq1 cq1VarC2;
        String server;
        String str;
        String url = fastApiPlayerEntry.getUrl();
        xv1.f(url, "<this>");
        String str2 = null;
        try {
            bq1 bq1Var = new bq1();
            bq1Var.f(null, url);
            cq1VarC = bq1Var.c();
        } catch (IllegalArgumentException unused) {
            cq1VarC = null;
        }
        if (cq1VarC == null || (server = cq1VarC.h("server")) == null) {
            String url2 = fastApiPlayerEntry.getUrl();
            xv1.f(url2, "<this>");
            try {
                bq1 bq1Var2 = new bq1();
                bq1Var2.f(null, url2);
                cq1VarC2 = bq1Var2.c();
            } catch (IllegalArgumentException unused2) {
                cq1VarC2 = null;
            }
            if (cq1VarC2 != null || (str = cq1VarC2.d) == null) {
                server = null;
            } else {
                server = c24.S(str, "www.");
                if (c24.J(server)) {
                    server = null;
                }
            }
            if (server == null) {
                server = fastApiPlayerEntry.getServer();
                if (server != null || c24.J(server)) {
                    server = null;
                }
                if (server == null) {
                    server = "Server";
                }
            }
        } else {
            if (c24.J(server)) {
                server = null;
            }
            if (server == null) {
                String url3 = fastApiPlayerEntry.getUrl();
                xv1.f(url3, "<this>");
                bq1 bq1Var3 = new bq1();
                bq1Var3.f(null, url3);
                cq1VarC2 = bq1Var3.c();
                if (cq1VarC2 != null) {
                    server = null;
                } else {
                    server = null;
                }
                if (server == null) {
                    server = fastApiPlayerEntry.getServer();
                    if (server != null) {
                        server = null;
                    } else {
                        server = null;
                    }
                    if (server == null) {
                        server = "Server";
                    }
                }
            }
        }
        String lang = fastApiPlayerEntry.getLang();
        if (lang == null || c24.J(lang)) {
            lang = null;
        }
        String quality = fastApiPlayerEntry.getQuality();
        if (quality != null && !c24.J(quality)) {
            str2 = quality;
        }
        return ic0.a0(yg.v(new String[]{server, lang, str2}), " | ", null, null, null, 62);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String extractId(String str) {
        return c24.q0(c24.f0(str, getBaseUrl(), str), '/');
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String extractPoster(c11 c11Var) {
        String strH;
        String strH2;
        b92 b92VarA;
        c11 c11VarB0 = c11Var.b0("img");
        if (c11VarB0 != null) {
            strH = c11VarB0.h("data-src");
            if (strH.length() == 0) {
                strH = c11VarB0.h("src");
            }
            if (strH.length() == 0) {
                strH = c11VarB0.h("data-lazy-src");
            }
            if (strH.length() == 0) {
                String strH3 = c11VarB0.h("srcset");
                xv1.e(strH3, "attr(...)");
                strH = c24.i0(strH3, " ", strH3);
            }
        } else {
            c11 c11VarB1 = c11Var.b0(".backdrop");
            strH = (c11VarB1 == null || (strH2 = c11VarB1.h("style")) == null || (b92VarA = b56.a(t00.x("url\\(['\"]?(.*?)['\"]?\\)", "compile(...)", strH2, "matcher(...)"), 0, strH2)) == null) ? null : (String) ((z82) b92VarA.a()).get(1);
        }
        if (strH != null) {
            return INSTANCE.fixImageUrl(strH);
        }
        return null;
    }

    private final String extractSlug(String str) {
        return c24.h0(c24.q0(str, '/'), "/");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String extractTitle(c11 c11Var, c11 c11Var2) {
        String strD0 = c11Var2.d0();
        if (c24.J(strD0)) {
            c11 c11VarB0 = c11Var.b0("h2, h3");
            strD0 = c11VarB0 != null ? c11VarB0.d0() : null;
            if (strD0 == null) {
                strD0 = "";
            }
        }
        if (c24.J(strD0)) {
            c11 c11VarB1 = c11Var.b0("img[alt]");
            String strH = c11VarB1 != null ? c11VarB1.h("alt") : null;
            strD0 = strH != null ? strH : "";
        }
        return c24.p0(strD0).toString();
    }

    private final Integer extractYear(String str) {
        Pattern patternCompile = Pattern.compile("(19|20)\\d{2}");
        xv1.e(patternCompile, "compile(...)");
        if (str == null) {
            str = "";
        }
        b92 b92VarD = t00.d(patternCompile, str, "matcher(...)", 0, str);
        if (b92VarD != null) {
            return j24.k(b92VarD.c());
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:129:0x0162 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:48:0x0180 A[Catch: Exception -> 0x01a0, TRY_ENTER, TRY_LEAVE, TryCatch #7 {Exception -> 0x01a0, blocks: (B:44:0x0170, B:48:0x0180), top: B:119:0x0170 }] */
    /* JADX WARN: Code duplicated, block: B:53:0x0193 A[LOOP:1: B:38:0x015e->B:53:0x0193, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:82:0x0226 -> B:131:0x0227). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:85:0x022b -> B:125:0x0239). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object fallbackGetEpisodesBySeason(java.lang.String r18, defpackage.qj0<? super java.util.List<com.streamflixreborn.streamflix.models.Episode>> r19) {
        /*
            Method dump skipped, instruction units count: 625
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.streamflixreborn.streamflix.providers.CuevanaEuProvider.fallbackGetEpisodesBySeason(java.lang.String, qj0):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Episode fastApiEpisodeToHomeEpisode(FastApiEpisodeSummary fastApiEpisodeSummary) {
        String strZ = t00.z("episodio/", fastApiEpisodeSummary.getSlug());
        int episode_number = fastApiEpisodeSummary.getEpisode_number();
        String title = fastApiEpisodeSummary.getTitle();
        String date = fastApiEpisodeSummary.getDate();
        String still_path = fastApiEpisodeSummary.getStill_path();
        return new Episode(strZ, episode_number, title, date, still_path != null ? fixImageUrl(still_path) : null, fastApiEpisodeSummary.getOverview(), null, new Season("", fastApiEpisodeSummary.getSeason_number(), cd2.l(fastApiEpisodeSummary.getSeason_number(), "Temporada "), null, null, null, 56, null), 64, null);
    }

    private final AppAdapter.Item fastApiPostToItem(FastApiSinglePost fastApiSinglePost) {
        String type = fastApiSinglePost.getType();
        int iHashCode = type.hashCode();
        if (iHashCode != -1413116289) {
            if (iHashCode == -1068259517) {
                if (type.equals("movies")) {
                    return fastApiPostToMovie(fastApiSinglePost);
                }
                return null;
            }
            if (iHashCode != -936101932 || !type.equals("tvshows")) {
                return null;
            }
        } else if (!type.equals("animes")) {
            return null;
        }
        return fastApiPostToTvShow(fastApiSinglePost);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Movie fastApiPostToMovie(FastApiSinglePost fastApiSinglePost) {
        if (!xv1.a(fastApiSinglePost.getType(), "movies")) {
            return null;
        }
        String strZ = t00.z("peliculas/", fastApiSinglePost.getSlug());
        String title = fastApiSinglePost.getTitle();
        String overview = fastApiSinglePost.getOverview();
        String release_date = fastApiSinglePost.getRelease_date();
        Integer runtimeMinutes = parseRuntimeMinutes(fastApiSinglePost.getRuntime());
        Double rating = parseRating(fastApiSinglePost);
        String poster = fastApiSinglePost.getPoster();
        String strFixImageUrl = poster != null ? fixImageUrl(poster) : null;
        String backdrop = fastApiSinglePost.getBackdrop();
        return new Movie(strZ, title, overview, release_date, runtimeMinutes, null, null, rating, strFixImageUrl, backdrop != null ? fixImageUrl(backdrop) : null, null, null, null, null, null, null, false, 130144, null);
    }

    private final Show fastApiPostToShow(FastApiSinglePost fastApiSinglePost) {
        String type = fastApiSinglePost.getType();
        int iHashCode = type.hashCode();
        if (iHashCode != -1413116289) {
            if (iHashCode == -1068259517) {
                if (type.equals("movies")) {
                    return fastApiPostToMovie(fastApiSinglePost);
                }
                return null;
            }
            if (iHashCode != -936101932 || !type.equals("tvshows")) {
                return null;
            }
        } else if (!type.equals("animes")) {
            return null;
        }
        return fastApiPostToTvShow(fastApiSinglePost);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final TvShow fastApiPostToTvShow(FastApiSinglePost fastApiSinglePost) {
        if (!xv1.a(fastApiSinglePost.getType(), "tvshows") && !xv1.a(fastApiSinglePost.getType(), "animes")) {
            return null;
        }
        String strF = sc0.f(xv1.a(fastApiSinglePost.getType(), "animes") ? "animes" : "series", "/", fastApiSinglePost.getSlug());
        String title = fastApiSinglePost.getTitle();
        String overview = fastApiSinglePost.getOverview();
        String release_date = fastApiSinglePost.getRelease_date();
        Integer runtimeMinutes = parseRuntimeMinutes(fastApiSinglePost.getRuntime());
        Double rating = parseRating(fastApiSinglePost);
        String poster = fastApiSinglePost.getPoster();
        String strFixImageUrl = poster != null ? fixImageUrl(poster) : null;
        String backdrop = fastApiSinglePost.getBackdrop();
        return new TvShow(strF, title, overview, release_date, runtimeMinutes, null, null, rating, strFixImageUrl, backdrop != null ? fixImageUrl(backdrop) : null, null, null, null, null, null, null, null, false, 261216, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object fetchRyusakiStreamUrl(String str, String str2, String str3, String str4, String str5, String str6, qj0<? super String> qj0Var) {
        C01361 c01361;
        if (qj0Var instanceof C01361) {
            c01361 = (C01361) qj0Var;
            int i = c01361.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c01361.label = i - Integer.MIN_VALUE;
            } else {
                c01361 = new C01361(qj0Var);
            }
        } else {
            c01361 = new C01361(qj0Var);
        }
        Object objG = c01361.result;
        tk0 tk0Var = tk0.R;
        int i2 = c01361.label;
        try {
            if (i2 == 0) {
                o56.d(objG);
                v06 v06Var = new v06(8);
                v06Var.j("tmdbId", str);
                v06Var.j("contentType", str2);
                v06Var.j("serverId", str3);
                if (str5 != null && str5.length() > 0) {
                    v06Var.j("season", str5);
                }
                if (str6 != null && str6.length() > 0) {
                    v06Var.j("episode", str6);
                }
                ck3 ck3Var = new ck3();
                ck3Var.h(getBaseUrl() + "/wp-json/ryusaki-sync/v1/request-stream");
                ck3Var.d("X-WP-Nonce", str4);
                ck3Var.f("POST", new ic1((ArrayList) v06Var.S, (ArrayList) v06Var.T));
                dk3 dk3VarB = ck3Var.b();
                zq0 zq0Var = jw0.b;
                CuevanaEuProvider$fetchRyusakiStreamUrl$responseBody$1 cuevanaEuProvider$fetchRyusakiStreamUrl$responseBody$1 = new CuevanaEuProvider$fetchRyusakiStreamUrl$responseBody$1(dk3VarB, null);
                c01361.label = 1;
                objG = l46.g(zq0Var, cuevanaEuProvider$fetchRyusakiStreamUrl$responseBody$1, c01361);
                if (objG == tk0Var) {
                    return tk0Var;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                o56.d(objG);
            }
            String str7 = (String) objG;
            if (str7 == null) {
                return null;
            }
            qx1 qx1Var = json;
            qx1Var.getClass();
            return ((RyusakiStreamResponse) qx1Var.a(RyusakiStreamResponse.Companion.serializer(), str7)).getStreamUrl();
        } catch (Exception e) {
            Log.e(TAG, "fetchRyusakiStreamUrl error: " + e.getMessage(), e);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String fixImageUrl(String str) {
        if (str.length() == 0 || k24.u(str, "data:image", false)) {
            return null;
        }
        if (k24.u(str, "http", false)) {
            return str;
        }
        if (k24.u(str, "//", false)) {
            return "https:".concat(str);
        }
        if (k24.u(str, "/thumbs/", false) || k24.u(str, "/backdrops/", false) || k24.u(str, "/logos/", false) || k24.u(str, "/wp-content/", false)) {
            return sc0.f(getBaseUrl(), "/", c24.u0(str, '/'));
        }
        ni3 ni3Var = ni3.IGNORE_CASE;
        Pattern patternCompile = Pattern.compile("^/[A-Za-z0-9._-]+\\.(jpg|jpeg|png)$", hl0.y(2));
        xv1.e(patternCompile, "compile(...)");
        return patternCompile.matcher(str).matches() ? TMDb3.INSTANCE.getOriginal(str) : sc0.f(getBaseUrl(), "/", c24.u0(str, '/'));
    }

    private final Genre genreFromId(int i) {
        qw2 qw2Var;
        switch (i) {
            case 25:
                qw2Var = new qw2("Aventura", "aventura");
                break;
            case DefaultTimeBar.DEFAULT_TOUCH_TARGET_HEIGHT_DP /* 26 */:
                qw2Var = new qw2("Acción", "accion");
                break;
            case 27:
                qw2Var = new qw2("Ciencia ficción", "ciencia-ficcion");
                break;
            case 53:
                qw2Var = new qw2("Animación", "animacion");
                break;
            case 54:
                qw2Var = new qw2("Familia", "familia");
                break;
            case 80:
                qw2Var = new qw2("Comedia", "comedia");
                break;
            case 81:
                qw2Var = new qw2("Drama", "drama");
                break;
            case 82:
                qw2Var = new qw2("Romance", "romance");
                break;
            case 163:
                qw2Var = new qw2("Fantasia", "fantasia");
                break;
            case 190:
                qw2Var = new qw2("Crimen", "crimen");
                break;
            case 214:
                qw2Var = new qw2("Bélica", "belica");
                break;
            case 251:
                qw2Var = new qw2("Kids", "kids");
                break;
            case 252:
                qw2Var = new qw2("Sci-Fi & Fantasy", "sci-fi-fantasy");
                break;
            case 253:
                qw2Var = new qw2("Action & Adventure", "action-adventure");
                break;
            case 278:
                qw2Var = new qw2("Western", "western");
                break;
            case 345:
                qw2Var = new qw2("Suspense", "suspense");
                break;
            case 401:
                qw2Var = new qw2("Misterio", "misterio");
                break;
            case 437:
                qw2Var = new qw2("Musica", "musica");
                break;
            case 680:
                qw2Var = new qw2("Historia", "historia");
                break;
            case 1002:
                qw2Var = new qw2("War & Politics", "war-politics");
                break;
            case 1502:
                qw2Var = new qw2("Terror", "terror");
                break;
            case 7952:
                qw2Var = new qw2("Pelicula de TV", "pelicula-de-tv");
                break;
            case 8690:
                qw2Var = new qw2("Documental", "documental");
                break;
            case 17547:
                qw2Var = new qw2("Reality", "reality");
                break;
            case 26793:
                qw2Var = new qw2("Soap", "soap");
                break;
            default:
                qw2Var = null;
                break;
        }
        if (qw2Var == null) {
            return null;
        }
        return new Genre((String) qw2Var.S, (String) qw2Var.R, null, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ut2 getClient() {
        if (_client == null) {
            _client = getOkHttpClient();
        }
        ut2 ut2Var = _client;
        xv1.c(ut2Var);
        return ut2Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object getCuevanaFastApiHome(qj0<? super List<Category>> qj0Var) {
        return e86.b(new AnonymousClass2(null), qj0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:47:0x0148  */
    /* JADX WARN: Code duplicated, block: B:49:0x015a  */
    /* JADX WARN: Code duplicated, block: B:51:0x0166  */
    /* JADX WARN: Code duplicated, block: B:58:0x0185  */
    /* JADX WARN: Code duplicated, block: B:61:0x019c A[LOOP:2: B:59:0x0196->B:61:0x019c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:63:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:65:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:69:0x01d1 A[LOOP:3: B:67:0x01cb->B:69:0x01d1, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:77:0x017b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Code duplicated, block: B:80:0x0142 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:84:0x0169 A[SYNTHETIC] */
    public final Object getCuevanaSeasons(String str, FastApiSinglePost fastApiSinglePost, qj0<? super List<Season>> qj0Var) {
        C01371 c01371;
        String str2;
        cq1 cq1VarC;
        Object objG;
        Exception exc;
        String str3;
        String str4;
        Object data;
        FastApiEpisodeListData fastApiEpisodeListData;
        ArrayList arrayList;
        Iterator it;
        List<String> seasons;
        ArrayList arrayList2;
        ArrayList arrayList3;
        Iterator<T> it2;
        StringBuilder sb;
        int length;
        int i;
        Integer numK;
        char cCharAt;
        if (qj0Var instanceof C01371) {
            c01371 = (C01371) qj0Var;
            int i2 = c01371.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c01371.label = i2 - Integer.MIN_VALUE;
            } else {
                c01371 = new C01371(qj0Var);
            }
        } else {
            c01371 = new C01371(qj0Var);
        }
        Object obj = c01371.result;
        tk0 tk0Var = tk0.R;
        int i3 = c01371.label;
        List listN0 = null;
        if (i3 == 0) {
            o56.d(obj);
            str2 = "/single/episodes/list";
            Map mapE = q82.e(new qw2("_id", String.valueOf(fastApiSinglePost.get_id())), new qw2("season", "1"), new qw2(TMDb3.Params.Key.PAGE, "1"), new qw2("postsPerPage", "1"));
            try {
                String str5 = getBaseUrl() + "/wp-api/v1";
                xv1.f(str5, "<this>");
                try {
                    bq1 bq1Var = new bq1();
                    bq1Var.f(null, str5);
                    cq1VarC = bq1Var.c();
                } catch (IllegalArgumentException unused) {
                    cq1VarC = null;
                }
                if (cq1VarC == null) {
                    data = null;
                } else {
                    bq1 bq1VarF = cq1VarC.f();
                    bq1VarF.a(c24.u0("/single/episodes/list", '/'));
                    for (Map.Entry entry : mapE.entrySet()) {
                        bq1VarF.b((String) entry.getKey(), (String) entry.getValue());
                    }
                    cq1 cq1VarC2 = bq1VarF.c();
                    zq0 zq0Var = jw0.b;
                    CuevanaEuProvider$getFastApi$body$1 cuevanaEuProvider$getFastApi$body$1 = new CuevanaEuProvider$getFastApi$body$1(cq1VarC2, null);
                    c01371.L$0 = str;
                    c01371.L$1 = "/single/episodes/list";
                    c01371.label = 1;
                    objG = l46.g(zq0Var, cuevanaEuProvider$getFastApi$body$1, c01371);
                    if (objG == tk0Var) {
                        return tk0Var;
                    }
                }
            } catch (Exception e) {
                str3 = str;
                str4 = str2;
                exc = e;
                Log.e(TAG, sc0.g("getFastApi error for ", str4, ": ", exc.getMessage()), exc);
                str = str3;
            }
            fastApiEpisodeListData = (FastApiEpisodeListData) data;
            if (fastApiEpisodeListData != null && (seasons = fastApiEpisodeListData.getSeasons()) != null) {
                arrayList2 = new ArrayList();
                for (String str6 : seasons) {
                    sb = new StringBuilder();
                    length = str6.length();
                    for (i = 0; i < length; i++) {
                        cCharAt = str6.charAt(i);
                        if (Character.isDigit(cCharAt)) {
                            sb.append(cCharAt);
                        }
                    }
                    String string = sb.toString();
                    xv1.e(string, "toString(...)");
                    numK = j24.k(string);
                    if (numK != null) {
                        arrayList2.add(numK);
                    }
                }
                if (arrayList2.isEmpty()) {
                    List<FastApiEpisodeSummary> posts = fastApiEpisodeListData.getPosts();
                    arrayList3 = new ArrayList(kc0.B(posts, 10));
                    it2 = posts.iterator();
                    while (it2.hasNext()) {
                        arrayList3.add(new Integer(((FastApiEpisodeSummary) it2.next()).getSeason_number()));
                    }
                    listN0 = ic0.n0(ic0.O(arrayList3));
                } else {
                    listN0 = arrayList2;
                }
            }
            if (listN0 == null) {
                listN0 = j21.R;
            }
            arrayList = new ArrayList(kc0.B(listN0, 10));
            it = listN0.iterator();
            while (it.hasNext()) {
                int iIntValue = ((Number) it.next()).intValue();
                arrayList.add(new Season(cd2.m(iIntValue, str, "/temporada-"), iIntValue, cd2.l(iIntValue, "Temporada "), null, null, null, 56, null));
            }
            return arrayList;
        }
        if (i3 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        str4 = (String) c01371.L$1;
        str3 = (String) c01371.L$0;
        try {
            o56.d(obj);
            str2 = str4;
            str = str3;
            objG = obj;
        } catch (Exception e2) {
            exc = e2;
            Log.e(TAG, sc0.g("getFastApi error for ", str4, ": ", exc.getMessage()), exc);
            str = str3;
        }
        String str7 = (String) objG;
        if (str7 == null) {
            data = null;
        } else {
            qx1 qx1Var = json;
            qx1Var.getClass();
            data = ((FastApiEnvelope) qx1Var.a(FastApiEnvelope.Companion.serializer(FastApiEpisodeListData.Companion.serializer()), str7)).getData();
        }
        fastApiEpisodeListData = (FastApiEpisodeListData) data;
        if (fastApiEpisodeListData != null) {
            arrayList2 = new ArrayList();
            while (r0.hasNext()) {
                sb = new StringBuilder();
                length = str6.length();
                while (i < length) {
                    cCharAt = str6.charAt(i);
                    if (Character.isDigit(cCharAt)) {
                        sb.append(cCharAt);
                    }
                }
                String string2 = sb.toString();
                xv1.e(string2, "toString(...)");
                numK = j24.k(string2);
                if (numK != null) {
                    arrayList2.add(numK);
                }
            }
            if (arrayList2.isEmpty()) {
                List<FastApiEpisodeSummary> posts2 = fastApiEpisodeListData.getPosts();
                arrayList3 = new ArrayList(kc0.B(posts2, 10));
                it2 = posts2.iterator();
                while (it2.hasNext()) {
                    arrayList3.add(new Integer(((FastApiEpisodeSummary) it2.next()).getSeason_number()));
                }
                listN0 = ic0.n0(ic0.O(arrayList3));
            } else {
                listN0 = arrayList2;
            }
        }
        if (listN0 == null) {
            listN0 = j21.R;
        }
        arrayList = new ArrayList(kc0.B(listN0, 10));
        it = listN0.iterator();
        while (it.hasNext()) {
            int iIntValue2 = ((Number) it.next()).intValue();
            arrayList.add(new Season(cd2.m(iIntValue2, str, "/temporada-"), iIntValue2, cd2.l(iIntValue2, "Temporada "), null, null, null, 56, null));
        }
        return arrayList;
    }

    private final String getCuevanaShowPostType(String str) {
        String strJ0 = c24.j0(c24.q0(str, '/'), '/');
        return strJ0.equals("anime") ? true : strJ0.equals("animes") ? "animes" : "tvshows";
    }

    private final <T> Object getFastApi(String str, Map<String, String> map, qj0<? super T> qj0Var) {
        cq1 cq1VarC;
        try {
            String str2 = getBaseUrl() + "/wp-api/v1";
            xv1.f(str2, "<this>");
            try {
                bq1 bq1Var = new bq1();
                bq1Var.f(null, str2);
                cq1VarC = bq1Var.c();
            } catch (IllegalArgumentException unused) {
                cq1VarC = null;
            }
            if (cq1VarC != null) {
                bq1 bq1VarF = cq1VarC.f();
                bq1VarF.a(c24.u0(str, '/'));
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    bq1VarF.b(entry.getKey(), entry.getValue());
                }
                if (((String) l46.g(jw0.b, new CuevanaEuProvider$getFastApi$body$1(bq1VarF.c(), null), qj0Var)) != null) {
                    hl0 hl0Var = json.b;
                    FastApiEnvelope.Companion companion = FastApiEnvelope.Companion;
                    throw new UnsupportedOperationException("This function has a reified type parameter and thus can only be inlined at compilation time, not called directly.");
                }
            }
            return null;
        } catch (Exception e) {
            Log.e(TAG, sc0.g("getFastApi error for ", str, ": ", e.getMessage()), e);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:45:0x0144  */
    /* JADX WARN: Code duplicated, block: B:51:0x0159  */
    /* JADX WARN: Code duplicated, block: B:53:0x015c  */
    /* JADX WARN: Code duplicated, block: B:61:0x014e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:63:0x013e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public final <T extends AppAdapter.Item> Object getFastApiHomeCategory(String str, String str2, String str3, int i, String str4, df1 df1Var, qj0<? super Category> qj0Var) {
        C01391 c01391;
        Object data;
        FastApiPageData fastApiPageData;
        List<FastApiSinglePost> posts;
        ArrayList arrayList;
        Iterator<T> it;
        Object objInvoke;
        cq1 cq1VarC;
        if (qj0Var instanceof C01391) {
            c01391 = (C01391) qj0Var;
            int i2 = c01391.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c01391.label = i2 - Integer.MIN_VALUE;
            } else {
                c01391 = new C01391(qj0Var);
            }
        } else {
            c01391 = new C01391(qj0Var);
        }
        Object objG = c01391.result;
        tk0 tk0Var = tk0.R;
        int i3 = c01391.label;
        try {
            if (i3 == 0) {
                o56.d(objG);
                Map mapE = q82.e(new qw2(TMDb3.Params.Key.PAGE, "1"), new qw2("orderBy", str4), new qw2("order", "desc"), new qw2("postType", str3), new qw2("postsPerPage", String.valueOf(i)));
                String str5 = getBaseUrl() + "/wp-api/v1";
                xv1.f(str5, "<this>");
                try {
                    bq1 bq1Var = new bq1();
                    bq1Var.f(null, str5);
                    cq1VarC = bq1Var.c();
                } catch (IllegalArgumentException unused) {
                    cq1VarC = null;
                }
                if (cq1VarC == null) {
                    data = null;
                } else {
                    bq1 bq1VarF = cq1VarC.f();
                    bq1VarF.a(c24.u0(str2, '/'));
                    for (Map.Entry entry : mapE.entrySet()) {
                        bq1VarF.b((String) entry.getKey(), (String) entry.getValue());
                    }
                    cq1 cq1VarC2 = bq1VarF.c();
                    zq0 zq0Var = jw0.b;
                    CuevanaEuProvider$getFastApi$body$1 cuevanaEuProvider$getFastApi$body$1 = new CuevanaEuProvider$getFastApi$body$1(cq1VarC2, null);
                    c01391.L$0 = str;
                    c01391.L$1 = str2;
                    c01391.L$2 = df1Var;
                    c01391.label = 1;
                    objG = l46.g(zq0Var, cuevanaEuProvider$getFastApi$body$1, c01391);
                    if (objG == tk0Var) {
                        return tk0Var;
                    }
                }
                fastApiPageData = (FastApiPageData) data;
                if (fastApiPageData != null && (posts = fastApiPageData.getPosts()) != null) {
                    arrayList = new ArrayList();
                    it = posts.iterator();
                    while (it.hasNext()) {
                        objInvoke = df1Var.invoke(it.next());
                        if (objInvoke != null) {
                            arrayList.add(objInvoke);
                        }
                    }
                    if (arrayList.isEmpty()) {
                        arrayList = null;
                    }
                    if (arrayList != null) {
                        return new Category(str, arrayList);
                    }
                }
                return null;
            }
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            df1Var = (df1) c01391.L$2;
            str = (String) c01391.L$0;
            o56.d(objG);
            String str6 = (String) objG;
            if (str6 == null) {
                data = null;
            } else {
                qx1 qx1Var = json;
                qx1Var.getClass();
                data = ((FastApiEnvelope) qx1Var.a(FastApiEnvelope.Companion.serializer(FastApiPageData.Companion.serializer()), str6)).getData();
            }
        } catch (Exception e) {
            Log.e(TAG, sc0.g("getFastApi error for ", str2, ": ", e.getMessage()), e);
        }
        fastApiPageData = (FastApiPageData) data;
        if (fastApiPageData != null) {
            arrayList = new ArrayList();
            it = posts.iterator();
            while (it.hasNext()) {
                objInvoke = df1Var.invoke(it.next());
                if (objInvoke != null) {
                    arrayList.add(objInvoke);
                }
            }
            if (arrayList.isEmpty()) {
                arrayList = null;
            }
            if (arrayList != null) {
                return new Category(str, arrayList);
            }
        }
        return null;
    }

    public static /* synthetic */ Object getFastApiHomeCategory$default(CuevanaEuProvider cuevanaEuProvider, String str, String str2, String str3, int i, String str4, df1 df1Var, qj0 qj0Var, int i2, Object obj) {
        if ((i2 & 16) != 0) {
            str4 = "latest";
        }
        return cuevanaEuProvider.getFastApiHomeCategory(str, str2, str3, i, str4, df1Var, qj0Var);
    }

    private final ut2 getOkHttpClient() {
        dz dzVar = new dz(new File("cacheDir", "okhttpcache"));
        tt2 tt2VarA = ae3.a();
        tt2VarA.k = dzVar;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        tt2VarA.e(30L, timeUnit);
        tt2VarA.b(30L, timeUnit);
        qv1 qv1Var = new qv1() { // from class: com.streamflixreborn.streamflix.providers.CuevanaEuProvider$getOkHttpClient$$inlined$-addInterceptor$1
            @Override // defpackage.qv1
            public final ul3 intercept(pv1 pv1Var) {
                xv1.f(pv1Var, "chain");
                kg3 kg3Var = (kg3) pv1Var;
                ck3 ck3VarB = kg3Var.e.b();
                ck3VarB.d("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/124.0.0.0 Safari/537.36");
                ck3VarB.d("Referer", CuevanaEuProvider.INSTANCE.getBaseUrl());
                return kg3Var.b(ck3VarB.b());
            }
        };
        ArrayList arrayList = tt2VarA.c;
        arrayList.add(qv1Var);
        arrayList.add(new qv1() { // from class: com.streamflixreborn.streamflix.providers.CuevanaEuProvider$getOkHttpClient$$inlined$-addInterceptor$2
            @Override // defpackage.qv1
            public final ul3 intercept(pv1 pv1Var) {
                xv1.f(pv1Var, "chain");
                kg3 kg3Var = (kg3) pv1Var;
                ul3 ul3VarB = kg3Var.b(kg3Var.e);
                if (ul3VarB.d()) {
                    String strD = ul3VarB.W.d("Location");
                    if (strD == null) {
                        strD = null;
                    }
                    if (strD != null && strD.length() != 0) {
                        String host = k24.u(strD, "http", false) ? new URL(strD).getHost() : null;
                        if (host != null && host.length() != 0) {
                            UserPreferences userPreferences = UserPreferences.INSTANCE;
                            if (!host.equals(userPreferences.getCuevanaDomain())) {
                                userPreferences.getCuevanaDomain();
                                userPreferences.setCuevanaDomain(host);
                                CuevanaEuProvider._service = null;
                                CuevanaEuProvider._client = null;
                            }
                        }
                    }
                }
                return ul3VarB;
            }
        });
        return t00.e(DnsResolver.INSTANCE, tt2VarA, tt2VarA);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final CuevanaEuService getService() {
        if (_service == null) {
            r74 r74Var = new r74(21);
            r74Var.w(getBaseUrl() + "/");
            r74Var.p(JsoupConverterFactory.Companion.create());
            r74Var.D(getClient());
            _service = (CuevanaEuService) r74Var.z().b(CuevanaEuService.class);
        }
        CuevanaEuService cuevanaEuService = _service;
        xv1.c(cuevanaEuService);
        return cuevanaEuService;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isMovieHref(String str) {
        return c24.w(str, "/pelicula/", false) || c24.w(str, "/peliculas/", false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isTvShowHref(String str) {
        return c24.w(str, "/serie/", false) || c24.w(str, "/series/", false) || c24.w(str, "/anime/", false) || c24.w(str, "/animes/", false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:21:0x0046  */
    /* JADX WARN: Code duplicated, block: B:24:0x005e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:30:0x006a  */
    /* JADX WARN: Code duplicated, block: B:34:0x0070  */
    /* JADX WARN: Code duplicated, block: B:36:0x007c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x005c -> B:25:0x005f). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:21:0x0046
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final <T> java.lang.Object loadFirstNonEmptyCatalog(java.util.List<java.lang.String> r5, defpackage.df1 r6, defpackage.qj0<? super java.util.List<? extends T>> r7) {
        /*
            r4 = this;
            boolean r0 = r7 instanceof com.streamflixreborn.streamflix.providers.CuevanaEuProvider.C01501
            if (r0 == 0) goto L13
            r0 = r7
            com.streamflixreborn.streamflix.providers.CuevanaEuProvider$loadFirstNonEmptyCatalog$1 r0 = (com.streamflixreborn.streamflix.providers.CuevanaEuProvider.C01501) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.streamflixreborn.streamflix.providers.CuevanaEuProvider$loadFirstNonEmptyCatalog$1 r0 = new com.streamflixreborn.streamflix.providers.CuevanaEuProvider$loadFirstNonEmptyCatalog$1
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.result
            tk0 r1 = defpackage.tk0.R
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L39
            if (r2 != r3) goto L31
            java.lang.Object r5 = r0.L$1
            java.util.Iterator r5 = (java.util.Iterator) r5
            java.lang.Object r6 = r0.L$0
            df1 r6 = (defpackage.df1) r6
            defpackage.o56.d(r7)     // Catch: java.lang.Throwable -> L2f
            goto L5f
        L2f:
            r7 = move-exception
            goto L62
        L31:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L39:
            defpackage.o56.d(r7)
            java.util.Iterator r5 = r5.iterator()
        L40:
            boolean r7 = r5.hasNext()
            if (r7 == 0) goto L7d
            java.lang.Object r7 = r5.next()
            java.lang.String r7 = (java.lang.String) r7
            com.streamflixreborn.streamflix.providers.CuevanaEuProvider r2 = com.streamflixreborn.streamflix.providers.CuevanaEuProvider.INSTANCE
            com.streamflixreborn.streamflix.providers.CuevanaEuProvider$CuevanaEuService r2 = r2.getService()     // Catch: java.lang.Throwable -> L2f
            r0.L$0 = r6     // Catch: java.lang.Throwable -> L2f
            r0.L$1 = r5     // Catch: java.lang.Throwable -> L2f
            r0.label = r3     // Catch: java.lang.Throwable -> L2f
            java.lang.Object r7 = r2.getPage(r7, r0)     // Catch: java.lang.Throwable -> L2f
            if (r7 != r1) goto L5f
            return r1
        L5f:
            bx0 r7 = (defpackage.bx0) r7     // Catch: java.lang.Throwable -> L2f
            goto L66
        L62:
            dm3 r7 = defpackage.o56.a(r7)
        L66:
            boolean r2 = r7 instanceof defpackage.dm3
            if (r2 == 0) goto L6b
            r7 = 0
        L6b:
            bx0 r7 = (defpackage.bx0) r7
            if (r7 != 0) goto L70
            goto L40
        L70:
            java.lang.Object r7 = r6.invoke(r7)
            java.util.List r7 = (java.util.List) r7
            boolean r2 = r7.isEmpty()
            if (r2 != 0) goto L40
            return r7
        L7d:
            j21 r5 = defpackage.j21.R
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.streamflixreborn.streamflix.providers.CuevanaEuProvider.loadFirstNonEmptyCatalog(java.util.List, df1, qj0):java.lang.Object");
    }

    private final String normalizeTrailerUrl(String str) {
        if (str == null || c24.J(str)) {
            return null;
        }
        if (k24.u(str, "http", false)) {
            return str;
        }
        if (k24.u(str, "//", false)) {
            return "https:".concat(str);
        }
        if (str.length() != 11) {
            return str;
        }
        for (int i = 0; i < str.length(); i++) {
            if (str.charAt(i) == '/') {
                return str;
            }
        }
        return "https://www.youtube.com/watch?v=".concat(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<vk4> parseArticles(bx0 bx0Var) {
        f11 f11VarA0 = bx0Var.a0("article.tooltip-content, article");
        ArrayList arrayListU = t00.u(f11VarA0, "select(...)");
        int size = f11VarA0.size();
        int i = 0;
        while (i < size) {
            Object obj = f11VarA0.get(i);
            i++;
            c11 c11Var = (c11) obj;
            c11 c11VarB0 = c11Var.b0("h2 a, a[href]");
            vk4 vk4Var = null;
            if (c11VarB0 != null) {
                String strH = c11VarB0.h("href");
                xv1.c(strH);
                if (c24.J(strH)) {
                    strH = null;
                }
                if (strH != null) {
                    vk4Var = new vk4(c11Var, c11VarB0, strH);
                }
            }
            if (vk4Var != null) {
                arrayListU.add(vk4Var);
            }
        }
        return arrayListU;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0097  */
    /* JADX WARN: Multi-variable type inference failed */
    private final List<Episode> parseEpisodesFromDoc(bx0 bx0Var, Integer num) {
        c11 c11Var;
        f11 f11VarA0;
        boolean z;
        String str;
        Episode episode;
        c11 c11VarB0;
        String strD0;
        Object obj;
        Integer numK;
        String strD1;
        boolean z2 = false;
        if (num != null) {
            f11 f11VarA1 = bx0Var.a0("div.se-c");
            xv1.e(f11VarA1, "select(...)");
            int size = f11VarA1.size();
            int i = 0;
            do {
                if (i >= size) {
                    obj = null;
                    break;
                }
                obj = f11VarA1.get(i);
                i++;
                c11 c11VarB1 = ((c11) obj).b0(".se-q .se-t, .se-q");
                if (c11VarB1 == null || (strD1 = c11VarB1.d0()) == null) {
                    numK = null;
                } else {
                    StringBuilder sb = new StringBuilder();
                    int length = strD1.length();
                    for (int i2 = 0; i2 < length; i2++) {
                        char cCharAt = strD1.charAt(i2);
                        if (Character.isDigit(cCharAt)) {
                            sb.append(cCharAt);
                        }
                    }
                    String string = sb.toString();
                    xv1.e(string, "toString(...)");
                    numK = j24.k(string);
                }
            } while (!xv1.a(numK, num));
            c11Var = (c11) obj;
        } else {
            c11Var = null;
        }
        if (c11Var == null || (f11VarA0 = c11Var.a0("ul.episodios li, .episodios li, article")) == null) {
            f11VarA0 = bx0Var.a0("#season-episodes article, ul.episodios li, .episodios li, article.episodio");
        }
        xv1.c(f11VarA0);
        ArrayList arrayList = new ArrayList();
        int size2 = f11VarA0.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj2 = f11VarA0.get(i3);
            i3++;
            c11 c11Var2 = (c11) obj2;
            c11 c11VarB2 = c11Var2.b0("h2 a, .episodiotitle a, a");
            if (c11VarB2 == null) {
                z = z2 ? 1 : 0;
                episode = null;
            } else {
                String strH = c11VarB2.h("href");
                xv1.c(strH);
                if (strH.length() != 0 && (c24.w(strH, "/episodio/", z2) || c24.w(strH, "-temporada-", z2))) {
                    if (c11Var == null && num != null) {
                        String strD2 = c11Var2.d0();
                        if (!c24.w(strH, "-temporada-" + num + "-", z2)) {
                            if (!c24.w(strH, num + "x", z2)) {
                                xv1.c(strD2);
                                if (!c24.w(strD2, num + "x", z2) && ((c11VarB0 = c11Var2.b0(".numerando")) == null || (strD0 = c11VarB0.d0()) == null || !k24.u(strD0, String.valueOf(num), z2))) {
                                    z = z2 ? 1 : 0;
                                    episode = null;
                                }
                            }
                        }
                    }
                    String strD3 = c11VarB2.d0();
                    c11 c11VarB3 = c11Var2.b0("span.bg-main, .numerando, .ep-num");
                    String strD4 = c11VarB3 != null ? c11VarB3.d0() : null;
                    if (strD4 == null) {
                        strD4 = "";
                    }
                    StringBuilder sb2 = new StringBuilder();
                    int length2 = strD4.length();
                    int i4 = z2 ? 1 : 0;
                    while (i4 < length2) {
                        boolean z3 = z2;
                        char cCharAt2 = strD4.charAt(i4);
                        if (Character.isDigit(cCharAt2)) {
                            sb2.append(cCharAt2);
                        }
                        i4++;
                        z2 = z3 ? 1 : 0;
                    }
                    z = z2;
                    String string2 = sb2.toString();
                    xv1.e(string2, "toString(...)");
                    Integer numK2 = j24.k(string2);
                    int iIntValue = numK2 != null ? numK2.intValue() : z ? 1 : 0;
                    String strF0 = c24.f0(strH, INSTANCE.getBaseUrl(), strH);
                    char[] cArr = new char[1];
                    cArr[z ? 1 : 0] = '/';
                    String strQ0 = c24.q0(strF0, cArr);
                    c11 c11VarB4 = c11Var2.b0("img.poster, .episodioimage img, img");
                    if (c11VarB4 != null) {
                        String strH2 = c11VarB4.h("data-src");
                        if (strH2.length() == 0) {
                            strH2 = c11VarB4.h("src");
                        }
                        str = strH2;
                    } else {
                        str = null;
                    }
                    episode = new Episode(strQ0, iIntValue, strD3, null, str, null, null, null, 232, null);
                } else {
                    z = z2 ? 1 : 0;
                    episode = null;
                }
            }
            if (episode != null) {
                arrayList.add(episode);
            }
            z2 = z;
        }
        Object[] objArr = z2 ? 1 : 0;
        HashSet hashSet = new HashSet();
        ArrayList arrayList2 = new ArrayList();
        int size3 = arrayList.size();
        int i5 = objArr == true ? 1 : 0;
        while (i5 < size3) {
            Object obj3 = arrayList.get(i5);
            i5++;
            if (hashSet.add(((Episode) obj3).getId())) {
                arrayList2.add(obj3);
            }
        }
        return arrayList2;
    }

    private final Double parseRating(FastApiSinglePost fastApiSinglePost) {
        Double dG;
        String community_rating = fastApiSinglePost.getCommunity_rating();
        if (community_rating != null && (dG = i24.g(community_rating)) != null) {
            return dG;
        }
        String rating = fastApiSinglePost.getRating();
        if (rating != null) {
            return i24.g(rating);
        }
        return null;
    }

    private final Integer parseRuntimeMinutes(String str) {
        Pattern patternCompile = Pattern.compile("\\d+");
        xv1.e(patternCompile, "compile(...)");
        if (str == null) {
            str = "";
        }
        b92 b92VarD = t00.d(patternCompile, str, "matcher(...)", 0, str);
        if (b92VarD != null) {
            return j24.k(b92VarD.c());
        }
        return null;
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public String getBaseUrl() {
        return t00.z("https://", UserPreferences.INSTANCE.getCuevanaDomain());
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0293 A[Catch: Exception -> 0x0298, TryCatch #22 {Exception -> 0x0298, blocks: (B:110:0x02cc, B:112:0x02d0, B:114:0x02d6, B:116:0x02dc, B:96:0x0287, B:98:0x028b, B:100:0x0293, B:103:0x029b, B:105:0x02a5, B:106:0x02af, B:95:0x0269), top: B:381:0x0269 }] */
    /* JADX WARN: Code duplicated, block: B:105:0x02a5 A[Catch: Exception -> 0x0298, TryCatch #22 {Exception -> 0x0298, blocks: (B:110:0x02cc, B:112:0x02d0, B:114:0x02d6, B:116:0x02dc, B:96:0x0287, B:98:0x028b, B:100:0x0293, B:103:0x029b, B:105:0x02a5, B:106:0x02af, B:95:0x0269), top: B:381:0x0269 }] */
    /* JADX WARN: Code duplicated, block: B:108:0x02c8  */
    /* JADX WARN: Code duplicated, block: B:109:0x02ca  */
    /* JADX WARN: Code duplicated, block: B:112:0x02d0 A[Catch: Exception -> 0x0298, TryCatch #22 {Exception -> 0x0298, blocks: (B:110:0x02cc, B:112:0x02d0, B:114:0x02d6, B:116:0x02dc, B:96:0x0287, B:98:0x028b, B:100:0x0293, B:103:0x029b, B:105:0x02a5, B:106:0x02af, B:95:0x0269), top: B:381:0x0269 }] */
    /* JADX WARN: Code duplicated, block: B:126:0x031b  */
    /* JADX WARN: Code duplicated, block: B:127:0x031e  */
    /* JADX WARN: Code duplicated, block: B:136:0x037c  */
    /* JADX WARN: Code duplicated, block: B:138:0x0382 A[Catch: Exception -> 0x03b8, TRY_ENTER, TryCatch #2 {Exception -> 0x03b8, blocks: (B:131:0x0355, B:132:0x036b, B:138:0x0382, B:139:0x039c, B:141:0x03a2, B:144:0x03bd), top: B:342:0x0355 }] */
    /* JADX WARN: Code duplicated, block: B:141:0x03a2 A[Catch: Exception -> 0x03b8, LOOP:4: B:139:0x039c->B:141:0x03a2, LOOP_END, TryCatch #2 {Exception -> 0x03b8, blocks: (B:131:0x0355, B:132:0x036b, B:138:0x0382, B:139:0x039c, B:141:0x03a2, B:144:0x03bd), top: B:342:0x0355 }] */
    /* JADX WARN: Code duplicated, block: B:147:0x03e2  */
    /* JADX WARN: Code duplicated, block: B:150:0x03eb  */
    /* JADX WARN: Code duplicated, block: B:151:0x03ef A[Catch: Exception -> 0x0412, TRY_LEAVE, TryCatch #24 {Exception -> 0x0412, blocks: (B:148:0x03e7, B:151:0x03ef), top: B:383:0x03e7 }] */
    /* JADX WARN: Code duplicated, block: B:163:0x043d A[Catch: Exception -> 0x048b, TryCatch #20 {Exception -> 0x048b, blocks: (B:161:0x0439, B:163:0x043d, B:165:0x0447, B:166:0x0463, B:168:0x0469, B:169:0x0473, B:171:0x0479, B:177:0x0493, B:179:0x04ae, B:181:0x04b4, B:182:0x04b8, B:184:0x04c0, B:185:0x04c4, B:187:0x04cc, B:189:0x04d2, B:192:0x04dd, B:200:0x0522, B:194:0x04ef, B:196:0x0505, B:199:0x0513), top: B:377:0x0439 }] */
    /* JADX WARN: Code duplicated, block: B:179:0x04ae A[Catch: Exception -> 0x048b, TryCatch #20 {Exception -> 0x048b, blocks: (B:161:0x0439, B:163:0x043d, B:165:0x0447, B:166:0x0463, B:168:0x0469, B:169:0x0473, B:171:0x0479, B:177:0x0493, B:179:0x04ae, B:181:0x04b4, B:182:0x04b8, B:184:0x04c0, B:185:0x04c4, B:187:0x04cc, B:189:0x04d2, B:192:0x04dd, B:200:0x0522, B:194:0x04ef, B:196:0x0505, B:199:0x0513), top: B:377:0x0439 }] */
    /* JADX WARN: Code duplicated, block: B:181:0x04b4 A[Catch: Exception -> 0x048b, TryCatch #20 {Exception -> 0x048b, blocks: (B:161:0x0439, B:163:0x043d, B:165:0x0447, B:166:0x0463, B:168:0x0469, B:169:0x0473, B:171:0x0479, B:177:0x0493, B:179:0x04ae, B:181:0x04b4, B:182:0x04b8, B:184:0x04c0, B:185:0x04c4, B:187:0x04cc, B:189:0x04d2, B:192:0x04dd, B:200:0x0522, B:194:0x04ef, B:196:0x0505, B:199:0x0513), top: B:377:0x0439 }] */
    /* JADX WARN: Code duplicated, block: B:184:0x04c0 A[Catch: Exception -> 0x048b, TryCatch #20 {Exception -> 0x048b, blocks: (B:161:0x0439, B:163:0x043d, B:165:0x0447, B:166:0x0463, B:168:0x0469, B:169:0x0473, B:171:0x0479, B:177:0x0493, B:179:0x04ae, B:181:0x04b4, B:182:0x04b8, B:184:0x04c0, B:185:0x04c4, B:187:0x04cc, B:189:0x04d2, B:192:0x04dd, B:200:0x0522, B:194:0x04ef, B:196:0x0505, B:199:0x0513), top: B:377:0x0439 }] */
    /* JADX WARN: Code duplicated, block: B:187:0x04cc A[Catch: Exception -> 0x048b, TryCatch #20 {Exception -> 0x048b, blocks: (B:161:0x0439, B:163:0x043d, B:165:0x0447, B:166:0x0463, B:168:0x0469, B:169:0x0473, B:171:0x0479, B:177:0x0493, B:179:0x04ae, B:181:0x04b4, B:182:0x04b8, B:184:0x04c0, B:185:0x04c4, B:187:0x04cc, B:189:0x04d2, B:192:0x04dd, B:200:0x0522, B:194:0x04ef, B:196:0x0505, B:199:0x0513), top: B:377:0x0439 }] */
    /* JADX WARN: Code duplicated, block: B:189:0x04d2 A[Catch: Exception -> 0x048b, TryCatch #20 {Exception -> 0x048b, blocks: (B:161:0x0439, B:163:0x043d, B:165:0x0447, B:166:0x0463, B:168:0x0469, B:169:0x0473, B:171:0x0479, B:177:0x0493, B:179:0x04ae, B:181:0x04b4, B:182:0x04b8, B:184:0x04c0, B:185:0x04c4, B:187:0x04cc, B:189:0x04d2, B:192:0x04dd, B:200:0x0522, B:194:0x04ef, B:196:0x0505, B:199:0x0513), top: B:377:0x0439 }] */
    /* JADX WARN: Code duplicated, block: B:190:0x04d8 A[PHI: r13
  0x04d8: PHI (r13v50 java.lang.String) = (r13v49 java.lang.String), (r13v51 java.lang.String) binds: [B:186:0x04ca, B:189:0x04d2] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:191:0x04db  */
    /* JADX WARN: Code duplicated, block: B:194:0x04ef A[Catch: Exception -> 0x048b, TryCatch #20 {Exception -> 0x048b, blocks: (B:161:0x0439, B:163:0x043d, B:165:0x0447, B:166:0x0463, B:168:0x0469, B:169:0x0473, B:171:0x0479, B:177:0x0493, B:179:0x04ae, B:181:0x04b4, B:182:0x04b8, B:184:0x04c0, B:185:0x04c4, B:187:0x04cc, B:189:0x04d2, B:192:0x04dd, B:200:0x0522, B:194:0x04ef, B:196:0x0505, B:199:0x0513), top: B:377:0x0439 }] */
    /* JADX WARN: Code duplicated, block: B:196:0x0505 A[Catch: Exception -> 0x048b, TryCatch #20 {Exception -> 0x048b, blocks: (B:161:0x0439, B:163:0x043d, B:165:0x0447, B:166:0x0463, B:168:0x0469, B:169:0x0473, B:171:0x0479, B:177:0x0493, B:179:0x04ae, B:181:0x04b4, B:182:0x04b8, B:184:0x04c0, B:185:0x04c4, B:187:0x04cc, B:189:0x04d2, B:192:0x04dd, B:200:0x0522, B:194:0x04ef, B:196:0x0505, B:199:0x0513), top: B:377:0x0439 }] */
    /* JADX WARN: Code duplicated, block: B:198:0x0510  */
    /* JADX WARN: Code duplicated, block: B:213:0x0544  */
    /* JADX WARN: Code duplicated, block: B:226:0x05aa  */
    /* JADX WARN: Code duplicated, block: B:227:0x05ac  */
    /* JADX WARN: Code duplicated, block: B:231:0x05bb A[Catch: Exception -> 0x05c4, TRY_ENTER, TryCatch #27 {Exception -> 0x05c4, blocks: (B:228:0x05af, B:231:0x05bb, B:240:0x05d6, B:243:0x05de, B:249:0x05f2, B:251:0x0611, B:255:0x061c, B:245:0x05e4, B:247:0x05ec, B:236:0x05c8, B:238:0x05ce, B:224:0x059b), top: B:389:0x059b }] */
    /* JADX WARN: Code duplicated, block: B:236:0x05c8 A[Catch: Exception -> 0x05c4, TryCatch #27 {Exception -> 0x05c4, blocks: (B:228:0x05af, B:231:0x05bb, B:240:0x05d6, B:243:0x05de, B:249:0x05f2, B:251:0x0611, B:255:0x061c, B:245:0x05e4, B:247:0x05ec, B:236:0x05c8, B:238:0x05ce, B:224:0x059b), top: B:389:0x059b }] */
    /* JADX WARN: Code duplicated, block: B:238:0x05ce A[Catch: Exception -> 0x05c4, TryCatch #27 {Exception -> 0x05c4, blocks: (B:228:0x05af, B:231:0x05bb, B:240:0x05d6, B:243:0x05de, B:249:0x05f2, B:251:0x0611, B:255:0x061c, B:245:0x05e4, B:247:0x05ec, B:236:0x05c8, B:238:0x05ce, B:224:0x059b), top: B:389:0x059b }] */
    /* JADX WARN: Code duplicated, block: B:239:0x05d5  */
    /* JADX WARN: Code duplicated, block: B:243:0x05de A[Catch: Exception -> 0x05c4, TRY_ENTER, TryCatch #27 {Exception -> 0x05c4, blocks: (B:228:0x05af, B:231:0x05bb, B:240:0x05d6, B:243:0x05de, B:249:0x05f2, B:251:0x0611, B:255:0x061c, B:245:0x05e4, B:247:0x05ec, B:236:0x05c8, B:238:0x05ce, B:224:0x059b), top: B:389:0x059b }] */
    /* JADX WARN: Code duplicated, block: B:245:0x05e4 A[Catch: Exception -> 0x05c4, TryCatch #27 {Exception -> 0x05c4, blocks: (B:228:0x05af, B:231:0x05bb, B:240:0x05d6, B:243:0x05de, B:249:0x05f2, B:251:0x0611, B:255:0x061c, B:245:0x05e4, B:247:0x05ec, B:236:0x05c8, B:238:0x05ce, B:224:0x059b), top: B:389:0x059b }] */
    /* JADX WARN: Code duplicated, block: B:247:0x05ec A[Catch: Exception -> 0x05c4, TryCatch #27 {Exception -> 0x05c4, blocks: (B:228:0x05af, B:231:0x05bb, B:240:0x05d6, B:243:0x05de, B:249:0x05f2, B:251:0x0611, B:255:0x061c, B:245:0x05e4, B:247:0x05ec, B:236:0x05c8, B:238:0x05ce, B:224:0x059b), top: B:389:0x059b }] */
    /* JADX WARN: Code duplicated, block: B:248:0x05f1  */
    /* JADX WARN: Code duplicated, block: B:251:0x0611 A[Catch: Exception -> 0x05c4, TryCatch #27 {Exception -> 0x05c4, blocks: (B:228:0x05af, B:231:0x05bb, B:240:0x05d6, B:243:0x05de, B:249:0x05f2, B:251:0x0611, B:255:0x061c, B:245:0x05e4, B:247:0x05ec, B:236:0x05c8, B:238:0x05ce, B:224:0x059b), top: B:389:0x059b }] */
    /* JADX WARN: Code duplicated, block: B:253:0x0617  */
    /* JADX WARN: Code duplicated, block: B:276:0x06bb  */
    /* JADX WARN: Code duplicated, block: B:277:0x06bd  */
    /* JADX WARN: Code duplicated, block: B:280:0x06c2 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:281:0x06c3 A[Catch: Exception -> 0x0717, TryCatch #23 {Exception -> 0x0717, blocks: (B:278:0x06be, B:281:0x06c3, B:282:0x06e7, B:284:0x06ed, B:286:0x06f5, B:288:0x06fb, B:289:0x06ff, B:291:0x0705, B:297:0x071b, B:299:0x071f, B:301:0x0749, B:307:0x075a, B:310:0x0765, B:312:0x076e, B:314:0x0774, B:317:0x077b, B:324:0x07a4, B:320:0x0795, B:322:0x079b, B:305:0x0753, B:274:0x066d, B:326:0x07b9), top: B:370:0x003a }] */
    /* JADX WARN: Code duplicated, block: B:284:0x06ed A[Catch: Exception -> 0x0717, TryCatch #23 {Exception -> 0x0717, blocks: (B:278:0x06be, B:281:0x06c3, B:282:0x06e7, B:284:0x06ed, B:286:0x06f5, B:288:0x06fb, B:289:0x06ff, B:291:0x0705, B:297:0x071b, B:299:0x071f, B:301:0x0749, B:307:0x075a, B:310:0x0765, B:312:0x076e, B:314:0x0774, B:317:0x077b, B:324:0x07a4, B:320:0x0795, B:322:0x079b, B:305:0x0753, B:274:0x066d, B:326:0x07b9), top: B:370:0x003a }] */
    /* JADX WARN: Code duplicated, block: B:286:0x06f5 A[Catch: Exception -> 0x0717, TryCatch #23 {Exception -> 0x0717, blocks: (B:278:0x06be, B:281:0x06c3, B:282:0x06e7, B:284:0x06ed, B:286:0x06f5, B:288:0x06fb, B:289:0x06ff, B:291:0x0705, B:297:0x071b, B:299:0x071f, B:301:0x0749, B:307:0x075a, B:310:0x0765, B:312:0x076e, B:314:0x0774, B:317:0x077b, B:324:0x07a4, B:320:0x0795, B:322:0x079b, B:305:0x0753, B:274:0x066d, B:326:0x07b9), top: B:370:0x003a }] */
    /* JADX WARN: Code duplicated, block: B:298:0x071e  */
    /* JADX WARN: Code duplicated, block: B:301:0x0749 A[Catch: Exception -> 0x0717, TryCatch #23 {Exception -> 0x0717, blocks: (B:278:0x06be, B:281:0x06c3, B:282:0x06e7, B:284:0x06ed, B:286:0x06f5, B:288:0x06fb, B:289:0x06ff, B:291:0x0705, B:297:0x071b, B:299:0x071f, B:301:0x0749, B:307:0x075a, B:310:0x0765, B:312:0x076e, B:314:0x0774, B:317:0x077b, B:324:0x07a4, B:320:0x0795, B:322:0x079b, B:305:0x0753, B:274:0x066d, B:326:0x07b9), top: B:370:0x003a }] */
    /* JADX WARN: Code duplicated, block: B:305:0x0753 A[Catch: Exception -> 0x0717, TryCatch #23 {Exception -> 0x0717, blocks: (B:278:0x06be, B:281:0x06c3, B:282:0x06e7, B:284:0x06ed, B:286:0x06f5, B:288:0x06fb, B:289:0x06ff, B:291:0x0705, B:297:0x071b, B:299:0x071f, B:301:0x0749, B:307:0x075a, B:310:0x0765, B:312:0x076e, B:314:0x0774, B:317:0x077b, B:324:0x07a4, B:320:0x0795, B:322:0x079b, B:305:0x0753, B:274:0x066d, B:326:0x07b9), top: B:370:0x003a }] */
    /* JADX WARN: Code duplicated, block: B:307:0x075a A[Catch: Exception -> 0x0717, TryCatch #23 {Exception -> 0x0717, blocks: (B:278:0x06be, B:281:0x06c3, B:282:0x06e7, B:284:0x06ed, B:286:0x06f5, B:288:0x06fb, B:289:0x06ff, B:291:0x0705, B:297:0x071b, B:299:0x071f, B:301:0x0749, B:307:0x075a, B:310:0x0765, B:312:0x076e, B:314:0x0774, B:317:0x077b, B:324:0x07a4, B:320:0x0795, B:322:0x079b, B:305:0x0753, B:274:0x066d, B:326:0x07b9), top: B:370:0x003a }] */
    /* JADX WARN: Code duplicated, block: B:308:0x0761  */
    /* JADX WARN: Code duplicated, block: B:310:0x0765 A[Catch: Exception -> 0x0717, TryCatch #23 {Exception -> 0x0717, blocks: (B:278:0x06be, B:281:0x06c3, B:282:0x06e7, B:284:0x06ed, B:286:0x06f5, B:288:0x06fb, B:289:0x06ff, B:291:0x0705, B:297:0x071b, B:299:0x071f, B:301:0x0749, B:307:0x075a, B:310:0x0765, B:312:0x076e, B:314:0x0774, B:317:0x077b, B:324:0x07a4, B:320:0x0795, B:322:0x079b, B:305:0x0753, B:274:0x066d, B:326:0x07b9), top: B:370:0x003a }] */
    /* JADX WARN: Code duplicated, block: B:311:0x076c  */
    /* JADX WARN: Code duplicated, block: B:314:0x0774 A[Catch: Exception -> 0x0717, TryCatch #23 {Exception -> 0x0717, blocks: (B:278:0x06be, B:281:0x06c3, B:282:0x06e7, B:284:0x06ed, B:286:0x06f5, B:288:0x06fb, B:289:0x06ff, B:291:0x0705, B:297:0x071b, B:299:0x071f, B:301:0x0749, B:307:0x075a, B:310:0x0765, B:312:0x076e, B:314:0x0774, B:317:0x077b, B:324:0x07a4, B:320:0x0795, B:322:0x079b, B:305:0x0753, B:274:0x066d, B:326:0x07b9), top: B:370:0x003a }] */
    /* JADX WARN: Code duplicated, block: B:319:0x0793 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:320:0x0795 A[Catch: Exception -> 0x0717, TryCatch #23 {Exception -> 0x0717, blocks: (B:278:0x06be, B:281:0x06c3, B:282:0x06e7, B:284:0x06ed, B:286:0x06f5, B:288:0x06fb, B:289:0x06ff, B:291:0x0705, B:297:0x071b, B:299:0x071f, B:301:0x0749, B:307:0x075a, B:310:0x0765, B:312:0x076e, B:314:0x0774, B:317:0x077b, B:324:0x07a4, B:320:0x0795, B:322:0x079b, B:305:0x0753, B:274:0x066d, B:326:0x07b9), top: B:370:0x003a }] */
    /* JADX WARN: Code duplicated, block: B:329:0x07ea A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:403:0x0522 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:88:0x0245  */
    /* JADX WARN: Code duplicated, block: B:89:0x0246 A[Catch: Exception -> 0x0264, TRY_LEAVE, TryCatch #14 {Exception -> 0x0264, blocks: (B:86:0x0241, B:89:0x0246), top: B:366:0x0241 }] */
    /* JADX WARN: Code duplicated, block: B:8:0x0020  */
    /* JADX WARN: Code duplicated, block: B:98:0x028b A[Catch: Exception -> 0x0298, TryCatch #22 {Exception -> 0x0298, blocks: (B:110:0x02cc, B:112:0x02d0, B:114:0x02d6, B:116:0x02dc, B:96:0x0287, B:98:0x028b, B:100:0x0293, B:103:0x029b, B:105:0x02a5, B:106:0x02af, B:95:0x0269), top: B:381:0x0269 }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v70 */
    /* JADX WARN: Type inference failed for: r13v71, types: [com.streamflixreborn.streamflix.utils.TMDb3$Episode] */
    /* JADX WARN: Type inference failed for: r13v75 */
    /* JADX WARN: Type inference failed for: r13v76 */
    /* JADX WARN: Type inference failed for: r13v79 */
    /* JADX WARN: Type inference failed for: r13v80 */
    /* JADX WARN: Type inference failed for: r15v12, types: [java.lang.Object, qj0] */
    /* JADX WARN: Type inference failed for: r15v17 */
    /* JADX WARN: Type inference failed for: r15v18 */
    /* JADX WARN: Type inference failed for: r15v19 */
    /* JADX WARN: Type inference failed for: r15v23 */
    /* JADX WARN: Type inference failed for: r15v24 */
    /* JADX WARN: Type inference failed for: r20v3 */
    /* JADX WARN: Type inference failed for: r20v4, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r20v5 */
    /* JADX WARN: Type inference failed for: r21v33 */
    /* JADX WARN: Type inference failed for: r21v34, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r21v35 */
    /* JADX WARN: Type inference failed for: r22v27 */
    /* JADX WARN: Type inference failed for: r22v28, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r22v29 */
    /* JADX WARN: Type inference failed for: r2v56 */
    /* JADX WARN: Type inference failed for: r2v61, types: [com.streamflixreborn.streamflix.utils.TMDb3$Season$Detail] */
    /* JADX WARN: Type inference failed for: r2v64 */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [com.streamflixreborn.streamflix.providers.CuevanaEuProvider] */
    /* JADX WARN: Type inference failed for: r5v34 */
    /* JADX WARN: Type inference failed for: r5v36, types: [com.streamflixreborn.streamflix.providers.CuevanaEuProvider, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v37 */
    /* JADX WARN: Type inference failed for: r5v46 */
    /* JADX WARN: Type inference failed for: r5v47, types: [com.streamflixreborn.streamflix.providers.CuevanaEuProvider, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v52 */
    /* JADX WARN: Type inference failed for: r5v53 */
    /* JADX WARN: Type inference failed for: r5v57, types: [com.streamflixreborn.streamflix.providers.CuevanaEuProvider, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v59 */
    /* JADX WARN: Type inference failed for: r5v65 */
    /* JADX WARN: Type inference failed for: r5v66 */
    /* JADX WARN: Type inference failed for: r5v67 */
    /* JADX WARN: Type inference failed for: r5v68 */
    /* JADX WARN: Type inference failed for: r5v69 */
    /* JADX WARN: Type inference failed for: r8v50 */
    /* JADX WARN: Type inference failed for: r8v52 */
    /* JADX WARN: Type inference failed for: r8v54 */
    /* JADX WARN: Type inference failed for: r8v56 */
    /* JADX WARN: Type inference failed for: r8v57 */
    /* JADX WARN: Type inference failed for: r8v70 */
    /* JADX WARN: Type inference failed for: r8v71 */
    /* JADX WARN: Type inference failed for: r8v72 */
    /* JADX WARN: Type inference failed for: r8v73 */
    /* JADX WARN: Type inference failed for: r8v74 */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r13v52 java.lang.Object, still in use, count: 2, list:
          (r13v52 java.lang.Object) from 0x0493: PHI (r13 I:??) = (r13v46 java.lang.Object), (r13v52 java.lang.Object) binds: [B:176:0x0492, B:173:0x048a] A[DONT_GENERATE, DONT_INLINE]
          (r13v52 java.lang.Object) from 0x047e: CHECK_CAST (com.streamflixreborn.streamflix.models.Episode) (r13v52 java.lang.Object)
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
        	at jadx.core.dex.visitors.regions.TernaryMod.makeTernaryInsn(TernaryMod.java:132)
        	at jadx.core.dex.visitors.regions.TernaryMod.processRegion(TernaryMod.java:67)
        	at jadx.core.dex.visitors.regions.TernaryMod.enterRegion(TernaryMod.java:50)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:96)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.TernaryMod.process(TernaryMod.java:36)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.process(IfRegionVisitor.java:44)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.visit(IfRegionVisitor.java:30)
        */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public java.lang.Object getEpisodesBySeason(java.lang.String r37, defpackage.qj0<? super java.util.List<com.streamflixreborn.streamflix.models.Episode>> r38) {
        /*
            Method dump skipped, instruction units count: 2100
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.streamflixreborn.streamflix.providers.CuevanaEuProvider.getEpisodesBySeason(java.lang.String, qj0):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:119:0x02d2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:121:0x0243 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:46:0x014a  */
    /* JADX WARN: Code duplicated, block: B:47:0x014c A[Catch: Exception -> 0x016a, TRY_LEAVE, TryCatch #5 {Exception -> 0x016a, blocks: (B:44:0x0146, B:47:0x014c), top: B:114:0x0146 }] */
    /* JADX WARN: Code duplicated, block: B:59:0x0187  */
    /* JADX WARN: Code duplicated, block: B:75:0x01e4 A[Catch: Exception -> 0x0307, TRY_ENTER, TryCatch #6 {Exception -> 0x0307, blocks: (B:13:0x0038, B:80:0x0234, B:81:0x0243, B:83:0x0249, B:85:0x0267, B:92:0x02d2, B:87:0x0298, B:89:0x029e, B:93:0x02d7, B:95:0x02dd, B:97:0x0301, B:75:0x01e4, B:77:0x021f, B:76:0x01fe), top: B:116:0x002a }] */
    /* JADX WARN: Code duplicated, block: B:76:0x01fe A[Catch: Exception -> 0x0307, TryCatch #6 {Exception -> 0x0307, blocks: (B:13:0x0038, B:80:0x0234, B:81:0x0243, B:83:0x0249, B:85:0x0267, B:92:0x02d2, B:87:0x0298, B:89:0x029e, B:93:0x02d7, B:95:0x02dd, B:97:0x0301, B:75:0x01e4, B:77:0x021f, B:76:0x01fe), top: B:116:0x002a }] */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x0231, code lost:
    
        if (r0 == r5) goto L79;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:75:0x01e4, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:76:0x01fe, please report this as an issue */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object getGenre(java.lang.String r42, int r43, defpackage.qj0<? super com.streamflixreborn.streamflix.models.Genre> r44) {
        /*
            Method dump skipped, instruction units count: 825
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.streamflixreborn.streamflix.providers.CuevanaEuProvider.getGenre(java.lang.String, int, qj0):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getHome(qj0<? super List<Category>> qj0Var) {
        C01411 c01411;
        if (qj0Var instanceof C01411) {
            c01411 = (C01411) qj0Var;
            int i = c01411.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c01411.label = i - Integer.MIN_VALUE;
            } else {
                c01411 = new C01411(qj0Var);
            }
        } else {
            c01411 = new C01411(qj0Var);
        }
        Object objB = c01411.result;
        tk0 tk0Var = tk0.R;
        int i2 = c01411.label;
        try {
            if (i2 == 0) {
                o56.d(objB);
                C01422 c01422 = new C01422(null);
                c01411.label = 1;
                objB = e86.b(c01422, c01411);
                if (objB == tk0Var) {
                    return tk0Var;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                o56.d(objB);
            }
            return (List) objB;
        } catch (Exception unused) {
            return j21.R;
        }
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public String getLanguage() {
        return language;
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public String getLogo() {
        return t00.p(getBaseUrl(), "/wp-content/uploads/2026/03/cropped-unnamed-removebg-preview-32x32.png");
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0234  */
    /* JADX WARN: Code duplicated, block: B:103:0x0244  */
    /* JADX WARN: Code duplicated, block: B:106:0x0250  */
    /* JADX WARN: Code duplicated, block: B:107:0x0253  */
    /* JADX WARN: Code duplicated, block: B:110:0x025b  */
    /* JADX WARN: Code duplicated, block: B:111:0x025e  */
    /* JADX WARN: Code duplicated, block: B:114:0x027c  */
    /* JADX WARN: Code duplicated, block: B:117:0x02af  */
    /* JADX WARN: Code duplicated, block: B:122:0x02de  */
    /* JADX WARN: Code duplicated, block: B:125:0x02fb  */
    /* JADX WARN: Code duplicated, block: B:128:0x0307  */
    /* JADX WARN: Code duplicated, block: B:129:0x030c  */
    /* JADX WARN: Code duplicated, block: B:131:0x030f  */
    /* JADX WARN: Code duplicated, block: B:134:0x031a  */
    /* JADX WARN: Code duplicated, block: B:136:0x0320  */
    /* JADX WARN: Code duplicated, block: B:138:0x0328  */
    /* JADX WARN: Code duplicated, block: B:139:0x032d  */
    /* JADX WARN: Code duplicated, block: B:141:0x0330  */
    /* JADX WARN: Code duplicated, block: B:163:0x03c8  */
    /* JADX WARN: Code duplicated, block: B:166:0x03da A[Catch: Exception -> 0x03a7, TryCatch #7 {Exception -> 0x03a7, blocks: (B:148:0x0366, B:150:0x037e, B:152:0x0384, B:153:0x0391, B:155:0x0397, B:160:0x03ac, B:162:0x03b0, B:164:0x03ca, B:166:0x03da, B:168:0x03e5, B:170:0x03eb, B:172:0x03f6, B:174:0x03fc, B:176:0x0405, B:177:0x0416, B:179:0x041c, B:180:0x043f, B:183:0x0447, B:185:0x044d, B:186:0x045a, B:188:0x0460, B:190:0x047a, B:192:0x0485, B:195:0x04a1, B:197:0x04a7, B:199:0x04ad, B:200:0x04b6, B:202:0x04bc, B:204:0x04c6, B:206:0x04e2, B:208:0x04ed, B:219:0x0569, B:210:0x0514, B:212:0x0518, B:214:0x0534, B:216:0x053f, B:220:0x056e), top: B:300:0x0366 }] */
    /* JADX WARN: Code duplicated, block: B:167:0x03e3  */
    /* JADX WARN: Code duplicated, block: B:170:0x03eb A[Catch: Exception -> 0x03a7, TryCatch #7 {Exception -> 0x03a7, blocks: (B:148:0x0366, B:150:0x037e, B:152:0x0384, B:153:0x0391, B:155:0x0397, B:160:0x03ac, B:162:0x03b0, B:164:0x03ca, B:166:0x03da, B:168:0x03e5, B:170:0x03eb, B:172:0x03f6, B:174:0x03fc, B:176:0x0405, B:177:0x0416, B:179:0x041c, B:180:0x043f, B:183:0x0447, B:185:0x044d, B:186:0x045a, B:188:0x0460, B:190:0x047a, B:192:0x0485, B:195:0x04a1, B:197:0x04a7, B:199:0x04ad, B:200:0x04b6, B:202:0x04bc, B:204:0x04c6, B:206:0x04e2, B:208:0x04ed, B:219:0x0569, B:210:0x0514, B:212:0x0518, B:214:0x0534, B:216:0x053f, B:220:0x056e), top: B:300:0x0366 }] */
    /* JADX WARN: Code duplicated, block: B:171:0x03f4  */
    /* JADX WARN: Code duplicated, block: B:174:0x03fc A[Catch: Exception -> 0x03a7, TryCatch #7 {Exception -> 0x03a7, blocks: (B:148:0x0366, B:150:0x037e, B:152:0x0384, B:153:0x0391, B:155:0x0397, B:160:0x03ac, B:162:0x03b0, B:164:0x03ca, B:166:0x03da, B:168:0x03e5, B:170:0x03eb, B:172:0x03f6, B:174:0x03fc, B:176:0x0405, B:177:0x0416, B:179:0x041c, B:180:0x043f, B:183:0x0447, B:185:0x044d, B:186:0x045a, B:188:0x0460, B:190:0x047a, B:192:0x0485, B:195:0x04a1, B:197:0x04a7, B:199:0x04ad, B:200:0x04b6, B:202:0x04bc, B:204:0x04c6, B:206:0x04e2, B:208:0x04ed, B:219:0x0569, B:210:0x0514, B:212:0x0518, B:214:0x0534, B:216:0x053f, B:220:0x056e), top: B:300:0x0366 }] */
    /* JADX WARN: Code duplicated, block: B:175:0x0403  */
    /* JADX WARN: Code duplicated, block: B:179:0x041c A[Catch: Exception -> 0x03a7, LOOP:1: B:177:0x0416->B:179:0x041c, LOOP_END, TryCatch #7 {Exception -> 0x03a7, blocks: (B:148:0x0366, B:150:0x037e, B:152:0x0384, B:153:0x0391, B:155:0x0397, B:160:0x03ac, B:162:0x03b0, B:164:0x03ca, B:166:0x03da, B:168:0x03e5, B:170:0x03eb, B:172:0x03f6, B:174:0x03fc, B:176:0x0405, B:177:0x0416, B:179:0x041c, B:180:0x043f, B:183:0x0447, B:185:0x044d, B:186:0x045a, B:188:0x0460, B:190:0x047a, B:192:0x0485, B:195:0x04a1, B:197:0x04a7, B:199:0x04ad, B:200:0x04b6, B:202:0x04bc, B:204:0x04c6, B:206:0x04e2, B:208:0x04ed, B:219:0x0569, B:210:0x0514, B:212:0x0518, B:214:0x0534, B:216:0x053f, B:220:0x056e), top: B:300:0x0366 }] */
    /* JADX WARN: Code duplicated, block: B:194:0x049f  */
    /* JADX WARN: Code duplicated, block: B:202:0x04bc A[Catch: Exception -> 0x03a7, TryCatch #7 {Exception -> 0x03a7, blocks: (B:148:0x0366, B:150:0x037e, B:152:0x0384, B:153:0x0391, B:155:0x0397, B:160:0x03ac, B:162:0x03b0, B:164:0x03ca, B:166:0x03da, B:168:0x03e5, B:170:0x03eb, B:172:0x03f6, B:174:0x03fc, B:176:0x0405, B:177:0x0416, B:179:0x041c, B:180:0x043f, B:183:0x0447, B:185:0x044d, B:186:0x045a, B:188:0x0460, B:190:0x047a, B:192:0x0485, B:195:0x04a1, B:197:0x04a7, B:199:0x04ad, B:200:0x04b6, B:202:0x04bc, B:204:0x04c6, B:206:0x04e2, B:208:0x04ed, B:219:0x0569, B:210:0x0514, B:212:0x0518, B:214:0x0534, B:216:0x053f, B:220:0x056e), top: B:300:0x0366 }] */
    /* JADX WARN: Code duplicated, block: B:204:0x04c6 A[Catch: Exception -> 0x03a7, TryCatch #7 {Exception -> 0x03a7, blocks: (B:148:0x0366, B:150:0x037e, B:152:0x0384, B:153:0x0391, B:155:0x0397, B:160:0x03ac, B:162:0x03b0, B:164:0x03ca, B:166:0x03da, B:168:0x03e5, B:170:0x03eb, B:172:0x03f6, B:174:0x03fc, B:176:0x0405, B:177:0x0416, B:179:0x041c, B:180:0x043f, B:183:0x0447, B:185:0x044d, B:186:0x045a, B:188:0x0460, B:190:0x047a, B:192:0x0485, B:195:0x04a1, B:197:0x04a7, B:199:0x04ad, B:200:0x04b6, B:202:0x04bc, B:204:0x04c6, B:206:0x04e2, B:208:0x04ed, B:219:0x0569, B:210:0x0514, B:212:0x0518, B:214:0x0534, B:216:0x053f, B:220:0x056e), top: B:300:0x0366 }] */
    /* JADX WARN: Code duplicated, block: B:206:0x04e2 A[Catch: Exception -> 0x03a7, TryCatch #7 {Exception -> 0x03a7, blocks: (B:148:0x0366, B:150:0x037e, B:152:0x0384, B:153:0x0391, B:155:0x0397, B:160:0x03ac, B:162:0x03b0, B:164:0x03ca, B:166:0x03da, B:168:0x03e5, B:170:0x03eb, B:172:0x03f6, B:174:0x03fc, B:176:0x0405, B:177:0x0416, B:179:0x041c, B:180:0x043f, B:183:0x0447, B:185:0x044d, B:186:0x045a, B:188:0x0460, B:190:0x047a, B:192:0x0485, B:195:0x04a1, B:197:0x04a7, B:199:0x04ad, B:200:0x04b6, B:202:0x04bc, B:204:0x04c6, B:206:0x04e2, B:208:0x04ed, B:219:0x0569, B:210:0x0514, B:212:0x0518, B:214:0x0534, B:216:0x053f, B:220:0x056e), top: B:300:0x0366 }] */
    /* JADX WARN: Code duplicated, block: B:207:0x04eb  */
    /* JADX WARN: Code duplicated, block: B:210:0x0514 A[Catch: Exception -> 0x03a7, TryCatch #7 {Exception -> 0x03a7, blocks: (B:148:0x0366, B:150:0x037e, B:152:0x0384, B:153:0x0391, B:155:0x0397, B:160:0x03ac, B:162:0x03b0, B:164:0x03ca, B:166:0x03da, B:168:0x03e5, B:170:0x03eb, B:172:0x03f6, B:174:0x03fc, B:176:0x0405, B:177:0x0416, B:179:0x041c, B:180:0x043f, B:183:0x0447, B:185:0x044d, B:186:0x045a, B:188:0x0460, B:190:0x047a, B:192:0x0485, B:195:0x04a1, B:197:0x04a7, B:199:0x04ad, B:200:0x04b6, B:202:0x04bc, B:204:0x04c6, B:206:0x04e2, B:208:0x04ed, B:219:0x0569, B:210:0x0514, B:212:0x0518, B:214:0x0534, B:216:0x053f, B:220:0x056e), top: B:300:0x0366 }] */
    /* JADX WARN: Code duplicated, block: B:212:0x0518 A[Catch: Exception -> 0x03a7, TryCatch #7 {Exception -> 0x03a7, blocks: (B:148:0x0366, B:150:0x037e, B:152:0x0384, B:153:0x0391, B:155:0x0397, B:160:0x03ac, B:162:0x03b0, B:164:0x03ca, B:166:0x03da, B:168:0x03e5, B:170:0x03eb, B:172:0x03f6, B:174:0x03fc, B:176:0x0405, B:177:0x0416, B:179:0x041c, B:180:0x043f, B:183:0x0447, B:185:0x044d, B:186:0x045a, B:188:0x0460, B:190:0x047a, B:192:0x0485, B:195:0x04a1, B:197:0x04a7, B:199:0x04ad, B:200:0x04b6, B:202:0x04bc, B:204:0x04c6, B:206:0x04e2, B:208:0x04ed, B:219:0x0569, B:210:0x0514, B:212:0x0518, B:214:0x0534, B:216:0x053f, B:220:0x056e), top: B:300:0x0366 }] */
    /* JADX WARN: Code duplicated, block: B:214:0x0534 A[Catch: Exception -> 0x03a7, TryCatch #7 {Exception -> 0x03a7, blocks: (B:148:0x0366, B:150:0x037e, B:152:0x0384, B:153:0x0391, B:155:0x0397, B:160:0x03ac, B:162:0x03b0, B:164:0x03ca, B:166:0x03da, B:168:0x03e5, B:170:0x03eb, B:172:0x03f6, B:174:0x03fc, B:176:0x0405, B:177:0x0416, B:179:0x041c, B:180:0x043f, B:183:0x0447, B:185:0x044d, B:186:0x045a, B:188:0x0460, B:190:0x047a, B:192:0x0485, B:195:0x04a1, B:197:0x04a7, B:199:0x04ad, B:200:0x04b6, B:202:0x04bc, B:204:0x04c6, B:206:0x04e2, B:208:0x04ed, B:219:0x0569, B:210:0x0514, B:212:0x0518, B:214:0x0534, B:216:0x053f, B:220:0x056e), top: B:300:0x0366 }] */
    /* JADX WARN: Code duplicated, block: B:215:0x053d  */
    /* JADX WARN: Code duplicated, block: B:217:0x0566  */
    /* JADX WARN: Code duplicated, block: B:228:0x059d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:229:0x059e  */
    /* JADX WARN: Code duplicated, block: B:231:0x05a6  */
    /* JADX WARN: Code duplicated, block: B:234:0x05ad A[PHI: r2
  0x05ad: PHI (r2v50 java.lang.String) = (r2v33 java.lang.String), (r2v51 java.lang.String) binds: [B:239:0x05be, B:232:0x05aa] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:235:0x05b0  */
    /* JADX WARN: Code duplicated, block: B:237:0x05b8  */
    /* JADX WARN: Code duplicated, block: B:238:0x05bd  */
    /* JADX WARN: Code duplicated, block: B:240:0x05c0  */
    /* JADX WARN: Code duplicated, block: B:244:0x05d7  */
    /* JADX WARN: Code duplicated, block: B:250:0x0602  */
    /* JADX WARN: Code duplicated, block: B:251:0x0609  */
    /* JADX WARN: Code duplicated, block: B:254:0x0617  */
    /* JADX WARN: Code duplicated, block: B:256:0x0621  */
    /* JADX WARN: Code duplicated, block: B:258:0x0627  */
    /* JADX WARN: Code duplicated, block: B:259:0x0630  */
    /* JADX WARN: Code duplicated, block: B:262:0x063a  */
    /* JADX WARN: Code duplicated, block: B:264:0x0644  */
    /* JADX WARN: Code duplicated, block: B:266:0x064a  */
    /* JADX WARN: Code duplicated, block: B:267:0x0653  */
    /* JADX WARN: Code duplicated, block: B:271:0x0673 A[LOOP:5: B:269:0x066d->B:271:0x0673, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:274:0x06bd  */
    /* JADX WARN: Code duplicated, block: B:279:0x06ee A[LOOP:7: B:278:0x06ec->B:279:0x06ee, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:282:0x0742  */
    /* JADX WARN: Code duplicated, block: B:312:0x0569 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:314:0x04b6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:316:0x05fd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:321:0x06d0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:323:0x06bb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:327:0x0755 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:329:0x0740 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:332:0x02bf A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:334:0x02a9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:51:0x0159  */
    /* JADX WARN: Code duplicated, block: B:52:0x015a A[Catch: Exception -> 0x0178, TRY_LEAVE, TryCatch #6 {Exception -> 0x0178, blocks: (B:49:0x0155, B:52:0x015a), top: B:298:0x0155 }] */
    /* JADX WARN: Code duplicated, block: B:63:0x0197  */
    /* JADX WARN: Code duplicated, block: B:65:0x019d  */
    /* JADX WARN: Code duplicated, block: B:66:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:69:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:70:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:73:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:76:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code duplicated, block: B:80:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:83:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:85:0x0200  */
    /* JADX WARN: Code duplicated, block: B:88:0x020c  */
    /* JADX WARN: Code duplicated, block: B:90:0x0212  */
    /* JADX WARN: Code duplicated, block: B:94:0x0219  */
    /* JADX WARN: Code duplicated, block: B:97:0x0224  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r34v5 */
    /* JADX WARN: Type inference failed for: r34v6, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r34v7 */
    /* JADX WARN: Type inference failed for: r35v6, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r8v27, types: [j21] */
    /* JADX WARN: Type inference failed for: r8v28 */
    /* JADX WARN: Type inference failed for: r8v30, types: [java.util.ArrayList] */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getMovie(String str, qj0<? super Movie> qj0Var) {
        C01431 c01431;
        char c;
        int i;
        String str2;
        CuevanaEuProvider cuevanaEuProvider;
        String str3;
        cq1 cq1VarC;
        String str4;
        Object data;
        FastApiSinglePost fastApiSinglePost;
        String str5;
        CuevanaEuProvider cuevanaEuProvider2;
        String poster;
        String strFixImageUrl;
        String backdrop;
        String strFixImageUrl2;
        String original_title;
        Integer numExtractYear;
        Object movie;
        String str6;
        String str7;
        String str8;
        FastApiSinglePost fastApiSinglePost2;
        CuevanaEuProvider cuevanaEuProvider3;
        String str9;
        Movie movie2;
        ArrayList arrayList;
        Iterator it;
        Genre genreGenreFromId;
        String title;
        String overview;
        String overview2;
        Integer runtime;
        String trailer;
        Double rating;
        String poster2;
        String str10;
        String banner;
        String str11;
        bx0 bx0Var;
        c11 c11VarB0;
        String strD0;
        c11 c11VarB1;
        c11 c11VarB2;
        String strH;
        Movie movie3;
        bx0 bx0Var2;
        String str12;
        String str13;
        String str14;
        String str15;
        String str16;
        c11 c11VarB3;
        c11 c11VarB4;
        String strD1;
        String str17;
        f11 f11VarA0;
        int size;
        int i2;
        Object obj;
        c11 c11Var;
        String strD2;
        c11 c11VarB5;
        String strFixImageUrl3;
        c11 c11VarB6;
        String strFixImageUrl4;
        f11 f11VarA1;
        ArrayList arrayList2;
        int size2;
        int i3;
        HashSet hashSet;
        ArrayList arrayList3;
        int size3;
        int i4;
        f11 f11VarA2;
        ArrayList arrayList4;
        int size4;
        int i5;
        HashSet hashSet2;
        ArrayList arrayList5;
        int size5;
        int i6;
        Object obj2;
        Object obj3;
        String strH2;
        String strH3;
        String strD3;
        Pattern patternCompile;
        TMDb3.Result<TMDb3.Video> videos;
        String str18;
        String posterPath;
        String original;
        String backdropPath;
        String original2;
        TMDb3.ExternalIds externalIds;
        String imdbId;
        ArrayList arrayList6;
        TMDb3.Credits credits;
        ?? arrayList7;
        ?? r34;
        TMDb3.PageResult<TMDb3.MultiItem> recommendations;
        List<TMDb3.MultiItem> results;
        Object obj4;
        Object tvShow;
        String posterPath2;
        String w500;
        String posterPath3;
        String w501;
        List<TMDb3.Cast> cast;
        List<TMDb3.Video> results2;
        Object next;
        if (qj0Var instanceof C01431) {
            c01431 = (C01431) qj0Var;
            int i7 = c01431.label;
            if ((i7 & Integer.MIN_VALUE) != 0) {
                c01431.label = i7 - Integer.MIN_VALUE;
            } else {
                c01431 = new C01431(qj0Var);
            }
        } else {
            c01431 = new C01431(qj0Var);
        }
        Object objG = c01431.result;
        tk0 tk0Var = tk0.R;
        int i8 = c01431.label;
        if (i8 == 0) {
            o56.d(objG);
            c = '/';
            i = 0;
            Map mapE = q82.e(new qw2("slug", extractSlug(str)), new qw2("postType", "movies"));
            try {
                String str19 = getBaseUrl() + "/wp-api/v1";
                try {
                    xv1.f(str19, "<this>");
                    try {
                        bq1 bq1Var = new bq1();
                        bq1Var.f(null, str19);
                        cq1VarC = bq1Var.c();
                    } catch (IllegalArgumentException unused) {
                        cq1VarC = null;
                    }
                    if (cq1VarC == null) {
                        str4 = str;
                        cuevanaEuProvider = this;
                        data = null;
                        fastApiSinglePost = (FastApiSinglePost) data;
                        if (fastApiSinglePost != null) {
                            poster = fastApiSinglePost.getPoster();
                            if (poster != null) {
                                strFixImageUrl = cuevanaEuProvider.fixImageUrl(poster);
                            } else {
                                strFixImageUrl = null;
                            }
                            backdrop = fastApiSinglePost.getBackdrop();
                            if (backdrop != null) {
                                strFixImageUrl2 = cuevanaEuProvider.fixImageUrl(backdrop);
                            } else {
                                strFixImageUrl2 = null;
                            }
                            TmdbUtils tmdbUtils = TmdbUtils.INSTANCE;
                            original_title = fastApiSinglePost.getOriginal_title();
                            if (original_title == null) {
                                original_title = fastApiSinglePost.getTitle();
                            }
                            numExtractYear = cuevanaEuProvider.extractYear(fastApiSinglePost.getRelease_date());
                            if (numExtractYear == null) {
                                numExtractYear = (Integer) ic0.V(fastApiSinglePost.getYears());
                            }
                            String language2 = cuevanaEuProvider.getLanguage();
                            c01431.L$0 = cuevanaEuProvider;
                            c01431.L$1 = str4;
                            c01431.L$2 = fastApiSinglePost;
                            c01431.L$3 = strFixImageUrl;
                            c01431.L$4 = strFixImageUrl2;
                            c01431.label = 2;
                            movie = tmdbUtils.getMovie(original_title, numExtractYear, language2, c01431);
                            if (movie != tk0Var) {
                                str6 = strFixImageUrl;
                                str7 = str4;
                                str8 = strFixImageUrl2;
                                fastApiSinglePost2 = fastApiSinglePost;
                                objG = movie;
                                cuevanaEuProvider3 = cuevanaEuProvider;
                                movie2 = (Movie) objG;
                                if (movie2 == null) {
                                    String title2 = fastApiSinglePost2.getTitle();
                                    String overview3 = fastApiSinglePost2.getOverview();
                                    String release_date = fastApiSinglePost2.getRelease_date();
                                    Integer runtimeMinutes = cuevanaEuProvider3.parseRuntimeMinutes(fastApiSinglePost2.getRuntime());
                                    String strNormalizeTrailerUrl = cuevanaEuProvider3.normalizeTrailerUrl(fastApiSinglePost2.getTrailer());
                                    Double rating2 = cuevanaEuProvider3.parseRating(fastApiSinglePost2);
                                    List<Integer> genres = fastApiSinglePost2.getGenres();
                                    arrayList = new ArrayList();
                                    it = genres.iterator();
                                    while (it.hasNext()) {
                                        genreGenreFromId = cuevanaEuProvider3.genreFromId(((Number) it.next()).intValue());
                                        if (genreGenreFromId != null) {
                                            arrayList.add(genreGenreFromId);
                                        }
                                    }
                                    return new Movie(str7, title2, overview3, release_date, runtimeMinutes, strNormalizeTrailerUrl, null, rating2, str6, str8, null, null, arrayList, null, null, null, false, 126016, null);
                                }
                                title = movie2.getTitle();
                                if (c24.J(title)) {
                                    title = fastApiSinglePost2.getTitle();
                                }
                                String str20 = title;
                                overview = movie2.getOverview();
                                if (overview == null) {
                                    overview2 = fastApiSinglePost2.getOverview();
                                } else {
                                    if (c24.J(overview)) {
                                    }
                                    if (overview2 == null) {
                                        overview2 = fastApiSinglePost2.getOverview();
                                    }
                                }
                                String str21 = overview2;
                                runtime = movie2.getRuntime();
                                if (runtime == null) {
                                    runtime = cuevanaEuProvider3.parseRuntimeMinutes(fastApiSinglePost2.getRuntime());
                                }
                                Integer num = runtime;
                                trailer = movie2.getTrailer();
                                if (trailer == null) {
                                    trailer = cuevanaEuProvider3.normalizeTrailerUrl(fastApiSinglePost2.getTrailer());
                                }
                                String str22 = trailer;
                                rating = movie2.getRating();
                                if (rating == null) {
                                    rating = cuevanaEuProvider3.parseRating(fastApiSinglePost2);
                                }
                                Double d = rating;
                                poster2 = movie2.getPoster();
                                if (poster2 == null) {
                                    str10 = str6;
                                } else {
                                    str10 = poster2;
                                }
                                banner = movie2.getBanner();
                                if (banner == null) {
                                    str11 = str8;
                                } else {
                                    str11 = banner;
                                }
                                return Movie.copy$default(movie2, str7, str20, str21, null, num, str22, null, d, str10, str11, null, null, null, null, null, false, 64584, null);
                            }
                        } else {
                            CuevanaEuService service = cuevanaEuProvider.getService();
                            String strQ = cd2.q(cuevanaEuProvider.getBaseUrl(), "/", str4, "/");
                            c01431.L$0 = cuevanaEuProvider;
                            c01431.L$1 = str4;
                            c01431.L$2 = null;
                            c01431.label = 3;
                            objG = service.getPage(strQ, c01431);
                            if (objG != tk0Var) {
                                str5 = str4;
                                cuevanaEuProvider2 = cuevanaEuProvider;
                                bx0Var = (bx0) objG;
                                c11VarB0 = bx0Var.b0("h1");
                                if (c11VarB0 != null) {
                                    strD0 = c11VarB0.d0();
                                } else {
                                    strD0 = null;
                                }
                                if (strD0 == null) {
                                    strD0 = "";
                                }
                                c11VarB1 = bx0Var.b0("#player-wrapper");
                                if (c11VarB1 != null) {
                                    c11VarB2 = bx0Var.b0("div[data-id]");
                                    if (c11VarB2 != null) {
                                        strH = c11VarB2.h("data-id");
                                    } else {
                                        strH = null;
                                    }
                                } else {
                                    c11VarB2 = bx0Var.b0("div[data-id]");
                                    if (c11VarB2 != null) {
                                        strH = c11VarB2.h("data-id");
                                    } else {
                                        strH = null;
                                    }
                                }
                                if (strH == null) {
                                }
                                movie3 = null;
                            }
                        }
                    } else {
                        bq1 bq1VarF = cq1VarC.f();
                        bq1VarF.a(c24.u0("/single/movies", '/'));
                        for (Map.Entry entry : mapE.entrySet()) {
                            bq1VarF.b((String) entry.getKey(), (String) entry.getValue());
                        }
                        cq1 cq1VarC2 = bq1VarF.c();
                        zq0 zq0Var = jw0.b;
                        CuevanaEuProvider$getFastApi$body$1 cuevanaEuProvider$getFastApi$body$1 = new CuevanaEuProvider$getFastApi$body$1(cq1VarC2, null);
                        c01431.L$0 = this;
                        str2 = str;
                        try {
                            c01431.L$1 = str2;
                            c01431.L$2 = "/single/movies";
                            c01431.label = 1;
                            objG = l46.g(zq0Var, cuevanaEuProvider$getFastApi$body$1, c01431);
                            if (objG != tk0Var) {
                                cuevanaEuProvider = this;
                                str3 = "/single/movies";
                                str4 = str2;
                                str9 = (String) objG;
                                if (str9 == null) {
                                    data = null;
                                } else {
                                    qx1 qx1Var = json;
                                    qx1Var.getClass();
                                    data = ((FastApiEnvelope) qx1Var.a(FastApiEnvelope.Companion.serializer(FastApiSinglePost.Companion.serializer()), str9)).getData();
                                }
                                fastApiSinglePost = (FastApiSinglePost) data;
                                if (fastApiSinglePost != null) {
                                    poster = fastApiSinglePost.getPoster();
                                    if (poster != null) {
                                        strFixImageUrl = cuevanaEuProvider.fixImageUrl(poster);
                                    } else {
                                        strFixImageUrl = null;
                                    }
                                    backdrop = fastApiSinglePost.getBackdrop();
                                    if (backdrop != null) {
                                        strFixImageUrl2 = cuevanaEuProvider.fixImageUrl(backdrop);
                                    } else {
                                        strFixImageUrl2 = null;
                                    }
                                    TmdbUtils tmdbUtils2 = TmdbUtils.INSTANCE;
                                    original_title = fastApiSinglePost.getOriginal_title();
                                    if (original_title == null) {
                                        original_title = fastApiSinglePost.getTitle();
                                    }
                                    numExtractYear = cuevanaEuProvider.extractYear(fastApiSinglePost.getRelease_date());
                                    if (numExtractYear == null) {
                                        numExtractYear = (Integer) ic0.V(fastApiSinglePost.getYears());
                                    }
                                    String language3 = cuevanaEuProvider.getLanguage();
                                    c01431.L$0 = cuevanaEuProvider;
                                    c01431.L$1 = str4;
                                    c01431.L$2 = fastApiSinglePost;
                                    c01431.L$3 = strFixImageUrl;
                                    c01431.L$4 = strFixImageUrl2;
                                    c01431.label = 2;
                                    movie = tmdbUtils2.getMovie(original_title, numExtractYear, language3, c01431);
                                    if (movie != tk0Var) {
                                        str6 = strFixImageUrl;
                                        str7 = str4;
                                        str8 = strFixImageUrl2;
                                        fastApiSinglePost2 = fastApiSinglePost;
                                        objG = movie;
                                        cuevanaEuProvider3 = cuevanaEuProvider;
                                        movie2 = (Movie) objG;
                                        if (movie2 == null) {
                                            String title3 = fastApiSinglePost2.getTitle();
                                            String overview4 = fastApiSinglePost2.getOverview();
                                            String release_date2 = fastApiSinglePost2.getRelease_date();
                                            Integer runtimeMinutes2 = cuevanaEuProvider3.parseRuntimeMinutes(fastApiSinglePost2.getRuntime());
                                            String strNormalizeTrailerUrl2 = cuevanaEuProvider3.normalizeTrailerUrl(fastApiSinglePost2.getTrailer());
                                            Double rating3 = cuevanaEuProvider3.parseRating(fastApiSinglePost2);
                                            List<Integer> genres2 = fastApiSinglePost2.getGenres();
                                            arrayList = new ArrayList();
                                            it = genres2.iterator();
                                            while (it.hasNext()) {
                                                genreGenreFromId = cuevanaEuProvider3.genreFromId(((Number) it.next()).intValue());
                                                if (genreGenreFromId != null) {
                                                    arrayList.add(genreGenreFromId);
                                                }
                                            }
                                            return new Movie(str7, title3, overview4, release_date2, runtimeMinutes2, strNormalizeTrailerUrl2, null, rating3, str6, str8, null, null, arrayList, null, null, null, false, 126016, null);
                                        }
                                        title = movie2.getTitle();
                                        if (c24.J(title)) {
                                            title = fastApiSinglePost2.getTitle();
                                        }
                                        String str23 = title;
                                        overview = movie2.getOverview();
                                        if (overview == null) {
                                            overview2 = fastApiSinglePost2.getOverview();
                                        } else {
                                            if (c24.J(overview)) {
                                            }
                                            if (overview2 == null) {
                                                overview2 = fastApiSinglePost2.getOverview();
                                            }
                                        }
                                        String str24 = overview2;
                                        runtime = movie2.getRuntime();
                                        if (runtime == null) {
                                            runtime = cuevanaEuProvider3.parseRuntimeMinutes(fastApiSinglePost2.getRuntime());
                                        }
                                        Integer num2 = runtime;
                                        trailer = movie2.getTrailer();
                                        if (trailer == null) {
                                            trailer = cuevanaEuProvider3.normalizeTrailerUrl(fastApiSinglePost2.getTrailer());
                                        }
                                        String str25 = trailer;
                                        rating = movie2.getRating();
                                        if (rating == null) {
                                            rating = cuevanaEuProvider3.parseRating(fastApiSinglePost2);
                                        }
                                        Double d2 = rating;
                                        poster2 = movie2.getPoster();
                                        if (poster2 == null) {
                                            str10 = str6;
                                        } else {
                                            str10 = poster2;
                                        }
                                        banner = movie2.getBanner();
                                        if (banner == null) {
                                            str11 = str8;
                                        } else {
                                            str11 = banner;
                                        }
                                        return Movie.copy$default(movie2, str7, str23, str24, null, num2, str25, null, d2, str10, str11, null, null, null, null, null, false, 64584, null);
                                    }
                                } else {
                                    CuevanaEuService service2 = cuevanaEuProvider.getService();
                                    String strQ2 = cd2.q(cuevanaEuProvider.getBaseUrl(), "/", str4, "/");
                                    c01431.L$0 = cuevanaEuProvider;
                                    c01431.L$1 = str4;
                                    c01431.L$2 = null;
                                    c01431.label = 3;
                                    objG = service2.getPage(strQ2, c01431);
                                    if (objG != tk0Var) {
                                        str5 = str4;
                                        cuevanaEuProvider2 = cuevanaEuProvider;
                                        bx0Var = (bx0) objG;
                                        c11VarB0 = bx0Var.b0("h1");
                                        if (c11VarB0 != null) {
                                            strD0 = c11VarB0.d0();
                                        } else {
                                            strD0 = null;
                                        }
                                        if (strD0 == null) {
                                            strD0 = "";
                                        }
                                        c11VarB1 = bx0Var.b0("#player-wrapper");
                                        if (c11VarB1 != null) {
                                            c11VarB2 = bx0Var.b0("div[data-id]");
                                            if (c11VarB2 != null) {
                                                strH = c11VarB2.h("data-id");
                                            } else {
                                                strH = null;
                                            }
                                        } else {
                                            c11VarB2 = bx0Var.b0("div[data-id]");
                                            if (c11VarB2 != null) {
                                                strH = c11VarB2.h("data-id");
                                            } else {
                                                strH = null;
                                            }
                                        }
                                        if (strH == null) {
                                        }
                                        movie3 = null;
                                    }
                                }
                            }
                        } catch (Exception e) {
                            e = e;
                            cuevanaEuProvider = this;
                            str3 = "/single/movies";
                            Log.e(TAG, sc0.g("getFastApi error for ", str3, ": ", e.getMessage()), e);
                            str4 = str2;
                            data = null;
                            fastApiSinglePost = (FastApiSinglePost) data;
                            if (fastApiSinglePost != null) {
                                poster = fastApiSinglePost.getPoster();
                                if (poster != null) {
                                    strFixImageUrl = cuevanaEuProvider.fixImageUrl(poster);
                                } else {
                                    strFixImageUrl = null;
                                }
                                backdrop = fastApiSinglePost.getBackdrop();
                                if (backdrop != null) {
                                    strFixImageUrl2 = cuevanaEuProvider.fixImageUrl(backdrop);
                                } else {
                                    strFixImageUrl2 = null;
                                }
                                TmdbUtils tmdbUtils3 = TmdbUtils.INSTANCE;
                                original_title = fastApiSinglePost.getOriginal_title();
                                if (original_title == null) {
                                    original_title = fastApiSinglePost.getTitle();
                                }
                                numExtractYear = cuevanaEuProvider.extractYear(fastApiSinglePost.getRelease_date());
                                if (numExtractYear == null) {
                                    numExtractYear = (Integer) ic0.V(fastApiSinglePost.getYears());
                                }
                                String language4 = cuevanaEuProvider.getLanguage();
                                c01431.L$0 = cuevanaEuProvider;
                                c01431.L$1 = str4;
                                c01431.L$2 = fastApiSinglePost;
                                c01431.L$3 = strFixImageUrl;
                                c01431.L$4 = strFixImageUrl2;
                                c01431.label = 2;
                                movie = tmdbUtils3.getMovie(original_title, numExtractYear, language4, c01431);
                                if (movie != tk0Var) {
                                    str6 = strFixImageUrl;
                                    str7 = str4;
                                    str8 = strFixImageUrl2;
                                    fastApiSinglePost2 = fastApiSinglePost;
                                    objG = movie;
                                    cuevanaEuProvider3 = cuevanaEuProvider;
                                    movie2 = (Movie) objG;
                                    if (movie2 == null) {
                                        String title4 = fastApiSinglePost2.getTitle();
                                        String overview5 = fastApiSinglePost2.getOverview();
                                        String release_date3 = fastApiSinglePost2.getRelease_date();
                                        Integer runtimeMinutes3 = cuevanaEuProvider3.parseRuntimeMinutes(fastApiSinglePost2.getRuntime());
                                        String strNormalizeTrailerUrl3 = cuevanaEuProvider3.normalizeTrailerUrl(fastApiSinglePost2.getTrailer());
                                        Double rating4 = cuevanaEuProvider3.parseRating(fastApiSinglePost2);
                                        List<Integer> genres3 = fastApiSinglePost2.getGenres();
                                        arrayList = new ArrayList();
                                        it = genres3.iterator();
                                        while (it.hasNext()) {
                                            genreGenreFromId = cuevanaEuProvider3.genreFromId(((Number) it.next()).intValue());
                                            if (genreGenreFromId != null) {
                                                arrayList.add(genreGenreFromId);
                                            }
                                        }
                                        return new Movie(str7, title4, overview5, release_date3, runtimeMinutes3, strNormalizeTrailerUrl3, null, rating4, str6, str8, null, null, arrayList, null, null, null, false, 126016, null);
                                    }
                                    title = movie2.getTitle();
                                    if (c24.J(title)) {
                                        title = fastApiSinglePost2.getTitle();
                                    }
                                    String str26 = title;
                                    overview = movie2.getOverview();
                                    if (overview == null) {
                                        overview2 = fastApiSinglePost2.getOverview();
                                    } else {
                                        if (c24.J(overview)) {
                                        }
                                        if (overview2 == null) {
                                            overview2 = fastApiSinglePost2.getOverview();
                                        }
                                    }
                                    String str27 = overview2;
                                    runtime = movie2.getRuntime();
                                    if (runtime == null) {
                                        runtime = cuevanaEuProvider3.parseRuntimeMinutes(fastApiSinglePost2.getRuntime());
                                    }
                                    Integer num3 = runtime;
                                    trailer = movie2.getTrailer();
                                    if (trailer == null) {
                                        trailer = cuevanaEuProvider3.normalizeTrailerUrl(fastApiSinglePost2.getTrailer());
                                    }
                                    String str28 = trailer;
                                    rating = movie2.getRating();
                                    if (rating == null) {
                                        rating = cuevanaEuProvider3.parseRating(fastApiSinglePost2);
                                    }
                                    Double d3 = rating;
                                    poster2 = movie2.getPoster();
                                    if (poster2 == null) {
                                        str10 = str6;
                                    } else {
                                        str10 = poster2;
                                    }
                                    banner = movie2.getBanner();
                                    if (banner == null) {
                                        str11 = str8;
                                    } else {
                                        str11 = banner;
                                    }
                                    return Movie.copy$default(movie2, str7, str26, str27, null, num3, str28, null, d3, str10, str11, null, null, null, null, null, false, 64584, null);
                                }
                            } else {
                                CuevanaEuService service3 = cuevanaEuProvider.getService();
                                String strQ3 = cd2.q(cuevanaEuProvider.getBaseUrl(), "/", str4, "/");
                                c01431.L$0 = cuevanaEuProvider;
                                c01431.L$1 = str4;
                                c01431.L$2 = null;
                                c01431.label = 3;
                                objG = service3.getPage(strQ3, c01431);
                                if (objG != tk0Var) {
                                    str5 = str4;
                                    cuevanaEuProvider2 = cuevanaEuProvider;
                                    bx0Var = (bx0) objG;
                                    c11VarB0 = bx0Var.b0("h1");
                                    if (c11VarB0 != null) {
                                        strD0 = c11VarB0.d0();
                                    } else {
                                        strD0 = null;
                                    }
                                    if (strD0 == null) {
                                        strD0 = "";
                                    }
                                    c11VarB1 = bx0Var.b0("#player-wrapper");
                                    if (c11VarB1 != null) {
                                        c11VarB2 = bx0Var.b0("div[data-id]");
                                        if (c11VarB2 != null) {
                                            strH = c11VarB2.h("data-id");
                                        } else {
                                            strH = null;
                                        }
                                    } else {
                                        c11VarB2 = bx0Var.b0("div[data-id]");
                                        if (c11VarB2 != null) {
                                            strH = c11VarB2.h("data-id");
                                        } else {
                                            strH = null;
                                        }
                                    }
                                    if (strH == null) {
                                    }
                                    movie3 = null;
                                    str15 = str5;
                                    str16 = strD0;
                                    if (movie3 != null) {
                                        return movie3;
                                    }
                                    c11VarB3 = bx0Var.b0("div.entry p");
                                    if (c11VarB3 != null) {
                                        c11VarB4 = bx0Var.b0("div[data-read-more-text]");
                                        if (c11VarB4 != null) {
                                            strD1 = c11VarB4.d0();
                                        } else {
                                            strD1 = null;
                                        }
                                        if (strD1 == null) {
                                            str17 = "";
                                        } else {
                                            str17 = strD1;
                                        }
                                    } else {
                                        c11VarB4 = bx0Var.b0("div[data-read-more-text]");
                                        if (c11VarB4 != null) {
                                            strD1 = c11VarB4.d0();
                                        } else {
                                            strD1 = null;
                                        }
                                        if (strD1 == null) {
                                            str17 = "";
                                        } else {
                                            str17 = strD1;
                                        }
                                    }
                                    f11VarA0 = bx0Var.a0("div.flex.items-center.flex-wrap.gap-x-1 span");
                                    xv1.e(f11VarA0, "select(...)");
                                    size = f11VarA0.size();
                                    i2 = i;
                                    do {
                                        if (i2 < size) {
                                            obj = null;
                                            break;
                                        }
                                        obj = f11VarA0.get(i2);
                                        i2++;
                                        strD3 = ((c11) obj).d0();
                                        xv1.e(strD3, "text(...)");
                                        patternCompile = Pattern.compile("\\d{4}");
                                        xv1.e(patternCompile, "compile(...)");
                                    } while (!patternCompile.matcher(strD3).matches());
                                    c11Var = (c11) obj;
                                    if (c11Var != null) {
                                        strD2 = c11Var.d0();
                                    } else {
                                        strD2 = null;
                                    }
                                    c11VarB5 = bx0Var.b0("div.self-start figure img, div.Image img");
                                    if (c11VarB5 != null) {
                                        strH3 = c11VarB5.h("data-src");
                                        if (strH3.length() == 0) {
                                            strH3 = c11VarB5.h("src");
                                        }
                                        if (strH3 != null) {
                                            strFixImageUrl3 = INSTANCE.fixImageUrl(strH3);
                                        } else {
                                            strFixImageUrl3 = null;
                                        }
                                    } else {
                                        strFixImageUrl3 = null;
                                    }
                                    c11VarB6 = bx0Var.b0("figure.mask-to-l img, .backdrop img");
                                    if (c11VarB6 != null) {
                                        strH2 = c11VarB6.h("data-src");
                                        if (strH2.length() == 0) {
                                            strH2 = c11VarB6.h("src");
                                        }
                                        if (strH2 != null) {
                                            strFixImageUrl4 = INSTANCE.fixImageUrl(strH2);
                                        } else {
                                            strFixImageUrl4 = null;
                                        }
                                    } else {
                                        strFixImageUrl4 = null;
                                    }
                                    f11VarA1 = bx0Var.a0("a[href*='/genero/']");
                                    xv1.e(f11VarA1, "select(...)");
                                    arrayList2 = new ArrayList(kc0.B(f11VarA1, 10));
                                    size2 = f11VarA1.size();
                                    i3 = i;
                                    while (i3 < size2) {
                                        Object obj5 = f11VarA1.get(i3);
                                        i3++;
                                        c11 c11Var2 = (c11) obj5;
                                        String strH4 = c11Var2.h("href");
                                        xv1.e(strH4, "attr(...)");
                                        String strF0 = c24.f0(strH4, "/genero/", strH4);
                                        char[] cArr = new char[1];
                                        cArr[i] = c;
                                        String strQ0 = c24.q0(strF0, cArr);
                                        String strD4 = c11Var2.d0();
                                        xv1.e(strD4, "text(...)");
                                        arrayList2.add(new Genre(strQ0, strD4, null, 4, null));
                                    }
                                    hashSet = new HashSet();
                                    arrayList3 = new ArrayList();
                                    size3 = arrayList2.size();
                                    i4 = i;
                                    while (i4 < size3) {
                                        obj3 = arrayList2.get(i4);
                                        i4++;
                                        if (hashSet.add(((Genre) obj3).getId())) {
                                            arrayList3.add(obj3);
                                        }
                                    }
                                    f11VarA2 = bx0Var.a0("a[href*='/elenco/']");
                                    xv1.e(f11VarA2, "select(...)");
                                    arrayList4 = new ArrayList(kc0.B(f11VarA2, 10));
                                    size4 = f11VarA2.size();
                                    i5 = i;
                                    while (i5 < size4) {
                                        Object obj6 = f11VarA2.get(i5);
                                        i5++;
                                        c11 c11Var3 = (c11) obj6;
                                        String strH5 = c11Var3.h("href");
                                        xv1.e(strH5, "attr(...)");
                                        String strF1 = c24.f0(strH5, "/elenco/", strH5);
                                        char[] cArr2 = new char[1];
                                        cArr2[i] = c;
                                        String strQ1 = c24.q0(strF1, cArr2);
                                        String strD5 = c11Var3.d0();
                                        xv1.e(strD5, "text(...)");
                                        arrayList4.add(new People(strQ1, strD5, null, null, null, null, null, null, 252, null));
                                    }
                                    hashSet2 = new HashSet();
                                    arrayList5 = new ArrayList();
                                    size5 = arrayList4.size();
                                    i6 = i;
                                    while (i6 < size5) {
                                        obj2 = arrayList4.get(i6);
                                        i6++;
                                        if (hashSet2.add(((People) obj2).getName())) {
                                            arrayList5.add(obj2);
                                        }
                                    }
                                    return new Movie(str15, str16, str17, strD2, null, null, null, null, strFixImageUrl3, strFixImageUrl4, null, null, arrayList3, null, arrayList5, null, false, 109808, null);
                                }
                            }
                            return tk0Var;
                        }
                    }
                } catch (Exception e2) {
                    e = e2;
                    str2 = str;
                    cuevanaEuProvider = this;
                    str3 = "/single/movies";
                    Log.e(TAG, sc0.g("getFastApi error for ", str3, ": ", e.getMessage()), e);
                    str4 = str2;
                    data = null;
                    fastApiSinglePost = (FastApiSinglePost) data;
                    if (fastApiSinglePost != null) {
                        poster = fastApiSinglePost.getPoster();
                        if (poster != null) {
                            strFixImageUrl = cuevanaEuProvider.fixImageUrl(poster);
                        } else {
                            strFixImageUrl = null;
                        }
                        backdrop = fastApiSinglePost.getBackdrop();
                        if (backdrop != null) {
                            strFixImageUrl2 = cuevanaEuProvider.fixImageUrl(backdrop);
                        } else {
                            strFixImageUrl2 = null;
                        }
                        TmdbUtils tmdbUtils4 = TmdbUtils.INSTANCE;
                        original_title = fastApiSinglePost.getOriginal_title();
                        if (original_title == null) {
                            original_title = fastApiSinglePost.getTitle();
                        }
                        numExtractYear = cuevanaEuProvider.extractYear(fastApiSinglePost.getRelease_date());
                        if (numExtractYear == null) {
                            numExtractYear = (Integer) ic0.V(fastApiSinglePost.getYears());
                        }
                        String language5 = cuevanaEuProvider.getLanguage();
                        c01431.L$0 = cuevanaEuProvider;
                        c01431.L$1 = str4;
                        c01431.L$2 = fastApiSinglePost;
                        c01431.L$3 = strFixImageUrl;
                        c01431.L$4 = strFixImageUrl2;
                        c01431.label = 2;
                        movie = tmdbUtils4.getMovie(original_title, numExtractYear, language5, c01431);
                        if (movie != tk0Var) {
                            str6 = strFixImageUrl;
                            str7 = str4;
                            str8 = strFixImageUrl2;
                            fastApiSinglePost2 = fastApiSinglePost;
                            objG = movie;
                            cuevanaEuProvider3 = cuevanaEuProvider;
                            movie2 = (Movie) objG;
                            if (movie2 == null) {
                                String title5 = fastApiSinglePost2.getTitle();
                                String overview6 = fastApiSinglePost2.getOverview();
                                String release_date4 = fastApiSinglePost2.getRelease_date();
                                Integer runtimeMinutes4 = cuevanaEuProvider3.parseRuntimeMinutes(fastApiSinglePost2.getRuntime());
                                String strNormalizeTrailerUrl4 = cuevanaEuProvider3.normalizeTrailerUrl(fastApiSinglePost2.getTrailer());
                                Double rating5 = cuevanaEuProvider3.parseRating(fastApiSinglePost2);
                                List<Integer> genres4 = fastApiSinglePost2.getGenres();
                                arrayList = new ArrayList();
                                it = genres4.iterator();
                                while (it.hasNext()) {
                                    genreGenreFromId = cuevanaEuProvider3.genreFromId(((Number) it.next()).intValue());
                                    if (genreGenreFromId != null) {
                                        arrayList.add(genreGenreFromId);
                                    }
                                }
                                return new Movie(str7, title5, overview6, release_date4, runtimeMinutes4, strNormalizeTrailerUrl4, null, rating5, str6, str8, null, null, arrayList, null, null, null, false, 126016, null);
                            }
                            title = movie2.getTitle();
                            if (c24.J(title)) {
                                title = fastApiSinglePost2.getTitle();
                            }
                            String str29 = title;
                            overview = movie2.getOverview();
                            if (overview == null) {
                                overview2 = fastApiSinglePost2.getOverview();
                            } else {
                                if (c24.J(overview)) {
                                }
                                if (overview2 == null) {
                                    overview2 = fastApiSinglePost2.getOverview();
                                }
                            }
                            String str210 = overview2;
                            runtime = movie2.getRuntime();
                            if (runtime == null) {
                                runtime = cuevanaEuProvider3.parseRuntimeMinutes(fastApiSinglePost2.getRuntime());
                            }
                            Integer num4 = runtime;
                            trailer = movie2.getTrailer();
                            if (trailer == null) {
                                trailer = cuevanaEuProvider3.normalizeTrailerUrl(fastApiSinglePost2.getTrailer());
                            }
                            String str211 = trailer;
                            rating = movie2.getRating();
                            if (rating == null) {
                                rating = cuevanaEuProvider3.parseRating(fastApiSinglePost2);
                            }
                            Double d4 = rating;
                            poster2 = movie2.getPoster();
                            if (poster2 == null) {
                                str10 = str6;
                            } else {
                                str10 = poster2;
                            }
                            banner = movie2.getBanner();
                            if (banner == null) {
                                str11 = str8;
                            } else {
                                str11 = banner;
                            }
                            return Movie.copy$default(movie2, str7, str29, str210, null, num4, str211, null, d4, str10, str11, null, null, null, null, null, false, 64584, null);
                        }
                    } else {
                        CuevanaEuService service4 = cuevanaEuProvider.getService();
                        String strQ4 = cd2.q(cuevanaEuProvider.getBaseUrl(), "/", str4, "/");
                        c01431.L$0 = cuevanaEuProvider;
                        c01431.L$1 = str4;
                        c01431.L$2 = null;
                        c01431.label = 3;
                        objG = service4.getPage(strQ4, c01431);
                        if (objG != tk0Var) {
                            str5 = str4;
                            cuevanaEuProvider2 = cuevanaEuProvider;
                            bx0Var = (bx0) objG;
                            c11VarB0 = bx0Var.b0("h1");
                            if (c11VarB0 != null) {
                                strD0 = c11VarB0.d0();
                            } else {
                                strD0 = null;
                            }
                            if (strD0 == null) {
                                strD0 = "";
                            }
                            c11VarB1 = bx0Var.b0("#player-wrapper");
                            if (c11VarB1 != null) {
                                c11VarB2 = bx0Var.b0("div[data-id]");
                                if (c11VarB2 != null) {
                                    strH = c11VarB2.h("data-id");
                                } else {
                                    strH = null;
                                }
                            } else {
                                c11VarB2 = bx0Var.b0("div[data-id]");
                                if (c11VarB2 != null) {
                                    strH = c11VarB2.h("data-id");
                                } else {
                                    strH = null;
                                }
                            }
                            if (strH == null) {
                            }
                            movie3 = null;
                            str15 = str5;
                            str16 = strD0;
                            if (movie3 != null) {
                                return movie3;
                            }
                            c11VarB3 = bx0Var.b0("div.entry p");
                            if (c11VarB3 != null) {
                                c11VarB4 = bx0Var.b0("div[data-read-more-text]");
                                if (c11VarB4 != null) {
                                    strD1 = c11VarB4.d0();
                                } else {
                                    strD1 = null;
                                }
                                if (strD1 == null) {
                                    str17 = "";
                                } else {
                                    str17 = strD1;
                                }
                            } else {
                                c11VarB4 = bx0Var.b0("div[data-read-more-text]");
                                if (c11VarB4 != null) {
                                    strD1 = c11VarB4.d0();
                                } else {
                                    strD1 = null;
                                }
                                if (strD1 == null) {
                                    str17 = "";
                                } else {
                                    str17 = strD1;
                                }
                            }
                            f11VarA0 = bx0Var.a0("div.flex.items-center.flex-wrap.gap-x-1 span");
                            xv1.e(f11VarA0, "select(...)");
                            size = f11VarA0.size();
                            i2 = i;
                            do {
                                if (i2 < size) {
                                    obj = null;
                                    break;
                                }
                                obj = f11VarA0.get(i2);
                                i2++;
                                strD3 = ((c11) obj).d0();
                                xv1.e(strD3, "text(...)");
                                patternCompile = Pattern.compile("\\d{4}");
                                xv1.e(patternCompile, "compile(...)");
                            } while (!patternCompile.matcher(strD3).matches());
                            c11Var = (c11) obj;
                            if (c11Var != null) {
                                strD2 = c11Var.d0();
                            } else {
                                strD2 = null;
                            }
                            c11VarB5 = bx0Var.b0("div.self-start figure img, div.Image img");
                            if (c11VarB5 != null) {
                                strH3 = c11VarB5.h("data-src");
                                if (strH3.length() == 0) {
                                    strH3 = c11VarB5.h("src");
                                }
                                if (strH3 != null) {
                                    strFixImageUrl3 = INSTANCE.fixImageUrl(strH3);
                                } else {
                                    strFixImageUrl3 = null;
                                }
                            } else {
                                strFixImageUrl3 = null;
                            }
                            c11VarB6 = bx0Var.b0("figure.mask-to-l img, .backdrop img");
                            if (c11VarB6 != null) {
                                strH2 = c11VarB6.h("data-src");
                                if (strH2.length() == 0) {
                                    strH2 = c11VarB6.h("src");
                                }
                                if (strH2 != null) {
                                    strFixImageUrl4 = INSTANCE.fixImageUrl(strH2);
                                } else {
                                    strFixImageUrl4 = null;
                                }
                            } else {
                                strFixImageUrl4 = null;
                            }
                            f11VarA1 = bx0Var.a0("a[href*='/genero/']");
                            xv1.e(f11VarA1, "select(...)");
                            arrayList2 = new ArrayList(kc0.B(f11VarA1, 10));
                            size2 = f11VarA1.size();
                            i3 = i;
                            while (i3 < size2) {
                                Object obj7 = f11VarA1.get(i3);
                                i3++;
                                c11 c11Var4 = (c11) obj7;
                                String strH6 = c11Var4.h("href");
                                xv1.e(strH6, "attr(...)");
                                String strF2 = c24.f0(strH6, "/genero/", strH6);
                                char[] cArr3 = new char[1];
                                cArr3[i] = c;
                                String strQ5 = c24.q0(strF2, cArr3);
                                String strD6 = c11Var4.d0();
                                xv1.e(strD6, "text(...)");
                                arrayList2.add(new Genre(strQ5, strD6, null, 4, null));
                            }
                            hashSet = new HashSet();
                            arrayList3 = new ArrayList();
                            size3 = arrayList2.size();
                            i4 = i;
                            while (i4 < size3) {
                                obj3 = arrayList2.get(i4);
                                i4++;
                                if (hashSet.add(((Genre) obj3).getId())) {
                                    arrayList3.add(obj3);
                                }
                            }
                            f11VarA2 = bx0Var.a0("a[href*='/elenco/']");
                            xv1.e(f11VarA2, "select(...)");
                            arrayList4 = new ArrayList(kc0.B(f11VarA2, 10));
                            size4 = f11VarA2.size();
                            i5 = i;
                            while (i5 < size4) {
                                Object obj8 = f11VarA2.get(i5);
                                i5++;
                                c11 c11Var5 = (c11) obj8;
                                String strH7 = c11Var5.h("href");
                                xv1.e(strH7, "attr(...)");
                                String strF3 = c24.f0(strH7, "/elenco/", strH7);
                                char[] cArr4 = new char[1];
                                cArr4[i] = c;
                                String strQ6 = c24.q0(strF3, cArr4);
                                String strD7 = c11Var5.d0();
                                xv1.e(strD7, "text(...)");
                                arrayList4.add(new People(strQ6, strD7, null, null, null, null, null, null, 252, null));
                            }
                            hashSet2 = new HashSet();
                            arrayList5 = new ArrayList();
                            size5 = arrayList4.size();
                            i6 = i;
                            while (i6 < size5) {
                                obj2 = arrayList4.get(i6);
                                i6++;
                                if (hashSet2.add(((People) obj2).getName())) {
                                    arrayList5.add(obj2);
                                }
                            }
                            return new Movie(str15, str16, str17, strD2, null, null, null, null, strFixImageUrl3, strFixImageUrl4, null, null, arrayList3, null, arrayList5, null, false, 109808, null);
                        }
                    }
                    return tk0Var;
                }
            } catch (Exception e3) {
                e = e3;
            }
            return tk0Var;
        }
        if (i8 == 1) {
            str3 = (String) c01431.L$2;
            str4 = (String) c01431.L$1;
            cuevanaEuProvider = (CuevanaEuProvider) c01431.L$0;
            try {
                o56.d(objG);
                c = '/';
                i = 0;
                try {
                    str9 = (String) objG;
                    if (str9 == null) {
                        data = null;
                    } else {
                        qx1 qx1Var2 = json;
                        qx1Var2.getClass();
                        data = ((FastApiEnvelope) qx1Var2.a(FastApiEnvelope.Companion.serializer(FastApiSinglePost.Companion.serializer()), str9)).getData();
                    }
                } catch (Exception e4) {
                    e = e4;
                    str2 = str4;
                    Log.e(TAG, sc0.g("getFastApi error for ", str3, ": ", e.getMessage()), e);
                    str4 = str2;
                }
            } catch (Exception e5) {
                e = e5;
                str2 = str4;
                c = '/';
                i = 0;
                Log.e(TAG, sc0.g("getFastApi error for ", str3, ": ", e.getMessage()), e);
                str4 = str2;
                data = null;
                fastApiSinglePost = (FastApiSinglePost) data;
                if (fastApiSinglePost != null) {
                    poster = fastApiSinglePost.getPoster();
                    if (poster != null) {
                        strFixImageUrl = cuevanaEuProvider.fixImageUrl(poster);
                    } else {
                        strFixImageUrl = null;
                    }
                    backdrop = fastApiSinglePost.getBackdrop();
                    if (backdrop != null) {
                        strFixImageUrl2 = cuevanaEuProvider.fixImageUrl(backdrop);
                    } else {
                        strFixImageUrl2 = null;
                    }
                    TmdbUtils tmdbUtils5 = TmdbUtils.INSTANCE;
                    original_title = fastApiSinglePost.getOriginal_title();
                    if (original_title == null) {
                        original_title = fastApiSinglePost.getTitle();
                    }
                    numExtractYear = cuevanaEuProvider.extractYear(fastApiSinglePost.getRelease_date());
                    if (numExtractYear == null) {
                        numExtractYear = (Integer) ic0.V(fastApiSinglePost.getYears());
                    }
                    String language6 = cuevanaEuProvider.getLanguage();
                    c01431.L$0 = cuevanaEuProvider;
                    c01431.L$1 = str4;
                    c01431.L$2 = fastApiSinglePost;
                    c01431.L$3 = strFixImageUrl;
                    c01431.L$4 = strFixImageUrl2;
                    c01431.label = 2;
                    movie = tmdbUtils5.getMovie(original_title, numExtractYear, language6, c01431);
                    if (movie != tk0Var) {
                        str6 = strFixImageUrl;
                        str7 = str4;
                        str8 = strFixImageUrl2;
                        fastApiSinglePost2 = fastApiSinglePost;
                        objG = movie;
                        cuevanaEuProvider3 = cuevanaEuProvider;
                        movie2 = (Movie) objG;
                        if (movie2 == null) {
                            String title6 = fastApiSinglePost2.getTitle();
                            String overview7 = fastApiSinglePost2.getOverview();
                            String release_date5 = fastApiSinglePost2.getRelease_date();
                            Integer runtimeMinutes5 = cuevanaEuProvider3.parseRuntimeMinutes(fastApiSinglePost2.getRuntime());
                            String strNormalizeTrailerUrl5 = cuevanaEuProvider3.normalizeTrailerUrl(fastApiSinglePost2.getTrailer());
                            Double rating6 = cuevanaEuProvider3.parseRating(fastApiSinglePost2);
                            List<Integer> genres5 = fastApiSinglePost2.getGenres();
                            arrayList = new ArrayList();
                            it = genres5.iterator();
                            while (it.hasNext()) {
                                genreGenreFromId = cuevanaEuProvider3.genreFromId(((Number) it.next()).intValue());
                                if (genreGenreFromId != null) {
                                    arrayList.add(genreGenreFromId);
                                }
                            }
                            return new Movie(str7, title6, overview7, release_date5, runtimeMinutes5, strNormalizeTrailerUrl5, null, rating6, str6, str8, null, null, arrayList, null, null, null, false, 126016, null);
                        }
                        title = movie2.getTitle();
                        if (c24.J(title)) {
                            title = fastApiSinglePost2.getTitle();
                        }
                        String str212 = title;
                        overview = movie2.getOverview();
                        if (overview == null) {
                            overview2 = fastApiSinglePost2.getOverview();
                        } else {
                            if (c24.J(overview)) {
                            }
                            if (overview2 == null) {
                                overview2 = fastApiSinglePost2.getOverview();
                            }
                        }
                        String str213 = overview2;
                        runtime = movie2.getRuntime();
                        if (runtime == null) {
                            runtime = cuevanaEuProvider3.parseRuntimeMinutes(fastApiSinglePost2.getRuntime());
                        }
                        Integer num5 = runtime;
                        trailer = movie2.getTrailer();
                        if (trailer == null) {
                            trailer = cuevanaEuProvider3.normalizeTrailerUrl(fastApiSinglePost2.getTrailer());
                        }
                        String str214 = trailer;
                        rating = movie2.getRating();
                        if (rating == null) {
                            rating = cuevanaEuProvider3.parseRating(fastApiSinglePost2);
                        }
                        Double d5 = rating;
                        poster2 = movie2.getPoster();
                        if (poster2 == null) {
                            str10 = str6;
                        } else {
                            str10 = poster2;
                        }
                        banner = movie2.getBanner();
                        if (banner == null) {
                            str11 = str8;
                        } else {
                            str11 = banner;
                        }
                        return Movie.copy$default(movie2, str7, str212, str213, null, num5, str214, null, d5, str10, str11, null, null, null, null, null, false, 64584, null);
                    }
                } else {
                    CuevanaEuService service5 = cuevanaEuProvider.getService();
                    String strQ7 = cd2.q(cuevanaEuProvider.getBaseUrl(), "/", str4, "/");
                    c01431.L$0 = cuevanaEuProvider;
                    c01431.L$1 = str4;
                    c01431.L$2 = null;
                    c01431.label = 3;
                    objG = service5.getPage(strQ7, c01431);
                    if (objG != tk0Var) {
                        str5 = str4;
                        cuevanaEuProvider2 = cuevanaEuProvider;
                        bx0Var = (bx0) objG;
                        c11VarB0 = bx0Var.b0("h1");
                        if (c11VarB0 != null) {
                            strD0 = c11VarB0.d0();
                        } else {
                            strD0 = null;
                        }
                        if (strD0 == null) {
                            strD0 = "";
                        }
                        c11VarB1 = bx0Var.b0("#player-wrapper");
                        if (c11VarB1 != null) {
                            c11VarB2 = bx0Var.b0("div[data-id]");
                            if (c11VarB2 != null) {
                                strH = c11VarB2.h("data-id");
                            } else {
                                strH = null;
                            }
                        } else {
                            c11VarB2 = bx0Var.b0("div[data-id]");
                            if (c11VarB2 != null) {
                                strH = c11VarB2.h("data-id");
                            } else {
                                strH = null;
                            }
                        }
                        if (strH == null) {
                        }
                        movie3 = null;
                        str15 = str5;
                        str16 = strD0;
                        if (movie3 != null) {
                            return movie3;
                        }
                        c11VarB3 = bx0Var.b0("div.entry p");
                        if (c11VarB3 != null) {
                            c11VarB4 = bx0Var.b0("div[data-read-more-text]");
                            if (c11VarB4 != null) {
                                strD1 = c11VarB4.d0();
                            } else {
                                strD1 = null;
                            }
                            if (strD1 == null) {
                                str17 = "";
                            } else {
                                str17 = strD1;
                            }
                        } else {
                            c11VarB4 = bx0Var.b0("div[data-read-more-text]");
                            if (c11VarB4 != null) {
                                strD1 = c11VarB4.d0();
                            } else {
                                strD1 = null;
                            }
                            if (strD1 == null) {
                                str17 = "";
                            } else {
                                str17 = strD1;
                            }
                        }
                        f11VarA0 = bx0Var.a0("div.flex.items-center.flex-wrap.gap-x-1 span");
                        xv1.e(f11VarA0, "select(...)");
                        size = f11VarA0.size();
                        i2 = i;
                        do {
                            if (i2 < size) {
                                obj = null;
                                break;
                            }
                            obj = f11VarA0.get(i2);
                            i2++;
                            strD3 = ((c11) obj).d0();
                            xv1.e(strD3, "text(...)");
                            patternCompile = Pattern.compile("\\d{4}");
                            xv1.e(patternCompile, "compile(...)");
                        } while (!patternCompile.matcher(strD3).matches());
                        c11Var = (c11) obj;
                        if (c11Var != null) {
                            strD2 = c11Var.d0();
                        } else {
                            strD2 = null;
                        }
                        c11VarB5 = bx0Var.b0("div.self-start figure img, div.Image img");
                        if (c11VarB5 != null) {
                            strH3 = c11VarB5.h("data-src");
                            if (strH3.length() == 0) {
                                strH3 = c11VarB5.h("src");
                            }
                            if (strH3 != null) {
                                strFixImageUrl3 = INSTANCE.fixImageUrl(strH3);
                            } else {
                                strFixImageUrl3 = null;
                            }
                        } else {
                            strFixImageUrl3 = null;
                        }
                        c11VarB6 = bx0Var.b0("figure.mask-to-l img, .backdrop img");
                        if (c11VarB6 != null) {
                            strH2 = c11VarB6.h("data-src");
                            if (strH2.length() == 0) {
                                strH2 = c11VarB6.h("src");
                            }
                            if (strH2 != null) {
                                strFixImageUrl4 = INSTANCE.fixImageUrl(strH2);
                            } else {
                                strFixImageUrl4 = null;
                            }
                        } else {
                            strFixImageUrl4 = null;
                        }
                        f11VarA1 = bx0Var.a0("a[href*='/genero/']");
                        xv1.e(f11VarA1, "select(...)");
                        arrayList2 = new ArrayList(kc0.B(f11VarA1, 10));
                        size2 = f11VarA1.size();
                        i3 = i;
                        while (i3 < size2) {
                            Object obj9 = f11VarA1.get(i3);
                            i3++;
                            c11 c11Var6 = (c11) obj9;
                            String strH8 = c11Var6.h("href");
                            xv1.e(strH8, "attr(...)");
                            String strF4 = c24.f0(strH8, "/genero/", strH8);
                            char[] cArr5 = new char[1];
                            cArr5[i] = c;
                            String strQ8 = c24.q0(strF4, cArr5);
                            String strD8 = c11Var6.d0();
                            xv1.e(strD8, "text(...)");
                            arrayList2.add(new Genre(strQ8, strD8, null, 4, null));
                        }
                        hashSet = new HashSet();
                        arrayList3 = new ArrayList();
                        size3 = arrayList2.size();
                        i4 = i;
                        while (i4 < size3) {
                            obj3 = arrayList2.get(i4);
                            i4++;
                            if (hashSet.add(((Genre) obj3).getId())) {
                                arrayList3.add(obj3);
                            }
                        }
                        f11VarA2 = bx0Var.a0("a[href*='/elenco/']");
                        xv1.e(f11VarA2, "select(...)");
                        arrayList4 = new ArrayList(kc0.B(f11VarA2, 10));
                        size4 = f11VarA2.size();
                        i5 = i;
                        while (i5 < size4) {
                            Object obj10 = f11VarA2.get(i5);
                            i5++;
                            c11 c11Var7 = (c11) obj10;
                            String strH9 = c11Var7.h("href");
                            xv1.e(strH9, "attr(...)");
                            String strF5 = c24.f0(strH9, "/elenco/", strH9);
                            char[] cArr6 = new char[1];
                            cArr6[i] = c;
                            String strQ9 = c24.q0(strF5, cArr6);
                            String strD9 = c11Var7.d0();
                            xv1.e(strD9, "text(...)");
                            arrayList4.add(new People(strQ9, strD9, null, null, null, null, null, null, 252, null));
                        }
                        hashSet2 = new HashSet();
                        arrayList5 = new ArrayList();
                        size5 = arrayList4.size();
                        i6 = i;
                        while (i6 < size5) {
                            obj2 = arrayList4.get(i6);
                            i6++;
                            if (hashSet2.add(((People) obj2).getName())) {
                                arrayList5.add(obj2);
                            }
                        }
                        return new Movie(str15, str16, str17, strD2, null, null, null, null, strFixImageUrl3, strFixImageUrl4, null, null, arrayList3, null, arrayList5, null, false, 109808, null);
                    }
                }
                return tk0Var;
            }
            fastApiSinglePost = (FastApiSinglePost) data;
            if (fastApiSinglePost != null) {
                poster = fastApiSinglePost.getPoster();
                if (poster != null) {
                    strFixImageUrl = cuevanaEuProvider.fixImageUrl(poster);
                } else {
                    strFixImageUrl = null;
                }
                backdrop = fastApiSinglePost.getBackdrop();
                if (backdrop != null) {
                    strFixImageUrl2 = cuevanaEuProvider.fixImageUrl(backdrop);
                } else {
                    strFixImageUrl2 = null;
                }
                TmdbUtils tmdbUtils6 = TmdbUtils.INSTANCE;
                original_title = fastApiSinglePost.getOriginal_title();
                if (original_title == null) {
                    original_title = fastApiSinglePost.getTitle();
                }
                numExtractYear = cuevanaEuProvider.extractYear(fastApiSinglePost.getRelease_date());
                if (numExtractYear == null) {
                    numExtractYear = (Integer) ic0.V(fastApiSinglePost.getYears());
                }
                String language7 = cuevanaEuProvider.getLanguage();
                c01431.L$0 = cuevanaEuProvider;
                c01431.L$1 = str4;
                c01431.L$2 = fastApiSinglePost;
                c01431.L$3 = strFixImageUrl;
                c01431.L$4 = strFixImageUrl2;
                c01431.label = 2;
                movie = tmdbUtils6.getMovie(original_title, numExtractYear, language7, c01431);
                if (movie != tk0Var) {
                    str6 = strFixImageUrl;
                    str7 = str4;
                    str8 = strFixImageUrl2;
                    fastApiSinglePost2 = fastApiSinglePost;
                    objG = movie;
                    cuevanaEuProvider3 = cuevanaEuProvider;
                    movie2 = (Movie) objG;
                    if (movie2 == null) {
                        String title7 = fastApiSinglePost2.getTitle();
                        String overview8 = fastApiSinglePost2.getOverview();
                        String release_date6 = fastApiSinglePost2.getRelease_date();
                        Integer runtimeMinutes6 = cuevanaEuProvider3.parseRuntimeMinutes(fastApiSinglePost2.getRuntime());
                        String strNormalizeTrailerUrl6 = cuevanaEuProvider3.normalizeTrailerUrl(fastApiSinglePost2.getTrailer());
                        Double rating7 = cuevanaEuProvider3.parseRating(fastApiSinglePost2);
                        List<Integer> genres6 = fastApiSinglePost2.getGenres();
                        arrayList = new ArrayList();
                        it = genres6.iterator();
                        while (it.hasNext()) {
                            genreGenreFromId = cuevanaEuProvider3.genreFromId(((Number) it.next()).intValue());
                            if (genreGenreFromId != null) {
                                arrayList.add(genreGenreFromId);
                            }
                        }
                        return new Movie(str7, title7, overview8, release_date6, runtimeMinutes6, strNormalizeTrailerUrl6, null, rating7, str6, str8, null, null, arrayList, null, null, null, false, 126016, null);
                    }
                    title = movie2.getTitle();
                    if (c24.J(title)) {
                        title = fastApiSinglePost2.getTitle();
                    }
                    String str215 = title;
                    overview = movie2.getOverview();
                    if (overview == null) {
                        overview2 = fastApiSinglePost2.getOverview();
                    } else {
                        if (c24.J(overview)) {
                        }
                        if (overview2 == null) {
                            overview2 = fastApiSinglePost2.getOverview();
                        }
                    }
                    String str216 = overview2;
                    runtime = movie2.getRuntime();
                    if (runtime == null) {
                        runtime = cuevanaEuProvider3.parseRuntimeMinutes(fastApiSinglePost2.getRuntime());
                    }
                    Integer num6 = runtime;
                    trailer = movie2.getTrailer();
                    if (trailer == null) {
                        trailer = cuevanaEuProvider3.normalizeTrailerUrl(fastApiSinglePost2.getTrailer());
                    }
                    String str217 = trailer;
                    rating = movie2.getRating();
                    if (rating == null) {
                        rating = cuevanaEuProvider3.parseRating(fastApiSinglePost2);
                    }
                    Double d6 = rating;
                    poster2 = movie2.getPoster();
                    if (poster2 == null) {
                        str10 = str6;
                    } else {
                        str10 = poster2;
                    }
                    banner = movie2.getBanner();
                    if (banner == null) {
                        str11 = str8;
                    } else {
                        str11 = banner;
                    }
                    return Movie.copy$default(movie2, str7, str215, str216, null, num6, str217, null, d6, str10, str11, null, null, null, null, null, false, 64584, null);
                }
            } else {
                CuevanaEuService service6 = cuevanaEuProvider.getService();
                String strQ10 = cd2.q(cuevanaEuProvider.getBaseUrl(), "/", str4, "/");
                c01431.L$0 = cuevanaEuProvider;
                c01431.L$1 = str4;
                c01431.L$2 = null;
                c01431.label = 3;
                objG = service6.getPage(strQ10, c01431);
                if (objG != tk0Var) {
                    str5 = str4;
                    cuevanaEuProvider2 = cuevanaEuProvider;
                    bx0Var = (bx0) objG;
                    c11VarB0 = bx0Var.b0("h1");
                    if (c11VarB0 != null) {
                        strD0 = c11VarB0.d0();
                    } else {
                        strD0 = null;
                    }
                    if (strD0 == null) {
                        strD0 = "";
                    }
                    c11VarB1 = bx0Var.b0("#player-wrapper");
                    if (c11VarB1 != null) {
                        c11VarB2 = bx0Var.b0("div[data-id]");
                        if (c11VarB2 != null) {
                            strH = c11VarB2.h("data-id");
                        } else {
                            strH = null;
                        }
                    } else {
                        c11VarB2 = bx0Var.b0("div[data-id]");
                        if (c11VarB2 != null) {
                            strH = c11VarB2.h("data-id");
                        } else {
                            strH = null;
                        }
                    }
                    if (strH == null) {
                    }
                    movie3 = null;
                }
            }
            return tk0Var;
        }
        if (i8 == 2) {
            String str30 = (String) c01431.L$4;
            String str31 = (String) c01431.L$3;
            fastApiSinglePost2 = (FastApiSinglePost) c01431.L$2;
            String str32 = (String) c01431.L$1;
            cuevanaEuProvider3 = (CuevanaEuProvider) c01431.L$0;
            o56.d(objG);
            str8 = str30;
            str6 = str31;
            str7 = str32;
            movie2 = (Movie) objG;
            if (movie2 == null) {
                String title8 = fastApiSinglePost2.getTitle();
                String overview9 = fastApiSinglePost2.getOverview();
                String release_date7 = fastApiSinglePost2.getRelease_date();
                Integer runtimeMinutes7 = cuevanaEuProvider3.parseRuntimeMinutes(fastApiSinglePost2.getRuntime());
                String strNormalizeTrailerUrl7 = cuevanaEuProvider3.normalizeTrailerUrl(fastApiSinglePost2.getTrailer());
                Double rating8 = cuevanaEuProvider3.parseRating(fastApiSinglePost2);
                List<Integer> genres7 = fastApiSinglePost2.getGenres();
                arrayList = new ArrayList();
                it = genres7.iterator();
                while (it.hasNext()) {
                    genreGenreFromId = cuevanaEuProvider3.genreFromId(((Number) it.next()).intValue());
                    if (genreGenreFromId != null) {
                        arrayList.add(genreGenreFromId);
                    }
                }
                return new Movie(str7, title8, overview9, release_date7, runtimeMinutes7, strNormalizeTrailerUrl7, null, rating8, str6, str8, null, null, arrayList, null, null, null, false, 126016, null);
            }
            title = movie2.getTitle();
            if (c24.J(title)) {
                title = fastApiSinglePost2.getTitle();
            }
            String str218 = title;
            overview = movie2.getOverview();
            if (overview == null) {
                overview2 = fastApiSinglePost2.getOverview();
            } else {
                overview2 = c24.J(overview) ? null : overview;
                if (overview2 == null) {
                    overview2 = fastApiSinglePost2.getOverview();
                }
            }
            String str219 = overview2;
            runtime = movie2.getRuntime();
            if (runtime == null) {
                runtime = cuevanaEuProvider3.parseRuntimeMinutes(fastApiSinglePost2.getRuntime());
            }
            Integer num7 = runtime;
            trailer = movie2.getTrailer();
            if (trailer == null) {
                trailer = cuevanaEuProvider3.normalizeTrailerUrl(fastApiSinglePost2.getTrailer());
            }
            String str2110 = trailer;
            rating = movie2.getRating();
            if (rating == null) {
                rating = cuevanaEuProvider3.parseRating(fastApiSinglePost2);
            }
            Double d7 = rating;
            poster2 = movie2.getPoster();
            if (poster2 == null) {
                str10 = str6;
            } else {
                str10 = poster2;
            }
            banner = movie2.getBanner();
            if (banner == null) {
                str11 = str8;
            } else {
                str11 = banner;
            }
            return Movie.copy$default(movie2, str7, str218, str219, null, num7, str2110, null, d7, str10, str11, null, null, null, null, null, false, 64584, null);
        }
        if (i8 == 3) {
            str5 = (String) c01431.L$1;
            cuevanaEuProvider2 = (CuevanaEuProvider) c01431.L$0;
            o56.d(objG);
            c = '/';
            i = 0;
            bx0Var = (bx0) objG;
            c11VarB0 = bx0Var.b0("h1");
            if (c11VarB0 != null) {
                strD0 = c11VarB0.d0();
            } else {
                strD0 = null;
            }
            if (strD0 == null) {
                strD0 = "";
            }
            c11VarB1 = bx0Var.b0("#player-wrapper");
            if (c11VarB1 != null || (strH = c11VarB1.h("data-id")) == null) {
                c11VarB2 = bx0Var.b0("div[data-id]");
                if (c11VarB2 != null) {
                    strH = c11VarB2.h("data-id");
                } else {
                    strH = null;
                }
            }
            if (strH == null && strH.length() != 0) {
                try {
                    TMDb3.Movies movies = TMDb3.Movies.INSTANCE;
                    int i9 = Integer.parseInt(strH);
                    List<? extends TMDb3.Params.AppendToResponse.Movie> listV = jc0.v(TMDb3.Params.AppendToResponse.Movie.CREDITS, TMDb3.Params.AppendToResponse.Movie.RECOMMENDATIONS, TMDb3.Params.AppendToResponse.Movie.VIDEOS, TMDb3.Params.AppendToResponse.Movie.EXTERNAL_IDS);
                    String language8 = cuevanaEuProvider2.getLanguage();
                    c01431.L$0 = str5;
                    c01431.L$1 = bx0Var;
                    c01431.L$2 = strD0;
                    c01431.label = 4;
                    Object objDetails = movies.details(i9, listV, language8, c01431);
                    if (objDetails != tk0Var) {
                        bx0Var2 = bx0Var;
                        str14 = str5;
                        objG = objDetails;
                        str13 = strD0;
                        TMDb3.Movie.Detail detail = (TMDb3.Movie.Detail) objG;
                        String title9 = detail.getTitle();
                        String overview10 = detail.getOverview();
                        String releaseDate = detail.getReleaseDate();
                        Integer runtime2 = detail.getRuntime();
                        videos = detail.getVideos();
                        if (videos != null) {
                            str18 = null;
                        } else {
                            str18 = null;
                        }
                        Double d8 = new Double(detail.getVoteAverage());
                        posterPath = detail.getPosterPath();
                        if (posterPath != null) {
                            original = TMDb3.INSTANCE.getOriginal(posterPath);
                        } else {
                            original = null;
                        }
                        backdropPath = detail.getBackdropPath();
                        if (backdropPath != null) {
                            original2 = TMDb3.INSTANCE.getOriginal(backdropPath);
                        } else {
                            original2 = null;
                        }
                        externalIds = detail.getExternalIds();
                        if (externalIds != null) {
                            imdbId = externalIds.getImdbId();
                        } else {
                            imdbId = null;
                        }
                        List<TMDb3.Genre> genres8 = detail.getGenres();
                        arrayList6 = new ArrayList(kc0.B(genres8, 10));
                        for (TMDb3.Genre genre : genres8) {
                            arrayList6.add(new Genre(String.valueOf(genre.getId()), genre.getName(), null, 4, null));
                        }
                        credits = detail.getCredits();
                        arrayList7 = j21.R;
                        if (credits != null) {
                            r34 = arrayList7;
                        } else {
                            r34 = arrayList7;
                        }
                        recommendations = detail.getRecommendations();
                        if (recommendations != null) {
                            arrayList7 = new ArrayList();
                            for (TMDb3.MultiItem multiItem : results) {
                                if (multiItem instanceof TMDb3.Movie) {
                                    String strValueOf = String.valueOf(((TMDb3.Movie) multiItem).getId());
                                    String title10 = ((TMDb3.Movie) multiItem).getTitle();
                                    posterPath3 = ((TMDb3.Movie) multiItem).getPosterPath();
                                    if (posterPath3 != null) {
                                        w501 = TMDb3.INSTANCE.getW500(posterPath3);
                                    } else {
                                        w501 = null;
                                    }
                                    tvShow = new Movie(strValueOf, title10, null, null, null, null, null, null, w501, null, null, null, null, null, null, null, false, 130812, null);
                                } else {
                                    if (multiItem instanceof TMDb3.Tv) {
                                        String strValueOf2 = String.valueOf(((TMDb3.Tv) multiItem).getId());
                                        String name2 = ((TMDb3.Tv) multiItem).getName();
                                        posterPath2 = ((TMDb3.Tv) multiItem).getPosterPath();
                                        if (posterPath2 != null) {
                                            w500 = TMDb3.INSTANCE.getW500(posterPath2);
                                        } else {
                                            w500 = null;
                                        }
                                        tvShow = new TvShow(strValueOf2, name2, null, null, null, null, null, null, w500, null, null, null, null, null, null, null, null, false, 261884, null);
                                    } else {
                                        obj4 = null;
                                    }
                                    if (obj4 != null) {
                                        arrayList7.add(obj4);
                                    }
                                }
                                obj4 = tvShow;
                                if (obj4 != null) {
                                    arrayList7.add(obj4);
                                }
                            }
                        }
                        movie3 = new Movie(str14, title9, overview10, releaseDate, runtime2, str18, null, d8, original, original2, imdbId, null, arrayList6, null, r34, arrayList7, false, 75840, null);
                        strD0 = str13;
                        str5 = str14;
                        bx0Var = bx0Var2;
                    }
                    return tk0Var;
                } catch (Exception unused2) {
                    bx0Var2 = bx0Var;
                    str12 = str5;
                    str13 = strD0;
                    strD0 = str13;
                    str5 = str12;
                    movie3 = null;
                    bx0Var = bx0Var2;
                    str15 = str5;
                    str16 = strD0;
                    if (movie3 != null) {
                        return movie3;
                    }
                    c11VarB3 = bx0Var.b0("div.entry p");
                    if (c11VarB3 != null) {
                        c11VarB4 = bx0Var.b0("div[data-read-more-text]");
                        if (c11VarB4 != null) {
                            strD1 = c11VarB4.d0();
                        } else {
                            strD1 = null;
                        }
                        if (strD1 == null) {
                            str17 = "";
                        } else {
                            str17 = strD1;
                        }
                    } else {
                        c11VarB4 = bx0Var.b0("div[data-read-more-text]");
                        if (c11VarB4 != null) {
                            strD1 = c11VarB4.d0();
                        } else {
                            strD1 = null;
                        }
                        if (strD1 == null) {
                            str17 = "";
                        } else {
                            str17 = strD1;
                        }
                    }
                    f11VarA0 = bx0Var.a0("div.flex.items-center.flex-wrap.gap-x-1 span");
                    xv1.e(f11VarA0, "select(...)");
                    size = f11VarA0.size();
                    i2 = i;
                    do {
                        if (i2 < size) {
                            obj = null;
                            break;
                        }
                        obj = f11VarA0.get(i2);
                        i2++;
                        strD3 = ((c11) obj).d0();
                        xv1.e(strD3, "text(...)");
                        patternCompile = Pattern.compile("\\d{4}");
                        xv1.e(patternCompile, "compile(...)");
                    } while (!patternCompile.matcher(strD3).matches());
                    c11Var = (c11) obj;
                    if (c11Var != null) {
                        strD2 = c11Var.d0();
                    } else {
                        strD2 = null;
                    }
                    c11VarB5 = bx0Var.b0("div.self-start figure img, div.Image img");
                    if (c11VarB5 != null) {
                        strH3 = c11VarB5.h("data-src");
                        if (strH3.length() == 0) {
                            strH3 = c11VarB5.h("src");
                        }
                        if (strH3 != null) {
                            strFixImageUrl3 = INSTANCE.fixImageUrl(strH3);
                        } else {
                            strFixImageUrl3 = null;
                        }
                    } else {
                        strFixImageUrl3 = null;
                    }
                    c11VarB6 = bx0Var.b0("figure.mask-to-l img, .backdrop img");
                    if (c11VarB6 != null) {
                        strH2 = c11VarB6.h("data-src");
                        if (strH2.length() == 0) {
                            strH2 = c11VarB6.h("src");
                        }
                        if (strH2 != null) {
                            strFixImageUrl4 = INSTANCE.fixImageUrl(strH2);
                        } else {
                            strFixImageUrl4 = null;
                        }
                    } else {
                        strFixImageUrl4 = null;
                    }
                    f11VarA1 = bx0Var.a0("a[href*='/genero/']");
                    xv1.e(f11VarA1, "select(...)");
                    arrayList2 = new ArrayList(kc0.B(f11VarA1, 10));
                    size2 = f11VarA1.size();
                    i3 = i;
                    while (i3 < size2) {
                        Object obj11 = f11VarA1.get(i3);
                        i3++;
                        c11 c11Var8 = (c11) obj11;
                        String strH10 = c11Var8.h("href");
                        xv1.e(strH10, "attr(...)");
                        String strF6 = c24.f0(strH10, "/genero/", strH10);
                        char[] cArr7 = new char[1];
                        cArr7[i] = c;
                        String strQ11 = c24.q0(strF6, cArr7);
                        String strD10 = c11Var8.d0();
                        xv1.e(strD10, "text(...)");
                        arrayList2.add(new Genre(strQ11, strD10, null, 4, null));
                    }
                    hashSet = new HashSet();
                    arrayList3 = new ArrayList();
                    size3 = arrayList2.size();
                    i4 = i;
                    while (i4 < size3) {
                        obj3 = arrayList2.get(i4);
                        i4++;
                        if (hashSet.add(((Genre) obj3).getId())) {
                            arrayList3.add(obj3);
                        }
                    }
                    f11VarA2 = bx0Var.a0("a[href*='/elenco/']");
                    xv1.e(f11VarA2, "select(...)");
                    arrayList4 = new ArrayList(kc0.B(f11VarA2, 10));
                    size4 = f11VarA2.size();
                    i5 = i;
                    while (i5 < size4) {
                        Object obj12 = f11VarA2.get(i5);
                        i5++;
                        c11 c11Var9 = (c11) obj12;
                        String strH11 = c11Var9.h("href");
                        xv1.e(strH11, "attr(...)");
                        String strF7 = c24.f0(strH11, "/elenco/", strH11);
                        char[] cArr8 = new char[1];
                        cArr8[i] = c;
                        String strQ12 = c24.q0(strF7, cArr8);
                        String strD11 = c11Var9.d0();
                        xv1.e(strD11, "text(...)");
                        arrayList4.add(new People(strQ12, strD11, null, null, null, null, null, null, 252, null));
                    }
                    hashSet2 = new HashSet();
                    arrayList5 = new ArrayList();
                    size5 = arrayList4.size();
                    i6 = i;
                    while (i6 < size5) {
                        obj2 = arrayList4.get(i6);
                        i6++;
                        if (hashSet2.add(((People) obj2).getName())) {
                            arrayList5.add(obj2);
                        }
                    }
                    return new Movie(str15, str16, str17, strD2, null, null, null, null, strFixImageUrl3, strFixImageUrl4, null, null, arrayList3, null, arrayList5, null, false, 109808, null);
                }
            }
            movie3 = null;
        } else {
            if (i8 != 4) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str13 = (String) c01431.L$2;
            bx0Var2 = (bx0) c01431.L$1;
            str12 = (String) c01431.L$0;
            try {
                o56.d(objG);
                str14 = str12;
                c = '/';
                i = 0;
                try {
                    TMDb3.Movie.Detail detail2 = (TMDb3.Movie.Detail) objG;
                    String title11 = detail2.getTitle();
                    String overview11 = detail2.getOverview();
                    String releaseDate2 = detail2.getReleaseDate();
                    Integer runtime3 = detail2.getRuntime();
                    videos = detail2.getVideos();
                    if (videos != null || (results2 = videos.getResults()) == null) {
                        str18 = null;
                    } else {
                        Iterator it2 = ic0.o0(new Comparator() { // from class: com.streamflixreborn.streamflix.providers.CuevanaEuProvider$getMovie$lambda$24$$inlined$sortedBy$1
                            /* JADX WARN: Multi-variable type inference failed */
                            @Override // java.util.Comparator
                            public final int compare(T t, T t2) {
                                String publishedAt = ((TMDb3.Video) t).getPublishedAt();
                                if (publishedAt == null) {
                                    publishedAt = "";
                                }
                                String publishedAt2 = ((TMDb3.Video) t2).getPublishedAt();
                                return d76.b(publishedAt, publishedAt2 != null ? publishedAt2 : "");
                            }
                        }, results2).iterator();
                        do {
                            if (!it2.hasNext()) {
                                next = null;
                                break;
                            }
                            next = it2.next();
                        } while (((TMDb3.Video) next).getSite() != TMDb3.Video.VideoSite.YOUTUBE);
                        TMDb3.Video video = (TMDb3.Video) next;
                        if (video != null) {
                            str18 = "https://www.youtube.com/watch?v=" + video.getKey();
                        } else {
                            str18 = null;
                        }
                    }
                    Double d9 = new Double(detail2.getVoteAverage());
                    posterPath = detail2.getPosterPath();
                    if (posterPath != null) {
                        original = TMDb3.INSTANCE.getOriginal(posterPath);
                    } else {
                        original = null;
                    }
                    backdropPath = detail2.getBackdropPath();
                    if (backdropPath != null) {
                        original2 = TMDb3.INSTANCE.getOriginal(backdropPath);
                    } else {
                        original2 = null;
                    }
                    externalIds = detail2.getExternalIds();
                    if (externalIds != null) {
                        imdbId = externalIds.getImdbId();
                    } else {
                        imdbId = null;
                    }
                    List<TMDb3.Genre> genres9 = detail2.getGenres();
                    arrayList6 = new ArrayList(kc0.B(genres9, 10));
                    while (r5.hasNext()) {
                        arrayList6.add(new Genre(String.valueOf(genre.getId()), genre.getName(), null, 4, null));
                    }
                    credits = detail2.getCredits();
                    arrayList7 = j21.R;
                    if (credits != null || (cast = credits.getCast()) == null) {
                        r34 = arrayList7;
                    } else {
                        ArrayList arrayList8 = new ArrayList(kc0.B(cast, 10));
                        for (TMDb3.Cast cast2 : cast) {
                            String strValueOf3 = String.valueOf(cast2.getId());
                            String name3 = cast2.getName();
                            String profilePath = cast2.getProfilePath();
                            arrayList8.add(new People(strValueOf3, name3, profilePath != null ? TMDb3.INSTANCE.getW500(profilePath) : null, null, null, null, null, null, 248, null));
                        }
                        r34 = arrayList8;
                    }
                    recommendations = detail2.getRecommendations();
                    if (recommendations != null && (results = recommendations.getResults()) != null) {
                        arrayList7 = new ArrayList();
                        while (r0.hasNext()) {
                            if (multiItem instanceof TMDb3.Movie) {
                                String strValueOf4 = String.valueOf(((TMDb3.Movie) multiItem).getId());
                                String title12 = ((TMDb3.Movie) multiItem).getTitle();
                                posterPath3 = ((TMDb3.Movie) multiItem).getPosterPath();
                                if (posterPath3 != null) {
                                    w501 = TMDb3.INSTANCE.getW500(posterPath3);
                                } else {
                                    w501 = null;
                                }
                                tvShow = new Movie(strValueOf4, title12, null, null, null, null, null, null, w501, null, null, null, null, null, null, null, false, 130812, null);
                            } else {
                                if (multiItem instanceof TMDb3.Tv) {
                                    String strValueOf5 = String.valueOf(((TMDb3.Tv) multiItem).getId());
                                    String name4 = ((TMDb3.Tv) multiItem).getName();
                                    posterPath2 = ((TMDb3.Tv) multiItem).getPosterPath();
                                    if (posterPath2 != null) {
                                        w500 = TMDb3.INSTANCE.getW500(posterPath2);
                                    } else {
                                        w500 = null;
                                    }
                                    tvShow = new TvShow(strValueOf5, name4, null, null, null, null, null, null, w500, null, null, null, null, null, null, null, null, false, 261884, null);
                                } else {
                                    obj4 = null;
                                }
                                if (obj4 != null) {
                                    arrayList7.add(obj4);
                                }
                            }
                            obj4 = tvShow;
                            if (obj4 != null) {
                                arrayList7.add(obj4);
                            }
                        }
                    }
                    movie3 = new Movie(str14, title11, overview11, releaseDate2, runtime3, str18, null, d9, original, original2, imdbId, null, arrayList6, null, r34, arrayList7, false, 75840, null);
                    strD0 = str13;
                    str5 = str14;
                } catch (Exception unused3) {
                    str12 = str14;
                    strD0 = str13;
                    str5 = str12;
                    movie3 = null;
                }
            } catch (Exception unused4) {
                c = '/';
                i = 0;
                strD0 = str13;
                str5 = str12;
                movie3 = null;
                bx0Var = bx0Var2;
                str15 = str5;
                str16 = strD0;
                if (movie3 != null) {
                    return movie3;
                }
                c11VarB3 = bx0Var.b0("div.entry p");
                if (c11VarB3 != null) {
                    c11VarB4 = bx0Var.b0("div[data-read-more-text]");
                    if (c11VarB4 != null) {
                        strD1 = c11VarB4.d0();
                    } else {
                        strD1 = null;
                    }
                    if (strD1 == null) {
                        str17 = "";
                    } else {
                        str17 = strD1;
                    }
                } else {
                    c11VarB4 = bx0Var.b0("div[data-read-more-text]");
                    if (c11VarB4 != null) {
                        strD1 = c11VarB4.d0();
                    } else {
                        strD1 = null;
                    }
                    if (strD1 == null) {
                        str17 = "";
                    } else {
                        str17 = strD1;
                    }
                }
                f11VarA0 = bx0Var.a0("div.flex.items-center.flex-wrap.gap-x-1 span");
                xv1.e(f11VarA0, "select(...)");
                size = f11VarA0.size();
                i2 = i;
                do {
                    if (i2 < size) {
                        obj = null;
                        break;
                    }
                    obj = f11VarA0.get(i2);
                    i2++;
                    strD3 = ((c11) obj).d0();
                    xv1.e(strD3, "text(...)");
                    patternCompile = Pattern.compile("\\d{4}");
                    xv1.e(patternCompile, "compile(...)");
                } while (!patternCompile.matcher(strD3).matches());
                c11Var = (c11) obj;
                if (c11Var != null) {
                    strD2 = c11Var.d0();
                } else {
                    strD2 = null;
                }
                c11VarB5 = bx0Var.b0("div.self-start figure img, div.Image img");
                if (c11VarB5 != null) {
                    strH3 = c11VarB5.h("data-src");
                    if (strH3.length() == 0) {
                        strH3 = c11VarB5.h("src");
                    }
                    if (strH3 != null) {
                        strFixImageUrl3 = INSTANCE.fixImageUrl(strH3);
                    } else {
                        strFixImageUrl3 = null;
                    }
                } else {
                    strFixImageUrl3 = null;
                }
                c11VarB6 = bx0Var.b0("figure.mask-to-l img, .backdrop img");
                if (c11VarB6 != null) {
                    strH2 = c11VarB6.h("data-src");
                    if (strH2.length() == 0) {
                        strH2 = c11VarB6.h("src");
                    }
                    if (strH2 != null) {
                        strFixImageUrl4 = INSTANCE.fixImageUrl(strH2);
                    } else {
                        strFixImageUrl4 = null;
                    }
                } else {
                    strFixImageUrl4 = null;
                }
                f11VarA1 = bx0Var.a0("a[href*='/genero/']");
                xv1.e(f11VarA1, "select(...)");
                arrayList2 = new ArrayList(kc0.B(f11VarA1, 10));
                size2 = f11VarA1.size();
                i3 = i;
                while (i3 < size2) {
                    Object obj13 = f11VarA1.get(i3);
                    i3++;
                    c11 c11Var10 = (c11) obj13;
                    String strH12 = c11Var10.h("href");
                    xv1.e(strH12, "attr(...)");
                    String strF8 = c24.f0(strH12, "/genero/", strH12);
                    char[] cArr9 = new char[1];
                    cArr9[i] = c;
                    String strQ13 = c24.q0(strF8, cArr9);
                    String strD12 = c11Var10.d0();
                    xv1.e(strD12, "text(...)");
                    arrayList2.add(new Genre(strQ13, strD12, null, 4, null));
                }
                hashSet = new HashSet();
                arrayList3 = new ArrayList();
                size3 = arrayList2.size();
                i4 = i;
                while (i4 < size3) {
                    obj3 = arrayList2.get(i4);
                    i4++;
                    if (hashSet.add(((Genre) obj3).getId())) {
                        arrayList3.add(obj3);
                    }
                }
                f11VarA2 = bx0Var.a0("a[href*='/elenco/']");
                xv1.e(f11VarA2, "select(...)");
                arrayList4 = new ArrayList(kc0.B(f11VarA2, 10));
                size4 = f11VarA2.size();
                i5 = i;
                while (i5 < size4) {
                    Object obj14 = f11VarA2.get(i5);
                    i5++;
                    c11 c11Var11 = (c11) obj14;
                    String strH13 = c11Var11.h("href");
                    xv1.e(strH13, "attr(...)");
                    String strF9 = c24.f0(strH13, "/elenco/", strH13);
                    char[] cArr10 = new char[1];
                    cArr10[i] = c;
                    String strQ14 = c24.q0(strF9, cArr10);
                    String strD13 = c11Var11.d0();
                    xv1.e(strD13, "text(...)");
                    arrayList4.add(new People(strQ14, strD13, null, null, null, null, null, null, 252, null));
                }
                hashSet2 = new HashSet();
                arrayList5 = new ArrayList();
                size5 = arrayList4.size();
                i6 = i;
                while (i6 < size5) {
                    obj2 = arrayList4.get(i6);
                    i6++;
                    if (hashSet2.add(((People) obj2).getName())) {
                        arrayList5.add(obj2);
                    }
                }
                return new Movie(str15, str16, str17, strD2, null, null, null, null, strFixImageUrl3, strFixImageUrl4, null, null, arrayList3, null, arrayList5, null, false, 109808, null);
            }
            bx0Var = bx0Var2;
        }
        str15 = str5;
        str16 = strD0;
        if (movie3 != null) {
            return movie3;
        }
        c11VarB3 = bx0Var.b0("div.entry p");
        if (c11VarB3 != null || (strD1 = c11VarB3.d0()) == null) {
            c11VarB4 = bx0Var.b0("div[data-read-more-text]");
            if (c11VarB4 != null) {
                strD1 = c11VarB4.d0();
            } else {
                strD1 = null;
            }
            if (strD1 == null) {
                str17 = "";
            } else {
                str17 = strD1;
            }
        } else {
            str17 = strD1;
        }
        f11VarA0 = bx0Var.a0("div.flex.items-center.flex-wrap.gap-x-1 span");
        xv1.e(f11VarA0, "select(...)");
        size = f11VarA0.size();
        i2 = i;
        do {
            if (i2 < size) {
                obj = null;
                break;
            }
            obj = f11VarA0.get(i2);
            i2++;
            strD3 = ((c11) obj).d0();
            xv1.e(strD3, "text(...)");
            patternCompile = Pattern.compile("\\d{4}");
            xv1.e(patternCompile, "compile(...)");
        } while (!patternCompile.matcher(strD3).matches());
        c11Var = (c11) obj;
        if (c11Var != null) {
            strD2 = c11Var.d0();
        } else {
            strD2 = null;
        }
        c11VarB5 = bx0Var.b0("div.self-start figure img, div.Image img");
        if (c11VarB5 != null) {
            strH3 = c11VarB5.h("data-src");
            if (strH3.length() == 0) {
                strH3 = c11VarB5.h("src");
            }
            if (strH3 != null) {
                strFixImageUrl3 = INSTANCE.fixImageUrl(strH3);
            } else {
                strFixImageUrl3 = null;
            }
        } else {
            strFixImageUrl3 = null;
        }
        c11VarB6 = bx0Var.b0("figure.mask-to-l img, .backdrop img");
        if (c11VarB6 != null) {
            strH2 = c11VarB6.h("data-src");
            if (strH2.length() == 0) {
                strH2 = c11VarB6.h("src");
            }
            if (strH2 != null) {
                strFixImageUrl4 = INSTANCE.fixImageUrl(strH2);
            } else {
                strFixImageUrl4 = null;
            }
        } else {
            strFixImageUrl4 = null;
        }
        f11VarA1 = bx0Var.a0("a[href*='/genero/']");
        xv1.e(f11VarA1, "select(...)");
        arrayList2 = new ArrayList(kc0.B(f11VarA1, 10));
        size2 = f11VarA1.size();
        i3 = i;
        while (i3 < size2) {
            Object obj15 = f11VarA1.get(i3);
            i3++;
            c11 c11Var12 = (c11) obj15;
            String strH14 = c11Var12.h("href");
            xv1.e(strH14, "attr(...)");
            String strF10 = c24.f0(strH14, "/genero/", strH14);
            char[] cArr11 = new char[1];
            cArr11[i] = c;
            String strQ15 = c24.q0(strF10, cArr11);
            String strD14 = c11Var12.d0();
            xv1.e(strD14, "text(...)");
            arrayList2.add(new Genre(strQ15, strD14, null, 4, null));
        }
        hashSet = new HashSet();
        arrayList3 = new ArrayList();
        size3 = arrayList2.size();
        i4 = i;
        while (i4 < size3) {
            obj3 = arrayList2.get(i4);
            i4++;
            if (hashSet.add(((Genre) obj3).getId())) {
                arrayList3.add(obj3);
            }
        }
        f11VarA2 = bx0Var.a0("a[href*='/elenco/']");
        xv1.e(f11VarA2, "select(...)");
        arrayList4 = new ArrayList(kc0.B(f11VarA2, 10));
        size4 = f11VarA2.size();
        i5 = i;
        while (i5 < size4) {
            Object obj16 = f11VarA2.get(i5);
            i5++;
            c11 c11Var13 = (c11) obj16;
            String strH15 = c11Var13.h("href");
            xv1.e(strH15, "attr(...)");
            String strF11 = c24.f0(strH15, "/elenco/", strH15);
            char[] cArr12 = new char[1];
            cArr12[i] = c;
            String strQ16 = c24.q0(strF11, cArr12);
            String strD15 = c11Var13.d0();
            xv1.e(strD15, "text(...)");
            arrayList4.add(new People(strQ16, strD15, null, null, null, null, null, null, 252, null));
        }
        hashSet2 = new HashSet();
        arrayList5 = new ArrayList();
        size5 = arrayList4.size();
        i6 = i;
        while (i6 < size5) {
            obj2 = arrayList4.get(i6);
            i6++;
            if (hashSet2.add(((People) obj2).getName())) {
                arrayList5.add(obj2);
            }
        }
        return new Movie(str15, str16, str17, strD2, null, null, null, null, strFixImageUrl3, strFixImageUrl4, null, null, arrayList3, null, arrayList5, null, false, 109808, null);
    }

    /* JADX WARN: Code duplicated, block: B:52:0x015a  */
    /* JADX WARN: Code duplicated, block: B:58:0x0171  */
    /* JADX WARN: Code duplicated, block: B:60:0x0174 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:63:0x0179 A[Catch: Exception -> 0x01f4, TRY_ENTER, TryCatch #2 {Exception -> 0x01f4, blocks: (B:12:0x0029, B:72:0x01f1, B:63:0x0179, B:64:0x018a, B:67:0x01a9, B:69:0x01da, B:68:0x01bf, B:65:0x018f), top: B:80:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:65:0x018f A[Catch: Exception -> 0x01f4, TryCatch #2 {Exception -> 0x01f4, blocks: (B:12:0x0029, B:72:0x01f1, B:63:0x0179, B:64:0x018a, B:67:0x01a9, B:69:0x01da, B:68:0x01bf, B:65:0x018f), top: B:80:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:67:0x01a9 A[Catch: Exception -> 0x01f4, TryCatch #2 {Exception -> 0x01f4, blocks: (B:12:0x0029, B:72:0x01f1, B:63:0x0179, B:64:0x018a, B:67:0x01a9, B:69:0x01da, B:68:0x01bf, B:65:0x018f), top: B:80:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:68:0x01bf A[Catch: Exception -> 0x01f4, TryCatch #2 {Exception -> 0x01f4, blocks: (B:12:0x0029, B:72:0x01f1, B:63:0x0179, B:64:0x018a, B:67:0x01a9, B:69:0x01da, B:68:0x01bf, B:65:0x018f), top: B:80:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Code duplicated, block: B:85:0x0166 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:87:0x0154 A[SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x01ee, code lost:
    
        if (r15 == r2) goto L71;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:67:0x01a9, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:68:0x01bf, please report this as an issue */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object getMovies(int r14, defpackage.qj0<? super java.util.List<com.streamflixreborn.streamflix.models.Movie>> r15) {
        /*
            Method dump skipped, instruction units count: 503
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.streamflixreborn.streamflix.providers.CuevanaEuProvider.getMovies(int, qj0):java.lang.Object");
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public String getName() {
        return name;
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getPeople(String str, int i, qj0<? super People> qj0Var) throws Exception {
        throw new Exception("Esta funzione non è disponibile nel provider Cuevana 3.");
    }

    /* JADX WARN: Code duplicated, block: B:107:0x0267  */
    /* JADX WARN: Code duplicated, block: B:108:0x0269 A[Catch: Exception -> 0x0287, TRY_LEAVE, TryCatch #19 {Exception -> 0x0287, blocks: (B:105:0x0263, B:108:0x0269), top: B:280:0x0263 }] */
    /* JADX WARN: Code duplicated, block: B:120:0x02b3 A[Catch: Exception -> 0x02c3, TryCatch #22 {Exception -> 0x02c3, blocks: (B:225:0x0619, B:228:0x061e, B:229:0x0631, B:231:0x0637, B:232:0x0653, B:234:0x0665, B:236:0x0678, B:224:0x05fc, B:179:0x04e3, B:181:0x04e7, B:183:0x04ed, B:184:0x04f1, B:186:0x04f7, B:188:0x050f, B:192:0x051e, B:196:0x0527, B:200:0x0536, B:178:0x04c5, B:152:0x03d3, B:154:0x03d7, B:151:0x03b5, B:118:0x02af, B:120:0x02b3, B:122:0x02b9, B:127:0x02c9, B:116:0x0291, B:239:0x067f, B:240:0x0686), top: B:285:0x003a }] */
    /* JADX WARN: Code duplicated, block: B:125:0x02c6  */
    /* JADX WARN: Code duplicated, block: B:127:0x02c9 A[Catch: Exception -> 0x02c3, TRY_LEAVE, TryCatch #22 {Exception -> 0x02c3, blocks: (B:225:0x0619, B:228:0x061e, B:229:0x0631, B:231:0x0637, B:232:0x0653, B:234:0x0665, B:236:0x0678, B:224:0x05fc, B:179:0x04e3, B:181:0x04e7, B:183:0x04ed, B:184:0x04f1, B:186:0x04f7, B:188:0x050f, B:192:0x051e, B:196:0x0527, B:200:0x0536, B:178:0x04c5, B:152:0x03d3, B:154:0x03d7, B:151:0x03b5, B:118:0x02af, B:120:0x02b3, B:122:0x02b9, B:127:0x02c9, B:116:0x0291, B:239:0x067f, B:240:0x0686), top: B:285:0x003a }] */
    /* JADX WARN: Code duplicated, block: B:133:0x0331  */
    /* JADX WARN: Code duplicated, block: B:135:0x0336 A[Catch: Exception -> 0x036a, TRY_ENTER, TryCatch #4 {Exception -> 0x036a, blocks: (B:128:0x030a, B:129:0x0320, B:135:0x0336, B:136:0x034e, B:138:0x0354, B:141:0x036f), top: B:252:0x030a }] */
    /* JADX WARN: Code duplicated, block: B:138:0x0354 A[Catch: Exception -> 0x036a, LOOP:5: B:136:0x034e->B:138:0x0354, LOOP_END, TryCatch #4 {Exception -> 0x036a, blocks: (B:128:0x030a, B:129:0x0320, B:135:0x0336, B:136:0x034e, B:138:0x0354, B:141:0x036f), top: B:252:0x030a }] */
    /* JADX WARN: Code duplicated, block: B:144:0x038e  */
    /* JADX WARN: Code duplicated, block: B:147:0x0395  */
    /* JADX WARN: Code duplicated, block: B:148:0x0396 A[Catch: Exception -> 0x03b4, TRY_LEAVE, TryCatch #12 {Exception -> 0x03b4, blocks: (B:145:0x0391, B:148:0x0396), top: B:268:0x0391 }] */
    /* JADX WARN: Code duplicated, block: B:154:0x03d7 A[Catch: Exception -> 0x02c3, TRY_LEAVE, TryCatch #22 {Exception -> 0x02c3, blocks: (B:225:0x0619, B:228:0x061e, B:229:0x0631, B:231:0x0637, B:232:0x0653, B:234:0x0665, B:236:0x0678, B:224:0x05fc, B:179:0x04e3, B:181:0x04e7, B:183:0x04ed, B:184:0x04f1, B:186:0x04f7, B:188:0x050f, B:192:0x051e, B:196:0x0527, B:200:0x0536, B:178:0x04c5, B:152:0x03d3, B:154:0x03d7, B:151:0x03b5, B:118:0x02af, B:120:0x02b3, B:122:0x02b9, B:127:0x02c9, B:116:0x0291, B:239:0x067f, B:240:0x0686), top: B:285:0x003a }] */
    /* JADX WARN: Code duplicated, block: B:160:0x0441  */
    /* JADX WARN: Code duplicated, block: B:161:0x0444 A[Catch: Exception -> 0x0478, TRY_ENTER, TryCatch #7 {Exception -> 0x0478, blocks: (B:155:0x041a, B:156:0x0430, B:161:0x0444, B:162:0x045c, B:164:0x0462, B:167:0x047c), top: B:258:0x041a }] */
    /* JADX WARN: Code duplicated, block: B:164:0x0462 A[Catch: Exception -> 0x0478, LOOP:4: B:162:0x045c->B:164:0x0462, LOOP_END, TryCatch #7 {Exception -> 0x0478, blocks: (B:155:0x041a, B:156:0x0430, B:161:0x0444, B:162:0x045c, B:164:0x0462, B:167:0x047c), top: B:258:0x041a }] */
    /* JADX WARN: Code duplicated, block: B:170:0x049b  */
    /* JADX WARN: Code duplicated, block: B:173:0x04a1  */
    /* JADX WARN: Code duplicated, block: B:175:0x04a5 A[Catch: Exception -> 0x04c4, TRY_LEAVE, TryCatch #20 {Exception -> 0x04c4, blocks: (B:171:0x049d, B:175:0x04a5), top: B:282:0x049d }] */
    /* JADX WARN: Code duplicated, block: B:181:0x04e7 A[Catch: Exception -> 0x02c3, TryCatch #22 {Exception -> 0x02c3, blocks: (B:225:0x0619, B:228:0x061e, B:229:0x0631, B:231:0x0637, B:232:0x0653, B:234:0x0665, B:236:0x0678, B:224:0x05fc, B:179:0x04e3, B:181:0x04e7, B:183:0x04ed, B:184:0x04f1, B:186:0x04f7, B:188:0x050f, B:192:0x051e, B:196:0x0527, B:200:0x0536, B:178:0x04c5, B:152:0x03d3, B:154:0x03d7, B:151:0x03b5, B:118:0x02af, B:120:0x02b3, B:122:0x02b9, B:127:0x02c9, B:116:0x0291, B:239:0x067f, B:240:0x0686), top: B:285:0x003a }] */
    /* JADX WARN: Code duplicated, block: B:194:0x0523 A[PHI: r13 r18
  0x0523: PHI (r13v17 com.streamflixreborn.streamflix.providers.CuevanaEuProvider) = 
  (r13v13 com.streamflixreborn.streamflix.providers.CuevanaEuProvider)
  (r13v19 com.streamflixreborn.streamflix.providers.CuevanaEuProvider)
  (r13v19 com.streamflixreborn.streamflix.providers.CuevanaEuProvider)
 binds: [B:153:0x03d5, B:180:0x04e5, B:182:0x04eb] A[DONT_GENERATE, DONT_INLINE]
  0x0523: PHI (r18v22 j21) = (r18v17 j21), (r18v26 j21), (r18v26 j21) binds: [B:153:0x03d5, B:180:0x04e5, B:182:0x04eb] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:196:0x0527 A[Catch: Exception -> 0x02c3, TryCatch #22 {Exception -> 0x02c3, blocks: (B:225:0x0619, B:228:0x061e, B:229:0x0631, B:231:0x0637, B:232:0x0653, B:234:0x0665, B:236:0x0678, B:224:0x05fc, B:179:0x04e3, B:181:0x04e7, B:183:0x04ed, B:184:0x04f1, B:186:0x04f7, B:188:0x050f, B:192:0x051e, B:196:0x0527, B:200:0x0536, B:178:0x04c5, B:152:0x03d3, B:154:0x03d7, B:151:0x03b5, B:118:0x02af, B:120:0x02b3, B:122:0x02b9, B:127:0x02c9, B:116:0x0291, B:239:0x067f, B:240:0x0686), top: B:285:0x003a }] */
    /* JADX WARN: Code duplicated, block: B:197:0x0531  */
    /* JADX WARN: Code duplicated, block: B:198:0x0533 A[PHI: r1 r5 r18
  0x0533: PHI (r1v48 java.lang.Integer) = (r1v6 java.lang.Integer), (r1v49 java.lang.Integer) binds: [B:126:0x02c7, B:196:0x0527] A[DONT_GENERATE, DONT_INLINE]
  0x0533: PHI (r5v55 com.streamflixreborn.streamflix.providers.CuevanaEuProvider) = 
  (r5v21 com.streamflixreborn.streamflix.providers.CuevanaEuProvider)
  (r5v56 com.streamflixreborn.streamflix.providers.CuevanaEuProvider)
 binds: [B:126:0x02c7, B:196:0x0527] A[DONT_GENERATE, DONT_INLINE]
  0x0533: PHI (r18v24 j21) = (r18v13 j21), (r18v25 j21) binds: [B:126:0x02c7, B:196:0x0527] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:200:0x0536 A[Catch: Exception -> 0x02c3, TRY_LEAVE, TryCatch #22 {Exception -> 0x02c3, blocks: (B:225:0x0619, B:228:0x061e, B:229:0x0631, B:231:0x0637, B:232:0x0653, B:234:0x0665, B:236:0x0678, B:224:0x05fc, B:179:0x04e3, B:181:0x04e7, B:183:0x04ed, B:184:0x04f1, B:186:0x04f7, B:188:0x050f, B:192:0x051e, B:196:0x0527, B:200:0x0536, B:178:0x04c5, B:152:0x03d3, B:154:0x03d7, B:151:0x03b5, B:118:0x02af, B:120:0x02b3, B:122:0x02b9, B:127:0x02c9, B:116:0x0291, B:239:0x067f, B:240:0x0686), top: B:285:0x003a }] */
    /* JADX WARN: Code duplicated, block: B:206:0x057f  */
    /* JADX WARN: Code duplicated, block: B:207:0x0582 A[Catch: Exception -> 0x05b6, TRY_ENTER, TryCatch #10 {Exception -> 0x05b6, blocks: (B:201:0x0558, B:202:0x056e, B:207:0x0582, B:208:0x059a, B:210:0x05a0, B:213:0x05b9), top: B:264:0x0558 }] */
    /* JADX WARN: Code duplicated, block: B:210:0x05a0 A[Catch: Exception -> 0x05b6, LOOP:3: B:208:0x059a->B:210:0x05a0, LOOP_END, TryCatch #10 {Exception -> 0x05b6, blocks: (B:201:0x0558, B:202:0x056e, B:207:0x0582, B:208:0x059a, B:210:0x05a0, B:213:0x05b9), top: B:264:0x0558 }] */
    /* JADX WARN: Code duplicated, block: B:227:0x061d  */
    /* JADX WARN: Code duplicated, block: B:228:0x061e A[Catch: Exception -> 0x02c3, TryCatch #22 {Exception -> 0x02c3, blocks: (B:225:0x0619, B:228:0x061e, B:229:0x0631, B:231:0x0637, B:232:0x0653, B:234:0x0665, B:236:0x0678, B:224:0x05fc, B:179:0x04e3, B:181:0x04e7, B:183:0x04ed, B:184:0x04f1, B:186:0x04f7, B:188:0x050f, B:192:0x051e, B:196:0x0527, B:200:0x0536, B:178:0x04c5, B:152:0x03d3, B:154:0x03d7, B:151:0x03b5, B:118:0x02af, B:120:0x02b3, B:122:0x02b9, B:127:0x02c9, B:116:0x0291, B:239:0x067f, B:240:0x0686), top: B:285:0x003a }] */
    /* JADX WARN: Code duplicated, block: B:231:0x0637 A[Catch: Exception -> 0x02c3, LOOP:0: B:229:0x0631->B:231:0x0637, LOOP_END, TryCatch #22 {Exception -> 0x02c3, blocks: (B:225:0x0619, B:228:0x061e, B:229:0x0631, B:231:0x0637, B:232:0x0653, B:234:0x0665, B:236:0x0678, B:224:0x05fc, B:179:0x04e3, B:181:0x04e7, B:183:0x04ed, B:184:0x04f1, B:186:0x04f7, B:188:0x050f, B:192:0x051e, B:196:0x0527, B:200:0x0536, B:178:0x04c5, B:152:0x03d3, B:154:0x03d7, B:151:0x03b5, B:118:0x02af, B:120:0x02b3, B:122:0x02b9, B:127:0x02c9, B:116:0x0291, B:239:0x067f, B:240:0x0686), top: B:285:0x003a }] */
    /* JADX WARN: Code duplicated, block: B:234:0x0665 A[Catch: Exception -> 0x02c3, TryCatch #22 {Exception -> 0x02c3, blocks: (B:225:0x0619, B:228:0x061e, B:229:0x0631, B:231:0x0637, B:232:0x0653, B:234:0x0665, B:236:0x0678, B:224:0x05fc, B:179:0x04e3, B:181:0x04e7, B:183:0x04ed, B:184:0x04f1, B:186:0x04f7, B:188:0x050f, B:192:0x051e, B:196:0x0527, B:200:0x0536, B:178:0x04c5, B:152:0x03d3, B:154:0x03d7, B:151:0x03b5, B:118:0x02af, B:120:0x02b3, B:122:0x02b9, B:127:0x02c9, B:116:0x0291, B:239:0x067f, B:240:0x0686), top: B:285:0x003a }] */
    /* JADX WARN: Code duplicated, block: B:290:0x0678 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:292:0x0663 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:69:0x016b  */
    /* JADX WARN: Code duplicated, block: B:70:0x016c A[Catch: Exception -> 0x00c7, TRY_LEAVE, TryCatch #18 {Exception -> 0x00c7, blocks: (B:42:0x00c2, B:67:0x0167, B:70:0x016c), top: B:278:0x00c2 }] */
    /* JADX WARN: Code duplicated, block: B:75:0x01ac A[Catch: Exception -> 0x01bd, TryCatch #15 {Exception -> 0x01bd, blocks: (B:73:0x01a8, B:75:0x01ac, B:72:0x018a, B:47:0x00cd, B:49:0x00d1, B:81:0x01c1, B:83:0x01c5), top: B:273:0x00cd }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code duplicated, block: B:80:0x01bf  */
    /* JADX WARN: Code restructure failed: missing block: B:216:0x05d4, code lost:
    
        if (r0 == r4) goto L217;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:127:0x02c9, please report this as an issue */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object getServers(java.lang.String r20, com.streamflixreborn.streamflix.models.Video.Type r21, defpackage.qj0<? super java.util.List<com.streamflixreborn.streamflix.models.Video.Server>> r22) {
        /*
            Method dump skipped, instruction units count: 1695
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.streamflixreborn.streamflix.providers.CuevanaEuProvider.getServers(java.lang.String, com.streamflixreborn.streamflix.models.Video$Type, qj0):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:101:0x028a  */
    /* JADX WARN: Code duplicated, block: B:103:0x0294  */
    /* JADX WARN: Code duplicated, block: B:106:0x029f  */
    /* JADX WARN: Code duplicated, block: B:109:0x02b1  */
    /* JADX WARN: Code duplicated, block: B:113:0x02c0  */
    /* JADX WARN: Code duplicated, block: B:116:0x02cc  */
    /* JADX WARN: Code duplicated, block: B:118:0x02d2  */
    /* JADX WARN: Code duplicated, block: B:119:0x02d4  */
    /* JADX WARN: Code duplicated, block: B:123:0x02db  */
    /* JADX WARN: Code duplicated, block: B:126:0x02e6  */
    /* JADX WARN: Code duplicated, block: B:129:0x02f6  */
    /* JADX WARN: Code duplicated, block: B:132:0x0306  */
    /* JADX WARN: Code duplicated, block: B:135:0x0312  */
    /* JADX WARN: Code duplicated, block: B:136:0x0315  */
    /* JADX WARN: Code duplicated, block: B:139:0x031d  */
    /* JADX WARN: Code duplicated, block: B:140:0x0320  */
    /* JADX WARN: Code duplicated, block: B:143:0x033e  */
    /* JADX WARN: Code duplicated, block: B:146:0x0371  */
    /* JADX WARN: Code duplicated, block: B:151:0x03a4  */
    /* JADX WARN: Code duplicated, block: B:154:0x03c2 A[PHI: r0 r13 r14 r16
  0x03c2: PHI (r0v42 java.lang.Object) = (r0v19 java.lang.Object), (r0v1 java.lang.Object) binds: [B:152:0x03be, B:20:0x0084] A[DONT_GENERATE, DONT_INLINE]
  0x03c2: PHI (r13v14 com.streamflixreborn.streamflix.providers.CuevanaEuProvider) = 
  (r13v7 com.streamflixreborn.streamflix.providers.CuevanaEuProvider)
  (r13v15 com.streamflixreborn.streamflix.providers.CuevanaEuProvider)
 binds: [B:152:0x03be, B:20:0x0084] A[DONT_GENERATE, DONT_INLINE]
  0x03c2: PHI (r14v16 java.lang.String) = (r14v11 java.lang.String), (r14v17 java.lang.String) binds: [B:152:0x03be, B:20:0x0084] A[DONT_GENERATE, DONT_INLINE]
  0x03c2: PHI (r16v7 int) = (r16v3 int), (r16v9 int) binds: [B:152:0x03be, B:20:0x0084] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:156:0x03cc  */
    /* JADX WARN: Code duplicated, block: B:157:0x03d1  */
    /* JADX WARN: Code duplicated, block: B:159:0x03d4  */
    /* JADX WARN: Code duplicated, block: B:162:0x03df  */
    /* JADX WARN: Code duplicated, block: B:164:0x03e5  */
    /* JADX WARN: Code duplicated, block: B:166:0x03ed  */
    /* JADX WARN: Code duplicated, block: B:167:0x03f2  */
    /* JADX WARN: Code duplicated, block: B:170:0x0404  */
    /* JADX WARN: Code duplicated, block: B:173:0x0425 A[LOOP:14: B:169:0x0402->B:173:0x0425, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:177:0x0436  */
    /* JADX WARN: Code duplicated, block: B:198:0x04b5  */
    /* JADX WARN: Code duplicated, block: B:200:0x04c5  */
    /* JADX WARN: Code duplicated, block: B:204:0x04d1 A[PHI: r15
  0x04d1: PHI (r15v19 java.lang.Integer) = (r15v17 java.lang.Integer), (r15v21 java.lang.Integer) binds: [B:206:0x04e7, B:203:0x04cf] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:205:0x04da  */
    /* JADX WARN: Code duplicated, block: B:208:0x04ea  */
    /* JADX WARN: Code duplicated, block: B:210:0x0501  */
    /* JADX WARN: Code duplicated, block: B:212:0x0511  */
    /* JADX WARN: Code duplicated, block: B:216:0x0528  */
    /* JADX WARN: Code duplicated, block: B:218:0x054c  */
    /* JADX WARN: Code duplicated, block: B:220:0x054f  */
    /* JADX WARN: Code duplicated, block: B:224:0x056b  */
    /* JADX WARN: Code duplicated, block: B:226:0x0585  */
    /* JADX WARN: Code duplicated, block: B:230:0x0596  */
    /* JADX WARN: Code duplicated, block: B:253:0x0618 A[Catch: Exception -> 0x060f, TryCatch #1 {Exception -> 0x060f, blocks: (B:239:0x05d2, B:241:0x05e6, B:243:0x05ec, B:244:0x05f9, B:246:0x05ff, B:251:0x0614, B:253:0x0618, B:255:0x0632, B:257:0x0642, B:259:0x064d, B:261:0x0653, B:263:0x065e, B:265:0x0664, B:267:0x066d, B:268:0x067c, B:270:0x0682, B:271:0x0692, B:273:0x0698, B:277:0x06ab, B:279:0x06af, B:285:0x06c0, B:287:0x06c6, B:292:0x06d7, B:291:0x06d2, B:283:0x06b9, B:293:0x06eb, B:294:0x06fe, B:296:0x0704, B:297:0x0727, B:300:0x072f, B:302:0x0735, B:303:0x0744, B:305:0x074a, B:307:0x0764, B:309:0x076f, B:312:0x078b, B:314:0x0791, B:316:0x0797, B:317:0x07a0, B:319:0x07a6, B:321:0x07b0, B:323:0x07cc, B:325:0x07d7, B:336:0x0853, B:327:0x07fe, B:329:0x0802, B:331:0x081e, B:333:0x0829, B:337:0x0858), top: B:408:0x05d2 }] */
    /* JADX WARN: Code duplicated, block: B:254:0x0630  */
    /* JADX WARN: Code duplicated, block: B:257:0x0642 A[Catch: Exception -> 0x060f, TryCatch #1 {Exception -> 0x060f, blocks: (B:239:0x05d2, B:241:0x05e6, B:243:0x05ec, B:244:0x05f9, B:246:0x05ff, B:251:0x0614, B:253:0x0618, B:255:0x0632, B:257:0x0642, B:259:0x064d, B:261:0x0653, B:263:0x065e, B:265:0x0664, B:267:0x066d, B:268:0x067c, B:270:0x0682, B:271:0x0692, B:273:0x0698, B:277:0x06ab, B:279:0x06af, B:285:0x06c0, B:287:0x06c6, B:292:0x06d7, B:291:0x06d2, B:283:0x06b9, B:293:0x06eb, B:294:0x06fe, B:296:0x0704, B:297:0x0727, B:300:0x072f, B:302:0x0735, B:303:0x0744, B:305:0x074a, B:307:0x0764, B:309:0x076f, B:312:0x078b, B:314:0x0791, B:316:0x0797, B:317:0x07a0, B:319:0x07a6, B:321:0x07b0, B:323:0x07cc, B:325:0x07d7, B:336:0x0853, B:327:0x07fe, B:329:0x0802, B:331:0x081e, B:333:0x0829, B:337:0x0858), top: B:408:0x05d2 }] */
    /* JADX WARN: Code duplicated, block: B:258:0x064b  */
    /* JADX WARN: Code duplicated, block: B:261:0x0653 A[Catch: Exception -> 0x060f, TryCatch #1 {Exception -> 0x060f, blocks: (B:239:0x05d2, B:241:0x05e6, B:243:0x05ec, B:244:0x05f9, B:246:0x05ff, B:251:0x0614, B:253:0x0618, B:255:0x0632, B:257:0x0642, B:259:0x064d, B:261:0x0653, B:263:0x065e, B:265:0x0664, B:267:0x066d, B:268:0x067c, B:270:0x0682, B:271:0x0692, B:273:0x0698, B:277:0x06ab, B:279:0x06af, B:285:0x06c0, B:287:0x06c6, B:292:0x06d7, B:291:0x06d2, B:283:0x06b9, B:293:0x06eb, B:294:0x06fe, B:296:0x0704, B:297:0x0727, B:300:0x072f, B:302:0x0735, B:303:0x0744, B:305:0x074a, B:307:0x0764, B:309:0x076f, B:312:0x078b, B:314:0x0791, B:316:0x0797, B:317:0x07a0, B:319:0x07a6, B:321:0x07b0, B:323:0x07cc, B:325:0x07d7, B:336:0x0853, B:327:0x07fe, B:329:0x0802, B:331:0x081e, B:333:0x0829, B:337:0x0858), top: B:408:0x05d2 }] */
    /* JADX WARN: Code duplicated, block: B:262:0x065c  */
    /* JADX WARN: Code duplicated, block: B:265:0x0664 A[Catch: Exception -> 0x060f, TryCatch #1 {Exception -> 0x060f, blocks: (B:239:0x05d2, B:241:0x05e6, B:243:0x05ec, B:244:0x05f9, B:246:0x05ff, B:251:0x0614, B:253:0x0618, B:255:0x0632, B:257:0x0642, B:259:0x064d, B:261:0x0653, B:263:0x065e, B:265:0x0664, B:267:0x066d, B:268:0x067c, B:270:0x0682, B:271:0x0692, B:273:0x0698, B:277:0x06ab, B:279:0x06af, B:285:0x06c0, B:287:0x06c6, B:292:0x06d7, B:291:0x06d2, B:283:0x06b9, B:293:0x06eb, B:294:0x06fe, B:296:0x0704, B:297:0x0727, B:300:0x072f, B:302:0x0735, B:303:0x0744, B:305:0x074a, B:307:0x0764, B:309:0x076f, B:312:0x078b, B:314:0x0791, B:316:0x0797, B:317:0x07a0, B:319:0x07a6, B:321:0x07b0, B:323:0x07cc, B:325:0x07d7, B:336:0x0853, B:327:0x07fe, B:329:0x0802, B:331:0x081e, B:333:0x0829, B:337:0x0858), top: B:408:0x05d2 }] */
    /* JADX WARN: Code duplicated, block: B:266:0x066b  */
    /* JADX WARN: Code duplicated, block: B:270:0x0682 A[Catch: Exception -> 0x060f, TryCatch #1 {Exception -> 0x060f, blocks: (B:239:0x05d2, B:241:0x05e6, B:243:0x05ec, B:244:0x05f9, B:246:0x05ff, B:251:0x0614, B:253:0x0618, B:255:0x0632, B:257:0x0642, B:259:0x064d, B:261:0x0653, B:263:0x065e, B:265:0x0664, B:267:0x066d, B:268:0x067c, B:270:0x0682, B:271:0x0692, B:273:0x0698, B:277:0x06ab, B:279:0x06af, B:285:0x06c0, B:287:0x06c6, B:292:0x06d7, B:291:0x06d2, B:283:0x06b9, B:293:0x06eb, B:294:0x06fe, B:296:0x0704, B:297:0x0727, B:300:0x072f, B:302:0x0735, B:303:0x0744, B:305:0x074a, B:307:0x0764, B:309:0x076f, B:312:0x078b, B:314:0x0791, B:316:0x0797, B:317:0x07a0, B:319:0x07a6, B:321:0x07b0, B:323:0x07cc, B:325:0x07d7, B:336:0x0853, B:327:0x07fe, B:329:0x0802, B:331:0x081e, B:333:0x0829, B:337:0x0858), top: B:408:0x05d2 }] */
    /* JADX WARN: Code duplicated, block: B:273:0x0698 A[Catch: Exception -> 0x060f, TryCatch #1 {Exception -> 0x060f, blocks: (B:239:0x05d2, B:241:0x05e6, B:243:0x05ec, B:244:0x05f9, B:246:0x05ff, B:251:0x0614, B:253:0x0618, B:255:0x0632, B:257:0x0642, B:259:0x064d, B:261:0x0653, B:263:0x065e, B:265:0x0664, B:267:0x066d, B:268:0x067c, B:270:0x0682, B:271:0x0692, B:273:0x0698, B:277:0x06ab, B:279:0x06af, B:285:0x06c0, B:287:0x06c6, B:292:0x06d7, B:291:0x06d2, B:283:0x06b9, B:293:0x06eb, B:294:0x06fe, B:296:0x0704, B:297:0x0727, B:300:0x072f, B:302:0x0735, B:303:0x0744, B:305:0x074a, B:307:0x0764, B:309:0x076f, B:312:0x078b, B:314:0x0791, B:316:0x0797, B:317:0x07a0, B:319:0x07a6, B:321:0x07b0, B:323:0x07cc, B:325:0x07d7, B:336:0x0853, B:327:0x07fe, B:329:0x0802, B:331:0x081e, B:333:0x0829, B:337:0x0858), top: B:408:0x05d2 }] */
    /* JADX WARN: Code duplicated, block: B:279:0x06af A[Catch: Exception -> 0x060f, TryCatch #1 {Exception -> 0x060f, blocks: (B:239:0x05d2, B:241:0x05e6, B:243:0x05ec, B:244:0x05f9, B:246:0x05ff, B:251:0x0614, B:253:0x0618, B:255:0x0632, B:257:0x0642, B:259:0x064d, B:261:0x0653, B:263:0x065e, B:265:0x0664, B:267:0x066d, B:268:0x067c, B:270:0x0682, B:271:0x0692, B:273:0x0698, B:277:0x06ab, B:279:0x06af, B:285:0x06c0, B:287:0x06c6, B:292:0x06d7, B:291:0x06d2, B:283:0x06b9, B:293:0x06eb, B:294:0x06fe, B:296:0x0704, B:297:0x0727, B:300:0x072f, B:302:0x0735, B:303:0x0744, B:305:0x074a, B:307:0x0764, B:309:0x076f, B:312:0x078b, B:314:0x0791, B:316:0x0797, B:317:0x07a0, B:319:0x07a6, B:321:0x07b0, B:323:0x07cc, B:325:0x07d7, B:336:0x0853, B:327:0x07fe, B:329:0x0802, B:331:0x081e, B:333:0x0829, B:337:0x0858), top: B:408:0x05d2 }] */
    /* JADX WARN: Code duplicated, block: B:283:0x06b9 A[Catch: Exception -> 0x060f, TryCatch #1 {Exception -> 0x060f, blocks: (B:239:0x05d2, B:241:0x05e6, B:243:0x05ec, B:244:0x05f9, B:246:0x05ff, B:251:0x0614, B:253:0x0618, B:255:0x0632, B:257:0x0642, B:259:0x064d, B:261:0x0653, B:263:0x065e, B:265:0x0664, B:267:0x066d, B:268:0x067c, B:270:0x0682, B:271:0x0692, B:273:0x0698, B:277:0x06ab, B:279:0x06af, B:285:0x06c0, B:287:0x06c6, B:292:0x06d7, B:291:0x06d2, B:283:0x06b9, B:293:0x06eb, B:294:0x06fe, B:296:0x0704, B:297:0x0727, B:300:0x072f, B:302:0x0735, B:303:0x0744, B:305:0x074a, B:307:0x0764, B:309:0x076f, B:312:0x078b, B:314:0x0791, B:316:0x0797, B:317:0x07a0, B:319:0x07a6, B:321:0x07b0, B:323:0x07cc, B:325:0x07d7, B:336:0x0853, B:327:0x07fe, B:329:0x0802, B:331:0x081e, B:333:0x0829, B:337:0x0858), top: B:408:0x05d2 }] */
    /* JADX WARN: Code duplicated, block: B:285:0x06c0 A[Catch: Exception -> 0x060f, TryCatch #1 {Exception -> 0x060f, blocks: (B:239:0x05d2, B:241:0x05e6, B:243:0x05ec, B:244:0x05f9, B:246:0x05ff, B:251:0x0614, B:253:0x0618, B:255:0x0632, B:257:0x0642, B:259:0x064d, B:261:0x0653, B:263:0x065e, B:265:0x0664, B:267:0x066d, B:268:0x067c, B:270:0x0682, B:271:0x0692, B:273:0x0698, B:277:0x06ab, B:279:0x06af, B:285:0x06c0, B:287:0x06c6, B:292:0x06d7, B:291:0x06d2, B:283:0x06b9, B:293:0x06eb, B:294:0x06fe, B:296:0x0704, B:297:0x0727, B:300:0x072f, B:302:0x0735, B:303:0x0744, B:305:0x074a, B:307:0x0764, B:309:0x076f, B:312:0x078b, B:314:0x0791, B:316:0x0797, B:317:0x07a0, B:319:0x07a6, B:321:0x07b0, B:323:0x07cc, B:325:0x07d7, B:336:0x0853, B:327:0x07fe, B:329:0x0802, B:331:0x081e, B:333:0x0829, B:337:0x0858), top: B:408:0x05d2 }] */
    /* JADX WARN: Code duplicated, block: B:291:0x06d2 A[Catch: Exception -> 0x060f, TryCatch #1 {Exception -> 0x060f, blocks: (B:239:0x05d2, B:241:0x05e6, B:243:0x05ec, B:244:0x05f9, B:246:0x05ff, B:251:0x0614, B:253:0x0618, B:255:0x0632, B:257:0x0642, B:259:0x064d, B:261:0x0653, B:263:0x065e, B:265:0x0664, B:267:0x066d, B:268:0x067c, B:270:0x0682, B:271:0x0692, B:273:0x0698, B:277:0x06ab, B:279:0x06af, B:285:0x06c0, B:287:0x06c6, B:292:0x06d7, B:291:0x06d2, B:283:0x06b9, B:293:0x06eb, B:294:0x06fe, B:296:0x0704, B:297:0x0727, B:300:0x072f, B:302:0x0735, B:303:0x0744, B:305:0x074a, B:307:0x0764, B:309:0x076f, B:312:0x078b, B:314:0x0791, B:316:0x0797, B:317:0x07a0, B:319:0x07a6, B:321:0x07b0, B:323:0x07cc, B:325:0x07d7, B:336:0x0853, B:327:0x07fe, B:329:0x0802, B:331:0x081e, B:333:0x0829, B:337:0x0858), top: B:408:0x05d2 }] */
    /* JADX WARN: Code duplicated, block: B:296:0x0704 A[Catch: Exception -> 0x060f, LOOP:3: B:294:0x06fe->B:296:0x0704, LOOP_END, TryCatch #1 {Exception -> 0x060f, blocks: (B:239:0x05d2, B:241:0x05e6, B:243:0x05ec, B:244:0x05f9, B:246:0x05ff, B:251:0x0614, B:253:0x0618, B:255:0x0632, B:257:0x0642, B:259:0x064d, B:261:0x0653, B:263:0x065e, B:265:0x0664, B:267:0x066d, B:268:0x067c, B:270:0x0682, B:271:0x0692, B:273:0x0698, B:277:0x06ab, B:279:0x06af, B:285:0x06c0, B:287:0x06c6, B:292:0x06d7, B:291:0x06d2, B:283:0x06b9, B:293:0x06eb, B:294:0x06fe, B:296:0x0704, B:297:0x0727, B:300:0x072f, B:302:0x0735, B:303:0x0744, B:305:0x074a, B:307:0x0764, B:309:0x076f, B:312:0x078b, B:314:0x0791, B:316:0x0797, B:317:0x07a0, B:319:0x07a6, B:321:0x07b0, B:323:0x07cc, B:325:0x07d7, B:336:0x0853, B:327:0x07fe, B:329:0x0802, B:331:0x081e, B:333:0x0829, B:337:0x0858), top: B:408:0x05d2 }] */
    /* JADX WARN: Code duplicated, block: B:311:0x0789  */
    /* JADX WARN: Code duplicated, block: B:319:0x07a6 A[Catch: Exception -> 0x060f, TryCatch #1 {Exception -> 0x060f, blocks: (B:239:0x05d2, B:241:0x05e6, B:243:0x05ec, B:244:0x05f9, B:246:0x05ff, B:251:0x0614, B:253:0x0618, B:255:0x0632, B:257:0x0642, B:259:0x064d, B:261:0x0653, B:263:0x065e, B:265:0x0664, B:267:0x066d, B:268:0x067c, B:270:0x0682, B:271:0x0692, B:273:0x0698, B:277:0x06ab, B:279:0x06af, B:285:0x06c0, B:287:0x06c6, B:292:0x06d7, B:291:0x06d2, B:283:0x06b9, B:293:0x06eb, B:294:0x06fe, B:296:0x0704, B:297:0x0727, B:300:0x072f, B:302:0x0735, B:303:0x0744, B:305:0x074a, B:307:0x0764, B:309:0x076f, B:312:0x078b, B:314:0x0791, B:316:0x0797, B:317:0x07a0, B:319:0x07a6, B:321:0x07b0, B:323:0x07cc, B:325:0x07d7, B:336:0x0853, B:327:0x07fe, B:329:0x0802, B:331:0x081e, B:333:0x0829, B:337:0x0858), top: B:408:0x05d2 }] */
    /* JADX WARN: Code duplicated, block: B:321:0x07b0 A[Catch: Exception -> 0x060f, TryCatch #1 {Exception -> 0x060f, blocks: (B:239:0x05d2, B:241:0x05e6, B:243:0x05ec, B:244:0x05f9, B:246:0x05ff, B:251:0x0614, B:253:0x0618, B:255:0x0632, B:257:0x0642, B:259:0x064d, B:261:0x0653, B:263:0x065e, B:265:0x0664, B:267:0x066d, B:268:0x067c, B:270:0x0682, B:271:0x0692, B:273:0x0698, B:277:0x06ab, B:279:0x06af, B:285:0x06c0, B:287:0x06c6, B:292:0x06d7, B:291:0x06d2, B:283:0x06b9, B:293:0x06eb, B:294:0x06fe, B:296:0x0704, B:297:0x0727, B:300:0x072f, B:302:0x0735, B:303:0x0744, B:305:0x074a, B:307:0x0764, B:309:0x076f, B:312:0x078b, B:314:0x0791, B:316:0x0797, B:317:0x07a0, B:319:0x07a6, B:321:0x07b0, B:323:0x07cc, B:325:0x07d7, B:336:0x0853, B:327:0x07fe, B:329:0x0802, B:331:0x081e, B:333:0x0829, B:337:0x0858), top: B:408:0x05d2 }] */
    /* JADX WARN: Code duplicated, block: B:323:0x07cc A[Catch: Exception -> 0x060f, TryCatch #1 {Exception -> 0x060f, blocks: (B:239:0x05d2, B:241:0x05e6, B:243:0x05ec, B:244:0x05f9, B:246:0x05ff, B:251:0x0614, B:253:0x0618, B:255:0x0632, B:257:0x0642, B:259:0x064d, B:261:0x0653, B:263:0x065e, B:265:0x0664, B:267:0x066d, B:268:0x067c, B:270:0x0682, B:271:0x0692, B:273:0x0698, B:277:0x06ab, B:279:0x06af, B:285:0x06c0, B:287:0x06c6, B:292:0x06d7, B:291:0x06d2, B:283:0x06b9, B:293:0x06eb, B:294:0x06fe, B:296:0x0704, B:297:0x0727, B:300:0x072f, B:302:0x0735, B:303:0x0744, B:305:0x074a, B:307:0x0764, B:309:0x076f, B:312:0x078b, B:314:0x0791, B:316:0x0797, B:317:0x07a0, B:319:0x07a6, B:321:0x07b0, B:323:0x07cc, B:325:0x07d7, B:336:0x0853, B:327:0x07fe, B:329:0x0802, B:331:0x081e, B:333:0x0829, B:337:0x0858), top: B:408:0x05d2 }] */
    /* JADX WARN: Code duplicated, block: B:324:0x07d5  */
    /* JADX WARN: Code duplicated, block: B:327:0x07fe A[Catch: Exception -> 0x060f, TryCatch #1 {Exception -> 0x060f, blocks: (B:239:0x05d2, B:241:0x05e6, B:243:0x05ec, B:244:0x05f9, B:246:0x05ff, B:251:0x0614, B:253:0x0618, B:255:0x0632, B:257:0x0642, B:259:0x064d, B:261:0x0653, B:263:0x065e, B:265:0x0664, B:267:0x066d, B:268:0x067c, B:270:0x0682, B:271:0x0692, B:273:0x0698, B:277:0x06ab, B:279:0x06af, B:285:0x06c0, B:287:0x06c6, B:292:0x06d7, B:291:0x06d2, B:283:0x06b9, B:293:0x06eb, B:294:0x06fe, B:296:0x0704, B:297:0x0727, B:300:0x072f, B:302:0x0735, B:303:0x0744, B:305:0x074a, B:307:0x0764, B:309:0x076f, B:312:0x078b, B:314:0x0791, B:316:0x0797, B:317:0x07a0, B:319:0x07a6, B:321:0x07b0, B:323:0x07cc, B:325:0x07d7, B:336:0x0853, B:327:0x07fe, B:329:0x0802, B:331:0x081e, B:333:0x0829, B:337:0x0858), top: B:408:0x05d2 }] */
    /* JADX WARN: Code duplicated, block: B:329:0x0802 A[Catch: Exception -> 0x060f, TryCatch #1 {Exception -> 0x060f, blocks: (B:239:0x05d2, B:241:0x05e6, B:243:0x05ec, B:244:0x05f9, B:246:0x05ff, B:251:0x0614, B:253:0x0618, B:255:0x0632, B:257:0x0642, B:259:0x064d, B:261:0x0653, B:263:0x065e, B:265:0x0664, B:267:0x066d, B:268:0x067c, B:270:0x0682, B:271:0x0692, B:273:0x0698, B:277:0x06ab, B:279:0x06af, B:285:0x06c0, B:287:0x06c6, B:292:0x06d7, B:291:0x06d2, B:283:0x06b9, B:293:0x06eb, B:294:0x06fe, B:296:0x0704, B:297:0x0727, B:300:0x072f, B:302:0x0735, B:303:0x0744, B:305:0x074a, B:307:0x0764, B:309:0x076f, B:312:0x078b, B:314:0x0791, B:316:0x0797, B:317:0x07a0, B:319:0x07a6, B:321:0x07b0, B:323:0x07cc, B:325:0x07d7, B:336:0x0853, B:327:0x07fe, B:329:0x0802, B:331:0x081e, B:333:0x0829, B:337:0x0858), top: B:408:0x05d2 }] */
    /* JADX WARN: Code duplicated, block: B:331:0x081e A[Catch: Exception -> 0x060f, TryCatch #1 {Exception -> 0x060f, blocks: (B:239:0x05d2, B:241:0x05e6, B:243:0x05ec, B:244:0x05f9, B:246:0x05ff, B:251:0x0614, B:253:0x0618, B:255:0x0632, B:257:0x0642, B:259:0x064d, B:261:0x0653, B:263:0x065e, B:265:0x0664, B:267:0x066d, B:268:0x067c, B:270:0x0682, B:271:0x0692, B:273:0x0698, B:277:0x06ab, B:279:0x06af, B:285:0x06c0, B:287:0x06c6, B:292:0x06d7, B:291:0x06d2, B:283:0x06b9, B:293:0x06eb, B:294:0x06fe, B:296:0x0704, B:297:0x0727, B:300:0x072f, B:302:0x0735, B:303:0x0744, B:305:0x074a, B:307:0x0764, B:309:0x076f, B:312:0x078b, B:314:0x0791, B:316:0x0797, B:317:0x07a0, B:319:0x07a6, B:321:0x07b0, B:323:0x07cc, B:325:0x07d7, B:336:0x0853, B:327:0x07fe, B:329:0x0802, B:331:0x081e, B:333:0x0829, B:337:0x0858), top: B:408:0x05d2 }] */
    /* JADX WARN: Code duplicated, block: B:332:0x0827  */
    /* JADX WARN: Code duplicated, block: B:334:0x0850  */
    /* JADX WARN: Code duplicated, block: B:346:0x0890 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:347:0x0891  */
    /* JADX WARN: Code duplicated, block: B:349:0x0899  */
    /* JADX WARN: Code duplicated, block: B:353:0x08a3  */
    /* JADX WARN: Code duplicated, block: B:355:0x08ab  */
    /* JADX WARN: Code duplicated, block: B:356:0x08b0  */
    /* JADX WARN: Code duplicated, block: B:358:0x08b3  */
    /* JADX WARN: Code duplicated, block: B:359:0x08b6  */
    /* JADX WARN: Code duplicated, block: B:362:0x08c8  */
    /* JADX WARN: Code duplicated, block: B:368:0x08f3  */
    /* JADX WARN: Code duplicated, block: B:369:0x08fa  */
    /* JADX WARN: Code duplicated, block: B:372:0x0908  */
    /* JADX WARN: Code duplicated, block: B:374:0x0912  */
    /* JADX WARN: Code duplicated, block: B:376:0x0918  */
    /* JADX WARN: Code duplicated, block: B:377:0x0921  */
    /* JADX WARN: Code duplicated, block: B:380:0x092b  */
    /* JADX WARN: Code duplicated, block: B:382:0x0935  */
    /* JADX WARN: Code duplicated, block: B:384:0x093b  */
    /* JADX WARN: Code duplicated, block: B:387:0x095e A[LOOP:7: B:386:0x095c->B:387:0x095e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:390:0x09ad  */
    /* JADX WARN: Code duplicated, block: B:395:0x09df A[LOOP:9: B:394:0x09dd->B:395:0x09df, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:398:0x0a37  */
    /* JADX WARN: Code duplicated, block: B:437:0x06aa A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:444:0x0853 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:447:0x07a0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:449:0x08ee A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:454:0x09c0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:456:0x09ab A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:460:0x0a4a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:462:0x0a35 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:466:0x0552 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:469:0x0514 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:472:0x0588 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:473:0x042c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:474:0x0430 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:477:0x02b2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:478:0x02b2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:480:0x0284 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:483:0x0381 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:485:0x036b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:52:0x0198  */
    /* JADX WARN: Code duplicated, block: B:53:0x0199 A[Catch: Exception -> 0x01b7, TRY_LEAVE, TryCatch #3 {Exception -> 0x01b7, blocks: (B:50:0x0194, B:53:0x0199), top: B:412:0x0194 }] */
    /* JADX WARN: Code duplicated, block: B:65:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:68:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:71:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:72:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:75:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:76:0x0201  */
    /* JADX WARN: Code duplicated, block: B:79:0x020a  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code duplicated, block: B:82:0x0218  */
    /* JADX WARN: Code duplicated, block: B:86:0x023d  */
    /* JADX WARN: Code duplicated, block: B:89:0x0249  */
    /* JADX WARN: Code duplicated, block: B:92:0x025e  */
    /* JADX WARN: Code duplicated, block: B:95:0x0272  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v32 */
    /* JADX WARN: Type inference failed for: r15v7, types: [boolean] */
    /* JADX WARN: Type inference failed for: r22v2 */
    /* JADX WARN: Type inference failed for: r22v3 */
    /* JADX WARN: Type inference failed for: r22v4, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r22v5 */
    /* JADX WARN: Type inference failed for: r23v2 */
    /* JADX WARN: Type inference failed for: r23v3, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r23v4 */
    /* JADX WARN: Type inference failed for: r25v3 */
    /* JADX WARN: Type inference failed for: r25v4, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r25v5 */
    /* JADX WARN: Type inference failed for: r28v2 */
    /* JADX WARN: Type inference failed for: r28v3, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r28v4 */
    /* JADX WARN: Type inference failed for: r28v5 */
    /* JADX WARN: Type inference failed for: r28v6, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r28v7 */
    /* JADX WARN: Type inference failed for: r29v3, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r29v4 */
    /* JADX WARN: Type inference failed for: r29v5, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r29v6 */
    /* JADX WARN: Type inference failed for: r30v3 */
    /* JADX WARN: Type inference failed for: r30v4, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r30v5 */
    /* JADX WARN: Type inference failed for: r34v6 */
    /* JADX WARN: Type inference failed for: r34v7, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r34v8 */
    /* JADX WARN: Type inference failed for: r35v5 */
    /* JADX WARN: Type inference failed for: r35v6, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r35v7 */
    /* JADX WARN: Type inference failed for: r36v5, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r45v1 */
    /* JADX WARN: Type inference failed for: r45v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r45v3 */
    /* JADX WARN: Type inference failed for: r45v4 */
    /* JADX WARN: Type inference failed for: r45v5, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r45v6 */
    /* JADX WARN: Type inference failed for: r9v19, types: [j21] */
    /* JADX WARN: Type inference failed for: r9v20 */
    /* JADX WARN: Type inference failed for: r9v22, types: [java.util.ArrayList] */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r3v40 java.lang.Object, still in use, count: 2, list:
          (r3v40 java.lang.Object) from 0x0614: PHI (r3 I:??) = (r3v36 java.lang.Object), (r3v40 java.lang.Object) binds: [B:250:0x0613, B:248:0x060e] A[DONT_GENERATE, DONT_INLINE]
          (r3v40 java.lang.Object) from 0x0604: CHECK_CAST (com.streamflixreborn.streamflix.utils.TMDb3$Video) (r3v40 java.lang.Object)
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
        	at jadx.core.dex.visitors.regions.TernaryMod.makeTernaryInsn(TernaryMod.java:132)
        	at jadx.core.dex.visitors.regions.TernaryMod.processRegion(TernaryMod.java:67)
        	at jadx.core.dex.visitors.regions.TernaryMod.enterRegion(TernaryMod.java:50)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:96)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.TernaryMod.process(TernaryMod.java:36)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.process(IfRegionVisitor.java:44)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.visit(IfRegionVisitor.java:30)
        */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public java.lang.Object getTvShow(java.lang.String r58, defpackage.qj0<? super com.streamflixreborn.streamflix.models.TvShow> r59) {
        /*
            Method dump skipped, instruction units count: 2692
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.streamflixreborn.streamflix.providers.CuevanaEuProvider.getTvShow(java.lang.String, qj0):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0266 A[Catch: Exception -> 0x029a, TRY_ENTER, TryCatch #10 {Exception -> 0x029a, blocks: (B:94:0x023b, B:95:0x0251, B:100:0x0266, B:101:0x027e, B:103:0x0284, B:106:0x02a0), top: B:176:0x023b }] */
    /* JADX WARN: Code duplicated, block: B:103:0x0284 A[Catch: Exception -> 0x029a, LOOP:3: B:101:0x027e->B:103:0x0284, LOOP_END, TryCatch #10 {Exception -> 0x029a, blocks: (B:94:0x023b, B:95:0x0251, B:100:0x0266, B:101:0x027e, B:103:0x0284, B:106:0x02a0), top: B:176:0x023b }] */
    /* JADX WARN: Code duplicated, block: B:109:0x02bf  */
    /* JADX WARN: Code duplicated, block: B:112:0x02c7  */
    /* JADX WARN: Code duplicated, block: B:114:0x02cc A[Catch: Exception -> 0x02ec, TRY_LEAVE, TryCatch #1 {Exception -> 0x02ec, blocks: (B:110:0x02c3, B:114:0x02cc), top: B:159:0x02c3 }] */
    /* JADX WARN: Code duplicated, block: B:120:0x0304  */
    /* JADX WARN: Code duplicated, block: B:128:0x0329  */
    /* JADX WARN: Code duplicated, block: B:130:0x032c  */
    /* JADX WARN: Code duplicated, block: B:133:0x0344  */
    /* JADX WARN: Code duplicated, block: B:139:0x0362  */
    /* JADX WARN: Code duplicated, block: B:141:0x0365 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:142:0x0366  */
    /* JADX WARN: Code duplicated, block: B:144:0x036b A[Catch: Exception -> 0x03ec, TRY_ENTER, TryCatch #2 {Exception -> 0x03ec, blocks: (B:15:0x0055, B:153:0x03e8, B:144:0x036b, B:145:0x037c, B:148:0x039c, B:150:0x03cd, B:149:0x03b2, B:146:0x0382), top: B:161:0x004b }] */
    /* JADX WARN: Code duplicated, block: B:146:0x0382 A[Catch: Exception -> 0x03ec, TryCatch #2 {Exception -> 0x03ec, blocks: (B:15:0x0055, B:153:0x03e8, B:144:0x036b, B:145:0x037c, B:148:0x039c, B:150:0x03cd, B:149:0x03b2, B:146:0x0382), top: B:161:0x004b }] */
    /* JADX WARN: Code duplicated, block: B:148:0x039c A[Catch: Exception -> 0x03ec, TryCatch #2 {Exception -> 0x03ec, blocks: (B:15:0x0055, B:153:0x03e8, B:144:0x036b, B:145:0x037c, B:148:0x039c, B:150:0x03cd, B:149:0x03b2, B:146:0x0382), top: B:161:0x004b }] */
    /* JADX WARN: Code duplicated, block: B:149:0x03b2 A[Catch: Exception -> 0x03ec, TryCatch #2 {Exception -> 0x03ec, blocks: (B:15:0x0055, B:153:0x03e8, B:144:0x036b, B:145:0x037c, B:148:0x039c, B:150:0x03cd, B:149:0x03b2, B:146:0x0382), top: B:161:0x004b }] */
    /* JADX WARN: Code duplicated, block: B:190:0x0357 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:192:0x0342 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:57:0x0170  */
    /* JADX WARN: Code duplicated, block: B:58:0x0177 A[Catch: Exception -> 0x01a3, TRY_LEAVE, TryCatch #13 {Exception -> 0x01a3, blocks: (B:55:0x016c, B:58:0x0177), top: B:182:0x016c }] */
    /* JADX WARN: Code duplicated, block: B:78:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:88:0x0200  */
    /* JADX WARN: Code duplicated, block: B:90:0x0205  */
    /* JADX WARN: Code duplicated, block: B:92:0x020a  */
    /* JADX WARN: Code duplicated, block: B:99:0x0262  */
    /* JADX WARN: Code restructure failed: missing block: B:151:0x03e5, code lost:
    
        if (r0 == r3) goto L152;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:148:0x039c, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:149:0x03b2, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v23 */
    /* JADX WARN: Type inference failed for: r14v24 */
    /* JADX WARN: Type inference failed for: r14v25, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r14v30 */
    /* JADX WARN: Type inference failed for: r14v31, types: [java.util.ArrayList] */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object getTvShows(int r25, defpackage.qj0<? super java.util.List<com.streamflixreborn.streamflix.models.TvShow>> r26) {
        /*
            Method dump skipped, instruction units count: 1005
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.streamflixreborn.streamflix.providers.CuevanaEuProvider.getTvShows(int, qj0):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:51:0x00e2 A[Catch: Exception -> 0x0048, TRY_ENTER, TryCatch #1 {Exception -> 0x0048, blocks: (B:18:0x0043, B:54:0x00f6, B:57:0x00fb, B:59:0x010d, B:51:0x00e2), top: B:68:0x0027 }] */
    /* JADX WARN: Code duplicated, block: B:53:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:54:0x00f6 A[Catch: Exception -> 0x0048, PHI: r2 r14 r15
  0x00f6: PHI (r2v16 ??) = (r2v21 ??), (r2v22 ??) binds: [B:52:0x00f3, B:18:0x0043] A[DONT_GENERATE, DONT_INLINE]
  0x00f6: PHI (r14v14 ??) = (r14v20 ??), (r14v21 ??) binds: [B:52:0x00f3, B:18:0x0043] A[DONT_GENERATE, DONT_INLINE]
  0x00f6: PHI (r15v26 java.lang.Object) = (r15v15 java.lang.Object), (r15v1 java.lang.Object) binds: [B:52:0x00f3, B:18:0x0043] A[DONT_GENERATE, DONT_INLINE], TryCatch #1 {Exception -> 0x0048, blocks: (B:18:0x0043, B:54:0x00f6, B:57:0x00fb, B:59:0x010d, B:51:0x00e2), top: B:68:0x0027 }] */
    /* JADX WARN: Code duplicated, block: B:56:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:59:0x010d A[Catch: Exception -> 0x0048, TRY_LEAVE, TryCatch #1 {Exception -> 0x0048, blocks: (B:18:0x0043, B:54:0x00f6, B:57:0x00fb, B:59:0x010d, B:51:0x00e2), top: B:68:0x0027 }] */
    /* JADX WARN: Code duplicated, block: B:62:0x0119 A[PHI: r2 r14
  0x0119: PHI (r2v2 ??) = (r2v23 ??), (r2v24 ??), (r2v25 ??), (r2v26 ??) binds: [B:61:0x0110, B:50:0x00e0, B:58:0x010b, B:59:0x010d] A[DONT_GENERATE, DONT_INLINE]
  0x0119: PHI (r14v2 ??) = (r14v22 ??), (r14v23 ??), (r14v24 ??), (r14v25 ??) binds: [B:61:0x0110, B:50:0x00e0, B:58:0x010b, B:59:0x010d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:65:0x012c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v0, types: [com.streamflixreborn.streamflix.models.Video$Server, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v11 */
    /* JADX WARN: Type inference failed for: r14v14, types: [yh3] */
    /* JADX WARN: Type inference failed for: r14v2, types: [yh3] */
    /* JADX WARN: Type inference failed for: r14v20 */
    /* JADX WARN: Type inference failed for: r14v21 */
    /* JADX WARN: Type inference failed for: r14v22 */
    /* JADX WARN: Type inference failed for: r14v23 */
    /* JADX WARN: Type inference failed for: r14v24 */
    /* JADX WARN: Type inference failed for: r14v25 */
    /* JADX WARN: Type inference failed for: r14v27 */
    /* JADX WARN: Type inference failed for: r14v28 */
    /* JADX WARN: Type inference failed for: r14v7 */
    /* JADX WARN: Type inference failed for: r14v9 */
    /* JADX WARN: Type inference failed for: r15v4, types: [com.streamflixreborn.streamflix.extractors.Extractor$Companion] */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v14, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v18, types: [com.streamflixreborn.streamflix.models.Video$Server] */
    /* JADX WARN: Type inference failed for: r2v2, types: [com.streamflixreborn.streamflix.models.Video$Server] */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r2v24 */
    /* JADX WARN: Type inference failed for: r2v25 */
    /* JADX WARN: Type inference failed for: r2v26 */
    /* JADX WARN: Type inference failed for: r2v27 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getVideo(Video.Server server, qj0<? super Video> qj0Var) throws Exception {
        C01491 c01491;
        ?? r14;
        ?? r2;
        Object objExtract;
        yh3 yh3Var;
        ?? r3;
        yh3 yh3Var2;
        yh3 yh3Var3;
        ?? r15;
        boolean zW;
        String str;
        String strI0;
        if (qj0Var instanceof C01491) {
            c01491 = (C01491) qj0Var;
            int i = c01491.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c01491.label = i - Integer.MIN_VALUE;
            } else {
                c01491 = new C01491(qj0Var);
            }
        } else {
            c01491 = new C01491(qj0Var);
        }
        Object objG = c01491.result;
        tk0 tk0Var = tk0.R;
        ?? r4 = c01491.label;
        try {
            if (r4 != 0) {
                if (r4 == 1) {
                    yh3Var2 = (yh3) c01491.L$1;
                    r3 = (Video.Server) c01491.L$0;
                    try {
                        o56.d(objG);
                        r3 = r3;
                        yh3Var2 = yh3Var2;
                    } catch (Exception e) {
                        yh3Var = yh3Var2;
                        server = r3;
                        e = e;
                        sc0.r("getVideo iframe unwrap error: ", e.getMessage(), TAG);
                        r15 = server;
                        yh3Var3 = yh3Var;
                        r3 = r15;
                        yh3Var2 = yh3Var3;
                    }
                } else {
                    if (r4 != 2) {
                        if (r4 != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        o56.d(objG);
                        return objG;
                    }
                    yh3 yh3Var4 = (yh3) c01491.L$1;
                    Video.Server server2 = (Video.Server) c01491.L$0;
                    o56.d(objG);
                    r4 = server2;
                    server = yh3Var4;
                }
                str = (String) objG;
                if (str == null) {
                    str = "";
                }
                String strF0 = c24.f0(str, "window.location.replace(\"", "");
                strI0 = c24.i0(strF0, "\"", strF0);
                r2 = r4;
                r14 = server;
                if (strI0.length() > 0) {
                    server.R = strI0;
                    r2 = r4;
                    r14 = server;
                }
                ?? r16 = Extractor.Companion;
                String str2 = (String) r14.R;
                c01491.L$0 = null;
                c01491.L$1 = null;
                c01491.label = 3;
                objExtract = r16.extract(str2, r2, c01491);
                if (objExtract == tk0Var) {
                    return tk0Var;
                }
                return objExtract;
            }
            o56.d(objG);
            yh3Var = new yh3();
            String id = server.getId();
            yh3Var.R = id;
            r15 = server;
            yh3Var3 = yh3Var;
            if (c24.w(id, "/player.php?", false)) {
                try {
                    zq0 zq0Var = jw0.b;
                    CuevanaEuProvider$getVideo$html$1 cuevanaEuProvider$getVideo$html$1 = new CuevanaEuProvider$getVideo$html$1(yh3Var, null);
                    c01491.L$0 = server;
                    c01491.L$1 = yh3Var;
                    c01491.label = 1;
                    Object objG2 = l46.g(zq0Var, cuevanaEuProvider$getVideo$html$1, c01491);
                    if (objG2 != tk0Var) {
                        r3 = server;
                        yh3Var2 = yh3Var;
                        objG = objG2;
                    }
                } catch (Exception e2) {
                    e = e2;
                    sc0.r("getVideo iframe unwrap error: ", e.getMessage(), TAG);
                    r15 = server;
                    yh3Var3 = yh3Var;
                    r3 = r15;
                    yh3Var2 = yh3Var3;
                }
            } else {
                r3 = r15;
                yh3Var2 = yh3Var3;
                zW = c24.w((CharSequence) yh3Var2.R, "app.mysync.mov/stream/", false);
                r2 = r3;
                r14 = yh3Var2;
                if (zW) {
                    zq0 zq0Var2 = jw0.b;
                    CuevanaEuProvider$getVideo$html$2 cuevanaEuProvider$getVideo$html$2 = new CuevanaEuProvider$getVideo$html$2(yh3Var2, null);
                    c01491.L$0 = r3;
                    c01491.L$1 = yh3Var2;
                    c01491.label = 2;
                    objG = l46.g(zq0Var2, cuevanaEuProvider$getVideo$html$2, c01491);
                    r4 = r3;
                    server = yh3Var2;
                    if (objG == tk0Var) {
                        str = (String) objG;
                        if (str == null) {
                            str = "";
                        }
                        String strF1 = c24.f0(str, "window.location.replace(\"", "");
                        strI0 = c24.i0(strF1, "\"", strF1);
                        r2 = r4;
                        r14 = server;
                        if (strI0.length() > 0) {
                            server.R = strI0;
                            r2 = r4;
                            r14 = server;
                        }
                        ?? r17 = Extractor.Companion;
                        String str3 = (String) r14.R;
                        c01491.L$0 = null;
                        c01491.L$1 = null;
                        c01491.label = 3;
                        objExtract = r17.extract(str3, r2, c01491);
                        if (objExtract == tk0Var) {
                            return objExtract;
                        }
                    }
                } else {
                    ?? r18 = Extractor.Companion;
                    String str4 = (String) r14.R;
                    c01491.L$0 = null;
                    c01491.L$1 = null;
                    c01491.label = 3;
                    objExtract = r18.extract(str4, r2, c01491);
                    if (objExtract == tk0Var) {
                        return objExtract;
                    }
                }
            }
            return tk0Var;
            String str5 = (String) objG;
            if (str5 == null) {
                str5 = "";
            }
            ni3 ni3Var = ni3.IGNORE_CASE;
            Pattern patternCompile = Pattern.compile("<iframe[^>]+src=\"([^\"]+)\"", hl0.y(2));
            xv1.e(patternCompile, "compile(...)");
            Matcher matcher = patternCompile.matcher(str5);
            xv1.e(matcher, "matcher(...)");
            b92 b92VarA = b56.a(matcher, 0, str5);
            String str6 = b92VarA != null ? (String) ic0.W(1, b92VarA.a()) : null;
            if (str6 != null && !c24.J(str6)) {
                yh3Var2.R = str6;
            }
            zW = c24.w((CharSequence) yh3Var2.R, "app.mysync.mov/stream/", false);
            r2 = r3;
            r14 = yh3Var2;
            if (zW) {
                zq0 zq0Var3 = jw0.b;
                CuevanaEuProvider$getVideo$html$2 cuevanaEuProvider$getVideo$html$3 = new CuevanaEuProvider$getVideo$html$2(yh3Var2, null);
                c01491.L$0 = r3;
                c01491.L$1 = yh3Var2;
                c01491.label = 2;
                objG = l46.g(zq0Var3, cuevanaEuProvider$getVideo$html$3, c01491);
                r4 = r3;
                server = yh3Var2;
                if (objG == tk0Var) {
                    str = (String) objG;
                    if (str == null) {
                        str = "";
                    }
                    String strF2 = c24.f0(str, "window.location.replace(\"", "");
                    strI0 = c24.i0(strF2, "\"", strF2);
                    r2 = r4;
                    r14 = server;
                    if (strI0.length() > 0) {
                        server.R = strI0;
                        r2 = r4;
                        r14 = server;
                    }
                    ?? r19 = Extractor.Companion;
                    String str7 = (String) r14.R;
                    c01491.L$0 = null;
                    c01491.L$1 = null;
                    c01491.label = 3;
                    objExtract = r19.extract(str7, r2, c01491);
                    if (objExtract == tk0Var) {
                        return objExtract;
                    }
                }
            } else {
                ?? r110 = Extractor.Companion;
                String str8 = (String) r14.R;
                c01491.L$0 = null;
                c01491.L$1 = null;
                c01491.label = 3;
                objExtract = r110.extract(str8, r2, c01491);
                if (objExtract == tk0Var) {
                    return objExtract;
                }
            }
        } catch (Exception e3) {
            sc0.r("getVideo redirect error: ", e3.getMessage(), TAG);
            r2 = r4;
            r14 = server;
        }
        return tk0Var;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x022e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:104:0x021c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:46:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:47:0x01d7 A[Catch: Exception -> 0x01f5, TRY_LEAVE, TryCatch #2 {Exception -> 0x01f5, blocks: (B:44:0x01d2, B:47:0x01d7), top: B:90:0x01d2 }] */
    /* JADX WARN: Code duplicated, block: B:53:0x020d  */
    /* JADX WARN: Code duplicated, block: B:58:0x0222  */
    /* JADX WARN: Code duplicated, block: B:64:0x0239  */
    /* JADX WARN: Code duplicated, block: B:66:0x023c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:70:0x0268  */
    /* JADX WARN: Code duplicated, block: B:74:0x027e A[Catch: Exception -> 0x0300, TryCatch #0 {Exception -> 0x0300, blocks: (B:13:0x0033, B:71:0x0269, B:72:0x0278, B:74:0x027e, B:76:0x02a0, B:82:0x02fb, B:77:0x02c8, B:79:0x02ce, B:67:0x023d), top: B:86:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:76:0x02a0 A[Catch: Exception -> 0x0300, TryCatch #0 {Exception -> 0x0300, blocks: (B:13:0x0033, B:71:0x0269, B:72:0x0278, B:74:0x027e, B:76:0x02a0, B:82:0x02fb, B:77:0x02c8, B:79:0x02ce, B:67:0x023d), top: B:86:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:77:0x02c8 A[Catch: Exception -> 0x0300, TryCatch #0 {Exception -> 0x0300, blocks: (B:13:0x0033, B:71:0x0269, B:72:0x0278, B:74:0x027e, B:76:0x02a0, B:82:0x02fb, B:77:0x02c8, B:79:0x02ce, B:67:0x023d), top: B:86:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:79:0x02ce A[Catch: Exception -> 0x0300, TryCatch #0 {Exception -> 0x0300, blocks: (B:13:0x0033, B:71:0x0269, B:72:0x0278, B:74:0x027e, B:76:0x02a0, B:82:0x02fb, B:77:0x02c8, B:79:0x02ce, B:67:0x023d), top: B:86:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Code duplicated, block: B:80:0x02f8  */
    /* JADX WARN: Code duplicated, block: B:96:0x02fb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:99:0x0278 A[SYNTHETIC] */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object search(String str, int i, qj0<? super List<? extends AppAdapter.Item>> qj0Var) {
        C01511 c01511;
        String str2;
        CuevanaEuProvider cuevanaEuProvider;
        cq1 cq1VarC;
        Object data;
        FastApiPageData fastApiPageData;
        CuevanaEuProvider cuevanaEuProvider2;
        List<FastApiSinglePost> posts;
        ArrayList arrayList;
        Iterator<T> it;
        AppAdapter.Item itemFastApiPostToItem;
        String str3;
        ArrayList arrayList2;
        String str4;
        CuevanaEuProvider cuevanaEuProvider3;
        String strExtractTitle;
        String strExtractPoster;
        AppAdapter.Item tvShow;
        String str5 = str;
        if (qj0Var instanceof C01511) {
            c01511 = (C01511) qj0Var;
            int i2 = c01511.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c01511.label = i2 - Integer.MIN_VALUE;
            } else {
                c01511 = new C01511(qj0Var);
            }
        } else {
            c01511 = new C01511(qj0Var);
        }
        Object objG = c01511.result;
        tk0 tk0Var = tk0.R;
        int i3 = c01511.label;
        try {
            if (i3 != 0) {
                if (i3 == 1) {
                    String str6 = (String) c01511.L$2;
                    String str7 = (String) c01511.L$1;
                    CuevanaEuProvider cuevanaEuProvider4 = (CuevanaEuProvider) c01511.L$0;
                    try {
                        o56.d(objG);
                        str2 = str6;
                        str5 = str7;
                        cuevanaEuProvider = cuevanaEuProvider4;
                        try {
                            str3 = (String) objG;
                            if (str3 == null) {
                                data = null;
                            } else {
                                qx1 qx1Var = json;
                                qx1Var.getClass();
                                data = ((FastApiEnvelope) qx1Var.a(FastApiEnvelope.Companion.serializer(FastApiPageData.Companion.serializer()), str3)).getData();
                            }
                        } catch (Exception e) {
                            e = e;
                            Log.e(TAG, sc0.g("getFastApi error for ", str2, ": ", e.getMessage()), e);
                        }
                    } catch (Exception e2) {
                        e = e2;
                        str2 = str6;
                        str5 = str7;
                        cuevanaEuProvider = cuevanaEuProvider4;
                        Log.e(TAG, sc0.g("getFastApi error for ", str2, ": ", e.getMessage()), e);
                        data = null;
                        fastApiPageData = (FastApiPageData) data;
                        if (fastApiPageData != null) {
                            arrayList = new ArrayList();
                            it = posts.iterator();
                            while (it.hasNext()) {
                                itemFastApiPostToItem = cuevanaEuProvider.fastApiPostToItem((FastApiSinglePost) it.next());
                                if (itemFastApiPostToItem != null) {
                                    arrayList.add(itemFastApiPostToItem);
                                }
                            }
                            if (arrayList.isEmpty()) {
                                arrayList = null;
                            }
                            if (arrayList != null) {
                                return arrayList;
                            }
                        }
                        CuevanaEuService service = cuevanaEuProvider.getService();
                        String str8 = cuevanaEuProvider.getBaseUrl() + "/?s=" + str5;
                        c01511.L$0 = cuevanaEuProvider;
                        c01511.L$1 = null;
                        c01511.L$2 = null;
                        c01511.label = 2;
                        objG = service.getPage(str8, c01511);
                        if (objG != tk0Var) {
                            cuevanaEuProvider2 = cuevanaEuProvider;
                            List<vk4> articles = cuevanaEuProvider2.parseArticles((bx0) objG);
                            arrayList2 = new ArrayList();
                            for (vk4 vk4Var : articles) {
                                c11 c11Var = (c11) vk4Var.R;
                                c11 c11Var2 = (c11) vk4Var.S;
                                str4 = (String) vk4Var.T;
                                cuevanaEuProvider3 = INSTANCE;
                                strExtractTitle = cuevanaEuProvider3.extractTitle(c11Var, c11Var2);
                                strExtractPoster = cuevanaEuProvider3.extractPoster(c11Var);
                                if (cuevanaEuProvider3.isMovieHref(str4)) {
                                    tvShow = new Movie(cuevanaEuProvider3.extractId(str4), strExtractTitle, null, null, null, null, null, null, strExtractPoster, null, null, null, null, null, null, null, false, 130812, null);
                                } else if (cuevanaEuProvider3.isTvShowHref(str4)) {
                                    tvShow = new TvShow(cuevanaEuProvider3.extractId(str4), strExtractTitle, null, null, null, null, null, null, strExtractPoster, null, null, null, null, null, null, null, null, false, 261884, null);
                                } else {
                                    tvShow = null;
                                }
                                if (tvShow != null) {
                                    arrayList2.add(tvShow);
                                }
                            }
                            return arrayList2;
                        }
                        return tk0Var;
                    }
                    fastApiPageData = (FastApiPageData) data;
                    if (fastApiPageData != null && (posts = fastApiPageData.getPosts()) != null) {
                        arrayList = new ArrayList();
                        it = posts.iterator();
                        while (it.hasNext()) {
                            itemFastApiPostToItem = cuevanaEuProvider.fastApiPostToItem((FastApiSinglePost) it.next());
                            if (itemFastApiPostToItem != null) {
                                arrayList.add(itemFastApiPostToItem);
                            }
                        }
                        if (arrayList.isEmpty()) {
                            arrayList = null;
                        }
                        if (arrayList != null) {
                            return arrayList;
                        }
                    }
                    CuevanaEuService service2 = cuevanaEuProvider.getService();
                    String str9 = cuevanaEuProvider.getBaseUrl() + "/?s=" + str5;
                    c01511.L$0 = cuevanaEuProvider;
                    c01511.L$1 = null;
                    c01511.L$2 = null;
                    c01511.label = 2;
                    objG = service2.getPage(str9, c01511);
                    if (objG != tk0Var) {
                        cuevanaEuProvider2 = cuevanaEuProvider;
                    }
                    return tk0Var;
                }
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                cuevanaEuProvider2 = (CuevanaEuProvider) c01511.L$0;
                o56.d(objG);
                List<vk4> articles2 = cuevanaEuProvider2.parseArticles((bx0) objG);
                arrayList2 = new ArrayList();
                while (r0.hasNext()) {
                    c11 c11Var3 = (c11) vk4Var.R;
                    c11 c11Var4 = (c11) vk4Var.S;
                    str4 = (String) vk4Var.T;
                    cuevanaEuProvider3 = INSTANCE;
                    strExtractTitle = cuevanaEuProvider3.extractTitle(c11Var3, c11Var4);
                    strExtractPoster = cuevanaEuProvider3.extractPoster(c11Var3);
                    if (cuevanaEuProvider3.isMovieHref(str4)) {
                        tvShow = new Movie(cuevanaEuProvider3.extractId(str4), strExtractTitle, null, null, null, null, null, null, strExtractPoster, null, null, null, null, null, null, null, false, 130812, null);
                    } else if (cuevanaEuProvider3.isTvShowHref(str4)) {
                        tvShow = new TvShow(cuevanaEuProvider3.extractId(str4), strExtractTitle, null, null, null, null, null, null, strExtractPoster, null, null, null, null, null, null, null, null, false, 261884, null);
                    } else {
                        tvShow = null;
                    }
                    if (tvShow != null) {
                        arrayList2.add(tvShow);
                    }
                }
                return arrayList2;
            }
            o56.d(objG);
            if (c24.J(str5)) {
                return jc0.v(new Genre("accion", "Acción", null, 4, null), new Genre("aventura", "Aventura", null, 4, null), new Genre("animacion", "Animación", null, 4, null), new Genre("ciencia-ficcion", "Ciencia Ficción", null, 4, null), new Genre("comedia", "Comedia", null, 4, null), new Genre("crimen", "Crimen", null, 4, null), new Genre("documental", "Documental", null, 4, null), new Genre("drama", "Drama", null, 4, null), new Genre("familia", "Familia", null, 4, null), new Genre("fantasia", "Fantasía", null, 4, null), new Genre("misterio", "Misterio", null, 4, null), new Genre("romance", "Romance", null, 4, null), new Genre("suspense", "Suspenso", null, 4, null), new Genre("terror", "Terror", null, 4, null));
            }
            str2 = "/search";
            Map mapE = q82.e(new qw2("q", str5), new qw2(TMDb3.Params.Key.PAGE, String.valueOf(i)), new qw2("postType", "any"), new qw2("postsPerPage", "24"));
            try {
                String str10 = getBaseUrl() + "/wp-api/v1";
                xv1.f(str10, "<this>");
                try {
                    bq1 bq1Var = new bq1();
                    bq1Var.f(null, str10);
                    cq1VarC = bq1Var.c();
                } catch (IllegalArgumentException unused) {
                    cq1VarC = null;
                }
                if (cq1VarC == null) {
                    cuevanaEuProvider = this;
                    data = null;
                    fastApiPageData = (FastApiPageData) data;
                    if (fastApiPageData != null) {
                        arrayList = new ArrayList();
                        it = posts.iterator();
                        while (it.hasNext()) {
                            itemFastApiPostToItem = cuevanaEuProvider.fastApiPostToItem((FastApiSinglePost) it.next());
                            if (itemFastApiPostToItem != null) {
                                arrayList.add(itemFastApiPostToItem);
                            }
                        }
                        if (arrayList.isEmpty()) {
                            arrayList = null;
                        }
                        if (arrayList != null) {
                            return arrayList;
                        }
                    }
                    CuevanaEuService service3 = cuevanaEuProvider.getService();
                    String str11 = cuevanaEuProvider.getBaseUrl() + "/?s=" + str5;
                    c01511.L$0 = cuevanaEuProvider;
                    c01511.L$1 = null;
                    c01511.L$2 = null;
                    c01511.label = 2;
                    objG = service3.getPage(str11, c01511);
                    if (objG != tk0Var) {
                        cuevanaEuProvider2 = cuevanaEuProvider;
                        List<vk4> articles3 = cuevanaEuProvider2.parseArticles((bx0) objG);
                        arrayList2 = new ArrayList();
                        while (r0.hasNext()) {
                            c11 c11Var5 = (c11) vk4Var.R;
                            c11 c11Var6 = (c11) vk4Var.S;
                            str4 = (String) vk4Var.T;
                            cuevanaEuProvider3 = INSTANCE;
                            strExtractTitle = cuevanaEuProvider3.extractTitle(c11Var5, c11Var6);
                            strExtractPoster = cuevanaEuProvider3.extractPoster(c11Var5);
                            if (cuevanaEuProvider3.isMovieHref(str4)) {
                                tvShow = new Movie(cuevanaEuProvider3.extractId(str4), strExtractTitle, null, null, null, null, null, null, strExtractPoster, null, null, null, null, null, null, null, false, 130812, null);
                            } else if (cuevanaEuProvider3.isTvShowHref(str4)) {
                                tvShow = new TvShow(cuevanaEuProvider3.extractId(str4), strExtractTitle, null, null, null, null, null, null, strExtractPoster, null, null, null, null, null, null, null, null, false, 261884, null);
                            } else {
                                tvShow = null;
                            }
                            if (tvShow != null) {
                                arrayList2.add(tvShow);
                            }
                        }
                        return arrayList2;
                    }
                } else {
                    bq1 bq1VarF = cq1VarC.f();
                    bq1VarF.a(c24.u0("/search", '/'));
                    for (Map.Entry entry : mapE.entrySet()) {
                        bq1VarF.b((String) entry.getKey(), (String) entry.getValue());
                    }
                    cq1 cq1VarC2 = bq1VarF.c();
                    zq0 zq0Var = jw0.b;
                    CuevanaEuProvider$getFastApi$body$1 cuevanaEuProvider$getFastApi$body$1 = new CuevanaEuProvider$getFastApi$body$1(cq1VarC2, null);
                    c01511.L$0 = this;
                    c01511.L$1 = str5;
                    c01511.L$2 = "/search";
                    c01511.label = 1;
                    objG = l46.g(zq0Var, cuevanaEuProvider$getFastApi$body$1, c01511);
                    if (objG != tk0Var) {
                        cuevanaEuProvider = this;
                        str3 = (String) objG;
                        if (str3 == null) {
                            data = null;
                        } else {
                            qx1 qx1Var2 = json;
                            qx1Var2.getClass();
                            data = ((FastApiEnvelope) qx1Var2.a(FastApiEnvelope.Companion.serializer(FastApiPageData.Companion.serializer()), str3)).getData();
                        }
                        fastApiPageData = (FastApiPageData) data;
                        if (fastApiPageData != null) {
                            arrayList = new ArrayList();
                            it = posts.iterator();
                            while (it.hasNext()) {
                                itemFastApiPostToItem = cuevanaEuProvider.fastApiPostToItem((FastApiSinglePost) it.next());
                                if (itemFastApiPostToItem != null) {
                                    arrayList.add(itemFastApiPostToItem);
                                }
                            }
                            if (arrayList.isEmpty()) {
                                arrayList = null;
                            }
                            if (arrayList != null) {
                                return arrayList;
                            }
                        }
                        CuevanaEuService service4 = cuevanaEuProvider.getService();
                        String str12 = cuevanaEuProvider.getBaseUrl() + "/?s=" + str5;
                        c01511.L$0 = cuevanaEuProvider;
                        c01511.L$1 = null;
                        c01511.L$2 = null;
                        c01511.label = 2;
                        objG = service4.getPage(str12, c01511);
                        if (objG != tk0Var) {
                            cuevanaEuProvider2 = cuevanaEuProvider;
                            List<vk4> articles4 = cuevanaEuProvider2.parseArticles((bx0) objG);
                            arrayList2 = new ArrayList();
                            while (r0.hasNext()) {
                                c11 c11Var7 = (c11) vk4Var.R;
                                c11 c11Var8 = (c11) vk4Var.S;
                                str4 = (String) vk4Var.T;
                                cuevanaEuProvider3 = INSTANCE;
                                strExtractTitle = cuevanaEuProvider3.extractTitle(c11Var7, c11Var8);
                                strExtractPoster = cuevanaEuProvider3.extractPoster(c11Var7);
                                if (cuevanaEuProvider3.isMovieHref(str4)) {
                                    tvShow = new Movie(cuevanaEuProvider3.extractId(str4), strExtractTitle, null, null, null, null, null, null, strExtractPoster, null, null, null, null, null, null, null, false, 130812, null);
                                } else if (cuevanaEuProvider3.isTvShowHref(str4)) {
                                    tvShow = new TvShow(cuevanaEuProvider3.extractId(str4), strExtractTitle, null, null, null, null, null, null, strExtractPoster, null, null, null, null, null, null, null, null, false, 261884, null);
                                } else {
                                    tvShow = null;
                                }
                                if (tvShow != null) {
                                    arrayList2.add(tvShow);
                                }
                            }
                            return arrayList2;
                        }
                    }
                }
            } catch (Exception e3) {
                e = e3;
                cuevanaEuProvider = this;
                Log.e(TAG, sc0.g("getFastApi error for ", str2, ": ", e.getMessage()), e);
                data = null;
                fastApiPageData = (FastApiPageData) data;
                if (fastApiPageData != null) {
                    arrayList = new ArrayList();
                    it = posts.iterator();
                    while (it.hasNext()) {
                        itemFastApiPostToItem = cuevanaEuProvider.fastApiPostToItem((FastApiSinglePost) it.next());
                        if (itemFastApiPostToItem != null) {
                            arrayList.add(itemFastApiPostToItem);
                        }
                    }
                    if (arrayList.isEmpty()) {
                        arrayList = null;
                    }
                    if (arrayList != null) {
                        return arrayList;
                    }
                }
                CuevanaEuService service5 = cuevanaEuProvider.getService();
                String str13 = cuevanaEuProvider.getBaseUrl() + "/?s=" + str5;
                c01511.L$0 = cuevanaEuProvider;
                c01511.L$1 = null;
                c01511.L$2 = null;
                c01511.label = 2;
                objG = service5.getPage(str13, c01511);
                if (objG != tk0Var) {
                    cuevanaEuProvider2 = cuevanaEuProvider;
                    List<vk4> articles5 = cuevanaEuProvider2.parseArticles((bx0) objG);
                    arrayList2 = new ArrayList();
                    while (r0.hasNext()) {
                        c11 c11Var9 = (c11) vk4Var.R;
                        c11 c11Var10 = (c11) vk4Var.S;
                        str4 = (String) vk4Var.T;
                        cuevanaEuProvider3 = INSTANCE;
                        strExtractTitle = cuevanaEuProvider3.extractTitle(c11Var9, c11Var10);
                        strExtractPoster = cuevanaEuProvider3.extractPoster(c11Var9);
                        if (cuevanaEuProvider3.isMovieHref(str4)) {
                            tvShow = new Movie(cuevanaEuProvider3.extractId(str4), strExtractTitle, null, null, null, null, null, null, strExtractPoster, null, null, null, null, null, null, null, false, 130812, null);
                        } else if (cuevanaEuProvider3.isTvShowHref(str4)) {
                            tvShow = new TvShow(cuevanaEuProvider3.extractId(str4), strExtractTitle, null, null, null, null, null, null, strExtractPoster, null, null, null, null, null, null, null, null, false, 261884, null);
                        } else {
                            tvShow = null;
                        }
                        if (tvShow != null) {
                            arrayList2.add(tvShow);
                        }
                    }
                    return arrayList2;
                }
                return tk0Var;
            }
            return tk0Var;
        } catch (Exception unused2) {
            return j21.R;
        }
    }
}
