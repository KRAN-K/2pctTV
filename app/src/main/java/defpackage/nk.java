package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class nk implements at2 {
    public static final nk a = new nk();
    public static final j91 b = j91.c("sdkVersion");
    public static final j91 c = j91.c("model");
    public static final j91 d = j91.c("hardware");
    public static final j91 e = j91.c("device");
    public static final j91 f = j91.c("product");
    public static final j91 g = j91.c("osBuild");
    public static final j91 h = j91.c("manufacturer");
    public static final j91 i = j91.c("fingerprint");
    public static final j91 j = j91.c("locale");
    public static final j91 k = j91.c("country");
    public static final j91 l = j91.c("mccMnc");
    public static final j91 m = j91.c("applicationBuild");

    @Override // defpackage.g31
    public final void encode(Object obj, Object obj2) {
        bt2 bt2Var = (bt2) obj2;
        el elVar = (el) ((z9) obj);
        bt2Var.add(b, elVar.a);
        bt2Var.add(c, elVar.b);
        bt2Var.add(d, elVar.c);
        bt2Var.add(e, elVar.d);
        bt2Var.add(f, elVar.e);
        bt2Var.add(g, elVar.f);
        bt2Var.add(h, elVar.g);
        bt2Var.add(i, elVar.h);
        bt2Var.add(j, elVar.i);
        bt2Var.add(k, elVar.j);
        bt2Var.add(l, elVar.k);
        bt2Var.add(m, elVar.l);
    }
}
