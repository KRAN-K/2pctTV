package defpackage;

import java.io.EOFException;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class mt2 {
    public final nt2 a = new nt2();
    public final jx2 b = new jx2(new byte[65025], 0);
    public int c = -1;
    public int d;
    public boolean e;

    public final int a(int i) {
        int i2;
        int i3 = 0;
        this.d = 0;
        do {
            int i4 = this.d;
            int i5 = i + i4;
            nt2 nt2Var = this.a;
            if (i5 >= nt2Var.c) {
                break;
            }
            int[] iArr = nt2Var.f;
            this.d = i4 + 1;
            i2 = iArr[i5];
            i3 += i2;
        } while (i2 == 255);
        return i3;
    }

    public final boolean b(v71 v71Var) {
        int i;
        r26.g(v71Var != null);
        boolean z = this.e;
        jx2 jx2Var = this.b;
        if (z) {
            this.e = false;
            jx2Var.D(0);
        }
        while (!this.e) {
            int i2 = this.c;
            nt2 nt2Var = this.a;
            if (i2 < 0) {
                if (nt2Var.b(v71Var, -1L) && nt2Var.a(v71Var, true)) {
                    int iA = nt2Var.d;
                    if ((nt2Var.a & 1) == 1 && jx2Var.c == 0) {
                        iA += a(0);
                        i = this.d;
                    } else {
                        i = 0;
                    }
                    try {
                        v71Var.s(iA);
                        this.c = i;
                    } catch (EOFException unused) {
                    }
                }
                return false;
            }
            int iA2 = a(this.c);
            int i3 = this.c + this.d;
            if (iA2 > 0) {
                jx2Var.b(jx2Var.c + iA2);
                try {
                    v71Var.readFully(jx2Var.a, jx2Var.c, iA2);
                    jx2Var.F(jx2Var.c + iA2);
                    this.e = nt2Var.f[i3 + (-1)] != 255;
                } catch (EOFException unused2) {
                    return false;
                }
            }
            if (i3 == nt2Var.c) {
                i3 = -1;
            }
            this.c = i3;
        }
        return true;
    }
}
