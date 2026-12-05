package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class tw3 {
    public static final tw3 R;
    public static final tw3 S;
    public static final tw3 T;
    public static final /* synthetic */ tw3[] U;

    static {
        tw3 tw3Var = new tw3("INTRO", 0);
        R = tw3Var;
        tw3 tw3Var2 = new tw3("RECAP", 1);
        S = tw3Var2;
        tw3 tw3Var3 = new tw3("OUTRO", 2);
        T = tw3Var3;
        tw3[] tw3VarArr = {tw3Var, tw3Var2, tw3Var3};
        U = tw3VarArr;
        oa6.b(tw3VarArr);
    }

    public static tw3 valueOf(String str) {
        return (tw3) Enum.valueOf(tw3.class, str);
    }

    public static tw3[] values() {
        return (tw3[]) U.clone();
    }
}
