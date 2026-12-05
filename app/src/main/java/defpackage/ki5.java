package defpackage;

import android.os.StrictMode;
import java.util.List;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class ki5 {
    public static final y11 a = new y11("COMPLETING_ALREADY", 4);
    public static final y11 b = new y11("COMPLETING_WAITING_CHILDREN", 4);
    public static final y11 c = new y11("COMPLETING_RETRY", 4);
    public static final y11 d = new y11("TOO_LATE_TO_CANCEL", 4);
    public static final y11 e = new y11("SEALED", 4);
    public static final f21 f = new f21(false);
    public static final f21 g = new f21(true);

    public static void a(x24 x24Var, int i, ri0 ri0Var) {
        long jM = x24Var.m(i);
        List listQ = x24Var.q(jM);
        if (listQ.isEmpty()) {
            return;
        }
        if (i == x24Var.u() - 1) {
            throw new IllegalStateException();
        }
        long jM2 = x24Var.m(i + 1) - x24Var.m(i);
        if (jM2 > 0) {
            ri0Var.accept(new kl0(jM, jM2, listQ));
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x005a  */
    public static void b(x24 x24Var, p34 p34Var, ri0 ri0Var) {
        int iJ;
        boolean z;
        if (x24Var.u() == 0) {
            return;
        }
        long j = p34Var.b;
        if (j == -9223372036854775807L) {
            iJ = 0;
        } else {
            iJ = x24Var.j(j);
            if (iJ == -1) {
                iJ = x24Var.u();
            } else if (iJ > 0 && x24Var.m(iJ - 1) == j) {
                iJ--;
            }
        }
        if (j != -9223372036854775807L) {
            List listQ = x24Var.q(j);
            long jM = x24Var.m(iJ);
            if (listQ.isEmpty() || iJ >= x24Var.u()) {
                z = false;
            } else {
                long j2 = p34Var.b;
                if (j2 < jM) {
                    ri0Var.accept(new kl0(j2, jM - j2, listQ));
                    z = true;
                } else {
                    z = false;
                }
            }
        } else {
            z = false;
        }
        for (int i = iJ; i < x24Var.u(); i++) {
            a(x24Var, i, ri0Var);
        }
        if (p34Var.a) {
            if (z) {
                iJ--;
            }
            for (int i2 = 0; i2 < iJ; i2++) {
                a(x24Var, i2, ri0Var);
            }
            if (z) {
                ri0Var.accept(new kl0(x24Var.m(iJ), j - x24Var.m(iJ), x24Var.q(j)));
            }
        }
    }

    public static final Object c(Object obj) {
        yt1 yt1Var;
        zt1 zt1Var = obj instanceof zt1 ? (zt1) obj : null;
        return (zt1Var == null || (yt1Var = zt1Var.a) == null) ? obj : yt1Var;
    }

    public static Object d(Callable callable) {
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        try {
            StrictMode.setThreadPolicy(StrictMode.ThreadPolicy.LAX);
            return callable.call();
        } finally {
            StrictMode.setThreadPolicy(threadPolicy);
        }
    }
}
