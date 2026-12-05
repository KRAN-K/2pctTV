package defpackage;

import java.util.HashSet;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class dh5 implements uu2, pt3 {
    public final /* synthetic */ th5 R;

    public /* synthetic */ dh5(th5 th5Var) {
        this.R = th5Var;
    }

    @Override // defpackage.pt3
    public /* bridge */ /* synthetic */ void B(at3 at3Var, boolean z) {
    }

    @Override // defpackage.pt3
    public void G(at3 at3Var, String str) {
        yc2 yc2Var;
        a72 a72Var = th5.i;
        th5 th5Var = this.R;
        a72Var.a("onSessionStarted with transferType = %d", Integer.valueOf(th5Var.e));
        if (th5Var.a.e0 && th5Var.e == 2) {
            if (th5Var.h == null) {
                a72Var.a("skip restoring session state due to null SessionState", new Object[0]);
            } else {
                sj3 sj3VarA = th5Var.a();
                if (sj3VarA == null) {
                    a72Var.a("skip restoring session state due to null RemoteMediaClient", new Object[0]);
                } else {
                    a72Var.a("resume SessionState to current session", new Object[0]);
                    ut3 ut3Var = th5Var.h;
                    if (ut3Var != null && (yc2Var = ut3Var.R) != null) {
                        sj3.k.a("resume SessionState", new Object[0]);
                        k26.c();
                        if (sj3VarA.y()) {
                            sj3.z(new ec5(sj3VarA, yc2Var, 2));
                        } else {
                            sj3.v();
                        }
                    }
                }
            }
        }
        th5Var.c();
    }

    @Override // defpackage.pt3
    public /* bridge */ /* synthetic */ void H(at3 at3Var) {
    }

    @Override // defpackage.pt3
    public /* bridge */ /* synthetic */ void L(at3 at3Var, String str) {
    }

    @Override // defpackage.pt3
    public /* bridge */ /* synthetic */ void Q(at3 at3Var, int i) {
    }

    @Override // defpackage.pt3
    public /* bridge */ /* synthetic */ void g(at3 at3Var, int i) {
    }

    @Override // defpackage.uu2
    public void onSuccess(Object obj) {
        th5 th5Var = this.R;
        th5Var.h = (ut3) obj;
        wz wzVar = th5Var.g;
        if (wzVar != null) {
            wzVar.a(null);
        }
    }

    @Override // defpackage.pt3
    public void t(at3 at3Var, int i) {
        a72 a72Var = th5.i;
        a72Var.a("onSessionEnded with error = %d", Integer.valueOf(i));
        th5 th5Var = this.R;
        int i2 = th5Var.e;
        if (i2 == 0) {
            a72Var.a("No need to notify transferred if the transfer type is unknown", new Object[0]);
        } else if (th5Var.h != null) {
            a72Var.a("notify transferred with type = %d, sessionState = %s", Integer.valueOf(i2), th5Var.h);
            for (cx5 cx5Var : new HashSet(th5Var.b)) {
                int i3 = th5Var.e;
                switch (cx5Var.a) {
                    case 0:
                        jz5.j.a("onTransferred with type = %d", Integer.valueOf(i3));
                        jz5 jz5Var = (jz5) cx5Var.b;
                        jz5Var.c();
                        n46 n46VarB = jz5Var.c.b(jz5Var.g);
                        z36 z36VarM = b46.m(n46VarB.e());
                        z36VarM.c();
                        b46.v((b46) z36VarM.S, i3);
                        n46VarB.g((b46) z36VarM.a());
                        jz5Var.a.a((p46) n46VarB.a(), 231);
                        jz5Var.i = false;
                        jz5Var.g = null;
                        break;
                }
            }
        } else {
            a72Var.a("No need to notify with null sessionState", new Object[0]);
        }
        if (th5Var.e == 2) {
            return;
        }
        th5Var.c();
    }

    @Override // defpackage.pt3
    public /* bridge */ /* synthetic */ void x(at3 at3Var) {
    }

    @Override // defpackage.pt3
    public /* bridge */ /* synthetic */ void y(at3 at3Var, int i) {
    }
}
