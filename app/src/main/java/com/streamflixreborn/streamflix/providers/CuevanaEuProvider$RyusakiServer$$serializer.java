package com.streamflixreborn.streamflix.providers;

import com.google.mlkit.nl.translate.TranslateLanguage;
import com.streamflixreborn.streamflix.utils.TMDb3;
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
public final class CuevanaEuProvider$RyusakiServer$$serializer implements wg1 {
    public static final CuevanaEuProvider$RyusakiServer$$serializer INSTANCE;
    private static final /* synthetic */ r73 descriptor;

    static {
        CuevanaEuProvider$RyusakiServer$$serializer cuevanaEuProvider$RyusakiServer$$serializer = new CuevanaEuProvider$RyusakiServer$$serializer();
        INSTANCE = cuevanaEuProvider$RyusakiServer$$serializer;
        r73 r73Var = new r73("com.streamflixreborn.streamflix.providers.CuevanaEuProvider.RyusakiServer", cuevanaEuProvider$RyusakiServer$$serializer, 5);
        r73Var.j(TranslateLanguage.INDONESIAN, false);
        r73Var.j("serverName", false);
        r73Var.j(TMDb3.Params.Key.LANGUAGE, false);
        r73Var.j("type", false);
        r73Var.j("url", true);
        descriptor = r73Var;
    }

    private CuevanaEuProvider$RyusakiServer$$serializer() {
    }

    @Override // defpackage.wg1
    public e02[] childSerializers() {
        w14 w14Var = w14.a;
        return new e02[]{w14Var, w14Var, w14Var, w14Var, o46.a(w14Var)};
    }

    @Override // defpackage.e02
    public CuevanaEuProvider.RyusakiServer deserialize(zn0 zn0Var) {
        xv1.f(zn0Var, "decoder");
        es3 descriptor2 = getDescriptor();
        hf0 hf0VarS = zn0Var.s(descriptor2);
        int i = 0;
        String strJ = null;
        String strJ2 = null;
        String strJ3 = null;
        String strJ4 = null;
        String str = null;
        boolean z = true;
        while (z) {
            int iE = hf0VarS.e(descriptor2);
            if (iE == -1) {
                z = false;
            } else if (iE == 0) {
                strJ = hf0VarS.j(descriptor2, 0);
                i |= 1;
            } else if (iE == 1) {
                strJ2 = hf0VarS.j(descriptor2, 1);
                i |= 2;
            } else if (iE == 2) {
                strJ3 = hf0VarS.j(descriptor2, 2);
                i |= 4;
            } else if (iE == 3) {
                strJ4 = hf0VarS.j(descriptor2, 3);
                i |= 8;
            } else {
                if (iE != 4) {
                    throw new qy1(iE);
                }
                str = (String) hf0VarS.v(descriptor2, 4, w14.a, str);
                i |= 16;
            }
        }
        hf0VarS.m(descriptor2);
        return new CuevanaEuProvider.RyusakiServer(i, strJ, strJ2, strJ3, strJ4, str, (is3) null);
    }

    @Override // defpackage.e02
    public es3 getDescriptor() {
        return descriptor;
    }

    public void serialize(i31 i31Var, CuevanaEuProvider.RyusakiServer ryusakiServer) {
        xv1.f(i31Var, "encoder");
        xv1.f(ryusakiServer, "value");
        es3 descriptor2 = getDescriptor();
        i31Var.a();
        CuevanaEuProvider.RyusakiServer.write$Self$app_release(ryusakiServer, null, descriptor2);
        throw null;
    }

    @Override // defpackage.wg1
    public e02[] typeParametersSerializers() {
        return q82.a;
    }
}
