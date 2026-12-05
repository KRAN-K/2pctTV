package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class vf {
    public static final vf R;
    public static final vf S;
    public static final vf T;
    public static final vf U;
    public static final vf V;
    public static final /* synthetic */ vf[] W;

    static {
        vf vfVar = new vf("WRONG_CERTIFICATE", 0);
        R = vfVar;
        vf vfVar2 = new vf("SIGNATURE_SPOOFED", 1);
        S = vfVar2;
        vf vfVar3 = new vf("APPLICATION_REPARENTED", 2);
        T = vfVar3;
        vf vfVar4 = new vf("WRONG_PACKAGE", 3);
        U = vfVar4;
        vf vfVar5 = new vf("UNREADABLE", 4);
        V = vfVar5;
        vf[] vfVarArr = {vfVar, vfVar2, vfVar3, vfVar4, vfVar5};
        W = vfVarArr;
        oa6.b(vfVarArr);
    }

    public static vf valueOf(String str) {
        return (vf) Enum.valueOf(vf.class, str);
    }

    public static vf[] values() {
        return (vf[]) W.clone();
    }
}
