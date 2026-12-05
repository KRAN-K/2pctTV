package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class uk2 implements jl0 {
    public static final yf0 S = new yf0(new ey(new ki2(15), ep2.S), new ey(new ki2(16), ep2.T));
    public final ArrayList R = new ArrayList();

    @Override // defpackage.jl0
    public final long a(long j) {
        int i = 0;
        long jMin = -9223372036854775807L;
        while (true) {
            ArrayList arrayList = this.R;
            if (i >= arrayList.size()) {
                break;
            }
            long j2 = ((kl0) arrayList.get(i)).b;
            long j3 = ((kl0) arrayList.get(i)).d;
            if (j < j2) {
                if (jMin != -9223372036854775807L) {
                    jMin = Math.min(jMin, j2);
                    break;
                }
                jMin = j2;
                break;
            }
            if (j < j3) {
                jMin = jMin == -9223372036854775807L ? j3 : Math.min(jMin, j3);
            }
            i++;
        }
        if (jMin != -9223372036854775807L) {
            return jMin;
        }
        return Long.MIN_VALUE;
    }

    @Override // defpackage.jl0
    public final boolean b(kl0 kl0Var, long j) {
        long j2 = kl0Var.b;
        r26.c(j2 != -9223372036854775807L);
        r26.c(kl0Var.c != -9223372036854775807L);
        boolean z = j2 <= j && j < kl0Var.d;
        ArrayList arrayList = this.R;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (j2 >= ((kl0) arrayList.get(size)).b) {
                arrayList.add(size + 1, kl0Var);
                return z;
            }
        }
        arrayList.add(0, kl0Var);
        return z;
    }

    @Override // defpackage.jl0
    public final st1 c(long j) {
        ArrayList arrayList = this.R;
        if (!arrayList.isEmpty()) {
            if (j >= ((kl0) arrayList.get(0)).b) {
                ArrayList arrayList2 = new ArrayList();
                for (int i = 0; i < arrayList.size(); i++) {
                    kl0 kl0Var = (kl0) arrayList.get(i);
                    if (j >= kl0Var.b && j < kl0Var.d) {
                        arrayList2.add(kl0Var);
                    }
                    if (j < kl0Var.b) {
                        break;
                    }
                }
                dj3 dj3VarS = st1.s(S, arrayList2);
                pt1 pt1VarL = st1.l();
                for (int i2 = 0; i2 < dj3VarS.U; i2++) {
                    pt1VarL.c(((kl0) dj3VarS.get(i2)).a);
                }
                return pt1VarL.f();
            }
        }
        qt1 qt1Var = st1.S;
        return dj3.V;
    }

    @Override // defpackage.jl0
    public final void clear() {
        this.R.clear();
    }

    @Override // defpackage.jl0
    public final long d(long j) {
        ArrayList arrayList = this.R;
        if (arrayList.isEmpty()) {
            return -9223372036854775807L;
        }
        if (j < ((kl0) arrayList.get(0)).b) {
            return -9223372036854775807L;
        }
        long jMax = ((kl0) arrayList.get(0)).b;
        for (int i = 0; i < arrayList.size(); i++) {
            long j2 = ((kl0) arrayList.get(i)).b;
            long j3 = ((kl0) arrayList.get(i)).d;
            if (j3 > j) {
                if (j2 > j) {
                    break;
                }
                jMax = Math.max(jMax, j2);
            } else {
                jMax = Math.max(jMax, j3);
            }
        }
        return jMax;
    }

    @Override // defpackage.jl0
    public final void e(long j) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.R;
            if (i >= arrayList.size()) {
                return;
            }
            long j2 = ((kl0) arrayList.get(i)).b;
            if (j > j2 && j > ((kl0) arrayList.get(i)).d) {
                arrayList.remove(i);
                i--;
            } else if (j < j2) {
                return;
            }
            i++;
        }
    }
}
