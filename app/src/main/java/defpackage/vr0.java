package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class vr0 {
    public final String a;
    public int b;
    public long c;
    public final aj2 d;
    public boolean e;
    public boolean f;
    public final /* synthetic */ wr0 g;

    public vr0(wr0 wr0Var, String str, int i, aj2 aj2Var) {
        this.g = wr0Var;
        this.a = str;
        this.b = i;
        this.c = aj2Var == null ? -1L : aj2Var.d;
        if (aj2Var == null || !aj2Var.b()) {
            return;
        }
        this.d = aj2Var;
    }

    public final boolean a(u9 u9Var) {
        aj2 aj2Var = u9Var.d;
        qb4 qb4Var = u9Var.b;
        if (aj2Var == null) {
            return this.b != u9Var.c;
        }
        long j = this.c;
        if (j == -1) {
            return false;
        }
        if (aj2Var.d > j) {
            return true;
        }
        aj2 aj2Var2 = this.d;
        if (aj2Var2 == null) {
            return false;
        }
        int i = aj2Var2.b;
        int indexOfPeriod = qb4Var.getIndexOfPeriod(aj2Var.a);
        int indexOfPeriod2 = qb4Var.getIndexOfPeriod(aj2Var2.a);
        if (aj2Var.d < aj2Var2.d || indexOfPeriod < indexOfPeriod2) {
            return false;
        }
        if (indexOfPeriod > indexOfPeriod2) {
            return true;
        }
        if (!aj2Var.b()) {
            int i2 = aj2Var.e;
            return i2 == -1 || i2 > i;
        }
        int i3 = aj2Var.b;
        int i4 = aj2Var.c;
        if (i3 <= i) {
            return i3 == i && i4 > aj2Var2.c;
        }
        return true;
    }

    public final boolean b(qb4 qb4Var, qb4 qb4Var2) {
        int i = this.b;
        if (i < qb4Var.getWindowCount()) {
            wr0 wr0Var = this.g;
            pb4 pb4Var = wr0Var.a;
            pb4 pb4Var2 = wr0Var.a;
            qb4Var.getWindow(i, pb4Var);
            int i2 = pb4Var2.n;
            while (true) {
                if (i2 > pb4Var2.o) {
                    i = -1;
                    break;
                }
                int indexOfPeriod = qb4Var2.getIndexOfPeriod(qb4Var.getUidOfPeriod(i2));
                if (indexOfPeriod != -1) {
                    i = qb4Var2.getPeriod(indexOfPeriod, wr0Var.b).c;
                    break;
                }
                i2++;
            }
        } else if (i >= qb4Var2.getWindowCount()) {
            i = -1;
            break;
        }
        this.b = i;
        if (i == -1) {
            return false;
        }
        aj2 aj2Var = this.d;
        return aj2Var == null || qb4Var2.getIndexOfPeriod(aj2Var.a) != -1;
    }
}
