package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class qk implements at2 {
    public static final qk a = new qk();
    public static final j91 b = j91.c("eventTimeMs");
    public static final j91 c = j91.c("eventCode");
    public static final j91 d = j91.c("eventUptimeMs");
    public static final j91 e = j91.c("sourceExtension");
    public static final j91 f = j91.c("sourceExtensionJsonProto3");
    public static final j91 g = j91.c("timezoneOffsetSeconds");
    public static final j91 h = j91.c("networkConnectionInfo");

    @Override // defpackage.g31
    public final void encode(Object obj, Object obj2) {
        bt2 bt2Var = (bt2) obj2;
        cm cmVar = (cm) ((s62) obj);
        bt2Var.add(b, cmVar.a);
        bt2Var.add(c, cmVar.b);
        bt2Var.add(d, cmVar.c);
        bt2Var.add(e, cmVar.d);
        bt2Var.add(f, cmVar.e);
        bt2Var.add(g, cmVar.f);
        bt2Var.add(h, cmVar.g);
    }
}
