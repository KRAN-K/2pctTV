package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class q22 {
    private static final /* synthetic */ h41 $ENTRIES;
    private static final /* synthetic */ q22[] $VALUES;
    public static final o22 Companion;
    public static final q22 ON_ANY;
    public static final q22 ON_CREATE;
    public static final q22 ON_DESTROY;
    public static final q22 ON_PAUSE;
    public static final q22 ON_RESUME;
    public static final q22 ON_START;
    public static final q22 ON_STOP;

    static {
        q22 q22Var = new q22("ON_CREATE", 0);
        ON_CREATE = q22Var;
        q22 q22Var2 = new q22("ON_START", 1);
        ON_START = q22Var2;
        q22 q22Var3 = new q22("ON_RESUME", 2);
        ON_RESUME = q22Var3;
        q22 q22Var4 = new q22("ON_PAUSE", 3);
        ON_PAUSE = q22Var4;
        q22 q22Var5 = new q22("ON_STOP", 4);
        ON_STOP = q22Var5;
        q22 q22Var6 = new q22("ON_DESTROY", 5);
        ON_DESTROY = q22Var6;
        q22 q22Var7 = new q22("ON_ANY", 6);
        ON_ANY = q22Var7;
        q22[] q22VarArr = {q22Var, q22Var2, q22Var3, q22Var4, q22Var5, q22Var6, q22Var7};
        $VALUES = q22VarArr;
        $ENTRIES = oa6.b(q22VarArr);
        Companion = new o22();
    }

    public static q22 valueOf(String str) {
        return (q22) Enum.valueOf(q22.class, str);
    }

    public static q22[] values() {
        return (q22[]) $VALUES.clone();
    }

    public final r22 a() {
        switch (p22.a[ordinal()]) {
            case 1:
            case 2:
                return r22.T;
            case 3:
            case 4:
                return r22.U;
            case 5:
                return r22.V;
            case 6:
                return r22.R;
            case 7:
                throw new IllegalArgumentException(this + " has no target state");
            default:
                throw new ke0();
        }
    }
}
