package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class pg1 {
    public static final pg1 R;
    public static final pg1 S;
    public static final pg1 T;
    public static final /* synthetic */ pg1[] U;

    static {
        pg1 pg1Var = new pg1("UNKNOWN", 0);
        R = pg1Var;
        pg1 pg1Var2 = new pg1("DEFAULT", 1);
        S = pg1Var2;
        pg1 pg1Var3 = new pg1("YUV", 2);
        T = pg1Var3;
        U = new pg1[]{pg1Var, pg1Var2, pg1Var3};
    }

    public static pg1 valueOf(String str) {
        return (pg1) Enum.valueOf(pg1.class, str);
    }

    public static pg1[] values() {
        return (pg1[]) U.clone();
    }
}
