package defpackage;

import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ej {
    public static final ej d;
    public final int a;
    public final int b;
    public final wt1 c;

    static {
        ej ejVar;
        if (lw4.a >= 33) {
            vt1 vt1Var = new vt1(4);
            for (int i = 1; i <= 10; i++) {
                vt1Var.a(Integer.valueOf(lw4.p(i)));
            }
            ejVar = new ej(2, vt1Var.f());
        } else {
            ejVar = new ej(2, 10);
        }
        d = ejVar;
    }

    public ej(int i, Set set) {
        this.a = i;
        wt1 wt1VarM = wt1.m(set);
        this.c = wt1VarM;
        uu4 it = wt1VarM.iterator();
        int iMax = 0;
        while (it.hasNext()) {
            iMax = Math.max(iMax, Integer.bitCount(((Integer) it.next()).intValue()));
        }
        this.b = iMax;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ej)) {
            return false;
        }
        ej ejVar = (ej) obj;
        return this.a == ejVar.a && this.b == ejVar.b && lw4.a(this.c, ejVar.c);
    }

    public final int hashCode() {
        int i = ((this.a * 31) + this.b) * 31;
        wt1 wt1Var = this.c;
        return i + (wt1Var == null ? 0 : wt1Var.hashCode());
    }

    public final String toString() {
        return "AudioProfile[format=" + this.a + ", maxChannelCount=" + this.b + ", channelMasks=" + this.c + "]";
    }

    public ej(int i, int i2) {
        this.a = i;
        this.b = i2;
        this.c = null;
    }
}
