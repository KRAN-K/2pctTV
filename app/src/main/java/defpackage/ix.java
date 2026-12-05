package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class ix {
    public static final ix R;
    public static final ix S;
    public static final ix T;
    public static final /* synthetic */ ix[] U;

    static {
        ix ixVar = new ix("SUSPEND", 0);
        R = ixVar;
        ix ixVar2 = new ix("DROP_OLDEST", 1);
        S = ixVar2;
        ix ixVar3 = new ix("DROP_LATEST", 2);
        T = ixVar3;
        ix[] ixVarArr = {ixVar, ixVar2, ixVar3};
        U = ixVarArr;
        oa6.b(ixVarArr);
    }

    public static ix valueOf(String str) {
        return (ix) Enum.valueOf(ix.class, str);
    }

    public static ix[] values() {
        return (ix[]) U.clone();
    }
}
