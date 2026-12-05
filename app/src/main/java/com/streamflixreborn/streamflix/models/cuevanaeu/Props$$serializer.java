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

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class Props$$serializer implements wg1 {
    public static final Props$$serializer INSTANCE;
    private static final /* synthetic */ r73 descriptor;

    static {
        Props$$serializer props$$serializer = new Props$$serializer();
        INSTANCE = props$$serializer;
        r73 r73Var = new r73("com.streamflixreborn.streamflix.models.cuevanaeu.Props", props$$serializer, 1);
        r73Var.j("pageProps", true);
        descriptor = r73Var;
    }

    private Props$$serializer() {
    }

    @Override // defpackage.wg1
    public e02[] childSerializers() {
        return new e02[]{o46.a(PageProps$$serializer.INSTANCE)};
    }

    @Override // defpackage.e02
    public Props deserialize(zn0 zn0Var) {
        xv1.f(zn0Var, "decoder");
        es3 descriptor2 = getDescriptor();
        hf0 hf0VarS = zn0Var.s(descriptor2);
        boolean z = true;
        int i = 0;
        PageProps pageProps = null;
        while (z) {
            int iE = hf0VarS.e(descriptor2);
            if (iE == -1) {
                z = false;
            } else {
                if (iE != 0) {
                    throw new qy1(iE);
                }
                pageProps = (PageProps) hf0VarS.v(descriptor2, 0, PageProps$$serializer.INSTANCE, pageProps);
                i = 1;
            }
        }
        hf0VarS.m(descriptor2);
        return new Props(i, pageProps, (is3) null);
    }

    @Override // defpackage.e02
    public es3 getDescriptor() {
        return descriptor;
    }

    public void serialize(i31 i31Var, Props props) {
        xv1.f(i31Var, "encoder");
        xv1.f(props, "value");
        es3 descriptor2 = getDescriptor();
        i31Var.a();
        Props.write$Self$app_release(props, null, descriptor2);
        throw null;
    }

    @Override // defpackage.wg1
    public e02[] typeParametersSerializers() {
        return q82.a;
    }
}
