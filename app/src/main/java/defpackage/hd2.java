package defpackage;

import android.content.Context;
import android.media.DeniedByServerException;
import android.media.MediaCodec;
import android.media.MediaDrm;
import android.media.MediaDrmResetException;
import android.media.NotProvisionedException;
import android.media.metrics.PlaybackMetrics;
import android.media.metrics.PlaybackSession;
import android.media.metrics.TrackChangeEvent;
import android.os.SystemClock;
import android.system.ErrnoException;
import android.system.OsConstants;
import android.util.Pair;
import android.util.SparseArray;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class hd2 implements v9 {
    public boolean A;
    public final Context a;
    public final wr0 b;
    public final PlaybackSession c;
    public String i;
    public PlaybackMetrics.Builder j;
    public int k;
    public ez2 n;
    public ne1 o;
    public ne1 p;
    public ne1 q;
    public mc1 r;
    public mc1 s;
    public mc1 t;
    public boolean u;
    public int v;
    public boolean w;
    public int x;
    public int y;
    public int z;
    public final pb4 e = new pb4();
    public final nb4 f = new nb4();
    public final HashMap h = new HashMap();
    public final HashMap g = new HashMap();
    public final long d = SystemClock.elapsedRealtime();
    public int l = 0;
    public int m = 0;

    public hd2(Context context, PlaybackSession playbackSession) {
        this.a = context.getApplicationContext();
        this.c = playbackSession;
        wr0 wr0Var = new wr0();
        this.b = wr0Var;
        wr0Var.d = this;
    }

    @Override // defpackage.v9
    public final void c(fo0 fo0Var) {
        this.x += fo0Var.g;
        this.y += fo0Var.e;
    }

    /* JADX WARN: Code duplicated, block: B:259:0x0469  */
    /* JADX WARN: Code duplicated, block: B:392:0x0602  */
    /* JADX WARN: Code duplicated, block: B:395:0x0628  */
    /* JADX WARN: Code duplicated, block: B:399:0x063c A[Catch: all -> 0x064b, TryCatch #1 {all -> 0x064b, blocks: (B:397:0x0638, B:399:0x063c, B:402:0x064d, B:403:0x0657, B:405:0x065d, B:407:0x066a, B:409:0x066e), top: B:418:0x0638 }] */
    /* JADX WARN: Code duplicated, block: B:405:0x065d A[Catch: all -> 0x064b, TryCatch #1 {all -> 0x064b, blocks: (B:397:0x0638, B:399:0x063c, B:402:0x064d, B:403:0x0657, B:405:0x065d, B:407:0x066a, B:409:0x066e), top: B:418:0x0638 }] */
    /* JADX WARN: Code duplicated, block: B:415:0x0678 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:418:0x0638 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v25 */
    /* JADX WARN: Type inference failed for: r8v26, types: [ne1] */
    /* JADX WARN: Type inference failed for: r8v43 */
    @Override // defpackage.v9
    public final void d(sz2 sz2Var, t65 t65Var) {
        int i;
        boolean z;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        ru0 ru0Var;
        ru0 ru0Var2;
        int i7;
        int i8;
        int i9;
        int i10;
        ru0 ru0Var3;
        int i11;
        int i12;
        ?? r8;
        int i13;
        int i14;
        int i15;
        boolean z2;
        wr0 wr0Var;
        String str;
        Iterator it;
        vr0 vr0Var;
        hd2 hd2Var;
        mc1 mc1Var;
        ly0 ly0Var;
        int i16;
        if (((db1) t65Var.S).a.size() == 0) {
            return;
        }
        int i17 = 0;
        while (true) {
            boolean z3 = true;
            if (i17 >= ((db1) t65Var.S).a.size()) {
                break;
            }
            int iB = ((db1) t65Var.S).b(i17);
            u9 u9Var = (u9) ((SparseArray) t65Var.T).get(iB);
            u9Var.getClass();
            if (iB == 0) {
                wr0 wr0Var2 = this.b;
                synchronized (wr0Var2) {
                    try {
                        wr0Var2.d.getClass();
                        qb4 qb4Var = wr0Var2.e;
                        wr0Var2.e = u9Var.b;
                        Iterator it2 = wr0Var2.c.values().iterator();
                        while (it2.hasNext()) {
                            vr0 vr0Var2 = (vr0) it2.next();
                            if (!vr0Var2.b(qb4Var, wr0Var2.e) || vr0Var2.a(u9Var)) {
                                it2.remove();
                                if (vr0Var2.e) {
                                    if (vr0Var2.a.equals(wr0Var2.f)) {
                                        wr0Var2.a(vr0Var2);
                                    }
                                    wr0Var2.d.w(u9Var, vr0Var2.a);
                                }
                            }
                        }
                        wr0Var2.d(u9Var);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } else if (iB == 11) {
                wr0 wr0Var3 = this.b;
                int i18 = this.k;
                synchronized (wr0Var3) {
                    try {
                        wr0Var3.d.getClass();
                        if (i18 != 0) {
                            z3 = false;
                        }
                        Iterator it3 = wr0Var3.c.values().iterator();
                        while (it3.hasNext()) {
                            vr0 vr0Var3 = (vr0) it3.next();
                            if (vr0Var3.a(u9Var)) {
                                it3.remove();
                                if (vr0Var3.e) {
                                    boolean zEquals = vr0Var3.a.equals(wr0Var3.f);
                                    if (z3 && zEquals) {
                                        boolean z4 = vr0Var3.f;
                                    }
                                    if (zEquals) {
                                        wr0Var3.a(vr0Var3);
                                    }
                                    wr0Var3.d.w(u9Var, vr0Var3.a);
                                }
                            }
                        }
                        wr0Var3.d(u9Var);
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            } else {
                this.b.e(u9Var);
            }
            i17++;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (t65Var.h(0)) {
            u9 u9Var2 = (u9) ((SparseArray) t65Var.T).get(0);
            u9Var2.getClass();
            if (this.j != null) {
                v(u9Var2.b, u9Var2.d);
            }
        }
        if (t65Var.h(2) && this.j != null) {
            qt1 qt1VarListIterator = sz2Var.i0().a.listIterator(0);
            loop3: while (true) {
                if (!qt1VarListIterator.hasNext()) {
                    ly0Var = null;
                    break;
                }
                lj4 lj4Var = (lj4) qt1VarListIterator.next();
                for (int i19 = 0; i19 < lj4Var.a; i19++) {
                    if (lj4Var.e[i19] && (ly0Var = lj4Var.a(i19).q) != null) {
                        break loop3;
                    }
                }
            }
            if (ly0Var != null) {
                PlaybackMetrics.Builder builder = this.j;
                int i20 = lw4.a;
                PlaybackMetrics.Builder builderK = fd2.k(builder);
                int i21 = 0;
                while (true) {
                    if (i21 >= ly0Var.U) {
                        i16 = 1;
                        break;
                    }
                    UUID uuid = ly0Var.R[i21].S;
                    if (uuid.equals(wy.d)) {
                        i16 = 3;
                        break;
                    } else if (uuid.equals(wy.e)) {
                        i16 = 2;
                        break;
                    } else {
                        if (uuid.equals(wy.c)) {
                            i16 = 6;
                            break;
                        }
                        i21++;
                    }
                }
                builderK.setDrmType(i16);
            }
        }
        if (t65Var.h(1011)) {
            this.z++;
        }
        ez2 ez2Var = this.n;
        if (ez2Var == null) {
            i4 = 4;
            i11 = 1;
            i12 = 2;
            i2 = 9;
            i3 = 8;
            i5 = 7;
            i6 = 6;
        } else {
            int i22 = ez2Var.R;
            Context context = this.a;
            boolean z5 = this.v == 4;
            if (i22 == 1001) {
                ru0Var = new ru0(20, 0);
            } else {
                if (ez2Var instanceof q61) {
                    q61 q61Var = (q61) ez2Var;
                    z = q61Var.a0 == 1;
                    i = q61Var.e0;
                } else {
                    i = 0;
                    z = false;
                }
                Throwable cause = ez2Var.getCause();
                cause.getClass();
                int i23 = 27;
                if (cause instanceof IOException) {
                    if (cause instanceof rp1) {
                        ru0Var3 = new ru0(5, ((rp1) cause).V);
                    } else {
                        if ((cause instanceof qp1) || (cause instanceof nx2)) {
                            i7 = 7;
                            i8 = 6;
                            i9 = 4;
                            i10 = 8;
                            i2 = 9;
                            ru0Var = new ru0(z5 ? 10 : 11, 0);
                        } else {
                            boolean z6 = cause instanceof pp1;
                            if (z6 || (cause instanceof ku4)) {
                                i2 = 9;
                                if (pq2.c(context).d() == 1) {
                                    ru0Var = new ru0(3, 0);
                                } else {
                                    Throwable cause2 = cause.getCause();
                                    if (cause2 instanceof UnknownHostException) {
                                        ru0Var = new ru0(6, 0);
                                        i6 = 6;
                                        i3 = 8;
                                        i4 = 4;
                                        i5 = 7;
                                    } else {
                                        i8 = 6;
                                        if (cause2 instanceof SocketTimeoutException) {
                                            ru0Var = new ru0(7, 0);
                                            i5 = 7;
                                            i6 = 6;
                                            i3 = 8;
                                            i4 = 4;
                                        } else {
                                            i7 = 7;
                                            if (z6 && ((pp1) cause).U == 1) {
                                                ru0Var = new ru0(4, 0);
                                                i5 = 7;
                                                i6 = 6;
                                                i4 = 4;
                                                i3 = 8;
                                            } else {
                                                i9 = 4;
                                                i10 = 8;
                                                ru0Var = new ru0(8, 0);
                                            }
                                        }
                                    }
                                }
                            } else if (i22 == 1002) {
                                ru0Var = new ru0(21, 0);
                            } else if (cause instanceof my0) {
                                Throwable cause3 = cause.getCause();
                                cause3.getClass();
                                int i24 = lw4.a;
                                if (i24 >= 21 && (cause3 instanceof MediaDrm.MediaDrmStateException)) {
                                    int iU = lw4.u(((MediaDrm.MediaDrmStateException) cause3).getDiagnosticInfo());
                                    switch (lw4.t(iU)) {
                                        case 6002:
                                            i23 = 24;
                                            break;
                                        case 6003:
                                            i23 = 28;
                                            break;
                                        case 6004:
                                            i23 = 25;
                                            break;
                                        case 6005:
                                            i23 = 26;
                                            break;
                                    }
                                    ru0Var3 = new ru0(i23, iU);
                                } else if (i24 >= 23 && (cause3 instanceof MediaDrmResetException)) {
                                    ru0Var = new ru0(27, 0);
                                } else if (cause3 instanceof NotProvisionedException) {
                                    ru0Var = new ru0(24, 0);
                                } else if (cause3 instanceof DeniedByServerException) {
                                    ru0Var = new ru0(29, 0);
                                } else if (cause3 instanceof ev4) {
                                    ru0Var = new ru0(23, 0);
                                } else {
                                    ru0Var = cause3 instanceof dq0 ? new ru0(28, 0) : new ru0(30, 0);
                                }
                            } else if ((cause instanceof u91) && (cause.getCause() instanceof FileNotFoundException)) {
                                Throwable cause4 = cause.getCause();
                                cause4.getClass();
                                Throwable cause5 = cause4.getCause();
                                ru0Var = (lw4.a >= 21 && (cause5 instanceof ErrnoException) && ((ErrnoException) cause5).errno == OsConstants.EACCES) ? new ru0(32, 0) : new ru0(31, 0);
                            } else {
                                i2 = 9;
                                ru0Var = new ru0(9, 0);
                            }
                            i3 = 8;
                            i4 = 4;
                            i5 = 7;
                            i6 = 6;
                        }
                        i5 = i7;
                        i6 = i8;
                        i4 = i9;
                        i3 = i10;
                    }
                    ru0Var = ru0Var3;
                } else {
                    i2 = 9;
                    i3 = 8;
                    i4 = 4;
                    i5 = 7;
                    i6 = 6;
                    if (z && (i == 0 || i == 1)) {
                        ru0Var = new ru0(35, 0);
                    } else if (z && i == 3) {
                        ru0Var = new ru0(15, 0);
                    } else if (z && i == 2) {
                        ru0Var = new ru0(23, 0);
                    } else {
                        if (cause instanceof ab2) {
                            ru0Var2 = new ru0(13, lw4.u(((ab2) cause).U));
                        } else if (cause instanceof va2) {
                            ru0Var = new ru0(14, ((va2) cause).R);
                        } else if (cause instanceof OutOfMemoryError) {
                            ru0Var = new ru0(14, 0);
                        } else if (cause instanceof ek) {
                            ru0Var2 = new ru0(17, ((ek) cause).R);
                        } else if (cause instanceof hk) {
                            ru0Var2 = new ru0(18, ((hk) cause).R);
                        } else if (cause instanceof MediaCodec.CryptoException) {
                            int errorCode = ((MediaCodec.CryptoException) cause).getErrorCode();
                            switch (lw4.t(errorCode)) {
                                case 6002:
                                    i23 = 24;
                                    break;
                                case 6003:
                                    i23 = 28;
                                    break;
                                case 6004:
                                    i23 = 25;
                                    break;
                                case 6005:
                                    i23 = 26;
                                    break;
                            }
                            ru0Var2 = new ru0(i23, errorCode);
                        } else {
                            ru0Var = new ru0(22, 0);
                        }
                        ru0Var = ru0Var2;
                    }
                }
                this.c.reportPlaybackErrorEvent(fd2.e().setTimeSinceCreatedMillis(jElapsedRealtime - this.d).setErrorCode(ru0Var.a).setSubErrorCode(ru0Var.b).setException(ez2Var).build());
                i11 = 1;
                this.A = true;
                this.n = null;
                i12 = 2;
            }
            i2 = 9;
            i3 = 8;
            i4 = 4;
            i5 = 7;
            i6 = 6;
            this.c.reportPlaybackErrorEvent(fd2.e().setTimeSinceCreatedMillis(jElapsedRealtime - this.d).setErrorCode(ru0Var.a).setSubErrorCode(ru0Var.b).setException(ez2Var).build());
            i11 = 1;
            this.A = true;
            this.n = null;
            i12 = 2;
        }
        if (t65Var.h(i12)) {
            mj4 mj4VarI0 = sz2Var.i0();
            boolean zA = mj4VarI0.a(i12);
            boolean zA2 = mj4VarI0.a(i11);
            boolean zA3 = mj4VarI0.a(3);
            if (zA || zA2 || zA3) {
                if (zA) {
                    mc1Var = null;
                } else {
                    mc1Var = null;
                    if (!lw4.a(this.r, null)) {
                        int i25 = this.r == null ? 1 : 0;
                        this.r = null;
                        x(1, jElapsedRealtime, null, i25);
                    }
                }
                if (!zA2 && !lw4.a(this.s, mc1Var)) {
                    int i26 = this.s == null ? 1 : 0;
                    this.s = mc1Var;
                    x(0, jElapsedRealtime, mc1Var, i26);
                }
                if (!zA3 && !lw4.a(this.t, mc1Var)) {
                    int i27 = this.t == null ? 1 : 0;
                    this.t = mc1Var;
                    x(2, jElapsedRealtime, mc1Var, i27);
                }
                r8 = mc1Var;
            } else {
                i4 = i4;
                r8 = 0;
            }
        } else {
            i4 = i4;
            r8 = 0;
        }
        if (t(this.o)) {
            ne1 ne1Var = this.o;
            mc1 mc1Var2 = (mc1) ne1Var.T;
            if (mc1Var2.t != -1) {
                int i28 = ne1Var.S;
                if (!lw4.a(this.r, mc1Var2)) {
                    int i29 = (this.r == null && i28 == 0) ? 1 : i28;
                    this.r = mc1Var2;
                    x(1, jElapsedRealtime, mc1Var2, i29);
                }
                this.o = r8;
            }
        }
        if (t(this.p)) {
            ne1 ne1Var2 = this.p;
            mc1 mc1Var3 = (mc1) ne1Var2.T;
            int i30 = ne1Var2.S;
            if (!lw4.a(this.s, mc1Var3)) {
                int i31 = (this.s == null && i30 == 0) ? 1 : i30;
                this.s = mc1Var3;
                x(0, jElapsedRealtime, mc1Var3, i31);
            }
            this.p = r8;
        }
        if (t(this.q)) {
            ne1 ne1Var3 = this.q;
            mc1 mc1Var4 = (mc1) ne1Var3.T;
            int i32 = ne1Var3.S;
            if (!lw4.a(this.t, mc1Var4)) {
                int i33 = (this.t == null && i32 == 0) ? 1 : i32;
                this.t = mc1Var4;
                x(2, jElapsedRealtime, mc1Var4, i33);
            }
            this.q = r8;
        }
        switch (pq2.c(this.a).d()) {
            case 0:
                i13 = 0;
                break;
            case 1:
                i13 = i2;
                break;
            case 2:
                i13 = 2;
                break;
            case 3:
                i13 = i4;
                break;
            case 4:
                i13 = 5;
                break;
            case 5:
                i13 = i6;
                break;
            case 6:
            case 8:
            default:
                i13 = 1;
                break;
            case 7:
                i13 = 3;
                break;
            case 9:
                i13 = i3;
                break;
            case 10:
                i13 = i5;
                break;
        }
        if (i13 != this.m) {
            this.m = i13;
            this.c.reportNetworkEvent(fd2.a().setNetworkType(i13).setTimeSinceCreatedMillis(jElapsedRealtime - this.d).build());
        }
        if (sz2Var.e() != 2) {
            this.u = false;
        }
        if (sz2Var.Y() == null) {
            this.w = false;
            i14 = 10;
        } else {
            i14 = 10;
            if (t65Var.h(10)) {
                this.w = true;
            }
        }
        int iE = sz2Var.e();
        if (this.u) {
            i15 = 5;
        } else if (this.w) {
            i15 = 13;
        } else if (iE == i4) {
            i15 = 11;
        } else {
            i15 = 12;
            if (iE != 2) {
                if (iE != 3) {
                    z2 = true;
                    if (iE != 1 || this.l == 0) {
                        i15 = this.l;
                    }
                } else if (sz2Var.s()) {
                    i15 = sz2Var.z0() != 0 ? i2 : 3;
                } else {
                    i15 = i4;
                }
                if (this.l != i15) {
                    this.l = i15;
                    this.A = z2;
                    this.c.reportPlaybackStateEvent(gd2.g().setState(this.l).setTimeSinceCreatedMillis(jElapsedRealtime - this.d).build());
                }
                if (t65Var.h(1028)) {
                    wr0Var = this.b;
                    u9 u9Var3 = (u9) ((SparseArray) t65Var.T).get(1028);
                    u9Var3.getClass();
                    synchronized (wr0Var) {
                        try {
                            str = wr0Var.f;
                            if (str != null) {
                                vr0 vr0Var4 = (vr0) wr0Var.c.get(str);
                                vr0Var4.getClass();
                                wr0Var.a(vr0Var4);
                            }
                            it = wr0Var.c.values().iterator();
                            while (it.hasNext()) {
                                vr0Var = (vr0) it.next();
                                it.remove();
                                if (!vr0Var.e && (hd2Var = wr0Var.d) != null) {
                                    hd2Var.w(u9Var3, vr0Var.a);
                                }
                            }
                        } catch (Throwable th3) {
                            throw th3;
                        }
                    }
                }
            }
            int i34 = this.l;
            if (i34 == 0 || i34 == 2 || i34 == 12) {
                i15 = 2;
            } else if (sz2Var.s()) {
                i15 = sz2Var.z0() != 0 ? i14 : i6;
            } else {
                i15 = i5;
            }
        }
        z2 = true;
        if (this.l != i15) {
            this.l = i15;
            this.A = z2;
            this.c.reportPlaybackStateEvent(gd2.g().setState(this.l).setTimeSinceCreatedMillis(jElapsedRealtime - this.d).build());
        }
        if (t65Var.h(1028)) {
            wr0Var = this.b;
            u9 u9Var4 = (u9) ((SparseArray) t65Var.T).get(1028);
            u9Var4.getClass();
            synchronized (wr0Var) {
                str = wr0Var.f;
                if (str != null) {
                    vr0 vr0Var5 = (vr0) wr0Var.c.get(str);
                    vr0Var5.getClass();
                    wr0Var.a(vr0Var5);
                }
                it = wr0Var.c.values().iterator();
                while (it.hasNext()) {
                    vr0Var = (vr0) it.next();
                    it.remove();
                    if (!vr0Var.e) {
                    }
                }
            }
        }
    }

    @Override // defpackage.v9
    public final void h(u9 u9Var, int i, long j) {
        aj2 aj2Var = u9Var.d;
        if (aj2Var != null) {
            String strC = this.b.c(u9Var.b, aj2Var);
            HashMap map = this.h;
            Long l = (Long) map.get(strC);
            HashMap map2 = this.g;
            Long l2 = (Long) map2.get(strC);
            map.put(strC, Long.valueOf((l == null ? 0L : l.longValue()) + j));
            map2.put(strC, Long.valueOf((l2 != null ? l2.longValue() : 0L) + ((long) i)));
        }
    }

    @Override // defpackage.v9
    public final void n(u9 u9Var, r52 r52Var, xc2 xc2Var, IOException iOException) {
        this.v = xc2Var.a;
    }

    @Override // defpackage.v9
    public final void o(u9 u9Var, xc2 xc2Var) {
        aj2 aj2Var = u9Var.d;
        if (aj2Var == null) {
            return;
        }
        mc1 mc1Var = xc2Var.c;
        mc1Var.getClass();
        int i = xc2Var.d;
        qb4 qb4Var = u9Var.b;
        aj2Var.getClass();
        ne1 ne1Var = new ne1(mc1Var, i, this.b.c(qb4Var, aj2Var), 8);
        int i2 = xc2Var.b;
        if (i2 != 0) {
            if (i2 == 1) {
                this.p = ne1Var;
                return;
            } else if (i2 != 2) {
                if (i2 != 3) {
                    return;
                }
                this.q = ne1Var;
                return;
            }
        }
        this.o = ne1Var;
    }

    @Override // defpackage.v9
    public final void onPositionDiscontinuity(int i) {
        if (i == 1) {
            this.u = true;
        }
        this.k = i;
    }

    @Override // defpackage.v9
    public final void onVideoSizeChanged(bz4 bz4Var) {
        ne1 ne1Var = this.o;
        if (ne1Var != null) {
            mc1 mc1Var = (mc1) ne1Var.T;
            if (mc1Var.t == -1) {
                lc1 lc1VarA = mc1Var.a();
                lc1VarA.r = bz4Var.a;
                lc1VarA.s = bz4Var.b;
                this.o = new ne1(new mc1(lc1VarA), ne1Var.S, (String) ne1Var.U, 8);
            }
        }
    }

    @Override // defpackage.v9
    public final void s(u9 u9Var, ez2 ez2Var) {
        this.n = ez2Var;
    }

    public final boolean t(ne1 ne1Var) {
        String str;
        if (ne1Var == null) {
            return false;
        }
        String str2 = (String) ne1Var.U;
        wr0 wr0Var = this.b;
        synchronized (wr0Var) {
            str = wr0Var.f;
        }
        return str2.equals(str);
    }

    public final void u() {
        PlaybackMetrics.Builder builder = this.j;
        if (builder != null && this.A) {
            builder.setAudioUnderrunCount(this.z);
            this.j.setVideoFramesDropped(this.x);
            this.j.setVideoFramesPlayed(this.y);
            Long l = (Long) this.g.get(this.i);
            this.j.setNetworkTransferDurationMillis(l == null ? 0L : l.longValue());
            Long l2 = (Long) this.h.get(this.i);
            this.j.setNetworkBytesRead(l2 == null ? 0L : l2.longValue());
            this.j.setStreamSource((l2 == null || l2.longValue() <= 0) ? 0 : 1);
            this.c.reportPlaybackMetrics(this.j.build());
        }
        this.j = null;
        this.i = null;
        this.z = 0;
        this.x = 0;
        this.y = 0;
        this.r = null;
        this.s = null;
        this.t = null;
        this.A = false;
    }

    public final void v(qb4 qb4Var, aj2 aj2Var) {
        int indexOfPeriod;
        int i;
        PlaybackMetrics.Builder builder = this.j;
        if (aj2Var == null || (indexOfPeriod = qb4Var.getIndexOfPeriod(aj2Var.a)) == -1) {
            return;
        }
        nb4 nb4Var = this.f;
        qb4Var.getPeriod(indexOfPeriod, nb4Var);
        int i2 = nb4Var.c;
        pb4 pb4Var = this.e;
        qb4Var.getWindow(i2, pb4Var);
        oc2 oc2Var = pb4Var.c.b;
        if (oc2Var == null) {
            i = 0;
        } else {
            int iJ = lw4.J(oc2Var.a, oc2Var.b);
            if (iJ == 0) {
                i = 3;
            } else if (iJ != 1) {
                i = iJ != 2 ? 1 : 4;
            } else {
                i = 5;
            }
        }
        builder.setStreamType(i);
        if (pb4Var.m != -9223372036854775807L && !pb4Var.k && !pb4Var.i && !pb4Var.a()) {
            builder.setMediaDurationMillis(lw4.e0(pb4Var.m));
        }
        builder.setPlaybackType(pb4Var.a() ? 2 : 1);
        this.A = true;
    }

    public final void w(u9 u9Var, String str) {
        aj2 aj2Var = u9Var.d;
        if ((aj2Var == null || !aj2Var.b()) && str.equals(this.i)) {
            u();
        }
        this.g.remove(str);
        this.h.remove(str);
    }

    public final void x(int i, long j, mc1 mc1Var, int i2) {
        int i3;
        TrackChangeEvent.Builder timeSinceCreatedMillis = aj.j(i).setTimeSinceCreatedMillis(j - this.d);
        if (mc1Var != null) {
            timeSinceCreatedMillis.setTrackState(1);
            if (i2 != 1) {
                i3 = 3;
                if (i2 != 2) {
                    i3 = i2 != 3 ? 1 : 4;
                }
            } else {
                i3 = 2;
            }
            timeSinceCreatedMillis.setTrackChangeReason(i3);
            String str = mc1Var.l;
            if (str != null) {
                timeSinceCreatedMillis.setContainerMimeType(str);
            }
            String str2 = mc1Var.m;
            if (str2 != null) {
                timeSinceCreatedMillis.setSampleMimeType(str2);
            }
            String str3 = mc1Var.j;
            if (str3 != null) {
                timeSinceCreatedMillis.setCodecName(str3);
            }
            int i4 = mc1Var.i;
            if (i4 != -1) {
                timeSinceCreatedMillis.setBitrate(i4);
            }
            int i5 = mc1Var.s;
            if (i5 != -1) {
                timeSinceCreatedMillis.setWidth(i5);
            }
            int i6 = mc1Var.t;
            if (i6 != -1) {
                timeSinceCreatedMillis.setHeight(i6);
            }
            int i7 = mc1Var.A;
            if (i7 != -1) {
                timeSinceCreatedMillis.setChannelCount(i7);
            }
            int i8 = mc1Var.B;
            if (i8 != -1) {
                timeSinceCreatedMillis.setAudioSampleRate(i8);
            }
            String str4 = mc1Var.d;
            if (str4 != null) {
                int i9 = lw4.a;
                String[] strArrSplit = str4.split("-", -1);
                Pair pairCreate = Pair.create(strArrSplit[0], strArrSplit.length >= 2 ? strArrSplit[1] : null);
                timeSinceCreatedMillis.setLanguage((String) pairCreate.first);
                Object obj = pairCreate.second;
                if (obj != null) {
                    timeSinceCreatedMillis.setLanguageRegion((String) obj);
                }
            }
            float f = mc1Var.u;
            if (f != -1.0f) {
                timeSinceCreatedMillis.setVideoFrameRate(f);
            }
        } else {
            timeSinceCreatedMillis.setTrackState(0);
        }
        this.A = true;
        this.c.reportTrackChangeEvent(timeSinceCreatedMillis.build());
    }
}
