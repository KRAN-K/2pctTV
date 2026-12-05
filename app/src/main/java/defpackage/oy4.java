package defpackage;

import android.content.Context;
import android.hardware.display.DisplayManager;
import android.os.SystemClock;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class oy4 {
    public final nb2 a;
    public final ty4 b;
    public boolean c;
    public long f;
    public boolean i;
    public int d = 0;
    public long e = -9223372036854775807L;
    public long g = -9223372036854775807L;
    public long h = -9223372036854775807L;
    public float j = 1.0f;
    public yb0 k = yb0.a;

    public oy4(Context context, nb2 nb2Var) {
        this.a = nb2Var;
        this.b = new ty4(context);
    }

    /* JADX WARN: Code duplicated, block: B:117:0x021d  */
    /* JADX WARN: Code duplicated, block: B:34:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:35:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:67:0x0132 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:68:0x0133  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r15v1 */
    /* JADX WARN: Type inference failed for: r15v2 */
    /* JADX WARN: Type inference failed for: r15v3 */
    /* JADX WARN: Type inference failed for: r1v24 */
    /* JADX WARN: Type inference failed for: r1v25 */
    /* JADX WARN: Type inference failed for: r1v30 */
    /* JADX WARN: Type inference failed for: r20v0 */
    /* JADX WARN: Type inference failed for: r20v1, types: [int] */
    /* JADX WARN: Type inference failed for: r20v4 */
    /* JADX WARN: Type inference failed for: r20v5 */
    public final int a(long j, long j2, long j3, long j4, boolean z, ny4 ny4Var) throws q61 {
        long j5;
        long j6;
        boolean z2;
        boolean z3;
        int i;
        int i2;
        ?? r20;
        boolean z4;
        ?? r11;
        long j7;
        long j8;
        int i3;
        ny4Var.a = -9223372036854775807L;
        ny4Var.b = -9223372036854775807L;
        if (this.e == -9223372036854775807L) {
            this.e = j2;
        }
        if (this.g != j) {
            ty4 ty4Var = this.b;
            j5 = 1000;
            long j9 = ty4Var.n;
            if (j9 != -1) {
                ty4Var.p = j9;
                ty4Var.q = ty4Var.o;
            }
            ty4Var.m++;
            ua1 ua1Var = ty4Var.a;
            long j10 = j * 1000;
            ua1Var.a.b(j10);
            if (ua1Var.a.a()) {
                ua1Var.c = false;
            } else {
                if (ua1Var.d != -9223372036854775807L) {
                    if (ua1Var.c) {
                        ta1 ta1Var = ua1Var.b;
                        j6 = 0;
                        long j11 = ta1Var.d;
                        if (j11 == 0 ? false : ta1Var.g[(int) ((j11 - 1) % 15)]) {
                        }
                        ua1Var.c = true;
                        ua1Var.b.b(j10);
                    } else {
                        j6 = 0;
                    }
                    ua1Var.b.c();
                    ua1Var.b.b(ua1Var.d);
                    ua1Var.c = true;
                    ua1Var.b.b(j10);
                }
                if (ua1Var.c && ua1Var.b.a()) {
                    ta1 ta1Var2 = ua1Var.a;
                    ua1Var.a = ua1Var.b;
                    ua1Var.b = ta1Var2;
                    ua1Var.c = false;
                }
                ua1Var.d = j10;
                if (ua1Var.a.a()) {
                    i3 = 0;
                } else {
                    i3 = ua1Var.e + 1;
                }
                ua1Var.e = i3;
                ty4Var.c();
                this.g = j;
            }
            j6 = 0;
            if (ua1Var.c) {
                ta1 ta1Var3 = ua1Var.a;
                ua1Var.a = ua1Var.b;
                ua1Var.b = ta1Var3;
                ua1Var.c = false;
            }
            ua1Var.d = j10;
            if (ua1Var.a.a()) {
                i3 = 0;
            } else {
                i3 = ua1Var.e + 1;
            }
            ua1Var.e = i3;
            ty4Var.c();
            this.g = j;
        } else {
            j5 = 1000;
            j6 = 0;
        }
        long jQ = (long) ((j - j2) / ((double) this.j));
        if (this.c) {
            ((i74) this.k).getClass();
            jQ -= lw4.Q(SystemClock.elapsedRealtime()) - j3;
        }
        ny4Var.a = jQ;
        if (this.h == -9223372036854775807L || this.i) {
            int i4 = this.d;
            if (i4 != 0) {
                if (i4 == 1) {
                    z2 = true;
                } else if (i4 == 2) {
                    z2 = true;
                    if (j2 >= j4) {
                    }
                } else {
                    if (i4 != 3) {
                        throw new IllegalStateException();
                    }
                    ((i74) this.k).getClass();
                    z2 = true;
                    long jQ2 = lw4.Q(SystemClock.elapsedRealtime()) - this.f;
                    if (!this.c || jQ >= -30000 || jQ2 <= 100000) {
                    }
                }
                z3 = z2;
            } else {
                z2 = true;
                z3 = this.c;
            }
            if (z3) {
                return 0;
            }
            if (!this.c && j2 != this.e) {
                ((i74) this.k).getClass();
                long jNanoTime = System.nanoTime();
                ty4 ty4Var2 = this.b;
                long j12 = (ny4Var.a * j5) + jNanoTime;
                if (ty4Var2.p == r11 || !ty4Var2.a.a.a()) {
                    i = 3;
                    i2 = 2;
                    r20 = z2;
                } else {
                    ua1 ua1Var2 = ty4Var2.a;
                    if (ua1Var2.a.a()) {
                        ta1 ta1Var4 = ua1Var2.a;
                        long j13 = ta1Var4.e;
                        i = 3;
                        i2 = 2;
                        j8 = j13 == j6 ? j6 : ta1Var4.f / j13;
                    } else {
                        i = 3;
                        i2 = 2;
                        j8 = -9223372036854775807L;
                    }
                    boolean z5 = z2;
                    long j14 = ty4Var2.q + ((long) (((ty4Var2.m - ty4Var2.p) * j8) / ty4Var2.i));
                    if (Math.abs(j12 - j14) <= 20000000) {
                        j12 = j14;
                        r20 = z5;
                    } else {
                        ty4Var2.m = j6;
                        ty4Var2.p = -1L;
                        ty4Var2.n = -1L;
                        r20 = z5;
                    }
                }
                ty4Var2.n = ty4Var2.m;
                ty4Var2.o = j12;
                sy4 sy4Var = ty4Var2.c;
                if (sy4Var != null && ty4Var2.k != -9223372036854775807L) {
                    long j15 = sy4Var.R;
                    if (j15 != -9223372036854775807L) {
                        long j16 = ty4Var2.k;
                        long j17 = (((j12 - j15) / j16) * j16) + j15;
                        if (j12 <= j17) {
                            j7 = j17 - j16;
                        } else {
                            j7 = j17;
                            j17 = j16 + j17;
                        }
                        if (j17 - j12 >= j12 - j7) {
                            j17 = j7;
                        }
                        j12 = j17 - ty4Var2.l;
                    }
                }
                ny4Var.b = j12;
                long j18 = (j12 - jNanoTime) / j5;
                ny4Var.a = j18;
                ?? r1 = (this.h == -9223372036854775807L || this.i) ? 0 : r20;
                nb2 nb2Var = this.a;
                if (j18 >= -500000 || z) {
                    z4 = false;
                    r11 = 0;
                } else {
                    no3 no3Var = nb2Var.Z;
                    no3Var.getClass();
                    int iK = no3Var.k(j2 - nb2Var.b0);
                    if (iK == 0) {
                        z4 = false;
                        r11 = 0;
                    } else {
                        if (r1 != 0) {
                            fo0 fo0Var = nb2Var.r1;
                            fo0Var.d += iK;
                            fo0Var.f += nb2Var.R1;
                        } else {
                            nb2Var.r1.j++;
                            nb2Var.I0(iK, nb2Var.R1);
                        }
                        if (nb2Var.L()) {
                            nb2Var.V();
                        }
                        uf0 uf0Var = nb2Var.G1;
                        z4 = false;
                        if (uf0Var != null) {
                            uf0Var.a(false);
                        }
                        r11 = r20;
                    }
                }
                if (r11 != 0) {
                    return 4;
                }
                long j19 = ny4Var.a;
                if (((j19 >= -30000 || z) ? z4 : r20) != 0) {
                    return r1 != 0 ? i : i2;
                }
                if (j19 > 50000) {
                    return 5;
                }
                return r20;
            }
        }
        z2 = true;
        z3 = false;
        if (z3) {
            return 0;
        }
        return !this.c ? 5 : 5;
    }

    public final void b(boolean z) {
        this.i = z;
        ((i74) this.k).getClass();
        this.h = SystemClock.elapsedRealtime() + 5000;
    }

    public final void c(int i) {
        this.d = Math.min(this.d, i);
    }

    public final void d() {
        this.c = true;
        ((i74) this.k).getClass();
        this.f = lw4.Q(SystemClock.elapsedRealtime());
        ty4 ty4Var = this.b;
        ty4Var.d = true;
        ty4Var.m = 0L;
        ty4Var.p = -1L;
        ty4Var.n = -1L;
        ry4 ry4Var = ty4Var.b;
        if (ry4Var != null) {
            DisplayManager displayManager = ry4Var.a;
            sy4 sy4Var = ty4Var.c;
            sy4Var.getClass();
            sy4Var.S.sendEmptyMessage(2);
            displayManager.registerDisplayListener(ry4Var, lw4.l(null));
            ty4.a(ry4Var.b, displayManager.getDisplay(0));
        }
        ty4Var.d(false);
    }

    public final void e() {
        this.c = false;
        this.h = -9223372036854775807L;
        ty4 ty4Var = this.b;
        ty4Var.d = false;
        ry4 ry4Var = ty4Var.b;
        if (ry4Var != null) {
            ry4Var.a.unregisterDisplayListener(ry4Var);
            sy4 sy4Var = ty4Var.c;
            sy4Var.getClass();
            sy4Var.S.sendEmptyMessage(3);
        }
        ty4Var.b();
    }

    public final void f(float f) {
        ty4 ty4Var = this.b;
        ty4Var.f = f;
        ua1 ua1Var = ty4Var.a;
        ua1Var.a.c();
        ua1Var.b.c();
        ua1Var.c = false;
        ua1Var.d = -9223372036854775807L;
        ua1Var.e = 0;
        ty4Var.c();
    }
}
