package com.streamflixreborn.streamflix.extractors;

import defpackage.qj0;
import defpackage.rn0;
import defpackage.sj0;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
@rn0(c = "com.streamflixreborn.streamflix.extractors.Extractor$Companion", f = "Extractor.kt", l = {139, 229}, m = "extract")
public final class Extractor$Companion$extract$1 extends sj0 {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ Extractor.Companion this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Extractor$Companion$extract$1(Extractor.Companion companion, qj0<? super Extractor$Companion$extract$1> qj0Var) {
        super(qj0Var);
        this.this$0 = companion;
    }

    @Override // defpackage.nr
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.extract(null, null, this);
    }
}
