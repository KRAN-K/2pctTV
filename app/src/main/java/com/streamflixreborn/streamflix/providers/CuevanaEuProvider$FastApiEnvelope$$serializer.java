package com.streamflixreborn.streamflix.providers;

import defpackage.e02;
import defpackage.es3;
import defpackage.hf0;
import defpackage.i31;
import defpackage.is3;
import defpackage.o46;
import defpackage.qy1;
import defpackage.r73;
import defpackage.vu;
import defpackage.w14;
import defpackage.wg1;
import defpackage.xv1;
import defpackage.zn0;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class CuevanaEuProvider$FastApiEnvelope$$serializer<T> implements wg1 {
    private final /* synthetic */ r73 descriptor;
    private final /* synthetic */ e02 typeSerial0;

    private CuevanaEuProvider$FastApiEnvelope$$serializer() {
        r73 r73Var = new r73("com.streamflixreborn.streamflix.providers.CuevanaEuProvider.FastApiEnvelope", this, 3);
        r73Var.j("error", true);
        r73Var.j("message", true);
        r73Var.j("data", true);
        this.descriptor = r73Var;
    }

    private final e02 getTypeSerial0() {
        return this.typeSerial0;
    }

    @Override // defpackage.wg1
    public e02[] childSerializers() {
        return new e02[]{vu.a, o46.a(w14.a), o46.a(this.typeSerial0)};
    }

    @Override // defpackage.e02
    public CuevanaEuProvider.FastApiEnvelope<T> deserialize(zn0 zn0Var) {
        xv1.f(zn0Var, "decoder");
        es3 descriptor = getDescriptor();
        hf0 hf0VarS = zn0Var.s(descriptor);
        int i = 0;
        boolean zX = false;
        String str = null;
        Object objV = null;
        boolean z = true;
        while (z) {
            int iE = hf0VarS.e(descriptor);
            if (iE == -1) {
                z = false;
            } else if (iE == 0) {
                zX = hf0VarS.x(descriptor, 0);
                i |= 1;
            } else if (iE == 1) {
                str = (String) hf0VarS.v(descriptor, 1, w14.a, str);
                i |= 2;
            } else {
                if (iE != 2) {
                    throw new qy1(iE);
                }
                objV = hf0VarS.v(descriptor, 2, this.typeSerial0, objV);
                i |= 4;
            }
        }
        hf0VarS.m(descriptor);
        return new CuevanaEuProvider.FastApiEnvelope<>(i, zX, str, objV, (is3) null);
    }

    @Override // defpackage.e02
    public es3 getDescriptor() {
        return this.descriptor;
    }

    public void serialize(i31 i31Var, CuevanaEuProvider.FastApiEnvelope<T> fastApiEnvelope) {
        xv1.f(i31Var, "encoder");
        xv1.f(fastApiEnvelope, "value");
        es3 descriptor = getDescriptor();
        i31Var.a();
        CuevanaEuProvider.FastApiEnvelope.write$Self$app_release(fastApiEnvelope, null, descriptor, this.typeSerial0);
        throw null;
    }

    @Override // defpackage.wg1
    public e02[] typeParametersSerializers() {
        return new e02[]{this.typeSerial0};
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ CuevanaEuProvider$FastApiEnvelope$$serializer(e02 e02Var) {
        this();
        xv1.f(e02Var, "typeSerial0");
        this.typeSerial0 = e02Var;
    }
}
