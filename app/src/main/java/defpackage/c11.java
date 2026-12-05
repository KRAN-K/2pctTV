package defpackage;

import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.function.Consumer;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public class c11 extends rq2 implements Iterable {
    public static final List Y = Collections.EMPTY_LIST;
    public static final Pattern Z = Pattern.compile("\\s+");
    public static final String a0 = "/baseUri";
    public final w84 U;
    public WeakReference V;
    public List W;
    public qi X;

    public c11(w84 w84Var, String str, qi qiVar) {
        qw4.h(w84Var);
        this.W = rq2.T;
        this.X = qiVar;
        this.U = w84Var;
        if (str != null) {
            L(str);
        }
    }

    public static boolean Z(rq2 rq2Var) {
        if (rq2Var instanceof c11) {
            c11 c11Var = (c11) rq2Var;
            int i = 0;
            while (!c11Var.U.Y) {
                c11Var = (c11) c11Var.R;
                i++;
                if (i >= 6 || c11Var == null) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // defpackage.rq2
    public final String A() {
        return this.U.S;
    }

    @Override // defpackage.rq2
    public void C(Appendable appendable, int i, ax0 ax0Var) throws IOException {
        boolean z;
        if (c0(ax0Var) && (!(appendable instanceof StringBuilder) || ((StringBuilder) appendable).length() > 0)) {
            rq2.w(appendable, i, ax0Var);
        }
        Appendable appendableAppend = appendable.append('<');
        int i2 = ax0Var.W;
        w84 w84Var = this.U;
        appendableAppend.append(i2 == 2 ? w84Var.R.replace('<', '_') : w84Var.R);
        qi qiVar = this.X;
        if (qiVar != null) {
            qiVar.n(appendable, ax0Var);
        }
        if (!this.W.isEmpty() || (!(z = w84Var.W) && !w84Var.X)) {
            appendable.append('>');
        } else if (ax0Var.W == 1 && z) {
            appendable.append('>');
        } else {
            appendable.append(" />");
        }
    }

    @Override // defpackage.rq2
    public void D(Appendable appendable, int i, ax0 ax0Var) throws IOException {
        boolean zIsEmpty = this.W.isEmpty();
        w84 w84Var = this.U;
        if (zIsEmpty && (w84Var.W || w84Var.X)) {
            return;
        }
        if (ax0Var.T && !this.W.isEmpty() && w84Var.V && !Z(this.R)) {
            rq2.w(appendable, i, ax0Var);
        }
        appendable.append("</").append(ax0Var.W == 2 ? w84Var.R.replace('<', '_') : w84Var.R).append('>');
    }

    @Override // defpackage.rq2
    public final rq2 E() {
        return (c11) this.R;
    }

    @Override // defpackage.rq2
    public final rq2 K() {
        rq2 rq2Var = this;
        while (true) {
            rq2 rq2Var2 = rq2Var.R;
            if (rq2Var2 == null) {
                return (c11) rq2Var;
            }
            rq2Var = rq2Var2;
        }
    }

    public final void M(rq2 rq2Var) {
        qw4.h(rq2Var);
        rq2 rq2Var2 = rq2Var.R;
        if (rq2Var2 != null) {
            rq2Var2.I(rq2Var);
        }
        rq2Var.R = this;
        s();
        this.W.add(rq2Var);
        rq2Var.S = this.W.size() - 1;
    }

    public final c11 N(String str) {
        c11 c11Var = new c11(w84.b(str, y06.b(str), this.U.T, u06.a(this).T), l(), null);
        M(c11Var);
        return c11Var;
    }

    public final List O() {
        List list;
        if (this.W.size() == 0) {
            return Y;
        }
        WeakReference weakReference = this.V;
        if (weakReference != null && (list = (List) weakReference.get()) != null) {
            return list;
        }
        int size = this.W.size();
        ArrayList arrayList = new ArrayList(size);
        for (int i = 0; i < size; i++) {
            rq2 rq2Var = (rq2) this.W.get(i);
            if (rq2Var instanceof c11) {
                arrayList.add((c11) rq2Var);
            }
        }
        this.V = new WeakReference(arrayList);
        return arrayList;
    }

    public final LinkedHashSet P() {
        LinkedHashSet linkedHashSet = new LinkedHashSet(Arrays.asList(Z.split(h("class").trim())));
        linkedHashSet.remove("");
        return linkedHashSet;
    }

    @Override // defpackage.rq2
    /* JADX INFO: renamed from: Q, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public c11 o() {
        return (c11) super.o();
    }

    public final String R() {
        StringBuilder sbB = a24.b();
        s06.a(new l7(sbB, 15), this);
        return a24.i(sbB);
    }

    public final int S() {
        rq2 rq2Var = this.R;
        if (((c11) rq2Var) == null) {
            return 0;
        }
        List listO = ((c11) rq2Var).O();
        int size = listO.size();
        for (int i = 0; i < size; i++) {
            if (listO.get(i) == this) {
                return i;
            }
        }
        return 0;
    }

    public final c11 T() {
        for (rq2 rq2VarT = t(); rq2VarT != null; rq2VarT = rq2VarT.y()) {
            if (rq2VarT instanceof c11) {
                return (c11) rq2VarT;
            }
        }
        return null;
    }

    public final boolean U(String str) {
        String str2;
        qi qiVar = this.X;
        if (qiVar == null) {
            return false;
        }
        String strM = qiVar.m("class");
        int length = strM.length();
        int length2 = str.length();
        if (length != 0 && length >= length2) {
            if (length == length2) {
                return str.equalsIgnoreCase(strM);
            }
            int i = 0;
            boolean z = false;
            int i2 = 0;
            while (i < length) {
                if (!Character.isWhitespace(strM.charAt(i))) {
                    str2 = str;
                    if (!z) {
                        i2 = i;
                        z = true;
                    }
                } else if (z) {
                    if (i - i2 == length2) {
                        str2 = str;
                        if (strM.regionMatches(true, i2, str2, 0, length2)) {
                            return true;
                        }
                    } else {
                        str2 = str;
                    }
                    z = false;
                } else {
                    str2 = str;
                }
                i++;
                str = str2;
            }
            String str3 = str;
            if (z && length - i2 == length2) {
                return strM.regionMatches(true, i2, str3, 0, length2);
            }
        }
        return false;
    }

    public final String V() {
        bx0 bx0Var;
        StringBuilder sbB = a24.b();
        int size = this.W.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                break;
            }
            rq2 rq2Var = (rq2) this.W.get(i);
            rq2 rq2VarK = rq2Var.K();
            bx0Var = rq2VarK instanceof bx0 ? (bx0) rq2VarK : null;
            if (bx0Var == null) {
                bx0Var = new bx0();
            }
            s06.a(new h93(12, sbB, bx0Var.b0, false), rq2Var);
            i++;
        }
        String strI = a24.i(sbB);
        rq2 rq2VarK2 = K();
        bx0Var = rq2VarK2 instanceof bx0 ? (bx0) rq2VarK2 : null;
        return (bx0Var != null ? bx0Var.b0 : new bx0().b0).T ? strI.trim() : strI;
    }

    public final c11 W() {
        rq2 rq2VarY = this;
        do {
            rq2VarY = rq2VarY.y();
            if (rq2VarY == null) {
                return null;
            }
        } while (!(rq2VarY instanceof c11));
        return (c11) rq2VarY;
    }

    public final String X() {
        StringBuilder sbB = a24.b();
        for (int i = 0; i < this.W.size(); i++) {
            rq2 rq2Var = (rq2) this.W.get(i);
            if (rq2Var instanceof ha4) {
                ha4 ha4Var = (ha4) rq2Var;
                String strM = ha4Var.M();
                if (Z(ha4Var.R) || (ha4Var instanceof yy)) {
                    sbB.append(strM);
                } else {
                    a24.a(strM, sbB, ha4.P(sbB));
                }
            } else if (rq2Var.x("br") && !ha4.P(sbB)) {
                sbB.append(" ");
            }
        }
        return a24.i(sbB).trim();
    }

    public final f11 Y() {
        f11 f11Var = new f11();
        for (c11 c11Var = (c11) this.R; c11Var != null && !c11Var.x("#root"); c11Var = (c11) c11Var.R) {
            f11Var.add(c11Var);
        }
        return f11Var;
    }

    public final f11 a0(String str) {
        qw4.f(str);
        e51 e51VarK = pe3.k(str);
        qw4.h(e51VarK);
        return (f11) w66.c(e51VarK, this).collect(Collectors.toCollection(new r80(2)));
    }

    public final c11 b0(String str) {
        qw4.f(str);
        return (c11) w66.c(pe3.k(str), this).findFirst().orElse(null);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0043  */
    /* JADX WARN: Code duplicated, block: B:38:? A[RETURN, SYNTHETIC] */
    public final boolean c0(ax0 ax0Var) {
        c11 c11Var;
        int i;
        c11 c11Var2;
        if (!ax0Var.T) {
            return false;
        }
        boolean z = this.U.U;
        if (!z && ((c11Var2 = (c11) this.R) == null || !c11Var2.U.V)) {
            return false;
        }
        if (!z && (((c11Var = (c11) this.R) == null || c11Var.U.U) && (i = this.S) != 0)) {
            if (i == 1) {
                rq2 rq2VarF = F();
                if (!(rq2VarF instanceof ha4) || !a24.e(((ha4) rq2VarF).M())) {
                    if (!x("br")) {
                        return false;
                    }
                }
            } else if (!x("br")) {
                return false;
            }
        }
        return !Z(this.R);
    }

    public final String d0() {
        StringBuilder sbB = a24.b();
        s06.a(new b11(sbB, 0), this);
        return a24.i(sbB).trim();
    }

    @Override // java.lang.Iterable
    public final void forEach(Consumer consumer) {
        u06.b(this, c11.class).forEach(consumer);
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new sq2(this, c11.class);
    }

    @Override // defpackage.rq2
    public final qi j() {
        if (this.X == null) {
            this.X = new qi();
        }
        return this.X;
    }

    @Override // defpackage.rq2
    public final String l() {
        for (c11 c11Var = this; c11Var != null; c11Var = (c11) c11Var.R) {
            qi qiVar = c11Var.X;
            if (qiVar != null) {
                String str = a0;
                if (qiVar.o(str) != -1) {
                    return c11Var.X.l(str);
                }
            }
        }
        return "";
    }

    @Override // defpackage.rq2
    public final int n() {
        return this.W.size();
    }

    @Override // defpackage.rq2
    public final rq2 p(rq2 rq2Var) {
        c11 c11Var = (c11) super.p(rq2Var);
        qi qiVar = this.X;
        c11Var.X = qiVar != null ? qiVar.clone() : null;
        a11 a11Var = new a11(c11Var, this.W.size());
        c11Var.W = a11Var;
        a11Var.addAll(this.W);
        return c11Var;
    }

    @Override // defpackage.rq2
    public final void q(String str) {
        j().r(a0, str);
    }

    @Override // defpackage.rq2
    public final rq2 r() {
        Iterator it = this.W.iterator();
        while (it.hasNext()) {
            ((rq2) it.next()).R = null;
        }
        this.W.clear();
        return this;
    }

    @Override // defpackage.rq2
    public final List s() {
        if (this.W == rq2.T) {
            this.W = new a11(this, 4);
        }
        return this.W;
    }

    @Override // defpackage.rq2
    public final boolean v() {
        return this.X != null;
    }

    @Override // defpackage.rq2
    public String z() {
        return this.U.R;
    }
}
