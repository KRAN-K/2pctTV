package com.streamflixreborn.streamflix.extractors;

import com.tanasi.retrofit_jsoup.converter.JsoupConverterFactory;
import defpackage.bx0;
import defpackage.mg1;
import defpackage.n14;
import defpackage.qj0;
import defpackage.qv4;
import defpackage.rn0;
import defpackage.sj0;
import defpackage.t00;
import defpackage.tk1;
import defpackage.tl3;
import defpackage.v66;
import defpackage.wl3;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class StreamtapeExtractor extends Extractor {
    private final String name = "Streamtape";
    private final String mainUrl = "https://streamtape.com";
    private final List<String> aliasUrls = v66.p("https://streamta.site");

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public interface StreamtapeExtractorService {
        public static final Companion Companion = Companion.$$INSTANCE;

        /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
        public static final class Companion {
            static final /* synthetic */ Companion $$INSTANCE = new Companion();

            private Companion() {
            }

            public final StreamtapeExtractorService build(String str) {
                return (StreamtapeExtractorService) t00.j(JsoupConverterFactory.Companion, t00.g(str, "baseUrl", str), StreamtapeExtractorService.class, "create(...)");
            }
        }

        @tk1({"User-Agent: Mozilla/5.0 (Windows NT 10.0; Win64; x64)"})
        @mg1
        Object getSource(@qv4 String str, qj0<? super bx0> qj0Var);

        @tk1({"User-Agent: Mozilla/5.0 (Windows NT 10.0; Win64; x64)"})
        @mg1
        @n14
        Object getVideo(@qv4 String str, qj0<? super tl3<wl3>> qj0Var);
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.extractors.StreamtapeExtractor$extract$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.extractors.StreamtapeExtractor", f = "StreamtapeExtractor.kt", l = {27, 54}, m = "extract")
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
            return StreamtapeExtractor.this.extract(null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0154, code lost:
    
        if (r14 == r1) goto L40;
     */
    @Override // com.streamflixreborn.streamflix.extractors.Extractor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object extract(java.lang.String r13, defpackage.qj0<? super com.streamflixreborn.streamflix.models.Video> r14) throws java.lang.Exception {
        /*
            Method dump skipped, instruction units count: 425
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.streamflixreborn.streamflix.extractors.StreamtapeExtractor.extract(java.lang.String, qj0):java.lang.Object");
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
