package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ga3 {
    public static final ga3 R;
    public static final ga3 S;
    public static final /* synthetic */ ga3[] T;

    static {
        ga3 ga3Var = new ga3("IDLE", 0);
        R = ga3Var;
        ga3 ga3Var2 = new ga3("STREAMING", 1);
        S = ga3Var2;
        T = new ga3[]{ga3Var, ga3Var2};
    }

    public static ga3 valueOf(String str) {
        return (ga3) Enum.valueOf(ga3.class, str);
    }

    public static ga3[] values() {
        return (ga3[]) T.clone();
    }
}
