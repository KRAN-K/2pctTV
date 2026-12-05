package defpackage;

import java.io.Serializable;
import java.util.HashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class eo2 implements ht2 {
    public boolean R;
    public int S;
    public Object T;
    public Object U;
    public Object V;
    public Serializable W;

    @Override // defpackage.ht2
    public void c(Executor executor, gt2 gt2Var) {
        g04 g04Var;
        synchronized (this.T) {
            g04 g04Var2 = (g04) ((HashMap) this.V).remove(gt2Var);
            if (g04Var2 != null) {
                g04Var2.T.set(false);
                ((CopyOnWriteArraySet) this.W).remove(g04Var2);
            }
            g04Var = new g04((AtomicReference) this.U, executor, gt2Var);
            ((HashMap) this.V).put(gt2Var, g04Var);
            ((CopyOnWriteArraySet) this.W).add(g04Var);
        }
        g04Var.a(0);
    }

    @Override // defpackage.ht2
    public void d(gt2 gt2Var) {
        synchronized (this.T) {
            g04 g04Var = (g04) ((HashMap) this.V).remove(gt2Var);
            if (g04Var != null) {
                g04Var.T.set(false);
                ((CopyOnWriteArraySet) this.W).remove(g04Var);
            }
        }
    }
}
