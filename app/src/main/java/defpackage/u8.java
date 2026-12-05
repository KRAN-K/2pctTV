package defpackage;

import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class u8 extends lf0 {
    public static final aj2 e0 = new aj2(new Object());
    public final w82 R;
    public final lc2 S;
    public final rr0 T;
    public final p8 U;
    public final w7 V;
    public final in0 W;
    public final Object X;
    public final Handler Y;
    public final nb4 Z;
    public t8 a0;
    public qb4 b0;
    public d7 c0;
    public s8[][] d0;

    public u8(cj2 cj2Var, in0 in0Var, String str, rr0 rr0Var, p8 p8Var, w7 w7Var) {
        this.R = new w82(cj2Var, true);
        oc2 oc2Var = cj2Var.getMediaItem().b;
        oc2Var.getClass();
        this.S = oc2Var.c;
        this.T = rr0Var;
        this.U = p8Var;
        this.V = w7Var;
        this.W = in0Var;
        this.X = str;
        this.Y = new Handler(Looper.getMainLooper());
        this.Z = new nb4();
        this.d0 = new s8[0][];
        p8Var.setSupportedContentTypes(rr0Var.getSupportedTypes());
    }

    @Override // defpackage.cj2
    public final boolean canUpdateMediaItem(tc2 tc2Var) {
        w82 w82Var = this.R;
        oc2 oc2Var = w82Var.R.getMediaItem().b;
        fc2 fc2Var = oc2Var == null ? null : oc2Var.d;
        oc2 oc2Var2 = tc2Var.b;
        return lw4.a(fc2Var, oc2Var2 != null ? oc2Var2.d : null) && w82Var.R.canUpdateMediaItem(tc2Var);
    }

    @Override // defpackage.cj2
    public final jd2 createPeriod(aj2 aj2Var, p9 p9Var, long j) {
        d7 d7Var = this.c0;
        d7Var.getClass();
        if (d7Var.b <= 0 || !aj2Var.b()) {
            t82 t82Var = new t82(aj2Var, p9Var, j);
            t82Var.k(this.R);
            t82Var.a(aj2Var);
            return t82Var;
        }
        int i = aj2Var.b;
        int i2 = aj2Var.c;
        s8[][] s8VarArr = this.d0;
        s8[] s8VarArr2 = s8VarArr[i];
        if (s8VarArr2.length <= i2) {
            s8VarArr[i] = (s8[]) Arrays.copyOf(s8VarArr2, i2 + 1);
        }
        s8 s8Var = this.d0[i][i2];
        if (s8Var == null) {
            s8Var = new s8(this, aj2Var);
            this.d0[i][i2] = s8Var;
            h();
        }
        t82 t82Var2 = new t82(aj2Var, p9Var, j);
        s8Var.b.add(t82Var2);
        cj2 cj2Var = s8Var.d;
        if (cj2Var != null) {
            t82Var2.k(cj2Var);
            u8 u8Var = s8Var.f;
            tc2 tc2Var = s8Var.c;
            tc2Var.getClass();
            t82Var2.X = new k65(u8Var, tc2Var, 1);
        }
        qb4 qb4Var = s8Var.e;
        if (qb4Var != null) {
            t82Var2.a(new aj2(qb4Var.getUidOfPeriod(0), aj2Var.d));
        }
        return t82Var2;
    }

    @Override // defpackage.cj2
    public final tc2 getMediaItem() {
        return this.R.getMediaItem();
    }

    @Override // defpackage.lf0
    public final aj2 getMediaPeriodIdForChildMediaPeriodId(Object obj, aj2 aj2Var) {
        aj2 aj2Var2 = (aj2) obj;
        return aj2Var2.b() ? aj2Var2 : aj2Var;
    }

    public final void h() {
        tc2 tc2VarA;
        d7 d7Var = this.c0;
        if (d7Var == null) {
            return;
        }
        for (int i = 0; i < this.d0.length; i++) {
            int i2 = 0;
            while (true) {
                s8[] s8VarArr = this.d0[i];
                if (i2 < s8VarArr.length) {
                    s8 s8Var = s8VarArr[i2];
                    c7 c7VarB = d7Var.b(i);
                    if (s8Var != null && s8Var.d == null) {
                        tc2[] tc2VarArr = c7VarB.e;
                        if (i2 < tc2VarArr.length && (tc2VarA = tc2VarArr[i2]) != null) {
                            lc2 lc2Var = this.S;
                            if (lc2Var != null) {
                                gc2 gc2VarA = tc2VarA.a();
                                gc2VarA.g = lc2Var.a();
                                tc2VarA = gc2VarA.a();
                            }
                            cj2 cj2VarCreateMediaSource = this.T.createMediaSource(tc2VarA);
                            u8 u8Var = s8Var.f;
                            ArrayList arrayList = s8Var.b;
                            s8Var.d = cj2VarCreateMediaSource;
                            s8Var.c = tc2VarA;
                            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                                t82 t82Var = (t82) arrayList.get(i3);
                                t82Var.k(cj2VarCreateMediaSource);
                                t82Var.X = new k65(u8Var, tc2VarA, 1);
                            }
                            u8Var.prepareChildSource(s8Var.a, cj2VarCreateMediaSource);
                        }
                    }
                    i2++;
                }
            }
        }
    }

    public final void l() {
        qb4 qb4Var;
        qb4 qb4Var2 = this.b0;
        d7 d7Var = this.c0;
        if (d7Var != null) {
            int i = d7Var.b;
            if (qb4Var2 != null) {
                if (i == 0) {
                    refreshSourceInfo(qb4Var2);
                    return;
                }
                long[][] jArr = new long[this.d0.length][];
                int i2 = 0;
                while (true) {
                    s8[][] s8VarArr = this.d0;
                    if (i2 >= s8VarArr.length) {
                        break;
                    }
                    jArr[i2] = new long[s8VarArr[i2].length];
                    int i3 = 0;
                    while (true) {
                        s8[] s8VarArr2 = this.d0[i2];
                        if (i3 < s8VarArr2.length) {
                            s8 s8Var = s8VarArr2[i3];
                            long[] jArr2 = jArr[i2];
                            long j = -9223372036854775807L;
                            if (s8Var != null && (qb4Var = s8Var.e) != null) {
                                j = qb4Var.getPeriod(0, s8Var.f.Z).d;
                            }
                            jArr2[i3] = j;
                            i3++;
                        }
                    }
                    i2++;
                }
                r26.g(d7Var.e == 0);
                c7[] c7VarArr = d7Var.f;
                c7[] c7VarArr2 = (c7[]) lw4.S(c7VarArr.length, c7VarArr);
                for (int i4 = 0; i4 < i; i4++) {
                    c7VarArr2[i4] = c7VarArr2[i4].d(jArr[i4]);
                }
                this.c0 = new d7(d7Var.a, c7VarArr2, d7Var.c, d7Var.d, d7Var.e);
                refreshSourceInfo(new vs3(qb4Var2, this.c0));
            }
        }
    }

    @Override // defpackage.lf0
    public final void onChildSourceInfoRefreshed(Object obj, cj2 cj2Var, qb4 qb4Var) {
        aj2 aj2Var = (aj2) obj;
        if (aj2Var.b()) {
            s8 s8Var = this.d0[aj2Var.b][aj2Var.c];
            s8Var.getClass();
            ArrayList arrayList = s8Var.b;
            r26.c(qb4Var.getPeriodCount() == 1);
            if (s8Var.e == null) {
                Object uidOfPeriod = qb4Var.getUidOfPeriod(0);
                for (int i = 0; i < arrayList.size(); i++) {
                    t82 t82Var = (t82) arrayList.get(i);
                    t82Var.a(new aj2(uidOfPeriod, t82Var.R.d));
                }
            }
            s8Var.e = qb4Var;
        } else {
            r26.c(qb4Var.getPeriodCount() == 1);
            this.b0 = qb4Var;
        }
        l();
    }

    @Override // defpackage.lf0, defpackage.fs
    public final void prepareSourceInternal(pj4 pj4Var) {
        super.prepareSourceInternal(pj4Var);
        t8 t8Var = new t8(this);
        this.a0 = t8Var;
        w82 w82Var = this.R;
        this.b0 = w82Var.V;
        prepareChildSource(e0, w82Var);
        this.Y.post(new q8(this, t8Var, 0));
    }

    @Override // defpackage.cj2
    public final void releasePeriod(jd2 jd2Var) {
        t82 t82Var = (t82) jd2Var;
        aj2 aj2Var = t82Var.R;
        boolean zB = aj2Var.b();
        int i = aj2Var.c;
        int i2 = aj2Var.b;
        if (!zB) {
            t82Var.b();
            return;
        }
        s8 s8Var = this.d0[i2][i];
        s8Var.getClass();
        ArrayList arrayList = s8Var.b;
        arrayList.remove(t82Var);
        t82Var.b();
        if (arrayList.isEmpty()) {
            if (s8Var.d != null) {
                s8Var.f.releaseChildSource(s8Var.a);
            }
            this.d0[i2][i] = null;
        }
    }

    @Override // defpackage.lf0, defpackage.fs
    public final void releaseSourceInternal() {
        super.releaseSourceInternal();
        t8 t8Var = this.a0;
        t8Var.getClass();
        this.a0 = null;
        t8Var.b = true;
        t8Var.a.removeCallbacksAndMessages(null);
        this.b0 = null;
        this.c0 = null;
        this.d0 = new s8[0][];
        this.Y.post(new q8(this, t8Var, 1));
    }

    @Override // defpackage.cj2
    public final void updateMediaItem(tc2 tc2Var) {
        this.R.updateMediaItem(tc2Var);
    }
}
