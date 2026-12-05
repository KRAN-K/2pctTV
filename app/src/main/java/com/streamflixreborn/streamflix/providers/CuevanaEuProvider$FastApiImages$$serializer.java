package com.streamflixreborn.streamflix.providers;

import defpackage.e02;
import defpackage.es3;
import defpackage.hf0;
import defpackage.i31;
import defpackage.is3;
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
public final class CuevanaEuProvider$FastApiImages$$serializer implements wg1 {
    public static final CuevanaEuProvider$FastApiImages$$serializer INSTANCE;
    private static final /* synthetic */ r73 descriptor;

    static {
        CuevanaEuProvider$FastApiImages$$serializer cuevanaEuProvider$FastApiImages$$serializer = new CuevanaEuProvider$FastApiImages$$serializer();
        INSTANCE = cuevanaEuProvider$FastApiImages$$serializer;
        r73 r73Var = new r73("com.streamflixreborn.streamflix.providers.CuevanaEuProvider.FastApiImages", cuevanaEuProvider$FastApiImages$$serializer, 3);
        r73Var.j("poster", true);
        r73Var.j("backdrop", true);
        r73Var.j("logo", true);
        descriptor = r73Var;
    }

    private CuevanaEuProvider$FastApiImages$$serializer() {
    }

    @Override // defpackage.wg1
    public e02[] childSerializers() {
        w14 w14Var = w14.a;
        return new e02[]{o46.a(w14Var), o46.a(w14Var), o46.a(w14Var)};
    }

    @Override // defpackage.e02
    public CuevanaEuProvider.FastApiImages deserialize(zn0 zn0Var) {
        xv1.f(zn0Var, "decoder");
        es3 descriptor2 = getDescriptor();
        hf0 hf0VarS = zn0Var.s(descriptor2);
        int i = 0;
        String str = null;
        String str2 = null;
        String str3 = null;
        boolean z = true;
        while (z) {
            int iE = hf0VarS.e(descriptor2);
            if (iE == -1) {
                z = false;
            } else if (iE == 0) {
                str = (String) hf0VarS.v(descriptor2, 0, w14.a, str);
                i |= 1;
            } else if (iE == 1) {
                str2 = (String) hf0VarS.v(descriptor2, 1, w14.a, str2);
                i |= 2;
            } else {
                if (iE != 2) {
                    throw new qy1(iE);
                }
                str3 = (String) hf0VarS.v(descriptor2, 2, w14.a, str3);
                i |= 4;
            }
        }
        hf0VarS.m(descriptor2);
        return new CuevanaEuProvider.FastApiImages(i, str, str2, str3, (is3) null);
    }

    @Override // defpackage.e02
    public es3 getDescriptor() {
        return descriptor;
    }

    public void serialize(i31 i31Var, CuevanaEuProvider.FastApiImages fastApiImages) {
        xv1.f(i31Var, "encoder");
        xv1.f(fastApiImages, "value");
        es3 descriptor2 = getDescriptor();
        i31Var.a();
        CuevanaEuProvider.FastApiImages.write$Self$app_release(fastApiImages, null, descriptor2);
        throw null;
    }

    @Override // defpackage.wg1
    public e02[] typeParametersSerializers() {
        return q82.a;
    }
}
