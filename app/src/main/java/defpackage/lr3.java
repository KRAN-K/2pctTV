package defpackage;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class lr3 extends uy {
    public final transient byte[][] V;
    public final transient int[] W;

    public lr3(byte[][] bArr, int[] iArr) {
        super(uy.U.R);
        this.V = bArr;
        this.W = iArr;
    }

    @Override // defpackage.uy
    public final String a() {
        return new uy(j()).a();
    }

    @Override // defpackage.uy
    public final uy b(String str) throws NoSuchAlgorithmException {
        MessageDigest messageDigest = MessageDigest.getInstance(str);
        byte[][] bArr = this.V;
        int length = bArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            int[] iArr = this.W;
            int i3 = iArr[length + i];
            int i4 = iArr[i];
            messageDigest.update(bArr[i], i3, i4 - i2);
            i++;
            i2 = i4;
        }
        byte[] bArrDigest = messageDigest.digest();
        xv1.c(bArrDigest);
        return new uy(bArrDigest);
    }

    @Override // defpackage.uy
    public final int c() {
        return this.W[this.V.length - 1];
    }

    @Override // defpackage.uy
    public final String d() {
        return new uy(j()).d();
    }

    @Override // defpackage.uy
    public final byte[] e() {
        return j();
    }

    @Override // defpackage.uy
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof uy)) {
            return false;
        }
        uy uyVar = (uy) obj;
        return uyVar.c() == c() && h(uyVar, c());
    }

    @Override // defpackage.uy
    public final byte f(int i) {
        byte[][] bArr = this.V;
        int length = bArr.length - 1;
        int[] iArr = this.W;
        k16.b(iArr[length], i, 1L);
        int iC = i16.c(this, i);
        return bArr[iC][(i - (iC == 0 ? 0 : iArr[iC - 1])) + iArr[bArr.length + iC]];
    }

    @Override // defpackage.uy
    public final boolean g(int i, byte[] bArr, int i2, int i3) {
        xv1.f(bArr, "other");
        if (i < 0 || i > c() - i3 || i2 < 0 || i2 > bArr.length - i3) {
            return false;
        }
        int i4 = i3 + i;
        int iC = i16.c(this, i);
        while (i < i4) {
            int[] iArr = this.W;
            int i5 = iC == 0 ? 0 : iArr[iC - 1];
            int i6 = iArr[iC] - i5;
            byte[][] bArr2 = this.V;
            int i7 = iArr[bArr2.length + iC];
            int iMin = Math.min(i4, i6 + i5) - i;
            if (!k16.a(bArr2[iC], (i - i5) + i7, bArr, i2, iMin)) {
                return false;
            }
            i2 += iMin;
            i += iMin;
            iC++;
        }
        return true;
    }

    @Override // defpackage.uy
    public final boolean h(uy uyVar, int i) {
        xv1.f(uyVar, "other");
        if (c() - i >= 0) {
            int iC = i16.c(this, 0);
            int i2 = 0;
            int i3 = 0;
            while (i2 < i) {
                int[] iArr = this.W;
                int i4 = iC == 0 ? 0 : iArr[iC - 1];
                int i5 = iArr[iC] - i4;
                byte[][] bArr = this.V;
                int i6 = iArr[bArr.length + iC];
                int iMin = Math.min(i, i5 + i4) - i2;
                if (uyVar.g(i3, bArr[iC], (i2 - i4) + i6, iMin)) {
                    i3 += iMin;
                    i2 += iMin;
                    iC++;
                }
            }
            return true;
        }
        return false;
    }

    @Override // defpackage.uy
    public final int hashCode() {
        int i = this.S;
        if (i != 0) {
            return i;
        }
        byte[][] bArr = this.V;
        int length = bArr.length;
        int i2 = 0;
        int i3 = 1;
        int i4 = 0;
        while (i2 < length) {
            int[] iArr = this.W;
            int i5 = iArr[length + i2];
            int i6 = iArr[i2];
            byte[] bArr2 = bArr[i2];
            int i7 = (i6 - i4) + i5;
            while (i5 < i7) {
                i3 = (i3 * 31) + bArr2[i5];
                i5++;
            }
            i2++;
            i4 = i6;
        }
        this.S = i3;
        return i3;
    }

    @Override // defpackage.uy
    public final uy i() {
        return new uy(j()).i();
    }

    @Override // defpackage.uy
    public final byte[] j() {
        byte[] bArr = new byte[c()];
        byte[][] bArr2 = this.V;
        int length = bArr2.length;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        while (i < length) {
            int[] iArr = this.W;
            int i4 = iArr[length + i];
            int i5 = iArr[i];
            int i6 = i5 - i2;
            yg.q(bArr2[i], i3, bArr, i4, i4 + i6);
            i3 += i6;
            i++;
            i2 = i5;
        }
        return bArr;
    }

    @Override // defpackage.uy
    public final void l(hx hxVar, int i) {
        int iC = i16.c(this, 0);
        int i2 = 0;
        while (i2 < i) {
            int[] iArr = this.W;
            int i3 = iC == 0 ? 0 : iArr[iC - 1];
            int i4 = iArr[iC] - i3;
            byte[][] bArr = this.V;
            int i5 = iArr[bArr.length + iC];
            int iMin = Math.min(i, i4 + i3) - i2;
            int i6 = (i2 - i3) + i5;
            cr3 cr3Var = new cr3(bArr[iC], i6, i6 + iMin, true);
            cr3 cr3Var2 = hxVar.R;
            if (cr3Var2 == null) {
                cr3Var.g = cr3Var;
                cr3Var.f = cr3Var;
                hxVar.R = cr3Var;
            } else {
                cr3 cr3Var3 = cr3Var2.g;
                xv1.c(cr3Var3);
                cr3Var3.b(cr3Var);
            }
            i2 += iMin;
            iC++;
        }
        hxVar.S += (long) i;
    }

    @Override // defpackage.uy
    public final String toString() {
        return new uy(j()).toString();
    }
}
