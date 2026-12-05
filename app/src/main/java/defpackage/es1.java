package defpackage;

import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class es1 implements rc1 {
    public final /* synthetic */ int R;
    public final /* synthetic */ Object S;

    public /* synthetic */ es1(Object obj, int i) {
        this.R = i;
        this.S = obj;
    }

    @Override // defpackage.rc1
    public final void a(sc1 sc1Var) {
        rc1 rc1Var;
        switch (this.R) {
            case 0:
                gs1 gs1Var = (gs1) ((WeakReference) ((fs1) this.S).V).get();
                if (gs1Var != null) {
                    gs1Var.k0.execute(new dp0(gs1Var, 21));
                    return;
                }
                return;
            default:
                m40 m40Var = (m40) this.S;
                synchronized (m40Var.T) {
                    try {
                        int i = m40Var.R - 1;
                        m40Var.R = i;
                        if (m40Var.S && i == 0) {
                            m40Var.close();
                        }
                        rc1Var = (rc1) m40Var.W;
                    } catch (Throwable th) {
                        throw th;
                    }
                    break;
                }
                if (rc1Var != null) {
                    rc1Var.a(sc1Var);
                    return;
                }
                return;
        }
    }
}
