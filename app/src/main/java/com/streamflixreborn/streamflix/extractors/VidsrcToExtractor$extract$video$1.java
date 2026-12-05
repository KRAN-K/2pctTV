package com.streamflixreborn.streamflix.extractors;

import com.streamflixreborn.streamflix.models.Video;
import defpackage.pu4;
import defpackage.qj0;
import defpackage.rf1;
import defpackage.rn0;
import defpackage.v54;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
@rn0(c = "com.streamflixreborn.streamflix.extractors.VidsrcToExtractor$extract$video$1", f = "VidsrcToExtractor.kt", l = {58, 69, 72, 74}, m = "invokeSuspend")
public final class VidsrcToExtractor$extract$video$1 extends v54 implements rf1 {
    final /* synthetic */ VidsrcToExtractor.Keys $keys;
    final /* synthetic */ VidsrcToExtractor.Service $service;
    final /* synthetic */ List<VidsrcToExtractor.EpisodeSources.Result> $sources;
    /* synthetic */ int I$0;
    Object L$0;
    int label;
    final /* synthetic */ VidsrcToExtractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VidsrcToExtractor$extract$video$1(List<VidsrcToExtractor.EpisodeSources.Result> list, VidsrcToExtractor.Service service, VidsrcToExtractor vidsrcToExtractor, VidsrcToExtractor.Keys keys, qj0<? super VidsrcToExtractor$extract$video$1> qj0Var) {
        super(2, qj0Var);
        this.$sources = list;
        this.$service = service;
        this.this$0 = vidsrcToExtractor;
        this.$keys = keys;
    }

    @Override // defpackage.nr
    public final qj0<pu4> create(Object obj, qj0<?> qj0Var) {
        VidsrcToExtractor$extract$video$1 vidsrcToExtractor$extract$video$1 = new VidsrcToExtractor$extract$video$1(this.$sources, this.$service, this.this$0, this.$keys, qj0Var);
        vidsrcToExtractor$extract$video$1.I$0 = ((Number) obj).intValue();
        return vidsrcToExtractor$extract$video$1;
    }

    public final Object invoke(int i, qj0<? super Video> qj0Var) {
        return ((VidsrcToExtractor$extract$video$1) create(Integer.valueOf(i), qj0Var)).invokeSuspend(pu4.a);
    }

    /* JADX WARN: Code duplicated, block: B:28:0x00b9  */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00d5, code lost:
    
        if (r15 == r0) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00f1, code lost:
    
        if (r15 == r0) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0108, code lost:
    
        if (r15 == r0) goto L46;
     */
    @Override // defpackage.nr
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r15) throws java.lang.Exception {
        /*
            Method dump skipped, instruction units count: 279
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.streamflixreborn.streamflix.extractors.VidsrcToExtractor$extract$video$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // defpackage.rf1
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return invoke(((Number) obj).intValue(), (qj0<? super Video>) obj2);
    }
}
