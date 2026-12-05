package defpackage;

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class nh0 implements vr3 {
    public final AtomicReference a;

    public nh0(vr3 vr3Var) {
        this.a = new AtomicReference(vr3Var);
    }

    @Override // defpackage.vr3
    public final Iterator iterator() {
        vr3 vr3Var = (vr3) this.a.getAndSet(null);
        if (vr3Var != null) {
            return vr3Var.iterator();
        }
        throw new IllegalStateException("This sequence can be consumed only once.");
    }
}
