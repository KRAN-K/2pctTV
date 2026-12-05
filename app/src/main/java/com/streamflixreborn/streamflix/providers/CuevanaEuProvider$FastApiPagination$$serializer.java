package com.streamflixreborn.streamflix.providers;

import defpackage.e02;
import defpackage.es3;
import defpackage.hf0;
import defpackage.i31;
import defpackage.is3;
import defpackage.nv1;
import defpackage.q82;
import defpackage.qy1;
import defpackage.r73;
import defpackage.wg1;
import defpackage.xv1;
import defpackage.zn0;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class CuevanaEuProvider$FastApiPagination$$serializer implements wg1 {
    public static final CuevanaEuProvider$FastApiPagination$$serializer INSTANCE;
    private static final /* synthetic */ r73 descriptor;

    static {
        CuevanaEuProvider$FastApiPagination$$serializer cuevanaEuProvider$FastApiPagination$$serializer = new CuevanaEuProvider$FastApiPagination$$serializer();
        INSTANCE = cuevanaEuProvider$FastApiPagination$$serializer;
        r73 r73Var = new r73("com.streamflixreborn.streamflix.providers.CuevanaEuProvider.FastApiPagination", cuevanaEuProvider$FastApiPagination$$serializer, 4);
        r73Var.j("current_page", true);
        r73Var.j("last_page", true);
        r73Var.j("per_page", true);
        r73Var.j("total", true);
        descriptor = r73Var;
    }

    private CuevanaEuProvider$FastApiPagination$$serializer() {
    }

    @Override // defpackage.wg1
    public e02[] childSerializers() {
        nv1 nv1Var = nv1.a;
        return new e02[]{nv1Var, nv1Var, nv1Var, nv1Var};
    }

    @Override // defpackage.e02
    public CuevanaEuProvider.FastApiPagination deserialize(zn0 zn0Var) {
        xv1.f(zn0Var, "decoder");
        es3 descriptor2 = getDescriptor();
        hf0 hf0VarS = zn0Var.s(descriptor2);
        boolean z = true;
        int i = 0;
        int iQ = 0;
        int iQ2 = 0;
        int iQ3 = 0;
        int iQ4 = 0;
        while (z) {
            int iE = hf0VarS.e(descriptor2);
            if (iE == -1) {
                z = false;
            } else if (iE == 0) {
                iQ = hf0VarS.q(descriptor2, 0);
                i |= 1;
            } else if (iE == 1) {
                iQ2 = hf0VarS.q(descriptor2, 1);
                i |= 2;
            } else if (iE == 2) {
                iQ3 = hf0VarS.q(descriptor2, 2);
                i |= 4;
            } else {
                if (iE != 3) {
                    throw new qy1(iE);
                }
                iQ4 = hf0VarS.q(descriptor2, 3);
                i |= 8;
            }
        }
        hf0VarS.m(descriptor2);
        return new CuevanaEuProvider.FastApiPagination(i, iQ, iQ2, iQ3, iQ4, (is3) null);
    }

    @Override // defpackage.e02
    public es3 getDescriptor() {
        return descriptor;
    }

    public void serialize(i31 i31Var, CuevanaEuProvider.FastApiPagination fastApiPagination) {
        xv1.f(i31Var, "encoder");
        xv1.f(fastApiPagination, "value");
        es3 descriptor2 = getDescriptor();
        i31Var.a();
        CuevanaEuProvider.FastApiPagination.write$Self$app_release(fastApiPagination, null, descriptor2);
        throw null;
    }

    @Override // defpackage.wg1
    public e02[] typeParametersSerializers() {
        return q82.a;
    }
}
