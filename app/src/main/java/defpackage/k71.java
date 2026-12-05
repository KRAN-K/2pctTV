package defpackage;

import android.view.View;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class k71 {
    public final /* synthetic */ int a = 1;
    public int b;
    public int c;
    public boolean d;
    public boolean e;
    public Object f;

    public k71(int i) {
        this.b = i;
        byte[] bArr = new byte[131];
        this.f = bArr;
        bArr[2] = 1;
    }

    public void a(int i, byte[] bArr, int i2) {
        if (this.d) {
            int i3 = i2 - i;
            byte[] bArr2 = (byte[]) this.f;
            int length = bArr2.length;
            int i4 = this.c;
            if (length < i4 + i3) {
                this.f = Arrays.copyOf(bArr2, (i4 + i3) * 2);
            }
            System.arraycopy(bArr, i, (byte[]) this.f, this.c, i3);
            this.c += i3;
        }
    }

    public void b() {
        this.c = this.d ? ((j11) this.f).g() : ((j11) this.f).k();
    }

    public void c(int i, View view) {
        if (this.d) {
            int iB = ((j11) this.f).b(view);
            j11 j11Var = (j11) this.f;
            this.c = (Integer.MIN_VALUE == j11Var.a ? 0 : j11Var.l() - j11Var.a) + iB;
        } else {
            this.c = ((j11) this.f).e(view);
        }
        this.b = i;
    }

    public void d(int i, View view) {
        j11 j11Var = (j11) this.f;
        int iL = Integer.MIN_VALUE == j11Var.a ? 0 : j11Var.l() - j11Var.a;
        if (iL >= 0) {
            c(i, view);
            return;
        }
        this.b = i;
        if (!this.d) {
            int iE = ((j11) this.f).e(view);
            int iK = iE - ((j11) this.f).k();
            this.c = iE;
            if (iK > 0) {
                int iG = (((j11) this.f).g() - Math.min(0, (((j11) this.f).g() - iL) - ((j11) this.f).b(view))) - (((j11) this.f).c(view) + iE);
                if (iG < 0) {
                    this.c -= Math.min(iK, -iG);
                    return;
                }
                return;
            }
            return;
        }
        int iG2 = (((j11) this.f).g() - iL) - ((j11) this.f).b(view);
        this.c = ((j11) this.f).g() - iG2;
        if (iG2 > 0) {
            int iC = this.c - ((j11) this.f).c(view);
            int iK2 = ((j11) this.f).k();
            int iMin = iC - (Math.min(((j11) this.f).e(view) - iK2, 0) + iK2);
            if (iMin < 0) {
                this.c = Math.min(iG2, -iMin) + this.c;
            }
        }
    }

    public boolean e(int i) {
        if (!this.d) {
            return false;
        }
        this.c -= i;
        this.d = false;
        this.e = true;
        return true;
    }

    public void f(int i) {
        this.d |= i > 0;
        this.b += i;
    }

    public void g() {
        switch (this.a) {
            case 1:
                this.b = -1;
                this.c = Integer.MIN_VALUE;
                this.d = false;
                this.e = false;
                break;
            default:
                this.d = false;
                this.e = false;
                break;
        }
    }

    public void h(int i) {
        r26.g(!this.d);
        boolean z = i == this.b;
        this.d = z;
        if (z) {
            this.c = 3;
            this.e = false;
        }
    }

    public String toString() {
        switch (this.a) {
            case 1:
                return "AnchorInfo{mPosition=" + this.b + ", mCoordinate=" + this.c + ", mLayoutFromEnd=" + this.d + ", mValid=" + this.e + '}';
            default:
                return super.toString();
        }
    }

    public k71(fz2 fz2Var) {
        this.f = fz2Var;
    }

    public k71() {
        g();
    }
}
