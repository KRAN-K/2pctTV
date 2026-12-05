package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class rk implements at2 {
    public static final rk a = new rk();
    public static final j91 b = j91.c("requestTimeMs");
    public static final j91 c = j91.c("requestUptimeMs");
    public static final j91 d = j91.c("clientInfo");
    public static final j91 e = j91.c("logSource");
    public static final j91 f = j91.c("logSourceName");
    public static final j91 g = j91.c("logEvent");
    public static final j91 h = j91.c("qosTier");

    @Override // defpackage.g31
    public final void encode(Object obj, Object obj2) {
        bt2 bt2Var = (bt2) obj2;
        dm dmVar = (dm) ((v62) obj);
        bt2Var.add(b, dmVar.a);
        bt2Var.add(c, dmVar.b);
        bt2Var.add(d, dmVar.c);
        bt2Var.add(e, dmVar.d);
        bt2Var.add(f, dmVar.e);
        bt2Var.add(g, dmVar.f);
        bt2Var.add(h, le3.R);
    }
}
