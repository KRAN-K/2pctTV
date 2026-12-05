package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class it5 implements at2 {
    public static final it5 a = new it5();
    public static final j91 b = new j91("options", t00.w(u95.i(qg5.class, new wf5(1))));
    public static final j91 c = new j91("roughDownloadDurationMs", t00.w(u95.i(qg5.class, new wf5(2))));
    public static final j91 d = new j91("errorCode", t00.w(u95.i(qg5.class, new wf5(3))));
    public static final j91 e = new j91("exactDownloadDurationMs", t00.w(u95.i(qg5.class, new wf5(4))));
    public static final j91 f = new j91("downloadStatus", t00.w(u95.i(qg5.class, new wf5(5))));
    public static final j91 g = new j91("downloadFailureStatus", t00.w(u95.i(qg5.class, new wf5(6))));
    public static final j91 h = new j91("mddDownloadErrorCodes", t00.w(u95.i(qg5.class, new wf5(7))));

    @Override // defpackage.g31
    public final void encode(Object obj, Object obj2) {
        s36 s36Var = (s36) obj;
        bt2 bt2Var = (bt2) obj2;
        bt2Var.add(b, s36Var.a);
        bt2Var.add(c, s36Var.b);
        bt2Var.add(d, s36Var.c);
        bt2Var.add(e, s36Var.d);
        bt2Var.add(f, s36Var.e);
        bt2Var.add(g, s36Var.f);
        bt2Var.add(h, (Object) null);
    }
}
