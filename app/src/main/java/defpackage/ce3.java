package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ce3 {
    public final /* synthetic */ int a;
    public final xb4 b;
    public final jx2 c;
    public boolean d;
    public boolean e;
    public boolean f;
    public long g;
    public long h;
    public long i;

    public ce3(int i) {
        this.a = i;
        switch (i) {
            case 1:
                this.b = new xb4(0L);
                this.g = -9223372036854775807L;
                this.h = -9223372036854775807L;
                this.i = -9223372036854775807L;
                this.c = new jx2();
                break;
            default:
                this.b = new xb4(0L);
                this.g = -9223372036854775807L;
                this.h = -9223372036854775807L;
                this.i = -9223372036854775807L;
                this.c = new jx2();
                break;
        }
    }

    public static int b(int i, byte[] bArr) {
        return (bArr[i + 3] & 255) | ((bArr[i] & 255) << 24) | ((bArr[i + 1] & 255) << 16) | ((bArr[i + 2] & 255) << 8);
    }

    public static long c(jx2 jx2Var) {
        int i = jx2Var.b;
        if (jx2Var.a() < 9) {
            return -9223372036854775807L;
        }
        byte[] bArr = new byte[9];
        jx2Var.e(0, bArr, 9);
        jx2Var.G(i);
        byte b = bArr[0];
        if ((b & 196) == 68) {
            byte b2 = bArr[2];
            if ((b2 & 4) == 4) {
                byte b3 = bArr[4];
                if ((b3 & 4) == 4 && (bArr[5] & 1) == 1 && (bArr[8] & 3) == 3) {
                    long j = b;
                    long j2 = b2;
                    return ((j2 & 3) << 13) | ((j & 3) << 28) | (((56 & j) >> 3) << 30) | ((((long) bArr[1]) & 255) << 20) | (((j2 & 248) >> 3) << 15) | ((((long) bArr[3]) & 255) << 5) | ((((long) b3) & 248) >> 3);
                }
            }
        }
        return -9223372036854775807L;
    }

    public final void a(v71 v71Var) {
        switch (this.a) {
            case 0:
                byte[] bArr = lw4.f;
                jx2 jx2Var = this.c;
                jx2Var.getClass();
                jx2Var.E(bArr.length, bArr);
                this.d = true;
                v71Var.q();
                break;
            default:
                byte[] bArr2 = lw4.f;
                jx2 jx2Var2 = this.c;
                jx2Var2.getClass();
                jx2Var2.E(bArr2.length, bArr2);
                this.d = true;
                v71Var.q();
                break;
        }
    }
}
