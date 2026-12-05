package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class iq3 {
    public static final iq3 R;
    public static final iq3 S;
    public static final iq3 T;
    public static final iq3 U;
    public static final iq3 V;
    public static final /* synthetic */ iq3[] W;

    static {
        iq3 iq3Var = new iq3("ALL", 0);
        R = iq3Var;
        iq3 iq3Var2 = new iq3("MOVIES", 1);
        S = iq3Var2;
        iq3 iq3Var3 = new iq3("SERIES", 2);
        T = iq3Var3;
        iq3 iq3Var4 = new iq3("TOP_RATED", 3);
        U = iq3Var4;
        iq3 iq3Var5 = new iq3("NEWEST", 4);
        V = iq3Var5;
        iq3[] iq3VarArr = {iq3Var, iq3Var2, iq3Var3, iq3Var4, iq3Var5};
        W = iq3VarArr;
        oa6.b(iq3VarArr);
    }

    public static iq3 valueOf(String str) {
        return (iq3) Enum.valueOf(iq3.class, str);
    }

    public static iq3[] values() {
        return (iq3[]) W.clone();
    }
}
