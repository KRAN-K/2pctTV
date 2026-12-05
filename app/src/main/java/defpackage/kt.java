package defpackage;

import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class kt extends io0 {
    public long b0;
    public int c0;
    public int d0;

    public final boolean B(io0 io0Var) {
        ByteBuffer byteBuffer;
        r26.c(!io0Var.c(1073741824));
        r26.c(!io0Var.c(268435456));
        r26.c(!io0Var.c(4));
        if (C()) {
            if (this.c0 >= this.d0) {
                return false;
            }
            ByteBuffer byteBuffer2 = io0Var.V;
            if (byteBuffer2 != null && (byteBuffer = this.V) != null) {
                if (byteBuffer2.remaining() + byteBuffer.position() > 3072000) {
                    return false;
                }
            }
        }
        int i = this.c0;
        this.c0 = i + 1;
        if (i == 0) {
            this.X = io0Var.X;
            if (io0Var.c(1)) {
                this.S = 1;
            }
        }
        ByteBuffer byteBuffer3 = io0Var.V;
        if (byteBuffer3 != null) {
            z(byteBuffer3.remaining());
            this.V.put(byteBuffer3);
        }
        this.b0 = io0Var.X;
        return true;
    }

    public final boolean C() {
        return this.c0 > 0;
    }

    @Override // defpackage.io0
    public final void x() {
        super.x();
        this.c0 = 0;
    }
}
