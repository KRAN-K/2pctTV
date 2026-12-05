package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class mj {
    public static final mj R;
    public static final mj S;
    public static final mj T;
    public static final /* synthetic */ mj[] U;

    static {
        mj mjVar = new mj("FULL", 0);
        R = mjVar;
        mj mjVar2 = new mj("FIRST", 1);
        S = mjVar2;
        mj mjVar3 = new mj("SECOND", 2);
        T = mjVar3;
        mj[] mjVarArr = {mjVar, mjVar2, mjVar3};
        U = mjVarArr;
        oa6.b(mjVarArr);
    }

    public static mj valueOf(String str) {
        return (mj) Enum.valueOf(mj.class, str);
    }

    public static mj[] values() {
        return (mj[]) U.clone();
    }
}
