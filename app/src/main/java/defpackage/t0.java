package defpackage;

import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class t0 {
    public static /* synthetic */ boolean a(Unsafe unsafe, z0 z0Var, long j, i0 i0Var, i0 i0Var2) {
        while (!unsafe.compareAndSwapObject(z0Var, j, i0Var, i0Var2)) {
            if (unsafe.getObject(z0Var, j) != i0Var) {
                return false;
            }
        }
        return true;
    }
}
