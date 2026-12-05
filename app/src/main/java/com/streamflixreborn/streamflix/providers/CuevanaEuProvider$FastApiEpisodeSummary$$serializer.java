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
public final class CuevanaEuProvider$FastApiEpisodeSummary$$serializer implements wg1 {
    public static final CuevanaEuProvider$FastApiEpisodeSummary$$serializer INSTANCE;
    private static final /* synthetic */ r73 descriptor;

    static {
        CuevanaEuProvider$FastApiEpisodeSummary$$serializer cuevanaEuProvider$FastApiEpisodeSummary$$serializer = new CuevanaEuProvider$FastApiEpisodeSummary$$serializer();
        INSTANCE = cuevanaEuProvider$FastApiEpisodeSummary$$serializer;
        r73 r73Var = new r73("com.streamflixreborn.streamflix.providers.CuevanaEuProvider.FastApiEpisodeSummary", cuevanaEuProvider$FastApiEpisodeSummary$$serializer, 14);
        r73Var.j("_id", false);
        r73Var.j("title", false);
        r73Var.j("date", true);
        r73Var.j("slug", false);
        r73Var.j("type", false);
        r73Var.j("episode_type", true);
        r73Var.j("overview", true);
        r73Var.j("runtime", true);
        r73Var.j("show_id", true);
        r73Var.j("still_path", true);
        r73Var.j("vote_average", true);
        r73Var.j("vote_count", true);
        r73Var.j("season_number", false);
        r73Var.j("episode_number", false);
        descriptor = r73Var;
    }

    private CuevanaEuProvider$FastApiEpisodeSummary$$serializer() {
    }

    @Override // defpackage.wg1
    public e02[] childSerializers() {
        w14 w14Var = w14.a;
        e02 e02VarA = o46.a(w14Var);
        e02 e02VarA2 = o46.a(w14Var);
        e02 e02VarA3 = o46.a(w14Var);
        e02 e02VarA4 = o46.a(w14Var);
        e02 e02VarA5 = o46.a(w14Var);
        e02 e02VarA6 = o46.a(w14Var);
        e02 e02VarA7 = o46.a(w14Var);
        e02 e02VarA8 = o46.a(w14Var);
        nv1 nv1Var = nv1.a;
        return new e02[]{nv1Var, w14Var, e02VarA, w14Var, w14Var, e02VarA2, e02VarA3, e02VarA4, e02VarA5, e02VarA6, e02VarA7, e02VarA8, nv1Var, nv1Var};
    }

    @Override // defpackage.e02
    public CuevanaEuProvider.FastApiEpisodeSummary deserialize(zn0 zn0Var) {
        xv1.f(zn0Var, "decoder");
        es3 descriptor2 = getDescriptor();
        hf0 hf0VarS = zn0Var.s(descriptor2);
        String str = null;
        String str2 = null;
        String str3 = null;
        String strJ = null;
        String str4 = null;
        String strJ2 = null;
        String strJ3 = null;
        String str5 = null;
        String str6 = null;
        String str7 = null;
        String str8 = null;
        int i = 0;
        boolean z = true;
        int iQ = 0;
        int iQ2 = 0;
        int iQ3 = 0;
        while (z) {
            int iE = hf0VarS.e(descriptor2);
            switch (iE) {
                case -1:
                    z = false;
                    continue;
                case 0:
                    iQ = hf0VarS.q(descriptor2, 0);
                    i |= 1;
                    break;
                case 1:
                    strJ = hf0VarS.j(descriptor2, 1);
                    i |= 2;
                    continue;
                case 2:
                    str4 = (String) hf0VarS.v(descriptor2, 2, w14.a, str4);
                    i |= 4;
                    break;
                case 3:
                    strJ2 = hf0VarS.j(descriptor2, 3);
                    i |= 8;
                    continue;
                case 4:
                    strJ3 = hf0VarS.j(descriptor2, 4);
                    i |= 16;
                    continue;
                case 5:
                    str5 = (String) hf0VarS.v(descriptor2, 5, w14.a, str5);
                    i |= 32;
                    break;
                case 6:
                    str6 = (String) hf0VarS.v(descriptor2, 6, w14.a, str6);
                    i |= 64;
                    break;
                case 7:
                    str7 = (String) hf0VarS.v(descriptor2, 7, w14.a, str7);
                    i |= 128;
                    break;
                case 8:
                    str8 = (String) hf0VarS.v(descriptor2, 8, w14.a, str8);
                    i |= 256;
                    break;
                case 9:
                    str = (String) hf0VarS.v(descriptor2, 9, w14.a, str);
                    i |= 512;
                    break;
                case 10:
                    str2 = (String) hf0VarS.v(descriptor2, 10, w14.a, str2);
                    i |= 1024;
                    break;
                case 11:
                    str3 = (String) hf0VarS.v(descriptor2, 11, w14.a, str3);
                    i |= 2048;
                    break;
                case 12:
                    iQ2 = hf0VarS.q(descriptor2, 12);
                    i |= 4096;
                    continue;
                case 13:
                    iQ3 = hf0VarS.q(descriptor2, 13);
                    i |= 8192;
                    continue;
                default:
                    throw new qy1(iE);
            }
            z = z;
        }
        hf0VarS.m(descriptor2);
        return new CuevanaEuProvider.FastApiEpisodeSummary(i, iQ, strJ, str4, strJ2, strJ3, str5, str6, str7, str8, str, str2, str3, iQ2, iQ3, (is3) null);
    }

    @Override // defpackage.e02
    public es3 getDescriptor() {
        return descriptor;
    }

    public void serialize(i31 i31Var, CuevanaEuProvider.FastApiEpisodeSummary fastApiEpisodeSummary) {
        xv1.f(i31Var, "encoder");
        xv1.f(fastApiEpisodeSummary, "value");
        es3 descriptor2 = getDescriptor();
        i31Var.a();
        CuevanaEuProvider.FastApiEpisodeSummary.write$Self$app_release(fastApiEpisodeSummary, null, descriptor2);
        throw null;
    }

    @Override // defpackage.wg1
    public e02[] typeParametersSerializers() {
        return q82.a;
    }
}
