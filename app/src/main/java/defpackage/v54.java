package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public abstract class v54 extends sj0 implements bg1 {
    private final int arity;

    public v54(int i, qj0 qj0Var) {
        super(qj0Var);
        this.arity = i;
    }

    @Override // defpackage.bg1
    public int getArity() {
        return this.arity;
    }

    @Override // defpackage.nr
    public String toString() {
        if (getCompletion() != null) {
            return super.toString();
        }
        bi3.a.getClass();
        String strA = ci3.a(this);
        xv1.e(strA, "renderLambdaToString(...)");
        return strA;
    }
}
