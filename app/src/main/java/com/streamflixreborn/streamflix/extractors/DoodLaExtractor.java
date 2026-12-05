package com.streamflixreborn.streamflix.extractors;

import com.streamflixreborn.streamflix.models.Video;
import com.streamflixreborn.streamflix.utils.StringConverterFactory;
import com.tanasi.retrofit_jsoup.converter.JsoupConverterFactory;
import defpackage.ae3;
import defpackage.b92;
import defpackage.bx0;
import defpackage.c24;
import defpackage.cd2;
import defpackage.jc0;
import defpackage.k24;
import defpackage.mg1;
import defpackage.mk1;
import defpackage.o56;
import defpackage.of3;
import defpackage.qj0;
import defpackage.qv4;
import defpackage.r74;
import defpackage.rn0;
import defpackage.sc0;
import defpackage.sj0;
import defpackage.t00;
import defpackage.tk0;
import defpackage.tl3;
import defpackage.ut2;
import defpackage.xv1;
import defpackage.y1;
import java.net.URI;
import java.util.List;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public class DoodLaExtractor extends Extractor {
    private final String name = "DoodStream";
    private final String mainUrl = "https://dood.la";
    private final List<String> aliasUrls = jc0.v("https://dsvplay.com", "https://mikaylaarealike.com", "https://myvidplay.com", "https://playmogo.com", "https://do7go.com", "https://d000d.com");
    private final String alphabet = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class DoodExtractor extends DoodLaExtractor {
        private final String mainUrl = "https://vide0.net";

        @Override // com.streamflixreborn.streamflix.extractors.DoodLaExtractor, com.streamflixreborn.streamflix.extractors.Extractor
        public String getMainUrl() {
            return this.mainUrl;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class DoodLiExtractor extends DoodLaExtractor {
        private String mainUrl = "https://dood.li";

        @Override // com.streamflixreborn.streamflix.extractors.DoodLaExtractor, com.streamflixreborn.streamflix.extractors.Extractor
        public String getMainUrl() {
            return this.mainUrl;
        }

        public void setMainUrl(String str) {
            xv1.f(str, "<set-?>");
            this.mainUrl = str;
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
                ut2 ut2Var = new ut2(ae3.a());
                r74 r74VarF = t00.f(str);
                r74VarF.p(JsoupConverterFactory.Companion.create());
                r74VarF.p(StringConverterFactory.Companion.create());
                r74VarF.S = ut2Var;
                return (Service) t00.i(r74VarF, Service.class, "create(...)");
            }
        }

        @mg1
        Object get(@qv4 String str, @mk1("Referer") String str2, qj0<? super tl3<bx0>> qj0Var);

        @mg1
        Object getString(@qv4 String str, @mk1("Referer") String str2, qj0<? super String> qj0Var);
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.extractors.DoodLaExtractor$extract$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.extractors.DoodLaExtractor", f = "DoodLaExtractor.kt", l = {36, 48}, m = "extract$suspendImpl")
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
            return DoodLaExtractor.extract$suspendImpl(DoodLaExtractor.this, null, this);
        }
    }

    private final String createHashTable() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 10; i++) {
            String str = this.alphabet;
            y1 y1Var = of3.R;
            sb.append(c24.P(str));
        }
        String string = sb.toString();
        xv1.e(string, "toString(...)");
        return string;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static Object extract$suspendImpl(DoodLaExtractor doodLaExtractor, String str, qj0<? super Video> qj0Var) throws Exception {
        AnonymousClass1 anonymousClass1;
        Service serviceBuild;
        Object obj;
        DoodLaExtractor doodLaExtractor2;
        String str2;
        String str3;
        if (qj0Var instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) qj0Var;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = doodLaExtractor.new AnonymousClass1(qj0Var);
            }
        } else {
            anonymousClass1 = doodLaExtractor.new AnonymousClass1(qj0Var);
        }
        Object string = anonymousClass1.result;
        tk0 tk0Var = tk0.R;
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            o56.d(string);
            serviceBuild = Service.Companion.build(doodLaExtractor.getMainUrl());
            String strQ = k24.q(str, "/d/", "/e/", false);
            anonymousClass1.L$0 = doodLaExtractor;
            anonymousClass1.L$1 = serviceBuild;
            anonymousClass1.label = 1;
            obj = serviceBuild.get(strQ, str, anonymousClass1);
            if (obj != tk0Var) {
            }
            return tk0Var;
        }
        if (i2 == 1) {
            Service service = (Service) anonymousClass1.L$1;
            DoodLaExtractor doodLaExtractor3 = (DoodLaExtractor) anonymousClass1.L$0;
            o56.d(string);
            serviceBuild = service;
            doodLaExtractor = doodLaExtractor3;
            obj = string;
        } else {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str2 = (String) anonymousClass1.L$2;
            str3 = (String) anonymousClass1.L$1;
            doodLaExtractor2 = (DoodLaExtractor) anonymousClass1.L$0;
            o56.d(string);
        }
        return new Video(cd2.q((String) string, doodLaExtractor2.createHashTable(), "?token=", c24.h0(str2, "/")), null, t00.v("Referer", str3), null, false, false, false, 122, null);
        tl3 tl3Var = (tl3) obj;
        bx0 bx0Var = (bx0) tl3Var.b;
        if (bx0Var == null) {
            throw new Exception("Failed to load embed page");
        }
        String str4 = tl3Var.a.R.a.i;
        String baseUrl = doodLaExtractor.getBaseUrl(str4);
        Pattern patternCompile = Pattern.compile("/pass_md5/[^']*");
        xv1.e(patternCompile, "compile(...)");
        String strV = bx0Var.V();
        xv1.e(strV, "toString(...)");
        b92 b92VarD = t00.d(patternCompile, strV, "matcher(...)", 0, strV);
        if (b92VarD == null) {
            throw new Exception("Could not find md5 path");
        }
        String strP = t00.p(baseUrl, b92VarD.c());
        anonymousClass1.L$0 = doodLaExtractor;
        anonymousClass1.L$1 = baseUrl;
        anonymousClass1.L$2 = strP;
        anonymousClass1.label = 2;
        string = serviceBuild.getString(strP, str4, anonymousClass1);
        if (string != tk0Var) {
            doodLaExtractor2 = doodLaExtractor;
            str2 = strP;
            str3 = baseUrl;
            return new Video(cd2.q((String) string, doodLaExtractor2.createHashTable(), "?token=", c24.h0(str2, "/")), null, t00.v("Referer", str3), null, false, false, false, 122, null);
        }
        return tk0Var;
    }

    private final String getBaseUrl(String str) {
        URI uri = new URI(str);
        return sc0.f(uri.getScheme(), "://", uri.getHost());
    }

    @Override // com.streamflixreborn.streamflix.extractors.Extractor
    public Object extract(String str, qj0<? super Video> qj0Var) {
        return extract$suspendImpl(this, str, qj0Var);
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
