package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class hm3 {
    public static final hm3 R;
    public static final hm3 S;
    public static final hm3 T;
    public static final hm3 U;
    public static final hm3 V;
    public static final hm3 W;
    public static final /* synthetic */ hm3[] X;

    /* JADX INFO: Fake field, exist only in values array */
    hm3 EF0;

    static {
        hm3 hm3Var = new hm3("OTHER", 0);
        hm3 hm3Var2 = new hm3("ORIENTATION", 1);
        hm3 hm3Var3 = new hm3("BYTE_SEGMENTS", 2);
        R = hm3Var3;
        hm3 hm3Var4 = new hm3("ERROR_CORRECTION_LEVEL", 3);
        S = hm3Var4;
        hm3 hm3Var5 = new hm3("ERRORS_CORRECTED", 4);
        T = hm3Var5;
        hm3 hm3Var6 = new hm3("ERASURES_CORRECTED", 5);
        hm3 hm3Var7 = new hm3("ISSUE_NUMBER", 6);
        hm3 hm3Var8 = new hm3("SUGGESTED_PRICE", 7);
        hm3 hm3Var9 = new hm3("POSSIBLE_COUNTRY", 8);
        hm3 hm3Var10 = new hm3("UPC_EAN_EXTENSION", 9);
        hm3 hm3Var11 = new hm3("PDF417_EXTRA_METADATA", 10);
        hm3 hm3Var12 = new hm3("STRUCTURED_APPEND_SEQUENCE", 11);
        U = hm3Var12;
        hm3 hm3Var13 = new hm3("STRUCTURED_APPEND_PARITY", 12);
        V = hm3Var13;
        hm3 hm3Var14 = new hm3("SYMBOLOGY_IDENTIFIER", 13);
        W = hm3Var14;
        X = new hm3[]{hm3Var, hm3Var2, hm3Var3, hm3Var4, hm3Var5, hm3Var6, hm3Var7, hm3Var8, hm3Var9, hm3Var10, hm3Var11, hm3Var12, hm3Var13, hm3Var14};
    }

    public static hm3 valueOf(String str) {
        return (hm3) Enum.valueOf(hm3.class, str);
    }

    public static hm3[] values() {
        return (hm3[]) X.clone();
    }
}
