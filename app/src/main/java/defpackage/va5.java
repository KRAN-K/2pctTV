package defpackage;

import java.io.Serializable;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class va5 implements Iterable, Serializable {
    public static final ua5 S = new ua5(rb5.b);
    public int R;

    static {
        int i = sa5.a;
    }

    public static int h(int i, int i2, int i3) {
        int i4 = i2 - i;
        if ((i | i2 | i4 | (i3 - i2)) >= 0) {
            return i4;
        }
        if (i < 0) {
            throw new IndexOutOfBoundsException(t00.o("Beginning index: ", i, " < 0"));
        }
        if (i2 < i) {
            throw new IndexOutOfBoundsException(t00.k(i, i2, "Beginning index larger than ending index: ", ", "));
        }
        throw new IndexOutOfBoundsException(t00.k(i2, i3, "End index: ", " >= "));
    }

    public static ua5 i(int i, byte[] bArr, int i2) {
        h(i, i + i2, bArr.length);
        byte[] bArr2 = new byte[i2];
        System.arraycopy(bArr, i, bArr2, 0, i2);
        return new ua5(bArr2);
    }

    public abstract byte d(int i);

    public abstract byte e(int i);

    public abstract int f();

    public abstract void g(int i, byte[] bArr);

    public final int hashCode() {
        int i = this.R;
        if (i != 0) {
            return i;
        }
        int iF = f();
        ua5 ua5Var = (ua5) this;
        int i2 = iF;
        for (int i3 = 0; i3 < iF; i3++) {
            i2 = (i2 * 31) + ua5Var.T[i3];
        }
        if (i2 == 0) {
            i2 = 1;
        }
        this.R = i2;
        return i2;
    }

    @Override // java.lang.Iterable
    public final /* synthetic */ Iterator iterator() {
        return new pi(this);
    }

    public final byte[] j() {
        int iF = f();
        if (iF == 0) {
            return rb5.b;
        }
        byte[] bArr = new byte[iF];
        g(iF, bArr);
        return bArr;
    }

    public final String toString() {
        String strConcat;
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        int iF = f();
        if (f() <= 50) {
            strConcat = a85.f(this);
        } else {
            ua5 ua5Var = (ua5) this;
            int iH = h(0, 47, ua5Var.f());
            strConcat = a85.f(iH == 0 ? S : new ta5(ua5Var.T, iH)).concat("...");
        }
        return sc0.i(sc0.m("<ByteString@", hexString, " size=", " contents=\"", iF), strConcat, "\">");
    }
}
