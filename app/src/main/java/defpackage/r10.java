package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class r10 {
    public static final r10 R;
    public static final r10 S;
    public static final r10 T;
    public static final r10 U;
    public static final r10 V;
    public static final /* synthetic */ r10[] W;

    static {
        r10 r10Var = new r10("UNKNOWN", 0);
        R = r10Var;
        r10 r10Var2 = new r10("INACTIVE", 1);
        S = r10Var2;
        r10 r10Var3 = new r10("METERING", 2);
        T = r10Var3;
        r10 r10Var4 = new r10("CONVERGED", 3);
        U = r10Var4;
        r10 r10Var5 = new r10("LOCKED", 4);
        V = r10Var5;
        W = new r10[]{r10Var, r10Var2, r10Var3, r10Var4, r10Var5};
    }

    public static r10 valueOf(String str) {
        return (r10) Enum.valueOf(r10.class, str);
    }

    public static r10[] values() {
        return (r10[]) W.clone();
    }
}
