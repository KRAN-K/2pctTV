package com.streamflixreborn.streamflix.extractors;

import com.streamflixreborn.streamflix.models.Video;
import com.streamflixreborn.streamflix.utils.JsUnpacker;
import com.tanasi.retrofit_jsoup.converter.JsoupConverterFactory;
import defpackage.ae3;
import defpackage.b56;
import defpackage.b92;
import defpackage.bx0;
import defpackage.c24;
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
import defpackage.xv1;
import defpackage.z82;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public class VidoraExtractor extends Extractor {
    public static final Companion Companion = new Companion(null);
    private static final String DEFAULT_USER_AGENT = "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/129.0.0.0 Safari/537.36";
    private final String name = "Vidora";
    private final String mainUrl = "https://vidora.stream";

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
                ut2 ut2Var = new ut2(ae3.a());
                r74 r74VarF = t00.f(str);
                r74VarF.p(JsoupConverterFactory.Companion.create());
                r74VarF.S = ut2Var;
                return (Service) t00.i(r74VarF, Service.class, "create(...)");
            }
        }

        /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
        public static final class DefaultImpls {
            public static /* synthetic */ Object get$default(Service service, String str, String str2, String str3, qj0 qj0Var, int i, Object obj) {
                if (obj != null) {
                    throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: get");
                }
                if ((i & 4) != 0) {
                    str3 = VidoraExtractor.DEFAULT_USER_AGENT;
                }
                return service.get(str, str2, str3, qj0Var);
            }
        }

        @mg1
        Object get(@qv4 String str, @mk1("Referer") String str2, @mk1("User-Agent") String str3, qj0<? super bx0> qj0Var);
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.extractors.VidoraExtractor$extract$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.extractors.VidoraExtractor", f = "VidoraExtractor.kt", l = {28}, m = "extract$suspendImpl")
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
            return VidoraExtractor.extract$suspendImpl(VidoraExtractor.this, null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    public static Object extract$suspendImpl(VidoraExtractor vidoraExtractor, String str, qj0<? super Video> qj0Var) throws Exception {
        AnonymousClass1 anonymousClass1;
        String str2;
        b92 b92VarA;
        VidoraExtractor vidoraExtractor2 = vidoraExtractor;
        if (qj0Var instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) qj0Var;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = vidoraExtractor2.new AnonymousClass1(qj0Var);
            }
        } else {
            anonymousClass1 = vidoraExtractor2.new AnonymousClass1(qj0Var);
        }
        AnonymousClass1 anonymousClass2 = anonymousClass1;
        Object obj = anonymousClass2.result;
        tk0 tk0Var = tk0.R;
        int i2 = anonymousClass2.label;
        if (i2 == 0) {
            o56.d(obj);
            Service serviceBuild = Service.Companion.build(vidoraExtractor2.getMainUrl());
            String mainUrl = vidoraExtractor2.getMainUrl();
            anonymousClass2.L$0 = vidoraExtractor2;
            anonymousClass2.label = 1;
            obj = Service.DefaultImpls.get$default(serviceBuild, str, mainUrl, null, anonymousClass2, 4, null);
            if (obj == tk0Var) {
                return tk0Var;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            vidoraExtractor2 = (VidoraExtractor) anonymousClass2.L$0;
            o56.d(obj);
        }
        Pattern patternCompile = Pattern.compile("(eval\\(function\\(p,a,c,k,e,d\\)(.|\\n)*?)</script>");
        xv1.e(patternCompile, "compile(...)");
        String strV = ((bx0) obj).V();
        xv1.e(strV, "toString(...)");
        b92 b92VarD = t00.d(patternCompile, strV, "matcher(...)", 0, strV);
        if (b92VarD == null || (str2 = (String) ((z82) b92VarD.a()).get(1)) == null) {
            throw new Exception("Packed JS not found");
        }
        String strUnpack = new JsUnpacker(str2).unpack();
        if (strUnpack == null) {
            throw new Exception("Unpacked is null");
        }
        String str3 = null;
        if (c24.w(strUnpack, "jwplayer", false) && c24.w(strUnpack, "sources", false) && c24.w(strUnpack, "file", false) && (b92VarA = b56.a(t00.x("file\\s*:\\s*[\"']([^\"']+)[\"']", "compile(...)", strUnpack, "matcher(...)"), 0, strUnpack)) != null) {
            str3 = (String) ((z82) b92VarA.a()).get(1);
        }
        String str4 = str3;
        if (str4 != null) {
            return new Video(str4, null, q82.e(new qw2("Referer", vidoraExtractor2.getMainUrl()), new qw2("User-Agent", DEFAULT_USER_AGENT)), null, false, false, false, 122, null);
        }
        throw new Exception("No source found");
    }

    @Override // com.streamflixreborn.streamflix.extractors.Extractor
    public Object extract(String str, qj0<? super Video> qj0Var) {
        return extract$suspendImpl(this, str, qj0Var);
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
