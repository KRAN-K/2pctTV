package defpackage;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class rb5 {
    public static final Charset a;
    public static final byte[] b;

    static {
        Charset.forName("US-ASCII");
        a = Charset.forName("UTF-8");
        Charset.forName("ISO-8859-1");
        byte[] bArr = new byte[0];
        b = bArr;
        ByteBuffer.wrap(bArr);
        int i = 0 + 0;
        try {
            if (i < 0) {
                throw tb5.d();
            }
            if (i > Integer.MAX_VALUE) {
                throw tb5.e();
            }
        } catch (tb5 e) {
            throw new IllegalArgumentException(e);
        }
    }

    public static int a(long j) {
        return (int) (j ^ (j >>> 32));
    }

    public static hb5 b(Object obj, Object obj2) {
        hb5 hb5Var = (hb5) ((qa5) obj);
        gb5 gb5Var = (gb5) hb5Var.l(5);
        gb5Var.b(hb5Var);
        qa5 qa5Var = (qa5) obj2;
        if (!gb5Var.R.getClass().isInstance(qa5Var)) {
            throw new IllegalArgumentException("mergeFrom(MessageLite) can only merge messages of the same type.");
        }
        gb5Var.b((hb5) qa5Var);
        return gb5Var.g();
    }
}
