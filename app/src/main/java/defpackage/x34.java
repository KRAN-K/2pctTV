package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public abstract class x34 {
    public static final mi3 a = new mi3("(\\d{1,2}):(\\d{2}):(\\d{2})([.,])(\\d{2,3})");
    public static final mi3 b = new mi3("(\\d{1,2}:\\d{2}:\\d{2}[.,]\\d{2,3})\\s*-->\\s*(\\d{1,2}:\\d{2}:\\d{2}[.,]\\d{2,3})");

    public static long a(String str) {
        xv1.f(str, "t");
        b92 b92VarB = a.b(str);
        if (b92VarB == null) {
            return 0L;
        }
        long j = Long.parseLong((String) ((z82) b92VarB.a()).get(1));
        long j2 = Long.parseLong((String) ((z82) b92VarB.a()).get(2));
        long j3 = Long.parseLong((String) ((z82) b92VarB.a()).get(3));
        String str2 = (String) ((z82) b92VarB.a()).get(5);
        return (((j2 * ((long) 60)) + (j * ((long) 3600)) + j3) * ((long) 1000)) + (str2.length() == 2 ? Long.parseLong(str2) * ((long) 10) : Long.parseLong(str2));
    }

    public static String b(String str, double d, long j) {
        xv1.f(str, "text");
        if (d == 1.0d && j == 0) {
            return str;
        }
        return a.f(str, new w34(d, j));
    }
}
