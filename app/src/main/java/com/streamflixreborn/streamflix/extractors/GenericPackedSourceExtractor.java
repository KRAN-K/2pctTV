package com.streamflixreborn.streamflix.extractors;

import com.google.mlkit.nl.translate.TranslateLanguage;
import com.streamflixreborn.streamflix.models.Video;
import com.streamflixreborn.streamflix.utils.DnsResolver;
import com.streamflixreborn.streamflix.utils.JsUnpacker;
import com.tanasi.retrofit_jsoup.converter.JsoupConverterFactory;
import defpackage.ae3;
import defpackage.as3;
import defpackage.b92;
import defpackage.bx0;
import defpackage.c11;
import defpackage.c24;
import defpackage.df1;
import defpackage.ic0;
import defpackage.jc0;
import defpackage.k24;
import defpackage.ma1;
import defpackage.mg1;
import defpackage.mi3;
import defpackage.mk1;
import defpackage.qj0;
import defpackage.qv4;
import defpackage.r74;
import defpackage.rn0;
import defpackage.sj0;
import defpackage.t00;
import defpackage.tp0;
import defpackage.tt2;
import defpackage.u02;
import defpackage.ut2;
import defpackage.xv1;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class GenericPackedSourceExtractor extends Extractor {
    private static final int MAX_REDIRECT_HOPS = 5;
    private static final String USER_AGENT = "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/124.0.0.0 Safari/537.36";
    public static final Companion Companion = new Companion(null);
    private static final List<mi3> redirectPatterns = jc0.v(new mi3("(?is)window\\.location(?:\\.href)?\\.replace\\(\\s*['\"]([^'\"]+)['\"]\\s*\\)"), new mi3("(?is)window\\.location(?:\\.href)?\\s*=\\s*['\"]([^'\"]+)['\"]"), new mi3("(?is)location\\.replace\\(\\s*['\"]([^'\"]+)['\"]\\s*\\)"), new mi3("(?is)location\\.href\\s*=\\s*['\"]([^'\"]+)['\"]"), new mi3("(?is)<meta[^>]+http-equiv=[\"']refresh[\"'][^>]+content=[\"'][^\"']*url=([^\"'>]+)[\"']"), new mi3("(?is)document\\.write\\([^)]*?href\\s*=\\s*[\"']([^\"']+)[\"']"));
    private static final List<mi3> sourcePatterns = jc0.v(new mi3("(?i)(?:file|src)\\s*[:=]\\s*[\"'](https?://[^\"']+\\.(?:m3u8|mp4)(?:\\?[^\"']*)?)[\"']"), new mi3("(?i)sources?\\s*[:=]\\s*\\[\\s*[\"'](https?://[^\"']+\\.(?:m3u8|mp4)(?:\\?[^\"']*)?)[\"']"), new mi3("(?i)[\"'](https?://[^\"']+\\.(?:m3u8|mp4)(?:\\?[^\"']*)?)[\"']"));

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
                ut2 ut2VarE = t00.e(DnsResolver.INSTANCE, tt2VarA, tt2VarA);
                r74 r74Var = new r74(21);
                if (!k24.m(str, "/", false)) {
                    str = str.concat("/");
                }
                r74Var.w(str);
                r74Var.S = ut2VarE;
                return (Service) t00.j(JsoupConverterFactory.Companion, r74Var, Service.class, "create(...)");
            }
        }

        @mg1
        Object get(@qv4 String str, @mk1("Referer") String str2, @mk1("User-Agent") String str3, qj0<? super bx0> qj0Var);
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.extractors.GenericPackedSourceExtractor$extract$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.extractors.GenericPackedSourceExtractor", f = "GenericPackedSourceExtractor.kt", l = {30}, m = "extract$suspendImpl")
    public static final class AnonymousClass1 extends sj0 {
        int I$0;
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
            return GenericPackedSourceExtractor.extract$suspendImpl(GenericPackedSourceExtractor.this, null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.extractors.GenericPackedSourceExtractor$extract$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class AnonymousClass2 extends u02 implements df1 {
        public static final AnonymousClass2 INSTANCE = new AnonymousClass2();

        public AnonymousClass2() {
            super(1);
        }

        @Override // defpackage.df1
        public final String invoke(c11 c11Var) {
            return new JsUnpacker(c11Var.V()).unpack();
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.extractors.GenericPackedSourceExtractor$extract$3, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class AnonymousClass3 extends u02 implements df1 {
        public AnonymousClass3() {
            super(1);
        }

        @Override // defpackage.df1
        public final String invoke(String str) {
            xv1.f(str, TranslateLanguage.ITALIAN);
            return GenericPackedSourceExtractor.this.findSource(str);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.extractors.GenericPackedSourceExtractor$findRedirectUrl$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class C00041 extends u02 implements df1 {
        final /* synthetic */ String $decoded;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C00041(String str) {
            super(1);
            this.$decoded = str;
        }

        @Override // defpackage.df1
        public final String invoke(mi3 mi3Var) {
            xv1.f(mi3Var, TranslateLanguage.ITALIAN);
            b92 b92VarB = mi3Var.b(this.$decoded);
            if (b92VarB != null) {
                return (String) ic0.W(1, b92VarB.a());
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.extractors.GenericPackedSourceExtractor$findSource$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class C00051 extends u02 implements df1 {
        final /* synthetic */ String $decoded;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C00051(String str) {
            super(1);
            this.$decoded = str;
        }

        @Override // defpackage.df1
        public final String invoke(mi3 mi3Var) {
            xv1.f(mi3Var, TranslateLanguage.ITALIAN);
            b92 b92VarB = mi3Var.b(this.$decoded);
            if (b92VarB != null) {
                return (String) ic0.W(1, b92VarB.a());
            }
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0079  */
    /* JADX WARN: Code duplicated, block: B:19:0x0089 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:22:0x009d  */
    /* JADX WARN: Code duplicated, block: B:25:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:27:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:30:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x0087 -> B:20:0x008a). Please report as a decompilation issue!!! */
    /*  JADX ERROR: StackOverflowError in pass: RegionMakerVisitor
        java.lang.StackOverflowError
        	at jadx.core.utils.BlockUtils.traverseSuccessorsUntil(BlockUtils.java:731)
        	at jadx.core.utils.BlockUtils.traverseSuccessorsUntil(BlockUtils.java:749)
        */
    public static java.lang.Object extract$suspendImpl(com.streamflixreborn.streamflix.extractors.GenericPackedSourceExtractor r19, java.lang.String r20, defpackage.qj0<? super com.streamflixreborn.streamflix.models.Video> r21) {
        /*
            Method dump skipped, instruction units count: 345
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.streamflixreborn.streamflix.extractors.GenericPackedSourceExtractor.extract$suspendImpl(com.streamflixreborn.streamflix.extractors.GenericPackedSourceExtractor, java.lang.String, qj0):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String findRedirectUrl(String str) {
        Object next;
        ma1 ma1Var = new ma1(as3.l(ic0.L(redirectPatterns), new C00041(normalize(str))));
        while (ma1Var.hasNext()) {
            next = ma1Var.next();
            if (!c24.J((String) next)) {
                return (String) next;
            }
        }
        next = null;
        return (String) next;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String findSource(String str) {
        Object next;
        ma1 ma1Var = new ma1(as3.l(ic0.L(sourcePatterns), new C00051(normalize(str))));
        while (ma1Var.hasNext()) {
            next = ma1Var.next();
            if (k24.u((String) next, "http", false)) {
                return (String) next;
            }
        }
        next = null;
        return (String) next;
    }

    private final String normalize(String str) {
        return k24.q(k24.q(k24.q(str, "\\/", "/", false), "\\u0026", "&", false), "&amp;", "&", false);
    }

    @Override // com.streamflixreborn.streamflix.extractors.Extractor
    public Object extract(String str, qj0<? super Video> qj0Var) {
        return extract$suspendImpl(this, str, qj0Var);
    }

    public String getRefererUrl() {
        return getMainUrl();
    }
}
