package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ad3 {
    public static final ad3 R;
    public static final /* synthetic */ ad3[] S;

    static {
        ad3 ad3Var = new ad3("DEFAULT", 0);
        R = ad3Var;
        S = new ad3[]{ad3Var, new ad3("SIGNED", 1), new ad3("FIXED", 2)};
    }

    public static ad3 valueOf(String str) {
        return (ad3) Enum.valueOf(ad3.class, str);
    }

    public static ad3[] values() {
        return (ad3[]) S.clone();
    }
}
