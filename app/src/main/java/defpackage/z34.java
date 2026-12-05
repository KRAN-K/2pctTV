package defpackage;

import java.io.EOFException;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class z34 implements dj4 {
    public final dj4 a;
    public final o34 b;
    public q34 g;
    public mc1 h;
    public int d = 0;
    public int e = 0;
    public byte[] f = lw4.f;
    public final jx2 c = new jx2();

    public z34(dj4 dj4Var, o34 o34Var) {
        this.a = dj4Var;
        this.b = o34Var;
    }

    @Override // defpackage.dj4
    public final void a(long j, int i, int i2, int i3, cj4 cj4Var) {
        if (this.g == null) {
            this.a.a(j, i, i2, i3, cj4Var);
            return;
        }
        r26.b("DRM on subtitles is not supported", cj4Var == null);
        int i4 = (this.e - i3) - i2;
        this.g.q(this.f, i4, i2, p34.c, new to0(this, j, i));
        int i5 = i4 + i2;
        this.d = i5;
        if (i5 == this.e) {
            this.d = 0;
            this.e = 0;
        }
    }

    @Override // defpackage.dj4
    public final void b(jx2 jx2Var, int i, int i2) {
        if (this.g == null) {
            this.a.b(jx2Var, i, i2);
            return;
        }
        e(i);
        jx2Var.e(this.e, this.f, i);
        this.e += i;
    }

    @Override // defpackage.dj4
    public final int c(um0 um0Var, int i, boolean z) throws EOFException {
        if (this.g == null) {
            return this.a.c(um0Var, i, z);
        }
        e(i);
        int i2 = um0Var.read(this.f, this.e, i);
        if (i2 != -1) {
            this.e += i2;
            return i2;
        }
        if (z) {
            return -1;
        }
        throw new EOFException();
    }

    @Override // defpackage.dj4
    public final void d(mc1 mc1Var) {
        mc1Var.m.getClass();
        String str = mc1Var.m;
        r26.c(nl2.h(str) == 3);
        boolean zEquals = mc1Var.equals(this.h);
        o34 o34Var = this.b;
        if (!zEquals) {
            this.h = mc1Var;
            this.g = o34Var.c(mc1Var) ? o34Var.g(mc1Var) : null;
        }
        q34 q34Var = this.g;
        dj4 dj4Var = this.a;
        if (q34Var == null) {
            dj4Var.d(mc1Var);
            return;
        }
        lc1 lc1VarA = mc1Var.a();
        lc1VarA.l = nl2.n("application/x-media3-cues");
        lc1VarA.i = str;
        lc1VarA.q = Long.MAX_VALUE;
        lc1VarA.F = o34Var.m(mc1Var);
        cd2.x(lc1VarA, dj4Var);
    }

    public final void e(int i) {
        int length = this.f.length;
        int i2 = this.e;
        if (length - i2 >= i) {
            return;
        }
        int i3 = i2 - this.d;
        int iMax = Math.max(i3 * 2, i + i3);
        byte[] bArr = this.f;
        byte[] bArr2 = iMax <= bArr.length ? bArr : new byte[iMax];
        System.arraycopy(bArr, this.d, bArr2, 0, i3);
        this.d = 0;
        this.e = i3;
        this.f = bArr2;
    }
}
