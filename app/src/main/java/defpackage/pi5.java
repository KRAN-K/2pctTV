package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class pi5 {
    public static final y11 a = new y11("CONDITION_FALSE", 4);

    public static final w22 a(d32 d32Var) {
        xv1.f(d32Var, "<this>");
        f32 f32VarE = d32Var.e();
        xv1.f(f32VarE, "<this>");
        hn3 hn3Var = f32VarE.a;
        while (true) {
            w22 w22Var = (w22) ((AtomicReference) hn3Var.S).get();
            if (w22Var != null) {
                return w22Var;
            }
            l44 l44Var = new l44();
            yr0 yr0Var = jw0.a;
            w22 w22Var2 = new w22(f32VarE, y76.c(l44Var, r72.a.V));
            AtomicReference atomicReference = (AtomicReference) hn3Var.S;
            do {
                qj0 qj0Var = null;
                if (atomicReference.compareAndSet(null, w22Var2)) {
                    yr0 yr0Var2 = jw0.a;
                    l46.c(w22Var2, r72.a.V, new zm(w22Var2, qj0Var, 6), 2);
                    return w22Var2;
                }
            } while (atomicReference.get() == null);
        }
    }

    public static String b(String str) {
        int length = str.length();
        int i = 0;
        while (i < length) {
            char cCharAt = str.charAt(i);
            if (cCharAt >= 'a' && cCharAt <= 'z') {
                char[] charArray = str.toCharArray();
                while (i < length) {
                    char c = charArray[i];
                    if (c >= 'a' && c <= 'z') {
                        charArray[i] = (char) (c ^ ' ');
                    }
                    i++;
                }
                return String.valueOf(charArray);
            }
            i++;
        }
        return str;
    }
}
