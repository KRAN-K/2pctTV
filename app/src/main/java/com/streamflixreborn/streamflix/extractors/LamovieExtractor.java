package com.streamflixreborn.streamflix.extractors;

import com.streamflixreborn.streamflix.models.Video;
import com.streamflixreborn.streamflix.utils.JsUnpacker;
import com.tanasi.retrofit_jsoup.converter.JsoupConverterFactory;
import defpackage.as3;
import defpackage.b56;
import defpackage.b92;
import defpackage.bx0;
import defpackage.hl0;
import defpackage.mg1;
import defpackage.mi3;
import defpackage.ni3;
import defpackage.o56;
import defpackage.q82;
import defpackage.qj0;
import defpackage.qv4;
import defpackage.qw2;
import defpackage.rn0;
import defpackage.sj0;
import defpackage.t00;
import defpackage.tk0;
import defpackage.tk1;
import defpackage.v66;
import defpackage.xv1;
import defpackage.z82;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class LamovieExtractor extends Extractor {
    private final String name = "Lamovie";
    private final String mainUrl = "https://lamovie.link";
    private final List<String> aliasUrls = v66.p("https://vimeos.net");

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

        @tk1({"User-Agent: Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/147.0.0.0 Safari/537.36", "Accept-Language: en-US,en;q=0.9"})
        @mg1
        Object get(@qv4 String str, qj0<? super bx0> qj0Var);
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.extractors.LamovieExtractor$extract$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.extractors.LamovieExtractor", f = "LamovieExtractor.kt", l = {23}, m = "extract")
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
            return LamovieExtractor.this.extract(null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    @Override // com.streamflixreborn.streamflix.extractors.Extractor
    public Object extract(String str, qj0<? super Video> qj0Var) throws Exception {
        AnonymousClass1 anonymousClass1;
        LamovieExtractor lamovieExtractor;
        String str2;
        String str3;
        String str4;
        if (qj0Var instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) qj0Var;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
                lamovieExtractor = this;
            } else {
                lamovieExtractor = this;
                anonymousClass1 = lamovieExtractor.new AnonymousClass1(qj0Var);
            }
        } else {
            lamovieExtractor = this;
            anonymousClass1 = lamovieExtractor.new AnonymousClass1(qj0Var);
        }
        Object obj = anonymousClass1.result;
        tk0 tk0Var = tk0.R;
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            o56.d(obj);
            Service serviceBuild = Service.Companion.build(lamovieExtractor.getMainUrl());
            anonymousClass1.label = 1;
            obj = serviceBuild.get(str, anonymousClass1);
            if (obj == tk0Var) {
                return tk0Var;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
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
        b92 b92VarA = b56.a(t00.x("file\\s*:\\s*[\"']([^\"']+)[\"']", "compile(...)", strUnpack, "matcher(...)"), 0, strUnpack);
        if (b92VarA == null || (str3 = (String) ((z82) b92VarA.a()).get(1)) == null) {
            throw new Exception("No file found");
        }
        mi3 mi3Var = new mi3("file\\s*:\\s*[\"']([^\"']+)[\"']\\s*,\\s*label\\s*:\\s*[\"']([^\"']+)[\"']");
        ni3 ni3Var = ni3.IGNORE_CASE;
        Pattern patternCompile2 = Pattern.compile("tracks\\s*:\\s*\\[(.*?)]", hl0.y(32));
        xv1.e(patternCompile2, "compile(...)");
        Matcher matcher = patternCompile2.matcher(strUnpack);
        xv1.e(matcher, "matcher(...)");
        b92 b92VarA2 = b56.a(matcher, 0, strUnpack);
        if (b92VarA2 == null || (str4 = (String) ((z82) b92VarA2.a()).get(1)) == null) {
            str4 = "";
        }
        return new Video(str3, as3.o(as3.e(as3.k(mi3.c(mi3Var, str4), LamovieExtractor$extract$subtitles$1.INSTANCE), LamovieExtractor$extract$subtitles$2.INSTANCE)), q82.e(new qw2("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/147.0.0.0 Safari/537.36"), new qw2("Accept-Language", "en-US,en;q=0.9")), null, false, false, false, 120, null);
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
