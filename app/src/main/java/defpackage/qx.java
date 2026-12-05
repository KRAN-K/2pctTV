package defpackage;

import java.nio.channels.WritableByteChannel;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public interface qx extends kw3, WritableByteChannel {
    qx B(long j);

    qx P(long j);

    hx b();

    @Override // defpackage.kw3, java.io.Flushable
    void flush();

    qx u(int i, byte[] bArr);

    qx w(String str);

    qx write(byte[] bArr);

    qx writeByte(int i);

    qx writeInt(int i);

    qx writeShort(int i);

    qx y(uy uyVar);
}
