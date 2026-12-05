package defpackage;

import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class fs1 extends sc1 {
    public final /* synthetic */ int U = 1;
    public final Object V;

    public fs1(ws1 ws1Var) {
        super(ws1Var);
        this.V = new AtomicBoolean(false);
    }

    @Override // defpackage.sc1, java.lang.AutoCloseable
    public void close() throws Exception {
        switch (this.U) {
            case 1:
                if (!((AtomicBoolean) this.V).getAndSet(true)) {
                    super.close();
                }
                break;
            default:
                super.close();
                break;
        }
    }

    public fs1(ws1 ws1Var, gs1 gs1Var) {
        super(ws1Var);
        this.V = new WeakReference(gs1Var);
        a(new es1(this, 0));
    }
}
