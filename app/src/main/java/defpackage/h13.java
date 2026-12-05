package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class h13 {
    public static final h13 R;
    public static final h13 S;
    public static final h13 T;
    public static final h13 U;
    public static final h13 V;
    public static final /* synthetic */ h13[] W;

    static {
        h13 h13Var = new h13("OFF", 0);
        R = h13Var;
        h13 h13Var2 = new h13("RACING", 1);
        S = h13Var2;
        h13 h13Var3 = new h13("PLAYING", 2);
        T = h13Var3;
        h13 h13Var4 = new h13("FALLBACK", 3);
        U = h13Var4;
        h13 h13Var5 = new h13("DONE", 4);
        V = h13Var5;
        h13[] h13VarArr = {h13Var, h13Var2, h13Var3, h13Var4, h13Var5};
        W = h13VarArr;
        oa6.b(h13VarArr);
    }

    public static h13 valueOf(String str) {
        return (h13) Enum.valueOf(h13.class, str);
    }

    public static h13[] values() {
        return (h13[]) W.clone();
    }
}
