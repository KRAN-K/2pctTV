package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class o44 implements m44 {
    public static final qf0 T = new qf0(4);
    public volatile m44 R;
    public Object S;

    @Override // defpackage.m44
    public final Object get() {
        m44 m44Var = this.R;
        qf0 qf0Var = T;
        if (m44Var != qf0Var) {
            synchronized (this) {
                try {
                    if (this.R != qf0Var) {
                        Object obj = this.R.get();
                        this.S = obj;
                        this.R = qf0Var;
                        return obj;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.S;
    }

    public final String toString() {
        Object obj = this.R;
        StringBuilder sb = new StringBuilder("Suppliers.memoize(");
        if (obj == T) {
            obj = "<supplier that returned " + this.S + ">";
        }
        sb.append(obj);
        sb.append(")");
        return sb.toString();
    }
}
