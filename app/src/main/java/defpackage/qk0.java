package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class qk0 {
    public static final qk0 R;
    public static final qk0 S;
    public static final qk0 T;
    public static final qk0 U;
    public static final qk0 V;
    public static final /* synthetic */ qk0[] W;

    static {
        qk0 qk0Var = new qk0("CPU_ACQUIRED", 0);
        R = qk0Var;
        qk0 qk0Var2 = new qk0("BLOCKING", 1);
        S = qk0Var2;
        qk0 qk0Var3 = new qk0("PARKING", 2);
        T = qk0Var3;
        qk0 qk0Var4 = new qk0("DORMANT", 3);
        U = qk0Var4;
        qk0 qk0Var5 = new qk0("TERMINATED", 4);
        V = qk0Var5;
        qk0[] qk0VarArr = {qk0Var, qk0Var2, qk0Var3, qk0Var4, qk0Var5};
        W = qk0VarArr;
        oa6.b(qk0VarArr);
    }

    public static qk0 valueOf(String str) {
        return (qk0) Enum.valueOf(qk0.class, str);
    }

    public static qk0[] values() {
        return (qk0[]) W.clone();
    }
}
