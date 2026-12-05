package defpackage;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class n44 implements m44, Serializable {
    public final m44 R;
    public volatile transient boolean S;
    public transient Object T;

    public n44(m44 m44Var) {
        this.R = m44Var;
    }

    @Override // defpackage.m44
    public final Object get() {
        if (!this.S) {
            synchronized (this) {
                try {
                    if (!this.S) {
                        Object obj = this.R.get();
                        this.T = obj;
                        this.S = true;
                        return obj;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.T;
    }

    public final String toString() {
        Object obj;
        StringBuilder sb = new StringBuilder("Suppliers.memoize(");
        if (this.S) {
            obj = "<supplier that returned " + this.T + ">";
        } else {
            obj = this.R;
        }
        sb.append(obj);
        sb.append(")");
        return sb.toString();
    }
}
