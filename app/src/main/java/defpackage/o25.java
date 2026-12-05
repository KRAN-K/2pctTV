package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class o25 {
    public static final o25 R;
    public static final o25 S;
    public static final o25 T;
    public static final o25 U;
    public static final /* synthetic */ o25[] V;

    static {
        o25 o25Var = new o25("OFF", 0);
        R = o25Var;
        o25 o25Var2 = new o25("ZOOG", 1);
        S = o25Var2;
        o25 o25Var3 = new o25("OTHER", 2);
        T = o25Var3;
        o25 o25Var4 = new o25("UNKNOWN", 3);
        U = o25Var4;
        o25[] o25VarArr = {o25Var, o25Var2, o25Var3, o25Var4};
        V = o25VarArr;
        oa6.b(o25VarArr);
    }

    public static o25 valueOf(String str) {
        return (o25) Enum.valueOf(o25.class, str);
    }

    public static o25[] values() {
        return (o25[]) V.clone();
    }
}
