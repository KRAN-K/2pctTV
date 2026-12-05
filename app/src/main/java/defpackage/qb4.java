package defpackage;

import android.os.Bundle;
import android.os.IBinder;
import android.util.Pair;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class qb4 {
    public static final qb4 EMPTY = new mb4();
    private static final String FIELD_PERIODS;
    private static final String FIELD_SHUFFLED_WINDOW_INDICES;
    private static final String FIELD_WINDOWS;

    static {
        int i = lw4.a;
        FIELD_WINDOWS = Integer.toString(0, 36);
        FIELD_PERIODS = Integer.toString(1, 36);
        FIELD_SHUFFLED_WINDOW_INDICES = Integer.toString(2, 36);
    }

    public static qb4 fromBundle(Bundle bundle) {
        dj3 dj3VarB;
        dj3 dj3VarB2;
        ca4 ca4Var = new ca4(1);
        IBinder binder = bundle.getBinder(FIELD_WINDOWS);
        if (binder == null) {
            qt1 qt1Var = st1.S;
            dj3VarB = dj3.V;
        } else {
            dj3VarB = xx.b(ca4Var, zx.a(binder));
        }
        ca4 ca4Var2 = new ca4(2);
        IBinder binder2 = bundle.getBinder(FIELD_PERIODS);
        if (binder2 == null) {
            qt1 qt1Var2 = st1.S;
            dj3VarB2 = dj3.V;
        } else {
            dj3VarB2 = xx.b(ca4Var2, zx.a(binder2));
        }
        int[] intArray = bundle.getIntArray(FIELD_SHUFFLED_WINDOW_INDICES);
        if (intArray == null) {
            int i = dj3VarB.U;
            int[] iArr = new int[i];
            for (int i2 = 0; i2 < i; i2++) {
                iArr[i2] = i2;
            }
            intArray = iArr;
        }
        return new ob4(dj3VarB, dj3VarB2, intArray);
    }

    public final qb4 copyWithSingleWindow(int i) {
        if (getWindowCount() == 1) {
            return this;
        }
        pb4 window = getWindow(i, new pb4(), 0L);
        pt1 pt1VarL = st1.l();
        int i2 = window.n;
        while (true) {
            int i3 = window.o;
            if (i2 > i3) {
                window.o = i3 - window.n;
                window.n = 0;
                return new ob4(st1.q(window), pt1VarL.f(), new int[]{0});
            }
            nb4 period = getPeriod(i2, new nb4(), true);
            period.c = 0;
            pt1VarL.a(period);
            i2++;
        }
    }

    public boolean equals(Object obj) {
        int lastWindowIndex;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qb4)) {
            return false;
        }
        qb4 qb4Var = (qb4) obj;
        if (qb4Var.getWindowCount() != getWindowCount() || qb4Var.getPeriodCount() != getPeriodCount()) {
            return false;
        }
        pb4 pb4Var = new pb4();
        nb4 nb4Var = new nb4();
        pb4 pb4Var2 = new pb4();
        nb4 nb4Var2 = new nb4();
        for (int i = 0; i < getWindowCount(); i++) {
            if (!getWindow(i, pb4Var).equals(qb4Var.getWindow(i, pb4Var2))) {
                return false;
            }
        }
        for (int i2 = 0; i2 < getPeriodCount(); i2++) {
            if (!getPeriod(i2, nb4Var, true).equals(qb4Var.getPeriod(i2, nb4Var2, true))) {
                return false;
            }
        }
        int firstWindowIndex = getFirstWindowIndex(true);
        if (firstWindowIndex != qb4Var.getFirstWindowIndex(true) || (lastWindowIndex = getLastWindowIndex(true)) != qb4Var.getLastWindowIndex(true)) {
            return false;
        }
        while (firstWindowIndex != lastWindowIndex) {
            int nextWindowIndex = getNextWindowIndex(firstWindowIndex, 0, true);
            if (nextWindowIndex != qb4Var.getNextWindowIndex(firstWindowIndex, 0, true)) {
                return false;
            }
            firstWindowIndex = nextWindowIndex;
        }
        return true;
    }

    public int getFirstWindowIndex(boolean z) {
        return isEmpty() ? -1 : 0;
    }

    public abstract int getIndexOfPeriod(Object obj);

    public int getLastWindowIndex(boolean z) {
        if (isEmpty()) {
            return -1;
        }
        return getWindowCount() - 1;
    }

    public final int getNextPeriodIndex(int i, nb4 nb4Var, pb4 pb4Var, int i2, boolean z) {
        int i3 = getPeriod(i, nb4Var).c;
        if (getWindow(i3, pb4Var).o != i) {
            return i + 1;
        }
        int nextWindowIndex = getNextWindowIndex(i3, i2, z);
        if (nextWindowIndex == -1) {
            return -1;
        }
        return getWindow(nextWindowIndex, pb4Var).n;
    }

    public int getNextWindowIndex(int i, int i2, boolean z) {
        if (i2 == 0) {
            if (i == getLastWindowIndex(z)) {
                return -1;
            }
            return i + 1;
        }
        if (i2 == 1) {
            return i;
        }
        if (i2 == 2) {
            return i == getLastWindowIndex(z) ? getFirstWindowIndex(z) : i + 1;
        }
        throw new IllegalStateException();
    }

    public final nb4 getPeriod(int i, nb4 nb4Var) {
        return getPeriod(i, nb4Var, false);
    }

    public abstract nb4 getPeriod(int i, nb4 nb4Var, boolean z);

    public nb4 getPeriodByUid(Object obj, nb4 nb4Var) {
        return getPeriod(getIndexOfPeriod(obj), nb4Var, true);
    }

    public abstract int getPeriodCount();

    @Deprecated
    public final Pair<Object, Long> getPeriodPosition(pb4 pb4Var, nb4 nb4Var, int i, long j) {
        return getPeriodPositionUs(pb4Var, nb4Var, i, j);
    }

    public final Pair<Object, Long> getPeriodPositionUs(pb4 pb4Var, nb4 nb4Var, int i, long j) {
        Pair<Object, Long> periodPositionUs = getPeriodPositionUs(pb4Var, nb4Var, i, j, 0L);
        periodPositionUs.getClass();
        return periodPositionUs;
    }

    public int getPreviousWindowIndex(int i, int i2, boolean z) {
        if (i2 == 0) {
            if (i == getFirstWindowIndex(z)) {
                return -1;
            }
            return i - 1;
        }
        if (i2 == 1) {
            return i;
        }
        if (i2 == 2) {
            return i == getFirstWindowIndex(z) ? getLastWindowIndex(z) : i - 1;
        }
        throw new IllegalStateException();
    }

    public abstract Object getUidOfPeriod(int i);

    public final pb4 getWindow(int i, pb4 pb4Var) {
        return getWindow(i, pb4Var, 0L);
    }

    public abstract pb4 getWindow(int i, pb4 pb4Var, long j);

    public abstract int getWindowCount();

    public int hashCode() {
        pb4 pb4Var = new pb4();
        nb4 nb4Var = new nb4();
        int windowCount = getWindowCount() + 217;
        for (int i = 0; i < getWindowCount(); i++) {
            windowCount = (windowCount * 31) + getWindow(i, pb4Var).hashCode();
        }
        int periodCount = getPeriodCount() + (windowCount * 31);
        for (int i2 = 0; i2 < getPeriodCount(); i2++) {
            periodCount = (periodCount * 31) + getPeriod(i2, nb4Var, true).hashCode();
        }
        int firstWindowIndex = getFirstWindowIndex(true);
        while (firstWindowIndex != -1) {
            periodCount = (periodCount * 31) + firstWindowIndex;
            firstWindowIndex = getNextWindowIndex(firstWindowIndex, 0, true);
        }
        return periodCount;
    }

    public final boolean isEmpty() {
        return getWindowCount() == 0;
    }

    public final boolean isLastPeriod(int i, nb4 nb4Var, pb4 pb4Var, int i2, boolean z) {
        return getNextPeriodIndex(i, nb4Var, pb4Var, i2, z) == -1;
    }

    public final Bundle toBundle() {
        long j;
        ArrayList arrayList = new ArrayList();
        int windowCount = getWindowCount();
        pb4 pb4Var = new pb4();
        int i = 0;
        while (true) {
            j = -9223372036854775807L;
            if (i >= windowCount) {
                break;
            }
            pb4 window = getWindow(i, pb4Var, 0L);
            window.getClass();
            Bundle bundle = new Bundle();
            if (!tc2.g.equals(window.c)) {
                bundle.putBundle(pb4.t, window.c.d(false));
            }
            long j2 = window.e;
            if (j2 != -9223372036854775807L) {
                bundle.putLong(pb4.u, j2);
            }
            long j3 = window.f;
            if (j3 != -9223372036854775807L) {
                bundle.putLong(pb4.v, j3);
            }
            long j4 = window.g;
            if (j4 != -9223372036854775807L) {
                bundle.putLong(pb4.w, j4);
            }
            boolean z = window.h;
            if (z) {
                bundle.putBoolean(pb4.x, z);
            }
            boolean z2 = window.i;
            if (z2) {
                bundle.putBoolean(pb4.y, z2);
            }
            nc2 nc2Var = window.j;
            if (nc2Var != null) {
                bundle.putBundle(pb4.z, nc2Var.c());
            }
            boolean z3 = window.k;
            if (z3) {
                bundle.putBoolean(pb4.A, z3);
            }
            long j5 = window.l;
            if (j5 != 0) {
                bundle.putLong(pb4.B, j5);
            }
            long j6 = window.m;
            if (j6 != -9223372036854775807L) {
                bundle.putLong(pb4.C, j6);
            }
            int i2 = window.n;
            if (i2 != 0) {
                bundle.putInt(pb4.D, i2);
            }
            int i3 = window.o;
            if (i3 != 0) {
                bundle.putInt(pb4.E, i3);
            }
            long j7 = window.p;
            if (j7 != 0) {
                bundle.putLong(pb4.F, j7);
            }
            arrayList.add(bundle);
            i++;
        }
        ArrayList arrayList2 = new ArrayList();
        int periodCount = getPeriodCount();
        nb4 nb4Var = new nb4();
        int i4 = 0;
        while (i4 < periodCount) {
            nb4 period = getPeriod(i4, nb4Var, false);
            period.getClass();
            Bundle bundle2 = new Bundle();
            int i5 = period.c;
            if (i5 != 0) {
                bundle2.putInt(nb4.h, i5);
            }
            long j8 = period.d;
            if (j8 != j) {
                bundle2.putLong(nb4.i, j8);
            }
            long j9 = period.e;
            if (j9 != 0) {
                bundle2.putLong(nb4.j, j9);
            }
            boolean z4 = period.f;
            if (z4) {
                bundle2.putBoolean(nb4.k, z4);
            }
            if (!period.g.equals(d7.g)) {
                bundle2.putBundle(nb4.l, period.g.f());
            }
            arrayList2.add(bundle2);
            i4++;
            j = -9223372036854775807L;
        }
        int[] iArr = new int[windowCount];
        if (windowCount > 0) {
            iArr[0] = getFirstWindowIndex(true);
        }
        for (int i6 = 1; i6 < windowCount; i6++) {
            iArr[i6] = getNextWindowIndex(iArr[i6 - 1], 0, true);
        }
        Bundle bundle3 = new Bundle();
        bundle3.putBinder(FIELD_WINDOWS, new zx(arrayList));
        bundle3.putBinder(FIELD_PERIODS, new zx(arrayList2));
        bundle3.putIntArray(FIELD_SHUFFLED_WINDOW_INDICES, iArr);
        return bundle3;
    }

    @Deprecated
    public final Pair<Object, Long> getPeriodPosition(pb4 pb4Var, nb4 nb4Var, int i, long j, long j2) {
        return getPeriodPositionUs(pb4Var, nb4Var, i, j, j2);
    }

    public final Pair<Object, Long> getPeriodPositionUs(pb4 pb4Var, nb4 nb4Var, int i, long j, long j2) {
        r26.d(i, getWindowCount());
        getWindow(i, pb4Var, j2);
        if (j == -9223372036854775807L) {
            j = pb4Var.l;
            if (j == -9223372036854775807L) {
                return null;
            }
        }
        int i2 = pb4Var.n;
        getPeriod(i2, nb4Var);
        while (i2 < pb4Var.o && nb4Var.e != j) {
            int i3 = i2 + 1;
            if (getPeriod(i3, nb4Var).e > j) {
                break;
            }
            i2 = i3;
        }
        getPeriod(i2, nb4Var, true);
        long jMin = j - nb4Var.e;
        long j3 = nb4Var.d;
        if (j3 != -9223372036854775807L) {
            jMin = Math.min(jMin, j3 - 1);
        }
        long jMax = Math.max(0L, jMin);
        Object obj = nb4Var.b;
        obj.getClass();
        return Pair.create(obj, Long.valueOf(jMax));
    }
}
