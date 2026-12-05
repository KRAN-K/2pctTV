package defpackage;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class bz1 extends ky1 {
    public final x32 R = new x32(false);

    public final boolean equals(Object obj) {
        if (obj != this) {
            return (obj instanceof bz1) && ((bz1) obj).R.equals(this.R);
        }
        return true;
    }

    public final int hashCode() {
        return this.R.hashCode();
    }

    public final void m(String str, ky1 ky1Var) {
        if (ky1Var == null) {
            ky1Var = xy1.R;
        }
        this.R.put(str, ky1Var);
    }

    public final void n(String str, Long l) {
        m(str, new hz1(l));
    }

    public final void o(String str, String str2) {
        m(str, str2 == null ? xy1.R : new hz1(str2));
    }

    @Override // defpackage.ky1
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public final bz1 d() {
        bz1 bz1Var = new bz1();
        for (Map.Entry entry : (u32) this.R.entrySet()) {
            bz1Var.m((String) entry.getKey(), ((ky1) entry.getValue()).d());
        }
        return bz1Var;
    }

    public final ky1 q(String str) {
        return (ky1) this.R.get(str);
    }

    public final ux1 r(String str) {
        return (ux1) this.R.get(str);
    }

    public final bz1 s(String str) {
        return (bz1) this.R.get(str);
    }
}
