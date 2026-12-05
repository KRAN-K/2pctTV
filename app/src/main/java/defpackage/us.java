package defpackage;

import android.os.SystemClock;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class us implements p71 {
    public final aj4 a;
    public final int b;
    public final int[] c;
    public final mc1[] d;
    public final long[] e;
    public int f;

    public us(aj4 aj4Var, int[] iArr) {
        int i = 0;
        r26.g(iArr.length > 0);
        aj4Var.getClass();
        this.a = aj4Var;
        int length = iArr.length;
        this.b = length;
        this.d = new mc1[length];
        for (int i2 = 0; i2 < iArr.length; i2++) {
            this.d[i2] = aj4Var.d[iArr[i2]];
        }
        Arrays.sort(this.d, new ts(0));
        this.c = new int[this.b];
        while (true) {
            int i3 = this.b;
            if (i >= i3) {
                this.e = new long[i3];
                return;
            } else {
                this.c[i] = aj4Var.a(this.d[i]);
                i++;
            }
        }
    }

    @Override // defpackage.p71
    public final boolean a(int i, long j) {
        return this.e[i] > j;
    }

    @Override // defpackage.p71
    public final aj4 c() {
        return this.a;
    }

    @Override // defpackage.p71
    public final int e(mc1 mc1Var) {
        for (int i = 0; i < this.b; i++) {
            if (this.d[i] == mc1Var) {
                return i;
            }
        }
        return -1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            us usVar = (us) obj;
            if (this.a.equals(usVar.a) && Arrays.equals(this.c, usVar.c)) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.p71
    public final mc1 h(int i) {
        return this.d[i];
    }

    public final int hashCode() {
        if (this.f == 0) {
            this.f = Arrays.hashCode(this.c) + (System.identityHashCode(this.a) * 31);
        }
        return this.f;
    }

    @Override // defpackage.p71
    public final int j(int i) {
        return this.c[i];
    }

    @Override // defpackage.p71
    public int k(long j, List list) {
        return list.size();
    }

    @Override // defpackage.p71
    public final int length() {
        return this.c.length;
    }

    @Override // defpackage.p71
    public final int m() {
        return this.c[d()];
    }

    @Override // defpackage.p71
    public final mc1 n() {
        return this.d[d()];
    }

    @Override // defpackage.p71
    public final boolean p(int i, long j) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        boolean zA = a(i, jElapsedRealtime);
        int i2 = 0;
        while (i2 < this.b && !zA) {
            zA = (i2 == i || a(i2, jElapsedRealtime)) ? false : true;
            i2++;
        }
        if (!zA) {
            return false;
        }
        long[] jArr = this.e;
        long j2 = jArr[i];
        int i3 = lw4.a;
        long j3 = jElapsedRealtime + j;
        if (((j ^ j3) & (jElapsedRealtime ^ j3)) < 0) {
            j3 = Long.MAX_VALUE;
        }
        jArr[i] = Math.max(j2, j3);
        return true;
    }

    @Override // defpackage.p71
    public final int u(int i) {
        for (int i2 = 0; i2 < this.b; i2++) {
            if (this.c[i2] == i) {
                return i2;
            }
        }
        return -1;
    }

    @Override // defpackage.p71
    public void i() {
    }

    @Override // defpackage.p71
    public void l() {
    }

    @Override // defpackage.p71
    public void q(float f) {
    }
}
