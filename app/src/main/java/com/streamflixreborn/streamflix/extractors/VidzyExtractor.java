package com.streamflixreborn.streamflix.extractors;

import com.streamflixreborn.streamflix.models.Video;
import com.streamflixreborn.streamflix.providers.Provider;
import com.streamflixreborn.streamflix.utils.DnsResolver;
import com.streamflixreborn.streamflix.utils.JsUnpacker;
import com.streamflixreborn.streamflix.utils.UserPreferences;
import com.tanasi.retrofit_jsoup.converter.JsoupConverterFactory;
import defpackage.ae3;
import defpackage.as3;
import defpackage.b56;
import defpackage.b92;
import defpackage.bx0;
import defpackage.c24;
import defpackage.ck3;
import defpackage.df1;
import defpackage.j21;
import defpackage.k24;
import defpackage.kg3;
import defpackage.mg1;
import defpackage.o56;
import defpackage.pv1;
import defpackage.qj0;
import defpackage.qv1;
import defpackage.qv4;
import defpackage.r74;
import defpackage.rn0;
import defpackage.sj0;
import defpackage.t00;
import defpackage.tk0;
import defpackage.tt2;
import defpackage.u02;
import defpackage.ul3;
import defpackage.ut2;
import defpackage.xv1;
import defpackage.y82;
import defpackage.z82;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class VidzyExtractor extends Extractor {
    private final String name = "Vidzy";
    private final String mainUrl = "https://vidzy.org";

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public interface Service {
        public static final Companion Companion = Companion.$$INSTANCE;

        /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
        public static final class Companion {
            static final /* synthetic */ Companion $$INSTANCE = new Companion();
            private static final String DEFAULT_USER_AGENT = "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/121.0.0.0 Safari/537.36";
            private static final ut2 client;

            static {
                tt2 tt2VarA = ae3.a();
                tt2VarA.c(DnsResolver.INSTANCE.getDoh());
                tt2VarA.c.add(new qv1() { // from class: com.streamflixreborn.streamflix.extractors.VidzyExtractor$Service$Companion$special$$inlined$-addInterceptor$1
                    @Override // defpackage.qv1
                    public final ul3 intercept(pv1 pv1Var) {
                        String baseUrl;
                        xv1.f(pv1Var, "chain");
                        kg3 kg3Var = (kg3) pv1Var;
                        ck3 ck3VarB = kg3Var.e.b();
                        ck3VarB.d("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/121.0.0.0 Safari/537.36");
                        Provider currentProvider = UserPreferences.INSTANCE.getCurrentProvider();
                        if (currentProvider != null && (baseUrl = currentProvider.getBaseUrl()) != null) {
                            ck3VarB.d("Referer", baseUrl);
                        }
                        return kg3Var.b(ck3VarB.b());
                    }
                });
                client = new ut2(tt2VarA);
            }

            private Companion() {
            }

            public final Service build(String str) {
                r74 r74VarG = t00.g(str, "baseUrl", str);
                r74VarG.D(client);
                return (Service) t00.j(JsoupConverterFactory.Companion, r74VarG, Service.class, "create(...)");
            }

            public final ut2 getClient() {
                return client;
            }
        }

        @mg1
        Object get(@qv4 String str, qj0<? super bx0> qj0Var);
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.extractors.VidzyExtractor$extract$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.extractors.VidzyExtractor", f = "VidzyExtractor.kt", l = {47}, m = "extract")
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
            return VidzyExtractor.this.extract(null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.extractors.VidzyExtractor$extractSubtitles$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class C00141 extends u02 implements df1 {
        public static final C00141 INSTANCE = new C00141();

        public C00141() {
            super(1);
        }

        @Override // defpackage.df1
        public final Video.Subtitle invoke(y82 y82Var) {
            String str;
            xv1.f(y82Var, "match");
            String str2 = (String) ((z82) ((b92) y82Var).a()).get(1);
            Matcher matcherY = t00.y("label:'([^']+)'", "compile(...)", str2, "input", str2);
            xv1.e(matcherY, "matcher(...)");
            b92 b92VarA = b56.a(matcherY, 0, str2);
            String str3 = b92VarA != null ? (String) ((z82) b92VarA.a()).get(1) : null;
            b92 b92VarA2 = b56.a(t00.x("src:'([^']+)'", "compile(...)", str2, "matcher(...)"), 0, str2);
            String str4 = b92VarA2 != null ? (String) ((z82) b92VarA2.a()).get(1) : null;
            b92 b92VarA3 = b56.a(t00.x("default:(true|false)", "compile(...)", str2, "matcher(...)"), 0, str2);
            boolean z = (b92VarA3 == null || (str = (String) ((z82) b92VarA3.a()).get(1)) == null) ? false : Boolean.parseBoolean(str);
            if (str3 == null || str4 == null || !k24.u(str4, "http", false)) {
                return null;
            }
            return new Video.Subtitle(str3, str4, UserPreferences.INSTANCE.getServerAutoSubtitlesDisabled() ? false : z, z);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.streamflixreborn.streamflix.extractors.Extractor
    public Object extract(String str, qj0<? super Video> qj0Var) throws Exception {
        AnonymousClass1 anonymousClass1;
        VidzyExtractor vidzyExtractor;
        String str2;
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
            Service serviceBuild = Service.Companion.build(getMainUrl());
            anonymousClass1.L$0 = this;
            anonymousClass1.label = 1;
            obj = serviceBuild.get(str, anonymousClass1);
            if (obj == tk0Var) {
                return tk0Var;
            }
            vidzyExtractor = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            vidzyExtractor = (VidzyExtractor) anonymousClass1.L$0;
            o56.d(obj);
        }
        String strV = ((bx0) obj).V();
        Pattern patternCompile = Pattern.compile("(\\}\\s*\\('.*?'\\.split\\('\\|'\\))");
        xv1.e(patternCompile, "compile(...)");
        xv1.c(strV);
        String strF0 = c24.f0(strV, "function(p,a,c,k,e,d){", "");
        b92 b92VarD = t00.d(patternCompile, strF0, "matcher(...)", 0, strF0);
        String str3 = b92VarD != null ? (String) ((z82) b92VarD.a()).get(1) : null;
        if (str3 != null) {
            strV = new JsUnpacker(str3).unpack();
            if (strV == null) {
                throw new Exception("Unpacked is null");
            }
        } else {
            Pattern patternCompile2 = Pattern.compile("src\\s*:\\s*[\"'][^\"']+\\.m3u8");
            xv1.e(patternCompile2, "compile(...)");
            if (!patternCompile2.matcher(strV).find()) {
                strV = null;
            }
            if (strV == null) {
                throw new Exception("Packed JS not found");
            }
        }
        b92 b92VarA = b56.a(t00.x("src\\s*:\\s*[\"']([^\"']+\\.m3u8[^\"']*)[\"']", "compile(...)", strV, "matcher(...)"), 0, strV);
        if (b92VarA == null) {
            b92VarA = b56.a(t00.x("src\\s*:\\s*[\"']([^\"']+)[\"']", "compile(...)", strV, "matcher(...)"), 0, strV);
        }
        if (b92VarA == null || (str2 = (String) ((z82) b92VarA.a()).get(1)) == null) {
            throw new Exception("No src found");
        }
        return new Video(str2, vidzyExtractor.extractSubtitles(strV), t00.v("Referer", vidzyExtractor.getMainUrl()), null, false, true, false, 88, null);
    }

    public final List<Video.Subtitle> extractSubtitles(String str) {
        String str2;
        xv1.f(str, "text");
        Pattern patternCompile = Pattern.compile("loadTracks\\s*\\(\\s*\\[(.*?)]\\s*\\)");
        xv1.e(patternCompile, "compile(...)");
        Matcher matcher = patternCompile.matcher(str);
        xv1.e(matcher, "matcher(...)");
        b92 b92VarA = b56.a(matcher, 0, str);
        return (b92VarA == null || (str2 = (String) ((z82) b92VarA.a()).get(1)) == null) ? j21.R : as3.o(as3.l(t00.c("\\{(.*?)\\}", str2), C00141.INSTANCE));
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
