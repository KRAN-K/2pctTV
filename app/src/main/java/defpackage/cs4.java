package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class cs4 {
    public static final cs4 R;
    public static final cs4 S;
    public static final cs4 T;
    public static final cs4 U;
    public static final cs4 V;
    public static final cs4 W;
    public static final /* synthetic */ cs4[] X;

    static {
        cs4 cs4Var = new cs4("ROOT", 0);
        R = cs4Var;
        cs4 cs4Var2 = new cs4("GENERAL", 1);
        S = cs4Var2;
        cs4 cs4Var3 = new cs4("INTERFACE", 2);
        T = cs4Var3;
        cs4 cs4Var4 = new cs4("PLAYER", 3);
        U = cs4Var4;
        cs4 cs4Var5 = new cs4("SUBTITLES", 4);
        V = cs4Var5;
        cs4 cs4Var6 = new cs4("RESET", 5);
        W = cs4Var6;
        cs4[] cs4VarArr = {cs4Var, cs4Var2, cs4Var3, cs4Var4, cs4Var5, cs4Var6};
        X = cs4VarArr;
        oa6.b(cs4VarArr);
    }

    public static cs4 valueOf(String str) {
        return (cs4) Enum.valueOf(cs4.class, str);
    }

    public static cs4[] values() {
        return (cs4[]) X.clone();
    }
}
