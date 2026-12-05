package defpackage;

import java.nio.charset.Charset;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public abstract class u80 {
    public static final Charset a;
    public static final Charset b;
    public static final Charset c;
    public static final Charset d;
    public static final Charset e;
    public static volatile Charset f;
    public static volatile Charset g;

    static {
        Charset charsetForName = Charset.forName("UTF-8");
        xv1.e(charsetForName, "forName(...)");
        a = charsetForName;
        xv1.e(Charset.forName("UTF-16"), "forName(...)");
        Charset charsetForName2 = Charset.forName("UTF-16BE");
        xv1.e(charsetForName2, "forName(...)");
        b = charsetForName2;
        Charset charsetForName3 = Charset.forName("UTF-16LE");
        xv1.e(charsetForName3, "forName(...)");
        c = charsetForName3;
        Charset charsetForName4 = Charset.forName("US-ASCII");
        xv1.e(charsetForName4, "forName(...)");
        d = charsetForName4;
        Charset charsetForName5 = Charset.forName("ISO-8859-1");
        xv1.e(charsetForName5, "forName(...)");
        e = charsetForName5;
    }
}
