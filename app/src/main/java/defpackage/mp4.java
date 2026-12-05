package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class mp4 {
    public static final mp4 R;
    public static final mp4 S;
    public static final /* synthetic */ mp4[] T;

    static {
        mp4 mp4Var = new mp4("NOT_MINE", 0);
        R = mp4Var;
        mp4 mp4Var2 = new mp4("HANDLED", 1);
        S = mp4Var2;
        mp4[] mp4VarArr = {mp4Var, mp4Var2};
        T = mp4VarArr;
        oa6.b(mp4VarArr);
    }

    public static mp4 valueOf(String str) {
        return (mp4) Enum.valueOf(mp4.class, str);
    }

    public static mp4[] values() {
        return (mp4[]) T.clone();
    }
}
