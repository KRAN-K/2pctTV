package defpackage;

import android.graphics.Bitmap;
import android.media.CamcorderProfile;
import android.util.Log;
import androidx.media3.ui.DefaultTimeBar;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.TreeMap;
import java.util.TreeSet;
import javax.net.ssl.SSLSocket;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public class rv5 implements aq5, ct0, fx3, ju, im2, j31, b00, zs2, zj0 {
    public static final rv5 S = new rv5(0);
    public static final rv5 T = new rv5(1);
    public static final rv5 U = new rv5(2);
    public static final rv5 V = new rv5(3);
    public static final rv5 W = new rv5(4);
    public static final rv5 X = new rv5(5);
    public static final rv5 Y = new rv5(6);
    public static final rv5 Z = new rv5(7);
    public static final rv5 a0 = new rv5(8);
    public static final rv5 b0 = new rv5(9);
    public static final rv5 c0 = new rv5(10);
    public static final rv5 d0 = new rv5(11);
    public static final rv5 e0 = new rv5(12);
    public static final rv5 f0 = new rv5(13);
    public static final rv5 g0 = new rv5(14);
    public static final /* synthetic */ rv5 h0 = new rv5(15);
    public final /* synthetic */ int R;

    public /* synthetic */ rv5(int i) {
        this.R = i;
    }

    public static final ia0 k(rv5 rv5Var, String str) {
        ia0 ia0Var = new ia0(str);
        ia0.d.put(str, ia0Var);
        return ia0Var;
    }

    /* JADX WARN: Code duplicated, block: B:66:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:68:0x00dd A[RETURN] */
    public static uy m(String str) {
        int i;
        char cCharAt;
        xv1.f(str, "<this>");
        byte[] bArr = d.a;
        int length = str.length();
        while (length > 0 && ((cCharAt = str.charAt(length - 1)) == '=' || cCharAt == '\n' || cCharAt == '\r' || cCharAt == ' ' || cCharAt == '\t')) {
            length--;
        }
        int i2 = (int) ((((long) length) * 6) / 8);
        byte[] bArrCopyOf = new byte[i2];
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        while (true) {
            if (i3 >= length) {
                int i7 = i4 % 4;
                if (i7 != 1) {
                    if (i7 == 2) {
                        bArrCopyOf[i6] = (byte) ((i5 << 12) >> 16);
                        i6++;
                    } else if (i7 == 3) {
                        int i8 = i5 << 6;
                        int i9 = i6 + 1;
                        bArrCopyOf[i6] = (byte) (i8 >> 16);
                        i6 += 2;
                        bArrCopyOf[i9] = (byte) (i8 >> 8);
                    }
                    if (i6 != i2) {
                        bArrCopyOf = Arrays.copyOf(bArrCopyOf, i6);
                        xv1.e(bArrCopyOf, "copyOf(this, newSize)");
                    }
                }
                if (bArrCopyOf != null) {
                    return new uy(bArrCopyOf);
                }
                return null;
            }
            char cCharAt2 = str.charAt(i3);
            if ('A' <= cCharAt2 && cCharAt2 < '[') {
                i = cCharAt2 - 'A';
            } else if ('a' <= cCharAt2 && cCharAt2 < '{') {
                i = cCharAt2 - 'G';
            } else if ('0' <= cCharAt2 && cCharAt2 < ':') {
                i = cCharAt2 + 4;
            } else if (cCharAt2 == '+' || cCharAt2 == '-') {
                i = 62;
            } else {
                if (cCharAt2 != '/' && cCharAt2 != '_') {
                    if (cCharAt2 != '\n' && cCharAt2 != '\r' && cCharAt2 != ' ' && cCharAt2 != '\t') {
                        break;
                    }
                } else {
                    i = 63;
                }
                i3++;
            }
            i5 = (i5 << 6) | i;
            i4++;
            if (i4 % 4 == 0) {
                bArrCopyOf[i6] = (byte) (i5 >> 16);
                int i10 = i6 + 2;
                bArrCopyOf[i6 + 1] = (byte) (i5 >> 8);
                i6 += 3;
                bArrCopyOf[i10] = (byte) i5;
            }
            i3++;
        }
        bArrCopyOf = null;
        if (bArrCopyOf != null) {
            return new uy(bArrCopyOf);
        }
        return null;
    }

    public static uy o(String str) {
        if (str.length() % 2 != 0) {
            throw new IllegalArgumentException("Unexpected hex string: ".concat(str).toString());
        }
        int length = str.length() / 2;
        byte[] bArr = new byte[length];
        for (int i = 0; i < length; i++) {
            int i2 = i * 2;
            bArr[i] = (byte) (ah.a(str.charAt(i2 + 1)) + (ah.a(str.charAt(i2)) << 4));
        }
        return new uy(bArr);
    }

    public static uy p(String str) {
        xv1.f(str, "<this>");
        byte[] bytes = str.getBytes(u80.a);
        xv1.e(bytes, "this as java.lang.String).getBytes(charset)");
        uy uyVar = new uy(bytes);
        uyVar.T = str;
        return uyVar;
    }

    public static uy r(byte[] bArr) {
        uy uyVar = uy.U;
        int length = bArr.length;
        k16.b(bArr.length, 0, length);
        return new uy(yg.s(0, bArr, length));
    }

    @Override // defpackage.im2
    public hm2 S(r74 r74Var) {
        return new iy(new mv5(20), 0);
    }

    @Override // defpackage.ct0
    public boolean a(SSLSocket sSLSocket) {
        return k24.u(sSLSocket.getClass().getName(), "com.google.android.gms.org.conscrypt.", false);
    }

    @Override // defpackage.b00
    public CamcorderProfile b(int i, int i2) {
        return CamcorderProfile.get(i, i2);
    }

    @Override // defpackage.ju
    public Bitmap c(int i, int i2, Bitmap.Config config) {
        return Bitmap.createBitmap(i, i2, config);
    }

    public void d(Bitmap bitmap) {
        bitmap.recycle();
    }

    @Override // defpackage.ct0
    public jx3 e(SSLSocket sSLSocket) {
        Class<?> cls = sSLSocket.getClass();
        Class<?> superclass = cls;
        while (!superclass.getSimpleName().equals("OpenSSLSocketImpl")) {
            superclass = superclass.getSuperclass();
            if (superclass == null) {
                throw new AssertionError("No OpenSSLSocketImpl superclass of socket of type " + cls);
            }
        }
        return new la(superclass);
    }

    @Override // defpackage.b00
    public boolean f(int i, int i2) {
        return CamcorderProfile.hasProfile(i, i2);
    }

    @Override // defpackage.ju
    public Bitmap g(int i, int i2, Bitmap.Config config) {
        return Bitmap.createBitmap(i, i2, config);
    }

    @Override // defpackage.zs2
    public Object i() {
        switch (this.R) {
            case DefaultTimeBar.DEFAULT_TOUCH_TARGET_HEIGHT_DP /* 26 */:
                return new TreeSet();
            case 27:
                return new ArrayList();
            default:
                return new TreeMap();
        }
    }

    @Override // defpackage.j31
    public boolean l(Object obj, File file, lv2 lv2Var) throws Throwable {
        try {
            qy.b((ByteBuffer) obj, file);
            return true;
        } catch (IOException unused) {
            Log.isLoggable("ByteBufferEncoder", 3);
            return false;
        }
    }

    @Override // defpackage.zj0
    public List loadForRequest(cq1 cq1Var) {
        xv1.f(cq1Var, "url");
        return j21.R;
    }

    public synchronized ia0 q(String str) {
        ia0 ia0Var;
        String strConcat;
        try {
            xv1.f(str, "javaName");
            LinkedHashMap linkedHashMap = ia0.d;
            ia0Var = (ia0) linkedHashMap.get(str);
            if (ia0Var == null) {
                if (k24.u(str, "TLS_", false)) {
                    String strSubstring = str.substring(4);
                    xv1.e(strSubstring, "this as java.lang.String).substring(startIndex)");
                    strConcat = "SSL_".concat(strSubstring);
                } else if (k24.u(str, "SSL_", false)) {
                    String strSubstring2 = str.substring(4);
                    xv1.e(strSubstring2, "this as java.lang.String).substring(startIndex)");
                    strConcat = "TLS_".concat(strSubstring2);
                } else {
                    strConcat = str;
                }
                ia0Var = (ia0) linkedHashMap.get(strConcat);
                if (ia0Var == null) {
                    ia0Var = new ia0(str);
                }
                linkedHashMap.put(str, ia0Var);
            }
        } catch (Throwable th) {
            throw th;
        }
        return ia0Var;
    }

    @Override // defpackage.zj0
    public void saveFromResponse(cq1 cq1Var, List list) {
        xv1.f(cq1Var, "url");
    }

    @Override // defpackage.aq5
    public Object zza() {
        a72 a72Var = pj6.n;
        a72 a72Var2 = l50.l;
        k26.c();
        l50 l50Var = l50.n;
        k26.h(l50Var);
        k26.c();
        return l50Var.e.R;
    }

    @Override // defpackage.ju
    public void j() {
    }

    @Override // defpackage.ju
    public void h(int i) {
    }
}
