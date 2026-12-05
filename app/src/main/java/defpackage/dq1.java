package defpackage;

import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class dq1 implements qm0 {
    public final wh1 R;
    public final int S;
    public HttpURLConnection T;
    public InputStream U;
    public volatile boolean V;

    public dq1(wh1 wh1Var, int i) {
        this.R = wh1Var;
        this.S = i;
    }

    @Override // defpackage.qm0
    public final Class a() {
        return InputStream.class;
    }

    public final InputStream b(URL url, int i, URL url2, Map map) throws IOException {
        if (i >= 5) {
            throw new am0("Too many (> 5) redirects!", null);
        }
        if (url2 != null) {
            try {
                if (url.toURI().equals(url2.toURI())) {
                    throw new am0("In re-direct loop", null);
                }
            } catch (URISyntaxException unused) {
            }
        }
        this.T = (HttpURLConnection) url.openConnection();
        for (Map.Entry entry : map.entrySet()) {
            this.T.addRequestProperty((String) entry.getKey(), (String) entry.getValue());
        }
        this.T.setConnectTimeout(this.S);
        this.T.setReadTimeout(this.S);
        this.T.setUseCaches(false);
        this.T.setDoInput(true);
        this.T.setInstanceFollowRedirects(false);
        this.T.connect();
        this.U = this.T.getInputStream();
        if (this.V) {
            return null;
        }
        int responseCode = this.T.getResponseCode();
        int i2 = responseCode / 100;
        if (i2 == 2) {
            HttpURLConnection httpURLConnection = this.T;
            if (TextUtils.isEmpty(httpURLConnection.getContentEncoding())) {
                this.U = new cj0(httpURLConnection.getInputStream(), httpURLConnection.getContentLength());
            } else {
                if (Log.isLoggable("HttpUrlFetcher", 3)) {
                    httpURLConnection.getContentEncoding();
                }
                this.U = httpURLConnection.getInputStream();
            }
            return this.U;
        }
        if (i2 != 3) {
            if (responseCode == -1) {
                throw new am0(cd2.l(responseCode, "Http request failed with status code: "), null);
            }
            throw new am0(this.T.getResponseMessage(), null);
        }
        String headerField = this.T.getHeaderField("Location");
        if (TextUtils.isEmpty(headerField)) {
            throw new am0("Received empty or null redirect url", null);
        }
        URL url3 = new URL(url, headerField);
        c();
        return b(url3, i + 1, url, map);
    }

    @Override // defpackage.qm0
    public final void c() {
        InputStream inputStream = this.U;
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException unused) {
            }
        }
        HttpURLConnection httpURLConnection = this.T;
        if (httpURLConnection != null) {
            httpURLConnection.disconnect();
        }
        this.T = null;
    }

    @Override // defpackage.qm0
    public final void cancel() {
        this.V = true;
    }

    @Override // defpackage.qm0
    public final void d(sa3 sa3Var, pm0 pm0Var) {
        wh1 wh1Var = this.R;
        int i = x62.a;
        SystemClock.elapsedRealtimeNanos();
        try {
            pm0Var.g(b(wh1Var.d(), 0, null, wh1Var.b.getHeaders()));
        } catch (IOException e) {
            Log.isLoggable("HttpUrlFetcher", 3);
            pm0Var.f(e);
        } finally {
            if (Log.isLoggable("HttpUrlFetcher", 2)) {
                SystemClock.elapsedRealtimeNanos();
            }
        }
    }

    @Override // defpackage.qm0
    public final int e() {
        return 2;
    }
}
