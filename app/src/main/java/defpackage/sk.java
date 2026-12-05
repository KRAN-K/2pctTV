package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class sk implements at2 {
    public static final sk a = new sk();
    public static final j91 b = j91.c("networkType");
    public static final j91 c = j91.c("mobileSubtype");

    @Override // defpackage.g31
    public final void encode(Object obj, Object obj2) {
        bt2 bt2Var = (bt2) obj2;
        fm fmVar = (fm) ((hq2) obj);
        bt2Var.add(b, fmVar.a);
        bt2Var.add(c, fmVar.b);
    }
}
