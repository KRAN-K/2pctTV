package defpackage;

import android.net.Uri;
import java.math.RoundingMode;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class hn0 implements f35 {
    public int a;
    public long b;
    public int c;
    public long d;
    public Object e;
    public Object f;
    public Object g;
    public Object h;

    public hn0(w71 w71Var, dj4 dj4Var, ei eiVar, String str, int i) throws nx2 {
        this.e = w71Var;
        this.f = dj4Var;
        this.g = eiVar;
        int i2 = eiVar.S;
        int i3 = eiVar.T;
        int i4 = (eiVar.V * i2) / 8;
        int i5 = eiVar.U;
        if (i5 != i4) {
            throw nx2.a(null, "Expected block size: " + i4 + "; got: " + i5);
        }
        int i6 = i3 * i4;
        int i7 = i6 * 8;
        int iMax = Math.max(i4, i6 / 10);
        this.a = iMax;
        lc1 lc1Var = new lc1();
        lc1Var.l = nl2.n(str);
        lc1Var.g = i7;
        lc1Var.h = i7;
        lc1Var.m = iMax;
        lc1Var.z = i2;
        lc1Var.A = i3;
        lc1Var.B = i;
        this.h = new mc1(lc1Var);
    }

    @Override // defpackage.f35
    public void a(long j) {
        this.b = j;
        this.c = 0;
        this.d = 0L;
    }

    @Override // defpackage.f35
    public boolean b(v71 v71Var, long j) {
        int i;
        int i2;
        long j2 = j;
        while (j2 > 0 && (i = this.c) < (i2 = this.a)) {
            int iC = ((dj4) this.f).c(v71Var, (int) Math.min(i2 - i, j2), true);
            if (iC == -1) {
                j2 = 0;
            } else {
                this.c += iC;
                j2 -= (long) iC;
            }
        }
        ei eiVar = (ei) this.g;
        int i3 = eiVar.U;
        int i4 = this.c / i3;
        if (i4 > 0) {
            long j3 = this.b;
            long j4 = this.d;
            long j5 = eiVar.T;
            int i5 = lw4.a;
            long jY = j3 + lw4.Y(j4, 1000000L, j5, RoundingMode.FLOOR);
            int i6 = i4 * i3;
            int i7 = this.c - i6;
            ((dj4) this.f).a(jY, 1, i6, i7, null);
            this.d += (long) i4;
            this.c = i7;
        }
        return j2 <= 0;
    }

    @Override // defpackage.f35
    public void c(int i, long j) {
        ((w71) this.e).A(new h35((ei) this.g, 1, i, j));
        ((dj4) this.f).d((mc1) this.h);
    }

    public in0 d() {
        r26.i((Uri) this.e, "The uri must be set.");
        return new in0((Uri) this.e, this.a, (byte[]) this.f, (Map) this.g, this.b, this.d, (String) this.h, this.c);
    }
}
