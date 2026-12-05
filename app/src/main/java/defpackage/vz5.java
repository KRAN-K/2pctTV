package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class vz5 implements at2 {
    public static final vz5 a = new vz5();
    public static final j91 b = new j91("appId", t00.w(u95.i(qg5.class, new wf5(1))));
    public static final j91 c = new j91("appVersion", t00.w(u95.i(qg5.class, new wf5(2))));
    public static final j91 d = new j91("firebaseProjectId", t00.w(u95.i(qg5.class, new wf5(3))));
    public static final j91 e = new j91("mlSdkVersion", t00.w(u95.i(qg5.class, new wf5(4))));
    public static final j91 f = new j91("tfliteSchemaVersion", t00.w(u95.i(qg5.class, new wf5(5))));
    public static final j91 g = new j91("gcmSenderId", t00.w(u95.i(qg5.class, new wf5(6))));
    public static final j91 h = new j91("apiKey", t00.w(u95.i(qg5.class, new wf5(7))));
    public static final j91 i = new j91("languages", t00.w(u95.i(qg5.class, new wf5(8))));
    public static final j91 j = new j91("mlSdkInstanceId", t00.w(u95.i(qg5.class, new wf5(9))));
    public static final j91 k = new j91("isClearcutClient", t00.w(u95.i(qg5.class, new wf5(10))));
    public static final j91 l = new j91("isStandaloneMlkit", t00.w(u95.i(qg5.class, new wf5(11))));
    public static final j91 m = new j91("isJsonLogging", t00.w(u95.i(qg5.class, new wf5(12))));
    public static final j91 n = new j91("buildLevel", t00.w(u95.i(qg5.class, new wf5(13))));
    public static final j91 o = new j91("optionalModuleVersion", t00.w(u95.i(qg5.class, new wf5(14))));

    @Override // defpackage.g31
    public final void encode(Object obj, Object obj2) {
        fb6 fb6Var = (fb6) obj;
        bt2 bt2Var = (bt2) obj2;
        bt2Var.add(b, fb6Var.a);
        bt2Var.add(c, fb6Var.b);
        bt2Var.add(d, (Object) null);
        bt2Var.add(e, fb6Var.c);
        bt2Var.add(f, fb6Var.d);
        bt2Var.add(g, (Object) null);
        bt2Var.add(h, (Object) null);
        bt2Var.add(i, fb6Var.e);
        bt2Var.add(j, fb6Var.f);
        bt2Var.add(k, fb6Var.g);
        bt2Var.add(l, fb6Var.h);
        bt2Var.add(m, fb6Var.i);
        bt2Var.add(n, fb6Var.j);
        bt2Var.add(o, fb6Var.k);
    }
}
