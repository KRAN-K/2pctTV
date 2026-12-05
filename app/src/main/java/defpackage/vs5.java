package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class vs5 implements at2 {
    public static final vs5 a = new vs5();
    public static final j91 b = new j91("modelType", t00.w(u95.i(qg5.class, new wf5(1))));
    public static final j91 c = new j91("isDownloaded", t00.w(u95.i(qg5.class, new wf5(2))));
    public static final j91 d = new j91("modelName", t00.w(u95.i(qg5.class, new wf5(3))));

    @Override // defpackage.g31
    public final void encode(Object obj, Object obj2) {
        q26 q26Var = (q26) obj;
        bt2 bt2Var = (bt2) obj2;
        bt2Var.add(b, q26Var.a);
        bt2Var.add(c, q26Var.b);
        bt2Var.add(d, (Object) null);
    }
}
