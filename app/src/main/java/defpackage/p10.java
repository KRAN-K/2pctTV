package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class p10 {
    public static final p10 R;
    public static final p10 S;
    public static final p10 T;
    public static final p10 U;
    public static final p10 V;
    public static final p10 W;
    public static final /* synthetic */ p10[] X;

    static {
        p10 p10Var = new p10("UNKNOWN", 0);
        R = p10Var;
        p10 p10Var2 = new p10("INACTIVE", 1);
        S = p10Var2;
        p10 p10Var3 = new p10("SEARCHING", 2);
        T = p10Var3;
        p10 p10Var4 = new p10("FLASH_REQUIRED", 3);
        U = p10Var4;
        p10 p10Var5 = new p10("CONVERGED", 4);
        V = p10Var5;
        p10 p10Var6 = new p10("LOCKED", 5);
        W = p10Var6;
        X = new p10[]{p10Var, p10Var2, p10Var3, p10Var4, p10Var5, p10Var6};
    }

    public static p10 valueOf(String str) {
        return (p10) Enum.valueOf(p10.class, str);
    }

    public static p10[] values() {
        return (p10[]) X.clone();
    }
}
