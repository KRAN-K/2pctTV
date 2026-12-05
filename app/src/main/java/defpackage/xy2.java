package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public abstract class xy2 {
    public static final ha a;
    public static final gl0 b;
    public static final jv5 c;

    static {
        String property = System.getProperty("java.vm.name");
        property.getClass();
        int i = 20;
        if (property.equals("RoboVM")) {
            a = null;
            b = new gl0(25);
            c = new jv5(i);
        } else if (property.equals("Dalvik")) {
            a = new ha(0);
            b = new zh3(0);
            c = new vx(i);
        } else {
            a = null;
            b = new zh3(1);
            c = new vx(i);
        }
    }
}
