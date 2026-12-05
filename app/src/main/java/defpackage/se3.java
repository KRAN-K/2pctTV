package defpackage;

import java.util.HashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class se3 {
    public static final re3 b = new re3(true, null, null);
    public static final se3 c = new se3();
    public final eo2 a;

    public se3() {
        eo2 eo2Var = new eo2();
        eo2Var.T = new Object();
        eo2Var.S = 0;
        eo2Var.R = false;
        eo2Var.V = new HashMap();
        eo2Var.W = new CopyOnWriteArraySet();
        eo2Var.U = new AtomicReference(b);
        this.a = eo2Var;
    }
}
