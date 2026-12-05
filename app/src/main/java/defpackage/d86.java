package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class d86 {
    public static boolean a(String str, String str2) {
        xv1.f(str, "current");
        if (str.equals(str2)) {
            return true;
        }
        if (str.length() != 0) {
            int i = 0;
            int i2 = 0;
            int i3 = 0;
            while (i < str.length()) {
                char cCharAt = str.charAt(i);
                int i4 = i3 + 1;
                if (i3 != 0 || cCharAt == '(') {
                    if (cCharAt == '(') {
                        i2++;
                    } else if (cCharAt != ')' || (i2 = i2 - 1) != 0 || i3 == str.length() - 1) {
                    }
                    i++;
                    i3 = i4;
                }
            }
            if (i2 == 0) {
                String strSubstring = str.substring(1, str.length() - 1);
                xv1.e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                return xv1.a(c24.p0(strSubstring).toString(), str2);
            }
        }
        return false;
    }

    public static final void b(kk0 kk0Var, Throwable th) {
        try {
            nk0 nk0Var = (nk0) kk0Var.K(df6.W);
            if (nk0Var != null) {
                nk0Var.z(th);
            } else {
                b86.a(kk0Var, th);
            }
        } catch (Throwable th2) {
            if (th != th2) {
                RuntimeException runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th2);
                pa6.a(runtimeException, th);
                th = runtimeException;
            }
            b86.a(kk0Var, th);
        }
    }
}
