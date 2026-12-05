package defpackage;

import java.io.IOException;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class qi implements Iterable, Cloneable {
    public int R = 0;
    public String[] S = new String[3];
    public Object[] T = new Object[3];

    public static boolean q(String str) {
        return str.length() > 1 && str.charAt(0) == '/';
    }

    public final void e(qi qiVar) {
        int i = qiVar.R;
        if (i == 0) {
            return;
        }
        h(this.R + i);
        boolean z = this.R != 0;
        pi piVar = new pi(qiVar);
        while (piVar.hasNext()) {
            oi oiVar = (oi) piVar.next();
            String str = oiVar.R;
            if (z) {
                String str2 = oiVar.S;
                r(str, str2 != null ? str2 : "");
                oiVar.T = this;
            } else {
                String str3 = oiVar.S;
                g(str, str3 != null ? str3 : "");
            }
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || qi.class != obj.getClass()) {
            return false;
        }
        qi qiVar = (qi) obj;
        if (this.R != qiVar.R) {
            return false;
        }
        for (int i = 0; i < this.R; i++) {
            int iO = qiVar.o(this.S[i]);
            if (iO == -1 || !Objects.equals(this.T[i], qiVar.T[iO])) {
                return false;
            }
        }
        return true;
    }

    public final void g(String str, Serializable serializable) {
        h(this.R + 1);
        String[] strArr = this.S;
        int i = this.R;
        strArr[i] = str;
        this.T[i] = serializable;
        this.R = i + 1;
    }

    public final void h(int i) {
        qw4.e(i >= this.R);
        String[] strArr = this.S;
        int length = strArr.length;
        if (length >= i) {
            return;
        }
        int i2 = length >= 3 ? this.R * 2 : 3;
        if (i <= i2) {
            i = i2;
        }
        this.S = (String[]) Arrays.copyOf(strArr, i);
        this.T = Arrays.copyOf(this.T, i);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.T) + (((this.R * 31) + Arrays.hashCode(this.S)) * 31);
    }

    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public final qi clone() {
        try {
            qi qiVar = (qi) super.clone();
            qiVar.R = this.R;
            qiVar.S = (String[]) Arrays.copyOf(this.S, this.R);
            qiVar.T = Arrays.copyOf(this.T, this.R);
            return qiVar;
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new pi(this);
    }

    public final int j(lx2 lx2Var) {
        int i = 0;
        if (this.R == 0) {
            return 0;
        }
        boolean z = lx2Var.b;
        int i2 = 0;
        while (i < this.R) {
            String str = this.S[i];
            i++;
            int i3 = i;
            while (i3 < this.R) {
                if ((z && str.equals(this.S[i3])) || (!z && str.equalsIgnoreCase(this.S[i3]))) {
                    i2++;
                    s(i3);
                    i3--;
                }
                i3++;
            }
        }
        return i2;
    }

    public final String l(String str) {
        Object obj;
        int iO = o(str);
        return (iO == -1 || (obj = this.T[iO]) == null) ? "" : (String) obj;
    }

    public final String m(String str) {
        Object obj;
        int iP = p(str);
        return (iP == -1 || (obj = this.T[iP]) == null) ? "" : (String) obj;
    }

    public final void n(Appendable appendable, ax0 ax0Var) {
        String strA;
        int i = this.R;
        for (int i2 = 0; i2 < i; i2++) {
            String str = this.S[i2];
            if (!q(str) && (strA = oi.a(ax0Var.W, str)) != null) {
                oi.b(strA, (String) this.T[i2], appendable.append(' '), ax0Var);
            }
        }
    }

    public final int o(String str) {
        qw4.h(str);
        for (int i = 0; i < this.R; i++) {
            if (str.equals(this.S[i])) {
                return i;
            }
        }
        return -1;
    }

    public final int p(String str) {
        qw4.h(str);
        for (int i = 0; i < this.R; i++) {
            if (str.equalsIgnoreCase(this.S[i])) {
                return i;
            }
        }
        return -1;
    }

    public final void r(String str, String str2) {
        qw4.h(str);
        int iO = o(str);
        if (iO != -1) {
            this.T[iO] = str2;
        } else {
            g(str, str2);
        }
    }

    public final void s(int i) {
        int i2 = this.R;
        if (i >= i2) {
            throw new rw4("Must be false");
        }
        int i3 = (i2 - i) - 1;
        if (i3 > 0) {
            String[] strArr = this.S;
            int i4 = i + 1;
            System.arraycopy(strArr, i4, strArr, i, i3);
            Object[] objArr = this.T;
            System.arraycopy(objArr, i4, objArr, i, i3);
        }
        int i5 = this.R - 1;
        this.R = i5;
        this.S[i5] = null;
        this.T[i5] = null;
    }

    public final String toString() {
        StringBuilder sbB = a24.b();
        try {
            n(sbB, new bx0().b0);
            return a24.i(sbB);
        } catch (IOException e) {
            throw new ke0(e);
        }
    }
}
