package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class n66 {
    public static mx a(int i, ix ixVar, int i2) {
        if ((i2 & 2) != 0) {
            ixVar = ix.R;
        }
        if (i == -2) {
            if (ixVar != ix.R) {
                return new lg0(1, ixVar);
            }
            z70.f.getClass();
            return new mx(y70.b);
        }
        if (i == -1) {
            if (ixVar == ix.R) {
                return new lg0(1, ix.S);
            }
            throw new IllegalArgumentException("CONFLATED capacity cannot be used with non-default onBufferOverflow");
        }
        if (i == 0) {
            return ixVar == ix.R ? new mx(0) : new lg0(1, ixVar);
        }
        if (i != Integer.MAX_VALUE) {
            return ixVar == ix.R ? new mx(i) : new lg0(i, ixVar);
        }
        return new mx(Integer.MAX_VALUE);
    }

    public static final gs3 b(String str, p66 p66Var, es3[] es3VarArr, df1 df1Var) {
        xv1.f(str, "serialName");
        if (c24.J(str)) {
            throw new IllegalArgumentException("Blank serial names are prohibited");
        }
        if (p66Var.equals(r24.b)) {
            throw new IllegalArgumentException("For StructureKind.CLASS please use 'buildClassSerialDescriptor' instead");
        }
        ya0 ya0Var = new ya0(str);
        df1Var.invoke(ya0Var);
        return new gs3(str, p66Var, ya0Var.b.size(), yg.C(es3VarArr), ya0Var);
    }

    public static gs3 c(String str, p66 p66Var, es3[] es3VarArr) {
        xv1.f(str, "serialName");
        if (c24.J(str)) {
            throw new IllegalArgumentException("Blank serial names are prohibited");
        }
        if (p66Var.equals(r24.b)) {
            throw new IllegalArgumentException("For StructureKind.CLASS please use 'buildClassSerialDescriptor' instead");
        }
        ya0 ya0Var = new ya0(str);
        return new gs3(str, p66Var, ya0Var.b.size(), yg.C(es3VarArr), ya0Var);
    }
}
