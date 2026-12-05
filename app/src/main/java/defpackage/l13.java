package defpackage;

import android.webkit.CookieManager;
import android.webkit.JavascriptInterface;
import android.webkit.WebView;
import fi.iki.elonen.NanoHTTPD;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import org.clipbox.player.ui.PlayerActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class l13 {
    public final String a;
    public final WebView b;
    public final /* synthetic */ PlayerActivity c;

    public l13(PlayerActivity playerActivity, String str, WebView webView) {
        xv1.f(str, "ua");
        this.c = playerActivity;
        this.a = str;
        this.b = webView;
    }

    public static String b(HttpURLConnection httpURLConnection, String str, int i) throws IOException {
        String str2;
        List<String> list = httpURLConnection.getHeaderFields().get("Set-Cookie");
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                try {
                    CookieManager.getInstance().setCookie(str, (String) it.next());
                } catch (Throwable th) {
                    o56.a(th);
                }
            }
        }
        InputStream errorStream = (200 > i || i >= 300) ? httpURLConnection.getErrorStream() : httpURLConnection.getInputStream();
        if (errorStream != null) {
            try {
                str2 = new String(v46.b(errorStream), u80.a);
                errorStream.close();
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    s66.a(errorStream, th2);
                    throw th3;
                }
            }
        } else {
            str2 = "";
        }
        tw1 tw1Var = new tw1();
        tw1Var.y(Integer.valueOf(i), "status");
        String contentType = httpURLConnection.getContentType();
        if (contentType == null) {
            contentType = NanoHTTPD.MIME_PLAINTEXT;
        }
        tw1Var.y(contentType, "ctype");
        tw1Var.y(str2, "text");
        String string = tw1Var.toString();
        xv1.e(string, "toString(...)");
        return string;
    }

    /* JADX WARN: Code duplicated, block: B:46:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:49:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:51:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:53:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:60:0x00f9  */
    public final HttpURLConnection a(String str, String str2, String str3, String str4) throws IOException {
        boolean z;
        Object objA;
        String str5;
        OutputStream outputStream;
        String str6;
        URLConnection uRLConnectionOpenConnection = new URL(str2).openConnection();
        xv1.d(uRLConnectionOpenConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
        HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
        PlayerActivity playerActivity = this.c;
        httpURLConnection.setRequestMethod(str);
        boolean z2 = false;
        httpURLConnection.setInstanceFollowRedirects(false);
        httpURLConnection.setConnectTimeout(15000);
        httpURLConnection.setReadTimeout(15000);
        httpURLConnection.setRequestProperty("User-Agent", this.a);
        httpURLConnection.setRequestProperty("Accept", "*/*");
        httpURLConnection.setRequestProperty("Referer", str2);
        try {
            if (str4 == null) {
                str4 = "{}";
            }
            tw1 tw1Var = new tw1(str4);
            Iterator itN = tw1Var.n();
            xv1.e(itN, "keys(...)");
            z = false;
            while (itN.hasNext()) {
                try {
                    String str7 = (String) itN.next();
                    xv1.c(str7);
                    String string = c24.p0(str7).toString();
                    String lowerCase = string.toLowerCase(Locale.ROOT);
                    xv1.e(lowerCase, "toLowerCase(...)");
                    if (string.length() != 0 && !playerActivity.y4.contains(lowerCase) && !k24.u(lowerCase, "sec-", false) && !k24.u(lowerCase, "proxy-", false)) {
                        try {
                            String strW = tw1Var.w(str7, "");
                            xv1.c(strW);
                            int i = 0;
                            while (true) {
                                if (i >= strW.length()) {
                                    httpURLConnection.setRequestProperty(string, strW);
                                    if (!lowerCase.equals("content-type")) {
                                        break;
                                    }
                                    z = true;
                                    break;
                                }
                                char cCharAt = strW.charAt(i);
                                if (cCharAt == '\r' || cCharAt == '\n') {
                                    break;
                                    break;
                                }
                                i++;
                            }
                        } catch (Throwable th) {
                            th = th;
                            z2 = z;
                            o56.a(th);
                            z = z2;
                            objA = CookieManager.getInstance().getCookie(str2);
                            if (objA instanceof dm3) {
                                objA = null;
                            }
                            str5 = (String) objA;
                            if (str5 != null) {
                                str6 = c24.J(str5) ? null : str5;
                                if (str6 != null) {
                                    httpURLConnection.setRequestProperty("Cookie", str6);
                                }
                            }
                            if (str3 != null) {
                                httpURLConnection.setDoOutput(true);
                                if (!z) {
                                    httpURLConnection.setRequestProperty("Content-Type", "text/plain;charset=UTF-8");
                                }
                                outputStream = httpURLConnection.getOutputStream();
                                try {
                                    byte[] bytes = str3.getBytes(u80.a);
                                    xv1.e(bytes, "getBytes(...)");
                                    outputStream.write(bytes);
                                    outputStream.close();
                                } catch (Throwable th2) {
                                    try {
                                        throw th2;
                                    } catch (Throwable th3) {
                                        s66.a(outputStream, th2);
                                        throw th3;
                                    }
                                }
                            }
                            return httpURLConnection;
                        }
                    }
                } catch (Throwable th4) {
                    th = th4;
                }
            }
        } catch (Throwable th5) {
            th = th5;
        }
        try {
            objA = CookieManager.getInstance().getCookie(str2);
        } catch (Throwable th6) {
            objA = o56.a(th6);
        }
        if (objA instanceof dm3) {
            objA = null;
        }
        str5 = (String) objA;
        if (str5 != null) {
            if (c24.J(str5)) {
            }
            if (str6 != null) {
                httpURLConnection.setRequestProperty("Cookie", str6);
            }
        }
        if (str3 != null && str3.length() != 0) {
            httpURLConnection.setDoOutput(true);
            if (!z) {
                httpURLConnection.setRequestProperty("Content-Type", "text/plain;charset=UTF-8");
            }
            outputStream = httpURLConnection.getOutputStream();
            byte[] bytes2 = str3.getBytes(u80.a);
            xv1.e(bytes2, "getBytes(...)");
            outputStream.write(bytes2);
            outputStream.close();
        }
        return httpURLConnection;
    }

    @JavascriptInterface
    public final void manifest(String str) {
        xv1.f(str, "text");
        try {
            u43 u43Var = this.c.r4;
            if (u43Var != null) {
                u43Var.invoke(str);
            }
        } catch (Throwable th) {
            o56.a(th);
        }
    }

    @JavascriptInterface
    public final String retry(String str, String str2, String str3) {
        xv1.f(str, "method");
        xv1.f(str2, "url");
        return retryWith(str, str2, str3, null);
    }

    @JavascriptInterface
    public final String retryWith(String str, String str2, String str3, String str4) {
        String str5;
        Object objA;
        xv1.f(str, "method");
        xv1.f(str2, "url");
        c24.m0(80, str2);
        tw1 tw1Var = new tw1();
        int i = 0;
        tw1Var.y(0, "status");
        tw1Var.y("", "text");
        String string = tw1Var.toString();
        xv1.e(string, "toString(...)");
        CountDownLatch countDownLatch = new CountDownLatch(1);
        yh3 yh3Var = new yh3();
        q7 q7Var = new q7(yh3Var, this, countDownLatch, 25);
        PlayerActivity playerActivity = this.c;
        playerActivity.runOnUiThread(q7Var);
        if (!countDownLatch.await(2L, TimeUnit.SECONDS) || (str5 = (String) yh3Var.R) == null || !k24.u(str5, "https://", true) || !PlayerActivity.N(playerActivity, str2)) {
            c24.m0(80, str2);
            return string;
        }
        try {
            String upperCase = str.toUpperCase(Locale.ROOT);
            xv1.e(upperCase, "toUpperCase(...)");
            while (true) {
                if (i < 6) {
                    HttpURLConnection httpURLConnectionA = a(upperCase, str2, str3, str4);
                    int responseCode = httpURLConnectionA.getResponseCode();
                    String headerField = (300 > responseCode || responseCode >= 400) ? null : httpURLConnectionA.getHeaderField("Location");
                    if (headerField == null) {
                        objA = b(httpURLConnectionA, str2, responseCode);
                        break;
                    }
                    httpURLConnectionA.disconnect();
                    str2 = new URL(new URL(str2), headerField).toString();
                    xv1.e(str2, "toString(...)");
                    if (PlayerActivity.N(playerActivity, str2)) {
                        if (responseCode != 307 && responseCode != 308) {
                            upperCase = "GET";
                            str3 = null;
                        }
                        i++;
                    }
                }
                objA = string;
                break;
            }
        } catch (Throwable th) {
            objA = o56.a(th);
        }
        Object obj = string;
        if (em3.a(objA) == null) {
            obj = objA;
        }
        return (String) obj;
    }
}
