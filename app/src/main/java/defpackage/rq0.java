package defpackage;

import android.net.Uri;
import android.os.SystemClock;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class rq0 implements u52 {
    public final Uri R;
    public final a62 S = new a62("DefaultHlsPlaylistTracker:MediaPlaylist");
    public final bn0 T;
    public dm1 U;
    public long V;
    public long W;
    public long X;
    public long Y;
    public boolean Z;
    public IOException a0;
    public boolean b0;
    public final /* synthetic */ sq0 c0;

    public rq0(sq0 sq0Var, Uri uri) {
        this.c0 = sq0Var;
        this.R = uri;
        this.T = ((an0) sq0Var.R.S).I();
    }

    public static boolean a(rq0 rq0Var, long j) {
        rq0Var.Y = SystemClock.elapsedRealtime() + j;
        Uri uri = rq0Var.R;
        sq0 sq0Var = rq0Var.c0;
        if (!uri.equals(sq0Var.b0)) {
            return false;
        }
        List list = sq0Var.a0.e;
        int size = list.size();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        for (int i = 0; i < size; i++) {
            rq0 rq0Var2 = (rq0) sq0Var.U.get(((gm1) list.get(i)).a);
            rq0Var2.getClass();
            if (jElapsedRealtime > rq0Var2.Y) {
                Uri uri2 = rq0Var2.R;
                sq0Var.b0 = uri2;
                rq0Var2.e(sq0Var.b(uri2));
                return false;
            }
        }
        return true;
    }

    public final Uri b() {
        dm1 dm1Var = this.U;
        Uri uri = this.R;
        if (dm1Var != null) {
            cm1 cm1Var = dm1Var.v;
            if (cm1Var.a != -9223372036854775807L || cm1Var.e) {
                Uri.Builder builderBuildUpon = uri.buildUpon();
                dm1 dm1Var2 = this.U;
                if (dm1Var2.v.e) {
                    builderBuildUpon.appendQueryParameter("_HLS_msn", String.valueOf(dm1Var2.k + ((long) dm1Var2.r.size())));
                    dm1 dm1Var3 = this.U;
                    if (dm1Var3.n != -9223372036854775807L) {
                        st1 st1Var = dm1Var3.s;
                        int size = st1Var.size();
                        if (!st1Var.isEmpty() && ((yl1) ft4.e(st1Var)).d0) {
                            size--;
                        }
                        builderBuildUpon.appendQueryParameter("_HLS_part", String.valueOf(size));
                    }
                }
                cm1 cm1Var2 = this.U.v;
                if (cm1Var2.a != -9223372036854775807L) {
                    builderBuildUpon.appendQueryParameter("_HLS_skip", cm1Var2.b ? "v2" : "YES");
                }
                return builderBuildUpon.build();
            }
        }
        return uri;
    }

    public final void c(boolean z) {
        e(z ? b() : this.R);
    }

    public final void d(Uri uri) {
        sq0 sq0Var = this.c0;
        px2 px2Var = new px2(this.T, uri, 4, sq0Var.S.g(sq0Var.a0, this.U));
        q52 q52Var = sq0Var.T;
        int i = px2Var.T;
        this.S.f(px2Var, this, q52Var.m(i));
        sq0Var.W.j(new r52(px2Var.R, px2Var.S), i, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }

    public final void e(Uri uri) {
        this.Y = 0L;
        if (this.Z) {
            return;
        }
        a62 a62Var = this.S;
        if (a62Var.d() || a62Var.c()) {
            return;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long j = this.X;
        if (jElapsedRealtime >= j) {
            d(uri);
        } else {
            this.Z = true;
            this.c0.Y.postDelayed(new g(this, uri, 23), j - jElapsedRealtime);
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x024e  */
    /* JADX WARN: Code duplicated, block: B:103:0x0264  */
    /* JADX WARN: Code duplicated, block: B:111:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:24:0x0057  */
    /* JADX WARN: Code duplicated, block: B:26:0x005b  */
    /* JADX WARN: Code duplicated, block: B:28:0x005f  */
    /* JADX WARN: Code duplicated, block: B:29:0x0068  */
    /* JADX WARN: Code duplicated, block: B:31:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:32:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:34:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:36:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:38:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:39:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:42:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:44:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:45:0x0103  */
    /* JADX WARN: Code duplicated, block: B:47:0x0106  */
    /* JADX WARN: Code duplicated, block: B:49:0x010b  */
    /* JADX WARN: Code duplicated, block: B:51:0x0112  */
    /* JADX WARN: Code duplicated, block: B:54:0x0119  */
    /* JADX WARN: Code duplicated, block: B:55:0x0121  */
    /* JADX WARN: Code duplicated, block: B:57:0x0125  */
    /* JADX WARN: Code duplicated, block: B:58:0x0128  */
    /* JADX WARN: Code duplicated, block: B:60:0x012b  */
    /* JADX WARN: Code duplicated, block: B:61:0x012d  */
    /* JADX WARN: Code duplicated, block: B:63:0x013a  */
    /* JADX WARN: Code duplicated, block: B:64:0x0141  */
    /* JADX WARN: Code duplicated, block: B:66:0x0144  */
    /* JADX WARN: Code duplicated, block: B:71:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:73:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:75:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:80:0x01dc A[LOOP:0: B:78:0x01d6->B:80:0x01dc, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:81:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:83:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:85:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:86:0x0203  */
    /* JADX WARN: Code duplicated, block: B:88:0x0216  */
    /* JADX WARN: Code duplicated, block: B:90:0x021d  */
    /* JADX WARN: Code duplicated, block: B:92:0x0221  */
    /* JADX WARN: Code duplicated, block: B:95:0x0235 A[LOOP:1: B:93:0x022f->B:95:0x0235, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:98:0x0249 A[DONT_INVERT] */
    public final void f(dm1 dm1Var, r52 r52Var) {
        boolean z;
        st1 st1Var;
        long j;
        long j2;
        boolean z2;
        dm1 dm1Var2;
        long j3;
        long j4;
        st1 st1Var2;
        long j5;
        int size;
        int i;
        am1 am1Var;
        long j6;
        dm1 dm1Var3;
        int i2;
        int i3;
        st1 st1Var3;
        am1 am1Var2;
        int i4;
        dm1 dm1Var4;
        am0 am0Var;
        Uri uri;
        long size2;
        dm1 dm1Var5;
        am0 am0Var2;
        boolean z3;
        jf4 jf4Var;
        Iterator it;
        dm1 dm1Var6;
        cm1 cm1Var;
        long j7;
        Iterator it2;
        int size3;
        int size4;
        int size5;
        dm1 dm1Var7 = this.U;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        this.V = jElapsedRealtime;
        sq0 sq0Var = this.c0;
        CopyOnWriteArrayList copyOnWriteArrayList = sq0Var.V;
        if (dm1Var7 != null) {
            long j8 = dm1Var.k;
            long j9 = dm1Var7.k;
            z = j8 > j9 || (j8 >= j9 && ((size3 = dm1Var.r.size() - dm1Var7.r.size()) == 0 ? (size4 = dm1Var.s.size()) > (size5 = dm1Var7.s.size()) || (size4 == size5 && dm1Var.o && !dm1Var7.o) : size3 > 0));
            st1Var = dm1Var.r;
            j = dm1Var.k;
            j2 = 0;
            if (z) {
                copyOnWriteArrayList = copyOnWriteArrayList;
                z2 = true;
                if (dm1Var.p) {
                    j3 = dm1Var.h;
                } else {
                    dm1Var2 = sq0Var.c0;
                    if (dm1Var2 != null) {
                        j3 = dm1Var2.h;
                    } else {
                        j3 = 0;
                    }
                    if (dm1Var7 == null) {
                        long j10 = dm1Var7.h;
                        j4 = dm1Var7.k;
                        st1Var2 = dm1Var7.r;
                        j5 = j3;
                        size = st1Var2.size();
                        i = (int) (j - j4);
                        if (i < st1Var2.size()) {
                            am1Var = (am1) st1Var2.get(i);
                        } else {
                            am1Var = null;
                        }
                        if (am1Var != null) {
                            j6 = am1Var.V;
                        } else if (size == j - j4) {
                            j6 = dm1Var7.u;
                        }
                        j3 = j10 + j6;
                    }
                    if (dm1Var.i) {
                        i4 = dm1Var.j;
                    } else {
                        dm1Var3 = sq0Var.c0;
                        if (dm1Var3 != null) {
                            i2 = dm1Var3.j;
                        } else {
                            i2 = 0;
                        }
                        if (dm1Var7 == null) {
                            i3 = (int) (j - dm1Var7.k);
                            st1Var3 = dm1Var7.r;
                            if (i3 < st1Var3.size()) {
                                am1Var2 = (am1) st1Var3.get(i3);
                            } else {
                                am1Var2 = null;
                            }
                            if (am1Var2 != null) {
                                i2 = (dm1Var7.j + am1Var2.U) - ((am1) st1Var.get(0)).U;
                            }
                        }
                        i4 = i2;
                    }
                    am0Var = null;
                    j = j;
                    dm1Var4 = new dm1(dm1Var.d, dm1Var.a, dm1Var.b, dm1Var.e, dm1Var.g, j5, true, i4, dm1Var.k, dm1Var.l, dm1Var.m, dm1Var.n, dm1Var.c, dm1Var.o, dm1Var.p, dm1Var.q, st1Var, dm1Var.s, dm1Var.v, dm1Var.t);
                }
                j5 = j3;
                if (dm1Var.i) {
                    i4 = dm1Var.j;
                } else {
                    dm1Var3 = sq0Var.c0;
                    if (dm1Var3 != null) {
                        i2 = dm1Var3.j;
                    } else {
                        i2 = 0;
                    }
                    if (dm1Var7 == null) {
                        i3 = (int) (j - dm1Var7.k);
                        st1Var3 = dm1Var7.r;
                        if (i3 < st1Var3.size()) {
                            am1Var2 = (am1) st1Var3.get(i3);
                        } else {
                            am1Var2 = null;
                        }
                        if (am1Var2 != null) {
                            i2 = (dm1Var7.j + am1Var2.U) - ((am1) st1Var.get(0)).U;
                        }
                    }
                    i4 = i2;
                }
                am0Var = null;
                j = j;
                dm1Var4 = new dm1(dm1Var.d, dm1Var.a, dm1Var.b, dm1Var.e, dm1Var.g, j5, true, i4, dm1Var.k, dm1Var.l, dm1Var.m, dm1Var.n, dm1Var.c, dm1Var.o, dm1Var.p, dm1Var.q, st1Var, dm1Var.s, dm1Var.v, dm1Var.t);
            } else {
                if (dm1Var.o) {
                    z2 = true;
                    dm1Var4 = dm1Var7;
                } else if (dm1Var7.o) {
                    dm1Var4 = dm1Var7;
                    copyOnWriteArrayList = copyOnWriteArrayList;
                    j = j;
                    am0Var = null;
                    z2 = true;
                } else {
                    z2 = true;
                    dm1Var4 = new dm1(dm1Var7.d, dm1Var7.a, dm1Var7.b, dm1Var7.e, dm1Var7.g, dm1Var7.h, dm1Var7.i, dm1Var7.j, dm1Var7.k, dm1Var7.l, dm1Var7.m, dm1Var7.n, dm1Var7.c, true, dm1Var7.p, dm1Var7.q, dm1Var7.r, dm1Var7.s, dm1Var7.v, dm1Var7.t);
                }
                am0Var = null;
            }
            this.U = dm1Var4;
            uri = this.R;
            if (dm1Var4 != dm1Var7) {
                this.a0 = am0Var;
                this.W = jElapsedRealtime;
                if (uri.equals(sq0Var.b0)) {
                    if (sq0Var.c0 == null) {
                        sq0Var.d0 = !dm1Var4.o;
                        sq0Var.e0 = dm1Var4.h;
                    }
                    sq0Var.c0 = dm1Var4;
                    sq0Var.Z.l(dm1Var4);
                }
                it2 = copyOnWriteArrayList.iterator();
                while (it2.hasNext()) {
                    ((mm1) it2.next()).a();
                }
            } else if (!dm1Var4.o) {
                size2 = j + ((long) dm1Var.r.size());
                dm1Var5 = this.U;
                if (size2 < dm1Var5.k) {
                    am0Var2 = new am0();
                    z3 = z2;
                } else {
                    if (jElapsedRealtime - this.W > lw4.e0(dm1Var5.m) * 3.5d) {
                        am0Var2 = new am0();
                    } else {
                        am0Var2 = am0Var;
                    }
                    z3 = false;
                }
                if (am0Var2 != null) {
                    this.a0 = am0Var2;
                    jf4Var = new jf4(am0Var2, z2 ? 1 : 0, 7);
                    it = copyOnWriteArrayList.iterator();
                    while (it.hasNext()) {
                        ((mm1) it.next()).b(uri, jf4Var, z3);
                    }
                }
            }
            dm1Var6 = this.U;
            cm1Var = dm1Var6.v;
            j7 = dm1Var6.m;
            if (!cm1Var.e) {
                if (dm1Var6 == dm1Var7) {
                    j7 /= 2;
                }
                j2 = j7;
            }
            this.X = (lw4.e0(j2) + jElapsedRealtime) - r52Var.d;
            if (this.U.o) {
            }
            if (!uri.equals(sq0Var.b0) || this.b0) {
                e(b());
            }
            return;
        }
        dm1Var.getClass();
        st1Var = dm1Var.r;
        j = dm1Var.k;
        j2 = 0;
        if (z) {
            if (dm1Var.o) {
                z2 = true;
                dm1Var4 = dm1Var7;
            } else if (dm1Var7.o) {
                dm1Var4 = dm1Var7;
                copyOnWriteArrayList = copyOnWriteArrayList;
                j = j;
                am0Var = null;
                z2 = true;
            } else {
                z2 = true;
                dm1Var4 = new dm1(dm1Var7.d, dm1Var7.a, dm1Var7.b, dm1Var7.e, dm1Var7.g, dm1Var7.h, dm1Var7.i, dm1Var7.j, dm1Var7.k, dm1Var7.l, dm1Var7.m, dm1Var7.n, dm1Var7.c, true, dm1Var7.p, dm1Var7.q, dm1Var7.r, dm1Var7.s, dm1Var7.v, dm1Var7.t);
            }
            am0Var = null;
        } else {
            copyOnWriteArrayList = copyOnWriteArrayList;
            z2 = true;
            if (dm1Var.p) {
                j3 = dm1Var.h;
            } else {
                dm1Var2 = sq0Var.c0;
                if (dm1Var2 != null) {
                    j3 = dm1Var2.h;
                } else {
                    j3 = 0;
                }
                if (dm1Var7 == null) {
                    long j11 = dm1Var7.h;
                    j4 = dm1Var7.k;
                    st1Var2 = dm1Var7.r;
                    j5 = j3;
                    size = st1Var2.size();
                    i = (int) (j - j4);
                    if (i < st1Var2.size()) {
                        am1Var = (am1) st1Var2.get(i);
                    } else {
                        am1Var = null;
                    }
                    if (am1Var != null) {
                        j6 = am1Var.V;
                    } else if (size == j - j4) {
                        j6 = dm1Var7.u;
                    }
                    j3 = j11 + j6;
                }
                if (dm1Var.i) {
                    i4 = dm1Var.j;
                } else {
                    dm1Var3 = sq0Var.c0;
                    if (dm1Var3 != null) {
                        i2 = dm1Var3.j;
                    } else {
                        i2 = 0;
                    }
                    if (dm1Var7 == null) {
                        i3 = (int) (j - dm1Var7.k);
                        st1Var3 = dm1Var7.r;
                        if (i3 < st1Var3.size()) {
                            am1Var2 = (am1) st1Var3.get(i3);
                        } else {
                            am1Var2 = null;
                        }
                        if (am1Var2 != null) {
                            i2 = (dm1Var7.j + am1Var2.U) - ((am1) st1Var.get(0)).U;
                        }
                    }
                    i4 = i2;
                }
                am0Var = null;
                j = j;
                dm1Var4 = new dm1(dm1Var.d, dm1Var.a, dm1Var.b, dm1Var.e, dm1Var.g, j5, true, i4, dm1Var.k, dm1Var.l, dm1Var.m, dm1Var.n, dm1Var.c, dm1Var.o, dm1Var.p, dm1Var.q, st1Var, dm1Var.s, dm1Var.v, dm1Var.t);
            }
            j5 = j3;
            if (dm1Var.i) {
                i4 = dm1Var.j;
            } else {
                dm1Var3 = sq0Var.c0;
                if (dm1Var3 != null) {
                    i2 = dm1Var3.j;
                } else {
                    i2 = 0;
                }
                if (dm1Var7 == null) {
                    i3 = (int) (j - dm1Var7.k);
                    st1Var3 = dm1Var7.r;
                    if (i3 < st1Var3.size()) {
                        am1Var2 = (am1) st1Var3.get(i3);
                    } else {
                        am1Var2 = null;
                    }
                    if (am1Var2 != null) {
                        i2 = (dm1Var7.j + am1Var2.U) - ((am1) st1Var.get(0)).U;
                    }
                }
                i4 = i2;
            }
            am0Var = null;
            j = j;
            dm1Var4 = new dm1(dm1Var.d, dm1Var.a, dm1Var.b, dm1Var.e, dm1Var.g, j5, true, i4, dm1Var.k, dm1Var.l, dm1Var.m, dm1Var.n, dm1Var.c, dm1Var.o, dm1Var.p, dm1Var.q, st1Var, dm1Var.s, dm1Var.v, dm1Var.t);
        }
        this.U = dm1Var4;
        uri = this.R;
        if (dm1Var4 != dm1Var7) {
            this.a0 = am0Var;
            this.W = jElapsedRealtime;
            if (uri.equals(sq0Var.b0)) {
                if (sq0Var.c0 == null) {
                    sq0Var.d0 = !dm1Var4.o;
                    sq0Var.e0 = dm1Var4.h;
                }
                sq0Var.c0 = dm1Var4;
                sq0Var.Z.l(dm1Var4);
            }
            it2 = copyOnWriteArrayList.iterator();
            while (it2.hasNext()) {
                ((mm1) it2.next()).a();
            }
        } else if (!dm1Var4.o) {
            size2 = j + ((long) dm1Var.r.size());
            dm1Var5 = this.U;
            if (size2 < dm1Var5.k) {
                am0Var2 = new am0();
                z3 = z2;
            } else {
                if (jElapsedRealtime - this.W > lw4.e0(dm1Var5.m) * 3.5d) {
                    am0Var2 = new am0();
                } else {
                    am0Var2 = am0Var;
                }
                z3 = false;
            }
            if (am0Var2 != null) {
                this.a0 = am0Var2;
                jf4Var = new jf4(am0Var2, z2 ? 1 : 0, 7);
                it = copyOnWriteArrayList.iterator();
                while (it.hasNext()) {
                    ((mm1) it.next()).b(uri, jf4Var, z3);
                }
            }
        }
        dm1Var6 = this.U;
        cm1Var = dm1Var6.v;
        j7 = dm1Var6.m;
        if (!cm1Var.e) {
            if (dm1Var6 == dm1Var7) {
                j7 /= 2;
            }
            j2 = j7;
        }
        this.X = (lw4.e0(j2) + jElapsedRealtime) - r52Var.d;
        if (this.U.o) {
            if (uri.equals(sq0Var.b0)) {
            }
            e(b());
        }
    }

    @Override // defpackage.u52
    public final void onLoadCanceled(x52 x52Var, long j, long j2, boolean z) {
        px2 px2Var = (px2) x52Var;
        long j3 = px2Var.R;
        k04 k04Var = px2Var.U;
        r52 r52Var = new r52(j3, k04Var.T, k04Var.U, j2, k04Var.S);
        sq0 sq0Var = this.c0;
        sq0Var.T.getClass();
        sq0Var.W.c(r52Var, 4, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }

    @Override // defpackage.u52
    public final void onLoadCompleted(x52 x52Var, long j, long j2) {
        px2 px2Var = (px2) x52Var;
        im1 im1Var = (im1) px2Var.W;
        long j3 = px2Var.R;
        k04 k04Var = px2Var.U;
        r52 r52Var = new r52(j3, k04Var.T, k04Var.U, j2, k04Var.S);
        if (im1Var instanceof dm1) {
            f((dm1) im1Var, r52Var);
            this.c0.W.e(r52Var, 4, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
        } else {
            nx2 nx2VarB = nx2.b("Loaded playlist has unexpected type.", null);
            this.a0 = nx2VarB;
            this.c0.W.h(r52Var, 4, nx2VarB, true);
        }
        this.c0.T.getClass();
    }

    @Override // defpackage.u52
    public final v52 onLoadError(x52 x52Var, long j, long j2, IOException iOException, int i) {
        px2 px2Var = (px2) x52Var;
        long j3 = px2Var.R;
        int i2 = px2Var.T;
        k04 k04Var = px2Var.U;
        Uri uri = k04Var.T;
        r52 r52Var = new r52(j3, uri, k04Var.U, j2, k04Var.S);
        boolean z = uri.getQueryParameter("_HLS_msn") != null;
        boolean z2 = iOException instanceof jm1;
        v52 v52Var = a62.e;
        sq0 sq0Var = this.c0;
        if (z || z2) {
            int i3 = iOException instanceof rp1 ? ((rp1) iOException).V : Integer.MAX_VALUE;
            if (z2 || i3 == 400 || i3 == 503) {
                this.X = SystemClock.elapsedRealtime();
                c(false);
                fj2 fj2Var = sq0Var.W;
                int i4 = lw4.a;
                fj2Var.h(r52Var, i2, iOException, true);
                return v52Var;
            }
        }
        jf4 jf4Var = new jf4(iOException, i, 7);
        Iterator it = sq0Var.V.iterator();
        boolean z3 = false;
        while (it.hasNext()) {
            z3 |= !((mm1) it.next()).b(this.R, jf4Var, false);
        }
        q52 q52Var = sq0Var.T;
        if (z3) {
            long j4 = q52Var.j(jf4Var);
            v52Var = j4 != -9223372036854775807L ? new v52(0, j4) : a62.f;
        }
        boolean zA = v52Var.a();
        sq0Var.W.h(r52Var, i2, iOException, !zA);
        if (!zA) {
            q52Var.getClass();
        }
        return v52Var;
    }
}
