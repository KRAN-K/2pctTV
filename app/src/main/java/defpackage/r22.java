package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class r22 {
    public static final r22 R;
    public static final r22 S;
    public static final r22 T;
    public static final r22 U;
    public static final r22 V;
    public static final /* synthetic */ r22[] W;

    static {
        r22 r22Var = new r22("DESTROYED", 0);
        R = r22Var;
        r22 r22Var2 = new r22("INITIALIZED", 1);
        S = r22Var2;
        r22 r22Var3 = new r22("CREATED", 2);
        T = r22Var3;
        r22 r22Var4 = new r22("STARTED", 3);
        U = r22Var4;
        r22 r22Var5 = new r22("RESUMED", 4);
        V = r22Var5;
        r22[] r22VarArr = {r22Var, r22Var2, r22Var3, r22Var4, r22Var5};
        W = r22VarArr;
        oa6.b(r22VarArr);
    }

    public static r22 valueOf(String str) {
        return (r22) Enum.valueOf(r22.class, str);
    }

    public static r22[] values() {
        return (r22[]) W.clone();
    }
}
