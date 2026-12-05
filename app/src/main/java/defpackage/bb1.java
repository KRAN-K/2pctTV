package defpackage;

import java.util.Collections;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class bb1 {
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;
    public final int h;
    public final int i;
    public final long j;
    public final sp5 k;
    public final zk2 l;

    public bb1(byte[] bArr, int i) {
        j70 j70Var = new j70(bArr, bArr.length);
        j70Var.q(i * 8);
        this.a = j70Var.i(16);
        this.b = j70Var.i(16);
        this.c = j70Var.i(24);
        this.d = j70Var.i(24);
        int i2 = j70Var.i(20);
        this.e = i2;
        this.f = d(i2);
        this.g = j70Var.i(3) + 1;
        int i3 = j70Var.i(5) + 1;
        this.h = i3;
        this.i = a(i3);
        this.j = j70Var.k(36);
        this.k = null;
        this.l = null;
    }

    public static int a(int i) {
        if (i == 8) {
            return 1;
        }
        if (i == 12) {
            return 2;
        }
        if (i == 16) {
            return 4;
        }
        if (i != 20) {
            return i != 24 ? -1 : 6;
        }
        return 5;
    }

    public static int d(int i) {
        switch (i) {
            case 8000:
                return 4;
            case 16000:
                return 5;
            case 22050:
                return 6;
            case 24000:
                return 7;
            case 32000:
                return 8;
            case 44100:
                return 9;
            case 48000:
                return 10;
            case 88200:
                return 1;
            case 96000:
                return 11;
            case 176400:
                return 2;
            case 192000:
                return 3;
            default:
                return -1;
        }
    }

    public final long b() {
        long j = this.j;
        if (j == 0) {
            return -9223372036854775807L;
        }
        return (j * 1000000) / ((long) this.e);
    }

    public final mc1 c(byte[] bArr, zk2 zk2Var) {
        bArr[4] = -128;
        int i = this.d;
        if (i <= 0) {
            i = -1;
        }
        zk2 zk2Var2 = this.l;
        if (zk2Var2 != null) {
            zk2Var = zk2Var2.e(zk2Var);
        }
        lc1 lc1Var = new lc1();
        lc1Var.l = nl2.n("audio/flac");
        lc1Var.m = i;
        lc1Var.z = this.g;
        lc1Var.A = this.e;
        lc1Var.B = lw4.y(this.h);
        lc1Var.o = Collections.singletonList(bArr);
        lc1Var.j = zk2Var;
        return new mc1(lc1Var);
    }

    public bb1(int i, int i2, int i3, int i4, int i5, int i6, int i7, long j, sp5 sp5Var, zk2 zk2Var) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = i5;
        this.f = d(i5);
        this.g = i6;
        this.h = i7;
        this.i = a(i7);
        this.j = j;
        this.k = sp5Var;
        this.l = zk2Var;
    }
}
