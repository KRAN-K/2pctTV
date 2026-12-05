package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class wg3 {
    public static final wg3 R;
    public static final /* synthetic */ wg3[] S;

    static {
        wg3 wg3Var = new wg3("ALLOW", 0);
        R = wg3Var;
        S = new wg3[]{wg3Var, new wg3("PREVENT_WHEN_EMPTY", 1), new wg3("PREVENT", 2)};
    }

    public static wg3 valueOf(String str) {
        return (wg3) Enum.valueOf(wg3.class, str);
    }

    public static wg3[] values() {
        return (wg3[]) S.clone();
    }
}
