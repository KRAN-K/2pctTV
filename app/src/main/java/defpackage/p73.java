package defpackage;

import android.util.Pair;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class p73 extends qb4 {
    public static final /* synthetic */ int j = 0;
    public final int a;
    public final ov3 b;
    public final int c;
    public final int d;
    public final int[] e;
    public final int[] f;
    public final qb4[] g;
    public final Object[] h;
    public final HashMap i;

    /* JADX WARN: Illegal instructions before constructor call */
    public p73(ArrayList arrayList, ov3 ov3Var) {
        qb4[] qb4VarArr = new qb4[arrayList.size()];
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            qb4VarArr[i2] = ((hj2) obj).b();
            i2++;
        }
        Object[] objArr = new Object[arrayList.size()];
        int size2 = arrayList.size();
        int i4 = 0;
        while (i4 < size2) {
            Object obj2 = arrayList.get(i4);
            i4++;
            objArr[i] = ((hj2) obj2).a();
            i++;
        }
        this(qb4VarArr, objArr, ov3Var);
    }

    public final int a(int i, boolean z) {
        if (!z) {
            if (i < this.a - 1) {
                return i + 1;
            }
            return -1;
        }
        ov3 ov3Var = this.b;
        int i2 = ov3Var.c[i] + 1;
        int[] iArr = ov3Var.b;
        if (i2 < iArr.length) {
            return iArr[i2];
        }
        return -1;
    }

    public final int b(int i, boolean z) {
        if (!z) {
            if (i > 0) {
                return i - 1;
            }
            return -1;
        }
        ov3 ov3Var = this.b;
        int i2 = ov3Var.c[i] - 1;
        if (i2 >= 0) {
            return ov3Var.b[i2];
        }
        return -1;
    }

    @Override // defpackage.qb4
    public final int getFirstWindowIndex(boolean z) {
        if (this.a != 0) {
            int iA = 0;
            if (z) {
                int[] iArr = this.b.b;
                iA = iArr.length > 0 ? iArr[0] : -1;
            }
            do {
                qb4[] qb4VarArr = this.g;
                if (!qb4VarArr[iA].isEmpty()) {
                    return qb4VarArr[iA].getFirstWindowIndex(z) + this.f[iA];
                }
                iA = a(iA, z);
            } while (iA != -1);
        }
        return -1;
    }

    @Override // defpackage.qb4
    public final int getIndexOfPeriod(Object obj) {
        int indexOfPeriod;
        if (obj instanceof Pair) {
            Pair pair = (Pair) obj;
            Object obj2 = pair.first;
            Object obj3 = pair.second;
            Integer num = (Integer) this.i.get(obj2);
            int iIntValue = num == null ? -1 : num.intValue();
            if (iIntValue != -1 && (indexOfPeriod = this.g[iIntValue].getIndexOfPeriod(obj3)) != -1) {
                return this.e[iIntValue] + indexOfPeriod;
            }
        }
        return -1;
    }

    @Override // defpackage.qb4
    public final int getLastWindowIndex(boolean z) {
        int iB;
        int i = this.a;
        if (i != 0) {
            if (z) {
                int[] iArr = this.b.b;
                iB = iArr.length > 0 ? iArr[iArr.length - 1] : -1;
            } else {
                iB = i - 1;
            }
            do {
                qb4[] qb4VarArr = this.g;
                if (!qb4VarArr[iB].isEmpty()) {
                    return qb4VarArr[iB].getLastWindowIndex(z) + this.f[iB];
                }
                iB = b(iB, z);
            } while (iB != -1);
        }
        return -1;
    }

    @Override // defpackage.qb4
    public final int getNextWindowIndex(int i, int i2, boolean z) {
        int[] iArr = this.f;
        int iD = lw4.d(iArr, i + 1, false, false);
        int i3 = iArr[iD];
        qb4[] qb4VarArr = this.g;
        int nextWindowIndex = qb4VarArr[iD].getNextWindowIndex(i - i3, i2 != 2 ? i2 : 0, z);
        if (nextWindowIndex != -1) {
            return i3 + nextWindowIndex;
        }
        int iA = a(iD, z);
        while (iA != -1 && qb4VarArr[iA].isEmpty()) {
            iA = a(iA, z);
        }
        if (iA != -1) {
            return qb4VarArr[iA].getFirstWindowIndex(z) + iArr[iA];
        }
        if (i2 == 2) {
            return getFirstWindowIndex(z);
        }
        return -1;
    }

    @Override // defpackage.qb4
    public final nb4 getPeriod(int i, nb4 nb4Var, boolean z) {
        int[] iArr = this.e;
        int iD = lw4.d(iArr, i + 1, false, false);
        int i2 = this.f[iD];
        this.g[iD].getPeriod(i - iArr[iD], nb4Var, z);
        nb4Var.c += i2;
        if (z) {
            Object obj = this.h[iD];
            Object obj2 = nb4Var.b;
            obj2.getClass();
            nb4Var.b = Pair.create(obj, obj2);
        }
        return nb4Var;
    }

    @Override // defpackage.qb4
    public final nb4 getPeriodByUid(Object obj, nb4 nb4Var) {
        Pair pair = (Pair) obj;
        Object obj2 = pair.first;
        Object obj3 = pair.second;
        Integer num = (Integer) this.i.get(obj2);
        int iIntValue = num == null ? -1 : num.intValue();
        int i = this.f[iIntValue];
        this.g[iIntValue].getPeriodByUid(obj3, nb4Var);
        nb4Var.c += i;
        nb4Var.b = obj;
        return nb4Var;
    }

    @Override // defpackage.qb4
    public final int getPeriodCount() {
        return this.d;
    }

    @Override // defpackage.qb4
    public final int getPreviousWindowIndex(int i, int i2, boolean z) {
        int[] iArr = this.f;
        int iD = lw4.d(iArr, i + 1, false, false);
        int i3 = iArr[iD];
        qb4[] qb4VarArr = this.g;
        int previousWindowIndex = qb4VarArr[iD].getPreviousWindowIndex(i - i3, i2 != 2 ? i2 : 0, z);
        if (previousWindowIndex != -1) {
            return i3 + previousWindowIndex;
        }
        int iB = b(iD, z);
        while (iB != -1 && qb4VarArr[iB].isEmpty()) {
            iB = b(iB, z);
        }
        if (iB != -1) {
            return qb4VarArr[iB].getLastWindowIndex(z) + iArr[iB];
        }
        if (i2 == 2) {
            return getLastWindowIndex(z);
        }
        return -1;
    }

    @Override // defpackage.qb4
    public final Object getUidOfPeriod(int i) {
        int[] iArr = this.e;
        int iD = lw4.d(iArr, i + 1, false, false);
        return Pair.create(this.h[iD], this.g[iD].getUidOfPeriod(i - iArr[iD]));
    }

    @Override // defpackage.qb4
    public final pb4 getWindow(int i, pb4 pb4Var, long j2) {
        int[] iArr = this.f;
        int iD = lw4.d(iArr, i + 1, false, false);
        int i2 = iArr[iD];
        int i3 = this.e[iD];
        this.g[iD].getWindow(i - i2, pb4Var, j2);
        Object objCreate = this.h[iD];
        if (!pb4.q.equals(pb4Var.a)) {
            objCreate = Pair.create(objCreate, pb4Var.a);
        }
        pb4Var.a = objCreate;
        pb4Var.n += i3;
        pb4Var.o += i3;
        return pb4Var;
    }

    @Override // defpackage.qb4
    public final int getWindowCount() {
        return this.c;
    }

    public p73(qb4[] qb4VarArr, Object[] objArr, ov3 ov3Var) {
        this.b = ov3Var;
        this.a = ov3Var.b.length;
        int length = qb4VarArr.length;
        this.g = qb4VarArr;
        this.e = new int[length];
        this.f = new int[length];
        this.h = objArr;
        this.i = new HashMap();
        int length2 = qb4VarArr.length;
        int i = 0;
        int windowCount = 0;
        int periodCount = 0;
        int i2 = 0;
        while (i < length2) {
            qb4 qb4Var = qb4VarArr[i];
            this.g[i2] = qb4Var;
            this.f[i2] = windowCount;
            this.e[i2] = periodCount;
            windowCount += qb4Var.getWindowCount();
            periodCount += this.g[i2].getPeriodCount();
            this.i.put(objArr[i2], Integer.valueOf(i2));
            i++;
            i2++;
        }
        this.c = windowCount;
        this.d = periodCount;
    }
}
