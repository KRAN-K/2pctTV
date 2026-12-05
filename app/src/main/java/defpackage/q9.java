package defpackage;

import java.io.EOFException;
import java.nio.charset.Charset;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class q9 implements u71 {
    public static final int[] n = {13, 14, 16, 18, 20, 21, 27, 32, 6, 7, 6, 6, 1, 1, 1, 1};
    public static final int[] o;
    public static final byte[] p;
    public static final byte[] q;
    public static final int r;
    public boolean b;
    public long c;
    public int d;
    public int e;
    public boolean f;
    public int h;
    public long i;
    public w71 j;
    public dj4 k;
    public vq3 l;
    public boolean m;
    public final byte[] a = new byte[1];
    public int g = -1;

    static {
        int[] iArr = {18, 24, 33, 37, 41, 47, 51, 59, 61, 6, 1, 1, 1, 1, 1, 1};
        o = iArr;
        int i = lw4.a;
        Charset charset = v80.c;
        p = "#!AMR\n".getBytes(charset);
        q = "#!AMR-WB\n".getBytes(charset);
        r = iArr[8];
    }

    public final int a(v71 v71Var) throws nx2 {
        boolean z;
        v71Var.q();
        byte[] bArr = this.a;
        v71Var.d(0, bArr, 1);
        byte b = bArr[0];
        if ((b & 131) > 0) {
            throw nx2.a(null, "Invalid padding bits for frame header " + ((int) b));
        }
        int i = (b >> 3) & 15;
        if (i >= 0 && i <= 15 && (((z = this.b) && (i < 10 || i > 13)) || (!z && (i < 12 || i > 14)))) {
            return z ? o[i] : n[i];
        }
        StringBuilder sb = new StringBuilder("Illegal AMR ");
        sb.append(this.b ? "WB" : "NB");
        sb.append(" frame type ");
        sb.append(i);
        throw nx2.a(null, sb.toString());
    }

    public final boolean c(v71 v71Var) {
        v71Var.q();
        byte[] bArr = p;
        byte[] bArr2 = new byte[bArr.length];
        v71Var.d(0, bArr2, bArr.length);
        if (Arrays.equals(bArr2, bArr)) {
            this.b = false;
            v71Var.s(bArr.length);
            return true;
        }
        v71Var.q();
        byte[] bArr3 = q;
        byte[] bArr4 = new byte[bArr3.length];
        v71Var.d(0, bArr4, bArr3.length);
        if (!Arrays.equals(bArr4, bArr3)) {
            return false;
        }
        this.b = true;
        v71Var.s(bArr3.length);
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x007d  */
    /* JADX WARN: Code duplicated, block: B:34:0x0087  */
    @Override // defpackage.u71
    public final int d(v71 v71Var, za1 za1Var) throws nx2 {
        int iC;
        int i;
        r26.h(this.k);
        int i2 = lw4.a;
        if (v71Var.getPosition() == 0 && !c(v71Var)) {
            throw nx2.a(null, "Could not find AMR header.");
        }
        if (!this.m) {
            this.m = true;
            boolean z = this.b;
            String str = z ? "audio/amr-wb" : "audio/3gpp";
            int i3 = z ? 16000 : 8000;
            dj4 dj4Var = this.k;
            lc1 lc1Var = new lc1();
            lc1Var.l = nl2.n(str);
            lc1Var.m = r;
            lc1Var.z = 1;
            lc1Var.A = i3;
            cd2.x(lc1Var, dj4Var);
        }
        int i4 = -1;
        if (this.e == 0) {
            try {
                int iA = a(v71Var);
                this.d = iA;
                this.e = iA;
                if (this.g == -1) {
                    v71Var.getPosition();
                    this.g = this.d;
                }
                if (this.g == this.d) {
                    this.h++;
                }
                iC = this.k.c(v71Var, this.e, true);
                if (iC != -1) {
                    i = this.e - iC;
                    this.e = i;
                    if (i <= 0) {
                        this.k.a(this.i + this.c, 1, this.d, 0, null);
                        this.c += 20000;
                    }
                    i4 = 0;
                }
            } catch (EOFException unused) {
            }
        } else {
            iC = this.k.c(v71Var, this.e, true);
            if (iC != -1) {
                i = this.e - iC;
                this.e = i;
                if (i <= 0) {
                    this.k.a(this.i + this.c, 1, this.d, 0, null);
                    this.c += 20000;
                }
                i4 = 0;
            }
        }
        v71Var.getLength();
        if (!this.f) {
            cn cnVar = new cn(-9223372036854775807L);
            this.l = cnVar;
            this.j.A(cnVar);
            this.f = true;
        }
        return i4;
    }

    @Override // defpackage.u71
    public final boolean f(v71 v71Var) {
        return c(v71Var);
    }

    @Override // defpackage.u71
    public final void g(long j, long j2) {
        this.c = 0L;
        this.d = 0;
        this.e = 0;
        if (j != 0) {
            vq3 vq3Var = this.l;
            if (vq3Var instanceof mh0) {
                mh0 mh0Var = (mh0) vq3Var;
                this.i = (Math.max(0L, j - mh0Var.b) * 8000000) / ((long) mh0Var.e);
                return;
            }
        }
        this.i = 0L;
    }

    @Override // defpackage.u71
    public final void l(w71 w71Var) {
        this.j = w71Var;
        this.k = w71Var.z(0, 1);
        w71Var.r();
    }

    @Override // defpackage.u71
    public final void release() {
    }
}
