package com.streamflixreborn.streamflix.models.sololatino;

import defpackage.e02;
import defpackage.es3;
import defpackage.hf0;
import defpackage.i31;
import defpackage.q82;
import defpackage.qy1;
import defpackage.r73;
import defpackage.w14;
import defpackage.wg1;
import defpackage.xv1;
import defpackage.zn0;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class Embed$$serializer implements wg1 {
    public static final Embed$$serializer INSTANCE;
    private static final /* synthetic */ r73 descriptor;

    static {
        Embed$$serializer embed$$serializer = new Embed$$serializer();
        INSTANCE = embed$$serializer;
        r73 r73Var = new r73("com.streamflixreborn.streamflix.models.sololatino.Embed", embed$$serializer, 3);
        r73Var.j("servername", false);
        r73Var.j("link", false);
        r73Var.j("type", false);
        descriptor = r73Var;
    }

    private Embed$$serializer() {
    }

    @Override // defpackage.wg1
    public e02[] childSerializers() {
        w14 w14Var = w14.a;
        return new e02[]{w14Var, w14Var, w14Var};
    }

    @Override // defpackage.e02
    public Embed deserialize(zn0 zn0Var) {
        xv1.f(zn0Var, "decoder");
        es3 descriptor2 = getDescriptor();
        hf0 hf0VarS = zn0Var.s(descriptor2);
        int i = 0;
        String strJ = null;
        String strJ2 = null;
        String strJ3 = null;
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
            } else {
                if (iE != 2) {
                    throw new qy1(iE);
                }
                strJ3 = hf0VarS.j(descriptor2, 2);
                i |= 4;
            }
        }
        hf0VarS.m(descriptor2);
        return new Embed(i, strJ, strJ2, strJ3, null);
    }

    @Override // defpackage.e02
    public es3 getDescriptor() {
        return descriptor;
    }

    public void serialize(i31 i31Var, Embed embed) {
        xv1.f(i31Var, "encoder");
        xv1.f(embed, "value");
        es3 descriptor2 = getDescriptor();
        i31Var.a();
        Embed.write$Self$app_release(embed, null, descriptor2);
        throw null;
    }

    @Override // defpackage.wg1
    public e02[] typeParametersSerializers() {
        return q82.a;
    }
}
