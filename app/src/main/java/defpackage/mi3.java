package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class mi3 implements Serializable {
    public final Pattern R;

    public mi3(String str, ni3 ni3Var) {
        Pattern patternCompile = Pattern.compile(str, hl0.y(ni3Var.R));
        xv1.e(patternCompile, "compile(...)");
        this.R = patternCompile;
    }

    public static ia1 c(mi3 mi3Var, CharSequence charSequence) {
        mi3Var.getClass();
        xv1.f(charSequence, "input");
        if (charSequence.length() >= 0) {
            return new ia1(new s(mi3Var, charSequence, 21), li3.R);
        }
        StringBuilder sbL = sc0.l(0, "Start index out of bounds: ", ", input length: ");
        sbL.append(charSequence.length());
        throw new IndexOutOfBoundsException(sbL.toString());
    }

    public final boolean a(CharSequence charSequence) {
        xv1.f(charSequence, "input");
        return this.R.matcher(charSequence).find();
    }

    public final b92 b(CharSequence charSequence) {
        xv1.f(charSequence, "input");
        Matcher matcher = this.R.matcher(charSequence);
        xv1.e(matcher, "matcher(...)");
        return b56.a(matcher, 0, charSequence);
    }

    public final boolean d(String str) {
        xv1.f(str, "input");
        return this.R.matcher(str).matches();
    }

    public final String e(CharSequence charSequence, String str) {
        xv1.f(charSequence, "input");
        String strReplaceAll = this.R.matcher(charSequence).replaceAll(str);
        xv1.e(strReplaceAll, "replaceAll(...)");
        return strReplaceAll;
    }

    public final String f(String str, df1 df1Var) {
        xv1.f(str, "input");
        xv1.f(df1Var, "transform");
        b92 b92VarB = b(str);
        if (b92VarB == null) {
            return str.toString();
        }
        int length = str.length();
        StringBuilder sb = new StringBuilder(length);
        int i = 0;
        do {
            sb.append((CharSequence) str, i, b92VarB.b().R);
            sb.append((CharSequence) df1Var.invoke(b92VarB));
            i = b92VarB.b().S + 1;
            b92VarB = b92VarB.d();
            if (i >= length) {
                break;
            }
        } while (b92VarB != null);
        if (i < length) {
            sb.append((CharSequence) str, i, length);
        }
        String string = sb.toString();
        xv1.e(string, "toString(...)");
        return string;
    }

    public final List g(String str) {
        xv1.f(str, "input");
        int iEnd = 0;
        c24.W(0);
        Matcher matcher = this.R.matcher(str);
        if (!matcher.find()) {
            return v66.p(str.toString());
        }
        ArrayList arrayList = new ArrayList(10);
        do {
            arrayList.add(str.subSequence(iEnd, matcher.start()).toString());
            iEnd = matcher.end();
        } while (matcher.find());
        arrayList.add(str.subSequence(iEnd, str.length()).toString());
        return arrayList;
    }

    public final String toString() {
        String string = this.R.toString();
        xv1.e(string, "toString(...)");
        return string;
    }

    public mi3(String str) {
        xv1.f(str, "pattern");
        Pattern patternCompile = Pattern.compile(str);
        xv1.e(patternCompile, "compile(...)");
        this.R = patternCompile;
    }

    public mi3(String str, Set set) {
        Iterator it = set.iterator();
        int i = 0;
        while (it.hasNext()) {
            i |= ((ni3) ((cb1) it.next())).R;
        }
        Pattern patternCompile = Pattern.compile(str, hl0.y(i));
        xv1.e(patternCompile, "compile(...)");
        this.R = patternCompile;
    }
}
