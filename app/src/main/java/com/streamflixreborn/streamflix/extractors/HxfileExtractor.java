package com.streamflixreborn.streamflix.extractors;

import android.util.Base64;
import com.streamflixreborn.streamflix.models.Video;
import com.streamflixreborn.streamflix.utils.JsUnpacker;
import com.tanasi.retrofit_jsoup.converter.JsoupConverterFactory;
import defpackage.b56;
import defpackage.b92;
import defpackage.bx0;
import defpackage.c24;
import defpackage.cd2;
import defpackage.hl0;
import defpackage.mg1;
import defpackage.mk1;
import defpackage.ni3;
import defpackage.o56;
import defpackage.qj0;
import defpackage.qv4;
import defpackage.rn0;
import defpackage.sj0;
import defpackage.t00;
import defpackage.tk0;
import defpackage.tp0;
import defpackage.v66;
import defpackage.xv1;
import defpackage.z82;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class HxfileExtractor extends Extractor {
    public static final Companion Companion = new Companion(null);
    private static final String DEFAULT_USER_AGENT = "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/122.0.0.0 Safari/537.36";
    private final String name = "Hxfile";
    private final String mainUrl = "https://hxfile.co";
    private final List<String> aliasUrls = v66.p("https://xshotcok.com");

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
            public static /* synthetic */ Object getSource$default(Service service, String str, String str2, String str3, qj0 qj0Var, int i, Object obj) {
                if (obj != null) {
                    throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getSource");
                }
                if ((i & 2) != 0) {
                    str2 = HxfileExtractor.DEFAULT_USER_AGENT;
                }
                return service.getSource(str, str2, str3, qj0Var);
            }
        }

        @mg1
        Object getSource(@qv4 String str, @mk1("User-Agent") String str2, @mk1("Referer") String str3, qj0<? super bx0> qj0Var);
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.extractors.HxfileExtractor$extract$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.extractors.HxfileExtractor", f = "HxfileExtractor.kt", l = {30}, m = "extract")
    public static final class AnonymousClass1 extends sj0 {
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(qj0<? super AnonymousClass1> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HxfileExtractor.this.extract(null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    @Override // com.streamflixreborn.streamflix.extractors.Extractor
    public Object extract(String str, qj0<? super Video> qj0Var) throws Exception {
        AnonymousClass1 anonymousClass1;
        String str2;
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
        Object source$default = anonymousClass2.result;
        tk0 tk0Var = tk0.R;
        int i2 = anonymousClass2.label;
        if (i2 == 0) {
            o56.d(source$default);
            String strH0 = c24.h0(str, "/");
            String strQ = c24.w(str, "/embed-", false) ? str : cd2.q(getMainUrl(), "/embed-", c24.i0(strH0, ".html", strH0), ".html");
            Service serviceBuild = Service.Companion.build(getMainUrl());
            anonymousClass2.label = 1;
            source$default = Service.DefaultImpls.getSource$default(serviceBuild, strQ, null, str, anonymousClass2, 2, null);
            if (source$default == tk0Var) {
                return tk0Var;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o56.d(source$default);
        }
        Pattern patternCompile = Pattern.compile("(eval\\(function\\(p,a,c,k,e,d\\)(.|\\n)*?)</script>");
        xv1.e(patternCompile, "compile(...)");
        String strV = ((bx0) source$default).V();
        xv1.e(strV, "toString(...)");
        b92 b92VarD = t00.d(patternCompile, strV, "matcher(...)", 0, strV);
        if (b92VarD == null || (str2 = (String) ((z82) b92VarD.a()).get(1)) == null) {
            throw new Exception("Packed JS not found");
        }
        String strUnpack = new JsUnpacker(str2).unpack();
        if (strUnpack == null) {
            throw new Exception("Unpacked is null");
        }
        ni3 ni3Var = ni3.IGNORE_CASE;
        Pattern patternCompile2 = Pattern.compile("var\\s+(_[0-9a-f]{6})\\s*=\\s*\"([^\"]+)\".*?var\\s+(_0x[0-9a-f]{6})\\s*=\\s*_[0-9a-z]{6}\\(\\)", hl0.y(32));
        xv1.e(patternCompile2, "compile(...)");
        Matcher matcher = patternCompile2.matcher(strUnpack);
        xv1.e(matcher, "matcher(...)");
        b92 b92VarA = b56.a(matcher, 0, strUnpack);
        if (b92VarA != null) {
            String str4 = (String) ((z82) b92VarA.a()).get(2);
            String str5 = (String) ((z82) b92VarA.a()).get(3);
            try {
                byte[] bArrDecode = Base64.decode(str4, 0);
                StringBuilder sb = new StringBuilder();
                int length = bArrDecode.length;
                for (int i3 = 0; i3 < length; i3++) {
                    sb.append((char) (bArrDecode[i3] ^ str5.charAt(i3 % str5.length())));
                }
                String string = sb.toString();
                xv1.e(string, "toString(...)");
                strUnpack = string;
            } catch (Exception unused) {
            }
        }
        b92 b92VarA2 = b56.a(t00.x("sources[\\s\\S]*?[\"']?file[\"']?\\s*[:=]\\s*[\"']([^\"']+)[\"']", "compile(...)", strUnpack, "matcher(...)"), 0, strUnpack);
        if (b92VarA2 == null || (str3 = (String) ((z82) b92VarA2.a()).get(1)) == null) {
            throw new Exception("No file link found in unpacked JS");
        }
        return new Video(str3, null, null, null, false, false, false, 126, null);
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
