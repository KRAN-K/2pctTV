package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class i34 implements u71 {
    public final q34 a;
    public final mc1 b;
    public final ArrayList c;
    public dj4 f;
    public int g;
    public int h;
    public long[] i;
    public long j;
    public byte[] e = lw4.f;
    public final jx2 d = new jx2();

    public i34(q34 q34Var, mc1 mc1Var) {
        this.a = q34Var;
        lc1 lc1VarA = mc1Var.a();
        lc1VarA.l = nl2.n("application/x-media3-cues");
        lc1VarA.i = mc1Var.m;
        lc1VarA.F = q34Var.s();
        this.b = new mc1(lc1VarA);
        this.c = new ArrayList();
        this.h = 0;
        this.i = lw4.g;
        this.j = -9223372036854775807L;
    }

    public final void a(h34 h34Var) {
        r26.h(this.f);
        byte[] bArr = h34Var.S;
        int length = bArr.length;
        jx2 jx2Var = this.d;
        jx2Var.getClass();
        jx2Var.E(bArr.length, bArr);
        this.f.b(jx2Var, length, 0);
        this.f.a(h34Var.R, 1, length, 0, null);
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0084 A[Catch: RuntimeException -> 0x00c9, TryCatch #0 {RuntimeException -> 0x00c9, blocks: (B:33:0x007e, B:35:0x0084, B:38:0x008f, B:39:0x00b4, B:41:0x00ba, B:44:0x00cb, B:37:0x008c), top: B:68:0x007e }] */
    /* JADX WARN: Code duplicated, block: B:37:0x008c A[Catch: RuntimeException -> 0x00c9, TryCatch #0 {RuntimeException -> 0x00c9, blocks: (B:33:0x007e, B:35:0x0084, B:38:0x008f, B:39:0x00b4, B:41:0x00ba, B:44:0x00cb, B:37:0x008c), top: B:68:0x007e }] */
    /* JADX WARN: Code duplicated, block: B:41:0x00ba A[Catch: RuntimeException -> 0x00c9, LOOP:1: B:39:0x00b4->B:41:0x00ba, LOOP_END, TryCatch #0 {RuntimeException -> 0x00c9, blocks: (B:33:0x007e, B:35:0x0084, B:38:0x008f, B:39:0x00b4, B:41:0x00ba, B:44:0x00cb, B:37:0x008c), top: B:68:0x007e }] */
    /* JADX WARN: Code duplicated, block: B:68:0x007e A[EXC_TOP_SPLITTER, PHI: r22
  0x007e: PHI (r22v4 int) = (r22v5 int), (r22v6 int) binds: [B:32:0x007c, B:29:0x0077] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    @Override // defpackage.u71
    public final int d(v71 v71Var, za1 za1Var) throws nx2 {
        int i;
        long j;
        p34 p34Var;
        int i2;
        int i3 = this.h;
        r26.g((i3 == 0 || i3 == 5) ? false : true);
        if (this.h == 1) {
            int iD = v71Var.getLength() != -1 ? ex2.d(v71Var.getLength()) : 1024;
            if (iD > this.e.length) {
                this.e = new byte[iD];
            }
            this.g = 0;
            this.h = 2;
        }
        int i4 = this.h;
        ArrayList arrayList = this.c;
        if (i4 == 2) {
            byte[] bArr = this.e;
            if (bArr.length == this.g) {
                this.e = Arrays.copyOf(bArr, bArr.length + 1024);
            }
            byte[] bArr2 = this.e;
            int i5 = this.g;
            int i6 = v71Var.read(bArr2, i5, bArr2.length - i5);
            if (i6 != -1) {
                this.g += i6;
            }
            long length = v71Var.getLength();
            if (length != -1) {
                i = 0;
                if (this.g == length) {
                    try {
                        j = this.j;
                        if (j != -9223372036854775807L) {
                            p34Var = new p34(j, true);
                        } else {
                            p34Var = p34.c;
                        }
                        p34 p34Var2 = p34Var;
                        q34 q34Var = this.a;
                        byte[] bArr3 = this.e;
                        li2 li2Var = new li2(this, 13);
                        q34Var.getClass();
                        q34Var.q(bArr3, 0, bArr3.length, p34Var2, li2Var);
                        Collections.sort(arrayList);
                        this.i = new long[arrayList.size()];
                        for (i2 = i; i2 < arrayList.size(); i2++) {
                            this.i[i2] = ((h34) arrayList.get(i2)).R;
                        }
                        this.e = lw4.f;
                        this.h = 4;
                    } catch (RuntimeException e) {
                        throw nx2.a(e, "SubtitleParser failed.");
                    }
                }
            } else {
                i = 0;
            }
            if (i6 == -1) {
                j = this.j;
                if (j != -9223372036854775807L) {
                    p34Var = new p34(j, true);
                } else {
                    p34Var = p34.c;
                }
                p34 p34Var3 = p34Var;
                q34 q34Var2 = this.a;
                byte[] bArr4 = this.e;
                li2 li2Var2 = new li2(this, 13);
                q34Var2.getClass();
                q34Var2.q(bArr4, 0, bArr4.length, p34Var3, li2Var2);
                Collections.sort(arrayList);
                this.i = new long[arrayList.size()];
                while (i2 < arrayList.size()) {
                    this.i[i2] = ((h34) arrayList.get(i2)).R;
                }
                this.e = lw4.f;
                this.h = 4;
            }
        } else {
            i = 0;
        }
        if (this.h == 3) {
            if (v71Var.n(v71Var.getLength() != -1 ? ex2.d(v71Var.getLength()) : 1024) == -1) {
                long j2 = this.j;
                for (int iE = j2 == -9223372036854775807L ? i : lw4.e(this.i, j2, true); iE < arrayList.size(); iE++) {
                    a((h34) arrayList.get(iE));
                }
                this.h = 4;
            }
        }
        if (this.h == 4) {
            return -1;
        }
        return i;
    }

    @Override // defpackage.u71
    public final boolean f(v71 v71Var) {
        return true;
    }

    @Override // defpackage.u71
    public final void g(long j, long j2) {
        int i = this.h;
        r26.g((i == 0 || i == 5) ? false : true);
        this.j = j2;
        if (this.h == 2) {
            this.h = 1;
        }
        if (this.h == 4) {
            this.h = 3;
        }
    }

    @Override // defpackage.u71
    public final void l(w71 w71Var) {
        r26.g(this.h == 0);
        dj4 dj4VarZ = w71Var.z(0, 3);
        this.f = dj4VarZ;
        dj4VarZ.d(this.b);
        w71Var.r();
        w71Var.A(new bu1(new long[]{0}, new long[]{0}, -9223372036854775807L));
        this.h = 1;
    }

    @Override // defpackage.u71
    public final void release() {
        if (this.h == 5) {
            return;
        }
        this.a.reset();
        this.h = 5;
    }
}
