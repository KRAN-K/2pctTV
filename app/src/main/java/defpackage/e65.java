package defpackage;

import java.util.Collections;
import java.util.List;
import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class e65 {
    public static final y11 a;
    public static final y11 b;

    static {
        int i = 4;
        a = new y11("UNDEFINED", i);
        b = new y11("REUSABLE_CLAIMED", i);
    }

    public static final o14 a(zn0 zn0Var) {
        xv1.f(zn0Var, "<this>");
        o14 o14Var = zn0Var instanceof o14 ? (o14) zn0Var : null;
        if (o14Var != null) {
            return o14Var;
        }
        throw new IllegalStateException("This serializer can be used only with Json format.Expected Decoder to be JsonDecoder, got " + bi3.a(zn0Var.getClass()));
    }

    public static final void c(Object obj, qj0 qj0Var) {
        if (!(qj0Var instanceof gw0)) {
            qj0Var.resumeWith(obj);
            return;
        }
        gw0 gw0Var = (gw0) qj0Var;
        mk0 mk0Var = gw0Var.U;
        sj0 sj0Var = gw0Var.V;
        Throwable thA = em3.a(obj);
        Object ie0Var = thA == null ? obj : new ie0(false, thA);
        sj0Var.getContext();
        if (mk0Var.V()) {
            gw0Var.W = ie0Var;
            gw0Var.T = 1;
            mk0Var.T(sj0Var.getContext(), gw0Var);
            return;
        }
        m51 m51VarA = xa4.a();
        if (m51VarA.T >= 4294967296L) {
            gw0Var.W = ie0Var;
            gw0Var.T = 1;
            m51VarA.Y(gw0Var);
            return;
        }
        m51VarA.a0(true);
        try {
            dx1 dx1Var = (dx1) sj0Var.getContext().K(df6.Y);
            if (dx1Var == null || dx1Var.a()) {
                Object obj2 = gw0Var.X;
                kk0 context = sj0Var.getContext();
                Object objD = nk5.d(context, obj2);
                nu4 nu4VarD = objD != nk5.R ? a86.d(sj0Var, context, objD) : null;
                try {
                    sj0Var.resumeWith(obj);
                    if (nu4VarD == null || nu4VarD.f0()) {
                        nk5.c(context, objD);
                    }
                } catch (Throwable th) {
                    if (nu4VarD == null || nu4VarD.f0()) {
                        nk5.c(context, objD);
                    }
                    throw th;
                }
            } else {
                CancellationException cancellationExceptionN = dx1Var.n();
                gw0Var.d(ie0Var, cancellationExceptionN);
                gw0Var.resumeWith(o56.a(cancellationExceptionN));
            }
            while (m51VarA.c0()) {
            }
        } catch (Throwable th2) {
            try {
                gw0Var.j(th2, null);
            } finally {
                m51VarA.X(true);
            }
        }
    }

    public static String d(String str) {
        int length = str.length();
        int i = 0;
        while (i < length) {
            char cCharAt = str.charAt(i);
            if (cCharAt >= 'A' && cCharAt <= 'Z') {
                char[] charArray = str.toCharArray();
                while (i < length) {
                    char c = charArray[i];
                    if (c >= 'A' && c <= 'Z') {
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

    public void b(o65 o65Var) {
        List listSingletonList = Collections.singletonList(o65Var);
        g65 g65Var = (g65) this;
        if (listSingletonList.isEmpty()) {
            throw new IllegalArgumentException("enqueue needs at least one WorkRequest.");
        }
        new x55(g65Var, null, 2, listSingletonList, 0).g();
    }
}
