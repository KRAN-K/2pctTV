package defpackage;

import java.util.ArrayDeque;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class em2 extends u00 {
    @Override // defpackage.u00
    public final void e(Object obj, Object obj2) {
        fm2 fm2Var = (fm2) obj;
        fm2Var.getClass();
        ArrayDeque arrayDeque = fm2.b;
        synchronized (arrayDeque) {
            arrayDeque.offer(fm2Var);
        }
    }
}
