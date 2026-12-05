package defpackage;

import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class d16 {
    public static final byte[][] a = {new byte[]{0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, new byte[]{1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, new byte[]{-32, -21, 122, 124, 59, 65, -72, -82, 22, 86, -29, -6, -15, -97, -60, 106, -38, 9, -115, -21, -100, 50, -79, -3, -122, 98, 5, 22, 95, 73, -72, 0}, new byte[]{95, -100, -107, -68, -93, 80, -116, 36, -79, -48, -79, 85, -100, -125, -17, 91, 4, 68, 92, -60, 88, 28, -114, -122, -40, 34, 78, -35, -48, -97, 17, 87}, new byte[]{-20, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 127}, new byte[]{-19, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 127}, new byte[]{-18, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 127}};

    public static final bg3 a(kw3 kw3Var) {
        xv1.f(kw3Var, "<this>");
        return new bg3(kw3Var);
    }

    public static final cg3 b(rx3 rx3Var) {
        xv1.f(rx3Var, "<this>");
        return new cg3(rx3Var);
    }

    public static final boolean c(AssertionError assertionError) {
        Logger logger = wt2.a;
        if (assertionError.getCause() != null) {
            String message = assertionError.getMessage();
            if (message != null ? c24.w(message, "getsockname failed", false) : false) {
                return true;
            }
        }
        return false;
    }

    public static final mh d(Socket socket) throws IOException {
        Logger logger = wt2.a;
        kx3 kx3Var = new kx3(socket);
        OutputStream outputStream = socket.getOutputStream();
        xv1.e(outputStream, "getOutputStream(...)");
        return new mh(kx3Var, new mh(outputStream, kx3Var, 1), 0);
    }

    public static final nh e(Socket socket) throws IOException {
        Logger logger = wt2.a;
        kx3 kx3Var = new kx3(socket);
        InputStream inputStream = socket.getInputStream();
        xv1.e(inputStream, "getInputStream(...)");
        return new nh(kx3Var, new nh(inputStream, kx3Var, 1), 0);
    }

    public static kk6 f(na5 na5Var) {
        boolean z;
        try {
            try {
                na5Var.k();
                try {
                    return (kk6) ma5.a.b(na5Var);
                } catch (EOFException e) {
                    e = e;
                    z = false;
                    if (z) {
                        return pk6.R;
                    }
                    throw new lk6(e);
                }
            } catch (EOFException e2) {
                e = e2;
                z = true;
            }
        } catch (pa5 e3) {
            throw new lk6(e3);
        } catch (IOException e4) {
            throw new lk6(e4);
        } catch (NumberFormatException e5) {
            throw new lk6(e5);
        }
    }

    public static void g(long[] jArr, long[] jArr2, int i) {
        int i2 = -i;
        for (int i3 = 0; i3 < 10; i3++) {
            int i4 = (int) jArr[i3];
            int i5 = (((int) jArr2[i3]) ^ i4) & i2;
            jArr[i3] = i4 ^ i5;
            jArr2[i3] = ((int) jArr2[i3]) ^ i5;
        }
    }
}
