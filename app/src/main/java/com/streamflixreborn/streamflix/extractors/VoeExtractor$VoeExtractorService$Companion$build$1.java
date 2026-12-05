package com.streamflixreborn.streamflix.extractors;

import defpackage.qj0;
import defpackage.rn0;
import defpackage.sj0;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
@rn0(c = "com.streamflixreborn.streamflix.extractors.VoeExtractor$VoeExtractorService$Companion", f = "VoeExtractor.kt", l = {103}, m = "build")
public final class VoeExtractor$VoeExtractorService$Companion$build$1 extends sj0 {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ VoeExtractor.VoeExtractorService.Companion this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VoeExtractor$VoeExtractorService$Companion$build$1(VoeExtractor.VoeExtractorService.Companion companion, qj0<? super VoeExtractor$VoeExtractorService$Companion$build$1> qj0Var) {
        super(qj0Var);
        this.this$0 = companion;
    }

    @Override // defpackage.nr
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.build(null, null, this);
    }
}
