package com.streamflixreborn.streamflix.extractors;

import com.streamflixreborn.streamflix.models.Video;
import com.streamflixreborn.streamflix.utils.DnsResolver;
import com.tanasi.retrofit_jsoup.converter.JsoupConverterFactory;
import defpackage.ae3;
import defpackage.b56;
import defpackage.b92;
import defpackage.bx0;
import defpackage.c11;
import defpackage.c24;
import defpackage.cd2;
import defpackage.f11;
import defpackage.mg1;
import defpackage.mk1;
import defpackage.o56;
import defpackage.q82;
import defpackage.qj0;
import defpackage.qv4;
import defpackage.qw2;
import defpackage.r74;
import defpackage.rn0;
import defpackage.sj0;
import defpackage.t00;
import defpackage.tk0;
import defpackage.tp0;
import defpackage.tt2;
import defpackage.u95;
import defpackage.ut2;
import defpackage.xv1;
import defpackage.z82;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class GxPlayerExtractor extends Extractor {
    public static final Companion Companion = new Companion(null);
    private static final String DEFAULT_USER_AGENT = "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/120.0.0.0 Safari/537.36";
    private final String name = "GxPlayer";
    private final String mainUrl = "https://watch.gxplayer.xyz";

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class Companion {
        public /* synthetic */ Companion(tp0 tp0Var) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public interface GxPlayerService {
        public static final Companion Companion = Companion.$$INSTANCE;

        /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
        public static final class Companion {
            static final /* synthetic */ Companion $$INSTANCE = new Companion();

            private Companion() {
            }

            public final GxPlayerService build(String str) {
                xv1.f(str, "baseUrl");
                tt2 tt2VarA = ae3.a();
                tt2VarA.c(DnsResolver.INSTANCE.getDoh());
                TimeUnit timeUnit = TimeUnit.SECONDS;
                tt2VarA.e(30L, timeUnit);
                tt2VarA.b(30L, timeUnit);
                ut2 ut2Var = new ut2(tt2VarA);
                r74 r74VarF = t00.f(str);
                r74VarF.p(JsoupConverterFactory.Companion.create());
                r74VarF.S = ut2Var;
                return (GxPlayerService) t00.i(r74VarF, GxPlayerService.class, "create(...)");
            }
        }

        @mg1
        Object get(@qv4 String str, @mk1("User-Agent") String str2, @mk1("Referer") String str3, qj0<? super bx0> qj0Var);
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.extractors.GxPlayerExtractor$extract$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.extractors.GxPlayerExtractor", f = "GxPlayerExtractor.kt", l = {28}, m = "extract")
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
            return GxPlayerExtractor.this.extract(null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    @Override // com.streamflixreborn.streamflix.extractors.Extractor
    public Object extract(String str, qj0<? super Video> qj0Var) throws Exception {
        AnonymousClass1 anonymousClass1;
        GxPlayerExtractor gxPlayerExtractor;
        Object obj;
        String str2;
        String str3;
        String str4;
        String str5;
        String strV;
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
        Object obj2 = anonymousClass1.result;
        tk0 tk0Var = tk0.R;
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            o56.d(obj2);
            GxPlayerService gxPlayerServiceBuild = GxPlayerService.Companion.build(getMainUrl());
            String mainUrl = getMainUrl();
            anonymousClass1.L$0 = this;
            anonymousClass1.label = 1;
            obj2 = gxPlayerServiceBuild.get(str, DEFAULT_USER_AGENT, mainUrl, anonymousClass1);
            if (obj2 == tk0Var) {
                return tk0Var;
            }
            gxPlayerExtractor = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            gxPlayerExtractor = (GxPlayerExtractor) anonymousClass1.L$0;
            o56.d(obj2);
        }
        f11 f11VarA0 = ((bx0) obj2).a0("script");
        xv1.e(f11VarA0, "select(...)");
        int size = f11VarA0.size();
        int i3 = 0;
        do {
            if (i3 >= size) {
                obj = null;
                break;
            }
            obj = f11VarA0.get(i3);
            i3++;
            strV = ((c11) obj).V();
            xv1.e(strV, "html(...)");
        } while (!c24.w(strV, "var video =", false));
        c11 c11Var = (c11) obj;
        String strV2 = c11Var != null ? c11Var.V() : null;
        if (strV2 == null) {
            throw new Exception("Video script not found");
        }
        b92 b92VarA = b56.a(t00.x("\"id\":\"([^\"]+)\"", "compile(...)", strV2, "matcher(...)"), 0, strV2);
        String str6 = "";
        if (b92VarA == null || (str2 = (String) ((z82) b92VarA.a()).get(1)) == null) {
            str2 = "";
        }
        b92 b92VarA2 = b56.a(t00.x("\"uid\":\"([^\"]+)\"", "compile(...)", strV2, "matcher(...)"), 0, strV2);
        if (b92VarA2 == null || (str3 = (String) ((z82) b92VarA2.a()).get(1)) == null) {
            str3 = "";
        }
        b92 b92VarA3 = b56.a(t00.x("\"md5\":\"([^\"]+)\"", "compile(...)", strV2, "matcher(...)"), 0, strV2);
        if (b92VarA3 == null || (str4 = (String) ((z82) b92VarA3.a()).get(1)) == null) {
            str4 = "";
        }
        b92 b92VarA4 = b56.a(t00.x("\"status\":\"([^\"]+)\"", "compile(...)", strV2, "matcher(...)"), 0, strV2);
        if (b92VarA4 != null && (str5 = (String) ((z82) b92VarA4.a()).get(1)) != null) {
            str6 = str5;
        }
        if (str3.length() == 0 || str4.length() == 0 || str2.length() == 0) {
            throw new Exception("Could not extract video parameters");
        }
        return new Video(u95.g(cd2.u(gxPlayerExtractor.getMainUrl(), "/m3u8/", str3, "/", str4), "/master.txt?s=1&id=", str2, "&cache=", str6), null, q82.e(new qw2("User-Agent", DEFAULT_USER_AGENT), new qw2("Referer", gxPlayerExtractor.getMainUrl())), "application/x-mpegURL", false, false, false, 114, null);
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
