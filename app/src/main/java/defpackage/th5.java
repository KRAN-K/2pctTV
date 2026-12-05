package defpackage;

import android.os.Looper;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class th5 {
    public static final a72 i = new a72("SessionTransController", null);
    public final w50 a;
    public ot3 f;
    public wz g;
    public ut3 h;
    public final Set b = Collections.synchronizedSet(new HashSet());
    public int e = 0;
    public final ui3 c = new ui3(Looper.getMainLooper(), 4);
    public final jh5 d = new jh5(this, 0);

    public th5(w50 w50Var) {
        this.a = w50Var;
    }

    public final sj3 a() {
        ot3 ot3Var = this.f;
        a72 a72Var = i;
        if (ot3Var == null) {
            a72Var.a("skip transferring as SessionManager is null", new Object[0]);
            return null;
        }
        y50 y50VarC = ot3Var.c();
        if (y50VarC == null) {
            a72Var.a("skip transferring as CastSession is null", new Object[0]);
            return null;
        }
        k26.c();
        return y50VarC.j;
    }

    public final void b(int i2) {
        wz wzVar = this.g;
        if (wzVar != null) {
            wzVar.d = true;
            zz zzVar = wzVar.b;
            if (zzVar != null && zzVar.S.cancel(true)) {
                wzVar.a = null;
                wzVar.b = null;
                wzVar.c = null;
            }
        }
        i.a("notify failed transfer with type = %d, reason = %d", Integer.valueOf(this.e), Integer.valueOf(i2));
        for (cx5 cx5Var : new HashSet(this.b)) {
            int i3 = this.e;
            switch (cx5Var.a) {
                case 0:
                    jz5.j.a("onTransferFailed with type = %d and reason = %d", Integer.valueOf(i3), Integer.valueOf(i2));
                    jz5 jz5Var = (jz5) cx5Var.b;
                    jz5Var.c();
                    n46 n46VarB = jz5Var.c.b(jz5Var.g);
                    z36 z36VarM = b46.m(n46VarB.e());
                    z36VarM.c();
                    b46.v((b46) z36VarM.S, i3);
                    z36VarM.c();
                    b46.w((b46) z36VarM.S, i2);
                    n46VarB.g((b46) z36VarM.a());
                    jz5Var.a.a((p46) n46VarB.a(), 232);
                    jz5Var.i = false;
                    break;
                default:
                    ne1 ne1Var = new ne1(11, 19);
                    ne1Var.T = Integer.valueOf(i2);
                    qc0 qc0Var = (qc0) cx5Var.b;
                    ne1Var.U = Boolean.valueOf(((sc5) qc0Var.T).h == 2);
                    qc0.z(qc0Var, new nk6(ne1Var));
                    break;
            }
        }
        c();
    }

    public final void c() {
        ui3 ui3Var = this.c;
        k26.h(ui3Var);
        jh5 jh5Var = this.d;
        k26.h(jh5Var);
        ui3Var.removeCallbacks(jh5Var);
        this.e = 0;
        this.h = null;
    }
}
