package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class vn0 {
    public static final vn0 R;
    public static final vn0 S;
    public static final vn0 T;
    public static final vn0 U;
    public static final vn0 V;
    public static final /* synthetic */ vn0[] W;

    /* JADX INFO: Fake field, exist only in values array */
    vn0 EF0;

    static {
        vn0 vn0Var = new vn0("OTHER", 0);
        vn0 vn0Var2 = new vn0("PURE_BARCODE", 1);
        R = vn0Var2;
        vn0 vn0Var3 = new vn0("POSSIBLE_FORMATS", 2);
        S = vn0Var3;
        vn0 vn0Var4 = new vn0("TRY_HARDER", 3);
        T = vn0Var4;
        vn0 vn0Var5 = new vn0("CHARACTER_SET", 4);
        U = vn0Var5;
        vn0 vn0Var6 = new vn0("ALLOWED_LENGTHS", 5);
        vn0 vn0Var7 = new vn0("ASSUME_CODE_39_CHECK_DIGIT", 6);
        vn0 vn0Var8 = new vn0("ASSUME_GS1", 7);
        vn0 vn0Var9 = new vn0("RETURN_CODABAR_START_END", 8);
        vn0 vn0Var10 = new vn0("NEED_RESULT_POINT_CALLBACK", 9);
        V = vn0Var10;
        W = new vn0[]{vn0Var, vn0Var2, vn0Var3, vn0Var4, vn0Var5, vn0Var6, vn0Var7, vn0Var8, vn0Var9, vn0Var10, new vn0("ALLOWED_EAN_EXTENSIONS", 10), new vn0("ALSO_INVERTED", 11)};
    }

    public static vn0 valueOf(String str) {
        return (vn0) Enum.valueOf(vn0.class, str);
    }

    public static vn0[] values() {
        return (vn0[]) W.clone();
    }
}
