package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class vk0 {
    public static final vk0 R;
    public static final vk0 S;
    public static final vk0 T;
    public static final /* synthetic */ vk0[] U;

    static {
        vk0 vk0Var = new vk0("DEFAULT", 0);
        R = vk0Var;
        vk0 vk0Var2 = new vk0("LAZY", 1);
        S = vk0Var2;
        vk0 vk0Var3 = new vk0("ATOMIC", 2);
        T = vk0Var3;
        vk0[] vk0VarArr = {vk0Var, vk0Var2, vk0Var3, new vk0("UNDISPATCHED", 3)};
        U = vk0VarArr;
        oa6.b(vk0VarArr);
    }

    public static vk0 valueOf(String str) {
        return (vk0) Enum.valueOf(vk0.class, str);
    }

    public static vk0[] values() {
        return (vk0[]) U.clone();
    }
}
