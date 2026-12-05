package defpackage;

import android.util.SparseArray;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class le3 {
    public static final le3 R;
    public static final /* synthetic */ le3[] S;

    static {
        le3 le3Var = new le3("DEFAULT", 0);
        R = le3Var;
        le3 le3Var2 = new le3("UNMETERED_ONLY", 1);
        le3 le3Var3 = new le3("UNMETERED_OR_DAILY", 2);
        le3 le3Var4 = new le3("FAST_IF_RADIO_AWAKE", 3);
        le3 le3Var5 = new le3("NEVER", 4);
        le3 le3Var6 = new le3("UNRECOGNIZED", 5);
        S = new le3[]{le3Var, le3Var2, le3Var3, le3Var4, le3Var5, le3Var6};
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, le3Var);
        sparseArray.put(1, le3Var2);
        sparseArray.put(2, le3Var3);
        sparseArray.put(3, le3Var4);
        sparseArray.put(4, le3Var5);
        sparseArray.put(-1, le3Var6);
    }

    public static le3 valueOf(String str) {
        return (le3) Enum.valueOf(le3.class, str);
    }

    public static le3[] values() {
        return (le3[]) S.clone();
    }
}
