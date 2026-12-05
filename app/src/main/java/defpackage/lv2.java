package defpackage;

import java.security.MessageDigest;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class lv2 implements h02 {
    public final hz b = new hz();

    @Override // defpackage.h02
    public final void b(MessageDigest messageDigest) {
        int i = 0;
        while (true) {
            hz hzVar = this.b;
            if (i >= hzVar.T) {
                return;
            }
            hv2 hv2Var = (hv2) hzVar.j(i);
            Object objN = this.b.n(i);
            gv2 gv2Var = hv2Var.b;
            if (hv2Var.d == null) {
                hv2Var.d = hv2Var.c.getBytes(h02.a);
            }
            gv2Var.d(hv2Var.d, objN, messageDigest);
            i++;
        }
    }

    public final Object c(hv2 hv2Var) {
        hz hzVar = this.b;
        return hzVar.containsKey(hv2Var) ? hzVar.getOrDefault(hv2Var, null) : hv2Var.a;
    }

    @Override // defpackage.h02
    public final boolean equals(Object obj) {
        if (obj instanceof lv2) {
            return this.b.equals(((lv2) obj).b);
        }
        return false;
    }

    @Override // defpackage.h02
    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return "Options{values=" + this.b + '}';
    }
}
