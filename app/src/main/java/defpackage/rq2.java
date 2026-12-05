package defpackage;

import java.net.MalformedURLException;
import java.net.URL;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public abstract class rq2 implements Cloneable {
    public static final List T = Collections.EMPTY_LIST;
    public rq2 R;
    public int S;

    public static void w(Appendable appendable, int i, ax0 ax0Var) {
        String strValueOf;
        Appendable appendableAppend = appendable.append('\n');
        int iMin = i * ax0Var.U;
        int i2 = ax0Var.V;
        String[] strArr = a24.a;
        if (!(iMin >= 0)) {
            throw new rw4("width must be >= 0");
        }
        qw4.e(i2 >= -1);
        if (i2 != -1) {
            iMin = Math.min(iMin, i2);
        }
        String[] strArr2 = a24.a;
        if (iMin < 21) {
            strValueOf = strArr2[iMin];
        } else {
            char[] cArr = new char[iMin];
            for (int i3 = 0; i3 < iMin; i3++) {
                cArr[i3] = ' ';
            }
            strValueOf = String.valueOf(cArr);
        }
        appendableAppend.append(strValueOf);
    }

    public String A() {
        return z();
    }

    public String B() {
        StringBuilder sbB = a24.b();
        rq2 rq2VarK = K();
        bx0 bx0Var = rq2VarK instanceof bx0 ? (bx0) rq2VarK : null;
        if (bx0Var == null) {
            bx0Var = new bx0();
        }
        s06.a(new h93(12, sbB, bx0Var.b0, false), this);
        return a24.i(sbB);
    }

    public abstract void C(Appendable appendable, int i, ax0 ax0Var);

    public abstract void D(Appendable appendable, int i, ax0 ax0Var);

    public rq2 E() {
        return this.R;
    }

    public final rq2 F() {
        rq2 rq2Var = this.R;
        if (rq2Var != null && this.S > 0) {
            return (rq2) rq2Var.s().get(this.S - 1);
        }
        return null;
    }

    public final void G(int i) {
        int iN = n();
        if (iN == 0) {
            return;
        }
        List listS = s();
        while (i < iN) {
            ((rq2) listS.get(i)).S = i;
            i++;
        }
    }

    public final void H() {
        rq2 rq2Var = this.R;
        if (rq2Var != null) {
            rq2Var.I(this);
        }
    }

    public void I(rq2 rq2Var) {
        qw4.e(rq2Var.R == this);
        int i = rq2Var.S;
        s().remove(i);
        G(i);
        rq2Var.R = null;
    }

    public final void J(c11 c11Var) {
        qw4.h(c11Var);
        if (this.R == null) {
            this.R = c11Var.R;
        }
        qw4.h(this.R);
        rq2 rq2Var = this.R;
        rq2Var.getClass();
        qw4.e(this.R == rq2Var);
        if (this == c11Var) {
            return;
        }
        rq2 rq2Var2 = c11Var.R;
        if (rq2Var2 != null) {
            rq2Var2.I(c11Var);
        }
        int i = this.S;
        rq2Var.s().set(i, c11Var);
        c11Var.R = rq2Var;
        c11Var.S = i;
        this.R = null;
    }

    public rq2 K() {
        rq2 rq2Var = this;
        while (true) {
            rq2 rq2Var2 = rq2Var.R;
            if (rq2Var2 == null) {
                return rq2Var;
            }
            rq2Var = rq2Var2;
        }
    }

    public final void L(String str) {
        qw4.h(str);
        q(str);
    }

    public String e(String str) {
        qw4.f(str);
        if (!v() || j().p(str) == -1) {
            return "";
        }
        String strL = l();
        String strM = j().m(str);
        Pattern pattern = a24.d;
        String strReplaceAll = pattern.matcher(strL).replaceAll("");
        String strReplaceAll2 = pattern.matcher(strM).replaceAll("");
        try {
            try {
                return a24.j(new URL(strReplaceAll), strReplaceAll2).toExternalForm();
            } catch (MalformedURLException unused) {
                return new URL(strReplaceAll2).toExternalForm();
            }
        } catch (MalformedURLException unused2) {
            return a24.c.matcher(strReplaceAll2).find() ? strReplaceAll2 : "";
        }
    }

    public final boolean equals(Object obj) {
        return this == obj;
    }

    public final void g(int i, rq2... rq2VarArr) {
        if (rq2VarArr.length == 0) {
            return;
        }
        List listS = s();
        rq2 rq2VarE = rq2VarArr[0].E();
        if (rq2VarE != null && rq2VarE.n() == rq2VarArr.length) {
            List listS2 = rq2VarE.s();
            int length = rq2VarArr.length;
            while (true) {
                int i2 = length - 1;
                if (length <= 0) {
                    boolean z = n() == 0;
                    rq2VarE.r();
                    listS.addAll(i, Arrays.asList(rq2VarArr));
                    int length2 = rq2VarArr.length;
                    while (true) {
                        int i3 = length2 - 1;
                        if (length2 <= 0) {
                            break;
                        }
                        rq2VarArr[i3].R = this;
                        length2 = i3;
                    }
                    if (z && rq2VarArr[0].S == 0) {
                        return;
                    }
                    G(i);
                    return;
                }
                if (rq2VarArr[i2] != listS2.get(i2)) {
                    break;
                } else {
                    length = i2;
                }
            }
        }
        for (rq2 rq2Var : rq2VarArr) {
            if (rq2Var == null) {
                throw new rw4("Array must not contain any null objects");
            }
        }
        for (rq2 rq2Var2 : rq2VarArr) {
            rq2Var2.getClass();
            rq2 rq2Var3 = rq2Var2.R;
            if (rq2Var3 != null) {
                rq2Var3.I(rq2Var2);
            }
            rq2Var2.R = this;
        }
        listS.addAll(i, Arrays.asList(rq2VarArr));
        G(i);
    }

    public String h(String str) {
        qw4.h(str);
        if (!v()) {
            return "";
        }
        String strM = j().m(str);
        if (strM.length() > 0) {
            return strM;
        }
        return str.startsWith("abs:") ? e(str.substring(4)) : "";
    }

    public void i(String str, String str2) {
        lx2 lx2Var = u06.a(this).T;
        lx2Var.getClass();
        String strTrim = str.trim();
        if (!lx2Var.b) {
            strTrim = y06.a(strTrim);
        }
        qi qiVarJ = j();
        int iP = qiVarJ.p(strTrim);
        if (iP == -1) {
            qiVarJ.g(strTrim, str2);
            return;
        }
        qiVarJ.T[iP] = str2;
        if (qiVarJ.S[iP].equals(strTrim)) {
            return;
        }
        qiVarJ.S[iP] = strTrim;
    }

    public abstract qi j();

    public abstract String l();

    public final rq2 m(int i) {
        return (rq2) s().get(i);
    }

    public abstract int n();

    @Override // 
    public rq2 o() {
        rq2 rq2VarP = p(null);
        LinkedList linkedList = new LinkedList();
        linkedList.add(rq2VarP);
        while (!linkedList.isEmpty()) {
            rq2 rq2Var = (rq2) linkedList.remove();
            int iN = rq2Var.n();
            for (int i = 0; i < iN; i++) {
                List listS = rq2Var.s();
                rq2 rq2VarP2 = ((rq2) listS.get(i)).p(rq2Var);
                listS.set(i, rq2VarP2);
                linkedList.add(rq2VarP2);
            }
        }
        return rq2VarP;
    }

    public rq2 p(rq2 rq2Var) {
        try {
            rq2 rq2Var2 = (rq2) super.clone();
            rq2Var2.R = rq2Var;
            rq2Var2.S = rq2Var == null ? 0 : this.S;
            if (rq2Var == null && !(this instanceof bx0)) {
                rq2 rq2VarK = K();
                bx0 bx0Var = rq2VarK instanceof bx0 ? (bx0) rq2VarK : null;
                if (bx0Var != null) {
                    bx0 bx0Var2 = new bx0(bx0Var.U.T, bx0Var.l());
                    qi qiVar = bx0Var.X;
                    if (qiVar != null) {
                        bx0Var2.X = qiVar.clone();
                    }
                    bx0Var2.b0 = bx0Var.b0.clone();
                    rq2Var2.R = bx0Var2;
                    bx0Var2.s().add(rq2Var2);
                }
            }
            return rq2Var2;
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }
    }

    public abstract void q(String str);

    public abstract rq2 r();

    public abstract List s();

    public final rq2 t() {
        if (n() == 0) {
            return null;
        }
        return (rq2) s().get(0);
    }

    public String toString() {
        return B();
    }

    public final boolean u(String str) {
        qw4.h(str);
        if (!v()) {
            return false;
        }
        if (str.startsWith("abs:")) {
            String strSubstring = str.substring(4);
            if (j().p(strSubstring) != -1 && !e(strSubstring).isEmpty()) {
                return true;
            }
        }
        return j().p(str) != -1;
    }

    public abstract boolean v();

    public final boolean x(String str) {
        return A().equals(str);
    }

    public final rq2 y() {
        rq2 rq2Var = this.R;
        if (rq2Var == null) {
            return null;
        }
        List listS = rq2Var.s();
        int i = this.S + 1;
        if (listS.size() > i) {
            return (rq2) listS.get(i);
        }
        return null;
    }

    public abstract String z();
}
