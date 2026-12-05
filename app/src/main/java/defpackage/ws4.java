package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class ws4 {
    public static final ws4 R;
    public static final ws4 S;
    public static final /* synthetic */ ws4[] T;

    static {
        ws4 ws4Var = new ws4("MODERN_TV", 0);
        R = ws4Var;
        ws4 ws4Var2 = new ws4("PHONE", 1);
        S = ws4Var2;
        ws4[] ws4VarArr = {ws4Var, ws4Var2};
        T = ws4VarArr;
        oa6.b(ws4VarArr);
    }

    public static ws4 valueOf(String str) {
        return (ws4) Enum.valueOf(ws4.class, str);
    }

    public static ws4[] values() {
        return (ws4[]) T.clone();
    }
}
