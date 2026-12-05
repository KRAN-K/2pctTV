package com.streamflixreborn.streamflix.providers;

import defpackage.e02;
import defpackage.es3;
import defpackage.hf0;
import defpackage.i31;
import defpackage.nv1;
import defpackage.q82;
import defpackage.qy1;
import defpackage.r73;
import defpackage.wg1;
import defpackage.xv1;
import defpackage.zn0;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class CuevanaEuProvider$CuevanaEpisodesResponse$$serializer implements wg1 {
    public static final CuevanaEuProvider$CuevanaEpisodesResponse$$serializer INSTANCE;
    private static final /* synthetic */ r73 descriptor;

    static {
        CuevanaEuProvider$CuevanaEpisodesResponse$$serializer cuevanaEuProvider$CuevanaEpisodesResponse$$serializer = new CuevanaEuProvider$CuevanaEpisodesResponse$$serializer();
        INSTANCE = cuevanaEuProvider$CuevanaEpisodesResponse$$serializer;
        r73 r73Var = new r73("com.streamflixreborn.streamflix.providers.CuevanaEuProvider.CuevanaEpisodesResponse", cuevanaEuProvider$CuevanaEpisodesResponse$$serializer, 2);
        r73Var.j("season", false);
        r73Var.j("episodes", false);
        descriptor = r73Var;
    }

    private CuevanaEuProvider$CuevanaEpisodesResponse$$serializer() {
    }

    @Override // defpackage.wg1
    public e02[] childSerializers() {
        return new e02[]{nv1.a, CuevanaEuProvider.CuevanaEpisodesResponse.$childSerializers[1]};
    }

    @Override // defpackage.e02
    public CuevanaEuProvider.CuevanaEpisodesResponse deserialize(zn0 zn0Var) {
        xv1.f(zn0Var, "decoder");
        es3 descriptor2 = getDescriptor();
        hf0 hf0VarS = zn0Var.s(descriptor2);
        e02[] e02VarArr = CuevanaEuProvider.CuevanaEpisodesResponse.$childSerializers;
        boolean z = true;
        int i = 0;
        int iQ = 0;
        List list = null;
        while (z) {
            int iE = hf0VarS.e(descriptor2);
            if (iE == -1) {
                z = false;
            } else if (iE == 0) {
                iQ = hf0VarS.q(descriptor2, 0);
                i |= 1;
            } else {
                if (iE != 1) {
                    throw new qy1(iE);
                }
                list = (List) hf0VarS.p(descriptor2, 1, e02VarArr[1], list);
                i |= 2;
            }
        }
        hf0VarS.m(descriptor2);
        return new CuevanaEuProvider.CuevanaEpisodesResponse(i, iQ, list, null);
    }

    @Override // defpackage.e02
    public es3 getDescriptor() {
        return descriptor;
    }

    public void serialize(i31 i31Var, CuevanaEuProvider.CuevanaEpisodesResponse cuevanaEpisodesResponse) {
        xv1.f(i31Var, "encoder");
        xv1.f(cuevanaEpisodesResponse, "value");
        es3 descriptor2 = getDescriptor();
        i31Var.a();
        CuevanaEuProvider.CuevanaEpisodesResponse.write$Self$app_release(cuevanaEpisodesResponse, null, descriptor2);
        throw null;
    }

    @Override // defpackage.wg1
    public e02[] typeParametersSerializers() {
        return q82.a;
    }
}
