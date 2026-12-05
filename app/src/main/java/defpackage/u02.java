package defpackage;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public abstract class u02 implements bg1, Serializable {
    private final int arity;

    public u02(int i) {
        this.arity = i;
    }

    @Override // defpackage.bg1
    public int getArity() {
        return this.arity;
    }

    public String toString() {
        bi3.a.getClass();
        String strA = ci3.a(this);
        xv1.e(strA, "renderLambdaToString(...)");
        return strA;
    }
}
