package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class e64 {
    public static final e64 R;
    public static final e64 S;
    public static final /* synthetic */ e64[] T;

    static {
        e64 e64Var = new e64("SYNCED", 0);
        R = e64Var;
        e64 e64Var2 = new e64("NOT_SYNCED", 1);
        S = e64Var2;
        e64[] e64VarArr = {e64Var, e64Var2};
        T = e64VarArr;
        oa6.b(e64VarArr);
    }

    public static e64 valueOf(String str) {
        return (e64) Enum.valueOf(e64.class, str);
    }

    public static e64[] values() {
        return (e64[]) T.clone();
    }
}
