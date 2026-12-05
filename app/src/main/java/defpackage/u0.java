package defpackage;

import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class u0 {
    public static /* synthetic */ boolean a(Unsafe unsafe, z0 z0Var, long j, Object obj, Object obj2) {
        while (!unsafe.compareAndSwapObject(z0Var, j, obj, obj2)) {
            if (unsafe.getObject(z0Var, j) != obj) {
                return false;
            }
        }
        return true;
    }
}
