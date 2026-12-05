package defpackage;

import androidx.media3.ui.DefaultTimeBar;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import com.google.mlkit.nl.translate.TranslateLanguage;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class pe3 {
    public static final char[] d = {',', '>', '+', '~', ' '};
    public static final String[] e = {"=", "!=", "^=", "$=", "*=", "~="};
    public static final Pattern f = Pattern.compile("(([+-])?(\\d+)?)n(\\s*([+-])?\\s*\\d+)?", 2);
    public static final Pattern g = Pattern.compile("([+-])?(\\d+)");
    public final jf4 a;
    public final String b;
    public final ArrayList c = new ArrayList();

    public pe3(String str) {
        qw4.f(str);
        String strTrim = str.trim();
        this.b = strTrim;
        this.a = new jf4(strTrim);
    }

    public static e51 k(String str) {
        try {
            return new pe3(str).j();
        } catch (IllegalArgumentException e2) {
            throw new bc0(e2.getMessage());
        }
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:39:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:41:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:43:0x00d5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:44:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:46:0x00db  */
    /* JADX WARN: Code duplicated, block: B:47:0x00de  */
    /* JADX WARN: Code duplicated, block: B:49:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:51:0x0105  */
    /* JADX WARN: Code duplicated, block: B:53:0x0117  */
    /* JADX WARN: Code duplicated, block: B:54:0x0128  */
    /* JADX WARN: Code duplicated, block: B:56:0x012c  */
    /* JADX WARN: Code duplicated, block: B:57:0x012f  */
    /* JADX WARN: Code duplicated, block: B:59:0x0144  */
    /* JADX WARN: Code duplicated, block: B:61:0x0157  */
    /* JADX WARN: Code duplicated, block: B:62:0x0166  */
    public final void a(char c) {
        e51 md0Var;
        boolean z;
        e51 e51Var;
        md0 md0Var2;
        Object obj;
        Object obj2;
        o24 o24Var;
        nd0 nd0Var;
        jf4 jf4Var = this.a;
        jf4Var.k();
        StringBuilder sbB = a24.b();
        int i = 0;
        boolean z2 = false;
        while (!jf4Var.q()) {
            if (!jf4Var.u(d)) {
                if (jf4Var.t("(")) {
                    sbB.append("(");
                    sbB.append(jf4Var.f('(', ')'));
                    sbB.append(")");
                } else if (jf4Var.t("[")) {
                    sbB.append("[");
                    sbB.append(jf4Var.f('[', ']'));
                    sbB.append("]");
                } else if (jf4Var.t("\\")) {
                    sbB.append(jf4Var.g());
                    if (!jf4Var.q()) {
                        sbB.append(jf4Var.g());
                    }
                } else {
                    sbB.append(jf4Var.g());
                }
                z2 = true;
            } else if (z2) {
                break;
            } else {
                sbB.append(jf4Var.g());
            }
        }
        e51 e51VarK = k(a24.i(sbB));
        ArrayList arrayList = this.c;
        if (arrayList.size() == 1) {
            md0Var = (e51) arrayList.get(0);
            if ((md0Var instanceof nd0) && c != ',') {
                nd0 nd0Var2 = (nd0) md0Var;
                int i2 = nd0Var2.c;
                e51 e51Var2 = i2 > 0 ? (e51) nd0Var2.a.get(i2 - 1) : null;
                e51Var = md0Var;
                md0Var = e51Var2;
                z = true;
            }
            arrayList.clear();
            if (c != ' ') {
                if (c != '>') {
                    if (md0Var instanceof o24) {
                        o24Var = (o24) md0Var;
                    } else {
                        o24Var = new o24(md0Var);
                    }
                    o24Var.a.add(e51VarK);
                    o24Var.b = e51VarK.a() + o24Var.b;
                    obj = o24Var;
                } else if (c != '~') {
                    md0Var2 = new md0(new q24(md0Var), e51VarK);
                } else if (c != '+') {
                    md0Var2 = new md0(new p24(md0Var), e51VarK);
                } else {
                    if (c == ',') {
                        throw new bc0("Unknown combinator '%s'", Character.valueOf(c));
                    }
                    if (md0Var instanceof nd0) {
                        nd0Var = (nd0) md0Var;
                    } else {
                        nd0 nd0Var3 = new nd0();
                        nd0Var3.a.add(md0Var);
                        nd0Var3.d();
                        nd0Var = nd0Var3;
                    }
                    nd0Var.a.add(e51VarK);
                    nd0Var.d();
                    obj = nd0Var;
                }
                if (z) {
                    nd0 nd0Var4 = (nd0) e51Var;
                    nd0Var4.a.set(nd0Var4.c - 1, obj);
                    nd0Var4.d();
                    obj2 = e51Var;
                } else {
                    obj2 = obj;
                }
                arrayList.add(obj2);
            }
            md0Var2 = new md0(new m24(md0Var, i), e51VarK);
            obj = md0Var2;
            if (z) {
                nd0 nd0Var5 = (nd0) e51Var;
                nd0Var5.a.set(nd0Var5.c - 1, obj);
                nd0Var5.d();
                obj2 = e51Var;
            } else {
                obj2 = obj;
            }
            arrayList.add(obj2);
        }
        md0Var = new md0(arrayList);
        z = false;
        e51Var = md0Var;
        arrayList.clear();
        if (c != ' ') {
            if (c != '>') {
                if (md0Var instanceof o24) {
                    o24Var = (o24) md0Var;
                } else {
                    o24Var = new o24(md0Var);
                }
                o24Var.a.add(e51VarK);
                o24Var.b = e51VarK.a() + o24Var.b;
                obj = o24Var;
            } else if (c != '~') {
                md0Var2 = new md0(new q24(md0Var), e51VarK);
            } else if (c != '+') {
                md0Var2 = new md0(new p24(md0Var), e51VarK);
            } else {
                if (c == ',') {
                    throw new bc0("Unknown combinator '%s'", Character.valueOf(c));
                }
                if (md0Var instanceof nd0) {
                    nd0Var = (nd0) md0Var;
                } else {
                    nd0 nd0Var6 = new nd0();
                    nd0Var6.a.add(md0Var);
                    nd0Var6.d();
                    nd0Var = nd0Var6;
                }
                nd0Var.a.add(e51VarK);
                nd0Var.d();
                obj = nd0Var;
            }
            if (z) {
                nd0 nd0Var7 = (nd0) e51Var;
                nd0Var7.a.set(nd0Var7.c - 1, obj);
                nd0Var7.d();
                obj2 = e51Var;
            } else {
                obj2 = obj;
            }
            arrayList.add(obj2);
        }
        md0Var2 = new md0(new m24(md0Var, i), e51VarK);
        obj = md0Var2;
        if (z) {
            nd0 nd0Var8 = (nd0) e51Var;
            nd0Var8.a.set(nd0Var8.c - 1, obj);
            nd0Var8.d();
            obj2 = e51Var;
        } else {
            obj2 = obj;
        }
        arrayList.add(obj2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final e51 b() {
        byte b;
        jf4 jf4Var = this.a;
        boolean zS = jf4Var.s("#");
        int i = 8;
        boolean z = false;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        Object[] objArr4 = 0;
        Object[] objArr5 = 0;
        Object[] objArr6 = 0;
        Object[] objArr7 = 0;
        Object[] objArr8 = 0;
        Object[] objArr9 = 0;
        Object[] objArr10 = 0;
        Object[] objArr11 = 0;
        String[] strArr = jf4.V;
        if (zS) {
            String strH = jf4Var.h(strArr);
            qw4.f(strH);
            return new v41(strH, i, z);
        }
        int i2 = 2;
        if (jf4Var.s(".")) {
            String strH2 = jf4Var.h(strArr);
            qw4.f(strH2);
            return new v41(strH2.trim(), i2, objArr11 == true ? 1 : 0);
        }
        int i3 = 11;
        int i4 = 10;
        int i5 = 9;
        boolean z2 = true;
        char c = 1;
        char c2 = 1;
        char c3 = 1;
        char c4 = 1;
        char c5 = 1;
        if ((!jf4Var.q() && Character.isLetterOrDigit(((String) jf4Var.T).charAt(jf4Var.S))) || jf4Var.t("*|")) {
            String strB = y06.b(jf4Var.h(jf4.U));
            qw4.f(strB);
            if (!strB.startsWith("*|")) {
                if (!strB.endsWith("|*")) {
                    if (strB.contains("|")) {
                        strB = strB.replace("|", ":");
                    }
                    return new v41(strB, i5, objArr7 == true ? 1 : 0);
                }
                return new v41(strB.substring(0, strB.length() - 2) + ":", i3, objArr8 == true ? 1 : 0);
            }
            String strSubstring = strB.substring(2);
            List listAsList = Arrays.asList(new v41(strSubstring, i5, objArr10 == true ? 1 : 0), new v41(t00.z(":", strSubstring), i4, objArr9 == true ? 1 : 0));
            nd0 nd0Var = new nd0();
            int i6 = nd0Var.c;
            ArrayList arrayList = nd0Var.a;
            if (i6 > 1) {
                arrayList.add(new md0(listAsList));
            } else {
                arrayList.addAll(listAsList);
            }
            nd0Var.d();
            return nd0Var;
        }
        boolean zT = jf4Var.t("[");
        int i7 = 4;
        int i8 = 6;
        int i9 = 3;
        String str = this.b;
        if (zT) {
            jf4 jf4Var2 = new jf4(jf4Var.f('[', ']'));
            int i10 = jf4Var2.S;
            loop0: while (!jf4Var2.q()) {
                for (int i11 = 0; i11 < 6; i11++) {
                    if (jf4Var2.t(e[i11])) {
                        break loop0;
                    }
                }
                jf4Var2.S++;
            }
            String strSubstring2 = ((String) jf4Var2.T).substring(i10, jf4Var2.S);
            qw4.f(strSubstring2);
            jf4Var2.k();
            if (jf4Var2.q()) {
                if (strSubstring2.startsWith("^")) {
                    return new v41(strSubstring2.substring(1), 1);
                }
                return strSubstring2.equals("*") ? new v41("", 1) : new v41(strSubstring2, objArr6 == true ? 1 : 0, objArr5 == true ? 1 : 0);
            }
            if (jf4Var2.s("=")) {
                return new x41(strSubstring2, objArr4 == true ? 1 : 0, jf4Var2.z(), z2);
            }
            if (jf4Var2.s("!=")) {
                return new x41(strSubstring2, i9, jf4Var2.z(), c5 == true ? 1 : 0);
            }
            if (jf4Var2.s("^=")) {
                return new x41(strSubstring2, i7, jf4Var2.z(), objArr3 == true ? 1 : 0);
            }
            if (jf4Var2.s("$=")) {
                return new x41(strSubstring2, i2, jf4Var2.z(), objArr2 == true ? 1 : 0);
            }
            if (jf4Var2.s("*=")) {
                return new x41(strSubstring2, c4 == true ? 1 : 0, jf4Var2.z(), c3 == true ? 1 : 0);
            }
            if (jf4Var2.s("~=")) {
                return new y41(strSubstring2, Pattern.compile(jf4Var2.z()));
            }
            throw new bc0("Could not parse attribute query '%s': unexpected token at '%s'", str, jf4Var2.z());
        }
        if (jf4Var.s("*")) {
            return new u41(objArr == true ? 1 : 0);
        }
        if (!jf4Var.s(":")) {
            throw new bc0("Could not parse query '%s': unexpected token at '%s'", str, jf4Var.z());
        }
        String strH3 = jf4Var.h(strArr);
        strH3.getClass();
        int i12 = 7;
        int i13 = 5;
        byte b2 = -1;
        switch (strH3.hashCode()) {
            case -2141736343:
                if (strH3.equals("containsData")) {
                    b2 = 0;
                }
                break;
            case -2136991809:
                if (strH3.equals("first-child")) {
                    b2 = 1;
                }
                break;
            case -1939921007:
                if (strH3.equals("matchesWholeText")) {
                    b2 = 2;
                }
                break;
            case -1754914063:
                if (strH3.equals("nth-child")) {
                    b2 = 3;
                }
                break;
            case -1629748624:
                if (strH3.equals("nth-last-child")) {
                    b2 = 4;
                }
                break;
            case -947996741:
                if (strH3.equals("only-child")) {
                    b2 = 5;
                }
                break;
            case -897532411:
                if (strH3.equals("nth-of-type")) {
                    b2 = 6;
                }
                break;
            case -872629820:
                if (strH3.equals("nth-last-of-type")) {
                    b2 = 7;
                }
                break;
            case -567445985:
                if (strH3.equals("contains")) {
                    b2 = 8;
                }
                break;
            case -55413797:
                if (strH3.equals("containsWholeOwnText")) {
                    b2 = 9;
                }
                break;
            case 3244:
                if (strH3.equals("eq")) {
                    b2 = 10;
                }
                break;
            case 3309:
                if (strH3.equals("gt")) {
                    b2 = 11;
                }
                break;
            case 3370:
                if (strH3.equals(TranslateLanguage.ICELANDIC)) {
                    b = 12;
                    b2 = b;
                }
                break;
            case 3464:
                if (strH3.equals(TranslateLanguage.LITHUANIAN)) {
                    b = 13;
                    b2 = b;
                }
                break;
            case 103066:
                if (strH3.equals("has")) {
                    b = 14;
                    b2 = b;
                }
                break;
            case 109267:
                if (strH3.equals("not")) {
                    b = 15;
                    b2 = b;
                }
                break;
            case 3506402:
                if (strH3.equals("root")) {
                    b = 16;
                    b2 = b;
                }
                break;
            case 96634189:
                if (strH3.equals("empty")) {
                    b = 17;
                    b2 = b;
                }
                break;
            case 208017639:
                if (strH3.equals("containsOwn")) {
                    b = 18;
                    b2 = b;
                }
                break;
            case 614017170:
                if (strH3.equals("matchText")) {
                    b = 19;
                    b2 = b;
                }
                break;
            case 835834661:
                if (strH3.equals("last-child")) {
                    b = 20;
                    b2 = b;
                }
                break;
            case 840862003:
                if (strH3.equals("matches")) {
                    b = 21;
                    b2 = b;
                }
                break;
            case 1255901423:
                if (strH3.equals("matchesWholeOwnText")) {
                    b = 22;
                    b2 = b;
                }
                break;
            case 1292941139:
                if (strH3.equals("first-of-type")) {
                    b = 23;
                    b2 = b;
                }
                break;
            case 1455900751:
                if (strH3.equals("only-of-type")) {
                    b = 24;
                    b2 = b;
                }
                break;
            case 1870740819:
                if (strH3.equals("matchesOwn")) {
                    b = 25;
                    b2 = b;
                }
                break;
            case 2014184485:
                if (strH3.equals("containsWholeText")) {
                    b = 26;
                    b2 = b;
                }
                break;
            case 2025926969:
                if (strH3.equals("last-of-type")) {
                    b = 27;
                    b2 = b;
                }
                break;
        }
        switch (b2) {
            case 0:
                String strA = jf4.A(d());
                qw4.g(strA, ":containsData(text) query must not be empty");
                return new v41(strA, 3);
            case 1:
                return new u41(i2);
            case 2:
                return i(false);
            case 3:
                return g(false, false);
            case 4:
                return g(true, false);
            case 5:
                return new u41(i7);
            case 6:
                return g(false, true);
            case 7:
                return g(true, true);
            case 8:
                return e(false);
            case 9:
                return f(true);
            case 10:
                return new z41(c(), 0);
            case 11:
                return new z41(c(), 1);
            case 12:
                String strD = d();
                qw4.g(strD, ":is(selector) sub-select must not be empty");
                return new m24(k(strD), c == true ? 1 : 0);
            case 13:
                return new z41(c(), 2);
            case 14:
                String strD2 = d();
                qw4.g(strD2, ":has(selector) sub-select must not be empty");
                return new n24(k(strD2));
            case 15:
                String strD3 = d();
                qw4.g(strD3, ":not(selector) subselect must not be empty");
                return new m24(k(strD3), i2);
            case 16:
                return new u41(i8);
            case 17:
                return new u41(c2 == true ? 1 : 0);
            case 18:
                return e(true);
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                return new u41(i12);
            case 20:
                return new u41(i9);
            case 21:
                return h(false);
            case 22:
                return i(true);
            case 23:
                return new a51(0, 1, 3);
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                return new u41(i13);
            case 25:
                return h(true);
            case DefaultTimeBar.DEFAULT_TOUCH_TARGET_HEIGHT_DP /* 26 */:
                return f(false);
            case 27:
                return new b51(0, 1, 2);
            default:
                throw new bc0("Could not parse query '%s': unexpected token at '%s'", str, jf4Var.z());
        }
    }

    public final int c() {
        String strTrim = d().trim();
        String[] strArr = a24.a;
        boolean z = false;
        if (strTrim != null && strTrim.length() != 0) {
            int length = strTrim.length();
            for (int i = 0; i < length; i++) {
                if (Character.isDigit(strTrim.codePointAt(i))) {
                }
            }
            z = true;
        }
        if (z) {
            return Integer.parseInt(strTrim);
        }
        throw new rw4("Index must be numeric");
    }

    public final String d() {
        return this.a.f('(', ')');
    }

    public final e51 e(boolean z) {
        String str = z ? ":containsOwn" : ":contains";
        String strA = jf4.A(d());
        qw4.g(strA, str.concat("(text) query must not be empty"));
        return z ? new v41(strA, 4) : new v41(strA, 5);
    }

    public final e51 f(boolean z) {
        String str = z ? ":containsWholeOwnText" : ":containsWholeText";
        String strA = jf4.A(d());
        qw4.g(strA, str.concat("(text) query must not be empty"));
        return z ? new v41(strA, 6, false) : new v41(strA, 7, false);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001d A[PHI: r3
  0x001d: PHI (r3v7 int) = (r3v0 int), (r3v5 int) binds: [B:6:0x001b, B:18:0x0057] A[DONT_GENERATE, DONT_INLINE]] */
    public final c51 g(boolean z, boolean z2) {
        String strB = y06.b(d());
        int i = 1;
        int i2 = 2;
        if (!"odd".equals(strB)) {
            if ("even".equals(strB)) {
                i = 0;
            } else {
                Matcher matcher = f.matcher(strB);
                if (matcher.matches()) {
                    if (matcher.group(3) != null) {
                        i2 = Integer.parseInt(matcher.group(1).replaceFirst("^\\+", ""));
                    } else {
                        i2 = "-".equals(matcher.group(2)) ? -1 : 1;
                    }
                    if (matcher.group(4) != null) {
                        i = Integer.parseInt(matcher.group(4).replaceFirst("^\\+", ""));
                    } else {
                        i = 0;
                    }
                } else {
                    Matcher matcher2 = g.matcher(strB);
                    if (!matcher2.matches()) {
                        throw new bc0("Could not parse nth-index '%s': unexpected format", strB);
                    }
                    i = Integer.parseInt(matcher2.group().replaceFirst("^\\+", ""));
                    i2 = 0;
                }
            }
        }
        if (z2) {
            return z ? new c51(i2, i, 2) : new c51(i2, i, 3);
        }
        return z ? new c51(i2, i, 1) : new c51(i2, i, 0);
    }

    public final e51 h(boolean z) {
        String str = z ? ":matchesOwn" : ":matches";
        String strD = d();
        qw4.g(strD, str.concat("(regex) query must not be empty"));
        return z ? new d51(Pattern.compile(strD), 1) : new d51(Pattern.compile(strD), 0);
    }

    public final e51 i(boolean z) {
        String str = z ? ":matchesWholeOwnText" : ":matchesWholeText";
        String strD = d();
        qw4.g(strD, str.concat("(regex) query must not be empty"));
        return z ? new d51(Pattern.compile(strD), 2) : new d51(Pattern.compile(strD), 3);
    }

    public final e51 j() {
        jf4 jf4Var = this.a;
        jf4Var.k();
        char[] cArr = d;
        boolean zU = jf4Var.u(cArr);
        ArrayList arrayList = this.c;
        if (zU) {
            arrayList.add(new u41(8));
            a(jf4Var.g());
        } else {
            arrayList.add(b());
        }
        while (!jf4Var.q()) {
            boolean zK = jf4Var.k();
            if (jf4Var.u(cArr)) {
                a(jf4Var.g());
            } else if (zK) {
                a(' ');
            } else {
                arrayList.add(b());
            }
        }
        return arrayList.size() == 1 ? (e51) arrayList.get(0) : new md0(arrayList);
    }

    public final String toString() {
        return this.b;
    }
}
