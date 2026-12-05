package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class xo4 {
    public static final xo4 R;
    public static final xo4 S;
    public static final xo4 T;
    public static final /* synthetic */ xo4[] U;

    static {
        xo4 xo4Var = new xo4("AS_IS", 0);
        R = xo4Var;
        xo4 xo4Var2 = new xo4("INVERT", 1);
        S = xo4Var2;
        xo4 xo4Var3 = new xo4("SKIP", 2);
        T = xo4Var3;
        xo4[] xo4VarArr = {xo4Var, xo4Var2, xo4Var3};
        U = xo4VarArr;
        oa6.b(xo4VarArr);
    }

    public static xo4 valueOf(String str) {
        return (xo4) Enum.valueOf(xo4.class, str);
    }

    public static xo4[] values() {
        return (xo4[]) U.clone();
    }
}
