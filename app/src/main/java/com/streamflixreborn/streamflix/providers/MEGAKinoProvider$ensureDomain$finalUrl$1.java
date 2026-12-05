package com.streamflixreborn.streamflix.providers;

import defpackage.ae3;
import defpackage.c24;
import defpackage.ck3;
import defpackage.cq1;
import defpackage.o56;
import defpackage.pu4;
import defpackage.qj0;
import defpackage.rf1;
import defpackage.rn0;
import defpackage.s66;
import defpackage.sk0;
import defpackage.tk0;
import defpackage.tt2;
import defpackage.ul3;
import defpackage.ut2;
import defpackage.v54;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
@rn0(c = "com.streamflixreborn.streamflix.providers.MEGAKinoProvider$ensureDomain$finalUrl$1", f = "MEGAKinoProvider.kt", l = {}, m = "invokeSuspend")
public final class MEGAKinoProvider$ensureDomain$finalUrl$1 extends v54 implements rf1 {
    int label;

    public MEGAKinoProvider$ensureDomain$finalUrl$1(qj0<? super MEGAKinoProvider$ensureDomain$finalUrl$1> qj0Var) {
        super(2, qj0Var);
    }

    @Override // defpackage.nr
    public final qj0<pu4> create(Object obj, qj0<?> qj0Var) {
        return new MEGAKinoProvider$ensureDomain$finalUrl$1(qj0Var);
    }

    @Override // defpackage.rf1
    public final Object invoke(sk0 sk0Var, qj0<? super cq1> qj0Var) {
        return ((MEGAKinoProvider$ensureDomain$finalUrl$1) create(sk0Var, qj0Var)).invokeSuspend(pu4.a);
    }

    @Override // defpackage.nr
    public final Object invokeSuspend(Object obj) {
        tk0 tk0Var = tk0.R;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        o56.d(obj);
        tt2 tt2VarA = ae3.a();
        tt2VarA.h = true;
        tt2VarA.i = true;
        ut2 ut2Var = new ut2(tt2VarA);
        ck3 ck3Var = new ck3();
        ck3Var.h(MEGAKinoProvider.currentBaseUrl + "/");
        ck3Var.d("User-Agent", c24.S("User-Agent: Mozilla/5.0 (Windows NT 10.0; Win64; x64; rv:147.0) Gecko/20100101 Firefox/147.0", "User-Agent: "));
        ul3 ul3VarG = ut2Var.b(ck3Var.b()).g();
        try {
            cq1 cq1Var = ul3VarG.R.a;
            ul3VarG.close();
            return cq1Var;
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
