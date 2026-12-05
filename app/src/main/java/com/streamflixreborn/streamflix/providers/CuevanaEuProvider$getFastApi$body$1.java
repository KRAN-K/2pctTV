package com.streamflixreborn.streamflix.providers;

import defpackage.cq1;
import defpackage.dk3;
import defpackage.k21;
import defpackage.kw4;
import defpackage.o56;
import defpackage.pu4;
import defpackage.qj0;
import defpackage.rf1;
import defpackage.rn0;
import defpackage.s66;
import defpackage.sk0;
import defpackage.sk1;
import defpackage.tk0;
import defpackage.ul3;
import defpackage.ut2;
import defpackage.v54;
import defpackage.wl3;
import defpackage.xv1;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
@rn0(c = "com.streamflixreborn.streamflix.providers.CuevanaEuProvider$getFastApi$body$1", f = "CuevanaEuProvider.kt", l = {}, m = "invokeSuspend")
public final class CuevanaEuProvider$getFastApi$body$1 extends v54 implements rf1 {
    final /* synthetic */ cq1 $url;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CuevanaEuProvider$getFastApi$body$1(cq1 cq1Var, qj0<? super CuevanaEuProvider$getFastApi$body$1> qj0Var) {
        super(2, qj0Var);
        this.$url = cq1Var;
    }

    @Override // defpackage.nr
    public final qj0<pu4> create(Object obj, qj0<?> qj0Var) {
        return new CuevanaEuProvider$getFastApi$body$1(this.$url, qj0Var);
    }

    @Override // defpackage.rf1
    public final Object invoke(sk0 sk0Var, qj0<? super String> qj0Var) {
        return ((CuevanaEuProvider$getFastApi$body$1) create(sk0Var, qj0Var)).invokeSuspend(pu4.a);
    }

    @Override // defpackage.nr
    public final Object invokeSuspend(Object obj) {
        Map mapUnmodifiableMap;
        tk0 tk0Var = tk0.R;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        o56.d(obj);
        ut2 client = CuevanaEuProvider.INSTANCE.getClient();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ArrayList arrayList = new ArrayList(20);
        cq1 cq1Var = this.$url;
        xv1.f(cq1Var, "url");
        sk1 sk1Var = new sk1((String[]) arrayList.toArray(new String[0]));
        byte[] bArr = kw4.a;
        if (linkedHashMap.isEmpty()) {
            mapUnmodifiableMap = k21.R;
        } else {
            mapUnmodifiableMap = Collections.unmodifiableMap(new LinkedHashMap(linkedHashMap));
            xv1.e(mapUnmodifiableMap, "{\n    Collections.unmodi…(LinkedHashMap(this))\n  }");
        }
        ul3 ul3VarG = client.b(new dk3(cq1Var, "GET", sk1Var, null, mapUnmodifiableMap)).g();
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
