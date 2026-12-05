package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class d31 {
    public static final d31 R;
    public static final d31 S;
    public static final d31 T;
    public static final d31 U;
    public static final d31 V;
    public static final d31 W;
    public static final d31 X;
    public static final /* synthetic */ d31[] Y;

    static {
        d31 d31Var = new d31("ERROR_CORRECTION", 0);
        R = d31Var;
        d31 d31Var2 = new d31("CHARACTER_SET", 1);
        S = d31Var2;
        d31 d31Var3 = new d31("DATA_MATRIX_SHAPE", 2);
        d31 d31Var4 = new d31("DATA_MATRIX_COMPACT", 3);
        d31 d31Var5 = new d31("MIN_SIZE", 4);
        d31 d31Var6 = new d31("MAX_SIZE", 5);
        d31 d31Var7 = new d31("MARGIN", 6);
        T = d31Var7;
        d31 d31Var8 = new d31("PDF417_COMPACT", 7);
        d31 d31Var9 = new d31("PDF417_COMPACTION", 8);
        d31 d31Var10 = new d31("PDF417_DIMENSIONS", 9);
        d31 d31Var11 = new d31("PDF417_AUTO_ECI", 10);
        d31 d31Var12 = new d31("AZTEC_LAYERS", 11);
        d31 d31Var13 = new d31("QR_VERSION", 12);
        U = d31Var13;
        d31 d31Var14 = new d31("QR_MASK_PATTERN", 13);
        V = d31Var14;
        d31 d31Var15 = new d31("QR_COMPACT", 14);
        W = d31Var15;
        d31 d31Var16 = new d31("GS1_FORMAT", 15);
        X = d31Var16;
        Y = new d31[]{d31Var, d31Var2, d31Var3, d31Var4, d31Var5, d31Var6, d31Var7, d31Var8, d31Var9, d31Var10, d31Var11, d31Var12, d31Var13, d31Var14, d31Var15, d31Var16, new d31("FORCE_CODE_SET", 16), new d31("FORCE_C40", 17), new d31("CODE128_COMPACT", 18)};
    }

    public static d31 valueOf(String str) {
        return (d31) Enum.valueOf(d31.class, str);
    }

    public static d31[] values() {
        return (d31[]) Y.clone();
    }
}
