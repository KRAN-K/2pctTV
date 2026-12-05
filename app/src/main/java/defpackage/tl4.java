package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class tl4 {
    public static final tl4 R;
    public static final tl4 S;
    public static final tl4 T;
    public static final /* synthetic */ tl4[] U;

    static {
        tl4 tl4Var = new tl4("SIGN_IN", 0);
        R = tl4Var;
        tl4 tl4Var2 = new tl4("REGISTER", 1);
        S = tl4Var2;
        tl4 tl4Var3 = new tl4("RECOVER", 2);
        T = tl4Var3;
        tl4[] tl4VarArr = {tl4Var, tl4Var2, tl4Var3};
        U = tl4VarArr;
        oa6.b(tl4VarArr);
    }

    public static tl4 valueOf(String str) {
        return (tl4) Enum.valueOf(tl4.class, str);
    }

    public static tl4[] values() {
        return (tl4[]) U.clone();
    }
}
