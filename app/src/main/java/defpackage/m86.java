package defpackage;

import android.net.Uri;
import java.util.Arrays;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class m86 {
    public static final void a(f94 f94Var, l94 l94Var, String str) {
        m94.h.getClass();
        m94.j.fine(l94Var.b + ' ' + String.format("%-22s", Arrays.copyOf(new Object[]{str}, 1)) + ": " + f94Var.a);
    }

    public static in0 b(bk3 bk3Var, String str, sf3 sf3Var, int i) {
        Map map = Collections.EMPTY_MAP;
        Uri uriH = wb6.h(str, sf3Var.c);
        long j = sf3Var.a;
        long j2 = sf3Var.b;
        String strB = bk3Var.b();
        if (strB == null) {
            strB = wb6.h(((et) bk3Var.S.get(0)).a, sf3Var.c).toString();
        }
        String str2 = strB;
        r26.i(uriH, "The uri must be set.");
        return new in0(uriH, 1, null, ij3.X, j, j2, str2, i);
    }

    public static final String c(long j) {
        String strT;
        if (j <= -999500000) {
            strT = cd2.t(new StringBuilder(), (j - ((long) 500000000)) / ((long) 1000000000), " s ");
        } else if (j <= -999500) {
            strT = cd2.t(new StringBuilder(), (j - ((long) 500000)) / ((long) 1000000), " ms");
        } else if (j <= 0) {
            strT = cd2.t(new StringBuilder(), (j - ((long) 500)) / ((long) 1000), " µs");
        } else if (j < 999500) {
            strT = cd2.t(new StringBuilder(), (j + ((long) 500)) / ((long) 1000), " µs");
        } else {
            strT = j < 999500000 ? cd2.t(new StringBuilder(), (j + ((long) 500000)) / ((long) 1000000), " ms") : cd2.t(new StringBuilder(), (j + ((long) 500000000)) / ((long) 1000000000), " s ");
        }
        return String.format("%6s", Arrays.copyOf(new Object[]{strT}, 1));
    }
}
