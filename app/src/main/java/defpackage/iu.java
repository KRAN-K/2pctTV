package defpackage;

import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class iu extends xv3 implements d34 {
    public final /* synthetic */ int o = 0;
    public final Object p;

    public iu(String str, q34 q34Var) {
        super(new k34[2], new m34[2]);
        int i = this.g;
        io0[] io0VarArr = this.e;
        r26.g(i == io0VarArr.length);
        for (io0 io0Var : io0VarArr) {
            io0Var.z(1024);
        }
        this.p = q34Var;
    }

    @Override // defpackage.xv3
    public final io0 f() {
        switch (this.o) {
            case 0:
                return new io0(1, 0);
            default:
                return new k34();
        }
    }

    @Override // defpackage.xv3
    public final jo0 g() {
        switch (this.o) {
            case 0:
                return new hu(this);
            default:
                return new yv3(this);
        }
    }

    @Override // defpackage.xv3
    public final go0 h(Throwable th) {
        switch (this.o) {
            case 0:
                return new os1("Unexpected decode error", th);
            default:
                return new e34("Unexpected decode error", th);
        }
    }

    @Override // defpackage.xv3
    public final go0 i(io0 io0Var, jo0 jo0Var, boolean z) {
        switch (this.o) {
            case 0:
                hu huVar = (hu) jo0Var;
                try {
                    ByteBuffer byteBuffer = io0Var.V;
                    byteBuffer.getClass();
                    r26.g(byteBuffer.hasArray());
                    r26.c(byteBuffer.arrayOffset() == 0);
                    i2 i2Var = (i2) this.p;
                    byte[] bArrArray = byteBuffer.array();
                    int iRemaining = byteBuffer.remaining();
                    i2Var.getClass();
                    huVar.W = i2.a(iRemaining, bArrArray);
                    huVar.T = io0Var.X;
                    return null;
                } catch (os1 e) {
                    return e;
                }
            default:
                k34 k34Var = (k34) io0Var;
                m34 m34Var = (m34) jo0Var;
                try {
                    ByteBuffer byteBuffer2 = k34Var.V;
                    byteBuffer2.getClass();
                    byte[] bArrArray2 = byteBuffer2.array();
                    int iLimit = byteBuffer2.limit();
                    q34 q34Var = (q34) this.p;
                    if (z) {
                        q34Var.reset();
                    }
                    x24 x24VarH = q34Var.h(0, bArrArray2, iLimit);
                    long j = k34Var.X;
                    long j2 = k34Var.b0;
                    m34Var.T = j;
                    m34Var.W = x24VarH;
                    if (j2 != Long.MAX_VALUE) {
                        j = j2;
                    }
                    m34Var.X = j;
                    m34Var.V = false;
                    return null;
                } catch (e34 e2) {
                    return e2;
                }
        }
    }

    public iu(i2 i2Var) {
        super(new io0[1], new hu[1]);
        this.p = i2Var;
    }

    @Override // defpackage.d34
    public void b(long j) {
    }
}
