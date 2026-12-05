package defpackage;

import java.io.IOException;
import java.io.StringReader;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class kh5 {
    public static final String[] a = {"standard", "accelerate", "decelerate", "linear"};

    public static ky1 a(jz1 jz1Var) {
        boolean z = jz1Var.S;
        jz1Var.S = true;
        try {
            try {
                try {
                    ky1 ky1VarB = i76.b(jz1Var);
                    jz1Var.S = z;
                    return ky1VarB;
                } catch (StackOverflowError e) {
                    throw new ez1("Failed parsing JSON source: " + jz1Var + " to Json", e);
                }
            } catch (OutOfMemoryError e2) {
                throw new ez1("Failed parsing JSON source: " + jz1Var + " to Json", e2);
            }
        } catch (Throwable th) {
            jz1Var.S = z;
            throw th;
        }
    }

    public static ky1 b(String str) {
        try {
            jz1 jz1Var = new jz1(new StringReader(str));
            ky1 ky1VarA = a(jz1Var);
            ky1VarA.getClass();
            if (!(ky1VarA instanceof xy1) && jz1Var.b0() != kz1.a0) {
                throw new ry1("Did not consume the entire document.");
            }
            return ky1VarA;
        } catch (NumberFormatException e) {
            throw new ry1(e);
        } catch (u72 e2) {
            throw new ry1(e2);
        } catch (IOException e3) {
            throw new ry1(e3);
        }
    }

    public static long c(int i, long j) {
        long j2 = i;
        long j3 = j * j2;
        if (j3 / j2 == j) {
            return j3;
        }
        StringBuilder sb = new StringBuilder(67);
        sb.append("Multiplication overflows a long: ");
        sb.append(j);
        sb.append(" * ");
        sb.append(i);
        throw new ArithmeticException(sb.toString());
    }
}
