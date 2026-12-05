package com.streamflixreborn.streamflix.models.sololatino;

import defpackage.e02;
import defpackage.es3;
import defpackage.hf0;
import defpackage.i31;
import defpackage.nv1;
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
public final class Item$$serializer implements wg1 {
    public static final Item$$serializer INSTANCE;
    private static final /* synthetic */ r73 descriptor;

    static {
        Item$$serializer item$$serializer = new Item$$serializer();
        INSTANCE = item$$serializer;
        r73 r73Var = new r73("com.streamflixreborn.streamflix.models.sololatino.Item", item$$serializer, 3);
        r73Var.j("file_id", false);
        r73Var.j("video_language", false);
        r73Var.j("sortedEmbeds", false);
        descriptor = r73Var;
    }

    private Item$$serializer() {
    }

    @Override // defpackage.wg1
    public e02[] childSerializers() {
        return new e02[]{nv1.a, w14.a, Item.$childSerializers[2]};
    }

    @Override // defpackage.e02
    public Item deserialize(zn0 zn0Var) {
        xv1.f(zn0Var, "decoder");
        es3 descriptor2 = getDescriptor();
        hf0 hf0VarS = zn0Var.s(descriptor2);
        e02[] e02VarArr = Item.$childSerializers;
        int i = 0;
        int iQ = 0;
        String strJ = null;
        List list = null;
        boolean z = true;
        while (z) {
            int iE = hf0VarS.e(descriptor2);
            if (iE == -1) {
                z = false;
            } else if (iE == 0) {
                iQ = hf0VarS.q(descriptor2, 0);
                i |= 1;
            } else if (iE == 1) {
                strJ = hf0VarS.j(descriptor2, 1);
                i |= 2;
            } else {
                if (iE != 2) {
                    throw new qy1(iE);
                }
                list = (List) hf0VarS.p(descriptor2, 2, e02VarArr[2], list);
                i |= 4;
            }
        }
        hf0VarS.m(descriptor2);
        return new Item(i, iQ, strJ, list, null);
    }

    @Override // defpackage.e02
    public es3 getDescriptor() {
        return descriptor;
    }

    public void serialize(i31 i31Var, Item item) {
        xv1.f(i31Var, "encoder");
        xv1.f(item, "value");
        es3 descriptor2 = getDescriptor();
        i31Var.a();
        Item.write$Self$app_release(item, null, descriptor2);
        throw null;
    }

    @Override // defpackage.wg1
    public e02[] typeParametersSerializers() {
        return q82.a;
    }
}
