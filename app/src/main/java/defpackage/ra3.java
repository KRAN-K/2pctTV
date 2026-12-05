package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ra3 {
    public static final ra3 R;
    public static final ra3 S;
    public static final ra3 T;
    public static final /* synthetic */ ra3[] U;

    static {
        ra3 ra3Var = new ra3("DEFAULT", 0);
        R = ra3Var;
        ra3 ra3Var2 = new ra3("VERY_LOW", 1);
        S = ra3Var2;
        ra3 ra3Var3 = new ra3("HIGHEST", 2);
        T = ra3Var3;
        U = new ra3[]{ra3Var, ra3Var2, ra3Var3};
    }

    public static ra3 valueOf(String str) {
        return (ra3) Enum.valueOf(ra3.class, str);
    }

    public static ra3[] values() {
        return (ra3[]) U.clone();
    }
}
