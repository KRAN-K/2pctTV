package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class e22 {
    public static final /* synthetic */ e22[] R;

    /* JADX INFO: Fake field, exist only in values array */
    e22 EF5;

    static {
        e22[] e22VarArr = {new e22("SYNCHRONIZED", 0), new e22("PUBLICATION", 1), new e22("NONE", 2)};
        R = e22VarArr;
        oa6.b(e22VarArr);
    }

    public static e22 valueOf(String str) {
        return (e22) Enum.valueOf(e22.class, str);
    }

    public static e22[] values() {
        return (e22[]) R.clone();
    }
}
