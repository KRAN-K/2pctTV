package com.streamflixreborn.streamflix.providers;

import defpackage.dk3;
import defpackage.o56;
import defpackage.pu4;
import defpackage.qj0;
import defpackage.rf1;
import defpackage.rn0;
import defpackage.sk0;
import defpackage.tk0;
import defpackage.ul3;
import defpackage.ut2;
import defpackage.v54;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
@rn0(c = "com.streamflixreborn.streamflix.providers.PoseidonHD2Provider$resolvePlayerUrl$response$1", f = "PoseidonHD2Provider.kt", l = {}, m = "invokeSuspend")
public final class PoseidonHD2Provider$resolvePlayerUrl$response$1 extends v54 implements rf1 {
    final /* synthetic */ ut2 $client;
    final /* synthetic */ dk3 $request;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PoseidonHD2Provider$resolvePlayerUrl$response$1(ut2 ut2Var, dk3 dk3Var, qj0<? super PoseidonHD2Provider$resolvePlayerUrl$response$1> qj0Var) {
        super(2, qj0Var);
        this.$client = ut2Var;
        this.$request = dk3Var;
    }

    @Override // defpackage.nr
    public final qj0<pu4> create(Object obj, qj0<?> qj0Var) {
        return new PoseidonHD2Provider$resolvePlayerUrl$response$1(this.$client, this.$request, qj0Var);
    }

    @Override // defpackage.rf1
    public final Object invoke(sk0 sk0Var, qj0<? super ul3> qj0Var) {
        return ((PoseidonHD2Provider$resolvePlayerUrl$response$1) create(sk0Var, qj0Var)).invokeSuspend(pu4.a);
    }

    @Override // defpackage.nr
    public final Object invokeSuspend(Object obj) {
        tk0 tk0Var = tk0.R;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        o56.d(obj);
        return this.$client.b(this.$request).g();
    }
}
