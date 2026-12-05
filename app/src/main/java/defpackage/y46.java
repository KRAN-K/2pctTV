package defpackage;

import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Set;
import java.util.TreeSet;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class y46 {
    public static String e(cq1 cq1Var) {
        xv1.f(cq1Var, "url");
        uy uyVar = uy.U;
        return rv5.p(cq1Var.i).b("MD5").d();
    }

    public static int f(cg3 cg3Var) throws IOException {
        try {
            long jF = cg3Var.f();
            String strO = cg3Var.o(Long.MAX_VALUE);
            if (jF >= 0 && jF <= 2147483647L && strO.length() <= 0) {
                return (int) jF;
            }
            throw new IOException("expected an int but was \"" + jF + strO + '\"');
        } catch (NumberFormatException e) {
            throw new IOException(e.getMessage());
        }
    }

    public static Set g(sk1 sk1Var) {
        int size = sk1Var.size();
        TreeSet treeSet = null;
        for (int i = 0; i < size; i++) {
            if ("Vary".equalsIgnoreCase(sk1Var.e(i))) {
                String strH = sk1Var.h(i);
                if (treeSet == null) {
                    Comparator comparator = String.CASE_INSENSITIVE_ORDER;
                    xv1.e(comparator, "CASE_INSENSITIVE_ORDER");
                    treeSet = new TreeSet(comparator);
                }
                Iterator it = c24.Z(strH, new char[]{','}, 6).iterator();
                while (it.hasNext()) {
                    treeSet.add(c24.p0((String) it.next()).toString());
                }
            }
        }
        return treeSet == null ? n21.R : treeSet;
    }

    public abstract Method a(Class cls, Field field);

    public abstract Constructor b(Class cls);

    public abstract String[] c(Class cls);

    public abstract boolean d(Class cls);
}
