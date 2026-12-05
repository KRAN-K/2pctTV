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
import defpackage.vu;
import defpackage.wg1;
import defpackage.xv1;
import defpackage.zn0;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class CuevanaEuProvider$RyusakiServersResponse$$serializer implements wg1 {
    public static final CuevanaEuProvider$RyusakiServersResponse$$serializer INSTANCE;
    private static final /* synthetic */ r73 descriptor;

    static {
        CuevanaEuProvider$RyusakiServersResponse$$serializer cuevanaEuProvider$RyusakiServersResponse$$serializer = new CuevanaEuProvider$RyusakiServersResponse$$serializer();
        INSTANCE = cuevanaEuProvider$RyusakiServersResponse$$serializer;
        r73 r73Var = new r73("com.streamflixreborn.streamflix.providers.CuevanaEuProvider.RyusakiServersResponse", cuevanaEuProvider$RyusakiServersResponse$$serializer, 2);
        r73Var.j("success", false);
        r73Var.j("servers", true);
        descriptor = r73Var;
    }

    private CuevanaEuProvider$RyusakiServersResponse$$serializer() {
    }

    @Override // defpackage.wg1
    public e02[] childSerializers() {
        return new e02[]{vu.a, o46.a(CuevanaEuProvider.RyusakiServersResponse.$childSerializers[1])};
    }

    @Override // defpackage.e02
    public CuevanaEuProvider.RyusakiServersResponse deserialize(zn0 zn0Var) {
        xv1.f(zn0Var, "decoder");
        es3 descriptor2 = getDescriptor();
        hf0 hf0VarS = zn0Var.s(descriptor2);
        e02[] e02VarArr = CuevanaEuProvider.RyusakiServersResponse.$childSerializers;
        boolean z = true;
        int i = 0;
        boolean zX = false;
        List list = null;
        while (z) {
            int iE = hf0VarS.e(descriptor2);
            if (iE == -1) {
                z = false;
            } else if (iE == 0) {
                zX = hf0VarS.x(descriptor2, 0);
                i |= 1;
            } else {
                if (iE != 1) {
                    throw new qy1(iE);
                }
                list = (List) hf0VarS.v(descriptor2, 1, e02VarArr[1], list);
                i |= 2;
            }
        }
        hf0VarS.m(descriptor2);
        return new CuevanaEuProvider.RyusakiServersResponse(i, zX, list, (is3) null);
    }

    @Override // defpackage.e02
    public es3 getDescriptor() {
        return descriptor;
    }

    public void serialize(i31 i31Var, CuevanaEuProvider.RyusakiServersResponse ryusakiServersResponse) {
        xv1.f(i31Var, "encoder");
        xv1.f(ryusakiServersResponse, "value");
        es3 descriptor2 = getDescriptor();
        i31Var.a();
        CuevanaEuProvider.RyusakiServersResponse.write$Self$app_release(ryusakiServersResponse, null, descriptor2);
        throw null;
    }

    @Override // defpackage.wg1
    public e02[] typeParametersSerializers() {
        return q82.a;
    }
}
