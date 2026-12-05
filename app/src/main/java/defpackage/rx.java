package defpackage;

import java.io.InputStream;
import java.nio.channels.ReadableByteChannel;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public interface rx extends rx3, ReadableByteChannel {
    String A(Charset charset);

    uy C();

    boolean F(long j);

    String I();

    long N(hx hxVar);

    void O(long j);

    long R();

    InputStream S();

    hx b();

    uy g(long j);

    byte[] j();

    int l(kv2 kv2Var);

    String m();

    String o(long j);

    cg3 peek();

    byte readByte();

    int readInt();

    short readShort();

    void skip(long j);
}
