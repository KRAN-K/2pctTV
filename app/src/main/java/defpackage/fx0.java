package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class fx0 implements fd3 {
    public static final Object T = new Object();
    public volatile y71 R;
    public volatile Object S;

    public static fd3 a(y71 y71Var) {
        if (y71Var instanceof fx0) {
            return y71Var;
        }
        fx0 fx0Var = new fx0();
        fx0Var.S = T;
        fx0Var.R = y71Var;
        return fx0Var;
    }

    @Override // defpackage.fd3
    public final Object get() {
        Object obj;
        Object obj2 = this.S;
        Object obj3 = T;
        if (obj2 != obj3) {
            return obj2;
        }
        synchronized (this) {
            try {
                obj = this.S;
                if (obj == obj3) {
                    obj = this.R.get();
                    Object obj4 = this.S;
                    if (obj4 != obj3 && obj4 != obj) {
                        throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj4 + " & " + obj + ". This is likely due to a circular dependency.");
                    }
                    this.S = obj;
                    this.R = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return obj;
    }
}
