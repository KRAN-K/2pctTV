package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class q10 {
    public static final q10 R;
    public static final q10 S;
    public static final q10 T;
    public static final q10 U;
    public static final q10 V;
    public static final q10 W;
    public static final q10 X;
    public static final /* synthetic */ q10[] Y;

    static {
        q10 q10Var = new q10("UNKNOWN", 0);
        R = q10Var;
        q10 q10Var2 = new q10("INACTIVE", 1);
        S = q10Var2;
        q10 q10Var3 = new q10("SCANNING", 2);
        T = q10Var3;
        q10 q10Var4 = new q10("PASSIVE_FOCUSED", 3);
        U = q10Var4;
        q10 q10Var5 = new q10("PASSIVE_NOT_FOCUSED", 4);
        V = q10Var5;
        q10 q10Var6 = new q10("LOCKED_FOCUSED", 5);
        W = q10Var6;
        q10 q10Var7 = new q10("LOCKED_NOT_FOCUSED", 6);
        X = q10Var7;
        Y = new q10[]{q10Var, q10Var2, q10Var3, q10Var4, q10Var5, q10Var6, q10Var7};
    }

    public static q10 valueOf(String str) {
        return (q10) Enum.valueOf(q10.class, str);
    }

    public static q10[] values() {
        return (q10[]) Y.clone();
    }
}
