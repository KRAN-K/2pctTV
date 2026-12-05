package defpackage;

import java.io.Serializable;
import java.nio.charset.Charset;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public class we6 implements Iterable, Serializable {
    public static final we6 T = new we6(ig6.b);
    public int R = 0;
    public final byte[] S;

    static {
        int i = me6.a;
    }

    public we6(byte[] bArr) {
        bArr.getClass();
        this.S = bArr;
    }

    public static void g(int i) {
        if (((i - 47) | 47) < 0) {
            throw new IndexOutOfBoundsException(cd2.l(i, "End index: 47 >= "));
        }
    }

    public byte d(int i) {
        return this.S[i];
    }

    public byte e(int i) {
        return this.S[i];
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof we6) && f() == ((we6) obj).f()) {
            if (f() == 0) {
                return true;
            }
            if (!(obj instanceof we6)) {
                return obj.equals(this);
            }
            we6 we6Var = (we6) obj;
            int i = this.R;
            int i2 = we6Var.R;
            if (i == 0 || i2 == 0 || i == i2) {
                int iF = f();
                if (iF > we6Var.f()) {
                    throw new IllegalArgumentException("Length too large: " + iF + f());
                }
                if (iF > we6Var.f()) {
                    throw new IllegalArgumentException(t00.k(iF, we6Var.f(), "Ran off end of other: 0, ", ", "));
                }
                byte[] bArr = we6Var.S;
                int i3 = 0;
                int i4 = 0;
                while (i3 < iF) {
                    if (this.S[i3] == bArr[i4]) {
                        i3++;
                        i4++;
                    }
                }
                return true;
            }
        }
        return false;
    }

    public int f() {
        return this.S.length;
    }

    public final int hashCode() {
        int i = this.R;
        if (i != 0) {
            return i;
        }
        int iF = f();
        Charset charset = ig6.a;
        int i2 = iF;
        for (int i3 = 0; i3 < iF; i3++) {
            i2 = (i2 * 31) + this.S[i3];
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

    public final String toString() {
        String strConcat;
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        int iF = f();
        if (f() <= 50) {
            strConcat = p06.d(this);
        } else {
            g(f());
            strConcat = p06.d(new re6(this.S)).concat("...");
        }
        return sc0.i(sc0.m("<ByteString@", hexString, " size=", " contents=\"", iF), strConcat, "\">");
    }
}
