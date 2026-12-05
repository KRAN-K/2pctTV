package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class kp3 {
    public static final kp3 R;
    public static final kp3 S;
    public static final kp3 T;
    public static final /* synthetic */ kp3[] U;

    static {
        kp3 kp3Var = new kp3("NETWORK_UNMETERED", 0);
        R = kp3Var;
        kp3 kp3Var2 = new kp3("DEVICE_IDLE", 1);
        S = kp3Var2;
        kp3 kp3Var3 = new kp3("DEVICE_CHARGING", 2);
        T = kp3Var3;
        U = new kp3[]{kp3Var, kp3Var2, kp3Var3};
    }

    public static kp3 valueOf(String str) {
        return (kp3) Enum.valueOf(kp3.class, str);
    }

    public static kp3[] values() {
        return (kp3[]) U.clone();
    }
}
