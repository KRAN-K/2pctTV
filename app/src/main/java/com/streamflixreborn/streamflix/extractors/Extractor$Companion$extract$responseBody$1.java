package com.streamflixreborn.streamflix.extractors;

import defpackage.ck3;
import defpackage.o56;
import defpackage.pu4;
import defpackage.qj0;
import defpackage.rf1;
import defpackage.rn0;
import defpackage.s66;
import defpackage.sk0;
import defpackage.tk0;
import defpackage.ul3;
import defpackage.ut2;
import defpackage.v54;
import defpackage.wl3;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
@rn0(c = "com.streamflixreborn.streamflix.extractors.Extractor$Companion$extract$responseBody$1", f = "Extractor.kt", l = {}, m = "invokeSuspend")
public final class Extractor$Companion$extract$responseBody$1 extends v54 implements rf1 {
    final /* synthetic */ ut2 $client;
    final /* synthetic */ String $link;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Extractor$Companion$extract$responseBody$1(String str, ut2 ut2Var, qj0<? super Extractor$Companion$extract$responseBody$1> qj0Var) {
        super(2, qj0Var);
        this.$link = str;
        this.$client = ut2Var;
    }

    @Override // defpackage.nr
    public final qj0<pu4> create(Object obj, qj0<?> qj0Var) {
        return new Extractor$Companion$extract$responseBody$1(this.$link, this.$client, qj0Var);
    }

    @Override // defpackage.rf1
    public final Object invoke(sk0 sk0Var, qj0<? super String> qj0Var) {
        return ((Extractor$Companion$extract$responseBody$1) create(sk0Var, qj0Var)).invokeSuspend(pu4.a);
    }

    @Override // defpackage.nr
    public final Object invokeSuspend(Object obj) {
        tk0 tk0Var = tk0.R;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        o56.d(obj);
        ck3 ck3Var = new ck3();
        ck3Var.h(this.$link);
        ck3Var.d("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/124.0.0.0 Safari/537.36");
        ul3 ul3VarG = this.$client.b(ck3Var.b()).g();
        try {
            wl3 wl3Var = ul3VarG.X;
            String strQ = wl3Var != null ? wl3Var.q() : null;
            ul3VarG.close();
            return strQ;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                s66.a(ul3VarG, th);
                throw th2;
            }
        }
    }
}
