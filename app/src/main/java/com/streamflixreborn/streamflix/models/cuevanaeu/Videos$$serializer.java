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
import defpackage.wg1;
import defpackage.xv1;
import defpackage.zn0;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class Videos$$serializer implements wg1 {
    public static final Videos$$serializer INSTANCE;
    private static final /* synthetic */ r73 descriptor;

    static {
        Videos$$serializer videos$$serializer = new Videos$$serializer();
        INSTANCE = videos$$serializer;
        r73 r73Var = new r73("com.streamflixreborn.streamflix.models.cuevanaeu.Videos", videos$$serializer, 4);
        r73Var.j("latino", true);
        r73Var.j("spanish", true);
        r73Var.j("english", true);
        r73Var.j("japanese", true);
        descriptor = r73Var;
    }

    private Videos$$serializer() {
    }

    @Override // defpackage.wg1
    public e02[] childSerializers() {
        e02[] e02VarArr = Videos.$childSerializers;
        return new e02[]{o46.a(e02VarArr[0]), o46.a(e02VarArr[1]), o46.a(e02VarArr[2]), o46.a(e02VarArr[3])};
    }

    @Override // defpackage.e02
    public Videos deserialize(zn0 zn0Var) {
        xv1.f(zn0Var, "decoder");
        es3 descriptor2 = getDescriptor();
        hf0 hf0VarS = zn0Var.s(descriptor2);
        e02[] e02VarArr = Videos.$childSerializers;
        int i = 0;
        ArrayList arrayList = null;
        ArrayList arrayList2 = null;
        ArrayList arrayList3 = null;
        ArrayList arrayList4 = null;
        boolean z = true;
        while (z) {
            int iE = hf0VarS.e(descriptor2);
            if (iE == -1) {
                z = false;
            } else if (iE == 0) {
                arrayList = (ArrayList) hf0VarS.v(descriptor2, 0, e02VarArr[0], arrayList);
                i |= 1;
            } else if (iE == 1) {
                arrayList2 = (ArrayList) hf0VarS.v(descriptor2, 1, e02VarArr[1], arrayList2);
                i |= 2;
            } else if (iE == 2) {
                arrayList3 = (ArrayList) hf0VarS.v(descriptor2, 2, e02VarArr[2], arrayList3);
                i |= 4;
            } else {
                if (iE != 3) {
                    throw new qy1(iE);
                }
                arrayList4 = (ArrayList) hf0VarS.v(descriptor2, 3, e02VarArr[3], arrayList4);
                i |= 8;
            }
        }
        hf0VarS.m(descriptor2);
        return new Videos(i, arrayList, arrayList2, arrayList3, arrayList4, (is3) null);
    }

    @Override // defpackage.e02
    public es3 getDescriptor() {
        return descriptor;
    }

    public void serialize(i31 i31Var, Videos videos) {
        xv1.f(i31Var, "encoder");
        xv1.f(videos, "value");
        es3 descriptor2 = getDescriptor();
        i31Var.a();
        Videos.write$Self$app_release(videos, null, descriptor2);
        throw null;
    }

    @Override // defpackage.wg1
    public e02[] typeParametersSerializers() {
        return q82.a;
    }
}
