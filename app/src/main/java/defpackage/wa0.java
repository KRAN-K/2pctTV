package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class wa0 {
    public static final wa0 R;
    public static final /* synthetic */ wa0[] S;

    /* JADX INFO: Fake field, exist only in values array */
    wa0 EF0;

    static {
        wa0 wa0Var = new wa0("NONE", 0);
        wa0 wa0Var2 = new wa0("ALL_JSON_OBJECTS", 1);
        wa0 wa0Var3 = new wa0("POLYMORPHIC", 2);
        R = wa0Var3;
        wa0[] wa0VarArr = {wa0Var, wa0Var2, wa0Var3};
        S = wa0VarArr;
        oa6.b(wa0VarArr);
    }

    public static wa0 valueOf(String str) {
        return (wa0) Enum.valueOf(wa0.class, str);
    }

    public static wa0[] values() {
        return (wa0[]) S.clone();
    }
}
