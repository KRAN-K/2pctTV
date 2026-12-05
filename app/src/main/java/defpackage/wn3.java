package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class wn3 {
    public p45 a;
    public ArrayList b;

    public static long a(tt0 tt0Var, long j) {
        p45 p45Var = tt0Var.d;
        ArrayList arrayList = tt0Var.k;
        if (p45Var instanceof wk1) {
            return j;
        }
        int size = arrayList.size();
        long jMin = j;
        for (int i = 0; i < size; i++) {
            ot0 ot0Var = (ot0) arrayList.get(i);
            if (ot0Var instanceof tt0) {
                tt0 tt0Var2 = (tt0) ot0Var;
                if (tt0Var2.d != p45Var) {
                    jMin = Math.min(jMin, a(tt0Var2, ((long) tt0Var2.f) + j));
                }
            }
        }
        tt0 tt0Var3 = p45Var.i;
        tt0 tt0Var4 = p45Var.h;
        if (tt0Var != tt0Var3) {
            return jMin;
        }
        long j2 = j - p45Var.j();
        return Math.min(Math.min(jMin, a(tt0Var4, j2)), j2 - ((long) tt0Var4.f));
    }

    public static long b(tt0 tt0Var, long j) {
        p45 p45Var = tt0Var.d;
        ArrayList arrayList = tt0Var.k;
        if (p45Var instanceof wk1) {
            return j;
        }
        int size = arrayList.size();
        long jMax = j;
        for (int i = 0; i < size; i++) {
            ot0 ot0Var = (ot0) arrayList.get(i);
            if (ot0Var instanceof tt0) {
                tt0 tt0Var2 = (tt0) ot0Var;
                if (tt0Var2.d != p45Var) {
                    jMax = Math.max(jMax, b(tt0Var2, ((long) tt0Var2.f) + j));
                }
            }
        }
        tt0 tt0Var3 = p45Var.h;
        tt0 tt0Var4 = p45Var.i;
        if (tt0Var != tt0Var3) {
            return jMax;
        }
        long j2 = p45Var.j() + j;
        return Math.max(Math.max(jMax, b(tt0Var4, j2)), j2 - ((long) tt0Var4.f));
    }
}
