package defpackage;

import com.google.mlkit.nl.translate.TranslateLanguage;
import fi.iki.elonen.NanoHTTPD;
import java.io.Reader;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class pn1 extends rk4 {
    public oo1 l;
    public oo1 m;
    public boolean n;
    public c11 o;
    public jc1 p;
    public ArrayList q;
    public ArrayList r;
    public ArrayList s;
    public ff4 t;
    public boolean u;
    public boolean v;
    public final String[] w = {null};
    public static final String[] x = {"applet", "caption", "html", "marquee", "object", "table", "td", "template", TranslateLanguage.THAI};
    public static final String[] y = {"annotation-xml", "mi", "mn", "mo", TranslateLanguage.MALAY, "mtext"};
    public static final String[] z = {"desc", "foreignObject", "title"};
    public static final String[] A = {"ol", "ul"};
    public static final String[] B = {"button"};
    public static final String[] C = {"html", "table"};
    public static final String[] D = {"optgroup", "option"};
    public static final String[] E = {"dd", "dt", "li", "optgroup", "option", "p", "rb", "rp", "rt", "rtc"};
    public static final String[] F = {"caption", "colgroup", "dd", "dt", "li", "optgroup", "option", "p", "rb", "rp", "rt", "rtc", "tbody", "td", "tfoot", TranslateLanguage.THAI, "thead", TranslateLanguage.TURKISH};
    public static final String[] G = {"address", "applet", "area", "article", "aside", "base", "basefont", "bgsound", "blockquote", "body", "br", "button", "caption", "center", "col", "colgroup", "dd", "details", "dir", "div", "dl", "dt", "embed", "fieldset", "figcaption", "figure", "footer", "form", "frame", "frameset", "h1", "h2", "h3", "h4", "h5", "h6", "head", "header", "hgroup", TranslateLanguage.CROATIAN, "html", "iframe", "img", "input", "keygen", "li", "link", "listing", "main", "marquee", "menu", "meta", "nav", "noembed", "noframes", "noscript", "object", "ol", "p", "param", "plaintext", "pre", "script", "search", "section", "select", "source", "style", "summary", "table", "tbody", "td", "template", "textarea", "tfoot", TranslateLanguage.THAI, "thead", "title", TranslateLanguage.TURKISH, "track", "ul", "wbr", "xmp"};
    public static final String[] H = {"annotation-xml", "mi", "mn", "mo", TranslateLanguage.MALAY, "mtext"};
    public static final String[] I = {"mi", "mn", "mo", TranslateLanguage.MALAY, "mtext"};
    public static final String[] J = {"desc", "foreignObject", "title"};

    public static boolean K(c11 c11Var) {
        w84 w84Var = c11Var.U;
        String str = w84Var.T;
        String str2 = w84Var.S;
        str.getClass();
        switch (str) {
            case "http://www.w3.org/1999/xhtml":
                return a24.d(str2, G);
            case "http://www.w3.org/2000/svg":
                return a24.d(str2, J);
            case "http://www.w3.org/1998/Math/MathML":
                return a24.d(str2, H);
            default:
                return false;
        }
    }

    public static boolean M(ArrayList arrayList, c11 c11Var) {
        int size = arrayList.size();
        int i = size - 1;
        int i2 = i >= 256 ? size - 257 : 0;
        while (i >= i2) {
            if (((c11) arrayList.get(i)) == c11Var) {
                return true;
            }
            i--;
        }
        return false;
    }

    public final boolean A(String str) {
        for (int size = this.e.size() - 1; size >= 0; size--) {
            String str2 = ((c11) this.e.get(size)).U.S;
            if (str2.equals(str)) {
                return true;
            }
            if (!a24.d(str2, D)) {
                return false;
            }
        }
        throw new rw4("Should not be reachable");
    }

    public final boolean B(String[] strArr, String[] strArr2, String[] strArr3) {
        int size = this.e.size();
        int i = size - 1;
        int i2 = i > 100 ? size - 101 : 0;
        while (i >= i2) {
            w84 w84Var = ((c11) this.e.get(i)).U;
            String str = w84Var.S;
            String str2 = w84Var.T;
            if (!str2.equals("http://www.w3.org/1999/xhtml")) {
                if (strArr2 == x && ((str2.equals("http://www.w3.org/1998/Math/MathML") && a24.d(str, y)) || (str2.equals("http://www.w3.org/2000/svg") && a24.d(str, z)))) {
                    break;
                }
                i--;
            } else if (!a24.d(str, strArr)) {
                if (a24.d(str, strArr2) || (strArr3 != null && a24.d(str, strArr3))) {
                    break;
                }
                i--;
            } else {
                return true;
            }
        }
        return false;
    }

    public final boolean C(String str) {
        String[] strArr = this.w;
        strArr[0] = str;
        return B(strArr, C, null);
    }

    public final void D(bf4 bf4Var) {
        E(bf4Var, a());
    }

    public final void E(bf4 bf4Var, c11 c11Var) {
        rq2 tm0Var;
        String str = c11Var.U.S;
        String str2 = bf4Var.T;
        if (bf4Var instanceof af4) {
            tm0Var = new yy(str2);
        } else {
            tm0Var = (str.equals("script") || str.equals("style")) ? new tm0(str2) : new ha4(str2);
        }
        c11Var.M(tm0Var);
    }

    public final void F(cf4 cf4Var) {
        String string = cf4Var.U;
        if (string == null) {
            string = cf4Var.T.toString();
        }
        a().M(new qd0(string));
    }

    public final c11 G(gf4 gf4Var) {
        c11 c11VarS = s(gf4Var, "http://www.w3.org/1999/xhtml", false);
        w84 w84Var = c11VarS.U;
        t(c11VarS);
        if (gf4Var.V) {
            if (!w84.b0.containsKey(w84Var.R)) {
                w84Var.X = true;
            } else if (!w84Var.W) {
                kf4 kf4Var = this.c;
                Object[] objArr = {w84Var.S};
                kx2 kx2Var = kf4Var.b;
                if (kx2Var.e()) {
                    kx2Var.add(new v06(kf4Var.a, "Tag [%s] cannot be self closing; not a void tag", objArr));
                }
            }
            this.c.p(bi4.R);
            kf4 kf4Var2 = this.c;
            ff4 ff4Var = this.t;
            ff4Var.v();
            ff4Var.E(w84Var.R);
            kf4Var2.g(ff4Var);
        }
        return c11VarS;
    }

    public final c11 H(gf4 gf4Var) {
        c11 c11VarS = s(gf4Var, "http://www.w3.org/1999/xhtml", false);
        t(c11VarS);
        h();
        return c11VarS;
    }

    public final void I(gf4 gf4Var, String str) {
        c11 c11VarS = s(gf4Var, str, true);
        t(c11VarS);
        if (gf4Var.V) {
            c11VarS.U.X = true;
            h();
        }
    }

    public final void J(gf4 gf4Var, boolean z2, boolean z3) {
        jc1 jc1Var = (jc1) s(gf4Var, "http://www.w3.org/1999/xhtml", false);
        if (!z3 || !L("template")) {
            this.p = jc1Var;
        }
        t(jc1Var);
        if (z2) {
            return;
        }
        h();
    }

    public final boolean L(String str) {
        return x(str) != null;
    }

    public final boolean N(String[] strArr) {
        int size = this.e.size();
        int i = size - 1;
        int i2 = i > 100 ? size - 101 : 0;
        while (i >= i2) {
            if (!a24.d(((c11) this.e.get(i)).U.S, strArr)) {
                return true;
            }
            i--;
        }
        return false;
    }

    public final void O(String str) {
        for (int size = this.e.size() - 1; size >= 0; size--) {
            w84 w84Var = h().U;
            if (w84Var.S.equals(str) && w84Var.T.equals("http://www.w3.org/1999/xhtml")) {
                return;
            }
        }
    }

    public final void P() {
        if (this.r.size() > 0) {
            ArrayList arrayList = this.r;
        }
    }

    public final void Q(oo1 oo1Var) {
        this.r.add(oo1Var);
    }

    public final void R() {
        if (this.e.size() > 256) {
            return;
        }
        boolean z2 = true;
        c11 c11Var = this.q.size() > 0 ? (c11) t00.h(1, this.q) : null;
        if (c11Var == null || M(this.e, c11Var)) {
            return;
        }
        int size = this.q.size();
        int i = size - 12;
        if (i < 0) {
            i = 0;
        }
        int i2 = size - 1;
        int i3 = i2;
        while (i3 != i) {
            i3--;
            c11Var = (c11) this.q.get(i3);
            if (c11Var == null || M(this.e, c11Var)) {
                z2 = false;
                break;
            }
        }
        while (true) {
            if (!z2) {
                i3++;
                c11Var = (c11) this.q.get(i3);
            }
            qw4.h(c11Var);
            c11 c11Var2 = new c11(l(c11Var.z(), c11Var.U.S, "http://www.w3.org/1999/xhtml", this.h), null, c11Var.j().clone());
            t(c11Var2);
            this.q.set(i3, c11Var2);
            if (i3 == i2) {
                return;
            } else {
                z2 = false;
            }
        }
    }

    public final void S(c11 c11Var) {
        for (int size = this.q.size() - 1; size >= 0; size--) {
            if (((c11) this.q.get(size)) == c11Var) {
                this.q.remove(size);
                return;
            }
        }
    }

    public final void T(c11 c11Var) {
        for (int size = this.e.size() - 1; size >= 0; size--) {
            if (((c11) this.e.get(size)) == c11Var) {
                this.e.remove(size);
                return;
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:100:0x0144 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:116:0x0180 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:117:0x0181 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:131:0x0146 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:132:0x014b A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:22:0x004d. Please report as an issue. */
    public final boolean U() {
        int size = this.e.size();
        int i = size - 1;
        int i2 = i >= 256 ? size - 257 : 0;
        oo1 oo1Var = this.l;
        if (this.e.size() == 0) {
            this.l = oo1.X;
        }
        boolean z2 = false;
        while (i >= i2) {
            c11 c11Var = (c11) this.e.get(i);
            if (i == i2) {
                z2 = true;
            }
            String str = c11Var != null ? c11Var.U.S : "";
            if ("http://www.w3.org/1999/xhtml".equals(c11Var.U.T)) {
                str.getClass();
                switch (str) {
                    case "frameset":
                        this.l = oo1.k0;
                        if (this.l != oo1Var) {
                            return true;
                        }
                        return false;
                    case "template":
                        oo1 oo1Var2 = this.r.size() > 0 ? (oo1) t00.h(1, this.r) : null;
                        if (oo1Var2 == null) {
                            throw new rw4("Bug: no template insertion mode on stack!");
                        }
                        this.l = oo1Var2;
                        if (this.l != oo1Var) {
                            return true;
                        }
                        return false;
                    case "select":
                        this.l = oo1.g0;
                        if (this.l != oo1Var) {
                            return true;
                        }
                        return false;
                    case "colgroup":
                        this.l = oo1.c0;
                        if (this.l != oo1Var) {
                            return true;
                        }
                        return false;
                    case "td":
                    case "th":
                        if (z2) {
                            if (z2) {
                                this.l = oo1.X;
                            }
                            break;
                        } else {
                            this.l = oo1.f0;
                        }
                        if (this.l != oo1Var) {
                            return true;
                        }
                        return false;
                    case "tr":
                        this.l = oo1.e0;
                        if (this.l != oo1Var) {
                            return true;
                        }
                        return false;
                    case "body":
                        this.l = oo1.X;
                        if (this.l != oo1Var) {
                            return true;
                        }
                        return false;
                    case "head":
                        if (z2) {
                            if (z2) {
                                this.l = oo1.X;
                            }
                            break;
                        } else {
                            this.l = oo1.U;
                        }
                        if (this.l != oo1Var) {
                            return true;
                        }
                        return false;
                    case "html":
                        this.l = this.o == null ? oo1.T : oo1.W;
                        if (this.l != oo1Var) {
                            return true;
                        }
                        return false;
                    case "table":
                        this.l = oo1.Z;
                        if (this.l != oo1Var) {
                            return true;
                        }
                        return false;
                    case "tbody":
                    case "tfoot":
                    case "thead":
                        this.l = oo1.d0;
                        if (this.l != oo1Var) {
                            return true;
                        }
                        return false;
                    case "caption":
                        this.l = oo1.b0;
                        if (this.l != oo1Var) {
                            return true;
                        }
                        return false;
                    default:
                        if (z2) {
                            this.l = oo1.X;
                            if (this.l != oo1Var) {
                                return true;
                            }
                            return false;
                        }
                        break;
                        break;
                }
            }
            i--;
        }
        if (this.l != oo1Var) {
            return true;
        }
        return false;
    }

    @Override // defpackage.rk4
    public final lx2 d() {
        return lx2.c;
    }

    @Override // defpackage.rk4
    public final void e(Reader reader, String str, mx2 mx2Var) {
        super.e(reader, str, mx2Var);
        this.l = oo1.R;
        this.m = null;
        this.n = false;
        this.o = null;
        this.p = null;
        this.q = new ArrayList();
        this.r = new ArrayList();
        this.s = new ArrayList();
        this.t = new ff4(3, this);
        this.u = true;
        this.v = false;
    }

    @Override // defpackage.rk4
    public final rk4 f() {
        return new pn1();
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0051  */
    /* JADX WARN: Code duplicated, block: B:22:0x0057  */
    /* JADX WARN: Code duplicated, block: B:24:0x005f  */
    /* JADX WARN: Code duplicated, block: B:31:0x0079  */
    /* JADX WARN: Code duplicated, block: B:33:0x0081  */
    /* JADX WARN: Code duplicated, block: B:40:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:42:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:44:0x00b6  */
    @Override // defpackage.rk4
    public final boolean i(zh zhVar) {
        boolean zP = true;
        if (!this.e.isEmpty()) {
            c11 c11VarA = a();
            w84 w84Var = c11VarA.U;
            String str = w84Var.T;
            if (!"http://www.w3.org/1999/xhtml".equals(str)) {
                if ("http://www.w3.org/1998/Math/MathML".equals(w84Var.T) && a24.d(w84Var.S, I)) {
                    if (zhVar.s()) {
                        gf4 gf4Var = (gf4) zhVar;
                        if ("mglyph".equals(gf4Var.U) || "malignmark".equals(gf4Var.U)) {
                            if (zhVar.S != 5) {
                                if ("http://www.w3.org/1998/Math/MathML".equals(str)) {
                                    if (!"http://www.w3.org/1998/Math/MathML".equals(w84Var.T)) {
                                        if (!"http://www.w3.org/2000/svg".equals(w84Var.T)) {
                                        }
                                    } else if (!"http://www.w3.org/2000/svg".equals(w84Var.T)) {
                                    }
                                    zP = zhVar.p();
                                } else {
                                    if (!"http://www.w3.org/1998/Math/MathML".equals(w84Var.T)) {
                                        if (!"http://www.w3.org/2000/svg".equals(w84Var.T)) {
                                        }
                                    } else if (!"http://www.w3.org/2000/svg".equals(w84Var.T)) {
                                    }
                                    zP = zhVar.p();
                                }
                            }
                        }
                    } else if (zhVar.S != 5) {
                        if ("http://www.w3.org/1998/Math/MathML".equals(str)) {
                            if (!"http://www.w3.org/1998/Math/MathML".equals(w84Var.T)) {
                                if (!"http://www.w3.org/2000/svg".equals(w84Var.T)) {
                                }
                            } else if (!"http://www.w3.org/2000/svg".equals(w84Var.T)) {
                            }
                            zP = zhVar.p();
                        } else {
                            if (!"http://www.w3.org/1998/Math/MathML".equals(w84Var.T)) {
                                if (!"http://www.w3.org/2000/svg".equals(w84Var.T)) {
                                }
                            } else if (!"http://www.w3.org/2000/svg".equals(w84Var.T)) {
                            }
                            zP = zhVar.p();
                        }
                    }
                } else if ("http://www.w3.org/1998/Math/MathML".equals(str) || !c11VarA.x("annotation-xml") || !zhVar.s() || !"svg".equals(((gf4) zhVar).U)) {
                    if (!"http://www.w3.org/1998/Math/MathML".equals(w84Var.T) && c11VarA.x("annotation-xml")) {
                        String strB = y06.b(c11VarA.h("encoding"));
                        if (strB.equals(NanoHTTPD.MIME_HTML) || strB.equals("application/xhtml+xml")) {
                            if (!zhVar.s()) {
                            }
                        } else if (!"http://www.w3.org/2000/svg".equals(w84Var.T)) {
                        }
                    } else if (!"http://www.w3.org/2000/svg".equals(w84Var.T) && a24.c(w84Var.R, J)) {
                        if (!zhVar.s() && zhVar.S != 5) {
                        }
                    }
                    zP = zhVar.p();
                }
            }
        }
        return (zP ? this.l : oo1.o0).d(zhVar, this);
    }

    public final c11 m(c11 c11Var) {
        for (int size = this.e.size() - 1; size >= 0; size--) {
            if (((c11) this.e.get(size)) == c11Var) {
                return (c11) this.e.get(size - 1);
            }
        }
        return null;
    }

    public final void n(c11 c11Var) {
        int size = this.q.size();
        int i = size - 13;
        int i2 = 0;
        if (i < 0) {
            i = 0;
        }
        for (int i3 = size - 1; i3 >= i; i3--) {
            c11 c11Var2 = (c11) this.q.get(i3);
            if (c11Var2 == null) {
                return;
            }
            if (c11Var.U.S.equals(c11Var2.U.S) && c11Var.j().equals(c11Var2.j())) {
                i2++;
            }
            if (i2 == 3) {
                this.q.remove(i3);
                return;
            }
        }
    }

    public final void o() {
        while (!this.q.isEmpty()) {
            int size = this.q.size();
            if ((size > 0 ? (c11) this.q.remove(size - 1) : null) == null) {
                return;
            }
        }
    }

    public final void p(String... strArr) {
        for (int size = this.e.size() - 1; size >= 0; size--) {
            c11 c11Var = (c11) this.e.get(size);
            if ("http://www.w3.org/1999/xhtml".equals(c11Var.U.T) && (a24.c(c11Var.U.S, strArr) || c11Var.x("html"))) {
                return;
            }
            h();
        }
    }

    public final void q() {
        p("table", "template");
    }

    public final void r() {
        p(TranslateLanguage.TURKISH, "template");
    }

    public final c11 s(gf4 gf4Var, String str, boolean z2) {
        qi qiVar = gf4Var.W;
        if (!z2) {
            this.h.a(qiVar);
        }
        if (qiVar != null && qiVar.R != 0 && qiVar.j(this.h) > 0) {
            Object[] objArr = {gf4Var.U};
            kx2 kx2Var = this.a.S;
            if (kx2Var.e()) {
                kx2Var.add(new v06(this.b, "Dropped duplicate attribute(s) in tag [%s]", objArr));
            }
        }
        w84 w84VarL = l(gf4Var.T, gf4Var.U, str, z2 ? lx2.d : this.h);
        return w84VarL.S.equals("form") ? new jc1(w84VarL, qiVar) : new c11(w84VarL, null, qiVar);
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0084  */
    /* JADX WARN: Code duplicated, block: B:31:0x0092  */
    /* JADX WARN: Code duplicated, block: B:33:0x00a1  */
    public final void t(c11 c11Var) {
        c11 c11VarM;
        boolean z2;
        jc1 jc1Var;
        w84 w84Var = c11Var.U;
        if (w84Var.Z && (jc1Var = this.p) != null) {
            jc1Var.b0.add(c11Var);
        }
        if (this.a.S.e() && c11Var.u("xmlns") && !c11Var.h("xmlns").equals(w84Var.T)) {
            Object[] objArr = {c11Var.h("xmlns"), w84Var.R};
            kx2 kx2Var = this.a.S;
            if (kx2Var.e()) {
                kx2Var.add(new v06(this.b, "Invalid xmlns attribute [%s] on tag [%s]", objArr));
            }
        }
        if (this.v && a24.d(a().U.S, hi5.z)) {
            c11 c11VarX = x("table");
            if (c11VarX != null) {
                c11VarM = (c11) c11VarX.R;
                if (c11VarM != null) {
                    z2 = true;
                } else {
                    c11VarM = m(c11VarX);
                }
                if (z2) {
                    qw4.h(c11VarX);
                    qw4.h(c11VarX.R);
                    if (c11Var.R == c11VarX.R) {
                        c11Var.H();
                    }
                    c11VarX.R.g(c11VarX.S, c11Var);
                } else {
                    c11VarM.M(c11Var);
                }
            } else {
                c11VarM = (c11) this.e.get(0);
            }
            z2 = false;
            if (z2) {
                qw4.h(c11VarX);
                qw4.h(c11VarX.R);
                if (c11Var.R == c11VarX.R) {
                    c11Var.H();
                }
                c11VarX.R.g(c11VarX.S, c11Var);
            } else {
                c11VarM.M(c11Var);
            }
        } else {
            a().M(c11Var);
        }
        this.e.add(c11Var);
    }

    public final String toString() {
        return "TreeBuilder{currentToken=" + this.g + ", state=" + this.l + ", currentElement=" + a() + '}';
    }

    public final void u(oo1 oo1Var) {
        if (this.a.S.e()) {
            this.a.S.add(new v06(this.b, "Unexpected %s token [%s] when in state [%s]", new Object[]{this.g.getClass().getSimpleName(), this.g, oo1Var}));
        }
    }

    public final void v(String str) {
        while (a24.d(a().U.S, E)) {
            if (str != null && b(str)) {
                return;
            } else {
                h();
            }
        }
    }

    public final void w(boolean z2) {
        String[] strArr = z2 ? F : E;
        while ("http://www.w3.org/1999/xhtml".equals(a().U.T) && a24.d(a().U.S, strArr)) {
            h();
        }
    }

    public final c11 x(String str) {
        int size = this.e.size();
        int i = size - 1;
        int i2 = i >= 256 ? size - 257 : 0;
        while (i >= i2) {
            c11 c11Var = (c11) this.e.get(i);
            w84 w84Var = c11Var.U;
            if (w84Var.S.equals(str) && w84Var.T.equals("http://www.w3.org/1999/xhtml")) {
                return c11Var;
            }
            i--;
        }
        return null;
    }

    public final boolean y(String str) {
        String[] strArr = this.w;
        strArr[0] = str;
        return B(strArr, x, B);
    }

    public final boolean z(String str) {
        String[] strArr = this.w;
        strArr[0] = str;
        return B(strArr, x, null);
    }
}
