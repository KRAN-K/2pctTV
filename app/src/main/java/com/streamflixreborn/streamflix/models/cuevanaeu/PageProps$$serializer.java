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
public final class PageProps$$serializer implements wg1 {
    public static final PageProps$$serializer INSTANCE;
    private static final /* synthetic */ r73 descriptor;

    static {
        PageProps$$serializer pageProps$$serializer = new PageProps$$serializer();
        INSTANCE = pageProps$$serializer;
        r73 r73Var = new r73("com.streamflixreborn.streamflix.models.cuevanaeu.PageProps", pageProps$$serializer, 4);
        r73Var.j("movies", true);
        r73Var.j("thisMovie", true);
        r73Var.j("thisSerie", true);
        r73Var.j("episode", true);
        descriptor = r73Var;
    }

    private PageProps$$serializer() {
    }

    @Override // defpackage.wg1
    public e02[] childSerializers() {
        e02 e02VarA = o46.a(PageProps.$childSerializers[0]);
        MediaItem$$serializer mediaItem$$serializer = MediaItem$$serializer.INSTANCE;
        return new e02[]{e02VarA, o46.a(mediaItem$$serializer), o46.a(mediaItem$$serializer), o46.a(EpisodeInfo$$serializer.INSTANCE)};
    }

    @Override // defpackage.e02
    public PageProps deserialize(zn0 zn0Var) {
        xv1.f(zn0Var, "decoder");
        es3 descriptor2 = getDescriptor();
        hf0 hf0VarS = zn0Var.s(descriptor2);
        e02[] e02VarArr = PageProps.$childSerializers;
        int i = 0;
        ArrayList arrayList = null;
        MediaItem mediaItem = null;
        MediaItem mediaItem2 = null;
        EpisodeInfo episodeInfo = null;
        boolean z = true;
        while (z) {
            int iE = hf0VarS.e(descriptor2);
            if (iE == -1) {
                z = false;
            } else if (iE == 0) {
                arrayList = (ArrayList) hf0VarS.v(descriptor2, 0, e02VarArr[0], arrayList);
                i |= 1;
            } else if (iE == 1) {
                mediaItem = (MediaItem) hf0VarS.v(descriptor2, 1, MediaItem$$serializer.INSTANCE, mediaItem);
                i |= 2;
            } else if (iE == 2) {
                mediaItem2 = (MediaItem) hf0VarS.v(descriptor2, 2, MediaItem$$serializer.INSTANCE, mediaItem2);
                i |= 4;
            } else {
                if (iE != 3) {
                    throw new qy1(iE);
                }
                episodeInfo = (EpisodeInfo) hf0VarS.v(descriptor2, 3, EpisodeInfo$$serializer.INSTANCE, episodeInfo);
                i |= 8;
            }
        }
        hf0VarS.m(descriptor2);
        return new PageProps(i, arrayList, mediaItem, mediaItem2, episodeInfo, (is3) null);
    }

    @Override // defpackage.e02
    public es3 getDescriptor() {
        return descriptor;
    }

    public void serialize(i31 i31Var, PageProps pageProps) {
        xv1.f(i31Var, "encoder");
        xv1.f(pageProps, "value");
        es3 descriptor2 = getDescriptor();
        i31Var.a();
        PageProps.write$Self$app_release(pageProps, null, descriptor2);
        throw null;
    }

    @Override // defpackage.wg1
    public e02[] typeParametersSerializers() {
        return q82.a;
    }
}
