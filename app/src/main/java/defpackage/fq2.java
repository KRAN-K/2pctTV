package defpackage;

import android.util.SparseArray;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class fq2 {
    public static final SparseArray R;
    public static final /* synthetic */ fq2[] S;

    /* JADX INFO: Fake field, exist only in values array */
    fq2 EF1;

    static {
        fq2 fq2Var = new fq2("UNKNOWN_MOBILE_SUBTYPE", 0);
        fq2 fq2Var2 = new fq2("GPRS", 1);
        fq2 fq2Var3 = new fq2("EDGE", 2);
        fq2 fq2Var4 = new fq2("UMTS", 3);
        fq2 fq2Var5 = new fq2("CDMA", 4);
        fq2 fq2Var6 = new fq2("EVDO_0", 5);
        fq2 fq2Var7 = new fq2("EVDO_A", 6);
        fq2 fq2Var8 = new fq2("RTT", 7);
        fq2 fq2Var9 = new fq2("HSDPA", 8);
        fq2 fq2Var10 = new fq2("HSUPA", 9);
        fq2 fq2Var11 = new fq2("HSPA", 10);
        fq2 fq2Var12 = new fq2("IDEN", 11);
        fq2 fq2Var13 = new fq2("EVDO_B", 12);
        fq2 fq2Var14 = new fq2("LTE", 13);
        fq2 fq2Var15 = new fq2("EHRPD", 14);
        fq2 fq2Var16 = new fq2("HSPAP", 15);
        fq2 fq2Var17 = new fq2("GSM", 16);
        fq2 fq2Var18 = new fq2("TD_SCDMA", 17);
        fq2 fq2Var19 = new fq2("IWLAN", 18);
        fq2 fq2Var20 = new fq2("LTE_CA", 19);
        S = new fq2[]{fq2Var, fq2Var2, fq2Var3, fq2Var4, fq2Var5, fq2Var6, fq2Var7, fq2Var8, fq2Var9, fq2Var10, fq2Var11, fq2Var12, fq2Var13, fq2Var14, fq2Var15, fq2Var16, fq2Var17, fq2Var18, fq2Var19, fq2Var20, new fq2("COMBINED", 20)};
        SparseArray sparseArray = new SparseArray();
        R = sparseArray;
        sparseArray.put(0, fq2Var);
        sparseArray.put(1, fq2Var2);
        sparseArray.put(2, fq2Var3);
        sparseArray.put(3, fq2Var4);
        sparseArray.put(4, fq2Var5);
        sparseArray.put(5, fq2Var6);
        sparseArray.put(6, fq2Var7);
        sparseArray.put(7, fq2Var8);
        sparseArray.put(8, fq2Var9);
        sparseArray.put(9, fq2Var10);
        sparseArray.put(10, fq2Var11);
        sparseArray.put(11, fq2Var12);
        sparseArray.put(12, fq2Var13);
        sparseArray.put(13, fq2Var14);
        sparseArray.put(14, fq2Var15);
        sparseArray.put(15, fq2Var16);
        sparseArray.put(16, fq2Var17);
        sparseArray.put(17, fq2Var18);
        sparseArray.put(18, fq2Var19);
        sparseArray.put(19, fq2Var20);
    }

    public static fq2 valueOf(String str) {
        return (fq2) Enum.valueOf(fq2.class, str);
    }

    public static fq2[] values() {
        return (fq2[]) S.clone();
    }
}
