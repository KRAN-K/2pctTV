package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class jo2 extends rr3 implements go2 {
    public static final /* synthetic */ AtomicReferenceFieldUpdater h = AtomicReferenceFieldUpdater.newUpdater(jo2.class, Object.class, "owner$volatile");
    private volatile /* synthetic */ Object owner$volatile;

    public jo2() {
        super(1);
        this.owner$volatile = gj5.a;
    }

    public final Object d(sj0 sj0Var) {
        int i;
        while (true) {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = rr3.g;
            int i2 = atomicIntegerFieldUpdater.get(this);
            int i3 = this.a;
            if (i2 > i3) {
                do {
                    i = atomicIntegerFieldUpdater.get(this);
                    if (i <= i3) {
                        break;
                    }
                } while (!atomicIntegerFieldUpdater.compareAndSet(this, i, i3));
            } else {
                pu4 pu4Var = pu4.a;
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = h;
                if (i2 <= 0) {
                    f40 f40VarA = d66.a(bv2.d(sj0Var));
                    try {
                        io2 io2Var = new io2(this, f40VarA);
                        while (true) {
                            int andDecrement = atomicIntegerFieldUpdater.getAndDecrement(this);
                            if (andDecrement <= i3) {
                                if (andDecrement > 0) {
                                    jo2 jo2Var = io2Var.S;
                                    atomicReferenceFieldUpdater.set(jo2Var, null);
                                    io2Var.R.e(pu4Var, new ho2(jo2Var, io2Var, 0));
                                    break;
                                }
                                if (b(io2Var)) {
                                    break;
                                }
                            }
                        }
                        Object objT = f40VarA.t();
                        tk0 tk0Var = tk0.R;
                        if (objT != tk0Var) {
                            objT = pu4Var;
                        }
                        return objT == tk0Var ? objT : pu4Var;
                    } catch (Throwable th) {
                        f40VarA.B();
                        throw th;
                    }
                }
                if (atomicIntegerFieldUpdater.compareAndSet(this, i2, i2 - 1)) {
                    atomicReferenceFieldUpdater.set(this, null);
                    return pu4Var;
                }
            }
        }
    }

    public final void e(Object obj) {
        while (Math.max(rr3.g.get(this), 0) == 0) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = h;
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            y11 y11Var = gj5.a;
            if (obj2 != y11Var) {
                if (obj2 != obj && obj != null) {
                    throw new IllegalStateException(("This mutex is locked by " + obj2 + ", but " + obj + " is expected").toString());
                }
                do {
                    if (atomicReferenceFieldUpdater.compareAndSet(this, obj2, y11Var)) {
                        c();
                        return;
                    }
                } while (atomicReferenceFieldUpdater.get(this) == obj2);
            }
        }
        throw new IllegalStateException("This mutex is not locked");
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Mutex@");
        sb.append(sn0.b(this));
        sb.append("[isLocked=");
        sb.append(Math.max(rr3.g.get(this), 0) == 0);
        sb.append(",owner=");
        sb.append(h.get(this));
        sb.append(']');
        return sb.toString();
    }
}
