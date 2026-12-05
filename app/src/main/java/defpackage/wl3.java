package defpackage;

import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public abstract class wl3 implements Closeable {
    public vl3 R;

    public final InputStream a() {
        return n().S();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        kw4.d(n());
    }

    public final byte[] d() throws IOException {
        long jF = f();
        if (jF > 2147483647L) {
            throw new IOException(cd2.n(jF, "Cannot buffer entire body for content length: "));
        }
        rx rxVarN = n();
        try {
            byte[] bArrJ = rxVarN.j();
            rxVarN.close();
            int length = bArrJ.length;
            if (jF == -1 || jF == length) {
                return bArrJ;
            }
            throw new IOException("Content-Length (" + jF + ") and stream length (" + length + ") disagree");
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                s66.a(rxVarN, th);
                throw th2;
            }
        }
    }

    public abstract long f();

    public abstract tj2 k();

    public abstract rx n();

    public final String q() {
        Charset charsetA;
        rx rxVarN = n();
        try {
            tj2 tj2VarK = k();
            if (tj2VarK == null || (charsetA = tj2VarK.a(u80.a)) == null) {
                charsetA = u80.a;
            }
            String strA = rxVarN.A(kw4.r(rxVarN, charsetA));
            rxVarN.close();
            return strA;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                s66.a(rxVarN, th);
                throw th2;
            }
        }
    }
}
