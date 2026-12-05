package com.streamflixreborn.streamflix.extractors;

import com.streamflixreborn.streamflix.models.Video;
import com.streamflixreborn.streamflix.utils.DnsResolver;
import com.streamflixreborn.streamflix.utils.JsUnpacker;
import com.tanasi.retrofit_jsoup.converter.JsoupConverterFactory;
import defpackage.ae3;
import defpackage.b56;
import defpackage.b92;
import defpackage.bx0;
import defpackage.c11;
import defpackage.c24;
import defpackage.ck3;
import defpackage.f11;
import defpackage.kg3;
import defpackage.mg1;
import defpackage.o56;
import defpackage.pv1;
import defpackage.q82;
import defpackage.qj0;
import defpackage.qv1;
import defpackage.qv4;
import defpackage.qw2;
import defpackage.r74;
import defpackage.rn0;
import defpackage.sc0;
import defpackage.sj0;
import defpackage.t00;
import defpackage.tk0;
import defpackage.tp0;
import defpackage.tt2;
import defpackage.ul3;
import defpackage.ut2;
import defpackage.v66;
import defpackage.xv1;
import defpackage.z82;
import java.net.URL;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class UqloadExtractor extends Extractor {
    public static final Companion Companion = new Companion(null);
    private static final String USER_AGENT = "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/124.0.0.0 Safari/537.36";
    private final String name = "Uqload";
    private final String mainUrl = "https://uqload.cx";
    private final List<String> aliasUrls = v66.p("https://uqload.is");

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
                xv1.f(str, "baseUrl");
                tt2 tt2VarA = ae3.a();
                tt2VarA.c(DnsResolver.INSTANCE.getDoh());
                tt2VarA.c.add(new qv1() { // from class: com.streamflixreborn.streamflix.extractors.UqloadExtractor$Service$Companion$build$$inlined$-addInterceptor$1
                    @Override // defpackage.qv1
                    public final ul3 intercept(pv1 pv1Var) {
                        xv1.f(pv1Var, "chain");
                        kg3 kg3Var = (kg3) pv1Var;
                        ck3 ck3VarB = kg3Var.e.b();
                        ck3VarB.d("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/124.0.0.0 Safari/537.36");
                        return kg3Var.b(ck3VarB.b());
                    }
                });
                ut2 ut2Var = new ut2(tt2VarA);
                r74 r74VarF = t00.f(str);
                r74VarF.S = ut2Var;
                return (Service) t00.j(JsoupConverterFactory.Companion, r74VarF, Service.class, "create(...)");
            }
        }

        @mg1
        Object getSource(@qv4 String str, qj0<? super bx0> qj0Var);
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.extractors.UqloadExtractor$extract$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.extractors.UqloadExtractor", f = "UqloadExtractor.kt", l = {31}, m = "extract")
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
            return UqloadExtractor.this.extract(null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.streamflixreborn.streamflix.extractors.Extractor
    public Object extract(String str, qj0<? super Video> qj0Var) throws Exception {
        AnonymousClass1 anonymousClass1;
        String str2;
        Object obj;
        String str3;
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
            String strF = sc0.f(new URL(str).getProtocol(), "://", new URL(str).getHost());
            Service serviceBuild = Service.Companion.build(strF);
            anonymousClass1.L$0 = strF;
            anonymousClass1.label = 1;
            Object source = serviceBuild.getSource(str, anonymousClass1);
            if (source == tk0Var) {
                return tk0Var;
            }
            obj2 = source;
            str2 = strF;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str2 = (String) anonymousClass1.L$0;
            o56.d(obj2);
        }
        f11 f11VarA0 = ((bx0) obj2).a0("script[type=\"text/javascript\"]");
        xv1.c(f11VarA0);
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
        } while (!c24.w(strV, "eval(function(p,a,c,k,e,d)", false));
        c11 c11Var = (c11) obj;
        String strV2 = c11Var != null ? c11Var.V() : null;
        if (strV2 == null) {
            throw new Exception("Script with eval function not found");
        }
        String strUnpack = new JsUnpacker("eval(function(p,a,c,k,e,d)".concat(c24.f0(strV2, "eval(function(p,a,c,k,e,d)", strV2))).unpack();
        if (strUnpack == null) {
            throw new Exception("Unpack failed");
        }
        b92 b92VarA = b56.a(t00.x("file\\s*:\\s*[\\\"']([^\\\"']+)[\\\"']", "compile(...)", strUnpack, "matcher(...)"), 0, strUnpack);
        if (b92VarA == null || (str3 = (String) ((z82) b92VarA.a()).get(1)) == null) {
            throw new Exception("Sources not found in unpacked script");
        }
        return new Video(str3, null, q82.e(new qw2("Referer", str2), new qw2("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/124.0.0.0 Safari/537.36")), null, false, false, false, 122, null);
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
