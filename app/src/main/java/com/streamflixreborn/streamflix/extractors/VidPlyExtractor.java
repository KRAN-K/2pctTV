package com.streamflixreborn.streamflix.extractors;

import com.streamflixreborn.streamflix.models.Video;
import com.tanasi.retrofit_jsoup.converter.JsoupConverterFactory;
import defpackage.ae3;
import defpackage.b92;
import defpackage.bx0;
import defpackage.c24;
import defpackage.k24;
import defpackage.mg1;
import defpackage.mi3;
import defpackage.mk1;
import defpackage.o56;
import defpackage.of3;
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
import defpackage.ut2;
import defpackage.ux;
import defpackage.xv1;
import defpackage.y1;
import defpackage.z82;
import fi.iki.elonen.NanoHTTPD;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class VidPlyExtractor extends Extractor {
    private static final String ALLOWED_CHARS = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
    public static final Companion Companion = new Companion(null);
    private static final mi3 PASS_MD5_REGEX = new mi3("\\$\\.get\\('(/pass_md5/[^']*)'");
    private static final mi3 TOKEN_REGEX = new mi3("return\\s*[^?]+\\?token=([^&]+)&expiry=");
    private static final String USER_AGENT = "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36";
    private final String name = "VidPly";
    private final String mainUrl = "https://vidply.com/";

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
                r74 r74VarG = t00.g(str, "baseUrl", str);
                r74VarG.S = new ut2(ae3.a());
                r74VarG.p(JsoupConverterFactory.Companion.create());
                r74VarG.p(new ux(2));
                Object objB = r74VarG.z().b(Service.class);
                xv1.e(objB, "create(...)");
                return (Service) objB;
            }
        }

        /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
        public static final class DefaultImpls {
            public static /* synthetic */ Object get$default(Service service, String str, String str2, qj0 qj0Var, int i, Object obj) {
                if (obj != null) {
                    throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: get");
                }
                if ((i & 2) != 0) {
                    str2 = NanoHTTPD.MIME_HTML;
                }
                return service.get(str, str2, qj0Var);
            }
        }

        @mg1
        Object get(@qv4 String str, @mk1("Accept") String str2, qj0<? super bx0> qj0Var);

        @mg1
        Object getVideoSource(@qv4 String str, @mk1("Referer") String str2, qj0<? super String> qj0Var);
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.extractors.VidPlyExtractor$extract$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.extractors.VidPlyExtractor", f = "VidPlyExtractor.kt", l = {23, 28}, m = "extract")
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
            return VidPlyExtractor.this.extract(null, this);
        }
    }

    private final String createSource(String str, String str2) {
        StringBuilder sb = new StringBuilder();
        if (k24.m(str, "~", false)) {
            sb.append(str);
            sb.append(generateRandomString());
            sb.append("?token=");
            sb.append(str2);
            sb.append("&expiry=");
            sb.append(System.currentTimeMillis());
        } else {
            sb.append(str);
        }
        String string = sb.toString();
        xv1.e(string, "toString(...)");
        return string;
    }

    private final qw2 extractParameters(bx0 bx0Var) throws Exception {
        String str;
        String str2;
        String strV = bx0Var.V();
        xv1.e(strV, "toString(...)");
        b92 b92VarB = PASS_MD5_REGEX.b(strV);
        if (b92VarB == null || (str = (String) ((z82) b92VarB.a()).get(1)) == null) {
            throw new Exception("Could not find pass_md5 endpoint");
        }
        b92 b92VarB2 = TOKEN_REGEX.b(strV);
        if (b92VarB2 == null || (str2 = (String) ((z82) b92VarB2.a()).get(1)) == null) {
            throw new Exception("Could not find token in makePlay function");
        }
        return new qw2(str, str2);
    }

    private final String generateRandomString() {
        StringBuilder sb = new StringBuilder(10);
        for (int i = 0; i < 10; i++) {
            y1 y1Var = of3.R;
            sb.append(c24.P(ALLOWED_CHARS));
        }
        String string = sb.toString();
        xv1.e(string, "toString(...)");
        return string;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:30:0x00af  */
    /* JADX WARN: Code duplicated, block: B:32:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    @Override // com.streamflixreborn.streamflix.extractors.Extractor
    public Object extract(String str, qj0<? super Video> qj0Var) throws Exception {
        AnonymousClass1 anonymousClass1;
        Service service;
        VidPlyExtractor vidPlyExtractor;
        String str2;
        VidPlyExtractor vidPlyExtractor2;
        String string;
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
        Object obj = anonymousClass2.result;
        tk0 tk0Var = tk0.R;
        int i2 = anonymousClass2.label;
        if (i2 == 0) {
            o56.d(obj);
            Service serviceBuild = Service.Companion.build(getMainUrl());
            String strQ = k24.q(str, "/d/", "/e/", true);
            anonymousClass2.L$0 = this;
            anonymousClass2.L$1 = serviceBuild;
            anonymousClass2.label = 1;
            obj = Service.DefaultImpls.get$default(serviceBuild, strQ, null, anonymousClass2, 2, null);
            if (obj != tk0Var) {
                service = serviceBuild;
                vidPlyExtractor = this;
            }
            return tk0Var;
        }
        if (i2 == 1) {
            service = (Service) anonymousClass2.L$1;
            vidPlyExtractor = (VidPlyExtractor) anonymousClass2.L$0;
            o56.d(obj);
        } else {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str2 = (String) anonymousClass2.L$1;
            vidPlyExtractor2 = (VidPlyExtractor) anonymousClass2.L$0;
            o56.d(obj);
        }
        string = c24.p0((String) obj).toString();
        if (string.length() <= 0) {
            string = null;
        }
        if (string != null) {
            return new Video(vidPlyExtractor2.createSource(string, str2), null, q82.e(new qw2("Referer", vidPlyExtractor2.getMainUrl()), new qw2("User-Agent", USER_AGENT)), null, false, false, false, 122, null);
        }
        throw new Exception("Empty video URL received");
        qw2 qw2VarExtractParameters = vidPlyExtractor.extractParameters((bx0) obj);
        String str3 = (String) qw2VarExtractParameters.R;
        String str4 = (String) qw2VarExtractParameters.S;
        String strP = t00.p(vidPlyExtractor.getMainUrl(), str3);
        String mainUrl = vidPlyExtractor.getMainUrl();
        anonymousClass2.L$0 = vidPlyExtractor;
        anonymousClass2.L$1 = str4;
        anonymousClass2.label = 2;
        Object videoSource = service.getVideoSource(strP, mainUrl, anonymousClass2);
        if (videoSource != tk0Var) {
            obj = videoSource;
            str2 = str4;
            vidPlyExtractor2 = vidPlyExtractor;
            string = c24.p0((String) obj).toString();
            if (string.length() <= 0) {
                string = null;
            }
            if (string != null) {
                return new Video(vidPlyExtractor2.createSource(string, str2), null, q82.e(new qw2("Referer", vidPlyExtractor2.getMainUrl()), new qw2("User-Agent", USER_AGENT)), null, false, false, false, 122, null);
            }
            throw new Exception("Empty video URL received");
        }
        return tk0Var;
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
