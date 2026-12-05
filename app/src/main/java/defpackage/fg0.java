package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class fg0 {
    public static final fg0 R;
    public static final fg0 S;
    public static final fg0 T;
    public static final /* synthetic */ fg0[] U;

    static {
        fg0 fg0Var = new fg0("ALWAYS_OVERRIDE", 0);
        R = fg0Var;
        fg0 fg0Var2 = new fg0("HIGH_PRIORITY_REQUIRED", 1);
        fg0 fg0Var3 = new fg0("REQUIRED", 2);
        S = fg0Var3;
        fg0 fg0Var4 = new fg0("OPTIONAL", 3);
        T = fg0Var4;
        U = new fg0[]{fg0Var, fg0Var2, fg0Var3, fg0Var4};
    }

    public static fg0 valueOf(String str) {
        return (fg0) Enum.valueOf(fg0.class, str);
    }

    public static fg0[] values() {
        return (fg0[]) U.clone();
    }
}
