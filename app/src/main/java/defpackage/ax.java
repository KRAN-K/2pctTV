package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class ax {
    public static final ax R;
    public static final /* synthetic */ ax[] S;

    static {
        ax axVar = new ax("POPULAR", 0);
        R = axVar;
        ax[] axVarArr = {axVar, new ax("RATING", 1), new ax("NEWEST", 2), new ax("OLDEST", 3), new ax("AZ", 4), new ax("ZA", 5)};
        S = axVarArr;
        oa6.b(axVarArr);
    }

    public static ax valueOf(String str) {
        return (ax) Enum.valueOf(ax.class, str);
    }

    public static ax[] values() {
        return (ax[]) S.clone();
    }
}
