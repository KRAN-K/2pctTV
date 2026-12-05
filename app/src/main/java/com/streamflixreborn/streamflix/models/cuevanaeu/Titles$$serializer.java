package com.streamflixreborn.streamflix.models.cuevanaeu;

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
public final class Titles$$serializer implements wg1 {
    public static final Titles$$serializer INSTANCE;
    private static final /* synthetic */ r73 descriptor;

    static {
        Titles$$serializer titles$$serializer = new Titles$$serializer();
        INSTANCE = titles$$serializer;
        r73 r73Var = new r73("com.streamflixreborn.streamflix.models.cuevanaeu.Titles", titles$$serializer, 1);
        r73Var.j("name", true);
        descriptor = r73Var;
    }

    private Titles$$serializer() {
    }

    @Override // defpackage.wg1
    public e02[] childSerializers() {
        return new e02[]{o46.a(w14.a)};
    }

    @Override // defpackage.e02
    public Titles deserialize(zn0 zn0Var) {
        xv1.f(zn0Var, "decoder");
        es3 descriptor2 = getDescriptor();
        hf0 hf0VarS = zn0Var.s(descriptor2);
        boolean z = true;
        int i = 0;
        String str = null;
        while (z) {
            int iE = hf0VarS.e(descriptor2);
            if (iE == -1) {
                z = false;
            } else {
                if (iE != 0) {
                    throw new qy1(iE);
                }
                str = (String) hf0VarS.v(descriptor2, 0, w14.a, str);
                i = 1;
            }
        }
        hf0VarS.m(descriptor2);
        return new Titles(i, str, (is3) null);
    }

    @Override // defpackage.e02
    public es3 getDescriptor() {
        return descriptor;
    }

    public void serialize(i31 i31Var, Titles titles) {
        xv1.f(i31Var, "encoder");
        xv1.f(titles, "value");
        es3 descriptor2 = getDescriptor();
        i31Var.a();
        Titles.write$Self$app_release(titles, null, descriptor2);
        throw null;
    }

    @Override // defpackage.wg1
    public e02[] typeParametersSerializers() {
        return q82.a;
    }
}
