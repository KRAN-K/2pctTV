package com.streamflixreborn.streamflix.providers;

import defpackage.e02;
import defpackage.es3;
import defpackage.hf0;
import defpackage.i31;
import defpackage.is3;
import defpackage.jy1;
import defpackage.o46;
import defpackage.oy1;
import defpackage.q82;
import defpackage.qy1;
import defpackage.r73;
import defpackage.w14;
import defpackage.wg1;
import defpackage.xv1;
import defpackage.zn0;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class CuevanaEuProvider$FastApiPlayerEntry$$serializer implements wg1 {
    public static final CuevanaEuProvider$FastApiPlayerEntry$$serializer INSTANCE;
    private static final /* synthetic */ r73 descriptor;

    static {
        CuevanaEuProvider$FastApiPlayerEntry$$serializer cuevanaEuProvider$FastApiPlayerEntry$$serializer = new CuevanaEuProvider$FastApiPlayerEntry$$serializer();
        INSTANCE = cuevanaEuProvider$FastApiPlayerEntry$$serializer;
        r73 r73Var = new r73("com.streamflixreborn.streamflix.providers.CuevanaEuProvider.FastApiPlayerEntry", cuevanaEuProvider$FastApiPlayerEntry$$serializer, 8);
        r73Var.j("url", false);
        r73Var.j("server", true);
        r73Var.j("lang", true);
        r73Var.j("quality", true);
        r73Var.j("size", true);
        r73Var.j("subtitle", true);
        r73Var.j("format", true);
        r73Var.j("resolution", true);
        descriptor = r73Var;
    }

    private CuevanaEuProvider$FastApiPlayerEntry$$serializer() {
    }

    @Override // defpackage.wg1
    public e02[] childSerializers() {
        w14 w14Var = w14.a;
        return new e02[]{w14Var, o46.a(w14Var), o46.a(w14Var), o46.a(w14Var), o46.a(w14Var), o46.a(oy1.a), o46.a(w14Var), o46.a(w14Var)};
    }

    @Override // defpackage.e02
    public CuevanaEuProvider.FastApiPlayerEntry deserialize(zn0 zn0Var) {
        xv1.f(zn0Var, "decoder");
        es3 descriptor2 = getDescriptor();
        hf0 hf0VarS = zn0Var.s(descriptor2);
        int i = 0;
        String strJ = null;
        String str = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        jy1 jy1Var = null;
        String str5 = null;
        String str6 = null;
        boolean z = true;
        while (z) {
            int iE = hf0VarS.e(descriptor2);
            switch (iE) {
                case -1:
                    z = false;
                    break;
                case 0:
                    strJ = hf0VarS.j(descriptor2, 0);
                    i |= 1;
                    break;
                case 1:
                    str = (String) hf0VarS.v(descriptor2, 1, w14.a, str);
                    i |= 2;
                    break;
                case 2:
                    str2 = (String) hf0VarS.v(descriptor2, 2, w14.a, str2);
                    i |= 4;
                    break;
                case 3:
                    str3 = (String) hf0VarS.v(descriptor2, 3, w14.a, str3);
                    i |= 8;
                    break;
                case 4:
                    str4 = (String) hf0VarS.v(descriptor2, 4, w14.a, str4);
                    i |= 16;
                    break;
                case 5:
                    jy1Var = (jy1) hf0VarS.v(descriptor2, 5, oy1.a, jy1Var);
                    i |= 32;
                    break;
                case 6:
                    str5 = (String) hf0VarS.v(descriptor2, 6, w14.a, str5);
                    i |= 64;
                    break;
                case 7:
                    str6 = (String) hf0VarS.v(descriptor2, 7, w14.a, str6);
                    i |= 128;
                    break;
                default:
                    throw new qy1(iE);
            }
        }
        hf0VarS.m(descriptor2);
        return new CuevanaEuProvider.FastApiPlayerEntry(i, strJ, str, str2, str3, str4, jy1Var, str5, str6, (is3) null);
    }

    @Override // defpackage.e02
    public es3 getDescriptor() {
        return descriptor;
    }

    public void serialize(i31 i31Var, CuevanaEuProvider.FastApiPlayerEntry fastApiPlayerEntry) {
        xv1.f(i31Var, "encoder");
        xv1.f(fastApiPlayerEntry, "value");
        es3 descriptor2 = getDescriptor();
        i31Var.a();
        CuevanaEuProvider.FastApiPlayerEntry.write$Self$app_release(fastApiPlayerEntry, null, descriptor2);
        throw null;
    }

    @Override // defpackage.wg1
    public e02[] typeParametersSerializers() {
        return q82.a;
    }
}
