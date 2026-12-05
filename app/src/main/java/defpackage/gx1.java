package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public class gx1 extends nx1 {
    public final boolean T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gx1() {
        super(true);
        boolean z = true;
        O(null);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = nx1.S;
        a90 a90Var = (a90) atomicReferenceFieldUpdater.get(this);
        b90 b90Var = a90Var instanceof b90 ? (b90) a90Var : null;
        if (b90Var == null) {
            z = false;
            break;
        }
        nx1 nx1VarK = b90Var.k();
        while (!nx1VarK.F()) {
            a90 a90Var2 = (a90) atomicReferenceFieldUpdater.get(nx1VarK);
            b90 b90Var2 = a90Var2 instanceof b90 ? (b90) a90Var2 : null;
            if (b90Var2 == null) {
                z = false;
                break;
            }
            nx1VarK = b90Var2.k();
        }
        this.T = z;
    }

    @Override // defpackage.nx1
    public final boolean F() {
        return this.T;
    }

    @Override // defpackage.nx1
    public final boolean G() {
        return true;
    }
}
