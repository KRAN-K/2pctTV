package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class h94 {
    public final g91[] a;
    public final boolean b;
    public final int c;

    public h94(g91[] g91VarArr, boolean z, int i) {
        this.a = g91VarArr;
        boolean z2 = false;
        if (g91VarArr != null && z) {
            z2 = true;
        }
        this.b = z2;
        this.c = i;
    }

    public static cv a() {
        cv cvVar = new cv();
        cvVar.c = true;
        cvVar.b = 0;
        return cvVar;
    }
}
