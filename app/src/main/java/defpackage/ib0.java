package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ib0 {
    public static final ib0 R;
    public static final /* synthetic */ ib0[] S;

    /* JADX INFO: Fake field, exist only in values array */
    ib0 EF0;

    static {
        ib0 ib0Var = new ib0("UNKNOWN", 0);
        ib0 ib0Var2 = new ib0("ANDROID_FIREBASE", 1);
        R = ib0Var2;
        S = new ib0[]{ib0Var, ib0Var2};
    }

    public static ib0 valueOf(String str) {
        return (ib0) Enum.valueOf(ib0.class, str);
    }

    public static ib0[] values() {
        return (ib0[]) S.clone();
    }
}
