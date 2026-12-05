package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class of0 implements zr3 {
    public final dj3 R;
    public long S;

    public of0(List list, List list2) {
        pt1 pt1VarL = st1.l();
        r26.c(list.size() == list2.size());
        for (int i = 0; i < list.size(); i++) {
            pt1VarL.a(new nf0((zr3) list.get(i), (List) list2.get(i)));
        }
        this.R = pt1VarL.f();
        this.S = -9223372036854775807L;
    }

    @Override // defpackage.zr3
    public final long d() {
        int i = 0;
        long jMin = Long.MAX_VALUE;
        while (true) {
            dj3 dj3Var = this.R;
            if (i >= dj3Var.U) {
                break;
            }
            long jD = ((nf0) dj3Var.get(i)).R.d();
            if (jD != Long.MIN_VALUE) {
                jMin = Math.min(jMin, jD);
            }
            i++;
        }
        if (jMin == Long.MAX_VALUE) {
            return Long.MIN_VALUE;
        }
        return jMin;
    }

    @Override // defpackage.zr3
    public final boolean h() {
        int i = 0;
        while (true) {
            dj3 dj3Var = this.R;
            if (i >= dj3Var.U) {
                return false;
            }
            if (((nf0) dj3Var.get(i)).R.h()) {
                return true;
            }
            i++;
        }
    }

    @Override // defpackage.zr3
    public final boolean p(e62 e62Var) {
        boolean zP;
        boolean z = false;
        do {
            long jD = d();
            if (jD == Long.MIN_VALUE) {
                return z;
            }
            int i = 0;
            zP = false;
            while (true) {
                dj3 dj3Var = this.R;
                if (i >= dj3Var.U) {
                    break;
                }
                long jD2 = ((nf0) dj3Var.get(i)).R.d();
                boolean z2 = jD2 != Long.MIN_VALUE && jD2 <= e62Var.a;
                if (jD2 == jD || z2) {
                    zP |= ((nf0) dj3Var.get(i)).R.p(e62Var);
                }
                i++;
            }
            z |= zP;
        } while (zP);
        return z;
    }

    @Override // defpackage.zr3
    public final long q() {
        int i = 0;
        long jMin = Long.MAX_VALUE;
        long jMin2 = Long.MAX_VALUE;
        while (true) {
            dj3 dj3Var = this.R;
            if (i >= dj3Var.U) {
                break;
            }
            nf0 nf0Var = (nf0) dj3Var.get(i);
            long jQ = nf0Var.R.q();
            st1 st1Var = nf0Var.S;
            if ((st1Var.contains(1) || st1Var.contains(2) || st1Var.contains(4)) && jQ != Long.MIN_VALUE) {
                jMin = Math.min(jMin, jQ);
            }
            if (jQ != Long.MIN_VALUE) {
                jMin2 = Math.min(jMin2, jQ);
            }
            i++;
        }
        if (jMin != Long.MAX_VALUE) {
            this.S = jMin;
            return jMin;
        }
        if (jMin2 == Long.MAX_VALUE) {
            return Long.MIN_VALUE;
        }
        long j = this.S;
        return j != -9223372036854775807L ? j : jMin2;
    }

    @Override // defpackage.zr3
    public final void t(long j) {
        int i = 0;
        while (true) {
            dj3 dj3Var = this.R;
            if (i >= dj3Var.U) {
                return;
            }
            ((nf0) dj3Var.get(i)).t(j);
            i++;
        }
    }
}
