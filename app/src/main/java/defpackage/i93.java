package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class i93 {
    public static final i93 R;
    public static final i93 S;
    public static final /* synthetic */ i93[] T;

    static {
        i93 i93Var = new i93("SRGB", 0);
        R = i93Var;
        i93 i93Var2 = new i93("DISPLAY_P3", 1);
        S = i93Var2;
        T = new i93[]{i93Var, i93Var2};
    }

    public static i93 valueOf(String str) {
        return (i93) Enum.valueOf(i93.class, str);
    }

    public static i93[] values() {
        return (i93[]) T.clone();
    }
}
