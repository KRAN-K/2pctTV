package defpackage;

import java.io.IOException;
import java.io.Reader;
import java.io.StringWriter;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class x86 {
    public static final Object a(long j, qj0 qj0Var) {
        if (j > 0) {
            f40 f40Var = new f40(1, bv2.d(qj0Var));
            f40Var.u();
            if (j < Long.MAX_VALUE) {
                b(f40Var.V).G(j, f40Var);
            }
            Object objT = f40Var.t();
            if (objT == tk0.R) {
                return objT;
            }
        }
        return pu4.a;
    }

    public static final et0 b(kk0 kk0Var) {
        ik0 ik0VarK = kk0Var.K(oi1.W);
        et0 et0Var = ik0VarK instanceof et0 ? (et0) ik0VarK : null;
        return et0Var == null ? lq0.a : et0Var;
    }

    public static final String c(Reader reader) throws IOException {
        StringWriter stringWriter = new StringWriter();
        char[] cArr = new char[8192];
        int i = reader.read(cArr);
        while (i >= 0) {
            stringWriter.write(cArr, 0, i);
            i = reader.read(cArr);
        }
        String string = stringWriter.toString();
        xv1.e(string, "toString(...)");
        return string;
    }
}
