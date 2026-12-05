package com.streamflixreborn.streamflix.extractors;

import com.streamflixreborn.streamflix.models.Video;
import com.streamflixreborn.streamflix.utils.DnsResolver;
import com.tanasi.retrofit_jsoup.converter.JsoupConverterFactory;
import defpackage.a24;
import defpackage.ae3;
import defpackage.b56;
import defpackage.b92;
import defpackage.bx0;
import defpackage.j21;
import defpackage.k24;
import defpackage.mg1;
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
import defpackage.tt2;
import defpackage.ut2;
import defpackage.v66;
import defpackage.xv1;
import defpackage.z01;
import defpackage.z82;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class YourUploadExtractor extends Extractor {
    private final String name = "YourUpload";
    private final String mainUrl = "https://www.yourupload.com";
    private final List<String> aliasUrls = v66.p("https://www.yucache.net");

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public interface YourUploadExtractorService {
        public static final Companion Companion = Companion.$$INSTANCE;

        /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
        public static final class Companion {
            static final /* synthetic */ Companion $$INSTANCE = new Companion();

            private Companion() {
            }

            public final YourUploadExtractorService build(String str) {
                xv1.f(str, "baseUrl");
                tt2 tt2VarA = ae3.a();
                ut2 ut2VarE = t00.e(DnsResolver.INSTANCE, tt2VarA, tt2VarA);
                r74 r74VarF = t00.f(str);
                r74VarF.S = ut2VarE;
                return (YourUploadExtractorService) t00.j(JsoupConverterFactory.Companion, r74VarF, YourUploadExtractorService.class, "create(...)");
            }
        }

        @mg1
        Object getSource(@qv4 String str, qj0<? super bx0> qj0Var);
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.extractors.YourUploadExtractor$extract$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.extractors.YourUploadExtractor", f = "YourUploadExtractor.kt", l = {22}, m = "extract")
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
            return YourUploadExtractor.this.extract(null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    @Override // com.streamflixreborn.streamflix.extractors.Extractor
    public Object extract(String str, qj0<? super Video> qj0Var) {
        AnonymousClass1 anonymousClass1;
        YourUploadExtractor yourUploadExtractor;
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
        Object source = anonymousClass1.result;
        tk0 tk0Var = tk0.R;
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            o56.d(source);
            YourUploadExtractorService yourUploadExtractorServiceBuild = YourUploadExtractorService.Companion.build(getMainUrl());
            String strQ = k24.q(str, getMainUrl(), "", false);
            anonymousClass1.L$0 = this;
            anonymousClass1.label = 1;
            source = yourUploadExtractorServiceBuild.getSource(strQ, anonymousClass1);
            if (source == tk0Var) {
                return tk0Var;
            }
            yourUploadExtractor = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            yourUploadExtractor = (YourUploadExtractor) anonymousClass1.L$0;
            o56.d(source);
        }
        String str3 = (String) ((bx0) source).a0("script:containsData(jwplayerOptions)").stream().map(new z01(3)).collect(a24.h("\n"));
        Pattern patternCompile = Pattern.compile("file:\\s*'([^']+\\.(?:m3u8|mp4))'");
        xv1.e(patternCompile, "compile(...)");
        xv1.c(str3);
        Matcher matcher = patternCompile.matcher(str3);
        xv1.e(matcher, "matcher(...)");
        b92 b92VarA = b56.a(matcher, 0, str3);
        return new Video((b92VarA == null || (str2 = (String) ((z82) b92VarA.a()).get(1)) == null) ? "" : str2, j21.R, q82.e(new qw2("Referer", yourUploadExtractor.getMainUrl()), new qw2("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/116.0.0.0 Safari/537.36")), null, false, false, false, 120, null);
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
