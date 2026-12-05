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
import com.streamflixreborn.streamflix.models.sololatino.Embed;
import com.streamflixreborn.streamflix.models.sololatino.Item;
import com.streamflixreborn.streamflix.utils.DnsResolver;
import com.tanasi.retrofit_jsoup.converter.JsoupConverterFactory;
import defpackage.ae3;
import defpackage.b56;
import defpackage.b92;
import defpackage.bq1;
import defpackage.bx0;
import defpackage.c11;
import defpackage.c24;
import defpackage.cd2;
import defpackage.ck3;
import defpackage.d76;
import defpackage.dz;
import defpackage.e86;
import defpackage.f11;
import defpackage.gk3;
import defpackage.i24;
import defpackage.ic0;
import defpackage.ig5;
import defpackage.im0;
import defpackage.j21;
import defpackage.j24;
import defpackage.jc0;
import defpackage.jw0;
import defpackage.k24;
import defpackage.kc0;
import defpackage.kg3;
import defpackage.l46;
import defpackage.lo2;
import defpackage.mg1;
import defpackage.nm3;
import defpackage.o56;
import defpackage.og;
import defpackage.ok5;
import defpackage.pu4;
import defpackage.pv1;
import defpackage.qj0;
import defpackage.qv1;
import defpackage.qv4;
import defpackage.qx1;
import defpackage.r74;
import defpackage.rf1;
import defpackage.rn0;
import defpackage.sc0;
import defpackage.sj0;
import defpackage.sk0;
import defpackage.t00;
import defpackage.tj2;
import defpackage.tk0;
import defpackage.tt2;
import defpackage.tw1;
import defpackage.u80;
import defpackage.ul3;
import defpackage.ut2;
import defpackage.v54;
import defpackage.wl3;
import defpackage.xv1;
import defpackage.yg;
import defpackage.yj0;
import defpackage.z82;
import defpackage.zj0;
import defpackage.zq0;
import java.io.File;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class SoloLatinoProvider implements Provider {
    public static final SoloLatinoProvider INSTANCE;
    private static final String baseUrl;
    private static final ut2 client;
    private static final qx1 json;
    private static final String language;
    private static final String logo;
    private static final String name;
    private static final nm3 retrofit;
    private static final SoloLatinoService service;

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public interface SoloLatinoService {
        @mg1
        Object getPage(@qv4 String str, qj0<? super bx0> qj0Var);
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.SoloLatinoProvider$getEpisodesBySeason$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.SoloLatinoProvider", f = "SoloLatinoProvider.kt", l = {427}, m = "getEpisodesBySeason")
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
            return SoloLatinoProvider.this.getEpisodesBySeason(null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.SoloLatinoProvider$getGenre$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.SoloLatinoProvider", f = "SoloLatinoProvider.kt", l = {252}, m = "getGenre")
    public static final class C04221 extends sj0 {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C04221(qj0<? super C04221> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SoloLatinoProvider.this.getGenre(null, 0, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.SoloLatinoProvider$getHome$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.SoloLatinoProvider$getHome$2", f = "SoloLatinoProvider.kt", l = {84}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends v54 implements rf1 {
        Object L$0;
        int label;

        public AnonymousClass2(qj0<? super AnonymousClass2> qj0Var) {
            super(2, qj0Var);
        }

        @Override // defpackage.nr
        public final qj0<pu4> create(Object obj, qj0<?> qj0Var) {
            return new AnonymousClass2(qj0Var);
        }

        @Override // defpackage.rf1
        public final Object invoke(sk0 sk0Var, qj0<? super List<Category>> qj0Var) {
            return ((AnonymousClass2) create(sk0Var, qj0Var)).invokeSuspend(pu4.a);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            List list;
            tk0 tk0Var = tk0.R;
            int i = this.label;
            if (i == 0) {
                o56.d(obj);
                ArrayList arrayList = new ArrayList();
                try {
                    SoloLatinoService soloLatinoService = SoloLatinoProvider.service;
                    String baseUrl = SoloLatinoProvider.INSTANCE.getBaseUrl();
                    this.L$0 = arrayList;
                    this.label = 1;
                    Object page = soloLatinoService.getPage(baseUrl, this);
                    if (page == tk0Var) {
                        return tk0Var;
                    }
                    list = arrayList;
                    obj = page;
                } catch (Exception unused) {
                    return arrayList;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                list = (List) this.L$0;
                try {
                    o56.d(obj);
                } catch (Exception unused2) {
                    return list;
                }
            }
            bx0 bx0Var = (bx0) obj;
            List listP0 = ic0.p0(SoloLatinoProvider.INSTANCE.parseBannerShows(bx0Var), 12);
            if (!listP0.isEmpty()) {
                list.add(new Category("", listP0));
            }
            f11 f11VarA0 = bx0Var.a0("section");
            int size = f11VarA0.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj2 = f11VarA0.get(i2);
                i2++;
                c11 c11Var = (c11) obj2;
                c11 c11VarB0 = c11Var.b0(".section-title");
                String strD0 = c11VarB0 != null ? c11VarB0.d0() : null;
                if (strD0 != null) {
                    List mixed = SoloLatinoProvider.INSTANCE.parseMixed(c11Var);
                    if (!mixed.isEmpty()) {
                        list.add(new Category(strD0, ic0.p0(mixed, 12)));
                    }
                }
            }
            return list;
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.SoloLatinoProvider$getMovie$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.SoloLatinoProvider", f = "SoloLatinoProvider.kt", l = {266}, m = "getMovie")
    public static final class C04231 extends sj0 {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C04231(qj0<? super C04231> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SoloLatinoProvider.this.getMovie(null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.SoloLatinoProvider$getMovies$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.SoloLatinoProvider", f = "SoloLatinoProvider.kt", l = {232}, m = "getMovies")
    public static final class C04241 extends sj0 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C04241(qj0<? super C04241> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SoloLatinoProvider.this.getMovies(0, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.SoloLatinoProvider$getPeople$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.SoloLatinoProvider", f = "SoloLatinoProvider.kt", l = {705}, m = "getPeople")
    public static final class C04251 extends sj0 {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C04251(qj0<? super C04251> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SoloLatinoProvider.this.getPeople(null, 0, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.SoloLatinoProvider$getServers$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.SoloLatinoProvider", f = "SoloLatinoProvider.kt", l = {454, 465, 524, 527}, m = "getServers")
    public static final class C04261 extends sj0 {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public C04261(qj0<? super C04261> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SoloLatinoProvider.this.getServers(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.SoloLatinoProvider$getServers$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.SoloLatinoProvider$getServers$2", f = "SoloLatinoProvider.kt", l = {516}, m = "invokeSuspend")
    public static final class C04272 extends v54 implements rf1 {
        final /* synthetic */ List<Video.Server> $allServers;
        final /* synthetic */ String $id;
        final /* synthetic */ String $playerToken;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C04272(String str, String str2, List<Video.Server> list, qj0<? super C04272> qj0Var) {
            super(2, qj0Var);
            this.$playerToken = str;
            this.$id = str2;
            this.$allServers = list;
        }

        private static final void invokeSuspend$addXsrfHeader(ck3 ck3Var) throws UnsupportedEncodingException {
            Object next;
            zj0 zj0Var = SoloLatinoProvider.client.a0;
            String baseUrl = SoloLatinoProvider.INSTANCE.getBaseUrl();
            xv1.f(baseUrl, "<this>");
            bq1 bq1Var = new bq1();
            bq1Var.f(null, baseUrl);
            Iterator it = zj0Var.loadForRequest(bq1Var.c()).iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!((yj0) next).a.equals("XSRF-TOKEN"));
            yj0 yj0Var = (yj0) next;
            String str = yj0Var != null ? yj0Var.b : null;
            if (str != null) {
                String strDecode = URLDecoder.decode(str, "UTF-8");
                xv1.c(strDecode);
                ck3Var.d("X-XSRF-TOKEN", strDecode);
            }
        }

        @Override // defpackage.nr
        public final qj0<pu4> create(Object obj, qj0<?> qj0Var) {
            return new C04272(this.$playerToken, this.$id, this.$allServers, qj0Var);
        }

        @Override // defpackage.rf1
        public final Object invoke(sk0 sk0Var, qj0<? super pu4> qj0Var) {
            return ((C04272) create(sk0Var, qj0Var)).invokeSuspend(pu4.a);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            tk0 tk0Var = tk0.R;
            int i = this.label;
            try {
                if (i == 0) {
                    o56.d(obj);
                    tw1 tw1Var = new tw1();
                    tw1Var.y(this.$playerToken, "t");
                    String string = tw1Var.toString();
                    xv1.e(string, "toString(...)");
                    Pattern pattern = tj2.d;
                    gk3 gk3VarN = im0.n(string, ok5.a("application/json"));
                    ck3 ck3Var = new ck3();
                    SoloLatinoProvider soloLatinoProvider = SoloLatinoProvider.INSTANCE;
                    ck3Var.h(soloLatinoProvider.getBaseUrl() + "/api/player-url");
                    ck3Var.f("POST", gk3VarN);
                    ck3Var.d("Referer", this.$id);
                    ck3Var.d("X-Requested-With", "XMLHttpRequest");
                    ck3Var.d("Content-Type", "application/json");
                    ck3Var.d("Accept", "application/json");
                    invokeSuspend$addXsrfHeader(ck3Var);
                    ul3 ul3VarG = SoloLatinoProvider.client.b(ck3Var.b()).g();
                    int i2 = ul3VarG.U;
                    if (i2 == 419 || i2 == 403) {
                        ul3VarG.close();
                        ck3 ck3Var2 = new ck3();
                        ck3Var2.h(soloLatinoProvider.getBaseUrl() + "/sanctum/csrf-cookie");
                        SoloLatinoProvider.client.b(ck3Var2.b()).g().close();
                        ck3 ck3Var3 = new ck3();
                        ck3Var3.h(soloLatinoProvider.getBaseUrl() + "/api/player-url");
                        ck3Var3.f("POST", gk3VarN);
                        ck3Var3.d("Referer", this.$id);
                        ck3Var3.d("X-Requested-With", "XMLHttpRequest");
                        ck3Var3.d("Content-Type", "application/json");
                        ck3Var3.d("Accept", "application/json");
                        invokeSuspend$addXsrfHeader(ck3Var3);
                        ul3VarG = SoloLatinoProvider.client.b(ck3Var3.b()).g();
                    }
                    wl3 wl3Var = ul3VarG.X;
                    String strQ = wl3Var != null ? wl3Var.q() : "";
                    ul3VarG.close();
                    String strW = new tw1(strQ).w("url", "");
                    xv1.c(strW);
                    if (strW.length() > 0) {
                        String str = this.$id;
                        this.label = 1;
                        obj = soloLatinoProvider.processIframe(strW, str, this);
                        if (obj == tk0Var) {
                            return tk0Var;
                        }
                    }
                    return pu4.a;
                }
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                o56.d(obj);
                this.$allServers.addAll((List) obj);
            } catch (Exception unused) {
            }
            return pu4.a;
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.SoloLatinoProvider$getServers$3, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.SoloLatinoProvider$getServers$3", f = "SoloLatinoProvider.kt", l = {539}, m = "invokeSuspend")
    public static final class AnonymousClass3 extends v54 implements rf1 {
        final /* synthetic */ List<Video.Server> $allServers;
        final /* synthetic */ String $id;
        final /* synthetic */ String $playerId;
        final /* synthetic */ String $playerModel;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(String str, String str2, String str3, List<Video.Server> list, qj0<? super AnonymousClass3> qj0Var) {
            super(2, qj0Var);
            this.$playerModel = str;
            this.$playerId = str2;
            this.$id = str3;
            this.$allServers = list;
        }

        @Override // defpackage.nr
        public final qj0<pu4> create(Object obj, qj0<?> qj0Var) {
            return new AnonymousClass3(this.$playerModel, this.$playerId, this.$id, this.$allServers, qj0Var);
        }

        @Override // defpackage.rf1
        public final Object invoke(sk0 sk0Var, qj0<? super pu4> qj0Var) {
            return ((AnonymousClass3) create(sk0Var, qj0Var)).invokeSuspend(pu4.a);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            tk0 tk0Var = tk0.R;
            int i = this.label;
            try {
                if (i == 0) {
                    o56.d(obj);
                    ck3 ck3Var = new ck3();
                    SoloLatinoProvider soloLatinoProvider = SoloLatinoProvider.INSTANCE;
                    ck3Var.h(soloLatinoProvider.getBaseUrl() + "/api/player-url/" + this.$playerModel + "/" + this.$playerId);
                    ck3Var.d("Referer", this.$id);
                    ck3Var.d("X-Requested-With", "XMLHttpRequest");
                    wl3 wl3Var = SoloLatinoProvider.client.b(ck3Var.b()).g().X;
                    String strW = new tw1(wl3Var != null ? wl3Var.q() : "").w("url", "");
                    xv1.c(strW);
                    if (strW.length() > 0) {
                        String str = this.$id;
                        this.label = 1;
                        obj = soloLatinoProvider.processIframe(strW, str, this);
                        if (obj == tk0Var) {
                            return tk0Var;
                        }
                    }
                    return pu4.a;
                }
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                o56.d(obj);
                this.$allServers.addAll((List) obj);
            } catch (Exception unused) {
            }
            return pu4.a;
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.SoloLatinoProvider$getTvShow$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.SoloLatinoProvider", f = "SoloLatinoProvider.kt", l = {345}, m = "getTvShow")
    public static final class C04281 extends sj0 {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C04281(qj0<? super C04281> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SoloLatinoProvider.this.getTvShow(null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.SoloLatinoProvider$getTvShows$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.SoloLatinoProvider", f = "SoloLatinoProvider.kt", l = {242}, m = "getTvShows")
    public static final class C04291 extends sj0 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C04291(qj0<? super C04291> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SoloLatinoProvider.this.getTvShows(0, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.SoloLatinoProvider$processIframe$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.SoloLatinoProvider", f = "SoloLatinoProvider.kt", l = {586}, m = "processIframe")
    public static final class C04301 extends sj0 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C04301(qj0<? super C04301> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SoloLatinoProvider.this.processIframe(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.SoloLatinoProvider$search$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.SoloLatinoProvider", f = "SoloLatinoProvider.kt", l = {222}, m = "search")
    public static final class C04311 extends sj0 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C04311(qj0<? super C04311> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SoloLatinoProvider.this.search(null, 0, this);
        }
    }

    static {
        SoloLatinoProvider soloLatinoProvider = new SoloLatinoProvider();
        INSTANCE = soloLatinoProvider;
        name = "SoloLatino";
        baseUrl = "https://sololatino.net";
        language = TranslateLanguage.SPANISH;
        ut2 okHttpClient = soloLatinoProvider.getOkHttpClient();
        client = okHttpClient;
        r74 r74Var = new r74(21);
        r74Var.w(soloLatinoProvider.getBaseUrl());
        r74Var.p(JsoupConverterFactory.Companion.create());
        r74Var.D(okHttpClient);
        nm3 nm3VarZ = r74Var.z();
        retrofit = nm3VarZ;
        service = (SoloLatinoService) nm3VarZ.b(SoloLatinoService.class);
        logo = t00.p(soloLatinoProvider.getBaseUrl(), "/images/logo.png");
        json = ig5.a(SoloLatinoProvider$json$1.INSTANCE);
    }

    private SoloLatinoProvider() {
    }

    private final String decodeBase64Link(String str) {
        int i;
        int iH;
        try {
            List listA0 = c24.a0(str, new String[]{"."}, 0, 6);
            if (listA0.size() != 3) {
                return null;
            }
            String str2 = (String) listA0.get(1);
            int length = str2.length() % 4;
            if (length != 0) {
                str2 = str2 + k24.p(4 - length, "=");
            }
            byte[] bArrDecode = Base64.decode(str2, 0);
            xv1.e(bArrDecode, "decode(...)");
            String str3 = new String(bArrDecode, u80.a);
            int iH2 = c24.H(str3, "\"link\":\"", 0, false, 6);
            if (iH2 != -1 && (iH = c24.H(str3, "\"", (i = iH2 + 8), false, 4)) != -1) {
                String strSubstring = str3.substring(i, iH);
                xv1.e(strSubstring, "substring(...)");
                return strSubstring;
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    private final String decryptAES(String str, byte[] bArr) {
        try {
            byte[] bArrDecode = Base64.decode(str, 0);
            xv1.c(bArrDecode);
            byte[] bArrS = yg.s(0, bArrDecode, 16);
            byte[] bArrS2 = yg.s(16, bArrDecode, bArrDecode.length);
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
            cipher.init(2, new SecretKeySpec(bArr, "AES"), new IvParameterSpec(bArrS));
            byte[] bArrDoFinal = cipher.doFinal(bArrS2);
            xv1.e(bArrDoFinal, "doFinal(...)");
            return new String(bArrDoFinal, u80.a);
        } catch (Exception unused) {
            return null;
        }
    }

    private final ut2 getOkHttpClient() {
        dz dzVar = new dz(new File("cacheDir", "okhttpcache"));
        tt2 tt2VarA = ae3.a();
        tt2VarA.c.add(new qv1() { // from class: com.streamflixreborn.streamflix.providers.SoloLatinoProvider$getOkHttpClient$$inlined$-addInterceptor$1
            @Override // defpackage.qv1
            public final ul3 intercept(pv1 pv1Var) {
                xv1.f(pv1Var, "chain");
                kg3 kg3Var = (kg3) pv1Var;
                ck3 ck3VarB = kg3Var.e.b();
                ck3VarB.d("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/115.0.0.0 Safari/537.36");
                return kg3Var.b(ck3VarB.b());
            }
        });
        tt2VarA.j = new lo2();
        tt2VarA.k = dzVar;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        tt2VarA.e(30L, timeUnit);
        tt2VarA.b(30L, timeUnit);
        return t00.e(DnsResolver.INSTANCE, tt2VarA, tt2VarA);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:33:0x0090  */
    /* JADX WARN: Code duplicated, block: B:46:0x00cc  */
    /* JADX WARN: Multi-variable type inference failed */
    public final List<Show> parseBannerShows(bx0 bx0Var) {
        String strI0;
        c11 c11VarB0;
        String str;
        String strD0;
        String str2;
        String strD1;
        String strD2;
        String strH;
        f11 f11VarA0 = bx0Var.a0(".hero__slide");
        ArrayList arrayListU = t00.u(f11VarA0, "select(...)");
        int size = f11VarA0.size();
        int i = 0;
        while (i < size) {
            Object obj = f11VarA0.get(i);
            i++;
            c11 c11Var = (c11) obj;
            c11 c11VarB1 = c11Var.b0("a.btn-accent");
            Object movie = null;
            if (c11VarB1 != null) {
                String strH2 = c11VarB1.h("href");
                xv1.c(strH2);
                if (!k24.u(strH2, "http", false)) {
                    strH2 = t00.p(INSTANCE.getBaseUrl(), strH2);
                }
                String str3 = strH2;
                c11 c11VarB2 = c11Var.b0(".hero__bg");
                String strH3 = c11VarB2 != null ? c11VarB2.h("style") : null;
                String string = "";
                if (strH3 == null) {
                    strH3 = "";
                }
                if (c24.w(strH3, "url('", false)) {
                    String strF0 = c24.f0(strH3, "url('", strH3);
                    strI0 = c24.i0(strF0, "')", strF0);
                } else {
                    strI0 = "";
                }
                c11 c11VarB3 = c11Var.b0(".hero__logo-img");
                if (c11VarB3 == null || (strH = c11VarB3.h("alt")) == null) {
                    c11VarB0 = c11Var.b0(".hero__content p.font-display");
                    if (c11VarB0 != null && (strD0 = c11VarB0.d0()) != null) {
                        string = c24.p0(strD0).toString();
                    }
                    str = string;
                } else {
                    if (c24.J(strH)) {
                        strH = null;
                    }
                    if (strH == null) {
                        c11VarB0 = c11Var.b0(".hero__content p.font-display");
                        if (c11VarB0 != null) {
                            string = c24.p0(strD0).toString();
                        }
                        str = string;
                    } else {
                        str = strH;
                    }
                }
                c11 c11VarB4 = c11Var.b0("div.flex.items-center span");
                if (c11VarB4 == null || (strD2 = c11VarB4.d0()) == null) {
                    str2 = null;
                } else {
                    Pattern patternCompile = Pattern.compile("\\d{4}");
                    xv1.e(patternCompile, "compile(...)");
                    if (patternCompile.matcher(strD2).matches()) {
                        str2 = strD2;
                    } else {
                        str2 = null;
                    }
                }
                c11 c11VarB5 = c11Var.b0(".text-sm.leading-relaxed.line-clamp-4");
                if (c11VarB5 != null && (strD1 = c11VarB5.d0()) != null) {
                    movie = c24.p0(strD1).toString();
                }
                String str4 = movie;
                xv1.c(str3);
                movie = c24.w(str3, "/pelicula/", false) ? new Movie(str3, str, str4, str2, null, null, null, null, null, strI0, null, null, null, null, null, null, false, 130544, null) : new TvShow(str3, str, str4, str2, null, null, null, null, null, strI0, null, null, null, null, null, null, null, false, 261616, null);
            }
            if (movie != null) {
                arrayListU.add(movie);
            }
        }
        return arrayListU;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final List<Show> parseMixed(c11 c11Var) {
        Object obj;
        boolean z = c11Var instanceof bx0;
        f11 f11VarA0 = c11Var.a0("div.card");
        xv1.c(f11VarA0);
        ArrayList arrayList = new ArrayList();
        int size = f11VarA0.size();
        int i = 0;
        while (i < size) {
            Object obj2 = f11VarA0.get(i);
            i++;
            c11 c11Var2 = (c11) obj2;
            c11 c11VarB0 = c11Var2.b0("a");
            Object movie = null;
            if (c11VarB0 == null) {
                f11 f11VarY = c11Var2.Y();
                int size2 = f11VarY.size();
                int i2 = 0;
                do {
                    if (i2 >= size2) {
                        obj = null;
                        break;
                    }
                    obj = f11VarY.get(i2);
                    i2++;
                } while (!xv1.a(((c11) obj).U.R, "a"));
                c11VarB0 = (c11) obj;
            }
            String strH = c11VarB0 != null ? c11VarB0.h("href") : null;
            if (strH != null) {
                if (!k24.u(strH, "http", false)) {
                    strH = t00.p(INSTANCE.getBaseUrl(), strH);
                }
                String str = strH;
                c11 c11VarB1 = c11Var2.b0("img.card__poster");
                String strH2 = c11VarB1 != null ? c11VarB1.h("src") : null;
                String str2 = strH2 == null ? "" : strH2;
                c11 c11VarB2 = c11Var2.b0(".card__title");
                String strD0 = c11VarB2 != null ? c11VarB2.d0() : null;
                String str3 = strD0 == null ? "" : strD0;
                c11 c11VarB3 = c11Var2.b0(".card__year");
                String strD1 = c11VarB3 != null ? c11VarB3.d0() : null;
                movie = (c11Var2.b0(".badge-movie") != null || c24.w(str, "/pelicula/", false)) ? new Movie(str, str3, null, strD1, null, null, null, null, str2, null, null, null, null, null, null, null, false, 130804, null) : new TvShow(str, str3, null, strD1, null, null, null, null, str2, null, null, null, null, null, null, null, null, false, 261876, null);
            }
            if (movie != null) {
                arrayList.add(movie);
            }
        }
        return arrayList;
    }

    private final List<Movie> parseMovies(bx0 bx0Var) {
        List<Show> mixed = parseMixed(bx0Var);
        ArrayList arrayList = new ArrayList();
        for (Object obj : mixed) {
            if (obj instanceof Movie) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    private final List<TvShow> parseTvShows(bx0 bx0Var) {
        List<Show> mixed = parseMixed(bx0Var);
        ArrayList arrayList = new ArrayList();
        for (Object obj : mixed) {
            if (obj instanceof TvShow) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:64:0x0167  */
    /* JADX WARN: Code duplicated, block: B:7:0x0021  */
    /* JADX WARN: Code duplicated, block: B:82:0x01c6 A[Catch: Exception -> 0x0207, TRY_LEAVE, TryCatch #1 {Exception -> 0x0207, blocks: (B:43:0x00e5, B:45:0x00fe, B:46:0x0124, B:48:0x012a, B:49:0x0138, B:66:0x016b, B:67:0x0173, B:69:0x0179, B:71:0x0189, B:73:0x0193, B:75:0x01aa, B:82:0x01c6, B:79:0x01b9, B:51:0x013c, B:55:0x0148, B:58:0x0153, B:62:0x015f), top: B:152:0x00e5 }] */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Instruction removed from duplicated block: B:82:0x01c6, please report this as an issue */
    public final Object processIframe(String str, String str2, qj0<? super List<Video.Server>> qj0Var) {
        C04301 c04301;
        SoloLatinoProvider soloLatinoProvider;
        byte[] bArrSolvePoW;
        String strH;
        Object obj;
        String strD0;
        String str3;
        String str4;
        Iterator it;
        String str5;
        String strDecryptAES;
        String str6;
        if (qj0Var instanceof C04301) {
            c04301 = (C04301) qj0Var;
            int i = c04301.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c04301.label = i - Integer.MIN_VALUE;
            } else {
                c04301 = new C04301(qj0Var);
            }
        } else {
            c04301 = new C04301(qj0Var);
        }
        Object page = c04301.result;
        tk0 tk0Var = tk0.R;
        int i2 = c04301.label;
        try {
            if (i2 == 0) {
                o56.d(page);
                SoloLatinoService soloLatinoService = service;
                c04301.L$0 = this;
                c04301.label = 1;
                page = soloLatinoService.getPage(str, c04301);
                if (page == tk0Var) {
                    return tk0Var;
                }
                soloLatinoProvider = this;
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                soloLatinoProvider = (SoloLatinoProvider) c04301.L$0;
                o56.d(page);
            }
            bx0 bx0Var = (bx0) page;
            String strV = bx0Var.V();
            ArrayList arrayList = new ArrayList();
            boolean z = false;
            try {
                Pattern patternCompile = Pattern.compile("const\\s+POW_CHALLENGE\\s*=\\s*'([^']+)';");
                xv1.e(patternCompile, "compile(...)");
                xv1.c(strV);
                Matcher matcher = patternCompile.matcher(strV);
                xv1.e(matcher, "matcher(...)");
                b92 b92VarA = b56.a(matcher, 0, strV);
                String str7 = b92VarA != null ? (String) ((z82) b92VarA.a()).get(1) : null;
                Pattern patternCompile2 = Pattern.compile("const\\s+POW_DIFFICULTY\\s*=\\s*(\\d+);");
                xv1.e(patternCompile2, "compile(...)");
                Matcher matcher2 = patternCompile2.matcher(strV);
                xv1.e(matcher2, "matcher(...)");
                b92 b92VarA2 = b56.a(matcher2, 0, strV);
                Integer numK = (b92VarA2 == null || (str6 = (String) ((z82) b92VarA2.a()).get(1)) == null) ? null : j24.k(str6);
                Pattern patternCompile3 = Pattern.compile("const\\s+POW_SALT\\s*=\\s*'([^']+)';");
                xv1.e(patternCompile3, "compile(...)");
                Matcher matcher3 = patternCompile3.matcher(strV);
                xv1.e(matcher3, "matcher(...)");
                b92 b92VarA3 = b56.a(matcher3, 0, strV);
                String str8 = b92VarA3 != null ? (String) ((z82) b92VarA3.a()).get(1) : null;
                bArrSolvePoW = (str7 == null || numK == null || str8 == null) ? null : soloLatinoProvider.solvePoW(str7, numK.intValue(), str8);
            } catch (Exception unused) {
            }
            try {
                Pattern patternCompile4 = Pattern.compile("dataLink = (\\[.+?\\]);");
                xv1.e(patternCompile4, "compile(...)");
                xv1.c(strV);
                Matcher matcher4 = patternCompile4.matcher(strV);
                xv1.e(matcher4, "matcher(...)");
                b92 b92VarA4 = b56.a(matcher4, 0, strV);
                if (b92VarA4 != null) {
                    qx1 qx1Var = json;
                    String str9 = (String) ((z82) b92VarA4.a()).get(1);
                    qx1Var.getClass();
                    Iterator it2 = ((List) qx1Var.a(new og(Item.Companion.serializer()), str9)).iterator();
                    while (it2.hasNext()) {
                        Item item = (Item) it2.next();
                        String video_language = item.getVideo_language();
                        switch (video_language.hashCode()) {
                            case 68962:
                                if (video_language.equals("ESP")) {
                                    str4 = "[CAST]";
                                } else {
                                    str4 = "";
                                }
                                break;
                            case 73209:
                                if (video_language.equals("JAP")) {
                                    str4 = "[JAP]";
                                } else {
                                    str4 = "";
                                }
                                break;
                            case 75135:
                                if (video_language.equals("LAT")) {
                                    str4 = "[LAT]";
                                } else {
                                    str4 = "";
                                }
                                break;
                            case 82464:
                                if (video_language.equals("SUB")) {
                                    str4 = "[SUB]";
                                } else {
                                    str4 = "";
                                }
                                break;
                            default:
                                str4 = "";
                                break;
                        }
                        for (Embed embed : item.getSortedEmbeds()) {
                            if (!k24.n(embed.getServername(), "download")) {
                                if (c24.w(embed.getLink(), ".", z)) {
                                    it = it2;
                                    if (c24.a0(embed.getLink(), new String[]{"."}, 0, 6).size() == 3) {
                                        strDecryptAES = soloLatinoProvider.decodeBase64Link(embed.getLink());
                                    }
                                    str5 = strDecryptAES;
                                    if (str5 != null) {
                                        arrayList.add(new Video.Server(str5, c24.p0(embed.getServername() + " " + str4).toString(), null, 4, null));
                                    }
                                    it2 = it;
                                    z = false;
                                } else {
                                    it = it2;
                                }
                                if (bArrSolvePoW != null) {
                                    strDecryptAES = soloLatinoProvider.decryptAES(embed.getLink(), bArrSolvePoW);
                                    str5 = strDecryptAES;
                                } else {
                                    str5 = null;
                                }
                                if (str5 != null) {
                                    arrayList.add(new Video.Server(str5, c24.p0(embed.getServername() + " " + str4).toString(), null, 4, null));
                                }
                                it2 = it;
                                z = false;
                            }
                        }
                    }
                }
            } catch (Exception unused2) {
            }
            try {
                f11 f11VarA0 = bx0Var.a0(".ODDIV .OD_1 li[onclick]");
                int size = f11VarA0.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj2 = f11VarA0.get(i3);
                    i3++;
                    c11 c11Var = (c11) obj2;
                    String strH2 = c11Var.h("onclick");
                    Pattern patternCompile5 = Pattern.compile("go_to_playerVast\\(\\s*'([^']+)'");
                    xv1.e(patternCompile5, "compile(...)");
                    xv1.c(strH2);
                    Matcher matcher5 = patternCompile5.matcher(strH2);
                    xv1.e(matcher5, "matcher(...)");
                    b92 b92VarA5 = b56.a(matcher5, 0, strH2);
                    String string = (b92VarA5 == null || (str3 = (String) ic0.W(1, b92VarA5.a())) == null) ? null : c24.p0(str3).toString();
                    String str10 = string == null ? "" : string;
                    if (!c24.J(str10)) {
                        c11 c11VarB0 = c11Var.b0("span");
                        String string2 = (c11VarB0 == null || (strD0 = c11VarB0.d0()) == null) ? null : c24.p0(strD0).toString();
                        String str11 = string2 == null ? "" : string2;
                        if (!str11.equalsIgnoreCase("1fichier") && !str11.equalsIgnoreCase("download")) {
                            if (!arrayList.isEmpty()) {
                                int size2 = arrayList.size();
                                int i4 = 0;
                                do {
                                    if (i4 < size2) {
                                        obj = arrayList.get(i4);
                                        i4++;
                                    }
                                } while (!xv1.a(((Video.Server) obj).getId(), str10));
                            }
                            arrayList.add(new Video.Server(str10, str11, null, 4, null));
                            break;
                        }
                    }
                }
            } catch (Exception unused3) {
            }
            c11 c11VarB1 = bx0Var.b0("iframe");
            if (c11VarB1 == null || (strH = c11VarB1.h("src")) == null) {
                return arrayList;
            }
            String str12 = strH.length() > 0 ? strH : null;
            if (str12 == null) {
                return arrayList;
            }
            String strF0 = c24.f0(str12, "//", str12);
            int i5 = 0;
            String strQ = k24.q(c24.i0(strF0, "/", strF0), "www.", "", false);
            String strI0 = c24.i0(strQ, ".", strQ);
            if (strI0.length() > 0) {
                StringBuilder sb = new StringBuilder();
                String strValueOf = String.valueOf(strI0.charAt(0));
                xv1.d(strValueOf, "null cannot be cast to non-null type java.lang.String");
                String upperCase = strValueOf.toUpperCase(Locale.ROOT);
                xv1.e(upperCase, "toUpperCase(...)");
                sb.append((Object) upperCase);
                String strSubstring = strI0.substring(1);
                xv1.e(strSubstring, "substring(...)");
                sb.append(strSubstring);
                strI0 = sb.toString();
            }
            String str13 = strI0;
            if (!arrayList.isEmpty()) {
                int size3 = arrayList.size();
                while (i5 < size3) {
                    Object obj3 = arrayList.get(i5);
                    i5++;
                    if (xv1.a(((Video.Server) obj3).getId(), str12)) {
                        return arrayList;
                    }
                }
            }
            arrayList.add(new Video.Server(str12, str13, null, 4, null));
            return arrayList;
        } catch (Exception unused4) {
            return j21.R;
        }
    }

    private final byte[] solvePoW(String str, int i, String str2) throws NoSuchAlgorithmException {
        String strP = k24.p(i, "0");
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        int i2 = 0;
        while (true) {
            Charset charset = u80.a;
            byte[] bytes = (str + i2).getBytes(charset);
            xv1.e(bytes, "getBytes(...)");
            byte[] bArrDigest = messageDigest.digest(bytes);
            xv1.c(bArrDigest);
            if (k24.u(yg.x(bArrDigest, SoloLatinoProvider$solvePoW$hashStr$1.INSTANCE), strP, false)) {
                byte[] bytes2 = (str + i2 + str2).getBytes(charset);
                xv1.e(bytes2, "getBytes(...)");
                byte[] bArrDigest2 = messageDigest.digest(bytes2);
                xv1.e(bArrDigest2, "digest(...)");
                return bArrDigest2;
            }
            i2++;
        }
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public String getBaseUrl() {
        return baseUrl;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001f  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getEpisodesBySeason(String str, qj0<? super List<Episode>> qj0Var) {
        AnonymousClass1 anonymousClass1;
        String strF0;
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
        Object page = anonymousClass1.result;
        tk0 tk0Var = tk0.R;
        int i2 = anonymousClass1.label;
        try {
            if (i2 == 0) {
                o56.d(page);
                String strI0 = c24.i0(str, "@", str);
                strF0 = c24.f0(str, "@", str);
                SoloLatinoService soloLatinoService = service;
                anonymousClass1.L$0 = strF0;
                anonymousClass1.label = 1;
                page = soloLatinoService.getPage(strI0, anonymousClass1);
                if (page == tk0Var) {
                    return tk0Var;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                strF0 = (String) anonymousClass1.L$0;
                o56.d(page);
            }
            f11 f11VarA0 = ((bx0) page).a0("div[data-season-panel=" + strF0 + "]");
            xv1.e(f11VarA0, "select(...)");
            c11 c11Var = (c11) ic0.V(f11VarA0);
            if (c11Var != null) {
                f11 f11VarA1 = c11Var.a0("a.ep-item");
                xv1.e(f11VarA1, "select(...)");
                ArrayList arrayList = new ArrayList(kc0.B(f11VarA1, 10));
                int size = f11VarA1.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj = f11VarA1.get(i3);
                    i3++;
                    c11 c11Var2 = (c11) obj;
                    c11 c11VarB0 = c11Var2.b0("p.ep-num");
                    String strH = null;
                    String strD1 = c11VarB0 != null ? c11VarB0.d0() : null;
                    if (strD1 == null) {
                        strD1 = "E0";
                    }
                    StringBuilder sb = new StringBuilder();
                    int length = strD1.length();
                    for (int i4 = 0; i4 < length; i4++) {
                        char cCharAt = strD1.charAt(i4);
                        if (Character.isDigit(cCharAt)) {
                            sb.append(cCharAt);
                        }
                    }
                    String string = sb.toString();
                    xv1.e(string, "toString(...)");
                    Integer numK = j24.k(string);
                    int iIntValue = numK != null ? numK.intValue() : 0;
                    c11 c11VarB1 = c11Var2.b0("p.leading-tight");
                    String strD2 = c11VarB1 != null ? c11VarB1.d0() : null;
                    if (strD2 == null) {
                        strD2 = "Episodio " + iIntValue;
                    }
                    c11 c11VarB2 = c11Var2.b0("p.text-xs.line-clamp-2");
                    if (c11VarB2 == null || (strD0 = c11VarB2.d0()) == null) {
                        c11 c11VarB3 = c11Var2.b0("p[style*='color:#5050a0']");
                        strD0 = c11VarB3 != null ? c11VarB3.d0() : null;
                    }
                    String strH2 = c11Var2.h("href");
                    String string2 = c24.p0(strD2).toString();
                    String string3 = strD0 != null ? c24.p0(strD0).toString() : null;
                    c11 c11VarB4 = c11Var2.b0("img.ep-thumb");
                    if (c11VarB4 != null) {
                        strH = c11VarB4.h("src");
                    }
                    xv1.c(strH2);
                    arrayList.add(new Episode(strH2, iIntValue, string2, null, strH, string3, null, null, 200, null));
                }
                return arrayList;
            }
        } catch (Exception unused) {
        }
        return j21.R;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getGenre(String str, int i, qj0<? super Genre> qj0Var) {
        C04221 c04221;
        String strE;
        String str2;
        SoloLatinoProvider soloLatinoProvider;
        if (qj0Var instanceof C04221) {
            c04221 = (C04221) qj0Var;
            int i2 = c04221.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c04221.label = i2 - Integer.MIN_VALUE;
            } else {
                c04221 = new C04221(qj0Var);
            }
        } else {
            c04221 = new C04221(qj0Var);
        }
        Object page = c04221.result;
        tk0 tk0Var = tk0.R;
        int i3 = c04221.label;
        try {
            if (i3 == 0) {
                o56.d(page);
                if (i > 1) {
                    str2 = getBaseUrl() + "/genero/" + str + "/page/" + i;
                } else {
                    str2 = getBaseUrl() + "/genero/" + str;
                }
                SoloLatinoService soloLatinoService = service;
                c04221.L$0 = this;
                c04221.L$1 = str;
                c04221.label = 1;
                page = soloLatinoService.getPage(str2, c04221);
                if (page == tk0Var) {
                    return tk0Var;
                }
                soloLatinoProvider = this;
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str = (String) c04221.L$1;
                soloLatinoProvider = (SoloLatinoProvider) c04221.L$0;
                o56.d(page);
            }
            List<Show> mixed = soloLatinoProvider.parseMixed((bx0) page);
            String strQ = k24.q(str, "-", " ", false);
            if (strQ.length() > 0) {
                StringBuilder sb = new StringBuilder();
                String strValueOf = String.valueOf(strQ.charAt(0));
                xv1.d(strValueOf, "null cannot be cast to non-null type java.lang.String");
                String upperCase = strValueOf.toUpperCase(Locale.ROOT);
                xv1.e(upperCase, "toUpperCase(...)");
                sb.append((Object) upperCase);
                String strSubstring = strQ.substring(1);
                xv1.e(strSubstring, "substring(...)");
                sb.append(strSubstring);
                strQ = sb.toString();
            }
            return new Genre(str, strQ, mixed);
        } catch (Exception unused) {
            if (str.length() > 0) {
                StringBuilder sb2 = new StringBuilder();
                String strValueOf2 = String.valueOf(str.charAt(0));
                xv1.d(strValueOf2, "null cannot be cast to non-null type java.lang.String");
                sc0.s(strValueOf2, Locale.ROOT, "toUpperCase(...)", sb2);
                strE = sc0.e(str, 1, "substring(...)", sb2);
            } else {
                strE = str;
            }
            return new Genre(str, strE, j21.R);
        }
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getHome(qj0<? super List<Category>> qj0Var) {
        return e86.b(new AnonymousClass2(null), qj0Var);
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
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getMovie(String str, qj0<? super Movie> qj0Var) {
        C04231 c04231;
        SoloLatinoProvider soloLatinoProvider;
        String strL;
        String strD0;
        String strI0;
        Double dG;
        SoloLatinoProvider soloLatinoProvider2;
        Object obj;
        Integer num;
        String str2;
        String str3;
        String str4;
        c11 c11VarB0;
        Movie movie;
        String strH;
        String str5;
        Integer numK;
        String str6;
        Integer numK2;
        String strD1;
        String strH2;
        String str7 = str;
        if (qj0Var instanceof C04231) {
            c04231 = (C04231) qj0Var;
            int i = c04231.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c04231.label = i - Integer.MIN_VALUE;
            } else {
                c04231 = new C04231(qj0Var);
            }
        } else {
            c04231 = new C04231(qj0Var);
        }
        Object page = c04231.result;
        tk0 tk0Var = tk0.R;
        int i2 = c04231.label;
        if (i2 == 0) {
            o56.d(page);
            SoloLatinoService soloLatinoService = service;
            c04231.L$0 = this;
            c04231.L$1 = str7;
            c04231.label = 1;
            page = soloLatinoService.getPage(str7, c04231);
            if (page == tk0Var) {
                return tk0Var;
            }
            soloLatinoProvider = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str7 = (String) c04231.L$1;
            soloLatinoProvider = (SoloLatinoProvider) c04231.L$0;
            o56.d(page);
        }
        String str8 = str7;
        bx0 bx0Var = (bx0) page;
        c11 c11VarB1 = bx0Var.b0("h1");
        if (c11VarB1 == null || (strL = c11VarB1.d0()) == null) {
            strL = bx0Var.a0("nav[aria-label=breadcrumb] span:last-child").l();
        }
        String str9 = strL;
        c11 c11VarB2 = bx0Var.b0("div.-mt-28 img, div.flex-shrink-0.mx-auto img, img.card__poster");
        String strH3 = c11VarB2 != null ? c11VarB2.h("src") : null;
        if (strH3 == null) {
            strH3 = "";
        }
        c11 c11VarB3 = bx0Var.b0(".description");
        if (c11VarB3 == null || (strD0 = c11VarB3.d0()) == null) {
            c11 c11VarB4 = bx0Var.b0(".storyline");
            strD0 = c11VarB4 != null ? c11VarB4.d0() : null;
            if (strD0 == null) {
                c11 c11VarB5 = bx0Var.b0("p.leading-relaxed");
                strD0 = c11VarB5 != null ? c11VarB5.d0() : null;
                if (strD0 == null) {
                    c11 c11VarB6 = bx0Var.b0("p.text-sm");
                    strD0 = c11VarB6 != null ? c11VarB6.d0() : null;
                    if (strD0 == null) {
                        strD0 = "";
                    }
                }
            }
        }
        c11 c11VarB7 = bx0Var.b0(".hero__bg, .detail-hero__bg");
        if (c11VarB7 == null || (strH2 = c11VarB7.h("style")) == null) {
            strI0 = null;
        } else {
            String strF0 = c24.f0(strH2, "url('", strH2);
            strI0 = c24.i0(strF0, "')", strF0);
        }
        c11 c11VarB8 = bx0Var.b0(".rating-badge--tmdb");
        if (c11VarB8 == null || (strD1 = c11VarB8.d0()) == null) {
            dG = null;
        } else {
            b92 b92VarA = b56.a(t00.x("(\\d+\\.?\\d*)", "compile(...)", strD1, "matcher(...)"), 0, strD1);
            dG = b92VarA != null ? i24.g(b92VarA.c()) : null;
        }
        f11 f11VarA0 = bx0Var.a0("div.flex.flex-wrap.items-center.gap-4.text-sm.mb-5 span");
        xv1.e(f11VarA0, "select(...)");
        ArrayList arrayList = new ArrayList(kc0.B(f11VarA0, 10));
        int i3 = 0;
        for (int size = f11VarA0.size(); i3 < size; size = size) {
            Object obj2 = f11VarA0.get(i3);
            i3++;
            arrayList.add(((c11) obj2).d0());
        }
        int size2 = arrayList.size();
        int i4 = 0;
        loop1: while (true) {
            if (i4 >= size2) {
                soloLatinoProvider2 = soloLatinoProvider;
                obj = null;
                break;
            }
            obj = arrayList.get(i4);
            i4++;
            int i5 = size2;
            String str10 = (String) obj;
            xv1.c(str10);
            soloLatinoProvider2 = soloLatinoProvider;
            ArrayList arrayList2 = arrayList;
            if (c24.w(str10, "h", false)) {
                break;
            }
            if (c24.w(str10, "m", false)) {
                for (int i6 = 0; i6 < str10.length(); i6++) {
                    if (Character.isDigit(str10.charAt(i6))) {
                        break loop1;
                    }
                }
            }
            size2 = i5;
            soloLatinoProvider = soloLatinoProvider2;
            arrayList = arrayList2;
        }
        String str11 = (String) obj;
        if (str11 != null) {
            b92 b92VarA2 = b56.a(t00.x("(\\d+)h", "compile(...)", str11, "matcher(...)"), 0, str11);
            int iIntValue = (b92VarA2 == null || (str6 = (String) ((z82) b92VarA2.a()).get(1)) == null || (numK2 = j24.k(str6)) == null) ? 0 : numK2.intValue();
            b92 b92VarA3 = b56.a(t00.x("(\\d+)m", "compile(...)", str11, "matcher(...)"), 0, str11);
            int iIntValue2 = (b92VarA3 == null || (str5 = (String) ((z82) b92VarA3.a()).get(1)) == null || (numK = j24.k(str5)) == null) ? 0 : numK.intValue();
            num = (iIntValue == 0 && iIntValue2 == 0) ? null : new Integer((iIntValue * 60) + iIntValue2);
        } else {
            num = null;
        }
        c11 c11VarB9 = bx0Var.b0("span.date");
        if (c11VarB9 == null || (strD0 = c11VarB9.d0()) == null) {
            c11 c11VarB10 = bx0Var.b0(".card__year");
            if (c11VarB10 != null) {
                String strD2 = c11VarB10.d0();
                str2 = strD2;
            } else {
                str2 = null;
            }
        } else {
            str2 = strD2;
        }
        c11 c11VarB11 = bx0Var.b0("button[data-trailer]");
        String strConcat = (c11VarB11 == null || (strH = c11VarB11.h("data-trailer")) == null) ? null : "https://www.youtube.com/watch?v=".concat(strH);
        f11 f11VarA1 = bx0Var.a0("div.flex-1.min-w-0 a[href*=/genero/]");
        xv1.e(f11VarA1, "select(...)");
        ArrayList arrayList3 = new ArrayList(kc0.B(f11VarA1, 10));
        int i7 = 0;
        for (int size3 = f11VarA1.size(); i7 < size3; size3 = size3) {
            Object obj3 = f11VarA1.get(i7);
            i7++;
            f11 f11Var = f11VarA1;
            String strD3 = ((c11) obj3).d0();
            xv1.e(strD3, "text(...)");
            arrayList3.add(new Genre("", strD3, null, 4, null));
            f11VarA1 = f11Var;
        }
        f11 f11VarA2 = bx0Var.a0("div.cast-card");
        xv1.e(f11VarA2, "select(...)");
        ArrayList arrayList4 = new ArrayList(kc0.B(f11VarA2, 10));
        int size4 = f11VarA2.size();
        int i8 = 0;
        while (true) {
            str3 = str8;
            str4 = str9;
            if (i8 >= size4) {
                break;
            }
            Object obj4 = f11VarA2.get(i8);
            i8++;
            f11 f11Var2 = f11VarA2;
            c11 c11Var = (c11) obj4;
            c11 c11VarB12 = c11Var.b0("a");
            String strH4 = c11VarB12 != null ? c11VarB12.h("href") : null;
            String str12 = strH4 == null ? "" : strH4;
            c11 c11VarB13 = c11Var.b0("p.font-semibold");
            String strD4 = c11VarB13 != null ? c11VarB13.d0() : null;
            String str13 = strD4 == null ? "" : strD4;
            c11 c11VarB14 = c11Var.b0("img");
            arrayList4.add(new People(str12, str13, c11VarB14 != null ? c11VarB14.h("src") : null, null, null, null, null, null, 248, null));
            str8 = str3;
            str9 = str4;
            f11VarA2 = f11Var2;
        }
        f11 f11VarA3 = bx0Var.a0("div.card, article.card");
        ArrayList arrayListU = t00.u(f11VarA3, "select(...)");
        int size5 = f11VarA3.size();
        int i9 = 0;
        while (i9 < size5) {
            Object obj5 = f11VarA3.get(i9);
            int i10 = i9 + 1;
            f11 f11Var3 = f11VarA3;
            c11 c11Var2 = (c11) obj5;
            int i11 = size5;
            c11 c11VarB15 = c11Var2.b0("a");
            if (c11VarB15 == null || (c11VarB0 = c11Var2.b0("img")) == null) {
                movie = null;
            } else {
                String strH5 = c11VarB15.h("href");
                xv1.c(strH5);
                if (!k24.u(strH5, "http", false)) {
                    strH5 = t00.p(INSTANCE.getBaseUrl(), strH5);
                }
                String str14 = strH5;
                String strH6 = c11VarB0.h("src");
                if (strH6 == null) {
                    strH6 = c11VarB0.h("data-srcset");
                }
                xv1.c(str14);
                String strH7 = c11VarB0.h("alt");
                xv1.e(strH7, "attr(...)");
                xv1.c(strH6);
                if (!k24.u(strH6, "http", false)) {
                    strH6 = t00.p(INSTANCE.getBaseUrl(), strH6);
                }
                movie = new Movie(str14, strH7, null, null, null, null, null, null, strH6, null, null, null, null, null, null, null, false, 130812, null);
            }
            if (movie != null) {
                arrayListU.add(movie);
            }
            size5 = i11;
            f11VarA3 = f11Var3;
            i9 = i10;
        }
        if (!k24.u(strH3, "http", false)) {
            strH3 = t00.p(soloLatinoProvider2.getBaseUrl(), strH3);
        }
        String str15 = strH3;
        xv1.c(str4);
        return new Movie(str3, str4, strD0, str2, num, strConcat, null, dG, str15, strI0, null, null, arrayList3, null, arrayList4, arrayListU, false, 76864, null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getMovies(int i, qj0<? super List<Movie>> qj0Var) {
        C04241 c04241;
        String str;
        SoloLatinoProvider soloLatinoProvider;
        if (qj0Var instanceof C04241) {
            c04241 = (C04241) qj0Var;
            int i2 = c04241.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c04241.label = i2 - Integer.MIN_VALUE;
            } else {
                c04241 = new C04241(qj0Var);
            }
        } else {
            c04241 = new C04241(qj0Var);
        }
        Object page = c04241.result;
        tk0 tk0Var = tk0.R;
        int i3 = c04241.label;
        try {
            if (i3 == 0) {
                o56.d(page);
                if (i > 1) {
                    str = getBaseUrl() + "/peliculas/page/" + i;
                } else {
                    str = getBaseUrl() + "/peliculas";
                }
                SoloLatinoService soloLatinoService = service;
                c04241.L$0 = this;
                c04241.label = 1;
                page = soloLatinoService.getPage(str, c04241);
                if (page == tk0Var) {
                    return tk0Var;
                }
                soloLatinoProvider = this;
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                soloLatinoProvider = (SoloLatinoProvider) c04241.L$0;
                o56.d(page);
            }
            return soloLatinoProvider.parseMovies((bx0) page);
        } catch (Exception unused) {
            return j21.R;
        }
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public String getName() {
        return name;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getPeople(String str, int i, qj0<? super People> qj0Var) {
        C04251 c04251;
        String str2;
        SoloLatinoProvider soloLatinoProvider;
        if (qj0Var instanceof C04251) {
            c04251 = (C04251) qj0Var;
            int i2 = c04251.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c04251.label = i2 - Integer.MIN_VALUE;
            } else {
                c04251 = new C04251(qj0Var);
            }
        } else {
            c04251 = new C04251(qj0Var);
        }
        Object obj = c04251.result;
        tk0 tk0Var = tk0.R;
        int i3 = c04251.label;
        if (i3 == 0) {
            o56.d(obj);
            if (i > 1) {
                return new People(str, "", null, null, null, null, null, null, 252, null);
            }
            SoloLatinoService soloLatinoService = service;
            c04251.L$0 = this;
            c04251.L$1 = str;
            c04251.label = 1;
            Object page = soloLatinoService.getPage(str, c04251);
            if (page == tk0Var) {
                return tk0Var;
            }
            str2 = str;
            obj = page;
            soloLatinoProvider = this;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            String str3 = (String) c04251.L$1;
            soloLatinoProvider = (SoloLatinoProvider) c04251.L$0;
            o56.d(obj);
            str2 = str3;
        }
        bx0 bx0Var = (bx0) obj;
        c11 c11VarB0 = bx0Var.b0(".data h1");
        String strP = null;
        String strD0 = c11VarB0 != null ? c11VarB0.d0() : null;
        if (strD0 == null) {
            strD0 = "";
        }
        String str4 = strD0;
        c11 c11VarB1 = bx0Var.b0(".poster img");
        String strH = c11VarB1 != null ? c11VarB1.h("src") : null;
        List<Show> mixed = soloLatinoProvider.parseMixed(bx0Var);
        if (strH != null) {
            strP = k24.u(strH, "http", false) ? strH : t00.p(INSTANCE.getBaseUrl(), strH);
        }
        return new People(str2, str4, strP, null, null, null, null, mixed, 120, null);
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00ae A[Catch: Exception -> 0x0163, TryCatch #0 {Exception -> 0x0163, blocks: (B:21:0x006d, B:32:0x00a8, B:34:0x00ae, B:36:0x00d5, B:39:0x00ee, B:41:0x00f7, B:44:0x0108, B:45:0x010e, B:47:0x0117, B:49:0x0120, B:52:0x0139, B:53:0x0147, B:55:0x014d, B:57:0x015e, B:18:0x0055, B:24:0x007c, B:31:0x0094, B:27:0x0083), top: B:62:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:44:0x0108 A[Catch: Exception -> 0x0163, TryCatch #0 {Exception -> 0x0163, blocks: (B:21:0x006d, B:32:0x00a8, B:34:0x00ae, B:36:0x00d5, B:39:0x00ee, B:41:0x00f7, B:44:0x0108, B:45:0x010e, B:47:0x0117, B:49:0x0120, B:52:0x0139, B:53:0x0147, B:55:0x014d, B:57:0x015e, B:18:0x0055, B:24:0x007c, B:31:0x0094, B:27:0x0083), top: B:62:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:55:0x014d A[Catch: Exception -> 0x0163, TryCatch #0 {Exception -> 0x0163, blocks: (B:21:0x006d, B:32:0x00a8, B:34:0x00ae, B:36:0x00d5, B:39:0x00ee, B:41:0x00f7, B:44:0x0108, B:45:0x010e, B:47:0x0117, B:49:0x0120, B:52:0x0139, B:53:0x0147, B:55:0x014d, B:57:0x015e, B:18:0x0055, B:24:0x007c, B:31:0x0094, B:27:0x0083), top: B:62:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:66:0x00ee A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:67:0x00ed A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:68:0x00d5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:69:0x010e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:70:0x0107 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:0x00f7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:72:0x0117 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:73:0x0120 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:74:0x0138 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:76:0x00a8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:77:0x00a8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:78:0x00a8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code duplicated, block: B:80:0x00a8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:83:0x015e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:85:0x0147 A[SYNTHETIC] */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getServers(String str, Video.Type type, qj0<? super List<Video.Server>> qj0Var) {
        C04261 c04261;
        SoloLatinoProvider soloLatinoProvider;
        String str2;
        Iterator it;
        List list;
        HashSet hashSet;
        ArrayList arrayList;
        String strH;
        String strH2;
        String strH3;
        String strH4;
        zq0 zq0Var;
        C04272 c04272;
        Object objProcessIframe;
        zq0 zq0Var2;
        AnonymousClass3 anonymousClass3;
        List list2;
        String str3;
        SoloLatinoProvider soloLatinoProvider2;
        if (qj0Var instanceof C04261) {
            c04261 = (C04261) qj0Var;
            int i = c04261.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c04261.label = i - Integer.MIN_VALUE;
            } else {
                c04261 = new C04261(qj0Var);
            }
        } else {
            c04261 = new C04261(qj0Var);
        }
        Object page = c04261.result;
        tk0 tk0Var = tk0.R;
        int i2 = c04261.label;
        try {
            if (i2 == 0) {
                o56.d(page);
                SoloLatinoService soloLatinoService = service;
                c04261.L$0 = this;
                c04261.L$1 = str;
                c04261.label = 1;
                page = soloLatinoService.getPage(str, c04261);
                if (page != tk0Var) {
                    soloLatinoProvider = this;
                }
                return tk0Var;
            }
            if (i2 != 1) {
                if (i2 == 2) {
                    it = (Iterator) c04261.L$3;
                    list2 = (List) c04261.L$2;
                    str3 = (String) c04261.L$1;
                    soloLatinoProvider2 = (SoloLatinoProvider) c04261.L$0;
                } else if (i2 == 3) {
                    it = (Iterator) c04261.L$3;
                    List list3 = (List) c04261.L$2;
                    String str4 = (String) c04261.L$1;
                    SoloLatinoProvider soloLatinoProvider3 = (SoloLatinoProvider) c04261.L$0;
                    o56.d(page);
                    list = list3;
                    str2 = str4;
                    soloLatinoProvider = soloLatinoProvider3;
                    list.addAll((List) page);
                } else {
                    if (i2 != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    it = (Iterator) c04261.L$3;
                    list2 = (List) c04261.L$2;
                    str3 = (String) c04261.L$1;
                    soloLatinoProvider2 = (SoloLatinoProvider) c04261.L$0;
                }
                o56.d(page);
                list = list2;
                str2 = str3;
                soloLatinoProvider = soloLatinoProvider2;
            } else {
                str = (String) c04261.L$1;
                soloLatinoProvider = (SoloLatinoProvider) c04261.L$0;
                o56.d(page);
            }
            while (it.hasNext()) {
                c11 c11Var = (c11) it.next();
                strH = c11Var.h("data-server-url");
                strH2 = c11Var.h("data-player-id");
                strH3 = c11Var.h("data-player-model");
                strH4 = c11Var.h("data-player-token");
                xv1.c(strH4);
                if (strH4.length() > 0) {
                    zq0Var = jw0.b;
                    c04272 = new C04272(strH4, str2, list, null);
                    c04261.L$0 = soloLatinoProvider;
                    c04261.L$1 = str2;
                    c04261.L$2 = list;
                    c04261.L$3 = it;
                    c04261.label = 2;
                    if (l46.g(zq0Var, c04272, c04261) == tk0Var) {
                        return tk0Var;
                    }
                } else {
                    xv1.c(strH);
                    if (strH.length() > 0) {
                        c04261.L$0 = soloLatinoProvider;
                        c04261.L$1 = str2;
                        c04261.L$2 = list;
                        c04261.L$3 = it;
                        c04261.label = 3;
                        objProcessIframe = soloLatinoProvider.processIframe(strH, str2, c04261);
                        if (objProcessIframe == tk0Var) {
                            return tk0Var;
                        }
                        list.addAll((List) objProcessIframe);
                    } else {
                        xv1.c(strH2);
                        if (strH2.length() > 0) {
                            xv1.c(strH3);
                            if (strH3.length() > 0) {
                                zq0Var2 = jw0.b;
                                anonymousClass3 = new AnonymousClass3(strH3, strH2, str2, list, null);
                                c04261.L$0 = soloLatinoProvider;
                                c04261.L$1 = str2;
                                c04261.L$2 = list;
                                c04261.L$3 = it;
                                c04261.label = 4;
                                if (l46.g(zq0Var2, anonymousClass3, c04261) == tk0Var) {
                                    return tk0Var;
                                }
                            } else {
                                continue;
                            }
                        } else {
                            continue;
                        }
                    }
                }
            }
            hashSet = new HashSet();
            arrayList = new ArrayList();
            for (Object obj : list) {
                if (hashSet.add(((Video.Server) obj).getId())) {
                    arrayList.add(obj);
                }
            }
            return arrayList;
            ArrayList arrayList2 = new ArrayList();
            str2 = str;
            it = ((bx0) page).a0("button.server-btn").iterator();
            list = arrayList2;
            while (it.hasNext()) {
                c11 c11Var2 = (c11) it.next();
                strH = c11Var2.h("data-server-url");
                strH2 = c11Var2.h("data-player-id");
                strH3 = c11Var2.h("data-player-model");
                strH4 = c11Var2.h("data-player-token");
                xv1.c(strH4);
                if (strH4.length() > 0) {
                    zq0Var = jw0.b;
                    c04272 = new C04272(strH4, str2, list, null);
                    c04261.L$0 = soloLatinoProvider;
                    c04261.L$1 = str2;
                    c04261.L$2 = list;
                    c04261.L$3 = it;
                    c04261.label = 2;
                    if (l46.g(zq0Var, c04272, c04261) == tk0Var) {
                        return tk0Var;
                    }
                } else {
                    xv1.c(strH);
                    if (strH.length() > 0) {
                        c04261.L$0 = soloLatinoProvider;
                        c04261.L$1 = str2;
                        c04261.L$2 = list;
                        c04261.L$3 = it;
                        c04261.label = 3;
                        objProcessIframe = soloLatinoProvider.processIframe(strH, str2, c04261);
                        if (objProcessIframe == tk0Var) {
                            return tk0Var;
                        }
                        list.addAll((List) objProcessIframe);
                    } else {
                        xv1.c(strH2);
                        if (strH2.length() > 0) {
                            xv1.c(strH3);
                            if (strH3.length() > 0) {
                                zq0Var2 = jw0.b;
                                anonymousClass3 = new AnonymousClass3(strH3, strH2, str2, list, null);
                                c04261.L$0 = soloLatinoProvider;
                                c04261.L$1 = str2;
                                c04261.L$2 = list;
                                c04261.L$3 = it;
                                c04261.label = 4;
                                if (l46.g(zq0Var2, anonymousClass3, c04261) == tk0Var) {
                                    return tk0Var;
                                }
                            } else {
                                continue;
                            }
                        } else {
                            continue;
                        }
                    }
                }
            }
            hashSet = new HashSet();
            arrayList = new ArrayList();
            while (r14.hasNext()) {
                if (hashSet.add(((Video.Server) obj).getId())) {
                    arrayList.add(obj);
                }
            }
            return arrayList;
        } catch (Exception unused) {
            return j21.R;
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0252  */
    /* JADX WARN: Code duplicated, block: B:102:0x0255  */
    /* JADX WARN: Code duplicated, block: B:103:0x0258  */
    /* JADX WARN: Code duplicated, block: B:106:0x0262  */
    /* JADX WARN: Code duplicated, block: B:107:0x0267  */
    /* JADX WARN: Code duplicated, block: B:109:0x026a  */
    /* JADX WARN: Code duplicated, block: B:110:0x026d  */
    /* JADX WARN: Code duplicated, block: B:113:0x0275  */
    /* JADX WARN: Code duplicated, block: B:114:0x027c  */
    /* JADX WARN: Code duplicated, block: B:119:0x02ae  */
    /* JADX WARN: Code duplicated, block: B:121:0x02c2  */
    /* JADX WARN: Code duplicated, block: B:128:0x02e1  */
    /* JADX WARN: Code duplicated, block: B:131:0x02f2  */
    /* JADX WARN: Code duplicated, block: B:135:0x0313  */
    /* JADX WARN: Code duplicated, block: B:138:0x034a  */
    /* JADX WARN: Code duplicated, block: B:143:0x0360  */
    /* JADX WARN: Code duplicated, block: B:155:0x029b A[EDGE_INSN: B:155:0x029b->B:116:0x029b BREAK  A[LOOP:3: B:95:0x022d->B:115:0x027e], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:160:0x034d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code duplicated, block: B:83:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:84:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:90:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:93:0x01ea A[LOOP:2: B:92:0x01e8->B:93:0x01ea, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:97:0x0239  */
    /* JADX WARN: Code duplicated, block: B:99:0x024d  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getTvShow(String str, qj0<? super TvShow> qj0Var) {
        C04281 c04281;
        SoloLatinoProvider soloLatinoProvider;
        String strL;
        String strD0;
        String strI0;
        SoloLatinoProvider soloLatinoProvider2;
        b92 b92VarD;
        String strC;
        c11 c11VarB0;
        String strConcat;
        f11 f11VarA0;
        ArrayList arrayList;
        int size;
        int i;
        f11 f11VarA1;
        ArrayList arrayList2;
        int size2;
        int i2;
        String str2;
        String str3;
        String str4;
        f11 f11VarA2;
        ArrayList arrayListU;
        int size3;
        int i3;
        c11 c11VarB1;
        c11 c11VarB2;
        String strH;
        String strH2;
        TvShow tvShow;
        c11 c11VarB3;
        String strH3;
        String str5;
        c11 c11VarB4;
        String strD1;
        String str6;
        c11 c11VarB5;
        String strH4;
        String strH5;
        String strD2;
        String strH6;
        String str7 = str;
        if (qj0Var instanceof C04281) {
            c04281 = (C04281) qj0Var;
            int i4 = c04281.label;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c04281.label = i4 - Integer.MIN_VALUE;
            } else {
                c04281 = new C04281(qj0Var);
            }
        } else {
            c04281 = new C04281(qj0Var);
        }
        Object page = c04281.result;
        tk0 tk0Var = tk0.R;
        int i5 = c04281.label;
        if (i5 == 0) {
            o56.d(page);
            SoloLatinoService soloLatinoService = service;
            c04281.L$0 = this;
            c04281.L$1 = str7;
            c04281.label = 1;
            page = soloLatinoService.getPage(str7, c04281);
            if (page == tk0Var) {
                return tk0Var;
            }
            soloLatinoProvider = this;
        } else {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str7 = (String) c04281.L$1;
            soloLatinoProvider = (SoloLatinoProvider) c04281.L$0;
            o56.d(page);
        }
        String str8 = str7;
        bx0 bx0Var = (bx0) page;
        c11 c11VarB6 = bx0Var.b0("h1");
        if (c11VarB6 == null || (strL = c11VarB6.d0()) == null) {
            strL = bx0Var.a0("nav[aria-label=breadcrumb] span:last-child").l();
        }
        String str9 = strL;
        c11 c11VarB7 = bx0Var.b0("div.-mt-28 img, div.flex-shrink-0.mx-auto img, img.card__poster");
        String strH7 = c11VarB7 != null ? c11VarB7.h("src") : null;
        String str10 = "";
        if (strH7 == null) {
            strH7 = "";
        }
        c11 c11VarB8 = bx0Var.b0(".description");
        if (c11VarB8 == null || (strD0 = c11VarB8.d0()) == null) {
            c11 c11VarB9 = bx0Var.b0(".storyline");
            strD0 = c11VarB9 != null ? c11VarB9.d0() : null;
            if (strD0 == null) {
                c11 c11VarB10 = bx0Var.b0("p.leading-relaxed");
                strD0 = c11VarB10 != null ? c11VarB10.d0() : null;
                if (strD0 == null) {
                    c11 c11VarB11 = bx0Var.b0("p.text-sm");
                    strD0 = c11VarB11 != null ? c11VarB11.d0() : null;
                    if (strD0 == null) {
                        strD0 = "";
                    }
                }
            }
        }
        f11 f11VarA3 = bx0Var.a0("div[data-season-panel]");
        xv1.e(f11VarA3, "select(...)");
        ArrayList arrayList3 = new ArrayList(kc0.B(f11VarA3, 10));
        int size4 = f11VarA3.size();
        int i6 = 0;
        while (i6 < size4) {
            Object obj = f11VarA3.get(i6);
            i6++;
            String strH8 = ((c11) obj).h("data-season-panel");
            xv1.e(strH8, "attr(...)");
            Integer numK = j24.k(strH8);
            int iIntValue = numK != null ? numK.intValue() : 0;
            arrayList3.add(new Season(cd2.m(iIntValue, str8, "@"), iIntValue, cd2.l(iIntValue, "Temporada "), null, null, null, 56, null));
        }
        ArrayList arrayList4 = new ArrayList();
        int size5 = arrayList3.size();
        int i7 = 0;
        while (i7 < size5) {
            Object obj2 = arrayList3.get(i7);
            i7++;
            if (((Season) obj2).getNumber() != 0) {
                arrayList4.add(obj2);
            }
        }
        c11 c11VarB12 = bx0Var.b0(".hero__bg, .detail-hero__bg");
        if (c11VarB12 == null || (strH6 = c11VarB12.h("style")) == null) {
            strI0 = null;
        } else {
            String strF0 = c24.f0(strH6, "url('", strH6);
            strI0 = c24.i0(strF0, "')", strF0);
        }
        c11 c11VarB13 = bx0Var.b0(".rating-badge--tmdb");
        if (c11VarB13 != null && (strD2 = c11VarB13.d0()) != null) {
            soloLatinoProvider2 = soloLatinoProvider;
            b92 b92VarA = b56.a(t00.x("(\\d+\\.?\\d*)", "compile(...)", strD2, "matcher(...)"), 0, strD2);
            Double dG = b92VarA != null ? i24.g(b92VarA.c()) : null;
            Pattern patternCompile = Pattern.compile("\\d{4}");
            xv1.e(patternCompile, "compile(...)");
            String strD3 = bx0Var.d0();
            xv1.e(strD3, "text(...)");
            Double d = dG;
            b92VarD = t00.d(patternCompile, strD3, "matcher(...)", 0, strD3);
            if (b92VarD != null) {
                strC = b92VarD.c();
            } else {
                strC = null;
            }
            c11VarB0 = bx0Var.b0("button[data-trailer]");
            if (c11VarB0 != null || (strH5 = c11VarB0.h("data-trailer")) == null) {
                strConcat = null;
            } else {
                strConcat = "https://www.youtube.com/watch?v=".concat(strH5);
            }
            f11VarA0 = bx0Var.a0("div.flex-1.min-w-0 a[href*=/genero/]");
            xv1.e(f11VarA0, "select(...)");
            String str11 = strC;
            String str12 = strConcat;
            arrayList = new ArrayList(kc0.B(f11VarA0, 10));
            size = f11VarA0.size();
            i = 0;
            while (i < size) {
                Object obj3 = f11VarA0.get(i);
                i++;
                int i8 = size;
                String strD4 = ((c11) obj3).d0();
                xv1.e(strD4, "text(...)");
                arrayList.add(new Genre("", strD4, null, 4, null));
                size = i8;
            }
            f11VarA1 = bx0Var.a0("div.cast-card, div.sbox.srepart div.person");
            xv1.e(f11VarA1, "select(...)");
            arrayList2 = new ArrayList(kc0.B(f11VarA1, 10));
            size2 = f11VarA1.size();
            i2 = 0;
            while (true) {
                str2 = "img";
                str3 = str9;
                str4 = str10;
                if (i2 < size2) {
                    break;
                }
                Object obj4 = f11VarA1.get(i2);
                i2++;
                f11 f11Var = f11VarA1;
                c11 c11Var = (c11) obj4;
                c11VarB3 = c11Var.b0("a");
                if (c11VarB3 != null) {
                    strH3 = c11VarB3.h("href");
                } else {
                    strH3 = null;
                }
                if (strH3 == null) {
                    str5 = str4;
                } else {
                    str5 = strH3;
                }
                c11VarB4 = c11Var.b0("p.font-semibold, .name a");
                if (c11VarB4 != null) {
                    strD1 = c11VarB4.d0();
                } else {
                    strD1 = null;
                }
                if (strD1 == null) {
                    str6 = str4;
                } else {
                    str6 = strD1;
                }
                c11VarB5 = c11Var.b0("img");
                if (c11VarB5 != null) {
                    strH4 = c11VarB5.h("src");
                } else {
                    strH4 = null;
                }
                arrayList2.add(new People(str5, str6, strH4, null, null, null, null, null, 248, null));
                str9 = str3;
                str10 = str4;
                f11VarA1 = f11Var;
            }
            f11VarA2 = bx0Var.a0("div.card, article.card");
            arrayListU = t00.u(f11VarA2, "select(...)");
            size3 = f11VarA2.size();
            i3 = 0;
            while (i3 < size3) {
                Object obj5 = f11VarA2.get(i3);
                i3++;
                f11 f11Var2 = f11VarA2;
                c11 c11Var2 = (c11) obj5;
                ArrayList arrayList5 = arrayList2;
                c11VarB1 = c11Var2.b0("a");
                if (c11VarB1 == null && (c11VarB2 = c11Var2.b0(str2)) != null) {
                    strH = c11VarB1.h("href");
                    xv1.c(strH);
                    if (!k24.u(strH, "http", false)) {
                        strH = t00.p(INSTANCE.getBaseUrl(), strH);
                    }
                    String str13 = strH;
                    strH2 = c11VarB2.h("src");
                    if (strH2 == null) {
                        strH2 = c11VarB2.h("data-srcset");
                    }
                    xv1.c(str13);
                    String strH9 = c11VarB2.h("alt");
                    xv1.e(strH9, "attr(...)");
                    xv1.c(strH2);
                    if (!k24.u(strH2, "http", false)) {
                        strH2 = t00.p(INSTANCE.getBaseUrl(), strH2);
                    }
                    tvShow = new TvShow(str13, strH9, null, null, null, null, null, null, strH2, null, null, null, null, null, null, null, null, false, 261884, null);
                } else {
                    tvShow = null;
                }
                if (tvShow != null) {
                    arrayListU.add(tvShow);
                }
                arrayList2 = arrayList5;
                f11VarA2 = f11Var2;
                str2 = str2;
            }
            ArrayList arrayList6 = arrayList2;
            if (!k24.u(strH7, "http", false)) {
                strH7 = t00.p(soloLatinoProvider2.getBaseUrl(), strH7);
            }
            String str14 = strH7;
            List listO0 = ic0.o0(new Comparator() { // from class: com.streamflixreborn.streamflix.providers.SoloLatinoProvider$getTvShow$$inlined$sortedBy$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    return d76.b(Integer.valueOf(((Season) t).getNumber()), Integer.valueOf(((Season) t2).getNumber()));
                }
            }, arrayList4);
            xv1.c(str3);
            return new TvShow(str8, str3, strD0, str11, null, str12, null, d, str14, strI0, null, null, listO0, arrayList, null, arrayList6, arrayListU, false, 150592, null);
        }
        soloLatinoProvider2 = soloLatinoProvider;
        Pattern patternCompile2 = Pattern.compile("\\d{4}");
        xv1.e(patternCompile2, "compile(...)");
        String strD5 = bx0Var.d0();
        xv1.e(strD5, "text(...)");
        Double d2 = dG;
        b92VarD = t00.d(patternCompile2, strD5, "matcher(...)", 0, strD5);
        if (b92VarD != null) {
            strC = b92VarD.c();
        } else {
            strC = null;
        }
        c11VarB0 = bx0Var.b0("button[data-trailer]");
        if (c11VarB0 != null) {
            strConcat = null;
        } else {
            strConcat = null;
        }
        f11VarA0 = bx0Var.a0("div.flex-1.min-w-0 a[href*=/genero/]");
        xv1.e(f11VarA0, "select(...)");
        String str15 = strC;
        String str16 = strConcat;
        arrayList = new ArrayList(kc0.B(f11VarA0, 10));
        size = f11VarA0.size();
        i = 0;
        while (i < size) {
            Object obj6 = f11VarA0.get(i);
            i++;
            int i9 = size;
            String strD6 = ((c11) obj6).d0();
            xv1.e(strD6, "text(...)");
            arrayList.add(new Genre("", strD6, null, 4, null));
            size = i9;
        }
        f11VarA1 = bx0Var.a0("div.cast-card, div.sbox.srepart div.person");
        xv1.e(f11VarA1, "select(...)");
        arrayList2 = new ArrayList(kc0.B(f11VarA1, 10));
        size2 = f11VarA1.size();
        i2 = 0;
        while (true) {
            str2 = "img";
            str3 = str9;
            str4 = str10;
            if (i2 < size2) {
                break;
                break;
            }
            Object obj7 = f11VarA1.get(i2);
            i2++;
            f11 f11Var3 = f11VarA1;
            c11 c11Var3 = (c11) obj7;
            c11VarB3 = c11Var3.b0("a");
            if (c11VarB3 != null) {
                strH3 = c11VarB3.h("href");
            } else {
                strH3 = null;
            }
            if (strH3 == null) {
                str5 = str4;
            } else {
                str5 = strH3;
            }
            c11VarB4 = c11Var3.b0("p.font-semibold, .name a");
            if (c11VarB4 != null) {
                strD1 = c11VarB4.d0();
            } else {
                strD1 = null;
            }
            if (strD1 == null) {
                str6 = str4;
            } else {
                str6 = strD1;
            }
            c11VarB5 = c11Var3.b0("img");
            if (c11VarB5 != null) {
                strH4 = c11VarB5.h("src");
            } else {
                strH4 = null;
            }
            arrayList2.add(new People(str5, str6, strH4, null, null, null, null, null, 248, null));
            str9 = str3;
            str10 = str4;
            f11VarA1 = f11Var3;
        }
        f11VarA2 = bx0Var.a0("div.card, article.card");
        arrayListU = t00.u(f11VarA2, "select(...)");
        size3 = f11VarA2.size();
        i3 = 0;
        while (i3 < size3) {
            Object obj8 = f11VarA2.get(i3);
            i3++;
            f11 f11Var4 = f11VarA2;
            c11 c11Var4 = (c11) obj8;
            ArrayList arrayList7 = arrayList2;
            c11VarB1 = c11Var4.b0("a");
            if (c11VarB1 == null) {
                tvShow = null;
            } else {
                strH = c11VarB1.h("href");
                xv1.c(strH);
                if (!k24.u(strH, "http", false)) {
                    strH = t00.p(INSTANCE.getBaseUrl(), strH);
                }
                String str17 = strH;
                strH2 = c11VarB2.h("src");
                if (strH2 == null) {
                    strH2 = c11VarB2.h("data-srcset");
                }
                xv1.c(str17);
                String strH10 = c11VarB2.h("alt");
                xv1.e(strH10, "attr(...)");
                xv1.c(strH2);
                if (!k24.u(strH2, "http", false)) {
                    strH2 = t00.p(INSTANCE.getBaseUrl(), strH2);
                }
                tvShow = new TvShow(str17, strH10, null, null, null, null, null, null, strH2, null, null, null, null, null, null, null, null, false, 261884, null);
            }
            if (tvShow != null) {
                arrayListU.add(tvShow);
            }
            arrayList2 = arrayList7;
            f11VarA2 = f11Var4;
            str2 = str2;
        }
        ArrayList arrayList8 = arrayList2;
        if (!k24.u(strH7, "http", false)) {
            strH7 = t00.p(soloLatinoProvider2.getBaseUrl(), strH7);
        }
        String str18 = strH7;
        List listO1 = ic0.o0(new Comparator() { // from class: com.streamflixreborn.streamflix.providers.SoloLatinoProvider$getTvShow$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return d76.b(Integer.valueOf(((Season) t).getNumber()), Integer.valueOf(((Season) t2).getNumber()));
            }
        }, arrayList4);
        xv1.c(str3);
        return new TvShow(str8, str3, strD0, str15, null, str16, null, d2, str18, strI0, null, null, listO1, arrayList, null, arrayList8, arrayListU, false, 150592, null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getTvShows(int i, qj0<? super List<TvShow>> qj0Var) {
        C04291 c04291;
        String str;
        SoloLatinoProvider soloLatinoProvider;
        if (qj0Var instanceof C04291) {
            c04291 = (C04291) qj0Var;
            int i2 = c04291.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c04291.label = i2 - Integer.MIN_VALUE;
            } else {
                c04291 = new C04291(qj0Var);
            }
        } else {
            c04291 = new C04291(qj0Var);
        }
        Object page = c04291.result;
        tk0 tk0Var = tk0.R;
        int i3 = c04291.label;
        try {
            if (i3 == 0) {
                o56.d(page);
                if (i > 1) {
                    str = getBaseUrl() + "/series/page/" + i;
                } else {
                    str = getBaseUrl() + "/series";
                }
                SoloLatinoService soloLatinoService = service;
                c04291.L$0 = this;
                c04291.label = 1;
                page = soloLatinoService.getPage(str, c04291);
                if (page == tk0Var) {
                    return tk0Var;
                }
                soloLatinoProvider = this;
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                soloLatinoProvider = (SoloLatinoProvider) c04291.L$0;
                o56.d(page);
            }
            return soloLatinoProvider.parseTvShows((bx0) page);
        } catch (Exception unused) {
            return j21.R;
        }
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getVideo(Video.Server server, qj0<? super Video> qj0Var) {
        return Extractor.Companion.extract(server.getId(), server, qj0Var);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object search(String str, int i, qj0<? super List<? extends AppAdapter.Item>> qj0Var) {
        C04311 c04311;
        String str2;
        SoloLatinoProvider soloLatinoProvider;
        if (qj0Var instanceof C04311) {
            c04311 = (C04311) qj0Var;
            int i2 = c04311.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c04311.label = i2 - Integer.MIN_VALUE;
            } else {
                c04311 = new C04311(qj0Var);
            }
        } else {
            c04311 = new C04311(qj0Var);
        }
        Object page = c04311.result;
        tk0 tk0Var = tk0.R;
        int i3 = c04311.label;
        try {
            if (i3 == 0) {
                o56.d(page);
                if (c24.J(str)) {
                    return jc0.v(new Genre("accion", "Acción", null, 4, null), new Genre("action-adventure", "Action & Adventure", null, 4, null), new Genre("animacion", "Animación", null, 4, null), new Genre("aventura", "Aventura", null, 4, null), new Genre("belica", "Bélica", null, 4, null), new Genre("ciencia-ficcion", "Ciencia Ficción", null, 4, null), new Genre("comedia", "Comedia", null, 4, null), new Genre("crimen", "Crimen", null, 4, null), new Genre("disney", "Disney", null, 4, null), new Genre("documental", "Documental", null, 4, null), new Genre("drama", "Drama", null, 4, null), new Genre("familia", "Familia", null, 4, null), new Genre("fantasia", "Fantasía", null, 4, null), new Genre("hbo", "HBO", null, 4, null), new Genre("historia", "Historia", null, 4, null), new Genre("kids", "Kids", null, 4, null), new Genre("misterio", "Misterio", null, 4, null), new Genre("musica", "Música", null, 4, null), new Genre("romance", "Romance", null, 4, null), new Genre("sci-fi-fantasy", "Sci-Fi & Fantasy", null, 4, null), new Genre("soap", "Soap", null, 4, null), new Genre("suspense", "Suspense", null, 4, null), new Genre("talk", "Talk", null, 4, null), new Genre("terror", "Terror", null, 4, null), new Genre("war-politics", "War & Politics", null, 4, null), new Genre("western", "Western", null, 4, null));
                }
                if (i > 1) {
                    str2 = getBaseUrl() + "/buscar?q=" + str + "&page=" + i;
                } else {
                    str2 = getBaseUrl() + "/buscar?q=" + str;
                }
                SoloLatinoService soloLatinoService = service;
                c04311.L$0 = this;
                c04311.label = 1;
                page = soloLatinoService.getPage(str2, c04311);
                if (page == tk0Var) {
                    return tk0Var;
                }
                soloLatinoProvider = this;
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                soloLatinoProvider = (SoloLatinoProvider) c04311.L$0;
                o56.d(page);
            }
            return soloLatinoProvider.parseMixed((bx0) page);
        } catch (Exception unused) {
            return j21.R;
        }
    }
}
