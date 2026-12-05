package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ll0 implements x24 {
    public static final ey T = new ey(new i2(10), ep2.S);
    public final st1 R;
    public final long[] S;

    /* JADX WARN: Code duplicated, block: B:43:0x00ef  */
    public ll0(dj3 dj3Var) {
        int i = dj3Var.U;
        int i2 = 0;
        if (i == 1) {
            qt1 qt1VarListIterator = dj3Var.listIterator(0);
            Object next = qt1VarListIterator.next();
            if (qt1VarListIterator.hasNext()) {
                StringBuilder sb = new StringBuilder("expected one element but was: <");
                sb.append(next);
                while (i2 < 4 && qt1VarListIterator.hasNext()) {
                    sb.append(", ");
                    sb.append(qt1VarListIterator.next());
                    i2++;
                }
                if (qt1VarListIterator.hasNext()) {
                    sb.append(", ...");
                }
                sb.append('>');
                throw new IllegalArgumentException(sb.toString());
            }
            kl0 kl0Var = (kl0) next;
            long j = kl0Var.b;
            st1 st1Var = kl0Var.a;
            long j2 = kl0Var.c;
            long j3 = j == -9223372036854775807L ? 0L : j;
            if (j2 == -9223372036854775807L) {
                this.R = st1.q(st1Var);
                this.S = new long[]{j3};
                return;
            } else {
                qt1 qt1Var = st1.S;
                this.R = st1.r(st1Var, dj3.V);
                this.S = new long[]{j3, j2 + j3};
                return;
            }
        }
        long[] jArr = new long[i * 2];
        this.S = jArr;
        Arrays.fill(jArr, Long.MAX_VALUE);
        ArrayList arrayList = new ArrayList();
        dj3 dj3VarS = st1.s(T, dj3Var);
        int i3 = 0;
        while (i2 < dj3VarS.U) {
            kl0 kl0Var2 = (kl0) dj3VarS.get(i2);
            long j4 = kl0Var2.b;
            long j5 = kl0Var2.c;
            st1 st1Var2 = kl0Var2.a;
            j4 = j4 == -9223372036854775807L ? 0L : j4;
            long j6 = j4 + j5;
            if (i3 != 0) {
                int i4 = i3 - 1;
                long j7 = this.S[i4];
                if (j7 < j4) {
                    this.S[i3] = j4;
                    arrayList.add(st1Var2);
                    i3++;
                } else if (j7 == j4 && ((st1) arrayList.get(i4)).isEmpty()) {
                    arrayList.set(i4, st1Var2);
                } else {
                    qi5.g("Truncating unsupported overlapping cues.");
                    this.S[i4] = j4;
                    arrayList.set(i4, st1Var2);
                }
            } else {
                this.S[i3] = j4;
                arrayList.add(st1Var2);
                i3++;
            }
            if (j5 != -9223372036854775807L) {
                this.S[i3] = j6;
                arrayList.add(dj3.V);
                i3++;
            }
            i2++;
        }
        this.R = st1.m(arrayList);
    }

    @Override // defpackage.x24
    public final int j(long j) {
        int iB = lw4.b(this.S, j, false);
        if (iB < this.R.size()) {
            return iB;
        }
        return -1;
    }

    @Override // defpackage.x24
    public final long m(int i) {
        r26.c(i < this.R.size());
        return this.S[i];
    }

    @Override // defpackage.x24
    public final List q(long j) {
        int iE = lw4.e(this.S, j, false);
        if (iE != -1) {
            return (st1) this.R.get(iE);
        }
        qt1 qt1Var = st1.S;
        return dj3.V;
    }

    @Override // defpackage.x24
    public final int u() {
        return this.R.size();
    }
}
