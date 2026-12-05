package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class pq0 implements tl1 {
    public static final int[] d = {8, 13, 11, 2, 0, 1, 7};
    public gl0 b;
    public boolean c;

    public static void a(int i, ArrayList arrayList) {
        if (ex2.g(d, i, 0, 7) == -1 || arrayList.contains(Integer.valueOf(i))) {
            return;
        }
        arrayList.add(Integer.valueOf(i));
    }

    public mc1 b(mc1 mc1Var) {
        if (!this.c || !this.b.c(mc1Var)) {
            return mc1Var;
        }
        lc1 lc1VarA = mc1Var.a();
        String str = mc1Var.j;
        lc1VarA.l = nl2.n("application/x-media3-cues");
        lc1VarA.F = this.b.m(mc1Var);
        StringBuilder sb = new StringBuilder();
        sb.append(mc1Var.m);
        sb.append(str != null ? " ".concat(str) : "");
        lc1VarA.i = sb.toString();
        lc1VarA.q = Long.MAX_VALUE;
        return new mc1(lc1VarA);
    }
}
