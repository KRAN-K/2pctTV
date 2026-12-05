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
import defpackage.w14;
import defpackage.wg1;
import defpackage.xv1;
import defpackage.zn0;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class EpisodeItem$$serializer implements wg1 {
    public static final EpisodeItem$$serializer INSTANCE;
    private static final /* synthetic */ r73 descriptor;

    static {
        EpisodeItem$$serializer episodeItem$$serializer = new EpisodeItem$$serializer();
        INSTANCE = episodeItem$$serializer;
        r73 r73Var = new r73("com.streamflixreborn.streamflix.models.cuevanaeu.EpisodeItem", episodeItem$$serializer, 5);
        r73Var.j("title", true);
        r73Var.j("number", true);
        r73Var.j("releaseDate", true);
        r73Var.j("image", true);
        r73Var.j("slug", true);
        descriptor = r73Var;
    }

    private EpisodeItem$$serializer() {
    }

    @Override // defpackage.wg1
    public e02[] childSerializers() {
        w14 w14Var = w14.a;
        return new e02[]{o46.a(w14Var), o46.a(nv1.a), o46.a(w14Var), o46.a(w14Var), o46.a(Slug$$serializer.INSTANCE)};
    }

    @Override // defpackage.e02
    public EpisodeItem deserialize(zn0 zn0Var) {
        xv1.f(zn0Var, "decoder");
        es3 descriptor2 = getDescriptor();
        hf0 hf0VarS = zn0Var.s(descriptor2);
        int i = 0;
        String str = null;
        Integer num = null;
        String str2 = null;
        String str3 = null;
        Slug slug = null;
        boolean z = true;
        while (z) {
            int iE = hf0VarS.e(descriptor2);
            if (iE == -1) {
                z = false;
            } else if (iE == 0) {
                str = (String) hf0VarS.v(descriptor2, 0, w14.a, str);
                i |= 1;
            } else if (iE == 1) {
                num = (Integer) hf0VarS.v(descriptor2, 1, nv1.a, num);
                i |= 2;
            } else if (iE == 2) {
                str2 = (String) hf0VarS.v(descriptor2, 2, w14.a, str2);
                i |= 4;
            } else if (iE == 3) {
                str3 = (String) hf0VarS.v(descriptor2, 3, w14.a, str3);
                i |= 8;
            } else {
                if (iE != 4) {
                    throw new qy1(iE);
                }
                slug = (Slug) hf0VarS.v(descriptor2, 4, Slug$$serializer.INSTANCE, slug);
                i |= 16;
            }
        }
        hf0VarS.m(descriptor2);
        return new EpisodeItem(i, str, num, str2, str3, slug, (is3) null);
    }

    @Override // defpackage.e02
    public es3 getDescriptor() {
        return descriptor;
    }

    public void serialize(i31 i31Var, EpisodeItem episodeItem) {
        xv1.f(i31Var, "encoder");
        xv1.f(episodeItem, "value");
        es3 descriptor2 = getDescriptor();
        i31Var.a();
        EpisodeItem.write$Self$app_release(episodeItem, null, descriptor2);
        throw null;
    }

    @Override // defpackage.wg1
    public e02[] typeParametersSerializers() {
        return q82.a;
    }
}
