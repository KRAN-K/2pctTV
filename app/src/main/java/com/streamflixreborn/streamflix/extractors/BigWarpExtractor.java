package com.streamflixreborn.streamflix.extractors;

import com.streamflixreborn.streamflix.models.Video;
import com.tanasi.retrofit_jsoup.converter.JsoupConverterFactory;
import defpackage.b56;
import defpackage.b92;
import defpackage.bx0;
import defpackage.c11;
import defpackage.c24;
import defpackage.f11;
import defpackage.j21;
import defpackage.jc0;
import defpackage.k24;
import defpackage.mg1;
import defpackage.o56;
import defpackage.q82;
import defpackage.qj0;
import defpackage.qv4;
import defpackage.qw2;
import defpackage.rn0;
import defpackage.sj0;
import defpackage.t00;
import defpackage.tk0;
import defpackage.xv1;
import defpackage.z82;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class BigWarpExtractor extends Extractor {
    private final String name = "BigWarp (VLC only)";
    private final String mainUrl = "https://bigwarp.cc/";
    private final List<String> aliasUrls = jc0.v("https://bigwarp.io", "https://bigwarp.pro");

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public interface BigWarpExtractorService {
        public static final Companion Companion = Companion.$$INSTANCE;

        /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
        public static final class Companion {
            static final /* synthetic */ Companion $$INSTANCE = new Companion();

            private Companion() {
            }

            public final BigWarpExtractorService build(String str) {
                return (BigWarpExtractorService) t00.j(JsoupConverterFactory.Companion, t00.g(str, "baseUrl", str), BigWarpExtractorService.class, "create(...)");
            }
        }

        @mg1
        Object getSource(@qv4 String str, qj0<? super bx0> qj0Var);
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.extractors.BigWarpExtractor$extract$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.extractors.BigWarpExtractor", f = "BigWarpExtractor.kt", l = {21}, m = "extract")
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
            return BigWarpExtractor.this.extract(null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.streamflixreborn.streamflix.extractors.Extractor
    public Object extract(String str, qj0<? super Video> qj0Var) {
        AnonymousClass1 anonymousClass1;
        BigWarpExtractor bigWarpExtractor;
        String str2;
        b92 b92VarA;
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
            BigWarpExtractorService bigWarpExtractorServiceBuild = BigWarpExtractorService.Companion.build(getMainUrl());
            String strQ = k24.q(str, getMainUrl(), "", false);
            anonymousClass1.L$0 = this;
            anonymousClass1.label = 1;
            source = bigWarpExtractorServiceBuild.getSource(strQ, anonymousClass1);
            if (source == tk0Var) {
                return tk0Var;
            }
            bigWarpExtractor = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            bigWarpExtractor = (BigWarpExtractor) anonymousClass1.L$0;
            o56.d(source);
        }
        f11 f11VarA0 = ((bx0) source).a0("script[type=text/javascript]");
        int size = f11VarA0.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = f11VarA0.get(i3);
            i3++;
            String strR = ((c11) obj).R();
            xv1.c(strR);
            if (c24.w(strR, "jwplayer", false) && c24.w(strR, "sources", false) && c24.w(strR, "file", false) && (b92VarA = b56.a(t00.x("file\\s*:\\s*[\"']([^\"']+)[\"']", "compile(...)", strR, "matcher(...)"), 0, strR)) != null) {
                str2 = (String) ((z82) b92VarA.a()).get(1);
                return new Video(String.valueOf(str2), j21.R, q82.e(new qw2("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64)"), new qw2("Referer", bigWarpExtractor.getMainUrl())), "application/mp4", false, false, false, 112, null);
            }
        }
        str2 = null;
        return new Video(String.valueOf(str2), j21.R, q82.e(new qw2("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64)"), new qw2("Referer", bigWarpExtractor.getMainUrl())), "application/mp4", false, false, false, 112, null);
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
