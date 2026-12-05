package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class mt5 implements at2 {
    public static final mt5 a = new mt5();
    public static final j91 b = new j91("modelInfo", t00.w(u95.i(qg5.class, new wf5(1))));
    public static final j91 c = new j91("initialDownloadConditions", t00.w(u95.i(qg5.class, new wf5(2))));
    public static final j91 d = new j91("updateDownloadConditions", t00.w(u95.i(qg5.class, new wf5(3))));
    public static final j91 e = new j91("isModelUpdateEnabled", t00.w(u95.i(qg5.class, new wf5(4))));

    @Override // defpackage.g31
    public final void encode(Object obj, Object obj2) {
        bt2 bt2Var = (bt2) obj2;
        bt2Var.add(b, ((i46) obj).a);
        bt2Var.add(c, (Object) null);
        bt2Var.add(d, (Object) null);
        bt2Var.add(e, (Object) null);
    }
}
