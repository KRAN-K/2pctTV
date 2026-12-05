package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class o71 {
    public final aj4 a;
    public final int[] b;

    public o71(int i, aj4 aj4Var, int[] iArr) {
        if (iArr.length == 0) {
            qi5.e("ETSDefinition", "Empty tracks are not allowed", new IllegalArgumentException());
        }
        this.a = aj4Var;
        this.b = iArr;
    }
}
