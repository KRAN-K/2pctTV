package com.streamflixreborn.streamflix.extractors;

import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.streamflixreborn.streamflix.models.Video;
import com.tanasi.retrofit_jsoup.converter.JsoupConverterFactory;
import defpackage.ae3;
import defpackage.bx0;
import defpackage.jc0;
import defpackage.k24;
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
import defpackage.ut2;
import fi.iki.elonen.NanoHTTPD;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public class VidMoLyExtractor extends Extractor {
    public static final Companion Companion = new Companion(null);
    private static final String USER_AGENT = "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/91.0.4472.124 Safari/537.36";
    private final String name = "VidMoLy";
    private final String mainUrl = "https://vidmoly.me/";
    private final List<String> aliasUrls = jc0.v("https://vidmoly.net", "https://vidmoly.org");
    private final String redirectUrl = "https://vidmoly.to/";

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
                return (Service) t00.j(JsoupConverterFactory.Companion, r74VarG, Service.class, "create(...)");
            }
        }

        /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
        public static final class DefaultImpls {
            public static /* synthetic */ Object get$default(Service service, String str, String str2, String str3, String str4, qj0 qj0Var, int i, Object obj) {
                if (obj != null) {
                    throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: get");
                }
                if ((i & 4) != 0) {
                    str3 = NanoHTTPD.MIME_HTML;
                }
                String str5 = str3;
                if ((i & 8) != 0) {
                    str4 = "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/91.0.4472.124 Safari/537.36";
                }
                return service.get(str, str2, str5, str4, qj0Var);
            }
        }

        @mg1
        Object get(@qv4 String str, @mk1("Referer") String str2, @mk1("Accept") String str3, @mk1("User-Agent") String str4, qj0<? super bx0> qj0Var);
    }

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class ToDomain extends VidMoLyExtractor {
        private final String mainUrl = "https://vidmoly.to/";

        @Override // com.streamflixreborn.streamflix.extractors.VidMoLyExtractor, com.streamflixreborn.streamflix.extractors.Extractor
        public String getMainUrl() {
            return this.mainUrl;
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.extractors.VidMoLyExtractor$extract$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.extractors.VidMoLyExtractor", f = "VidMoLyExtractor.kt", l = {InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES}, m = "extract$suspendImpl")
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
            return VidMoLyExtractor.extract$suspendImpl(VidMoLyExtractor.this, null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public static Object extract$suspendImpl(VidMoLyExtractor vidMoLyExtractor, String str, qj0<? super Video> qj0Var) throws Exception {
        AnonymousClass1 anonymousClass1;
        if (qj0Var instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) qj0Var;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = vidMoLyExtractor.new AnonymousClass1(qj0Var);
            }
        } else {
            anonymousClass1 = vidMoLyExtractor.new AnonymousClass1(qj0Var);
        }
        AnonymousClass1 anonymousClass2 = anonymousClass1;
        Object obj = anonymousClass2.result;
        tk0 tk0Var = tk0.R;
        int i2 = anonymousClass2.label;
        if (i2 == 0) {
            o56.d(obj);
            Service serviceBuild = Service.Companion.build(vidMoLyExtractor.redirectUrl);
            String strQ = k24.q(str, ".me/", ".to/", false);
            String str2 = vidMoLyExtractor.redirectUrl;
            anonymousClass2.L$0 = vidMoLyExtractor;
            anonymousClass2.label = 1;
            obj = Service.DefaultImpls.get$default(serviceBuild, strQ, str2, null, null, anonymousClass2, 12, null);
            if (obj == tk0Var) {
                return tk0Var;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            vidMoLyExtractor = (VidMoLyExtractor) anonymousClass2.L$0;
            o56.d(obj);
        }
        String strExtractHlsUrl = vidMoLyExtractor.extractHlsUrl((bx0) obj);
        if (strExtractHlsUrl != null) {
            return new Video(strExtractHlsUrl, null, q82.e(new qw2("Referer", vidMoLyExtractor.redirectUrl), new qw2("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/91.0.4472.124 Safari/537.36")), null, false, false, false, 122, null);
        }
        throw new Exception("Could not find HLS source in the webpage");
    }

    private final String extractHlsUrl(bx0 bx0Var) {
        Matcher matcher = Pattern.compile("sources:\\s*\\[\\{\\s*file:\\s*['\"]([^'\"]+)['\"]\\s*\\}\\]").matcher(bx0Var.B());
        if (matcher.find()) {
            return matcher.group(1);
        }
        return null;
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
