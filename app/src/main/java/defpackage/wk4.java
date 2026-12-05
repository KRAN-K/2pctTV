package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class wk4 {
    public final byte[] a = new byte[10];
    public boolean b;
    public int c;
    public long d;
    public int e;
    public int f;
    public int g;

    public final void a(dj4 dj4Var, cj4 cj4Var) {
        if (this.c > 0) {
            dj4Var.a(this.d, this.e, this.f, this.g, cj4Var);
            this.c = 0;
        }
    }

    public final void b(dj4 dj4Var, long j, int i, int i2, int i3, cj4 cj4Var) {
        r26.f("TrueHD chunk samples must be contiguous in the sample queue.", this.g <= i2 + i3);
        if (this.b) {
            int i4 = this.c;
            int i5 = i4 + 1;
            this.c = i5;
            if (i4 == 0) {
                this.d = j;
                this.e = i;
                this.f = 0;
            }
            this.f += i2;
            this.g = i3;
            if (i5 >= 16) {
                a(dj4Var, cj4Var);
            }
        }
    }

    public final void c(v71 v71Var) {
        if (this.b) {
            return;
        }
        int i = 0;
        byte[] bArr = this.a;
        v71Var.d(0, bArr, 10);
        v71Var.q();
        if (bArr[4] == -8 && bArr[5] == 114 && bArr[6] == 111) {
            byte b = bArr[7];
            if ((b & 254) == 186) {
                i = 40 << ((bArr[((b & 255) == 187 ? 1 : 0) != 0 ? '\t' : '\b'] >> 4) & 7);
            }
        }
        if (i == 0) {
            return;
        }
        this.b = true;
    }
}
