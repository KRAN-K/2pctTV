package defpackage;

import java.net.URI;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class cq1 {
    public static final char[] k = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final int e;
    public final ArrayList f;
    public final List g;
    public final String h;
    public final String i;
    public final boolean j;

    public cq1(String str, String str2, String str3, String str4, int i, ArrayList arrayList, ArrayList arrayList2, String str5, String str6) {
        xv1.f(str, "scheme");
        xv1.f(str4, "host");
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = i;
        this.f = arrayList;
        this.g = arrayList2;
        this.h = str5;
        this.i = str6;
        this.j = str.equals("https");
    }

    public final String a() {
        if (this.c.length() == 0) {
            return "";
        }
        int length = this.a.length() + 3;
        String str = this.i;
        String strSubstring = str.substring(c24.G(str, ':', length, 4) + 1, c24.G(str, '@', 0, 6));
        xv1.e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return strSubstring;
    }

    public final String b() {
        int length = this.a.length() + 3;
        String str = this.i;
        int iG = c24.G(str, '/', length, 4);
        String strSubstring = str.substring(iG, kw4.f(iG, str.length(), str, "?#"));
        xv1.e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return strSubstring;
    }

    public final ArrayList c() {
        int length = this.a.length() + 3;
        String str = this.i;
        int iG = c24.G(str, '/', length, 4);
        int iF = kw4.f(iG, str.length(), str, "?#");
        ArrayList arrayList = new ArrayList();
        while (iG < iF) {
            int i = iG + 1;
            int iG2 = kw4.g(str, '/', i, iF);
            String strSubstring = str.substring(i, iG2);
            xv1.e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
            arrayList.add(strSubstring);
            iG = iG2;
        }
        return arrayList;
    }

    public final String d() {
        if (this.g == null) {
            return null;
        }
        String str = this.i;
        int iG = c24.G(str, '?', 0, 6) + 1;
        String strSubstring = str.substring(iG, kw4.g(str, '#', iG, str.length()));
        xv1.e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return strSubstring;
    }

    public final String e() {
        if (this.b.length() == 0) {
            return "";
        }
        int length = this.a.length() + 3;
        String str = this.i;
        String strSubstring = str.substring(length, kw4.f(length, str.length(), str, ":@"));
        xv1.e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return strSubstring;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof cq1) && xv1.a(((cq1) obj).i, this.i);
    }

    public final bq1 f() {
        int i;
        bq1 bq1Var = new bq1();
        String str = this.a;
        bq1Var.a = str;
        bq1Var.b = e();
        bq1Var.c = a();
        bq1Var.d = this.d;
        xv1.f(str, "scheme");
        if (str.equals("http")) {
            i = 80;
        } else {
            i = str.equals("https") ? 443 : -1;
        }
        int i2 = this.e;
        bq1Var.e = i2 != i ? i2 : -1;
        ArrayList arrayList = bq1Var.f;
        arrayList.clear();
        arrayList.addAll(c());
        String strD = d();
        String strSubstring = null;
        bq1Var.g = strD != null ? hl0.F(hl0.z(0, 0, 211, strD, " \"'<>#")) : null;
        if (this.h != null) {
            String str2 = this.i;
            strSubstring = str2.substring(c24.G(str2, '#', 0, 6) + 1);
            xv1.e(strSubstring, "this as java.lang.String).substring(startIndex)");
        }
        bq1Var.h = strSubstring;
        return bq1Var;
    }

    public final bq1 g(String str) {
        xv1.f(str, "link");
        try {
            bq1 bq1Var = new bq1();
            bq1Var.f(this, str);
            return bq1Var;
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }

    public final String h(String str) {
        List list = this.g;
        if (list == null) {
            return null;
        }
        kv1 kv1VarG = q46.g(q46.h(0, list.size()), 2);
        int i = kv1VarG.R;
        int i2 = kv1VarG.S;
        int i3 = kv1VarG.T;
        if ((i3 <= 0 || i > i2) && (i3 >= 0 || i2 > i)) {
            return null;
        }
        while (!str.equals(list.get(i))) {
            if (i == i2) {
                return null;
            }
            i += i3;
        }
        return (String) list.get(i + 1);
    }

    public final int hashCode() {
        return this.i.hashCode();
    }

    public final String i() {
        bq1 bq1VarG = g("/...");
        xv1.c(bq1VarG);
        bq1VarG.b = hl0.z(0, 0, 251, "", " \"':;<=>@[]^`{}|/\\?#");
        bq1VarG.c = hl0.z(0, 0, 251, "", " \"':;<=>@[]^`{}|/\\?#");
        return bq1VarG.c().i;
    }

    public final cq1 j(String str) {
        xv1.f(str, "link");
        bq1 bq1VarG = g(str);
        if (bq1VarG != null) {
            return bq1VarG.c();
        }
        return null;
    }

    public final URI k() {
        bq1 bq1VarF = f();
        ArrayList arrayList = bq1VarF.f;
        String str = bq1VarF.d;
        bq1VarF.d = str != null ? cd2.r("[\"<>^`{|}]", "compile(...)", str, "", "replaceAll(...)") : null;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            arrayList.set(i, hl0.z(0, 0, 227, (String) arrayList.get(i), "[]"));
        }
        ArrayList arrayList2 = bq1VarF.g;
        if (arrayList2 != null) {
            int size2 = arrayList2.size();
            for (int i2 = 0; i2 < size2; i2++) {
                String str2 = (String) arrayList2.get(i2);
                arrayList2.set(i2, str2 != null ? hl0.z(0, 0, 195, str2, "\\^`{|}") : null);
            }
        }
        String str3 = bq1VarF.h;
        bq1VarF.h = str3 != null ? hl0.z(0, 0, 163, str3, " \"#<>\\^`{|}") : null;
        String string = bq1VarF.toString();
        try {
            return new URI(string);
        } catch (URISyntaxException e) {
            try {
                Pattern patternCompile = Pattern.compile("[\\u0000-\\u001F\\u007F-\\u009F\\p{javaWhitespace}]");
                xv1.e(patternCompile, "compile(...)");
                String strReplaceAll = patternCompile.matcher(string).replaceAll("");
                xv1.e(strReplaceAll, "replaceAll(...)");
                URI uriCreate = URI.create(strReplaceAll);
                xv1.e(uriCreate, "{\n      // Unlikely edge…Unexpected!\n      }\n    }");
                return uriCreate;
            } catch (Exception unused) {
                throw new RuntimeException(e);
            }
        }
    }

    public final String toString() {
        return this.i;
    }
}
