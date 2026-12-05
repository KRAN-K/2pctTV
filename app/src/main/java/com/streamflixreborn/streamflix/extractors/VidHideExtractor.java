package com.streamflixreborn.streamflix.extractors;

import com.streamflixreborn.streamflix.models.Video;
import com.streamflixreborn.streamflix.providers.Provider;
import com.streamflixreborn.streamflix.utils.JsUnpacker;
import com.streamflixreborn.streamflix.utils.UserPreferences;
import com.tanasi.retrofit_jsoup.converter.JsoupConverterFactory;
import defpackage.b92;
import defpackage.bx0;
import defpackage.jc0;
import defpackage.k24;
import defpackage.mg1;
import defpackage.mk1;
import defpackage.o56;
import defpackage.qj0;
import defpackage.qv4;
import defpackage.rn0;
import defpackage.sc0;
import defpackage.sj0;
import defpackage.t00;
import defpackage.tk0;
import defpackage.tp0;
import defpackage.xg1;
import defpackage.xv1;
import defpackage.y82;
import defpackage.z82;
import java.net.URL;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class VidHideExtractor extends Extractor {
    public static final Companion Companion = new Companion(null);
    private static final String DEFAULT_USER_AGENT = "Mozilla/5.0 (Windows NT 10.0; Win64; x64; rv:109.0) Gecko/20100101 Firefox/115.0";
    private final String name = "VidHide";
    private final String mainUrl = "https://dhtpre.com";
    private final List<String> aliasUrls = jc0.v("https://peytonepre.com", "https://vidhideplus.com/", "https://mivalyo", "https://dinisglows", "https://dingtezuni.com", "https://dintezuvio.com", "https://minochinos.com", "https://moflix-stream.click", "https://filelions.to", "https://morencius.com");

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class Companion {
        public /* synthetic */ Companion(tp0 tp0Var) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public interface Service {
        public static final Companion Companion = Companion.$$INSTANCE;

        /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
        public static final class Companion {
            static final /* synthetic */ Companion $$INSTANCE = new Companion();

            private Companion() {
            }

            public final Service build(String str) {
                return (Service) t00.j(JsoupConverterFactory.Companion, t00.g(str, "baseUrl", str), Service.class, "create(...)");
            }
        }

        /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
        public static final class DefaultImpls {
            public static /* synthetic */ Object getSource$default(Service service, String str, String str2, String str3, String str4, qj0 qj0Var, int i, Object obj) {
                if (obj != null) {
                    throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getSource");
                }
                if ((i & 8) != 0) {
                    str4 = "Mozilla/5.0 (Windows NT 10.0; Win64; x64; rv:109.0) Gecko/20100101 Firefox/115.0";
                }
                return service.getSource(str, str2, str3, str4, qj0Var);
            }
        }

        @mg1
        Object getSource(@qv4 String str, @mk1("Referer") String str2, @mk1("Origin") String str3, @mk1("User-Agent") String str4, qj0<? super bx0> qj0Var);
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.extractors.VidHideExtractor$extract$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.extractors.VidHideExtractor", f = "VidHideExtractor.kt", l = {49}, m = "extract")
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
            return VidHideExtractor.this.extract(null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    @Override // com.streamflixreborn.streamflix.extractors.Extractor
    public Object extract(String str, qj0<? super Video> qj0Var) throws Exception {
        AnonymousClass1 anonymousClass1;
        String str2;
        String baseUrl;
        String str3;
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
        AnonymousClass1 anonymousClass2 = anonymousClass1;
        Object source = anonymousClass2.result;
        tk0 tk0Var = tk0.R;
        int i2 = anonymousClass2.label;
        if (i2 == 0) {
            o56.d(source);
            Service serviceBuild = Service.Companion.build(sc0.f(new URL(str).getProtocol(), "://", new URL(str).getHost()));
            String strF = sc0.f(new URL(str).getProtocol(), "://", new URL(str).getHost());
            try {
                Provider currentProvider = UserPreferences.INSTANCE.getCurrentProvider();
                if (currentProvider != null && (baseUrl = currentProvider.getBaseUrl()) != null) {
                    strF = baseUrl;
                }
            } catch (Throwable unused) {
            }
            String str4 = strF;
            anonymousClass2.L$0 = str;
            anonymousClass2.label = 1;
            source = serviceBuild.getSource(str, str4, str4, "Mozilla/5.0 (Windows NT 10.0; Win64; x64; rv:109.0) Gecko/20100101 Firefox/115.0", anonymousClass2);
            if (source == tk0Var) {
                return tk0Var;
            }
            str2 = str;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str2 = (String) anonymousClass2.L$0;
            o56.d(source);
        }
        Pattern patternCompile = Pattern.compile("(eval\\(function\\(p,a,c,k,e,d\\)(.|\\n)*?)</script>");
        xv1.e(patternCompile, "compile(...)");
        String strV = ((bx0) source).V();
        xv1.e(strV, "toString(...)");
        b92 b92VarD = t00.d(patternCompile, strV, "matcher(...)", 0, strV);
        if (b92VarD == null || (str3 = (String) ((z82) b92VarD.a()).get(1)) == null) {
            throw new Exception("Packed JS not found");
        }
        String strUnpack = new JsUnpacker(str3).unpack();
        if (strUnpack == null) {
            throw new Exception("Unpacked is null");
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        xg1 xg1Var = new xg1(t00.c("[\"'](hls\\d+)[\"']\\s*:\\s*[\"'](.*?)[\"']", strUnpack));
        while (xg1Var.hasNext()) {
            b92 b92Var = (b92) ((y82) xg1Var.next());
            linkedHashMap.put(((z82) b92Var.a()).get(1), ((z82) b92Var.a()).get(2));
        }
        String strP = (String) linkedHashMap.get("hls4");
        if (strP == null && (strP = (String) linkedHashMap.get("hls2")) == null) {
            throw new Exception("No HLS link found");
        }
        if (k24.u(strP, "/", false)) {
            strP = t00.p(sc0.f(new URL(str2).getProtocol(), "://", new URL(str2).getHost()), strP);
        }
        return new Video(strP, null, null, null, false, false, false, 126, null);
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
