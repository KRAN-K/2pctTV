package defpackage;

import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class t4 extends WeakReference {
    public final h02 a;
    public final boolean b;
    public al3 c;

    public t4(h02 h02Var, a41 a41Var, ReferenceQueue referenceQueue) {
        super(a41Var, referenceQueue);
        j26.c(h02Var, "Argument must not be null");
        this.a = h02Var;
        boolean z = a41Var.R;
        this.c = null;
        this.b = z;
    }
}
