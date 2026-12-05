package com.streamflixreborn.streamflix.extractors;

import com.streamflixreborn.streamflix.models.Video;
import defpackage.em3;
import defpackage.jc0;
import defpackage.o56;
import defpackage.qj0;
import defpackage.rn0;
import defpackage.sj0;
import defpackage.tk0;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class StreamSBExtractor extends GenericPackedSourceExtractor {
    private final String name = "StreamSB";
    private final String mainUrl = "https://streamsb.net";
    private final List<String> aliasUrls = jc0.v("https://sbembed.com", "https://sbplay.org", "https://sbrapid.com", "https://sbvideo.net", "https://ssbstream.net", "https://streamsss.net");

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.extractors.StreamSBExtractor$extract$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.extractors.StreamSBExtractor", f = "GenericPackedSourceExtractor.kt", l = {160}, m = "extract")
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
            return StreamSBExtractor.this.extract(null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.streamflixreborn.streamflix.extractors.GenericPackedSourceExtractor, com.streamflixreborn.streamflix.extractors.Extractor
    public Object extract(String str, qj0<? super Video> qj0Var) throws Exception {
        AnonymousClass1 anonymousClass1;
        Object objA;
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
        Object objExtract = anonymousClass1.result;
        Object obj = tk0.R;
        int i2 = anonymousClass1.label;
        try {
            if (i2 == 0) {
                o56.d(objExtract);
                anonymousClass1.label = 1;
                objExtract = super.extract(str, anonymousClass1);
                if (objExtract == obj) {
                    return obj;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                o56.d(objExtract);
            }
            objA = (Video) objExtract;
        } catch (Throwable th) {
            objA = o56.a(th);
        }
        Throwable thA = em3.a(objA);
        if (thA == null) {
            return objA;
        }
        throw new Exception("StreamSB did not return a player page. The current domain redirects to parked/ad content.", thA);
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
