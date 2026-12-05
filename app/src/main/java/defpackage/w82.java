package defpackage;

import android.util.Pair;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class w82 extends c75 {
    public final boolean S;
    public final pb4 T;
    public final nb4 U;
    public u82 V;
    public t82 W;
    public boolean X;
    public boolean Y;
    public boolean Z;

    public w82(cj2 cj2Var, boolean z) {
        super(cj2Var);
        this.S = z && cj2Var.isSingleWindow();
        this.T = new pb4();
        this.U = new nb4();
        qb4 initialTimeline = cj2Var.getInitialTimeline();
        if (initialTimeline == null) {
            this.V = new u82(new v82(cj2Var.getMediaItem()), pb4.q, u82.c);
        } else {
            this.V = new u82(initialTimeline, null, null);
            this.Z = true;
        }
    }

    @Override // defpackage.cj2
    public final boolean canUpdateMediaItem(tc2 tc2Var) {
        return this.R.canUpdateMediaItem(tc2Var);
    }

    @Override // defpackage.c75
    public final aj2 h(aj2 aj2Var) {
        Object obj = aj2Var.a;
        Object obj2 = this.V.b;
        if (obj2 != null && obj2.equals(obj)) {
            obj = u82.c;
        }
        return aj2Var.a(obj);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x006c  */
    /* JADX WARN: Code duplicated, block: B:37:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:39:? A[RETURN, SYNTHETIC] */
    @Override // defpackage.c75
    public final void l(qb4 qb4Var) {
        long j;
        u82 u82Var;
        aj2 aj2VarA;
        u82 u82Var2;
        if (this.Y) {
            u82 u82Var3 = this.V;
            this.V = new u82(qb4Var, u82Var3.a, u82Var3.b);
            t82 t82Var = this.W;
            if (t82Var != null) {
                q(t82Var.Z);
            }
        } else {
            if (!qb4Var.isEmpty()) {
                pb4 pb4Var = this.T;
                qb4Var.getWindow(0, pb4Var);
                long j2 = pb4Var.l;
                Object obj = pb4Var.a;
                t82 t82Var2 = this.W;
                if (t82Var2 != null) {
                    long j3 = t82Var2.S;
                    u82 u82Var4 = this.V;
                    Object obj2 = t82Var2.R.a;
                    nb4 nb4Var = this.U;
                    u82Var4.getPeriodByUid(obj2, nb4Var);
                    long j4 = nb4Var.e + j3;
                    if (j4 != this.V.getWindow(0, pb4Var).l) {
                        j = j4;
                    } else {
                        j = j2;
                    }
                } else {
                    j = j2;
                }
                Pair<Object, Long> periodPositionUs = qb4Var.getPeriodPositionUs(this.T, this.U, 0, j);
                Object obj3 = periodPositionUs.first;
                long jLongValue = ((Long) periodPositionUs.second).longValue();
                if (this.Z) {
                    u82 u82Var5 = this.V;
                    u82Var = new u82(qb4Var, u82Var5.a, u82Var5.b);
                } else {
                    u82Var = new u82(qb4Var, obj, obj3);
                }
                this.V = u82Var;
                t82 t82Var3 = this.W;
                if (t82Var3 != null && q(jLongValue)) {
                    aj2 aj2Var = t82Var3.R;
                    Object obj4 = aj2Var.a;
                    if (this.V.b != null && obj4.equals(u82.c)) {
                        obj4 = this.V.b;
                    }
                    aj2VarA = aj2Var.a(obj4);
                }
                this.Z = true;
                this.Y = true;
                refreshSourceInfo(this.V);
                if (aj2VarA != null) {
                    t82 t82Var4 = this.W;
                    t82Var4.getClass();
                    t82Var4.a(aj2VarA);
                }
            }
            if (this.Z) {
                u82 u82Var6 = this.V;
                u82Var2 = new u82(qb4Var, u82Var6.a, u82Var6.b);
            } else {
                u82Var2 = new u82(qb4Var, pb4.q, u82.c);
            }
            this.V = u82Var2;
        }
        aj2VarA = null;
        this.Z = true;
        this.Y = true;
        refreshSourceInfo(this.V);
        if (aj2VarA != null) {
            t82 t82Var5 = this.W;
            t82Var5.getClass();
            t82Var5.a(aj2VarA);
        }
    }

    @Override // defpackage.c75
    public final void n() {
        if (this.S) {
            return;
        }
        this.X = true;
        prepareChildSource(null, this.R);
    }

    @Override // defpackage.cj2
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public final t82 createPeriod(aj2 aj2Var, p9 p9Var, long j) {
        t82 t82Var = new t82(aj2Var, p9Var, j);
        cj2 cj2Var = this.R;
        t82Var.k(cj2Var);
        if (!this.Y) {
            this.W = t82Var;
            if (!this.X) {
                this.X = true;
                prepareChildSource(null, cj2Var);
            }
            return t82Var;
        }
        Object obj = aj2Var.a;
        if (this.V.b != null && obj.equals(u82.c)) {
            obj = this.V.b;
        }
        t82Var.a(aj2Var.a(obj));
        return t82Var;
    }

    public final boolean q(long j) {
        t82 t82Var = this.W;
        int indexOfPeriod = this.V.getIndexOfPeriod(t82Var.R.a);
        if (indexOfPeriod == -1) {
            return false;
        }
        long j2 = this.V.getPeriod(indexOfPeriod, this.U).d;
        if (j2 != -9223372036854775807L && j >= j2) {
            j = Math.max(0L, j2 - 1);
        }
        t82Var.Z = j;
        return true;
    }

    @Override // defpackage.cj2
    public final void releasePeriod(jd2 jd2Var) {
        ((t82) jd2Var).b();
        if (jd2Var == this.W) {
            this.W = null;
        }
    }

    @Override // defpackage.lf0, defpackage.fs
    public final void releaseSourceInternal() {
        this.Y = false;
        this.X = false;
        super.releaseSourceInternal();
    }

    @Override // defpackage.c75, defpackage.cj2
    public final void updateMediaItem(tc2 tc2Var) {
        if (this.Z) {
            u82 u82Var = this.V;
            this.V = new u82(new vs3(this.V.timeline, tc2Var), u82Var.a, u82Var.b);
        } else {
            this.V = new u82(new v82(tc2Var), pb4.q, u82.c);
        }
        this.R.updateMediaItem(tc2Var);
    }

    @Override // defpackage.lf0, defpackage.cj2
    public final void maybeThrowSourceInfoRefreshError() {
    }
}
