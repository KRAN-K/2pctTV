package defpackage;

import android.util.SparseArray;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class gq2 {
    public static final SparseArray R;
    public static final /* synthetic */ gq2[] S;

    /* JADX INFO: Fake field, exist only in values array */
    gq2 EF1;

    static {
        gq2 gq2Var = new gq2("MOBILE", 0);
        gq2 gq2Var2 = new gq2("WIFI", 1);
        gq2 gq2Var3 = new gq2("MOBILE_MMS", 2);
        gq2 gq2Var4 = new gq2("MOBILE_SUPL", 3);
        gq2 gq2Var5 = new gq2("MOBILE_DUN", 4);
        gq2 gq2Var6 = new gq2("MOBILE_HIPRI", 5);
        gq2 gq2Var7 = new gq2("WIMAX", 6);
        gq2 gq2Var8 = new gq2("BLUETOOTH", 7);
        gq2 gq2Var9 = new gq2("DUMMY", 8);
        gq2 gq2Var10 = new gq2("ETHERNET", 9);
        gq2 gq2Var11 = new gq2("MOBILE_FOTA", 10);
        gq2 gq2Var12 = new gq2("MOBILE_IMS", 11);
        gq2 gq2Var13 = new gq2("MOBILE_CBS", 12);
        gq2 gq2Var14 = new gq2("WIFI_P2P", 13);
        gq2 gq2Var15 = new gq2("MOBILE_IA", 14);
        gq2 gq2Var16 = new gq2("MOBILE_EMERGENCY", 15);
        gq2 gq2Var17 = new gq2("PROXY", 16);
        gq2 gq2Var18 = new gq2("VPN", 17);
        gq2 gq2Var19 = new gq2("NONE", 18);
        S = new gq2[]{gq2Var, gq2Var2, gq2Var3, gq2Var4, gq2Var5, gq2Var6, gq2Var7, gq2Var8, gq2Var9, gq2Var10, gq2Var11, gq2Var12, gq2Var13, gq2Var14, gq2Var15, gq2Var16, gq2Var17, gq2Var18, gq2Var19};
        SparseArray sparseArray = new SparseArray();
        R = sparseArray;
        sparseArray.put(0, gq2Var);
        sparseArray.put(1, gq2Var2);
        sparseArray.put(2, gq2Var3);
        sparseArray.put(3, gq2Var4);
        sparseArray.put(4, gq2Var5);
        sparseArray.put(5, gq2Var6);
        sparseArray.put(6, gq2Var7);
        sparseArray.put(7, gq2Var8);
        sparseArray.put(8, gq2Var9);
        sparseArray.put(9, gq2Var10);
        sparseArray.put(10, gq2Var11);
        sparseArray.put(11, gq2Var12);
        sparseArray.put(12, gq2Var13);
        sparseArray.put(13, gq2Var14);
        sparseArray.put(14, gq2Var15);
        sparseArray.put(15, gq2Var16);
        sparseArray.put(16, gq2Var17);
        sparseArray.put(17, gq2Var18);
        sparseArray.put(-1, gq2Var19);
    }

    public static gq2 valueOf(String str) {
        return (gq2) Enum.valueOf(gq2.class, str);
    }

    public static gq2[] values() {
        return (gq2[]) S.clone();
    }
}
