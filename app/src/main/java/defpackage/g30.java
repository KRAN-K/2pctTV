package defpackage;

import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class g30 extends ms {
    public final io0 i0;
    public final jx2 j0;
    public long k0;
    public f30 l0;
    public long m0;

    public g30() {
        super(6);
        this.i0 = new io0(1, 0);
        this.j0 = new jx2();
    }

    @Override // defpackage.ms
    public final int B(mc1 mc1Var) {
        return "application/x-camera-motion".equals(mc1Var.m) ? ms.a(4, 0, 0, 0) : ms.a(0, 0, 0, 0);
    }

    @Override // defpackage.ms, defpackage.g73
    public final void c(int i, Object obj) {
        if (i == 8) {
            this.l0 = (f30) obj;
        }
    }

    @Override // defpackage.ms
    public final String g() {
        return "CameraMotionRenderer";
    }

    @Override // defpackage.ms
    public final boolean i() {
        return h();
    }

    @Override // defpackage.ms
    public final boolean n() {
        return true;
    }

    @Override // defpackage.ms
    public final void o() {
        f30 f30Var = this.l0;
        if (f30Var != null) {
            f30Var.a();
        }
    }

    @Override // defpackage.ms
    public final void q(long j, boolean z) {
        this.m0 = Long.MIN_VALUE;
        f30 f30Var = this.l0;
        if (f30Var != null) {
            f30Var.a();
        }
    }

    @Override // defpackage.ms
    public final void v(mc1[] mc1VarArr, long j, long j2) {
        this.k0 = j2;
    }

    @Override // defpackage.ms
    public final void x(long j, long j2) {
        float[] fArr;
        while (!h() && this.m0 < 100000 + j) {
            io0 io0Var = this.i0;
            io0Var.x();
            rt0 rt0Var = this.T;
            rt0Var.p();
            if (w(rt0Var, io0Var, 0) != -4 || io0Var.c(4)) {
                return;
            }
            long j3 = io0Var.X;
            this.m0 = j3;
            boolean z = j3 < this.c0;
            if (this.l0 != null && !z) {
                io0Var.A();
                ByteBuffer byteBuffer = io0Var.V;
                int i = lw4.a;
                if (byteBuffer.remaining() != 16) {
                    fArr = null;
                } else {
                    byte[] bArrArray = byteBuffer.array();
                    int iLimit = byteBuffer.limit();
                    jx2 jx2Var = this.j0;
                    jx2Var.E(iLimit, bArrArray);
                    jx2Var.G(byteBuffer.arrayOffset() + 4);
                    float[] fArr2 = new float[3];
                    for (int i2 = 0; i2 < 3; i2++) {
                        fArr2[i2] = Float.intBitsToFloat(jx2Var.i());
                    }
                    fArr = fArr2;
                }
                if (fArr != null) {
                    this.l0.b(fArr, this.m0 - this.k0);
                }
            }
        }
    }
}
