package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class i13 {
    public static final i13 R;
    public static final i13 S;
    public static final i13 T;
    public static final /* synthetic */ i13[] U;

    static {
        i13 i13Var = new i13("NONE", 0);
        R = i13Var;
        i13 i13Var2 = new i13("BRIGHTNESS", 1);
        S = i13Var2;
        i13 i13Var3 = new i13("VOLUME", 2);
        T = i13Var3;
        i13[] i13VarArr = {i13Var, i13Var2, i13Var3, new i13("SEEK", 3)};
        U = i13VarArr;
        oa6.b(i13VarArr);
    }

    public static i13 valueOf(String str) {
        return (i13) Enum.valueOf(i13.class, str);
    }

    public static i13[] values() {
        return (i13[]) U.clone();
    }
}
