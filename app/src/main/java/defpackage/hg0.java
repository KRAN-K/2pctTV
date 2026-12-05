package defpackage;

import android.media.MediaCodec;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class hg0 {
    public int a;
    public int b;
    public int c;
    public int d;
    public Object e;
    public Object f;
    public Object g;
    public Object h;
    public final Object i;
    public final Object j;

    public hg0(mv5 mv5Var) {
        this.e = i76.a(false);
        this.f = i76.a(true);
        this.g = new t14(2);
        this.h = new x65();
        this.i = df6.Z;
        this.j = new qk5(22, (byte) 0);
        this.a = 4;
        this.b = Integer.MAX_VALUE;
        this.d = 20;
        this.c = 8;
    }

    public hg0() {
        MediaCodec.CryptoInfo cryptoInfo = new MediaCodec.CryptoInfo();
        this.i = cryptoInfo;
        this.j = lw4.a >= 24 ? new rt0(cryptoInfo) : null;
    }
}
