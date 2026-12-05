package com.streamflixreborn.streamflix.extractors;

import defpackage.qj0;
import defpackage.rn0;
import defpackage.sj0;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
@rn0(c = "com.streamflixreborn.streamflix.extractors.MyFileStorageExtractor", f = "MyFileStorageExtractor.kt", l = {43}, m = "extract$isSuccess")
public final class MyFileStorageExtractor$extract$isSuccess$1 extends sj0 {
    int label;
    /* synthetic */ Object result;

    public MyFileStorageExtractor$extract$isSuccess$1(qj0<? super MyFileStorageExtractor$extract$isSuccess$1> qj0Var) {
        super(qj0Var);
    }

    @Override // defpackage.nr
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return MyFileStorageExtractor.extract$isSuccess(null, null, this);
    }
}
