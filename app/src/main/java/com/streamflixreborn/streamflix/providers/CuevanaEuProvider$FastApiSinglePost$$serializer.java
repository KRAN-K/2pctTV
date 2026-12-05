package com.streamflixreborn.streamflix.providers;

import com.google.crypto.tink.subtle.Base64;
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
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class CuevanaEuProvider$FastApiSinglePost$$serializer implements wg1 {
    public static final CuevanaEuProvider$FastApiSinglePost$$serializer INSTANCE;
    private static final /* synthetic */ r73 descriptor;

    static {
        CuevanaEuProvider$FastApiSinglePost$$serializer cuevanaEuProvider$FastApiSinglePost$$serializer = new CuevanaEuProvider$FastApiSinglePost$$serializer();
        INSTANCE = cuevanaEuProvider$FastApiSinglePost$$serializer;
        r73 r73Var = new r73("com.streamflixreborn.streamflix.providers.CuevanaEuProvider.FastApiSinglePost", cuevanaEuProvider$FastApiSinglePost$$serializer, 22);
        r73Var.j("_id", false);
        r73Var.j("title", false);
        r73Var.j("overview", true);
        r73Var.j("slug", false);
        r73Var.j("images", true);
        r73Var.j("trailer", true);
        r73Var.j("rating", true);
        r73Var.j("community_rating", true);
        r73Var.j("community_vote_count", true);
        r73Var.j("genres", true);
        r73Var.j("quality", true);
        r73Var.j("years", true);
        r73Var.j("type", false);
        r73Var.j("release_date", true);
        r73Var.j("last_update", true);
        r73Var.j("vote_count", true);
        r73Var.j("runtime", true);
        r73Var.j("original_title", true);
        r73Var.j("gallery", true);
        r73Var.j("poster", true);
        r73Var.j("backdrop", true);
        r73Var.j("tagline", true);
        descriptor = r73Var;
    }

    private CuevanaEuProvider$FastApiSinglePost$$serializer() {
    }

    @Override // defpackage.wg1
    public e02[] childSerializers() {
        e02[] e02VarArr = CuevanaEuProvider.FastApiSinglePost.$childSerializers;
        nv1 nv1Var = nv1.a;
        w14 w14Var = w14.a;
        return new e02[]{nv1Var, w14Var, o46.a(w14Var), w14Var, o46.a(CuevanaEuProvider$FastApiImages$$serializer.INSTANCE), o46.a(w14Var), o46.a(w14Var), o46.a(w14Var), o46.a(nv1Var), e02VarArr[9], e02VarArr[10], e02VarArr[11], w14Var, o46.a(w14Var), o46.a(w14Var), o46.a(w14Var), o46.a(w14Var), o46.a(w14Var), o46.a(w14Var), o46.a(w14Var), o46.a(w14Var), o46.a(w14Var)};
    }

    @Override // defpackage.e02
    public CuevanaEuProvider.FastApiSinglePost deserialize(zn0 zn0Var) {
        int i;
        xv1.f(zn0Var, "decoder");
        es3 descriptor2 = getDescriptor();
        hf0 hf0VarS = zn0Var.s(descriptor2);
        e02[] e02VarArr = CuevanaEuProvider.FastApiSinglePost.$childSerializers;
        Integer num = null;
        String str = null;
        String str2 = null;
        String str3 = null;
        List list = null;
        List list2 = null;
        List list3 = null;
        String str4 = null;
        String str5 = null;
        String str6 = null;
        String str7 = null;
        String str8 = null;
        String str9 = null;
        String strJ = null;
        String strJ2 = null;
        String strJ3 = null;
        String str10 = null;
        CuevanaEuProvider.FastApiImages fastApiImages = null;
        String str11 = null;
        String str12 = null;
        String str13 = null;
        int i2 = 0;
        boolean z = true;
        int iQ = 0;
        while (z) {
            Integer num2 = num;
            int iE = hf0VarS.e(descriptor2);
            switch (iE) {
                case -1:
                    z = false;
                    num = num2;
                    list = list;
                    str = str;
                    break;
                case 0:
                    iQ = hf0VarS.q(descriptor2, 0);
                    i2 |= 1;
                    num = num2;
                    list = list;
                    str = str;
                    break;
                case 1:
                    strJ = hf0VarS.j(descriptor2, 1);
                    i2 |= 2;
                    num = num2;
                    str = str;
                    break;
                case 2:
                    str10 = (String) hf0VarS.v(descriptor2, 2, w14.a, str10);
                    i2 |= 4;
                    num = num2;
                    list = list;
                    str = str;
                    break;
                case 3:
                    strJ2 = hf0VarS.j(descriptor2, 3);
                    i2 |= 8;
                    num = num2;
                    str = str;
                    break;
                case 4:
                    fastApiImages = (CuevanaEuProvider.FastApiImages) hf0VarS.v(descriptor2, 4, CuevanaEuProvider$FastApiImages$$serializer.INSTANCE, fastApiImages);
                    i2 |= 16;
                    num = num2;
                    list = list;
                    str = str;
                    break;
                case 5:
                    str11 = (String) hf0VarS.v(descriptor2, 5, w14.a, str11);
                    i2 |= 32;
                    num = num2;
                    list = list;
                    str = str;
                    break;
                case 6:
                    str12 = (String) hf0VarS.v(descriptor2, 6, w14.a, str12);
                    i2 |= 64;
                    num = num2;
                    list = list;
                    str = str;
                    break;
                case 7:
                    str13 = (String) hf0VarS.v(descriptor2, 7, w14.a, str13);
                    i2 |= 128;
                    num = num2;
                    list = list;
                    str = str;
                    break;
                case 8:
                    str = str;
                    list = list;
                    num = (Integer) hf0VarS.v(descriptor2, 8, nv1.a, num2);
                    i2 |= 256;
                    list = list;
                    str = str;
                    break;
                case 9:
                    list = (List) hf0VarS.p(descriptor2, 9, e02VarArr[9], list);
                    i2 |= 512;
                    num = num2;
                    str = str;
                    break;
                case 10:
                    list = list;
                    list2 = (List) hf0VarS.p(descriptor2, 10, e02VarArr[10], list2);
                    i2 |= 1024;
                    num = num2;
                    list = list;
                    break;
                case 11:
                    list = list;
                    list3 = (List) hf0VarS.p(descriptor2, 11, e02VarArr[11], list3);
                    i2 |= 2048;
                    num = num2;
                    list = list;
                    break;
                case 12:
                    strJ3 = hf0VarS.j(descriptor2, 12);
                    i2 |= 4096;
                    num = num2;
                    break;
                case 13:
                    list = list;
                    str3 = (String) hf0VarS.v(descriptor2, 13, w14.a, str3);
                    i2 |= 8192;
                    num = num2;
                    list = list;
                    break;
                case 14:
                    list = list;
                    str2 = (String) hf0VarS.v(descriptor2, 14, w14.a, str2);
                    i2 |= 16384;
                    num = num2;
                    list = list;
                    break;
                case 15:
                    str = (String) hf0VarS.v(descriptor2, 15, w14.a, str);
                    i = 32768;
                    i2 |= i;
                    num = num2;
                    list = list;
                    break;
                case 16:
                    str4 = (String) hf0VarS.v(descriptor2, 16, w14.a, str4);
                    i = 65536;
                    i2 |= i;
                    num = num2;
                    list = list;
                    break;
                case 17:
                    str6 = (String) hf0VarS.v(descriptor2, 17, w14.a, str6);
                    i = 131072;
                    i2 |= i;
                    num = num2;
                    list = list;
                    break;
                case 18:
                    str5 = (String) hf0VarS.v(descriptor2, 18, w14.a, str5);
                    i = 262144;
                    i2 |= i;
                    num = num2;
                    list = list;
                    break;
                case Base64.Encoder.LINE_GROUPS /* 19 */:
                    str7 = (String) hf0VarS.v(descriptor2, 19, w14.a, str7);
                    i = 524288;
                    i2 |= i;
                    num = num2;
                    list = list;
                    break;
                case 20:
                    str8 = (String) hf0VarS.v(descriptor2, 20, w14.a, str8);
                    i = 1048576;
                    i2 |= i;
                    num = num2;
                    list = list;
                    break;
                case 21:
                    str9 = (String) hf0VarS.v(descriptor2, 21, w14.a, str9);
                    i = 2097152;
                    i2 |= i;
                    num = num2;
                    list = list;
                    break;
                default:
                    throw new qy1(iE);
            }
        }
        String str14 = str;
        String str15 = str10;
        hf0VarS.m(descriptor2);
        String str16 = str6;
        String str17 = strJ2;
        List list4 = list3;
        String str18 = str9;
        String str19 = str12;
        String str20 = str4;
        return new CuevanaEuProvider.FastApiSinglePost(i2, iQ, strJ, str15, str17, fastApiImages, str11, str19, str13, num, list, list2, list4, strJ3, str3, str2, str14, str20, str16, str5, str7, str8, str18, (is3) null);
    }

    @Override // defpackage.e02
    public es3 getDescriptor() {
        return descriptor;
    }

    public void serialize(i31 i31Var, CuevanaEuProvider.FastApiSinglePost fastApiSinglePost) {
        xv1.f(i31Var, "encoder");
        xv1.f(fastApiSinglePost, "value");
        es3 descriptor2 = getDescriptor();
        i31Var.a();
        CuevanaEuProvider.FastApiSinglePost.write$Self$app_release(fastApiSinglePost, null, descriptor2);
        throw null;
    }

    @Override // defpackage.wg1
    public e02[] typeParametersSerializers() {
        return q82.a;
    }
}
