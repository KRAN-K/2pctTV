package defpackage;

import android.os.RemoteException;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class bh2 implements Runnable {
    public final /* synthetic */ int R;
    public final /* synthetic */ ih2 S;

    public /* synthetic */ bh2(ih2 ih2Var, int i) {
        this.R = i;
        this.S = ih2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.R) {
            case 0:
                ih2 ih2Var = this.S;
                gh2 gh2Var = ih2Var.t;
                if (gh2Var != null) {
                    ih2Var.s.s0(gh2Var);
                    return;
                }
                return;
            case 1:
                this.S.getClass();
                return;
            case 2:
                ih2 ih2Var2 = this.S;
                synchronized (ih2Var2.a) {
                    try {
                        if (ih2Var2.u) {
                            return;
                        }
                        final qt3 qt3VarH1 = ih2Var2.s.h1();
                        if (!ih2Var2.c.hasMessages(1)) {
                            qt3 qt3Var = ih2Var2.r.c;
                            rz2 rz2Var = qt3VarH1.a;
                            int i = rz2Var.b;
                            rz2 rz2Var2 = qt3Var.a;
                            if (i == rz2Var2.b && rz2Var.e == rz2Var2.e && rz2Var.h == rz2Var2.h && rz2Var.i == rz2Var2.i) {
                                r74 r74Var = ih2Var2.g.g;
                                st1 st1VarQ = r74Var.Q();
                                for (int i2 = 0; i2 < st1VarQ.size(); i2++) {
                                    final gg2 gg2Var = (gg2) st1VarQ.get(i2);
                                    final boolean zB0 = r74Var.b0(gg2Var, 16);
                                    final boolean zB1 = r74Var.b0(gg2Var, 17);
                                    ih2Var2.b(gg2Var, new hh2() { // from class: ch2
                                        @Override // defpackage.hh2
                                        public final void f(fg2 fg2Var, int i3) {
                                            fg2Var.h(i3, qt3VarH1, zB0, zB1, gg2Var.c);
                                        }
                                    });
                                }
                                try {
                                    ih2Var2.h.j.h(0, qt3VarH1, true, true, 0);
                                } catch (RemoteException e) {
                                    qi5.e("MediaSessionImpl", "Exception in using media1 API", e);
                                }
                            }
                            break;
                        }
                        ih2Var2.r();
                        return;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            default:
                this.S.r();
                return;
        }
    }
}
