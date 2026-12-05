package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class ja1 {
    public static final ja1 R;
    public static final /* synthetic */ ja1[] S;

    /* JADX INFO: Fake field, exist only in values array */
    ja1 EF0;

    static {
        ja1 ja1Var = new ja1("TOP_DOWN", 0);
        ja1 ja1Var2 = new ja1("BOTTOM_UP", 1);
        R = ja1Var2;
        ja1[] ja1VarArr = {ja1Var, ja1Var2};
        S = ja1VarArr;
        oa6.b(ja1VarArr);
    }

    public static ja1 valueOf(String str) {
        return (ja1) Enum.valueOf(ja1.class, str);
    }

    public static ja1[] values() {
        return (ja1[]) S.clone();
    }
}
