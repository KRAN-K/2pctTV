package defpackage;

import java.util.HashMap;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class w65 {
    public final qk5 a;
    public final HashMap b = new HashMap();
    public final HashMap c = new HashMap();
    public final Object d = new Object();

    static {
        z62.e("WorkTimer");
    }

    public w65(qk5 qk5Var) {
        this.a = qk5Var;
    }

    public final void a(d65 d65Var) {
        synchronized (this.d) {
            try {
                if (((v65) this.b.remove(d65Var)) != null) {
                    z62 z62VarD = z62.d();
                    Objects.toString(d65Var);
                    z62VarD.getClass();
                    this.c.remove(d65Var);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
