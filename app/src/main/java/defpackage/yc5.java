package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class yc5 {
    public static final yc5 f = new yc5(0, new int[0], new Object[0], false);
    public int a;
    public int[] b;
    public Object[] c;
    public int d = -1;
    public boolean e;

    public yc5(int i, int[] iArr, Object[] objArr, boolean z) {
        this.a = i;
        this.b = iArr;
        this.c = objArr;
        this.e = z;
    }

    public static yc5 b() {
        return new yc5(0, new int[8], new Object[8], true);
    }

    public final int a() {
        int iJ;
        int iK;
        int i = this.d;
        if (i != -1) {
            return i;
        }
        int iM = 0;
        for (int i2 = 0; i2 < this.a; i2++) {
            int i3 = this.b[i2];
            int i4 = i3 >>> 3;
            int i5 = i3 & 7;
            if (i5 != 0) {
                if (i5 == 1) {
                    ((Long) this.c[i2]).getClass();
                    iM = u95.m(i4 << 3, 8, iM);
                } else if (i5 == 2) {
                    va5 va5Var = (va5) this.c[i2];
                    int iJ2 = ab5.j(i4 << 3);
                    int iF = va5Var.f();
                    iM = u95.b(iF, iF, iJ2, iM);
                } else if (i5 == 3) {
                    int iA = ab5.A(i4);
                    iJ = iA + iA;
                    iK = ((yc5) this.c[i2]).a();
                } else {
                    if (i5 != 5) {
                        throw new IllegalStateException(tb5.a());
                    }
                    ((Integer) this.c[i2]).getClass();
                    iM = u95.m(i4 << 3, 4, iM);
                }
            } else {
                long jLongValue = ((Long) this.c[i2]).longValue();
                iJ = ab5.j(i4 << 3);
                iK = ab5.k(jLongValue);
            }
            iM = iK + iJ + iM;
        }
        this.d = iM;
        return iM;
    }

    public final void c(int i, Object obj) {
        if (!this.e) {
            throw new UnsupportedOperationException();
        }
        int i2 = this.a;
        int[] iArr = this.b;
        if (i2 == iArr.length) {
            int i3 = i2 + (i2 < 4 ? 8 : i2 >> 1);
            this.b = Arrays.copyOf(iArr, i3);
            this.c = Arrays.copyOf(this.c, i3);
        }
        int[] iArr2 = this.b;
        int i4 = this.a;
        iArr2[i4] = i;
        this.c[i4] = obj;
        this.a = i4 + 1;
    }

    public final void d(m35 m35Var) throws am0 {
        if (this.a != 0) {
            for (int i = 0; i < this.a; i++) {
                int i2 = this.b[i];
                Object obj = this.c[i];
                int i3 = i2 >>> 3;
                int i4 = i2 & 7;
                if (i4 == 0) {
                    ((ab5) m35Var.S).v(i3, ((Long) obj).longValue());
                } else if (i4 == 1) {
                    ((ab5) m35Var.S).q(i3, ((Long) obj).longValue());
                } else if (i4 == 2) {
                    m35Var.I(i3, (va5) obj);
                } else if (i4 == 3) {
                    ((ab5) m35Var.S).t(i3, 3);
                    ((yc5) obj).d(m35Var);
                    ((ab5) m35Var.S).t(i3, 4);
                } else {
                    if (i4 != 5) {
                        throw new RuntimeException(tb5.a());
                    }
                    ((ab5) m35Var.S).o(i3, ((Integer) obj).intValue());
                }
            }
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof yc5)) {
            return false;
        }
        yc5 yc5Var = (yc5) obj;
        int i = this.a;
        if (i == yc5Var.a) {
            int[] iArr = this.b;
            int[] iArr2 = yc5Var.b;
            for (int i2 = 0; i2 < i; i2++) {
                if (iArr[i2] == iArr2[i2]) {
                }
            }
            Object[] objArr = this.c;
            Object[] objArr2 = yc5Var.c;
            int i3 = this.a;
            for (int i4 = 0; i4 < i3; i4++) {
                if (objArr[i4].equals(objArr2[i4])) {
                }
            }
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i = this.a;
        int i2 = (i + 527) * 31;
        int[] iArr = this.b;
        int iHashCode = 17;
        int i3 = 17;
        for (int i4 = 0; i4 < i; i4++) {
            i3 = (i3 * 31) + iArr[i4];
        }
        int i5 = (i2 + i3) * 31;
        Object[] objArr = this.c;
        int i6 = this.a;
        for (int i7 = 0; i7 < i6; i7++) {
            iHashCode = (iHashCode * 31) + objArr[i7].hashCode();
        }
        return i5 + iHashCode;
    }
}
