package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class zv4 {
    public static final zv4 R;
    public static final zv4 S;
    public static final zv4 T;
    public static final zv4 U;
    public static final zv4 V;
    public static final zv4 W;
    public static final /* synthetic */ zv4[] X;

    static {
        zv4 zv4Var = new zv4("IMAGE_CAPTURE", 0);
        R = zv4Var;
        zv4 zv4Var2 = new zv4("PREVIEW", 1);
        S = zv4Var2;
        zv4 zv4Var3 = new zv4("IMAGE_ANALYSIS", 2);
        T = zv4Var3;
        zv4 zv4Var4 = new zv4("VIDEO_CAPTURE", 3);
        U = zv4Var4;
        zv4 zv4Var5 = new zv4("STREAM_SHARING", 4);
        V = zv4Var5;
        zv4 zv4Var6 = new zv4("METERING_REPEATING", 5);
        W = zv4Var6;
        X = new zv4[]{zv4Var, zv4Var2, zv4Var3, zv4Var4, zv4Var5, zv4Var6};
    }

    public static zv4 valueOf(String str) {
        return (zv4) Enum.valueOf(zv4.class, str);
    }

    public static zv4[] values() {
        return (zv4[]) X.clone();
    }
}
