package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class sa3 {
    public static final sa3 R;
    public static final sa3 S;
    public static final /* synthetic */ sa3[] T;

    /* JADX INFO: Fake field, exist only in values array */
    sa3 EF0;

    static {
        sa3 sa3Var = new sa3("IMMEDIATE", 0);
        sa3 sa3Var2 = new sa3("HIGH", 1);
        sa3 sa3Var3 = new sa3("NORMAL", 2);
        R = sa3Var3;
        sa3 sa3Var4 = new sa3("LOW", 3);
        S = sa3Var4;
        T = new sa3[]{sa3Var, sa3Var2, sa3Var3, sa3Var4};
    }

    public static sa3 valueOf(String str) {
        return (sa3) Enum.valueOf(sa3.class, str);
    }

    public static sa3[] values() {
        return (sa3[]) T.clone();
    }
}
