package defpackage;

import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public class io0 extends zh {
    public mc1 T;
    public final hg0 U = new hg0();
    public ByteBuffer V;
    public boolean W;
    public long X;
    public ByteBuffer Y;
    public final int Z;
    public final int a0;

    static {
        uc2.a("media3.decoder");
    }

    public io0(int i, int i2) {
        this.Z = i;
        this.a0 = i2;
    }

    public final void A() {
        ByteBuffer byteBuffer = this.V;
        if (byteBuffer != null) {
            byteBuffer.flip();
        }
        ByteBuffer byteBuffer2 = this.Y;
        if (byteBuffer2 != null) {
            byteBuffer2.flip();
        }
    }

    public void x() {
        this.S = 0;
        ByteBuffer byteBuffer = this.V;
        if (byteBuffer != null) {
            byteBuffer.clear();
        }
        ByteBuffer byteBuffer2 = this.Y;
        if (byteBuffer2 != null) {
            byteBuffer2.clear();
        }
        this.W = false;
    }

    public final ByteBuffer y(int i) {
        int i2 = this.Z;
        if (i2 == 1) {
            return ByteBuffer.allocate(i);
        }
        if (i2 == 2) {
            return ByteBuffer.allocateDirect(i);
        }
        ByteBuffer byteBuffer = this.V;
        throw new ho0("Buffer too small (" + (byteBuffer == null ? 0 : byteBuffer.capacity()) + " < " + i + ")");
    }

    public final void z(int i) {
        int i2 = i + this.a0;
        ByteBuffer byteBuffer = this.V;
        if (byteBuffer == null) {
            this.V = y(i2);
            return;
        }
        int iCapacity = byteBuffer.capacity();
        int iPosition = byteBuffer.position();
        int i3 = i2 + iPosition;
        if (iCapacity >= i3) {
            this.V = byteBuffer;
            return;
        }
        ByteBuffer byteBufferY = y(i3);
        byteBufferY.order(byteBuffer.order());
        if (iPosition > 0) {
            byteBuffer.flip();
            byteBufferY.put(byteBuffer);
        }
        this.V = byteBufferY;
    }
}
