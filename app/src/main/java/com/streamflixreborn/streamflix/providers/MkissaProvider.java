package com.streamflixreborn.streamflix.providers;

import android.util.Base64;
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
import com.streamflixreborn.streamflix.utils.ArtworkRequestHeaders;
import com.streamflixreborn.streamflix.utils.DnsResolver;
import com.streamflixreborn.streamflix.utils.TMDb3;
import defpackage.ae3;
import defpackage.as3;
import defpackage.at0;
import defpackage.c24;
import defpackage.cd2;
import defpackage.ck3;
import defpackage.cm3;
import defpackage.d24;
import defpackage.df1;
import defpackage.dm3;
import defpackage.dz;
import defpackage.e86;
import defpackage.ew2;
import defpackage.gk3;
import defpackage.hk3;
import defpackage.ic0;
import defpackage.im0;
import defpackage.j21;
import defpackage.j24;
import defpackage.jc0;
import defpackage.k24;
import defpackage.kc0;
import defpackage.l46;
import defpackage.lv1;
import defpackage.ma1;
import defpackage.me3;
import defpackage.mg1;
import defpackage.mv1;
import defpackage.mx2;
import defpackage.o56;
import defpackage.ok5;
import defpackage.p66;
import defpackage.p93;
import defpackage.pu4;
import defpackage.q46;
import defpackage.q82;
import defpackage.qj0;
import defpackage.qw2;
import defpackage.r74;
import defpackage.rf1;
import defpackage.rn0;
import defpackage.rw1;
import defpackage.s66;
import defpackage.sc0;
import defpackage.sj0;
import defpackage.sk0;
import defpackage.su;
import defpackage.t00;
import defpackage.tj2;
import defpackage.tk0;
import defpackage.tk1;
import defpackage.tp0;
import defpackage.tt2;
import defpackage.tw1;
import defpackage.u02;
import defpackage.u80;
import defpackage.ul3;
import defpackage.ut2;
import defpackage.ux;
import defpackage.v54;
import defpackage.v66;
import defpackage.vr3;
import defpackage.wl3;
import defpackage.xj4;
import defpackage.xr3;
import defpackage.xv1;
import defpackage.yg;
import defpackage.zg;
import java.io.File;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import javax.crypto.Cipher;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class MkissaProvider implements Provider {
    private static final String API_URL = "https://api.allanime.day/";
    private static final String CLOCK_URL = "https://allanime.day";
    private static final String DETAIL_HASH = "043448386c7a686bc2aabfbb6b80f6074e795d350df48015023b079527b0848a";
    private static final String DETAIL_QUERY;
    private static final String GENRE_HASH = "ff61a63ff776f334f80c1e6ad1aa49ef71eab831e235e5d6ec679eae5b83450f";
    private static final int HOME_ROW_LIMIT = 20;
    private static final int HOME_TAG_LIMIT = 20;
    private static final String IMAGE_URL = "https://aln.youtube-anime.com";
    public static final MkissaProvider INSTANCE = new MkissaProvider();
    private static final tj2 JSON_MEDIA_TYPE;
    private static final String POPULAR_DAILY_HASH = "a0aca6827cc9a3ad7bc711da4d200a04adea8f1a7545dc418d5e92e74c3aad15";
    private static final String POPULAR_DAILY_QUERY;
    private static final String POPULAR_HASH = "ac2c75884a11fca5707ce4ad10f2e3e2aae31e42af5e4d9c511a4a5e708e4c6d";
    private static final String RANDOM_QUERY;
    private static final String SEARCH_HASH = "a24c500a1b765c68ae1d8dd85174931f661c71369c89b92b88b75a725afc471c";
    private static final String SEARCH_QUERY;
    private static final String SHOW_FIELDS;
    private static final String SOURCE_HASH = "d405d0edd690624b66baba3068e0edc3ac90f1597d898a1ec8db4e5c43c00fec";
    private static final String SOURCE_QUERY;
    private static final String TAG = "MkissaProvider";
    private static final String TAGS_QUERY;
    private static final String TAG_QUERY;
    private static final String baseUrl;
    private static final List<String> browseTranslationTypes;
    private static final List<HomeTag> fallbackHomeTags;
    private static final List<Genre> genres;
    private static final String language;
    private static final String logo;
    private static final String name;
    private static final MkissaService service;
    private static final ut2 sourceResolverClient;
    private static final List<String> translationTypes;

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class AvailableEpisodes {
        private final int count;
        private final String translation;

        public AvailableEpisodes(String str, int i) {
            xv1.f(str, "translation");
            this.translation = str;
            this.count = i;
        }

        public static /* synthetic */ AvailableEpisodes copy$default(AvailableEpisodes availableEpisodes, String str, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = availableEpisodes.translation;
            }
            if ((i2 & 2) != 0) {
                i = availableEpisodes.count;
            }
            return availableEpisodes.copy(str, i);
        }

        public final String component1() {
            return this.translation;
        }

        public final int component2() {
            return this.count;
        }

        public final AvailableEpisodes copy(String str, int i) {
            xv1.f(str, "translation");
            return new AvailableEpisodes(str, i);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof AvailableEpisodes)) {
                return false;
            }
            AvailableEpisodes availableEpisodes = (AvailableEpisodes) obj;
            return xv1.a(this.translation, availableEpisodes.translation) && this.count == availableEpisodes.count;
        }

        public final int getCount() {
            return this.count;
        }

        public final String getTranslation() {
            return this.translation;
        }

        public int hashCode() {
            return Integer.hashCode(this.count) + (this.translation.hashCode() * 31);
        }

        public String toString() {
            return "AvailableEpisodes(translation=" + this.translation + ", count=" + this.count + ")";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public interface MkissaService {
        @tk1({"Accept: application/json", "Origin: https://mkissa.to", "Referer: https://mkissa.to/", "User-Agent: Mozilla/5.0"})
        @mg1("api")
        Object api(@me3("variables") String str, @me3("extensions") String str2, qj0<? super String> qj0Var);

        @tk1({"Accept: application/json", "Content-Type: application/json", "Origin: https://mkissa.to", "Referer: https://mkissa.to/", "User-Agent: Mozilla/5.0"})
        @ew2("api")
        Object apiPost(@su hk3 hk3Var, qj0<? super String> qj0Var);
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.MkissaProvider$api$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.MkissaProvider", f = "MkissaProvider.kt", l = {627, 639}, m = "api")
    public static final class AnonymousClass1 extends sj0 {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(qj0<? super AnonymousClass1> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MkissaProvider.this.api(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.MkissaProvider$asSequence$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.MkissaProvider$asSequence$1", f = "MkissaProvider.kt", l = {1015}, m = "invokeSuspend")
    public static final class C03221 extends cm3 implements rf1 {
        final /* synthetic */ rw1 $this_asSequence;
        int I$0;
        int I$1;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C03221(rw1 rw1Var, qj0<? super C03221> qj0Var) {
            super(2, qj0Var);
            this.$this_asSequence = rw1Var;
        }

        @Override // defpackage.nr
        public final qj0<pu4> create(Object obj, qj0<?> qj0Var) {
            C03221 c03221 = new C03221(this.$this_asSequence, qj0Var);
            c03221.L$0 = obj;
            return c03221;
        }

        @Override // defpackage.rf1
        public final Object invoke(xr3 xr3Var, qj0<? super pu4> qj0Var) {
            return ((C03221) create(xr3Var, qj0Var)).invokeSuspend(pu4.a);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            xr3 xr3Var;
            int size;
            int i;
            tk0 tk0Var = tk0.R;
            int i2 = this.label;
            if (i2 == 0) {
                o56.d(obj);
                xr3Var = (xr3) this.L$0;
                size = this.$this_asSequence.R.size();
                i = 0;
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                size = this.I$1;
                int i3 = this.I$0;
                xr3Var = (xr3) this.L$0;
                o56.d(obj);
                i = i3 + 1;
            }
            if (i >= size) {
                return pu4.a;
            }
            Object objH = this.$this_asSequence.h(i);
            this.L$0 = xr3Var;
            this.I$0 = i;
            this.I$1 = size;
            this.label = 1;
            xr3Var.b(objH, this);
            return tk0Var;
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.MkissaProvider$firstStringOrNull$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class C03231 extends u02 implements df1 {
        public static final C03231 INSTANCE = new C03231();

        public C03231() {
            super(1);
        }

        @Override // defpackage.df1
        public final String invoke(Object obj) {
            if (obj instanceof String) {
                return (String) obj;
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.MkissaProvider$firstStringOrNull$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class AnonymousClass2 extends u02 implements df1 {
        public static final AnonymousClass2 INSTANCE = new AnonymousClass2();

        public AnonymousClass2() {
            super(1);
        }

        @Override // defpackage.df1
        public final String invoke(String str) {
            xv1.f(str, TranslateLanguage.ITALIAN);
            return c24.p0(str).toString();
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.MkissaProvider$getEpisodesBySeason$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.MkissaProvider", f = "MkissaProvider.kt", l = {354}, m = "getEpisodesBySeason")
    public static final class C03241 extends sj0 {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public C03241(qj0<? super C03241> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MkissaProvider.this.getEpisodesBySeason(null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.MkissaProvider$getGenre$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.MkissaProvider", f = "MkissaProvider.kt", l = {363}, m = "getGenre")
    public static final class C03251 extends sj0 {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C03251(qj0<? super C03251> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MkissaProvider.this.getGenre(null, 0, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.MkissaProvider$getHome$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.MkissaProvider$getHome$2", f = "MkissaProvider.kt", l = {284, 325}, m = "invokeSuspend")
    public static final class C03262 extends v54 implements rf1 {
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        int label;

        public C03262(qj0<? super C03262> qj0Var) {
            super(2, qj0Var);
        }

        private static final at0 invokeSuspend$category(sk0 sk0Var, String str, df1 df1Var) {
            return l46.a(sk0Var, null, new MkissaProvider$getHome$2$category$1(str, df1Var, null), 3);
        }

        @Override // defpackage.nr
        public final qj0<pu4> create(Object obj, qj0<?> qj0Var) {
            C03262 c03262 = new C03262(qj0Var);
            c03262.L$0 = obj;
            return c03262;
        }

        @Override // defpackage.rf1
        public final Object invoke(sk0 sk0Var, qj0<? super List<Category>> qj0Var) {
            return ((C03262) create(sk0Var, qj0Var)).invokeSuspend(pu4.a);
        }

        /* JADX WARN: Code duplicated, block: B:26:0x00cf  */
        /* JADX WARN: Code duplicated, block: B:29:0x00e4  */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v0, types: [int] */
        /* JADX WARN: Type inference failed for: r1v1 */
        /* JADX WARN: Type inference failed for: r1v12 */
        /* JADX WARN: Type inference failed for: r1v17 */
        /* JADX WARN: Type inference failed for: r1v18 */
        /* JADX WARN: Type inference failed for: r1v19 */
        /* JADX WARN: Type inference failed for: r1v2, types: [sk0] */
        /* JADX WARN: Type inference failed for: r1v20 */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x00e4 -> B:30:0x00e5). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // defpackage.nr
        public final java.lang.Object invokeSuspend(java.lang.Object r11) {
            /*
                Method dump skipped, instruction units count: 275
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.streamflixreborn.streamflix.providers.MkissaProvider.C03262.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.MkissaProvider$getMovie$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.MkissaProvider", f = "MkissaProvider.kt", l = {343}, m = "getMovie")
    public static final class C03271 extends sj0 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C03271(qj0<? super C03271> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MkissaProvider.this.getMovie(null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.MkissaProvider$getServers$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.MkissaProvider", f = "MkissaProvider.kt", l = {377, 387}, m = "getServers")
    public static final class C03281 extends sj0 {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        public C03281(qj0<? super C03281> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MkissaProvider.this.getServers(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.MkissaProvider$getSourceEntries$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.MkissaProvider", f = "MkissaProvider.kt", l = {415}, m = "getSourceEntries")
    public static final class C03291 extends sj0 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C03291(qj0<? super C03291> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MkissaProvider.this.getSourceEntries(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.MkissaProvider$getSourceEntries$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class C03302 extends u02 implements df1 {
        public static final C03302 INSTANCE = new C03302();

        public C03302() {
            super(1);
        }

        @Override // defpackage.df1
        public final vr3 invoke(rw1 rw1Var) {
            xv1.f(rw1Var, TranslateLanguage.ITALIAN);
            return MkissaProvider.INSTANCE.asSequence(rw1Var);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.MkissaProvider$getSourceEntries$3, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class AnonymousClass3 extends u02 implements df1 {
        public static final AnonymousClass3 INSTANCE = new AnonymousClass3();

        public AnonymousClass3() {
            super(1);
        }

        @Override // defpackage.df1
        public final tw1 invoke(Object obj) {
            if (obj instanceof tw1) {
                return (tw1) obj;
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.MkissaProvider$getSourceEntries$4, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class AnonymousClass4 extends u02 implements df1 {
        public static final AnonymousClass4 INSTANCE = new AnonymousClass4();

        public AnonymousClass4() {
            super(1);
        }

        @Override // defpackage.df1
        public final Boolean invoke(tw1 tw1Var) {
            xv1.f(tw1Var, TranslateLanguage.ITALIAN);
            return Boolean.valueOf(!c24.J(MkissaProvider.INSTANCE.sourceUrl(tw1Var)));
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.MkissaProvider$getVideo$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.MkissaProvider", f = "MkissaProvider.kt", l = {401, 411}, m = "getVideo")
    public static final class C03311 extends sj0 {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C03311(qj0<? super C03311> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MkissaProvider.this.getVideo(null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.MkissaProvider$homeTags$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.MkissaProvider", f = "MkissaProvider.kt", l = {497}, m = "homeTags")
    public static final class C03321 extends sj0 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C03321(qj0<? super C03321> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MkissaProvider.this.homeTags(this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.MkissaProvider$homeTags$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class C03332 extends u02 implements df1 {
        public static final C03332 INSTANCE = new C03332();

        public C03332() {
            super(1);
        }

        @Override // defpackage.df1
        public final tw1 invoke(Object obj) {
            if (obj instanceof tw1) {
                return (tw1) obj;
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.MkissaProvider$homeTags$3, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class C03343 extends u02 implements df1 {
        public static final C03343 INSTANCE = new C03343();

        public C03343() {
            super(1);
        }

        @Override // defpackage.df1
        public final HomeTag invoke(tw1 tw1Var) {
            xv1.f(tw1Var, "tag");
            MkissaProvider mkissaProvider = MkissaProvider.INSTANCE;
            String strStringOrNull = mkissaProvider.stringOrNull(tw1Var, "slug");
            if (strStringOrNull == null) {
                String strStringOrNull2 = mkissaProvider.stringOrNull(tw1Var, "name");
                strStringOrNull = strStringOrNull2 != null ? mkissaProvider.slugify(strStringOrNull2) : null;
                if (strStringOrNull == null) {
                    return null;
                }
            }
            String strStringOrNull3 = mkissaProvider.stringOrNull(tw1Var, "name");
            if (strStringOrNull3 == null || strStringOrNull.equals("movie-anime")) {
                return null;
            }
            String strStringOrNull4 = mkissaProvider.stringOrNull(tw1Var, "tagType");
            return new HomeTag(strStringOrNull, strStringOrNull3, strStringOrNull4 != null ? mkissaProvider.normalizedTagType(strStringOrNull4) : null);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.MkissaProvider$homeTags$4, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class C03354 extends u02 implements df1 {
        public static final C03354 INSTANCE = new C03354();

        public C03354() {
            super(1);
        }

        @Override // defpackage.df1
        public final String invoke(HomeTag homeTag) {
            xv1.f(homeTag, TranslateLanguage.ITALIAN);
            return homeTag.getSlug();
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.MkissaProvider$humanizeSlug$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class C03362 extends u02 implements df1 {
        public static final C03362 INSTANCE = new C03362();

        public C03362() {
            super(1);
        }

        @Override // defpackage.df1
        public final CharSequence invoke(String str) {
            xv1.f(str, "word");
            if (str.length() <= 0) {
                return str;
            }
            StringBuilder sb = new StringBuilder();
            char cCharAt = str.charAt(0);
            sb.append((Object) (Character.isLowerCase(cCharAt) ? p66.e(cCharAt) : String.valueOf(cCharAt)));
            String strSubstring = str.substring(1);
            xv1.e(strSubstring, "substring(...)");
            sb.append(strSubstring);
            return sb.toString();
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.MkissaProvider$parsePopular$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class C03371 extends u02 implements df1 {
        public static final C03371 INSTANCE = new C03371();

        public C03371() {
            super(1);
        }

        @Override // defpackage.df1
        public final tw1 invoke(Object obj) {
            tw1 tw1Var = obj instanceof tw1 ? (tw1) obj : null;
            if (tw1Var != null) {
                return tw1Var.t("anyCard");
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.MkissaProvider$parsePopular$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class C03382 extends u02 implements df1 {
        public static final C03382 INSTANCE = new C03382();

        public C03382() {
            super(1);
        }

        @Override // defpackage.df1
        public final TvShow invoke(tw1 tw1Var) {
            xv1.f(tw1Var, TranslateLanguage.ITALIAN);
            return MkissaProvider.INSTANCE.toTvShow(tw1Var, false);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.MkissaProvider$parseShows$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class C03391 extends u02 implements df1 {
        public static final C03391 INSTANCE = new C03391();

        public C03391() {
            super(1);
        }

        @Override // defpackage.df1
        public final tw1 invoke(Object obj) {
            if (obj instanceof tw1) {
                return (tw1) obj;
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.MkissaProvider$parseShows$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class C03402 extends u02 implements df1 {
        public static final C03402 INSTANCE = new C03402();

        public C03402() {
            super(1);
        }

        @Override // defpackage.df1
        public final Boolean invoke(tw1 tw1Var) {
            xv1.f(tw1Var, TranslateLanguage.ITALIAN);
            return Boolean.valueOf(MkissaProvider.INSTANCE.isAdultContent(tw1Var));
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.MkissaProvider$parseShows$3, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class C03413 extends u02 implements df1 {
        public static final C03413 INSTANCE = new C03413();

        public C03413() {
            super(1);
        }

        @Override // defpackage.df1
        public final TvShow invoke(tw1 tw1Var) {
            xv1.f(tw1Var, TranslateLanguage.ITALIAN);
            return MkissaProvider.INSTANCE.toTvShow(tw1Var, false);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.MkissaProvider$popularByDateRange$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.MkissaProvider", f = "MkissaProvider.kt", l = {462}, m = "popularByDateRange")
    public static final class C03421 extends sj0 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C03421(qj0<? super C03421> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MkissaProvider.this.popularByDateRange(0, 0, 0, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.MkissaProvider$popularShows$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.MkissaProvider", f = "MkissaProvider.kt", l = {451}, m = "popularShows")
    public static final class C03431 extends sj0 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C03431(qj0<? super C03431> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MkissaProvider.this.popularShows(0, 0, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.MkissaProvider$postQuery$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.MkissaProvider", f = "MkissaProvider.kt", l = {648}, m = "postQuery")
    public static final class C03441 extends sj0 {
        int label;
        /* synthetic */ Object result;

        public C03441(qj0<? super C03441> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MkissaProvider.this.postQuery(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.MkissaProvider$randomShows$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.MkissaProvider", f = "MkissaProvider.kt", l = {519}, m = "randomShows")
    public static final class C03451 extends sj0 {
        int I$0;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C03451(qj0<? super C03451> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MkissaProvider.this.randomShows(0, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.MkissaProvider$randomShows$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class C03462 extends u02 implements df1 {
        public static final C03462 INSTANCE = new C03462();

        public C03462() {
            super(1);
        }

        @Override // defpackage.df1
        public final tw1 invoke(Object obj) {
            if (obj instanceof tw1) {
                return (tw1) obj;
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.MkissaProvider$randomShows$3, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class C03473 extends u02 implements df1 {
        public static final C03473 INSTANCE = new C03473();

        public C03473() {
            super(1);
        }

        @Override // defpackage.df1
        public final TvShow invoke(tw1 tw1Var) {
            xv1.f(tw1Var, TranslateLanguage.ITALIAN);
            return MkissaProvider.INSTANCE.toTvShow(tw1Var, false);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.MkissaProvider$resolveSourceUrl$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.MkissaProvider", f = "MkissaProvider.kt", l = {917}, m = "resolveSourceUrl")
    public static final class C03481 extends sj0 {
        int label;
        /* synthetic */ Object result;

        public C03481(qj0<? super C03481> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MkissaProvider.this.resolveSourceUrl(null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.MkissaProvider$searchItems$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.MkissaProvider", f = "MkissaProvider.kt", l = {572}, m = "searchItems")
    public static final class C03491 extends sj0 {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;
        /* synthetic */ Object result;

        public C03491(qj0<? super C03491> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MkissaProvider.this.searchItems(null, 0, 0, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.MkissaProvider$searchMovies$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.MkissaProvider", f = "MkissaProvider.kt", l = {596}, m = "searchMovies")
    public static final class C03501 extends sj0 {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        public C03501(qj0<? super C03501> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MkissaProvider.this.searchMovies(0, 0, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.MkissaProvider$searchShows$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.MkissaProvider", f = "MkissaProvider.kt", l = {551}, m = "searchShows")
    public static final class C03511 extends sj0 {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        int label;
        /* synthetic */ Object result;

        public C03511(qj0<? super C03511> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MkissaProvider.this.searchShows(null, 0, 0, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.MkissaProvider$shouldRetryWithQueryBody$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class C03521 extends u02 implements df1 {
        public static final C03521 INSTANCE = new C03521();

        public C03521() {
            super(1);
        }

        @Override // defpackage.df1
        public final tw1 invoke(Object obj) {
            if (obj instanceof tw1) {
                return (tw1) obj;
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.MkissaProvider$showDetails$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.MkissaProvider", f = "MkissaProvider.kt", l = {610}, m = "showDetails")
    public static final class C03531 extends sj0 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C03531(qj0<? super C03531> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MkissaProvider.this.showDetails(null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.MkissaProvider$showJson$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.MkissaProvider", f = "MkissaProvider.kt", l = {615}, m = "showJson")
    public static final class C03541 extends sj0 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C03541(qj0<? super C03541> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MkissaProvider.this.showJson(null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.MkissaProvider$tagShows$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.MkissaProvider", f = "MkissaProvider.kt", l = {482}, m = "tagShows")
    public static final class C03551 extends sj0 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C03551(qj0<? super C03551> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MkissaProvider.this.tagShows(null, null, null, 0, 0, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.MkissaProvider$toMovieOrNull$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class C03561 extends u02 implements df1 {
        public static final C03561 INSTANCE = new C03561();

        public C03561() {
            super(1);
        }

        @Override // defpackage.df1
        public final String invoke(Object obj) {
            if (obj instanceof String) {
                return (String) obj;
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.MkissaProvider$toMovieOrNull$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class C03572 extends u02 implements df1 {
        public static final C03572 INSTANCE = new C03572();

        public C03572() {
            super(1);
        }

        @Override // defpackage.df1
        public final Genre invoke(String str) {
            xv1.f(str, TranslateLanguage.ITALIAN);
            String lowerCase = str.toLowerCase(Locale.ROOT);
            xv1.e(lowerCase, "toLowerCase(...)");
            return new Genre(k24.q(lowerCase, " ", "_", false), str, null, 4, null);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.MkissaProvider$toTvShow$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class C03581 extends u02 implements df1 {
        public static final C03581 INSTANCE = new C03581();

        public C03581() {
            super(1);
        }

        @Override // defpackage.df1
        public final String invoke(Object obj) {
            if (obj instanceof String) {
                return (String) obj;
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.MkissaProvider$toTvShow$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class C03592 extends u02 implements df1 {
        public static final C03592 INSTANCE = new C03592();

        public C03592() {
            super(1);
        }

        @Override // defpackage.df1
        public final Genre invoke(String str) {
            xv1.f(str, TranslateLanguage.ITALIAN);
            String lowerCase = str.toLowerCase(Locale.ROOT);
            xv1.e(lowerCase, "toLowerCase(...)");
            return new Genre(k24.q(lowerCase, " ", "_", false), str, null, 4, null);
        }
    }

    static {
        Pattern pattern = tj2.d;
        JSON_MEDIA_TYPE = ok5.a("application/json; charset=utf-8");
        translationTypes = jc0.v("sub", "dub", "raw");
        browseTranslationTypes = jc0.v("sub", "dub");
        SHOW_FIELDS = "_id\ntype\nenglishName\nname\nnativeName\nnameOnlyString\naltNames\nslugTime\ndescription\navailableEpisodes\nepisodeCount\nlastEpisodeInfo\nepisodeDuration\nairedStart\nscore\nthumbnail\nbanner\ngenres\nisAdult";
        SEARCH_QUERY = d24.e("\n        query(\n          $search: SearchInput\n          $limit: Int\n          $page: Int\n          $translationType: VaildTranslationTypeEnumType\n          $countryOrigin: VaildCountryOriginEnumType\n          $allowAdult: Boolean\n        ) {\n          shows(\n            search: $search\n            limit: $limit\n            page: $page\n            translationType: $translationType\n            countryOrigin: $countryOrigin\n            allowAdult: $allowAdult\n          ) {\n            pageInfo { total }\n            edges { _id\ntype\nenglishName\nname\nnativeName\nnameOnlyString\naltNames\nslugTime\ndescription\navailableEpisodes\nepisodeCount\nlastEpisodeInfo\nepisodeDuration\nairedStart\nscore\nthumbnail\nbanner\ngenres\nisAdult }\n          }\n        }\n    ");
        POPULAR_DAILY_QUERY = d24.e("\n        query(\n          $type: VaildPopularTypeEnumType!\n          $size: Int!\n          $dateRange: Int\n          $page: Int\n          $allowAdult: Boolean\n          $allowUnknown: Boolean\n        ) {\n          queryPopular(\n            type: $type\n            size: $size\n            dateRange: $dateRange\n            page: $page\n            allowAdult: $allowAdult\n            allowUnknown: $allowUnknown\n          ) {\n            total\n            recommendations {\n              anyCard {\n                _id\ntype\nenglishName\nname\nnativeName\nnameOnlyString\naltNames\nslugTime\ndescription\navailableEpisodes\nepisodeCount\nlastEpisodeInfo\nepisodeDuration\nairedStart\nscore\nthumbnail\nbanner\ngenres\nisAdult\n                lastEpisodeDate\n                lastChapterDate\n                availableChapters\n              }\n            }\n          }\n        }\n    ");
        TAG_QUERY = d24.e("\n        query($search: ListForTagInput!) {\n          queryListForTag(search: $search) {\n            pageInfo { total }\n            edges { _id\ntype\nenglishName\nname\nnativeName\nnameOnlyString\naltNames\nslugTime\ndescription\navailableEpisodes\nepisodeCount\nlastEpisodeInfo\nepisodeDuration\nairedStart\nscore\nthumbnail\nbanner\ngenres\nisAdult }\n          }\n        }\n    ");
        TAGS_QUERY = "query(\n  $page: Int\n  $offset: Int\n  $limit: Int\n  $search: TagSearchInput\n) {\n  queryTags(\n    page: $page\n    offset: $offset\n    limit: $limit\n    search: $search\n  ) {\n    pageInfo { total }\n    edges {\n      _id\n      name\n      slug\n      tagType\n    }\n  }\n}";
        DETAIL_QUERY = d24.e("\n        query($_id: String!) {\n          show(_id: $_id) {\n            _id\ntype\nenglishName\nname\nnativeName\nnameOnlyString\naltNames\nslugTime\ndescription\navailableEpisodes\nepisodeCount\nlastEpisodeInfo\nepisodeDuration\nairedStart\nscore\nthumbnail\nbanner\ngenres\nisAdult\n            status\n            averageScore\n            rating\n            airedEnd\n            studios\n            countryOfOrigin\n            availableEpisodesDetail\n            isAdult\n            tags\n          }\n        }\n    ");
        RANDOM_QUERY = d24.e("\n        query(\n          $format: String!\n          $allowAdult: Boolean\n        ) {\n          queryRandomRecommendation(\n            format: $format\n            allowAdult: $allowAdult\n          ) {\n            _id\ntype\nenglishName\nname\nnativeName\nnameOnlyString\naltNames\nslugTime\ndescription\navailableEpisodes\nepisodeCount\nlastEpisodeInfo\nepisodeDuration\nairedStart\nscore\nthumbnail\nbanner\ngenres\nisAdult\n          }\n        }\n    ");
        SOURCE_QUERY = d24.e("\n        query(\n          $showId: String!\n          $translationType: VaildTranslationTypeEnumType!\n          $episodeString: String!\n        ) {\n          episode(\n            showId: $showId\n            translationType: $translationType\n            episodeString: $episodeString\n          ) {\n            episodeString\n            uploadDate\n            sourceUrls\n            thumbnail\n            notes\n            show { _id\ntype\nenglishName\nname\nnativeName\nnameOnlyString\naltNames\nslugTime\ndescription\navailableEpisodes\nepisodeCount\nlastEpisodeInfo\nepisodeDuration\nairedStart\nscore\nthumbnail\nbanner\ngenres\nisAdult }\n          }\n        }\n    ");
        name = "MKissa";
        baseUrl = "https://mkissa.to/anime";
        language = TranslateLanguage.ENGLISH;
        logo = "https://mkissa.to/favicon-32x32.png";
        r74 r74VarF = t00.f(API_URL);
        r74VarF.p(new ux(2));
        tt2 tt2VarA = ae3.a();
        tt2VarA.k = new dz(new File("cacheDir", "mkissa_okhttpcache"));
        TimeUnit timeUnit = TimeUnit.SECONDS;
        tt2VarA.e(30L, timeUnit);
        tt2VarA.b(30L, timeUnit);
        DnsResolver dnsResolver = DnsResolver.INSTANCE;
        r74VarF.S = t00.e(dnsResolver, tt2VarA, tt2VarA);
        service = (MkissaService) r74VarF.z().b(MkissaService.class);
        tt2 tt2VarA2 = ae3.a();
        tt2VarA2.c(dnsResolver.getDoh());
        tt2VarA2.h = true;
        tt2VarA2.i = true;
        sourceResolverClient = new ut2(tt2VarA2);
        List<String> listV = jc0.v("Isekai", "Boys' Love", "Female Harem", "Yuri", "Reincarnation", "Male Protagonist", "Overpowered Protagonist", "Yandere", "Gyaru", "Cultivation", "Female Protagonist", "Full Color", "Magic", "Anti-Hero", "School", "POV", "Post-Apocalyptic", "Succubus", "Primarily Adult Cast", "Gender Bending");
        ArrayList arrayList = new ArrayList(kc0.B(listV, 10));
        for (String str : listV) {
            arrayList.add(new HomeTag(INSTANCE.slugify(str), str, null, 4, null));
        }
        fallbackHomeTags = arrayList;
        List<String> listV2 = jc0.v("Action", "Adventure", "Comedy", "Drama", "Fantasy", "Isekai", "Magic", "Mystery", "Romance", "School", "Sci-Fi", "Seinen", "Shoujo", "Shounen", "Slice of Life", "Sports", "Super Power", "Supernatural", "Thriller");
        ArrayList arrayList2 = new ArrayList(kc0.B(listV2, 10));
        for (String str2 : listV2) {
            String lowerCase = str2.toLowerCase(Locale.ROOT);
            xv1.e(lowerCase, "toLowerCase(...)");
            arrayList2.add(new Genre(k24.q(lowerCase, " ", "_", false), str2, null, 4, null));
        }
        genres = arrayList2;
    }

    private MkissaProvider() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:30:0x0095  */
    /* JADX WARN: Code duplicated, block: B:44:0x00de  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00d3, code lost:
    
        if (r13 == r1) goto L41;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object api(defpackage.tw1 r10, java.lang.String r11, java.lang.String r12, defpackage.qj0<? super defpackage.tw1> r13) {
        /*
            Method dump skipped, instruction units count: 223
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.streamflixreborn.streamflix.providers.MkissaProvider.api(tw1, java.lang.String, java.lang.String, qj0):java.lang.Object");
    }

    public static /* synthetic */ Object api$default(MkissaProvider mkissaProvider, tw1 tw1Var, String str, String str2, qj0 qj0Var, int i, Object obj) {
        if ((i & 4) != 0) {
            str2 = null;
        }
        return mkissaProvider.api(tw1Var, str, str2, qj0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final vr3 asSequence(rw1 rw1Var) {
        return new zg(new C03221(rw1Var, null));
    }

    private final int availableEpisodeCount(tw1 tw1Var, String str, boolean z) {
        tw1 tw1VarT;
        String strW;
        Integer numK;
        Integer numK2;
        rw1 rw1VarS;
        tw1 tw1VarT2 = tw1Var.t("availableEpisodes");
        if (tw1VarT2 == null || !tw1VarT2.a.containsKey(str) || tw1VarT2.m(str)) {
            tw1 tw1VarT3 = tw1Var.t("availableEpisodesDetail");
            if (tw1VarT3 == null || (rw1VarS = tw1VarT3.s(str)) == null) {
                String strStringOrNull = stringOrNull(tw1Var, "episodeCount");
                if (strStringOrNull == null || (numK2 = j24.k(strStringOrNull)) == null) {
                    tw1 tw1VarT4 = tw1Var.t("lastEpisodeInfo");
                    if (tw1VarT4 != null && (tw1VarT = tw1VarT4.t(str)) != null && (strW = tw1VarT.w("episodeString", "")) != null && (numK = j24.k(strW)) != null) {
                        int iIntValue = numK.intValue();
                        if (iIntValue >= 0) {
                            return iIntValue;
                        }
                    } else if (z) {
                        return 1;
                    }
                } else {
                    int iIntValue2 = numK2.intValue();
                    if (iIntValue2 >= 0) {
                        return iIntValue2;
                    }
                }
            } else {
                int size = rw1VarS.R.size();
                if (size >= 0) {
                    return size;
                }
            }
        } else {
            int iR = tw1VarT2.r(0, str);
            if (iR >= 0) {
                return iR;
            }
        }
        return 0;
    }

    private final AvailableEpisodes availableEpisodeTranslation(tw1 tw1Var, boolean z) {
        AvailableEpisodes availableEpisodes;
        Iterator<T> it = translationTypes.iterator();
        do {
            availableEpisodes = null;
            if (!it.hasNext()) {
                break;
            }
            String str = (String) it.next();
            int iAvailableEpisodeCount = INSTANCE.availableEpisodeCount(tw1Var, str, z);
            if (iAvailableEpisodeCount > 0) {
                availableEpisodes = new AvailableEpisodes(str, iAvailableEpisodeCount);
            }
        } while (availableEpisodes == null);
        return availableEpisodes;
    }

    private final List<Episode> buildEpisodes(String str, int i, String str2) {
        if (i <= 0) {
            return j21.R;
        }
        mv1 mv1Var = new mv1(1, i, 1);
        ArrayList arrayList = new ArrayList(kc0.B(mv1Var, 10));
        Iterator it = mv1Var.iterator();
        while (true) {
            lv1 lv1Var = (lv1) it;
            if (!lv1Var.T) {
                return arrayList;
            }
            int iNextInt = lv1Var.nextInt();
            arrayList.add(new Episode(ic0.a0(jc0.v(str, String.valueOf(iNextInt), str2), "|", null, null, null, 62), iNextInt, cd2.l(iNextInt, "Episode "), null, null, null, null, null, 248, null));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String currentAnimeSeason(int i) {
        switch (i) {
            case 1:
            case 2:
            case 3:
                return "Winter";
            case 4:
            case 5:
            case 6:
                return "Spring";
            case 7:
            case 8:
            case 9:
                return "Summer";
            default:
                return "Fall";
        }
    }

    private final String dateString(tw1 tw1Var) {
        if (tw1Var != null) {
            Integer numValueOf = Integer.valueOf(tw1Var.r(0, TMDb3.Params.Key.YEAR));
            if (numValueOf.intValue() <= 0) {
                numValueOf = null;
            }
            if (numValueOf != null) {
                return String.format("%04d-%02d-%02d", Arrays.copyOf(new Object[]{numValueOf, Integer.valueOf(q46.d(tw1Var.r(1, "month"), 1, 12)), Integer.valueOf(q46.d(tw1Var.r(1, "date"), 1, 31))}, 3));
            }
        }
        return null;
    }

    private final String decodePackedSourceUrl(String str) {
        Object objA;
        int i = 0;
        if (k24.u(str, "--", false)) {
            try {
                ArrayList arrayListV = c24.v(2, c24.S(str, "--"));
                ArrayList arrayList = new ArrayList(kc0.B(arrayListV, 10));
                int size = arrayListV.size();
                while (i < size) {
                    Object obj = arrayListV.get(i);
                    i++;
                    p66.a(16);
                    arrayList.add(Byte.valueOf((byte) (Integer.parseInt((String) obj, 16) ^ 56)));
                }
                objA = ic0.s0(arrayList);
            } catch (Throwable th) {
                objA = o56.a(th);
            }
            if (objA instanceof dm3) {
                objA = null;
            }
            byte[] bArr = (byte[]) objA;
            if (bArr != null) {
                return c24.p0(new String(bArr, u80.a)).toString();
            }
        }
        return str;
    }

    private final tw1 decryptTobeParsed(String str) throws Exception {
        byte[] bArrDecode = Base64.decode(str, 0);
        xv1.c(bArrDecode);
        if (bArrDecode.length == 0) {
            throw new Exception("Empty MKissa encrypted payload");
        }
        byte b = bArrDecode[0];
        if (b != 1) {
            throw new Exception(cd2.l(b, "Unsupported MKissa encryption version: "));
        }
        byte[] bArrS = yg.s(1, bArrDecode, 13);
        byte[] bArrS2 = yg.s(13, bArrDecode, bArrDecode.length);
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        String strL = cd2.l(b, "Xot36i3lK3:v");
        Charset charset = u80.a;
        byte[] bytes = strL.getBytes(charset);
        xv1.e(bytes, "getBytes(...)");
        byte[] bArrDigest = messageDigest.digest(bytes);
        Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
        cipher.init(2, new SecretKeySpec(bArrDigest, "AES"), new GCMParameterSpec(128, bArrS));
        byte[] bArrDoFinal = cipher.doFinal(bArrS2);
        xv1.e(bArrDoFinal, "doFinal(...)");
        return new tw1(new String(bArrDoFinal, charset));
    }

    private final Map<String, String> directPlaybackHeaders() {
        return q82.e(new qw2("Accept", "*/*"), new qw2("Origin", CLOCK_URL), new qw2("Referer", "https://allanime.day/"), new qw2("User-Agent", "Mozilla/5.0"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String displayTitleOrNull(tw1 tw1Var) {
        String strStringOrNull = stringOrNull(tw1Var, "englishName");
        if (strStringOrNull == null && (strStringOrNull = stringOrNull(tw1Var, "name")) == null && (strStringOrNull = stringOrNull(tw1Var, "nativeName")) == null && (strStringOrNull = firstStringOrNull(tw1Var, "altNames")) == null) {
            String strStringOrNull2 = stringOrNull(tw1Var, "nameOnlyString");
            strStringOrNull = strStringOrNull2 != null ? humanizeSlug(strStringOrNull2) : null;
            if (strStringOrNull == null) {
                String strStringOrNull3 = stringOrNull(tw1Var, "slugTime");
                if (strStringOrNull3 != null) {
                    return humanizeSlug(strStringOrNull3);
                }
                return null;
            }
        }
        return strStringOrNull;
    }

    private final String firstStringOrNull(tw1 tw1Var, String str) {
        rw1 rw1VarS = tw1Var.s(str);
        Object obj = null;
        if (rw1VarS == null) {
            return null;
        }
        xj4 xj4VarK = as3.k(as3.l(asSequence(rw1VarS), C03231.INSTANCE), AnonymousClass2.INSTANCE);
        Iterator it = xj4VarK.a.iterator();
        while (it.hasNext()) {
            Object objInvoke = xj4VarK.b.invoke(it.next());
            String str2 = (String) objInvoke;
            if (!c24.J(str2) && !str2.equalsIgnoreCase("null") && !str2.equalsIgnoreCase("undefined")) {
                obj = objInvoke;
                break;
            }
        }
        return (String) obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object getSourceEntries(String str, String str2, String str3, qj0<? super List<? extends tw1>> qj0Var) throws Exception {
        C03291 c03291;
        MkissaProvider mkissaProvider;
        if (qj0Var instanceof C03291) {
            c03291 = (C03291) qj0Var;
            int i = c03291.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c03291.label = i - Integer.MIN_VALUE;
            } else {
                c03291 = new C03291(qj0Var);
            }
        } else {
            c03291 = new C03291(qj0Var);
        }
        Object objApi = c03291.result;
        tk0 tk0Var = tk0.R;
        int i2 = c03291.label;
        if (i2 == 0) {
            o56.d(objApi);
            tw1 tw1Var = new tw1();
            tw1Var.y(str, "showId");
            tw1Var.y(str3, "translationType");
            tw1Var.y(str2, "episodeString");
            String str4 = SOURCE_QUERY;
            c03291.L$0 = this;
            c03291.label = 1;
            objApi = api(tw1Var, SOURCE_HASH, str4, c03291);
            if (objApi == tk0Var) {
                return tk0Var;
            }
            mkissaProvider = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            mkissaProvider = (MkissaProvider) c03291.L$0;
            o56.d(objApi);
        }
        tw1 tw1VarT = ((tw1) objApi).t("data");
        if (tw1VarT == null) {
            tw1VarT = new tw1();
        }
        if (tw1VarT.a.containsKey("tobeparsed")) {
            String strW = tw1VarT.w("tobeparsed", "");
            xv1.e(strW, "optString(...)");
            tw1VarT = mkissaProvider.decryptTobeParsed(strW);
        }
        rw1 rw1VarS = tw1VarT.s("sourceUrls");
        tw1 tw1VarT2 = tw1VarT.t("episode");
        return as3.o(as3.e(as3.l(as3.h(as3.f(new zg(new rw1[]{rw1VarS, tw1VarT2 != null ? tw1VarT2.s("sourceUrls") : null}, 0), p93.c0), C03302.INSTANCE), AnonymousClass3.INSTANCE), AnonymousClass4.INSTANCE));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object homeTags(qj0<? super List<HomeTag>> qj0Var) {
        C03321 c03321;
        MkissaProvider mkissaProvider;
        tw1 tw1VarT;
        if (qj0Var instanceof C03321) {
            c03321 = (C03321) qj0Var;
            int i = c03321.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c03321.label = i - Integer.MIN_VALUE;
            } else {
                c03321 = new C03321(qj0Var);
            }
        } else {
            c03321 = new C03321(qj0Var);
        }
        Object objPostQuery = c03321.result;
        tk0 tk0Var = tk0.R;
        int i2 = c03321.label;
        if (i2 == 0) {
            o56.d(objPostQuery);
            tw1 tw1Var = new tw1();
            tw1Var.y(1, TMDb3.Params.Key.PAGE);
            tw1Var.y(20, "limit");
            tw1 tw1Var2 = new tw1();
            tw1Var2.y("anime", "format");
            tw1Var2.y("Recommendation", "sortBy");
            tw1Var2.z("allowAdult", false);
            tw1Var2.z("allowUnknown", false);
            tw1Var.y(tw1Var2, "search");
            String str = TAGS_QUERY;
            c03321.L$0 = this;
            c03321.label = 1;
            objPostQuery = postQuery(str, tw1Var, c03321);
            if (objPostQuery == tk0Var) {
                return tk0Var;
            }
            mkissaProvider = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            mkissaProvider = (MkissaProvider) c03321.L$0;
            o56.d(objPostQuery);
        }
        tw1 tw1VarT2 = ((tw1) objPostQuery).t("data");
        rw1 rw1VarS = (tw1VarT2 == null || (tw1VarT = tw1VarT2.t("queryTags")) == null) ? null : tw1VarT.s("edges");
        if (rw1VarS == null) {
            rw1VarS = new rw1();
        }
        return as3.o(as3.c(as3.l(as3.l(mkissaProvider.asSequence(rw1VarS), C03332.INSTANCE), C03343.INSTANCE), C03354.INSTANCE));
    }

    private final String humanizeSlug(String str) {
        List listA0 = c24.a0(k24.r(k24.r(str, '_', ' '), '-', ' '), new String[]{" "}, 0, 6);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listA0) {
            if (!c24.J((String) obj)) {
                arrayList.add(obj);
            }
        }
        String strA0 = ic0.a0(arrayList, " ", null, null, C03362.INSTANCE, 30);
        if (c24.J(strA0)) {
            strA0 = null;
        }
        return strA0 == null ? str : strA0;
    }

    private final String imageUrl(String str) {
        if (str != null) {
            if (c24.J(str)) {
                str = null;
            }
            if (str != null) {
                if (c24.w(str, "/_tbs/", false) || c24.w(str, "_tbs/", false)) {
                    String strS = c24.S(c24.S(c24.S(str, "https://wp.youtube-anime.com/"), "https://aln.youtube-anime.com/"), "/");
                    str = cd2.p("https://aln.youtube-anime.com/", c24.i0(strS, "?", strS), "?w=250");
                } else if (!k24.u(str, "http", false)) {
                    if (k24.u(str, "//", false)) {
                        str = "https:".concat(str);
                    } else {
                        str = k24.u(str, "images", false) ? cd2.p("https://aln.youtube-anime.com/", str, "?w=250") : cd2.p("https://aln.youtube-anime.com/images/", str, "?w=250");
                    }
                }
                String str2 = str;
                return c24.w(str2, "youtube-anime.com", false) ? ArtworkRequestHeaders.withHeaders$default(ArtworkRequestHeaders.INSTANCE, str2, getBaseUrl(), "https://mkissa.to", "Mozilla/5.0", "image/avif,image/webp,image/apng,image/svg+xml,image/*,*/*;q=0.8", null, 32, null) : str2;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isAdultContent(tw1 tw1Var) {
        if (!tw1Var.a.containsKey("isAdult") || tw1Var.m("isAdult")) {
            return false;
        }
        Object objO = tw1Var.o("isAdult");
        if (objO instanceof Boolean) {
            return ((Boolean) objO).booleanValue();
        }
        if (objO instanceof Number) {
            return ((Number) objO).intValue() != 0;
        }
        if (objO instanceof String) {
            return ((String) objO).equalsIgnoreCase("true") || objO.equals("1");
        }
        return false;
    }

    private final boolean isKnownDeadEmbedSource(tw1 tw1Var) {
        String lowerCase = sourceUrl(tw1Var).toLowerCase(Locale.ROOT);
        xv1.e(lowerCase, "toLowerCase(...)");
        return c24.w(lowerCase, "streamsb.net", false) || c24.w(lowerCase, "streamlare.com", false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String normalizedTagType(String str) {
        int iHashCode = str.hashCode();
        if (iHashCode != 96673) {
            if (iHashCode != 114586) {
                if (iHashCode == 98240899 && str.equals("genre")) {
                    return "generic";
                }
            } else if (str.equals("tag")) {
                return "generic";
            }
        } else if (str.equals("all")) {
            return "";
        }
        return str;
    }

    private final Double optDoubleOrNull(tw1 tw1Var, String str) {
        if (!tw1Var.a.containsKey(str) || tw1Var.m(str)) {
            return null;
        }
        return Double.valueOf(tw1Var.q(str, Double.NaN));
    }

    private final List<TvShow> parsePopular(tw1 tw1Var) {
        tw1 tw1VarT;
        tw1 tw1VarT2 = tw1Var.t("data");
        rw1 rw1VarS = (tw1VarT2 == null || (tw1VarT = tw1VarT2.t("queryPopular")) == null) ? null : tw1VarT.s("recommendations");
        if (rw1VarS == null) {
            rw1VarS = new rw1();
        }
        return as3.o(as3.l(as3.l(asSequence(rw1VarS), C03371.INSTANCE), C03382.INSTANCE));
    }

    private final List<AppAdapter.Item> parseSearchItems(tw1 tw1Var) {
        List<AppAdapter.Item> listO = as3.o(as3.l(as3.f(as3.l(showEdges(tw1Var), MkissaProvider$parseSearchItems$items$1.INSTANCE), MkissaProvider$parseSearchItems$items$2.INSTANCE), MkissaProvider$parseSearchItems$items$3.INSTANCE));
        listO.size();
        Iterator<T> it = listO.iterator();
        while (it.hasNext()) {
            Show show = (Show) it.next();
            if (show instanceof Movie) {
                Movie movie = (Movie) show;
                movie.getTitle();
                List<Genre> genres2 = movie.getGenres();
                ArrayList arrayList = new ArrayList(kc0.B(genres2, 10));
                Iterator<T> it2 = genres2.iterator();
                while (it2.hasNext()) {
                    arrayList.add(((Genre) it2.next()).getName());
                }
                arrayList.toString();
            } else if (show instanceof TvShow) {
                TvShow tvShow = (TvShow) show;
                tvShow.getTitle();
                List<Genre> genres3 = tvShow.getGenres();
                ArrayList arrayList2 = new ArrayList(kc0.B(genres3, 10));
                Iterator<T> it3 = genres3.iterator();
                while (it3.hasNext()) {
                    arrayList2.add(((Genre) it3.next()).getName());
                }
                arrayList2.toString();
            } else {
                Objects.toString(show.getItemType());
            }
        }
        return listO;
    }

    private final List<TvShow> parseShows(tw1 tw1Var) {
        return as3.o(as3.l(as3.f(as3.l(showEdges(tw1Var), C03391.INSTANCE), C03402.INSTANCE), C03413.INSTANCE));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object popularByDateRange(int i, int i2, int i3, qj0<? super List<TvShow>> qj0Var) {
        C03421 c03421;
        MkissaProvider mkissaProvider;
        if (qj0Var instanceof C03421) {
            c03421 = (C03421) qj0Var;
            int i4 = c03421.label;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c03421.label = i4 - Integer.MIN_VALUE;
            } else {
                c03421 = new C03421(qj0Var);
            }
        } else {
            c03421 = new C03421(qj0Var);
        }
        Object objApi = c03421.result;
        tk0 tk0Var = tk0.R;
        int i5 = c03421.label;
        if (i5 == 0) {
            o56.d(objApi);
            tw1 tw1Var = new tw1();
            tw1Var.y("anime", "type");
            tw1Var.y(Integer.valueOf(i3), "size");
            tw1Var.y(Integer.valueOf(i), "dateRange");
            tw1Var.y(Integer.valueOf(i2), TMDb3.Params.Key.PAGE);
            tw1Var.z("allowAdult", false);
            tw1Var.z("allowUnknown", false);
            String str = POPULAR_DAILY_QUERY;
            c03421.L$0 = this;
            c03421.label = 1;
            objApi = api(tw1Var, POPULAR_DAILY_HASH, str, c03421);
            if (objApi == tk0Var) {
                return tk0Var;
            }
            mkissaProvider = this;
        } else {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            mkissaProvider = (MkissaProvider) c03421.L$0;
            o56.d(objApi);
        }
        return mkissaProvider.parsePopular((tw1) objApi);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object popularShows(int i, int i2, qj0<? super List<TvShow>> qj0Var) {
        C03431 c03431;
        MkissaProvider mkissaProvider;
        if (qj0Var instanceof C03431) {
            c03431 = (C03431) qj0Var;
            int i3 = c03431.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c03431.label = i3 - Integer.MIN_VALUE;
            } else {
                c03431 = new C03431(qj0Var);
            }
        } else {
            c03431 = new C03431(qj0Var);
        }
        Object objApi = c03431.result;
        tk0 tk0Var = tk0.R;
        int i4 = c03431.label;
        if (i4 == 0) {
            o56.d(objApi);
            tw1 tw1Var = new tw1();
            tw1 tw1Var2 = new tw1();
            tw1Var2.y(Integer.valueOf(i), TMDb3.Params.Key.PAGE);
            tw1Var2.y(Integer.valueOf(i2), "size");
            tw1Var2.y("Popular", "sortBy");
            tw1Var2.z("allowAdult", false);
            tw1Var2.z("allowUnknown", false);
            tw1Var.y(tw1Var2, "search");
            String str = SEARCH_QUERY;
            c03431.L$0 = this;
            c03431.label = 1;
            objApi = api(tw1Var, POPULAR_HASH, str, c03431);
            if (objApi == tk0Var) {
                return tk0Var;
            }
            mkissaProvider = this;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            mkissaProvider = (MkissaProvider) c03431.L$0;
            o56.d(objApi);
        }
        return mkissaProvider.parseShows((tw1) objApi);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object postQuery(String str, tw1 tw1Var, qj0<? super tw1> qj0Var) {
        C03441 c03441;
        if (qj0Var instanceof C03441) {
            c03441 = (C03441) qj0Var;
            int i = c03441.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c03441.label = i - Integer.MIN_VALUE;
            } else {
                c03441 = new C03441(qj0Var);
            }
        } else {
            c03441 = new C03441(qj0Var);
        }
        Object objApiPost = c03441.result;
        tk0 tk0Var = tk0.R;
        int i2 = c03441.label;
        if (i2 == 0) {
            o56.d(objApiPost);
            tw1 tw1Var2 = new tw1();
            tw1Var2.y(str, "query");
            tw1Var2.y(tw1Var, "variables");
            String string = tw1Var2.toString();
            xv1.e(string, "toString(...)");
            gk3 gk3VarN = im0.n(string, JSON_MEDIA_TYPE);
            MkissaService mkissaService = service;
            c03441.label = 1;
            objApiPost = mkissaService.apiPost(gk3VarN, c03441);
            if (objApiPost == tk0Var) {
                return tk0Var;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o56.d(objApiPost);
        }
        return new tw1((String) objApiPost);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object randomShows(int i, qj0<? super List<TvShow>> qj0Var) {
        C03451 c03451;
        MkissaProvider mkissaProvider;
        if (qj0Var instanceof C03451) {
            c03451 = (C03451) qj0Var;
            int i2 = c03451.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c03451.label = i2 - Integer.MIN_VALUE;
            } else {
                c03451 = new C03451(qj0Var);
            }
        } else {
            c03451 = new C03451(qj0Var);
        }
        Object objPostQuery = c03451.result;
        tk0 tk0Var = tk0.R;
        int i3 = c03451.label;
        if (i3 == 0) {
            o56.d(objPostQuery);
            String str = RANDOM_QUERY;
            tw1 tw1Var = new tw1();
            tw1Var.y("anime", "format");
            tw1Var.z("allowAdult", false);
            c03451.L$0 = this;
            c03451.I$0 = i;
            c03451.label = 1;
            objPostQuery = postQuery(str, tw1Var, c03451);
            if (objPostQuery == tk0Var) {
                return tk0Var;
            }
            mkissaProvider = this;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i = c03451.I$0;
            mkissaProvider = (MkissaProvider) c03451.L$0;
            o56.d(objPostQuery);
        }
        tw1 tw1VarT = ((tw1) objPostQuery).t("data");
        rw1 rw1VarS = tw1VarT != null ? tw1VarT.s("queryRandomRecommendation") : null;
        if (rw1VarS == null) {
            rw1VarS = new rw1();
        }
        return as3.o(as3.n(as3.l(as3.l(mkissaProvider.asSequence(rw1VarS), C03462.INSTANCE), C03473.INSTANCE), i));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object resolveAllanimeClockSource(String str, qj0<? super String> qj0Var) {
        Object objA;
        rw1 rw1VarS;
        String strQ = k24.q(str, "/apivtwo/clock?", "/apivtwo/clock.json?", false);
        ck3 ck3Var = new ck3();
        ck3Var.h(CLOCK_URL.concat(strQ));
        ck3Var.d("Accept", "application/json");
        ck3Var.d("Origin", CLOCK_URL);
        ck3Var.d("Referer", "https://allanime.day/player.html");
        ck3Var.d("User-Agent", "Mozilla/5.0");
        ul3 ul3VarG = sourceResolverClient.b(ck3Var.b()).g();
        try {
            if (!ul3VarG.f()) {
                ul3VarG.close();
                return null;
            }
            wl3 wl3Var = ul3VarG.X;
            String strQ2 = wl3Var != null ? wl3Var.q() : null;
            ul3VarG.close();
            if (strQ2 != null) {
                try {
                    objA = new tw1(strQ2);
                } catch (Throwable th) {
                    objA = o56.a(th);
                }
                if (objA instanceof dm3) {
                    objA = null;
                }
                tw1 tw1Var = (tw1) objA;
                if (tw1Var != null && (rw1VarS = tw1Var.s("links")) != null) {
                    int size = rw1VarS.R.size();
                    for (int i = 0; i < size; i++) {
                        tw1 tw1VarJ = rw1VarS.j(i);
                        if (tw1VarJ != null) {
                            String strStringOrNull = stringOrNull(tw1VarJ, "link");
                            if (strStringOrNull == null && (strStringOrNull = stringOrNull(tw1VarJ, "url")) == null && (strStringOrNull = stringOrNull(tw1VarJ, "sourceUrl")) == null) {
                                strStringOrNull = stringOrNull(tw1VarJ, "file");
                            }
                            if (strStringOrNull != null && !c24.J(strStringOrNull)) {
                                return strStringOrNull;
                            }
                        }
                    }
                }
            }
            return null;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                s66.a(ul3VarG, th2);
                throw th3;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object resolveSourceUrl(String str, qj0<? super String> qj0Var) {
        C03481 c03481;
        String strDecodePackedSourceUrl;
        if (qj0Var instanceof C03481) {
            c03481 = (C03481) qj0Var;
            int i = c03481.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c03481.label = i - Integer.MIN_VALUE;
            } else {
                c03481 = new C03481(qj0Var);
            }
        } else {
            c03481 = new C03481(qj0Var);
        }
        Object objResolveAllanimeClockSource = c03481.result;
        Object obj = tk0.R;
        int i2 = c03481.label;
        if (i2 == 0) {
            o56.d(objResolveAllanimeClockSource);
            if (!c24.J(str)) {
                strDecodePackedSourceUrl = decodePackedSourceUrl(str);
                if (k24.u(strDecodePackedSourceUrl, "//", false)) {
                    strDecodePackedSourceUrl = "https:".concat(strDecodePackedSourceUrl);
                } else if (!k24.u(strDecodePackedSourceUrl, "http", true)) {
                    if (k24.u(strDecodePackedSourceUrl, "/apivtwo/", true)) {
                        c03481.label = 1;
                        objResolveAllanimeClockSource = resolveAllanimeClockSource(strDecodePackedSourceUrl, c03481);
                        if (objResolveAllanimeClockSource == obj) {
                            return obj;
                        }
                    } else if (c24.J(strDecodePackedSourceUrl)) {
                        strDecodePackedSourceUrl = null;
                    }
                }
                if (strDecodePackedSourceUrl == null && !c24.J(strDecodePackedSourceUrl)) {
                    return strDecodePackedSourceUrl;
                }
            }
            return null;
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        o56.d(objResolveAllanimeClockSource);
        strDecodePackedSourceUrl = (String) objResolveAllanimeClockSource;
        if (strDecodePackedSourceUrl == null) {
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:17:0x006b  */
    /* JADX WARN: Code duplicated, block: B:19:0x00ba A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:20:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x00bb -> B:21:0x00c2). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object searchItems(java.util.Map<java.lang.String, ? extends java.lang.Object> r12, int r13, int r14, defpackage.qj0<? super java.util.List<? extends com.streamflixreborn.streamflix.adapters.AppAdapter.Item>> r15) {
        /*
            Method dump skipped, instruction units count: 284
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.streamflixreborn.streamflix.providers.MkissaProvider.searchItems(java.util.Map, int, int, qj0):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:17:0x0070  */
    /* JADX WARN: Code duplicated, block: B:19:0x00dc A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:20:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x00dd -> B:21:0x00e3). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object searchMovies(int r18, int r19, defpackage.qj0<? super java.util.List<com.streamflixreborn.streamflix.models.Movie>> r20) {
        /*
            Method dump skipped, instruction units count: 312
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.streamflixreborn.streamflix.providers.MkissaProvider.searchMovies(int, int, qj0):java.lang.Object");
    }

    public static /* synthetic */ Object searchMovies$default(MkissaProvider mkissaProvider, int i, int i2, qj0 qj0Var, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i2 = 26;
        }
        return mkissaProvider.searchMovies(i, i2, qj0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:17:0x0083  */
    /* JADX WARN: Code duplicated, block: B:19:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:22:0x00dc A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:23:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x00dd -> B:24:0x00e4). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object searchShows(java.util.Map<java.lang.String, ? extends java.lang.Object> r17, int r18, int r19, java.lang.String r20, java.lang.String r21, defpackage.qj0<? super java.util.List<com.streamflixreborn.streamflix.models.TvShow>> r22) {
        /*
            Method dump skipped, instruction units count: 295
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.streamflixreborn.streamflix.providers.MkissaProvider.searchShows(java.util.Map, int, int, java.lang.String, java.lang.String, qj0):java.lang.Object");
    }

    public static /* synthetic */ Object searchShows$default(MkissaProvider mkissaProvider, Map map, int i, int i2, String str, String str2, qj0 qj0Var, int i3, Object obj) {
        if ((i3 & 8) != 0) {
            str = null;
        }
        String str3 = str;
        if ((i3 & 16) != 0) {
            str2 = SEARCH_HASH;
        }
        return mkissaProvider.searchShows(map, i, i2, str3, str2, qj0Var);
    }

    private final boolean shouldRetryWithQueryBody(tw1 tw1Var) {
        tw1 tw1VarT;
        String strW;
        rw1 rw1VarS = tw1Var.s("errors");
        if (rw1VarS == null) {
            return false;
        }
        ma1 ma1Var = new ma1(as3.l(asSequence(rw1VarS), C03521.INSTANCE));
        while (ma1Var.hasNext()) {
            tw1 tw1Var2 = (tw1) ma1Var.next();
            String strW2 = tw1Var2.w("message", "");
            xv1.e(strW2, "optString(...)");
            if (!c24.w(strW2, "PersistedQueryNotFound", true)) {
                String strW3 = tw1Var2.w("message", "");
                xv1.e(strW3, "optString(...)");
                if (c24.w(strW3, "PersistedQueryNotSupported", true) || ((tw1VarT = tw1Var2.t("extensions")) != null && (strW = tw1VarT.w("code", "")) != null && c24.w(strW, "PERSISTED_QUERY", true))) {
                }
            }
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object showDetails(String str, qj0<? super TvShow> qj0Var) throws Exception {
        C03531 c03531;
        MkissaProvider mkissaProvider;
        if (qj0Var instanceof C03531) {
            c03531 = (C03531) qj0Var;
            int i = c03531.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c03531.label = i - Integer.MIN_VALUE;
            } else {
                c03531 = new C03531(qj0Var);
            }
        } else {
            c03531 = new C03531(qj0Var);
        }
        Object objShowJson = c03531.result;
        tk0 tk0Var = tk0.R;
        int i2 = c03531.label;
        if (i2 == 0) {
            o56.d(objShowJson);
            c03531.L$0 = this;
            c03531.label = 1;
            objShowJson = showJson(str, c03531);
            if (objShowJson == tk0Var) {
                return tk0Var;
            }
            mkissaProvider = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            mkissaProvider = (MkissaProvider) c03531.L$0;
            o56.d(objShowJson);
        }
        TvShow tvShow = mkissaProvider.toTvShow((tw1) objShowJson, true);
        if (tvShow != null) {
            return tvShow;
        }
        throw new Exception("MKissa show is missing required metadata");
    }

    private final vr3 showEdges(tw1 tw1Var) {
        rw1 rw1VarS;
        tw1 tw1VarT;
        tw1 tw1VarT2;
        tw1 tw1VarT3 = tw1Var.t("data");
        if (tw1VarT3 == null || (tw1VarT2 = tw1VarT3.t("shows")) == null || (rw1VarS = tw1VarT2.s("edges")) == null) {
            tw1 tw1VarT4 = tw1Var.t("data");
            rw1VarS = (tw1VarT4 == null || (tw1VarT = tw1VarT4.t("queryListForTag")) == null) ? null : tw1VarT.s("edges");
            if (rw1VarS == null) {
                rw1VarS = new rw1();
            }
        }
        return asSequence(rw1VarS);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object showJson(String str, qj0<? super tw1> qj0Var) throws Exception {
        C03541 c03541;
        MkissaProvider mkissaProvider;
        if (qj0Var instanceof C03541) {
            c03541 = (C03541) qj0Var;
            int i = c03541.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c03541.label = i - Integer.MIN_VALUE;
            } else {
                c03541 = new C03541(qj0Var);
            }
        } else {
            c03541 = new C03541(qj0Var);
        }
        Object objApi = c03541.result;
        tk0 tk0Var = tk0.R;
        int i2 = c03541.label;
        if (i2 == 0) {
            o56.d(objApi);
            tw1 tw1Var = new tw1();
            tw1Var.y(str, "_id");
            String str2 = DETAIL_QUERY;
            c03541.L$0 = this;
            c03541.label = 1;
            objApi = api(tw1Var, DETAIL_HASH, str2, c03541);
            if (objApi == tk0Var) {
                return tk0Var;
            }
            mkissaProvider = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            mkissaProvider = (MkissaProvider) c03541.L$0;
            o56.d(objApi);
        }
        tw1 tw1VarT = ((tw1) objApi).t("data");
        tw1 tw1VarT2 = tw1VarT != null ? tw1VarT.t("show") : null;
        if (tw1VarT2 == null) {
            throw new Exception("MKissa show not found");
        }
        if (mkissaProvider.isAdultContent(tw1VarT2)) {
            throw new Exception("MKissa show not found");
        }
        return tw1VarT2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String slugify(String str) {
        String lowerCase = str.toLowerCase(Locale.ROOT);
        xv1.e(lowerCase, "toLowerCase(...)");
        return c24.q0(cd2.r("[^a-z0-9]+", "compile(...)", k24.q(lowerCase, "'", "", false), "_", "replaceAll(...)"), '_');
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String sourceUrl(tw1 tw1Var) {
        String strStringOrNull = stringOrNull(tw1Var, "sourceUrl");
        if (strStringOrNull != null || (strStringOrNull = stringOrNull(tw1Var, "url")) != null) {
            return strStringOrNull;
        }
        String strStringOrNull2 = stringOrNull(tw1Var, "source");
        return strStringOrNull2 == null ? "" : strStringOrNull2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String stringOrNull(tw1 tw1Var, String str) {
        if (!tw1Var.a.containsKey(str) || tw1Var.m(str)) {
            return null;
        }
        String strW = tw1Var.w(str, "");
        xv1.e(strW, "optString(...)");
        String string = c24.p0(strW).toString();
        if (c24.J(string) || string.equalsIgnoreCase("null") || string.equalsIgnoreCase("undefined")) {
            return null;
        }
        return string;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object tagShows(String str, String str2, String str3, int i, int i2, qj0<? super List<TvShow>> qj0Var) {
        C03551 c03551;
        MkissaProvider mkissaProvider;
        if (qj0Var instanceof C03551) {
            c03551 = (C03551) qj0Var;
            int i3 = c03551.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c03551.label = i3 - Integer.MIN_VALUE;
            } else {
                c03551 = new C03551(qj0Var);
            }
        } else {
            c03551 = new C03551(qj0Var);
        }
        Object objApi = c03551.result;
        tk0 tk0Var = tk0.R;
        int i4 = c03551.label;
        if (i4 == 0) {
            o56.d(objApi);
            tw1 tw1Var = new tw1();
            tw1Var.y(str, "slug");
            tw1Var.y("anime", "format");
            tw1Var.y(Integer.valueOf(i2), TMDb3.Params.Key.PAGE);
            tw1Var.y(Integer.valueOf(i), "limit");
            tw1Var.y(str2, "name");
            tw1Var.z("allowAdult", false);
            tw1Var.z("allowUnknown", false);
            if (str3 != null && !c24.J(str3)) {
                tw1Var.y(normalizedTagType(str3), "tagType");
            }
            tw1 tw1Var2 = new tw1();
            tw1Var2.y(tw1Var, "search");
            String str4 = TAG_QUERY;
            c03551.L$0 = this;
            c03551.label = 1;
            objApi = api(tw1Var2, GENRE_HASH, str4, c03551);
            if (objApi == tk0Var) {
                return tk0Var;
            }
            mkissaProvider = this;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            mkissaProvider = (MkissaProvider) c03551.L$0;
            o56.d(objApi);
        }
        return mkissaProvider.parseShows((tw1) objApi);
    }

    public static /* synthetic */ Object tagShows$default(MkissaProvider mkissaProvider, String str, String str2, String str3, int i, int i2, qj0 qj0Var, int i3, Object obj) {
        if ((i3 & 4) != 0) {
            str3 = null;
        }
        String str4 = str3;
        if ((i3 & 8) != 0) {
            i = 20;
        }
        int i4 = i;
        if ((i3 & 16) != 0) {
            i2 = 1;
        }
        return mkissaProvider.tagShows(str, str2, str4, i4, i2, qj0Var);
    }

    private final Movie toMovie(TvShow tvShow) {
        String id = tvShow.getId();
        String title = tvShow.getTitle();
        String overview = tvShow.getOverview();
        Calendar released = tvShow.getReleased();
        return new Movie(id, title, overview, released != null ? new SimpleDateFormat("yyyy-MM-dd", Locale.US).format(released.getTime()) : null, tvShow.getRuntime(), null, null, tvShow.getRating(), tvShow.getPoster(), tvShow.getBanner(), null, null, tvShow.getGenres(), null, null, null, false, 126048, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Movie toMovieOrNull(tw1 tw1Var, boolean z) {
        String strStringOrNull;
        String strDisplayTitleOrNull;
        vr3 vr3VarAsSequence;
        Long l;
        Integer numValueOf = null;
        if (!isAdultContent(tw1Var) && (strStringOrNull = stringOrNull(tw1Var, "_id")) != null) {
            boolean zN = k24.n(stringOrNull(tw1Var, "type"), "Movie");
            if ((z || zN) && (strDisplayTitleOrNull = displayTitleOrNull(tw1Var)) != null) {
                String strStringOrNull2 = stringOrNull(tw1Var, "description");
                String strD0 = strStringOrNull2 != null ? mx2.b(strStringOrNull2, "").d0() : null;
                String strStringOrNull3 = stringOrNull(tw1Var, "episodeDuration");
                if (strStringOrNull3 != null && (l = j24.l(strStringOrNull3)) != null) {
                    numValueOf = Integer.valueOf((int) (l.longValue() / 60000));
                }
                Integer num = numValueOf;
                String strConcat = "movie:".concat(strStringOrNull);
                String strDateString = dateString(tw1Var.t("airedStart"));
                Double dOptDoubleOrNull = optDoubleOrNull(tw1Var, "score");
                String strImageUrl = imageUrl(stringOrNull(tw1Var, "thumbnail"));
                String strImageUrl2 = imageUrl(stringOrNull(tw1Var, "banner"));
                rw1 rw1VarS = tw1Var.s("genres");
                return new Movie(strConcat, strDisplayTitleOrNull, strD0, strDateString, num, null, null, dOptDoubleOrNull, strImageUrl, strImageUrl2, null, null, (rw1VarS == null || (vr3VarAsSequence = asSequence(rw1VarS)) == null) ? j21.R : as3.o(as3.k(as3.l(vr3VarAsSequence, C03561.INSTANCE), C03572.INSTANCE)), null, null, null, false, 126048, null);
            }
        }
        return null;
    }

    public static /* synthetic */ Movie toMovieOrNull$default(MkissaProvider mkissaProvider, tw1 tw1Var, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        return mkissaProvider.toMovieOrNull(tw1Var, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final TvShow toTvShow(tw1 tw1Var, boolean z) {
        String strStringOrNull;
        vr3 vr3VarAsSequence;
        Long l;
        Integer numValueOf = null;
        if (!isAdultContent(tw1Var) && (strStringOrNull = stringOrNull(tw1Var, "_id")) != null) {
            boolean zN = k24.n(stringOrNull(tw1Var, "type"), "Movie");
            String strConcat = zN ? "movie:".concat(strStringOrNull) : strStringOrNull;
            String strDisplayTitleOrNull = displayTitleOrNull(tw1Var);
            if (strDisplayTitleOrNull != null) {
                String strStringOrNull2 = stringOrNull(tw1Var, "description");
                String strD0 = strStringOrNull2 != null ? mx2.b(strStringOrNull2, "").d0() : null;
                AvailableEpisodes availableEpisodesAvailableEpisodeTranslation = availableEpisodeTranslation(tw1Var, zN);
                String strStringOrNull3 = stringOrNull(tw1Var, "episodeDuration");
                if (strStringOrNull3 != null && (l = j24.l(strStringOrNull3)) != null) {
                    numValueOf = Integer.valueOf((int) (l.longValue() / 60000));
                }
                Integer num = numValueOf;
                String strDateString = dateString(tw1Var.t("airedStart"));
                Double dOptDoubleOrNull = optDoubleOrNull(tw1Var, "score");
                String strImageUrl = imageUrl(stringOrNull(tw1Var, "thumbnail"));
                String strImageUrl2 = imageUrl(stringOrNull(tw1Var, "banner"));
                rw1 rw1VarS = tw1Var.s("genres");
                List listP = j21.R;
                List listO = (rw1VarS == null || (vr3VarAsSequence = asSequence(rw1VarS)) == null) ? listP : as3.o(as3.k(as3.l(vr3VarAsSequence, C03581.INSTANCE), C03592.INSTANCE));
                if (availableEpisodesAvailableEpisodeTranslation != null) {
                    listP = v66.p(new Season(sc0.f(strStringOrNull, "|", availableEpisodesAvailableEpisodeTranslation.getTranslation()), 1, "Episodes", null, null, buildEpisodes(strStringOrNull, availableEpisodesAvailableEpisodeTranslation.getCount(), availableEpisodesAvailableEpisodeTranslation.getTranslation()), 24, null));
                }
                return new TvShow(strConcat, strDisplayTitleOrNull, strD0, strDateString, num, null, null, dOptDoubleOrNull, strImageUrl, strImageUrl2, null, null, listP, listO, null, null, null, false, 248928, null);
            }
        }
        return null;
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public String getBaseUrl() {
        return baseUrl;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getEpisodesBySeason(String str, qj0<? super List<Episode>> qj0Var) throws Exception {
        C03241 c03241;
        String str2;
        String str3;
        Object objShowDetails;
        MkissaProvider mkissaProvider;
        Object next;
        List<Episode> episodes;
        if (qj0Var instanceof C03241) {
            c03241 = (C03241) qj0Var;
            int i = c03241.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c03241.label = i - Integer.MIN_VALUE;
            } else {
                c03241 = new C03241(qj0Var);
            }
        } else {
            c03241 = new C03241(qj0Var);
        }
        Object obj = c03241.result;
        tk0 tk0Var = tk0.R;
        int i2 = c03241.label;
        int size = 0;
        if (i2 == 0) {
            o56.d(obj);
            List listA0 = c24.a0(str, new String[]{"|"}, 0, 6);
            str2 = (String) ic0.V(listA0);
            if (str2 == null) {
                str2 = "";
            }
            str3 = (String) ic0.W(1, listA0);
            if (str3 == null) {
                str3 = "sub";
            }
            c03241.L$0 = this;
            c03241.L$1 = str;
            c03241.L$2 = str2;
            c03241.L$3 = str3;
            c03241.label = 1;
            objShowDetails = showDetails(str2, c03241);
            if (objShowDetails == tk0Var) {
                return tk0Var;
            }
            mkissaProvider = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            String str4 = (String) c03241.L$3;
            String str5 = (String) c03241.L$2;
            String str6 = (String) c03241.L$1;
            MkissaProvider mkissaProvider2 = (MkissaProvider) c03241.L$0;
            o56.d(obj);
            str3 = str4;
            str = str6;
            str2 = str5;
            mkissaProvider = mkissaProvider2;
            objShowDetails = obj;
        }
        Iterator<T> it = ((TvShow) objShowDetails).getSeasons().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!xv1.a(((Season) next).getId(), str));
        Season season = (Season) next;
        if (season != null && (episodes = season.getEpisodes()) != null) {
            size = episodes.size();
        }
        return mkissaProvider.buildEpisodes(str2, size, str3);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getGenre(String str, int i, qj0<? super Genre> qj0Var) {
        C03251 c03251;
        String str2;
        String str3;
        if (qj0Var instanceof C03251) {
            c03251 = (C03251) qj0Var;
            int i2 = c03251.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c03251.label = i2 - Integer.MIN_VALUE;
            } else {
                c03251 = new C03251(qj0Var);
            }
        } else {
            c03251 = new C03251(qj0Var);
        }
        C03251 c03252 = c03251;
        Object obj = c03252.result;
        tk0 tk0Var = tk0.R;
        int i3 = c03252.label;
        if (i3 == 0) {
            o56.d(obj);
            String strA0 = ic0.a0(c24.a0(k24.r(str, '_', ' '), new String[]{" "}, 0, 6), " ", null, null, MkissaProvider$getGenre$name$1.INSTANCE, 30);
            c03252.L$0 = str;
            c03252.L$1 = strA0;
            c03252.label = 1;
            Object objTagShows$default = tagShows$default(this, str, strA0, null, 26, i, c03252, 4, null);
            if (objTagShows$default == tk0Var) {
                return tk0Var;
            }
            str2 = strA0;
            obj = objTagShows$default;
            str3 = str;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str2 = (String) c03252.L$1;
            str3 = (String) c03252.L$0;
            o56.d(obj);
        }
        return new Genre(str3, str2, (List) obj);
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getHome(qj0<? super List<Category>> qj0Var) {
        return e86.b(new C03262(null), qj0Var);
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public String getLanguage() {
        return language;
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public String getLogo() {
        return logo;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getMovie(String str, qj0<? super Movie> qj0Var) throws Exception {
        C03271 c03271;
        MkissaProvider mkissaProvider;
        if (qj0Var instanceof C03271) {
            c03271 = (C03271) qj0Var;
            int i = c03271.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c03271.label = i - Integer.MIN_VALUE;
            } else {
                c03271 = new C03271(qj0Var);
            }
        } else {
            c03271 = new C03271(qj0Var);
        }
        Object objShowDetails = c03271.result;
        tk0 tk0Var = tk0.R;
        int i2 = c03271.label;
        if (i2 == 0) {
            o56.d(objShowDetails);
            String strS = c24.S(str, "movie:");
            c03271.L$0 = this;
            c03271.label = 1;
            objShowDetails = showDetails(strS, c03271);
            if (objShowDetails == tk0Var) {
                return tk0Var;
            }
            mkissaProvider = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            mkissaProvider = (MkissaProvider) c03271.L$0;
            o56.d(objShowDetails);
        }
        return mkissaProvider.toMovie((TvShow) objShowDetails);
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getMovies(int i, qj0<? super List<Movie>> qj0Var) {
        return searchMovies$default(this, i, 0, qj0Var, 2, null);
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public String getName() {
        return name;
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getPeople(String str, int i, qj0<? super People> qj0Var) throws Exception {
        throw new Exception("People pages are not available in MKissa");
    }

    /* JADX WARN: Code duplicated, block: B:53:0x010c  */
    /* JADX WARN: Code duplicated, block: B:64:0x0189  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0098, code lost:
    
        if (r15 == r0) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0124, code lost:
    
        if (r15 == r0) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0126, code lost:
    
        return r0;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:54:0x0124 -> B:56:0x0127). Please report as a decompilation issue!!! */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object getServers(java.lang.String r13, com.streamflixreborn.streamflix.models.Video.Type r14, defpackage.qj0<? super java.util.List<com.streamflixreborn.streamflix.models.Video.Server>> r15) throws java.lang.Exception {
        /*
            Method dump skipped, instruction units count: 396
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.streamflixreborn.streamflix.providers.MkissaProvider.getServers(java.lang.String, com.streamflixreborn.streamflix.models.Video$Type, qj0):java.lang.Object");
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getTvShow(String str, qj0<? super TvShow> qj0Var) {
        return showDetails(c24.S(str, "movie:"), qj0Var);
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getTvShows(int i, qj0<? super List<TvShow>> qj0Var) {
        return searchShows$default(this, q82.e(new qw2("sortBy", "Popular"), new qw2("types", v66.p("TV"))), 26, i, null, null, qj0Var, 24, null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getVideo(Video.Server server, qj0<? super Video> qj0Var) throws Exception {
        C03311 c03311;
        Video.Server server2;
        MkissaProvider mkissaProvider;
        if (qj0Var instanceof C03311) {
            c03311 = (C03311) qj0Var;
            int i = c03311.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c03311.label = i - Integer.MIN_VALUE;
            } else {
                c03311 = new C03311(qj0Var);
            }
        } else {
            c03311 = new C03311(qj0Var);
        }
        Object objResolveSourceUrl = c03311.result;
        tk0 tk0Var = tk0.R;
        int i2 = c03311.label;
        if (i2 == 0) {
            o56.d(objResolveSourceUrl);
            String src = server.getSrc();
            if (c24.J(src)) {
                src = server.getId();
            }
            c03311.L$0 = this;
            server2 = server;
            c03311.L$1 = server2;
            c03311.label = 1;
            objResolveSourceUrl = resolveSourceUrl(src, c03311);
            if (objResolveSourceUrl != tk0Var) {
                mkissaProvider = this;
            }
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o56.d(objResolveSourceUrl);
            return objResolveSourceUrl;
        }
        server2 = (Video.Server) c03311.L$1;
        mkissaProvider = (MkissaProvider) c03311.L$0;
        o56.d(objResolveSourceUrl);
        String str = (String) objResolveSourceUrl;
        if (str == null) {
            throw new Exception("Selected MKissa source could not be resolved");
        }
        if (c24.w(str, ".m3u8", true) || c24.w(str, ".mp4", true)) {
            return new Video(str, null, mkissaProvider.directPlaybackHeaders(), null, false, false, false, 122, null);
        }
        Extractor.Companion companion = Extractor.Companion;
        c03311.L$0 = null;
        c03311.L$1 = null;
        c03311.label = 2;
        Object objExtract = companion.extract(str, server2, c03311);
        return objExtract == tk0Var ? tk0Var : objExtract;
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object search(String str, int i, qj0<? super List<? extends AppAdapter.Item>> qj0Var) {
        return c24.J(str) ? genres : searchItems(t00.v("query", str), 26, i, qj0Var);
    }

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class HomeTag {
        private final String name;
        private final String slug;
        private final String tagType;

        public HomeTag(String str, String str2, String str3) {
            xv1.f(str, "slug");
            xv1.f(str2, "name");
            this.slug = str;
            this.name = str2;
            this.tagType = str3;
        }

        public static /* synthetic */ HomeTag copy$default(HomeTag homeTag, String str, String str2, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                str = homeTag.slug;
            }
            if ((i & 2) != 0) {
                str2 = homeTag.name;
            }
            if ((i & 4) != 0) {
                str3 = homeTag.tagType;
            }
            return homeTag.copy(str, str2, str3);
        }

        public final String component1() {
            return this.slug;
        }

        public final String component2() {
            return this.name;
        }

        public final String component3() {
            return this.tagType;
        }

        public final HomeTag copy(String str, String str2, String str3) {
            xv1.f(str, "slug");
            xv1.f(str2, "name");
            return new HomeTag(str, str2, str3);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof HomeTag)) {
                return false;
            }
            HomeTag homeTag = (HomeTag) obj;
            return xv1.a(this.slug, homeTag.slug) && xv1.a(this.name, homeTag.name) && xv1.a(this.tagType, homeTag.tagType);
        }

        public final String getName() {
            return this.name;
        }

        public final String getSlug() {
            return this.slug;
        }

        public final String getTagType() {
            return this.tagType;
        }

        public int hashCode() {
            int iC = sc0.c(this.slug.hashCode() * 31, 31, this.name);
            String str = this.tagType;
            return iC + (str == null ? 0 : str.hashCode());
        }

        public String toString() {
            String str = this.slug;
            String str2 = this.name;
            return sc0.i(t00.t("HomeTag(slug=", str, ", name=", str2, ", tagType="), this.tagType, ")");
        }

        public /* synthetic */ HomeTag(String str, String str2, String str3, int i, tp0 tp0Var) {
            this(str, str2, (i & 4) != 0 ? null : str3);
        }
    }
}
