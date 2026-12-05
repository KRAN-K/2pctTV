package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class yg5 {
    public final Object a;
    public final Object b;
    public final Object c;

    public yg5(Object obj, Object obj2, Object obj3) {
        this.a = obj;
        this.b = obj2;
        this.c = obj3;
    }

    public final IllegalArgumentException a() {
        Object obj = this.a;
        String strValueOf = String.valueOf(obj);
        String strValueOf2 = String.valueOf(this.b);
        String strValueOf3 = String.valueOf(obj);
        String strValueOf4 = String.valueOf(this.c);
        StringBuilder sbT = t00.t("Multiple entries with same key: ", strValueOf, "=", strValueOf2, " and ");
        sbT.append(strValueOf3);
        sbT.append("=");
        sbT.append(strValueOf4);
        return new IllegalArgumentException(sbT.toString());
    }
}
