package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public abstract class a0 implements e02 {
    public abstract Object a();

    public abstract int b(Object obj);

    public final Object c(zn0 zn0Var) {
        xv1.f(zn0Var, "decoder");
        Object objA = a();
        int iB = b(objA);
        hf0 hf0VarS = zn0Var.s(getDescriptor());
        while (true) {
            int iE = hf0VarS.e(getDescriptor());
            if (iE == -1) {
                hf0VarS.m(getDescriptor());
                return f(objA);
            }
            d(hf0VarS, iE + iB, objA);
        }
    }

    public abstract void d(hf0 hf0Var, int i, Object obj);

    @Override // defpackage.e02
    public Object deserialize(zn0 zn0Var) {
        xv1.f(zn0Var, "decoder");
        return c(zn0Var);
    }

    public abstract Object e(Object obj);

    public abstract Object f(Object obj);
}
