package defpackage;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class v22 implements c32 {
    public final qc0 R;
    public final d32 S;

    public v22(d32 d32Var, qc0 qc0Var) {
        this.S = d32Var;
        this.R = qc0Var;
    }

    @ru2(q22.ON_DESTROY)
    public void onDestroy(d32 d32Var) {
        qc0 qc0Var = this.R;
        synchronized (qc0Var.S) {
            try {
                v22 v22VarF = qc0Var.f(d32Var);
                if (v22VarF == null) {
                    return;
                }
                qc0Var.o(d32Var);
                Iterator it = ((Set) ((HashMap) qc0Var.U).get(v22VarF)).iterator();
                while (it.hasNext()) {
                    ((HashMap) qc0Var.T).remove((bm) it.next());
                }
                ((HashMap) qc0Var.U).remove(v22VarF);
                v22VarF.S.e().f(v22VarF);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @ru2(q22.ON_START)
    public void onStart(d32 d32Var) {
        this.R.n(d32Var);
    }

    @ru2(q22.ON_STOP)
    public void onStop(d32 d32Var) {
        this.R.o(d32Var);
    }
}
