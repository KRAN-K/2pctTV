package defpackage;

import java.util.HashMap;
import java.util.Random;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class wr0 {
    public static final qf0 h = new qf0(2);
    public static final Random i = new Random();
    public hd2 d;
    public String f;
    public final pb4 a = new pb4();
    public final nb4 b = new nb4();
    public final HashMap c = new HashMap();
    public qb4 e = qb4.EMPTY;
    public long g = -1;

    public final void a(vr0 vr0Var) {
        long j = vr0Var.c;
        if (j != -1) {
            this.g = j;
        }
        this.f = null;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x004b  */
    /* JADX WARN: Code duplicated, block: B:39:0x0089  */
    /* JADX WARN: Code duplicated, block: B:54:0x009b A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    public final vr0 b(int i2, aj2 aj2Var) {
        long j;
        long j2;
        long j3;
        HashMap map = this.c;
        vr0 vr0Var = null;
        long j4 = Long.MAX_VALUE;
        for (vr0 vr0Var2 : map.values()) {
            long j5 = vr0Var2.c;
            aj2 aj2Var2 = vr0Var2.d;
            if (j5 == -1 && i2 == vr0Var2.b && aj2Var != null) {
                long j6 = aj2Var.d;
                wr0 wr0Var = vr0Var2.g;
                j = -1;
                vr0 vr0Var3 = (vr0) wr0Var.c.get(wr0Var.f);
                if (vr0Var3 != null) {
                    j3 = vr0Var3.c;
                    if (j3 == -1) {
                        j3 = wr0Var.g + 1;
                    }
                } else {
                    j3 = wr0Var.g + 1;
                }
                if (j6 >= j3) {
                    vr0Var2.c = j6;
                }
            } else {
                j = -1;
            }
            if (aj2Var != null) {
                long j7 = aj2Var.d;
                if (aj2Var2 == null) {
                    if (!aj2Var.b() && j7 == vr0Var2.c) {
                        j2 = vr0Var2.c;
                        if (j2 != j) {
                        }
                        vr0Var = vr0Var2;
                        j4 = j2;
                    }
                } else if (j7 == aj2Var2.d && aj2Var.b == aj2Var2.b && aj2Var.c == aj2Var2.c) {
                    j2 = vr0Var2.c;
                    if (j2 != j) {
                    }
                    vr0Var = vr0Var2;
                    j4 = j2;
                }
            } else if (i2 == vr0Var2.b) {
                j2 = vr0Var2.c;
                if (j2 != j || j2 < j4) {
                    vr0Var = vr0Var2;
                    j4 = j2;
                } else if (j2 == j4) {
                    int i3 = lw4.a;
                    if (vr0Var.d != null && aj2Var2 != null) {
                        vr0Var = vr0Var2;
                    }
                }
            }
        }
        if (vr0Var != null) {
            return vr0Var;
        }
        String str = (String) h.get();
        vr0 vr0Var4 = new vr0(this, str, i2, aj2Var);
        map.put(str, vr0Var4);
        return vr0Var4;
    }

    public final synchronized String c(qb4 qb4Var, aj2 aj2Var) {
        return b(qb4Var.getPeriodByUid(aj2Var.a, this.b).c, aj2Var).a;
    }

    public final void d(u9 u9Var) {
        aj2 aj2Var;
        qb4 qb4Var = u9Var.b;
        int i2 = u9Var.c;
        aj2 aj2Var2 = u9Var.d;
        boolean zIsEmpty = qb4Var.isEmpty();
        HashMap map = this.c;
        if (zIsEmpty) {
            String str = this.f;
            if (str != null) {
                vr0 vr0Var = (vr0) map.get(str);
                vr0Var.getClass();
                a(vr0Var);
                return;
            }
            return;
        }
        vr0 vr0Var2 = (vr0) map.get(this.f);
        this.f = b(i2, aj2Var2).a;
        e(u9Var);
        if (aj2Var2 != null) {
            long j = aj2Var2.d;
            if (aj2Var2.b()) {
                if (vr0Var2 != null && vr0Var2.c == j && (aj2Var = vr0Var2.d) != null && aj2Var.b == aj2Var2.b && aj2Var.c == aj2Var2.c) {
                    return;
                }
                b(i2, new aj2(aj2Var2.a, j));
                this.d.getClass();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x002b A[Catch: all -> 0x0050, TRY_LEAVE, TryCatch #0 {, blocks: (B:3:0x0001, B:7:0x0010, B:9:0x0014, B:11:0x0024, B:20:0x0036, B:22:0x0042, B:24:0x0048, B:14:0x002b, B:30:0x0053, B:32:0x005f, B:33:0x0063, B:35:0x0068, B:37:0x006e, B:39:0x0085, B:40:0x00b3, B:42:0x00b7, B:43:0x00be, B:45:0x00c8, B:47:0x00cc, B:49:0x00d9, B:52:0x00e0), top: B:57:0x0001 }] */
    public final synchronized void e(u9 u9Var) {
        long j;
        this.d.getClass();
        if (u9Var.b.isEmpty()) {
            return;
        }
        aj2 aj2Var = u9Var.d;
        if (aj2Var != null) {
            long j2 = aj2Var.d;
            vr0 vr0Var = (vr0) this.c.get(this.f);
            if (vr0Var != null) {
                j = vr0Var.c;
                if (j == -1) {
                    j = this.g + 1;
                }
            } else {
                j = this.g + 1;
            }
            if (j2 < j) {
                return;
            }
            vr0 vr0Var2 = (vr0) this.c.get(this.f);
            if (vr0Var2 != null && vr0Var2.c == -1 && vr0Var2.b != u9Var.c) {
                return;
            }
        }
        vr0 vr0VarB = b(u9Var.c, u9Var.d);
        if (this.f == null) {
            this.f = vr0VarB.a;
        }
        aj2 aj2Var2 = u9Var.d;
        if (aj2Var2 != null && aj2Var2.b()) {
            aj2 aj2Var3 = u9Var.d;
            vr0 vr0VarB2 = b(u9Var.c, new aj2(aj2Var3.a, aj2Var3.d, aj2Var3.b));
            if (!vr0VarB2.e) {
                vr0VarB2.e = true;
                u9Var.b.getPeriodByUid(u9Var.d.a, this.b);
                Math.max(0L, lw4.e0(this.b.b(u9Var.d.b)) + lw4.e0(this.b.e));
                this.d.getClass();
            }
        }
        if (!vr0VarB.e) {
            vr0VarB.e = true;
            this.d.getClass();
        }
        if (vr0VarB.a.equals(this.f) && !vr0VarB.f) {
            vr0VarB.f = true;
            hd2 hd2Var = this.d;
            String str = vr0VarB.a;
            hd2Var.getClass();
            aj2 aj2Var4 = u9Var.d;
            if (aj2Var4 == null || !aj2Var4.b()) {
                hd2Var.u();
                hd2Var.i = str;
                hd2Var.j = gd2.d().setPlayerName("AndroidXMedia3").setPlayerVersion("1.4.0");
                hd2Var.v(u9Var.b, u9Var.d);
            }
        }
    }
}
