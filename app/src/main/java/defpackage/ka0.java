package defpackage;

import android.view.View;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ka0 {
    public int a;
    public int b;
    public int c = 0;
    public Object d;

    public ka0(yc3 yc3Var) {
        Charset charset = rb5.a;
        this.d = yc3Var;
        yc3Var.g = this;
    }

    public String A() throws tb5 {
        w(2);
        yc3 yc3Var = (yc3) this.d;
        int iG = yc3Var.g();
        if (iG > 0) {
            int i = yc3Var.b;
            int i2 = yc3Var.d;
            if (iG <= i - i2) {
                String strD = id5.d(i2, (byte[]) yc3Var.h, iG);
                yc3Var.d += iG;
                return strD;
            }
        }
        if (iG == 0) {
            return "";
        }
        if (iG <= 0) {
            throw tb5.c();
        }
        throw tb5.e();
    }

    public void B(List list) throws tb5 {
        int iH;
        yc3 yc3Var = (yc3) this.d;
        int i = this.a & 7;
        if (i != 0) {
            if (i != 2) {
                throw tb5.a();
            }
            int iG = yc3Var.d + yc3Var.g();
            do {
                list.add(Boolean.valueOf(yc3Var.j() != 0));
            } while (yc3Var.d < iG);
            v(iG);
            return;
        }
        do {
            list.add(Boolean.valueOf(yc3Var.j() != 0));
            if (yc3Var.l()) {
                return;
            } else {
                iH = yc3Var.h();
            }
        } while (iH == this.a);
        this.c = iH;
    }

    public void C(List list) throws sb5 {
        int iH;
        if ((this.a & 7) != 2) {
            throw tb5.a();
        }
        do {
            list.add(y());
            yc3 yc3Var = (yc3) this.d;
            if (yc3Var.l()) {
                return;
            } else {
                iH = yc3Var.h();
            }
        } while (iH == this.a);
        this.c = iH;
    }

    public void D(List list) throws tb5 {
        int iH;
        yc3 yc3Var = (yc3) this.d;
        int i = this.a & 7;
        if (i == 1) {
            do {
                list.add(Double.valueOf(Double.longBitsToDouble(yc3Var.i())));
                if (yc3Var.l()) {
                    return;
                } else {
                    iH = yc3Var.h();
                }
            } while (iH == this.a);
            this.c = iH;
            return;
        }
        if (i != 2) {
            throw tb5.a();
        }
        int iG = yc3Var.g();
        if ((iG & 7) != 0) {
            throw tb5.d();
        }
        int i2 = yc3Var.d + iG;
        do {
            list.add(Double.valueOf(Double.longBitsToDouble(yc3Var.i())));
        } while (yc3Var.d < i2);
    }

    public void E(List list) throws tb5 {
        int iH;
        int iH2;
        yc3 yc3Var = (yc3) this.d;
        if (!(list instanceof nb5)) {
            int i = this.a & 7;
            if (i == 0) {
                do {
                    list.add(Integer.valueOf(yc3Var.g()));
                    if (yc3Var.l()) {
                        return;
                    } else {
                        iH = yc3Var.h();
                    }
                } while (iH == this.a);
                this.c = iH;
                return;
            }
            if (i != 2) {
                throw tb5.a();
            }
            int iG = yc3Var.d + yc3Var.g();
            do {
                list.add(Integer.valueOf(yc3Var.g()));
            } while (yc3Var.d < iG);
            v(iG);
            return;
        }
        nb5 nb5Var = (nb5) list;
        int i2 = this.a & 7;
        if (i2 == 0) {
            do {
                nb5Var.e(yc3Var.g());
                if (yc3Var.l()) {
                    return;
                } else {
                    iH2 = yc3Var.h();
                }
            } while (iH2 == this.a);
            this.c = iH2;
            return;
        }
        if (i2 != 2) {
            throw tb5.a();
        }
        int iG2 = yc3Var.d + yc3Var.g();
        do {
            nb5Var.e(yc3Var.g());
        } while (yc3Var.d < iG2);
        v(iG2);
    }

    public void F(List list) throws tb5 {
        int iH;
        int iH2;
        yc3 yc3Var = (yc3) this.d;
        if (!(list instanceof nb5)) {
            int i = this.a & 7;
            if (i == 2) {
                int iG = yc3Var.g();
                if ((iG & 3) != 0) {
                    throw tb5.d();
                }
                int i2 = yc3Var.d + iG;
                do {
                    list.add(Integer.valueOf(yc3Var.f()));
                } while (yc3Var.d < i2);
                return;
            }
            if (i != 5) {
                throw tb5.a();
            }
            do {
                list.add(Integer.valueOf(yc3Var.f()));
                if (yc3Var.l()) {
                    return;
                } else {
                    iH = yc3Var.h();
                }
            } while (iH == this.a);
            this.c = iH;
            return;
        }
        nb5 nb5Var = (nb5) list;
        int i3 = this.a & 7;
        if (i3 == 2) {
            int iG2 = yc3Var.g();
            if ((iG2 & 3) != 0) {
                throw tb5.d();
            }
            int i4 = yc3Var.d + iG2;
            do {
                nb5Var.e(yc3Var.f());
            } while (yc3Var.d < i4);
            return;
        }
        if (i3 != 5) {
            throw tb5.a();
        }
        do {
            nb5Var.e(yc3Var.f());
            if (yc3Var.l()) {
                return;
            } else {
                iH2 = yc3Var.h();
            }
        } while (iH2 == this.a);
        this.c = iH2;
    }

    public void a() {
        View view = (View) this.d;
        int top = this.c - (view.getTop() - this.a);
        WeakHashMap weakHashMap = zz4.a;
        view.offsetTopAndBottom(top);
        view.offsetLeftAndRight(0 - (view.getLeft() - this.b));
    }

    public void b() {
        Object[] objArr = (Object[]) this.d;
        int length = objArr.length;
        int i = this.a;
        int i2 = length - i;
        int i3 = length << 1;
        if (i3 < 0) {
            throw new RuntimeException("Max array capacity exceeded");
        }
        Object[] objArr2 = new Object[i3];
        System.arraycopy(objArr, i, objArr2, 0, i2);
        System.arraycopy((Object[]) this.d, 0, objArr2, i2, this.a);
        this.d = objArr2;
        this.a = 0;
        this.b = length;
        this.c = i3 - 1;
    }

    public long c() {
        int i = this.b;
        if (i == 0) {
            throw new NoSuchElementException();
        }
        long[] jArr = (long[]) this.d;
        int i2 = this.a;
        long j = jArr[i2];
        this.a = this.c & (i2 + 1);
        this.b = i - 1;
        return j;
    }

    public void d(int i) {
        int i2;
        if (i <= 0) {
            return;
        }
        if (i > f()) {
            throw new ArrayIndexOutOfBoundsException();
        }
        int i3 = this.b;
        int i4 = i < i3 ? i3 - i : 0;
        int i5 = i4;
        while (true) {
            i2 = this.b;
            if (i5 >= i2) {
                break;
            }
            ((Object[]) this.d)[i5] = null;
            i5++;
        }
        int i6 = i2 - i4;
        int i7 = i - i6;
        this.b = i2 - i6;
        if (i7 > 0) {
            int length = ((Object[]) this.d).length;
            this.b = length;
            int i8 = length - i7;
            for (int i9 = i8; i9 < this.b; i9++) {
                ((Object[]) this.d)[i9] = null;
            }
            this.b = i8;
        }
    }

    public void e(int i) {
        if (i <= 0) {
            return;
        }
        if (i > f()) {
            throw new ArrayIndexOutOfBoundsException();
        }
        int length = ((Object[]) this.d).length;
        int i2 = this.a;
        if (i < length - i2) {
            length = i2 + i;
        }
        while (i2 < length) {
            ((Object[]) this.d)[i2] = null;
            i2++;
        }
        int i3 = this.a;
        int i4 = length - i3;
        int i5 = i - i4;
        this.a = this.c & (i3 + i4);
        if (i5 > 0) {
            for (int i6 = 0; i6 < i5; i6++) {
                ((Object[]) this.d)[i6] = null;
            }
            this.a = i5;
        }
    }

    public int f() {
        return (this.b - this.a) & this.c;
    }

    public void g(List list) throws tb5 {
        int iH;
        yc3 yc3Var = (yc3) this.d;
        int i = this.a & 7;
        if (i == 1) {
            do {
                list.add(Long.valueOf(yc3Var.i()));
                if (yc3Var.l()) {
                    return;
                } else {
                    iH = yc3Var.h();
                }
            } while (iH == this.a);
            this.c = iH;
            return;
        }
        if (i != 2) {
            throw tb5.a();
        }
        int iG = yc3Var.g();
        if ((iG & 7) != 0) {
            throw tb5.d();
        }
        int i2 = yc3Var.d + iG;
        do {
            list.add(Long.valueOf(yc3Var.i()));
        } while (yc3Var.d < i2);
    }

    public void h(List list) throws tb5 {
        int iH;
        yc3 yc3Var = (yc3) this.d;
        int i = this.a & 7;
        if (i == 2) {
            int iG = yc3Var.g();
            if ((iG & 3) != 0) {
                throw tb5.d();
            }
            int i2 = yc3Var.d + iG;
            do {
                list.add(Float.valueOf(Float.intBitsToFloat(yc3Var.f())));
            } while (yc3Var.d < i2);
            return;
        }
        if (i != 5) {
            throw tb5.a();
        }
        do {
            list.add(Float.valueOf(Float.intBitsToFloat(yc3Var.f())));
            if (yc3Var.l()) {
                return;
            } else {
                iH = yc3Var.h();
            }
        } while (iH == this.a);
        this.c = iH;
    }

    public void i(List list, qc5 qc5Var, bb5 bb5Var) throws sb5 {
        int iH;
        int i = this.a;
        if ((i & 7) != 3) {
            throw tb5.a();
        }
        do {
            list.add(t(qc5Var, bb5Var));
            yc3 yc3Var = (yc3) this.d;
            if (yc3Var.l() || this.c != 0) {
                return;
            } else {
                iH = yc3Var.h();
            }
        } while (iH == i);
        this.c = iH;
    }

    public void j(List list) throws tb5 {
        int iH;
        int iH2;
        yc3 yc3Var = (yc3) this.d;
        if (!(list instanceof nb5)) {
            int i = this.a & 7;
            if (i == 0) {
                do {
                    list.add(Integer.valueOf(yc3Var.g()));
                    if (yc3Var.l()) {
                        return;
                    } else {
                        iH = yc3Var.h();
                    }
                } while (iH == this.a);
                this.c = iH;
                return;
            }
            if (i != 2) {
                throw tb5.a();
            }
            int iG = yc3Var.d + yc3Var.g();
            do {
                list.add(Integer.valueOf(yc3Var.g()));
            } while (yc3Var.d < iG);
            v(iG);
            return;
        }
        nb5 nb5Var = (nb5) list;
        int i2 = this.a & 7;
        if (i2 == 0) {
            do {
                nb5Var.e(yc3Var.g());
                if (yc3Var.l()) {
                    return;
                } else {
                    iH2 = yc3Var.h();
                }
            } while (iH2 == this.a);
            this.c = iH2;
            return;
        }
        if (i2 != 2) {
            throw tb5.a();
        }
        int iG2 = yc3Var.d + yc3Var.g();
        do {
            nb5Var.e(yc3Var.g());
        } while (yc3Var.d < iG2);
        v(iG2);
    }

    public void k(List list) throws tb5 {
        int iH;
        yc3 yc3Var = (yc3) this.d;
        int i = this.a & 7;
        if (i == 0) {
            do {
                list.add(Long.valueOf(yc3Var.j()));
                if (yc3Var.l()) {
                    return;
                } else {
                    iH = yc3Var.h();
                }
            } while (iH == this.a);
            this.c = iH;
            return;
        }
        if (i != 2) {
            throw tb5.a();
        }
        int iG = yc3Var.d + yc3Var.g();
        do {
            list.add(Long.valueOf(yc3Var.j()));
        } while (yc3Var.d < iG);
        v(iG);
    }

    public void l(List list, qc5 qc5Var, bb5 bb5Var) throws sb5 {
        int iH;
        int i = this.a;
        if ((i & 7) != 2) {
            throw tb5.a();
        }
        do {
            list.add(u(qc5Var, bb5Var));
            yc3 yc3Var = (yc3) this.d;
            if (yc3Var.l() || this.c != 0) {
                return;
            } else {
                iH = yc3Var.h();
            }
        } while (iH == i);
        this.c = iH;
    }

    public void m(List list) throws tb5 {
        int iH;
        int iH2;
        yc3 yc3Var = (yc3) this.d;
        if (!(list instanceof nb5)) {
            int i = this.a & 7;
            if (i == 2) {
                int iG = yc3Var.g();
                if ((iG & 3) != 0) {
                    throw tb5.d();
                }
                int i2 = yc3Var.d + iG;
                do {
                    list.add(Integer.valueOf(yc3Var.f()));
                } while (yc3Var.d < i2);
                return;
            }
            if (i != 5) {
                throw tb5.a();
            }
            do {
                list.add(Integer.valueOf(yc3Var.f()));
                if (yc3Var.l()) {
                    return;
                } else {
                    iH = yc3Var.h();
                }
            } while (iH == this.a);
            this.c = iH;
            return;
        }
        nb5 nb5Var = (nb5) list;
        int i3 = this.a & 7;
        if (i3 == 2) {
            int iG2 = yc3Var.g();
            if ((iG2 & 3) != 0) {
                throw tb5.d();
            }
            int i4 = yc3Var.d + iG2;
            do {
                nb5Var.e(yc3Var.f());
            } while (yc3Var.d < i4);
            return;
        }
        if (i3 != 5) {
            throw tb5.a();
        }
        do {
            nb5Var.e(yc3Var.f());
            if (yc3Var.l()) {
                return;
            } else {
                iH2 = yc3Var.h();
            }
        } while (iH2 == this.a);
        this.c = iH2;
    }

    public void n(List list) throws tb5 {
        int iH;
        yc3 yc3Var = (yc3) this.d;
        int i = this.a & 7;
        if (i == 1) {
            do {
                list.add(Long.valueOf(yc3Var.i()));
                if (yc3Var.l()) {
                    return;
                } else {
                    iH = yc3Var.h();
                }
            } while (iH == this.a);
            this.c = iH;
            return;
        }
        if (i != 2) {
            throw tb5.a();
        }
        int iG = yc3Var.g();
        if ((iG & 7) != 0) {
            throw tb5.d();
        }
        int i2 = yc3Var.d + iG;
        do {
            list.add(Long.valueOf(yc3Var.i()));
        } while (yc3Var.d < i2);
    }

    public void o(List list) throws tb5 {
        int iH;
        int iH2;
        yc3 yc3Var = (yc3) this.d;
        if (!(list instanceof nb5)) {
            int i = this.a & 7;
            if (i == 0) {
                do {
                    list.add(Integer.valueOf(yc3.m(yc3Var.g())));
                    if (yc3Var.l()) {
                        return;
                    } else {
                        iH = yc3Var.h();
                    }
                } while (iH == this.a);
                this.c = iH;
                return;
            }
            if (i != 2) {
                throw tb5.a();
            }
            int iG = yc3Var.d + yc3Var.g();
            do {
                list.add(Integer.valueOf(yc3.m(yc3Var.g())));
            } while (yc3Var.d < iG);
            v(iG);
            return;
        }
        nb5 nb5Var = (nb5) list;
        int i2 = this.a & 7;
        if (i2 == 0) {
            do {
                nb5Var.e(yc3.m(yc3Var.g()));
                if (yc3Var.l()) {
                    return;
                } else {
                    iH2 = yc3Var.h();
                }
            } while (iH2 == this.a);
            this.c = iH2;
            return;
        }
        if (i2 != 2) {
            throw tb5.a();
        }
        int iG2 = yc3Var.d + yc3Var.g();
        do {
            nb5Var.e(yc3.m(yc3Var.g()));
        } while (yc3Var.d < iG2);
        v(iG2);
    }

    public void p(List list) throws tb5 {
        int iH;
        yc3 yc3Var = (yc3) this.d;
        int i = this.a & 7;
        if (i == 0) {
            do {
                list.add(Long.valueOf(yc3.n(yc3Var.j())));
                if (yc3Var.l()) {
                    return;
                } else {
                    iH = yc3Var.h();
                }
            } while (iH == this.a);
            this.c = iH;
            return;
        }
        if (i != 2) {
            throw tb5.a();
        }
        int iG = yc3Var.d + yc3Var.g();
        do {
            list.add(Long.valueOf(yc3.n(yc3Var.j())));
        } while (yc3Var.d < iG);
        v(iG);
    }

    public void q(List list, boolean z) throws sb5 {
        int iH;
        int iH2;
        yc3 yc3Var = (yc3) this.d;
        if ((this.a & 7) != 2) {
            throw tb5.a();
        }
        if (!(list instanceof wb5) || z) {
            do {
                list.add(z ? A() : z());
                if (yc3Var.l()) {
                    return;
                } else {
                    iH = yc3Var.h();
                }
            } while (iH == this.a);
            this.c = iH;
            return;
        }
        wb5 wb5Var = (wb5) list;
        do {
            wb5Var.a(y());
            if (yc3Var.l()) {
                return;
            } else {
                iH2 = yc3Var.h();
            }
        } while (iH2 == this.a);
        this.c = iH2;
    }

    public void r(List list) throws tb5 {
        int iH;
        int iH2;
        yc3 yc3Var = (yc3) this.d;
        if (!(list instanceof nb5)) {
            int i = this.a & 7;
            if (i == 0) {
                do {
                    list.add(Integer.valueOf(yc3Var.g()));
                    if (yc3Var.l()) {
                        return;
                    } else {
                        iH = yc3Var.h();
                    }
                } while (iH == this.a);
                this.c = iH;
                return;
            }
            if (i != 2) {
                throw tb5.a();
            }
            int iG = yc3Var.d + yc3Var.g();
            do {
                list.add(Integer.valueOf(yc3Var.g()));
            } while (yc3Var.d < iG);
            v(iG);
            return;
        }
        nb5 nb5Var = (nb5) list;
        int i2 = this.a & 7;
        if (i2 == 0) {
            do {
                nb5Var.e(yc3Var.g());
                if (yc3Var.l()) {
                    return;
                } else {
                    iH2 = yc3Var.h();
                }
            } while (iH2 == this.a);
            this.c = iH2;
            return;
        }
        if (i2 != 2) {
            throw tb5.a();
        }
        int iG2 = yc3Var.d + yc3Var.g();
        do {
            nb5Var.e(yc3Var.g());
        } while (yc3Var.d < iG2);
        v(iG2);
    }

    public void s(List list) throws tb5 {
        int iH;
        yc3 yc3Var = (yc3) this.d;
        int i = this.a & 7;
        if (i == 0) {
            do {
                list.add(Long.valueOf(yc3Var.j()));
                if (yc3Var.l()) {
                    return;
                } else {
                    iH = yc3Var.h();
                }
            } while (iH == this.a);
            this.c = iH;
            return;
        }
        if (i != 2) {
            throw tb5.a();
        }
        int iG = yc3Var.d + yc3Var.g();
        do {
            list.add(Long.valueOf(yc3Var.j()));
        } while (yc3Var.d < iG);
        v(iG);
    }

    public Object t(qc5 qc5Var, bb5 bb5Var) {
        int i = this.b;
        this.b = ((this.a >>> 3) << 3) | 4;
        try {
            Object objZze = qc5Var.zze();
            qc5Var.c(objZze, this, bb5Var);
            qc5Var.zzf(objZze);
            if (this.a != this.b) {
                throw tb5.d();
            }
            this.b = i;
            return objZze;
        } catch (Throwable th) {
            this.b = i;
            throw th;
        }
    }

    public Object u(qc5 qc5Var, bb5 bb5Var) throws tb5 {
        yc3 yc3Var = (yc3) this.d;
        int iG = yc3Var.g();
        if (yc3Var.a >= 100) {
            throw new tb5("Protocol message had too many levels of nesting.  May be malicious.  Use CodedInputStream.setRecursionLimit() to increase the depth limit.");
        }
        int iE = yc3Var.e(iG);
        Object objZze = qc5Var.zze();
        yc3Var.a++;
        qc5Var.c(objZze, this, bb5Var);
        qc5Var.zzf(objZze);
        if (yc3Var.e != 0) {
            throw new tb5("Protocol message end-group tag did not match expected tag.");
        }
        yc3Var.a--;
        yc3Var.f = iE;
        int i = yc3Var.b + yc3Var.c;
        yc3Var.b = i;
        if (i <= iE) {
            yc3Var.c = 0;
            return objZze;
        }
        int i2 = i - iE;
        yc3Var.c = i2;
        yc3Var.b = i - i2;
        return objZze;
    }

    public void v(int i) throws tb5 {
        if (((yc3) this.d).d != i) {
            throw tb5.e();
        }
    }

    public void w(int i) throws sb5 {
        if ((this.a & 7) != i) {
            throw tb5.a();
        }
    }

    public int x() {
        int iH = this.c;
        if (iH != 0) {
            this.a = iH;
            this.c = 0;
        } else {
            iH = ((yc3) this.d).h();
            this.a = iH;
        }
        if (iH == 0 || iH == this.b) {
            return Integer.MAX_VALUE;
        }
        return iH >>> 3;
    }

    public ua5 y() throws tb5 {
        w(2);
        yc3 yc3Var = (yc3) this.d;
        byte[] bArr = (byte[]) yc3Var.h;
        int iG = yc3Var.g();
        if (iG > 0) {
            int i = yc3Var.b;
            int i2 = yc3Var.d;
            if (iG <= i - i2) {
                ua5 ua5VarI = va5.i(i2, bArr, iG);
                yc3Var.d += iG;
                return ua5VarI;
            }
        }
        if (iG == 0) {
            return va5.S;
        }
        if (iG > 0) {
            int i3 = yc3Var.b;
            int i4 = yc3Var.d;
            if (iG <= i3 - i4) {
                int i5 = iG + i4;
                yc3Var.d = i5;
                byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, i4, i5);
                ua5 ua5Var = va5.S;
                return new ua5(bArrCopyOfRange);
            }
        }
        if (iG <= 0) {
            throw tb5.c();
        }
        throw tb5.e();
    }

    public String z() throws tb5 {
        w(2);
        yc3 yc3Var = (yc3) this.d;
        int iG = yc3Var.g();
        if (iG > 0) {
            int i = yc3Var.b;
            int i2 = yc3Var.d;
            if (iG <= i - i2) {
                String str = new String((byte[]) yc3Var.h, i2, iG, rb5.a);
                yc3Var.d += iG;
                return str;
            }
        }
        if (iG == 0) {
            return "";
        }
        if (iG < 0) {
            throw tb5.c();
        }
        throw tb5.e();
    }
}
