package defpackage;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class yi2 extends Binder implements sq1 {
    public final WeakReference e;
    public final ci2 f;
    public final r74 g;
    public final Set h;
    public cj3 i;
    public int j;

    public yi2(ih2 ih2Var) {
        attachInterface(this, "androidx.media3.session.IMediaSession");
        this.e = new WeakReference(ih2Var);
        this.f = ci2.a(ih2Var.f);
        this.g = new r74(ih2Var);
        this.h = Collections.synchronizedSet(new HashSet());
        this.i = cj3.Z;
    }

    public static s42 B0(ih2 ih2Var, gg2 gg2Var, int i, xi2 xi2Var, ri0 ri0Var) {
        if (ih2Var.h()) {
            return ht1.S;
        }
        s42 s42Var = (s42) xi2Var.m(ih2Var, gg2Var, i);
        du3 du3Var = new du3();
        s42Var.a(new p7(ih2Var, du3Var, ri0Var, s42Var, 9), qv0.R);
        return du3Var;
    }

    public static void H0(gg2 gg2Var, int i, tt3 tt3Var) {
        try {
            fg2 fg2Var = gg2Var.d;
            r26.h(fg2Var);
            fg2Var.g(i, tt3Var);
        } catch (RemoteException e) {
            qi5.h("Failed to send result to controller " + gg2Var, e);
        }
    }

    public static li2 I0(ri0 ri0Var) {
        return new li2(new li2(ri0Var, 2), 1);
    }

    public final e73 A0(e73 e73Var) {
        st1 st1Var = e73Var.D.a;
        pt1 pt1VarL = st1.l();
        jt1 jt1Var = new jt1(4);
        for (int i = 0; i < st1Var.size(); i++) {
            lj4 lj4Var = (lj4) st1Var.get(i);
            aj4 aj4Var = lj4Var.b;
            String string = (String) this.i.get(aj4Var);
            if (string == null) {
                StringBuilder sb = new StringBuilder();
                int i2 = this.j;
                this.j = i2 + 1;
                int i3 = lw4.a;
                sb.append(Integer.toString(i2, 36));
                sb.append("-");
                sb.append(aj4Var.b);
                string = sb.toString();
            }
            jt1Var.L(aj4Var, string);
            pt1VarL.a(new lj4(new aj4(string, lj4Var.b.d), lj4Var.c, lj4Var.d, lj4Var.e));
        }
        this.i = jt1Var.h();
        e73 e73VarA = e73Var.a(new mj4(pt1VarL.f()));
        jj4 jj4Var = e73VarA.E;
        if (jj4Var.A.isEmpty()) {
            return e73VarA;
        }
        ij4 ij4VarC = jj4Var.a().c();
        uu4 it = jj4Var.A.values().iterator();
        while (it.hasNext()) {
            fj4 fj4Var = (fj4) it.next();
            aj4 aj4Var2 = fj4Var.a;
            String str = (String) this.i.get(aj4Var2);
            if (str != null) {
                ij4VarC.a(new fj4(new aj4(str, aj4Var2.d), fj4Var.b));
            } else {
                ij4VarC.a(fj4Var);
            }
        }
        return e73VarA.d(ij4VarC.b());
    }

    public final void C0(kq1 kq1Var, int i) {
        if (kq1Var == null) {
            return;
        }
        F0(kq1Var, i, 26, I0(new y61(23)));
    }

    public final int D0(gg2 gg2Var, l73 l73Var, int i) {
        if (l73Var.q0(17)) {
            r74 r74Var = this.g;
            if (!r74Var.b0(gg2Var, 17) && r74Var.b0(gg2Var, 16)) {
                return l73Var.p0() + i;
            }
        }
        return i;
    }

    public final void E0(kq1 kq1Var, int i, Bundle bundle) {
        rg0 rg0Var;
        if (kq1Var == null || bundle == null) {
            return;
        }
        try {
            tt3.a(bundle);
            long jClearCallingIdentity = Binder.clearCallingIdentity();
            try {
                r74 r74Var = this.g;
                IBinder iBinder = ((jq1) kq1Var).e;
                synchronized (r74Var.S) {
                    try {
                        gg2 gg2VarR = r74Var.R(iBinder);
                        rg0Var = gg2VarR != null ? (rg0) ((tg) r74Var.U).getOrDefault(gg2VarR, null) : null;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                ne1 ne1Var = rg0Var != null ? rg0Var.b : null;
                if (ne1Var == null) {
                    Binder.restoreCallingIdentity(jClearCallingIdentity);
                    return;
                }
                synchronized (ne1Var.T) {
                    if (((tg) ne1Var.U).remove(Integer.valueOf(i)) != null) {
                        throw new ClassCastException();
                    }
                }
                Binder.restoreCallingIdentity(jClearCallingIdentity);
            } catch (Throwable th2) {
                Binder.restoreCallingIdentity(jClearCallingIdentity);
                throw th2;
            }
        } catch (RuntimeException e) {
            qi5.h("Ignoring malformed Bundle for SessionResult", e);
        }
    }

    public final void F0(kq1 kq1Var, int i, int i2, xi2 xi2Var) {
        gg2 gg2VarR = this.g.R(((jq1) kq1Var).e);
        if (gg2VarR != null) {
            G0(gg2VarR, i, i2, xi2Var);
        }
    }

    public final void G0(final gg2 gg2Var, final int i, final int i2, final xi2 xi2Var) {
        long jClearCallingIdentity = Binder.clearCallingIdentity();
        try {
            final ih2 ih2Var = (ih2) this.e.get();
            if (ih2Var != null && !ih2Var.h()) {
                lw4.U(ih2Var.l, new Runnable() { // from class: pi2
                    @Override // java.lang.Runnable
                    public final void run() {
                        r74 r74Var = this.R.g;
                        final gg2 gg2Var2 = gg2Var;
                        int i3 = i2;
                        boolean zB0 = r74Var.b0(gg2Var2, i3);
                        final int i4 = i;
                        if (!zB0) {
                            yi2.H0(gg2Var2, i4, new tt3(-4));
                            return;
                        }
                        final ih2 ih2Var2 = ih2Var;
                        hl0 hl0Var = ih2Var2.e;
                        ih2Var2.q(gg2Var2);
                        hl0Var.getClass();
                        final xi2 xi2Var2 = xi2Var;
                        if (i3 != 27) {
                            r74Var.u(gg2Var2, i3, new qg0() { // from class: ti2
                                @Override // defpackage.qg0
                                public final s42 run() {
                                    return (s42) xi2Var2.m(ih2Var2, gg2Var2, i4);
                                }
                            });
                        } else {
                            xi2Var2.m(ih2Var2, gg2Var2, i4);
                            r74Var.u(gg2Var2, i3, new si2());
                        }
                    }
                });
            }
        } finally {
            Binder.restoreCallingIdentity(jClearCallingIdentity);
        }
    }

    public final void J0(kq1 kq1Var, int i, int i2) {
        if (kq1Var == null || i2 < 0) {
            return;
        }
        F0(kq1Var, i, 25, I0(new yo0(i2, 5)));
    }

    public final void K0(kq1 kq1Var, int i, Bundle bundle, boolean z) {
        if (kq1Var == null || bundle == null) {
            return;
        }
        try {
            F0(kq1Var, i, 31, new qi2(new p00(new ii2(0, tc2.b(bundle), z), new ki2(13), 17), 1));
        } catch (RuntimeException e) {
            qi5.h("Ignoring malformed Bundle for MediaItem", e);
        }
    }

    public final void L0(kq1 kq1Var, int i, Bundle bundle, long j) {
        if (kq1Var == null || bundle == null) {
            return;
        }
        try {
            F0(kq1Var, i, 31, new qi2(new p00(new g00(tc2.b(bundle), j), new ki2(13), 17), 1));
        } catch (RuntimeException e) {
            qi5.h("Ignoring malformed Bundle for MediaItem", e);
        }
    }

    public final void M0(kq1 kq1Var, int i, IBinder iBinder, boolean z) {
        if (kq1Var == null || iBinder == null) {
            return;
        }
        try {
            st1 st1VarA = zx.a(iBinder);
            pt1 pt1VarL = st1.l();
            for (int i2 = 0; i2 < st1VarA.size(); i2++) {
                Bundle bundle = (Bundle) st1VarA.get(i2);
                bundle.getClass();
                pt1VarL.a(tc2.b(bundle));
            }
            F0(kq1Var, i, 20, new qi2(new p00(new ii2(2, pt1VarL.f(), z), new ki2(13), 17), 1));
        } catch (RuntimeException e) {
            qi5.h("Ignoring malformed Bundle for MediaItem", e);
        }
    }

    public final void N0(kq1 kq1Var, int i, IBinder iBinder, int i2, long j) {
        if (kq1Var == null || iBinder == null) {
            return;
        }
        if (i2 == -1 || i2 >= 0) {
            try {
                st1 st1VarA = zx.a(iBinder);
                pt1 pt1VarL = st1.l();
                for (int i3 = 0; i3 < st1VarA.size(); i3++) {
                    Bundle bundle = (Bundle) st1VarA.get(i3);
                    bundle.getClass();
                    pt1VarL.a(tc2.b(bundle));
                }
                F0(kq1Var, i, 20, new qi2(new p00(new to0(j, pt1VarL.f(), i2), new ki2(13), 17), 1));
            } catch (RuntimeException e) {
                qi5.h("Ignoring malformed Bundle for MediaItem", e);
            }
        }
    }

    public final void O0(kq1 kq1Var, int i, float f) {
        if (kq1Var == null || f < 0.0f || f > 1.0f) {
            return;
        }
        F0(kq1Var, i, 24, I0(new w61(f, 2)));
    }

    public final void m0(kq1 kq1Var, int i) {
        if (kq1Var == null) {
            return;
        }
        F0(kq1Var, i, 26, I0(new ki2(3)));
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 35201. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    @Override // android.os.Binder
    public final boolean onTransact(int r17, android.os.Parcel r18, android.os.Parcel r19, int r20) {
        /*
            Method dump skipped, instruction units count: 3520
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yi2.onTransact(int, android.os.Parcel, android.os.Parcel, int):boolean");
    }

    public final void z0(kq1 kq1Var, final int i, final bt3 bt3Var, final int i2, final xi2 xi2Var) {
        long jClearCallingIdentity = Binder.clearCallingIdentity();
        try {
            final ih2 ih2Var = (ih2) this.e.get();
            if (ih2Var != null && !ih2Var.h()) {
                final gg2 gg2VarR = this.g.R(((jq1) kq1Var).e);
                if (gg2VarR == null) {
                    return;
                }
                lw4.U(ih2Var.l, new Runnable() { // from class: oi2
                    @Override // java.lang.Runnable
                    public final void run() {
                        r74 r74Var = this.R.g;
                        gg2 gg2Var = gg2VarR;
                        if (r74Var.Z(gg2Var)) {
                            bt3 bt3Var2 = bt3Var;
                            int i3 = i;
                            if (bt3Var2 != null) {
                                if (!r74Var.d0(gg2Var, bt3Var2)) {
                                    yi2.H0(gg2Var, i3, new tt3(-4));
                                    return;
                                }
                            } else if (!r74Var.c0(gg2Var, i2)) {
                                yi2.H0(gg2Var, i3, new tt3(-4));
                                return;
                            }
                            xi2Var.m(ih2Var, gg2Var, i3);
                        }
                    }
                });
            }
        } finally {
            Binder.restoreCallingIdentity(jClearCallingIdentity);
        }
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }
}
