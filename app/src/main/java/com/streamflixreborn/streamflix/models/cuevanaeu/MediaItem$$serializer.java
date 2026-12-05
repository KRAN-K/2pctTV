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
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class MediaItem$$serializer implements wg1 {
    public static final MediaItem$$serializer INSTANCE;
    private static final /* synthetic */ r73 descriptor;

    static {
        MediaItem$$serializer mediaItem$$serializer = new MediaItem$$serializer();
        INSTANCE = mediaItem$$serializer;
        r73 r73Var = new r73("com.streamflixreborn.streamflix.models.cuevanaeu.MediaItem", mediaItem$$serializer, 11);
        r73Var.j("titles", true);
        r73Var.j("images", true);
        r73Var.j("overview", true);
        r73Var.j("releaseDate", true);
        r73Var.j("genres", true);
        r73Var.j("cast", true);
        r73Var.j("videos", true);
        r73Var.j("seasons", true);
        r73Var.j("slug", true);
        r73Var.j("url", true);
        r73Var.j("rate", true);
        descriptor = r73Var;
    }

    private MediaItem$$serializer() {
    }

    @Override // defpackage.wg1
    public e02[] childSerializers() {
        e02[] e02VarArr = MediaItem.$childSerializers;
        e02 e02VarA = o46.a(Titles$$serializer.INSTANCE);
        e02 e02VarA2 = o46.a(Images$$serializer.INSTANCE);
        w14 w14Var = w14.a;
        return new e02[]{e02VarA, e02VarA2, o46.a(w14Var), o46.a(w14Var), o46.a(e02VarArr[4]), o46.a(Cast$$serializer.INSTANCE), o46.a(Videos$$serializer.INSTANCE), o46.a(e02VarArr[7]), o46.a(Slug$$serializer.INSTANCE), o46.a(Url$$serializer.INSTANCE), o46.a(Rate$$serializer.INSTANCE)};
    }

    @Override // defpackage.e02
    public MediaItem deserialize(zn0 zn0Var) {
        e02[] e02VarArr;
        xv1.f(zn0Var, "decoder");
        es3 descriptor2 = getDescriptor();
        hf0 hf0VarS = zn0Var.s(descriptor2);
        e02[] e02VarArr2 = MediaItem.$childSerializers;
        Slug slug = null;
        Url url = null;
        Rate rate = null;
        Titles titles = null;
        Images images = null;
        String str = null;
        String str2 = null;
        ArrayList arrayList = null;
        Cast cast = null;
        Videos videos = null;
        ArrayList arrayList2 = null;
        int i = 0;
        boolean z = true;
        while (z) {
            int iE = hf0VarS.e(descriptor2);
            switch (iE) {
                case -1:
                    z = false;
                    continue;
                case 0:
                    e02VarArr = e02VarArr2;
                    titles = (Titles) hf0VarS.v(descriptor2, 0, Titles$$serializer.INSTANCE, titles);
                    i |= 1;
                    break;
                case 1:
                    e02VarArr = e02VarArr2;
                    images = (Images) hf0VarS.v(descriptor2, 1, Images$$serializer.INSTANCE, images);
                    i |= 2;
                    break;
                case 2:
                    e02VarArr = e02VarArr2;
                    str = (String) hf0VarS.v(descriptor2, 2, w14.a, str);
                    i |= 4;
                    break;
                case 3:
                    e02VarArr = e02VarArr2;
                    str2 = (String) hf0VarS.v(descriptor2, 3, w14.a, str2);
                    i |= 8;
                    break;
                case 4:
                    e02VarArr = e02VarArr2;
                    arrayList = (ArrayList) hf0VarS.v(descriptor2, 4, e02VarArr[4], arrayList);
                    i |= 16;
                    break;
                case 5:
                    e02VarArr = e02VarArr2;
                    cast = (Cast) hf0VarS.v(descriptor2, 5, Cast$$serializer.INSTANCE, cast);
                    i |= 32;
                    break;
                case 6:
                    e02VarArr = e02VarArr2;
                    videos = (Videos) hf0VarS.v(descriptor2, 6, Videos$$serializer.INSTANCE, videos);
                    i |= 64;
                    break;
                case 7:
                    e02VarArr = e02VarArr2;
                    arrayList2 = (ArrayList) hf0VarS.v(descriptor2, 7, e02VarArr[7], arrayList2);
                    i |= 128;
                    break;
                case 8:
                    e02VarArr = e02VarArr2;
                    slug = (Slug) hf0VarS.v(descriptor2, 8, Slug$$serializer.INSTANCE, slug);
                    i |= 256;
                    break;
                case 9:
                    e02VarArr = e02VarArr2;
                    url = (Url) hf0VarS.v(descriptor2, 9, Url$$serializer.INSTANCE, url);
                    i |= 512;
                    break;
                case 10:
                    e02VarArr = e02VarArr2;
                    rate = (Rate) hf0VarS.v(descriptor2, 10, Rate$$serializer.INSTANCE, rate);
                    i |= 1024;
                    break;
                default:
                    throw new qy1(iE);
            }
            e02VarArr2 = e02VarArr;
        }
        hf0VarS.m(descriptor2);
        return new MediaItem(i, titles, images, str, str2, arrayList, cast, videos, arrayList2, slug, url, rate, (is3) null);
    }

    @Override // defpackage.e02
    public es3 getDescriptor() {
        return descriptor;
    }

    public void serialize(i31 i31Var, MediaItem mediaItem) {
        xv1.f(i31Var, "encoder");
        xv1.f(mediaItem, "value");
        es3 descriptor2 = getDescriptor();
        i31Var.a();
        MediaItem.write$Self$app_release(mediaItem, null, descriptor2);
        throw null;
    }

    @Override // defpackage.wg1
    public e02[] typeParametersSerializers() {
        return q82.a;
    }
}
