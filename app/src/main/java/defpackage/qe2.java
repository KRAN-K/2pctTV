package defpackage;

import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class qe2 {
    public final Bundle a;
    public jf2 b;

    public qe2(jf2 jf2Var, boolean z) {
        if (jf2Var == null) {
            throw new IllegalArgumentException("selector must not be null");
        }
        Bundle bundle = new Bundle();
        this.a = bundle;
        this.b = jf2Var;
        bundle.putBundle("selector", jf2Var.a);
        bundle.putBoolean("activeScan", z);
    }

    public final void a() {
        if (this.b == null) {
            jf2 jf2VarB = jf2.b(this.a.getBundle("selector"));
            this.b = jf2VarB;
            if (jf2VarB == null) {
                this.b = jf2.c;
            }
        }
    }

    public final boolean b() {
        return this.a.getBoolean("activeScan");
    }

    public final boolean equals(Object obj) {
        if (obj instanceof qe2) {
            qe2 qe2Var = (qe2) obj;
            a();
            jf2 jf2Var = this.b;
            qe2Var.a();
            if (jf2Var.equals(qe2Var.b) && b() == qe2Var.b()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        a();
        return (this.b.hashCode() ^ (b() ? 1 : 0)) == true ? 1 : 0;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DiscoveryRequest{ selector=");
        a();
        sb.append(this.b);
        sb.append(", activeScan=");
        sb.append(b());
        sb.append(", isValid=");
        a();
        jf2 jf2Var = this.b;
        jf2Var.a();
        return t00.q(" }", sb, !jf2Var.b.contains(null));
    }
}
