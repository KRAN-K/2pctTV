package com.streamflixreborn.streamflix.models.cuevanaeu;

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
import defpackage.wg1;
import defpackage.xv1;
import defpackage.zn0;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class SeasonInfo$$serializer implements wg1 {
    public static final SeasonInfo$$serializer INSTANCE;
    private static final /* synthetic */ r73 descriptor;

    static {
        SeasonInfo$$serializer seasonInfo$$serializer = new SeasonInfo$$serializer();
        INSTANCE = seasonInfo$$serializer;
        r73 r73Var = new r73("com.streamflixreborn.streamflix.models.cuevanaeu.SeasonInfo", seasonInfo$$serializer, 2);
        r73Var.j("number", true);
        r73Var.j("episodes", true);
        descriptor = r73Var;
    }

    private SeasonInfo$$serializer() {
    }

    @Override // defpackage.wg1
    public e02[] childSerializers() {
        return new e02[]{o46.a(nv1.a), SeasonInfo.$childSerializers[1]};
    }

    @Override // defpackage.e02
    public SeasonInfo deserialize(zn0 zn0Var) {
        xv1.f(zn0Var, "decoder");
        es3 descriptor2 = getDescriptor();
        hf0 hf0VarS = zn0Var.s(descriptor2);
        e02[] e02VarArr = SeasonInfo.$childSerializers;
        boolean z = true;
        int i = 0;
        Integer num = null;
        ArrayList arrayList = null;
        while (z) {
            int iE = hf0VarS.e(descriptor2);
            if (iE == -1) {
                z = false;
            } else if (iE == 0) {
                num = (Integer) hf0VarS.v(descriptor2, 0, nv1.a, num);
                i |= 1;
            } else {
                if (iE != 1) {
                    throw new qy1(iE);
                }
                arrayList = (ArrayList) hf0VarS.p(descriptor2, 1, e02VarArr[1], arrayList);
                i |= 2;
            }
        }
        hf0VarS.m(descriptor2);
        return new SeasonInfo(i, num, arrayList, (is3) null);
    }

    @Override // defpackage.e02
    public es3 getDescriptor() {
        return descriptor;
    }

    public void serialize(i31 i31Var, SeasonInfo seasonInfo) {
        xv1.f(i31Var, "encoder");
        xv1.f(seasonInfo, "value");
        es3 descriptor2 = getDescriptor();
        i31Var.a();
        SeasonInfo.write$Self$app_release(seasonInfo, null, descriptor2);
        throw null;
    }

    @Override // defpackage.wg1
    public e02[] typeParametersSerializers() {
        return q82.a;
    }
}
