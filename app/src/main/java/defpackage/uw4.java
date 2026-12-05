package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class uw4 {
    public static final long[] e = {128, 64, 32, 16, 8, 4, 2, 1};
    public static final long[] f = {128, 64, 32, 16, 8, 4, 2, 1};
    public final /* synthetic */ int a;
    public final byte[] b;
    public int c;
    public int d;

    public uw4(byte[] bArr) {
        this.a = 2;
        this.b = bArr;
    }

    public static long a(int i, boolean z, byte[] bArr) {
        long j = ((long) bArr[0]) & 255;
        if (z) {
            j &= ~e[i - 1];
        }
        for (int i2 = 1; i2 < i; i2++) {
            j = (j << 8) | (((long) bArr[i2]) & 255);
        }
        return j;
    }

    public static long b(int i, boolean z, byte[] bArr) {
        long j = ((long) bArr[0]) & 255;
        if (z) {
            j &= ~f[i - 1];
        }
        for (int i2 = 1; i2 < i; i2++) {
            j = (j << 8) | (((long) bArr[i2]) & 255);
        }
        return j;
    }

    public int c() {
        return ((this.b.length - this.c) * 8) - this.d;
    }

    public int d(int i) {
        if (i < 1 || i > 32 || i > c()) {
            throw new IllegalArgumentException(String.valueOf(i));
        }
        int i2 = this.d;
        int i3 = 0;
        byte[] bArr = this.b;
        if (i2 > 0) {
            int i4 = 8 - i2;
            int iMin = Math.min(i, i4);
            int i5 = i4 - iMin;
            int i6 = this.c;
            int i7 = (((255 >> (8 - iMin)) << i5) & bArr[i6]) >> i5;
            i -= iMin;
            int i8 = this.d + iMin;
            this.d = i8;
            if (i8 == 8) {
                this.d = 0;
                this.c = i6 + 1;
            }
            i3 = i7;
        }
        if (i > 0) {
            while (i >= 8) {
                int i9 = i3 << 8;
                int i10 = this.c;
                int i11 = i9 | (bArr[i10] & 255);
                this.c = i10 + 1;
                i -= 8;
                i3 = i11;
            }
            if (i > 0) {
                int i12 = 8 - i;
                int i13 = ((((255 >> i12) << i12) & bArr[this.c]) >> i12) | (i3 << i);
                this.d += i;
                return i13;
            }
        }
        return i3;
    }

    public long e(v71 v71Var, boolean z, boolean z2, int i) {
        int i2;
        int i3;
        switch (this.a) {
            case 0:
                int i4 = this.c;
                byte[] bArr = this.b;
                if (i4 == 0) {
                    if (!v71Var.b(bArr, 0, 1, z)) {
                        return -1L;
                    }
                    int i5 = bArr[0] & 255;
                    int i6 = 0;
                    while (true) {
                        if (i6 >= 8) {
                            i2 = -1;
                        } else if ((e[i6] & ((long) i5)) != 0) {
                            i2 = i6 + 1;
                        } else {
                            i6++;
                        }
                    }
                    this.d = i2;
                    if (i2 == -1) {
                        throw new IllegalStateException("No valid varint length mask found");
                    }
                    this.c = 1;
                }
                int i7 = this.d;
                if (i7 > i) {
                    this.c = 0;
                    return -2L;
                }
                if (i7 != 1) {
                    v71Var.readFully(bArr, 1, i7 - 1);
                }
                this.c = 0;
                return a(this.d, z2, bArr);
            default:
                int i8 = this.c;
                byte[] bArr2 = this.b;
                if (i8 == 0) {
                    if (!v71Var.b(bArr2, 0, 1, z)) {
                        return -1L;
                    }
                    int i9 = bArr2[0] & 255;
                    int i10 = 0;
                    while (true) {
                        if (i10 >= 8) {
                            i3 = -1;
                        } else if ((f[i10] & ((long) i9)) != 0) {
                            i3 = i10 + 1;
                        } else {
                            i10++;
                        }
                    }
                    this.d = i3;
                    if (i3 == -1) {
                        throw new IllegalStateException("No valid varint length mask found");
                    }
                    this.c = 1;
                }
                int i11 = this.d;
                if (i11 > i) {
                    this.c = 0;
                    return -2L;
                }
                if (i11 != 1) {
                    v71Var.readFully(bArr2, 1, i11 - 1);
                }
                this.c = 0;
                return b(this.d, z2, bArr2);
        }
    }

    public uw4(int i) {
        this.a = i;
        switch (i) {
            case 1:
                this.b = new byte[8];
                break;
            default:
                this.b = new byte[8];
                break;
        }
    }

    public uw4(byte[] bArr, int i, int i2) {
        this.a = 3;
        this.b = bArr;
        this.c = i;
        this.d = i2;
    }
}
