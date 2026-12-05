package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class g02 {
    public static final /* synthetic */ g02[] R;

    /* JADX INFO: Fake field, exist only in values array */
    g02 EF5;

    static {
        g02[] g02VarArr = {new g02("PUBLIC", 0), new g02("PROTECTED", 1), new g02("INTERNAL", 2), new g02("PRIVATE", 3)};
        R = g02VarArr;
        oa6.b(g02VarArr);
    }

    public static g02 valueOf(String str) {
        return (g02) Enum.valueOf(g02.class, str);
    }

    public static g02[] values() {
        return (g02[]) R.clone();
    }
}
