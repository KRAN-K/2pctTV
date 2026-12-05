package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class tk0 {
    public static final tk0 R;
    public static final /* synthetic */ tk0[] S;

    static {
        tk0 tk0Var = new tk0("COROUTINE_SUSPENDED", 0);
        R = tk0Var;
        tk0[] tk0VarArr = {tk0Var, new tk0("UNDECIDED", 1), new tk0("RESUMED", 2)};
        S = tk0VarArr;
        oa6.b(tk0VarArr);
    }

    public static tk0 valueOf(String str) {
        return (tk0) Enum.valueOf(tk0.class, str);
    }

    public static tk0[] values() {
        return (tk0[]) S.clone();
    }
}
