package defpackage;

import com.streamflixreborn.streamflix.utils.UserPreferences;
import java.io.IOException;
import java.util.Arrays;
import java.util.Map;
import java.util.Objects;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class oi implements Map.Entry, Cloneable {
    public static final String[] U = {"allowfullscreen", "async", "autofocus", "checked", "compact", "declare", "default", "defer", UserPreferences.DOH_DISABLED_VALUE, "formnovalidate", "hidden", "inert", "ismap", "itemscope", "multiple", "muted", "nohref", "noresize", "noshade", "novalidate", "nowrap", "open", "readonly", "required", "reversed", "seamless", "selected", "sortable", "truespeed", "typemustmatch"};
    public static final Pattern V = Pattern.compile("[^-a-zA-Z0-9_:.]+");
    public static final Pattern W = Pattern.compile("[\\x00-\\x1f\\x7f-\\x9f \"'/=]+");
    public final String R;
    public String S;
    public qi T;

    public oi(String str, String str2, qi qiVar) {
        qw4.h(str);
        String strTrim = str.trim();
        qw4.f(strTrim);
        this.R = strTrim;
        this.S = str2;
        this.T = qiVar;
    }

    public static String a(int i, String str) {
        if (i == 2 && !e(str)) {
            String strReplaceAll = V.matcher(str).replaceAll("_");
            if (e(strReplaceAll)) {
                return strReplaceAll;
            }
            return null;
        }
        if (i != 1 || c(str)) {
            return str;
        }
        String strReplaceAll2 = W.matcher(str).replaceAll("_");
        if (c(strReplaceAll2)) {
            return strReplaceAll2;
        }
        return null;
    }

    public static void b(String str, String str2, Appendable appendable, ax0 ax0Var) throws IOException {
        appendable.append(str);
        if (ax0Var.W == 1) {
            if (str2 == null) {
                return;
            }
            if ((str2.isEmpty() || str2.equalsIgnoreCase(str)) && Arrays.binarySearch(U, y06.a(str)) >= 0) {
                return;
            }
        }
        appendable.append("=\"");
        if (str2 == null) {
            str2 = "";
        }
        g41.c(appendable, str2, ax0Var, 2);
        appendable.append('\"');
    }

    public static boolean c(String str) {
        int length = str.length();
        if (length == 0) {
            return false;
        }
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (cCharAt <= 31 || ((cCharAt >= 127 && cCharAt <= 159) || cCharAt == ' ' || cCharAt == '\"' || cCharAt == '\'' || cCharAt == '/' || cCharAt == '=')) {
                return false;
            }
        }
        return true;
    }

    public static boolean e(String str) {
        int length = str.length();
        if (length == 0) {
            return false;
        }
        char cCharAt = str.charAt(0);
        if ((cCharAt < 'a' || cCharAt > 'z') && !((cCharAt >= 'A' && cCharAt <= 'Z') || cCharAt == '_' || cCharAt == ':')) {
            return false;
        }
        for (int i = 1; i < length; i++) {
            char cCharAt2 = str.charAt(i);
            if ((cCharAt2 < 'a' || cCharAt2 > 'z') && ((cCharAt2 < 'A' || cCharAt2 > 'Z') && !((cCharAt2 >= '0' && cCharAt2 <= '9') || cCharAt2 == '-' || cCharAt2 == '_' || cCharAt2 == ':' || cCharAt2 == '.'))) {
                return false;
            }
        }
        return true;
    }

    public final Object clone() {
        try {
            return (oi) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && oi.class == obj.getClass()) {
            oi oiVar = (oi) obj;
            if (Objects.equals(this.R, oiVar.R) && Objects.equals(this.S, oiVar.S)) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.R;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        String str = this.S;
        return str == null ? "" : str;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        return Objects.hash(this.R, this.S);
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        String str;
        int iO;
        String str2 = (String) obj;
        String strL = this.S;
        qi qiVar = this.T;
        if (qiVar != null && (iO = qiVar.o((str = this.R))) != -1) {
            strL = this.T.l(str);
            this.T.T[iO] = str2;
        }
        this.S = str2;
        return strL == null ? "" : strL;
    }

    public final String toString() {
        StringBuilder sbB = a24.b();
        try {
            ax0 ax0Var = new bx0().b0;
            String str = this.R;
            String str2 = this.S;
            String strA = a(ax0Var.W, str);
            if (strA != null) {
                b(strA, str2, sbB, ax0Var);
            }
            return a24.i(sbB);
        } catch (IOException e) {
            throw new ke0(e);
        }
    }
}
