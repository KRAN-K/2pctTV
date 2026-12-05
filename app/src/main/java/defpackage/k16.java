package defpackage;

import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class k16 {
    public static final boolean a(byte[] bArr, int i, byte[] bArr2, int i2, int i3) {
        xv1.f(bArr, "a");
        xv1.f(bArr2, "b");
        for (int i4 = 0; i4 < i3; i4++) {
            if (bArr[i4 + i] != bArr2[i4 + i2]) {
                return false;
            }
        }
        return true;
    }

    public static final void b(long j, long j2, long j3) {
        if ((j2 | j3) < 0 || j2 > j || j - j2 < j3) {
            StringBuilder sbR = t00.r("size=", j, " offset=");
            sbR.append(j2);
            sbR.append(" byteCount=");
            sbR.append(j3);
            throw new ArrayIndexOutOfBoundsException(sbR.toString());
        }
    }

    public static qw2 c(String str, Map map, long j, long j2) {
        HttpURLConnection httpURLConnection;
        String headerField;
        Long l;
        try {
            URLConnection uRLConnectionOpenConnection = new URL(str).openConnection();
            xv1.d(uRLConnectionOpenConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
            httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
            try {
                for (Map.Entry entry : map.entrySet()) {
                    httpURLConnection.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
                }
                httpURLConnection.setRequestProperty("Range", "bytes=" + j + "-" + j2);
                httpURLConnection.setConnectTimeout(8000);
                httpURLConnection.setReadTimeout(8000);
                if (httpURLConnection.getResponseCode() == 206 && (headerField = httpURLConnection.getHeaderField("Content-Range")) != null && (l = j24.l(c24.g0(headerField, '/'))) != null) {
                    InputStream inputStream = httpURLConnection.getInputStream();
                    try {
                        xv1.c(inputStream);
                        byte[] bArrB = v46.b(inputStream);
                        inputStream.close();
                        qw2 qw2Var = new qw2(bArrB, l);
                        try {
                            httpURLConnection.disconnect();
                        } catch (Throwable th) {
                            o56.a(th);
                        }
                        return qw2Var;
                    } catch (Throwable th2) {
                        try {
                            throw th2;
                        } catch (Throwable th3) {
                            s66.a(inputStream, th2);
                            throw th3;
                        }
                    }
                }
                try {
                    httpURLConnection.disconnect();
                    return null;
                } catch (Throwable th4) {
                    o56.a(th4);
                    return null;
                }
            } catch (Throwable unused) {
                if (httpURLConnection == null) {
                    return null;
                }
                try {
                    httpURLConnection.disconnect();
                    return null;
                } catch (Throwable th5) {
                    o56.a(th5);
                    return null;
                }
            }
        } catch (Throwable unused2) {
            httpURLConnection = null;
        }
    }

    public static final String d(byte b) {
        char[] cArr = ah.a;
        return new String(new char[]{cArr[(b >> 4) & 15], cArr[b & 15]});
    }
}
