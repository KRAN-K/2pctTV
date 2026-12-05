package defpackage;

import android.net.Uri;
import android.text.TextUtils;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.io.OutputStream;
import java.lang.reflect.Method;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.GZIPInputStream;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class vq0 extends or {
    public final int V;
    public final int W;
    public final h93 X;
    public final h93 Y;
    public in0 Z;
    public HttpURLConnection a0;
    public InputStream b0;
    public boolean c0;
    public int d0;
    public long e0;
    public long f0;

    public vq0(int i, int i2, h93 h93Var) {
        super(true);
        this.V = i;
        this.W = i2;
        this.X = h93Var;
        this.Y = new h93(10);
    }

    public static void r(HttpURLConnection httpURLConnection, long j) {
        if (httpURLConnection == null || lw4.a > 20) {
            return;
        }
        try {
            InputStream inputStream = httpURLConnection.getInputStream();
            if (j == -1) {
                if (inputStream.read() == -1) {
                    return;
                }
            } else if (j <= 2048) {
                return;
            }
            String name = inputStream.getClass().getName();
            if ("com.android.okhttp.internal.http.HttpTransport$ChunkedInputStream".equals(name) || "com.android.okhttp.internal.http.HttpTransport$FixedLengthInputStream".equals(name)) {
                Class<? super Object> superclass = inputStream.getClass().getSuperclass();
                superclass.getClass();
                Method declaredMethod = superclass.getDeclaredMethod("unexpectedEndOfInput", null);
                declaredMethod.setAccessible(true);
                declaredMethod.invoke(inputStream, null);
            }
        } catch (Exception unused) {
        }
    }

    @Override // defpackage.bn0
    public final void close() {
        try {
            InputStream inputStream = this.b0;
            if (inputStream != null) {
                long j = this.e0;
                long j2 = -1;
                if (j != -1) {
                    j2 = j - this.f0;
                }
                r(this.a0, j2);
                try {
                    inputStream.close();
                } catch (IOException e) {
                    in0 in0Var = this.Z;
                    int i = lw4.a;
                    throw new pp1(e, in0Var, 2000, 3);
                }
            }
            this.b0 = null;
            i();
            if (this.c0) {
                this.c0 = false;
                c();
            }
        } catch (Throwable th) {
            this.b0 = null;
            i();
            if (this.c0) {
                this.c0 = false;
                c();
            }
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:47:0x012f  */
    @Override // defpackage.bn0
    public final long e(in0 in0Var) throws pp1 {
        vq0 vq0Var;
        byte[] bArrB;
        HttpURLConnection httpURLConnection;
        long j;
        long jMax;
        this.Z = in0Var;
        this.f0 = 0L;
        this.e0 = 0L;
        g();
        try {
            HttpURLConnection httpURLConnectionP = p(new URL(in0Var.a.toString()), in0Var.b, in0Var.c, in0Var.e, in0Var.f, (in0Var.h & 1) == 1, true, in0Var.d);
            vq0Var = this;
            try {
                long j2 = in0Var.e;
                long j3 = in0Var.f;
                vq0Var.a0 = httpURLConnectionP;
                vq0Var.d0 = httpURLConnectionP.getResponseCode();
                httpURLConnectionP.getResponseMessage();
                int i = vq0Var.d0;
                if (i < 200 || i > 299) {
                    Map<String, List<String>> headerFields = httpURLConnectionP.getHeaderFields();
                    if (vq0Var.d0 == 416 && j2 == eq1.b(httpURLConnectionP.getHeaderField("Content-Range"))) {
                        vq0Var.c0 = true;
                        h(in0Var);
                        if (j3 != -1) {
                            return j3;
                        }
                        return 0;
                    }
                    InputStream errorStream = httpURLConnectionP.getErrorStream();
                    try {
                        bArrB = errorStream != null ? ty.b(errorStream) : lw4.f;
                    } catch (IOException unused) {
                        bArrB = lw4.f;
                    }
                    byte[] bArr = bArrB;
                    vq0Var.i();
                    throw new rp1(vq0Var.d0, vq0Var.d0 == 416 ? new fn0(2008) : null, headerFields, in0Var, bArr);
                }
                httpURLConnectionP.getContentType();
                if (vq0Var.d0 != 200 || j2 == 0) {
                    j2 = 0;
                }
                boolean zEqualsIgnoreCase = "gzip".equalsIgnoreCase(httpURLConnectionP.getHeaderField("Content-Encoding"));
                if (zEqualsIgnoreCase) {
                    httpURLConnection = httpURLConnectionP;
                    j = j2;
                    vq0Var.e0 = j3;
                } else if (j3 != -1) {
                    vq0Var.e0 = j3;
                    httpURLConnection = httpURLConnectionP;
                    j = j2;
                } else {
                    String headerField = httpURLConnectionP.getHeaderField("Content-Length");
                    String headerField2 = httpURLConnectionP.getHeaderField("Content-Range");
                    Pattern pattern = eq1.a;
                    if (TextUtils.isEmpty(headerField)) {
                        jMax = -1;
                    } else {
                        try {
                            jMax = Long.parseLong(headerField);
                        } catch (NumberFormatException unused2) {
                            qi5.d("HttpUtil", "Unexpected Content-Length [" + headerField + "]");
                            jMax = -1;
                        }
                    }
                    if (TextUtils.isEmpty(headerField2)) {
                        httpURLConnection = httpURLConnectionP;
                        j = j2;
                    } else {
                        Matcher matcher = eq1.a.matcher(headerField2);
                        if (matcher.matches()) {
                            try {
                                String strGroup = matcher.group(2);
                                strGroup.getClass();
                                long j4 = Long.parseLong(strGroup);
                                String strGroup2 = matcher.group(1);
                                strGroup2.getClass();
                                httpURLConnection = httpURLConnectionP;
                                j = j2;
                                long j5 = (j4 - Long.parseLong(strGroup2)) + 1;
                                if (jMax < 0) {
                                    jMax = j5;
                                } else if (jMax != j5) {
                                    try {
                                        qi5.g("Inconsistent headers [" + headerField + "] [" + headerField2 + "]");
                                        jMax = Math.max(jMax, j5);
                                    } catch (NumberFormatException unused3) {
                                        qi5.d("HttpUtil", "Unexpected Content-Range [" + headerField2 + "]");
                                    }
                                }
                            } catch (NumberFormatException unused4) {
                                httpURLConnection = httpURLConnectionP;
                                j = j2;
                            }
                        } else {
                            httpURLConnection = httpURLConnectionP;
                            j = j2;
                        }
                    }
                    vq0Var.e0 = jMax != -1 ? jMax - j : -1L;
                }
                try {
                    vq0Var.b0 = httpURLConnection.getInputStream();
                    if (zEqualsIgnoreCase) {
                        vq0Var.b0 = new GZIPInputStream(vq0Var.b0);
                    }
                    vq0Var.c0 = true;
                    h(in0Var);
                    try {
                        vq0Var.t(j, in0Var);
                        return vq0Var.e0;
                    } catch (IOException e) {
                        vq0Var.i();
                        if (e instanceof pp1) {
                            throw ((pp1) e);
                        }
                        throw new pp1(e, in0Var, 2000, 1);
                    }
                } catch (IOException e2) {
                    vq0Var.i();
                    throw new pp1(e2, in0Var, 2000, 1);
                }
            } catch (IOException e3) {
                e = e3;
                vq0Var.i();
                throw pp1.a(e, in0Var, 1);
            }
        } catch (IOException e4) {
            e = e4;
            vq0Var = this;
        }
    }

    @Override // defpackage.bn0
    public final Uri getUri() {
        HttpURLConnection httpURLConnection = this.a0;
        if (httpURLConnection == null) {
            return null;
        }
        return Uri.parse(httpURLConnection.getURL().toString());
    }

    public final void i() {
        HttpURLConnection httpURLConnection = this.a0;
        if (httpURLConnection != null) {
            try {
                httpURLConnection.disconnect();
            } catch (Exception e) {
                qi5.e("DefaultHttpDataSource", "Unexpected error while disconnecting", e);
            }
            this.a0 = null;
        }
    }

    @Override // defpackage.bn0
    public final Map o() {
        HttpURLConnection httpURLConnection = this.a0;
        return httpURLConnection == null ? ij3.X : new uq0(httpURLConnection.getHeaderFields());
    }

    public final HttpURLConnection p(URL url, int i, byte[] bArr, long j, long j2, boolean z, boolean z2, Map map) throws IOException {
        HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
        httpURLConnection.setConnectTimeout(this.V);
        httpURLConnection.setReadTimeout(this.W);
        HashMap map2 = new HashMap();
        h93 h93Var = this.X;
        if (h93Var != null) {
            map2.putAll(h93Var.j());
        }
        map2.putAll(this.Y.j());
        map2.putAll(map);
        for (Map.Entry entry : map2.entrySet()) {
            httpURLConnection.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
        }
        String strA = eq1.a(j, j2);
        if (strA != null) {
            httpURLConnection.setRequestProperty("Range", strA);
        }
        httpURLConnection.setRequestProperty("Accept-Encoding", z ? "gzip" : "identity");
        httpURLConnection.setInstanceFollowRedirects(z2);
        httpURLConnection.setDoOutput(bArr != null);
        httpURLConnection.setRequestMethod(in0.b(i));
        if (bArr == null) {
            httpURLConnection.connect();
            return httpURLConnection;
        }
        httpURLConnection.setFixedLengthStreamingMode(bArr.length);
        httpURLConnection.connect();
        OutputStream outputStream = httpURLConnection.getOutputStream();
        outputStream.write(bArr);
        outputStream.close();
        return httpURLConnection;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0028 A[Catch: IOException -> 0x0032, TRY_LEAVE, TryCatch #0 {IOException -> 0x0032, blocks: (B:5:0x0004, B:7:0x000d, B:10:0x0017, B:11:0x001d, B:14:0x0028), top: B:19:0x0004 }] */
    @Override // defpackage.um0
    public final int read(byte[] bArr, int i, int i2) throws pp1 {
        int i3;
        if (i2 == 0) {
            return 0;
        }
        try {
            long j = this.e0;
            if (j != -1) {
                long j2 = j - this.f0;
                if (j2 != 0) {
                    i2 = (int) Math.min(i2, j2);
                    InputStream inputStream = this.b0;
                    int i4 = lw4.a;
                    i3 = inputStream.read(bArr, i, i2);
                    if (i3 != -1) {
                        this.f0 += (long) i3;
                        a(i3);
                        return i3;
                    }
                }
            } else {
                InputStream inputStream2 = this.b0;
                int i5 = lw4.a;
                i3 = inputStream2.read(bArr, i, i2);
                if (i3 != -1) {
                    this.f0 += (long) i3;
                    a(i3);
                    return i3;
                }
            }
            return -1;
        } catch (IOException e) {
            in0 in0Var = this.Z;
            int i6 = lw4.a;
            throw pp1.a(e, in0Var, 2);
        }
    }

    public final void t(long j, in0 in0Var) throws IOException {
        if (j == 0) {
            return;
        }
        byte[] bArr = new byte[4096];
        while (j > 0) {
            int iMin = (int) Math.min(j, 4096);
            InputStream inputStream = this.b0;
            int i = lw4.a;
            int i2 = inputStream.read(bArr, 0, iMin);
            if (Thread.currentThread().isInterrupted()) {
                throw new pp1(new InterruptedIOException(), in0Var, 2000, 1);
            }
            if (i2 == -1) {
                throw new pp1(in0Var, 2008);
            }
            j -= (long) i2;
            a(i2);
        }
    }
}
