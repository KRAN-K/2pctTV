package com.streamflixreborn.streamflix.providers;

import defpackage.e02;
import defpackage.es3;
import defpackage.hf0;
import defpackage.i31;
import defpackage.is3;
import defpackage.nv1;
import defpackage.o46;
import defpackage.q82;
import defpackage.qy1;
import defpackage.r73;
import defpackage.w14;
import defpackage.wg1;
import defpackage.xv1;
import defpackage.zn0;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class CuevanaEuProvider$CuevanaEpisode$$serializer implements wg1 {
    public static final CuevanaEuProvider$CuevanaEpisode$$serializer INSTANCE;
    private static final /* synthetic */ r73 descriptor;

    static {
        CuevanaEuProvider$CuevanaEpisode$$serializer cuevanaEuProvider$CuevanaEpisode$$serializer = new CuevanaEuProvider$CuevanaEpisode$$serializer();
        INSTANCE = cuevanaEuProvider$CuevanaEpisode$$serializer;
        r73 r73Var = new r73("com.streamflixreborn.streamflix.providers.CuevanaEuProvider.CuevanaEpisode", cuevanaEuProvider$CuevanaEpisode$$serializer, 4);
        r73Var.j("snum", false);
        r73Var.j("enum", false);
        r73Var.j("name", false);
        r73Var.j("still_path", true);
        descriptor = r73Var;
    }

    private CuevanaEuProvider$CuevanaEpisode$$serializer() {
    }

    @Override // defpackage.wg1
    public e02[] childSerializers() {
        w14 w14Var = w14.a;
        e02 e02VarA = o46.a(w14Var);
        nv1 nv1Var = nv1.a;
        return new e02[]{nv1Var, nv1Var, w14Var, e02VarA};
    }

    @Override // defpackage.e02
    public CuevanaEuProvider.CuevanaEpisode deserialize(zn0 zn0Var) {
        xv1.f(zn0Var, "decoder");
        es3 descriptor2 = getDescriptor();
        hf0 hf0VarS = zn0Var.s(descriptor2);
        int i = 0;
        int iQ = 0;
        int iQ2 = 0;
        String strJ = null;
        String str = null;
        boolean z = true;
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
                strJ = hf0VarS.j(descriptor2, 2);
                i |= 4;
            } else {
                if (iE != 3) {
                    throw new qy1(iE);
                }
                str = (String) hf0VarS.v(descriptor2, 3, w14.a, str);
                i |= 8;
            }
        }
        hf0VarS.m(descriptor2);
        return new CuevanaEuProvider.CuevanaEpisode(i, iQ, iQ2, strJ, str, (is3) null);
    }

    @Override // defpackage.e02
    public es3 getDescriptor() {
        return descriptor;
    }

    public void serialize(i31 i31Var, CuevanaEuProvider.CuevanaEpisode cuevanaEpisode) {
        xv1.f(i31Var, "encoder");
        xv1.f(cuevanaEpisode, "value");
        es3 descriptor2 = getDescriptor();
        i31Var.a();
        CuevanaEuProvider.CuevanaEpisode.write$Self$app_release(cuevanaEpisode, null, descriptor2);
        throw null;
    }

    @Override // defpackage.wg1
    public e02[] typeParametersSerializers() {
        return q82.a;
    }
}
