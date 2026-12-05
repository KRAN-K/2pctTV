package defpackage;

import android.content.Context;
import android.util.Log;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.DatagramPacket;
import java.net.HttpURLConnection;
import java.net.InetSocketAddress;
import java.net.MulticastSocket;
import java.net.Socket;
import java.net.URL;
import java.net.URLConnection;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class u50 {
    public static final ConcurrentHashMap a = new ConcurrentHashMap();

    /* JADX WARN: Code duplicated, block: B:100:0x0222 A[Catch: Exception -> 0x01fb, TRY_LEAVE, TryCatch #2 {Exception -> 0x01fb, blocks: (B:90:0x01ec, B:92:0x01f2, B:99:0x0200, B:100:0x0222), top: B:108:0x0180 }] */
    /* JADX WARN: Code duplicated, block: B:111:0x0144 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:117:0x017e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:32:0x0072  */
    /* JADX WARN: Code duplicated, block: B:53:0x0158  */
    /* JADX WARN: Code duplicated, block: B:60:0x0171  */
    /* JADX WARN: Code duplicated, block: B:61:0x0174  */
    /* JADX WARN: Instruction removed from duplicated block: B:100:0x0222, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v18 */
    /* JADX WARN: Type inference failed for: r5v19 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v8 */
    public static final boolean a(vw0 vw0Var, String str, String str2, String str3) {
        ?? r5;
        ?? r6;
        String str4;
        int i;
        int i2;
        int i3;
        int iIntValue;
        Object objA;
        boolean z;
        Object objA2;
        long j;
        try {
            String str5 = vw0Var.c;
            try {
                g(str5, "urn:schemas-upnp-org:service:AVTransport:1", "Stop", "<u:Stop xmlns:u=\"urn:schemas-upnp-org:service:AVTransport:1\"><InstanceID>0</InstanceID></u:Stop>");
            } catch (Throwable th) {
                o56.a(th);
            }
            Thread.sleep(200L);
            String str6 = (c24.w(str, ".m3u8", false) || c24.w(str, "hls", false)) ? "application/x-mpegURL" : "video/mp4";
            String str7 = (str3 == null || !k24.m(c24.j0(str3, '?'), ".srt", false)) ? "vtt" : "srt";
            String str8 = str7.equals("srt") ? "text/srt" : "text/vtt";
            if (str3 != null) {
                try {
                    String str9 = c24.J(str3) ? "" : "<res protocolInfo=\"http-get:*:" + str8 + ":*\">" + d(str3) + "</res><sec:CaptionInfoEx sec:type=\"" + str7 + "\">" + d(str3) + "</sec:CaptionInfoEx><sec:CaptionInfo sec:type=\"" + str7 + "\">" + d(str3) + "</sec:CaptionInfo><pv:subtitleFileUri>" + d(str3) + "</pv:subtitleFileUri><pv:subtitleFileType>" + str7 + "</pv:subtitleFileType>";
                    str4 = "<u:SetAVTransportURI xmlns:u=\"urn:schemas-upnp-org:service:AVTransport:1\"><InstanceID>0</InstanceID><CurrentURI>" + d(str) + "</CurrentURI><CurrentURIMetaData>" + d("<DIDL-Lite xmlns=\"urn:schemas-upnp-org:metadata-1-0/DIDL-Lite/\" xmlns:upnp=\"urn:schemas-upnp-org:metadata-1-0/upnp/\" xmlns:dc=\"http://purl.org/dc/elements/1.1/\" xmlns:sec=\"http://www.sec.co.kr/\" xmlns:pv=\"http://www.pv.com/pvns/\"><item id=\"0\" parentID=\"-1\" restricted=\"0\"><dc:title>" + d(str2) + "</dc:title><upnp:class>object.item.videoItem</upnp:class><res protocolInfo=\"http-get:*:" + str6 + ":DLNA.ORG_OP=01;DLNA.ORG_CI=0;DLNA.ORG_FLAGS=01700000000000000000000000000000\">" + d(str) + "</res>" + str9 + "</item></DIDL-Lite>") + "</CurrentURIMetaData></u:SetAVTransportURI>";
                    i = 0;
                    while (true) {
                        r5 = 400;
                        if (i >= 12 || !e(l(vw0Var))) {
                            break;
                        }
                        Thread.sleep(400L);
                        i++;
                    }
                    i2 = 0;
                    i3 = -1;
                    while (true) {
                        if (i2 < 3) {
                            iIntValue = i3;
                            break;
                        }
                        try {
                            objA2 = Integer.valueOf(g(str5, "urn:schemas-upnp-org:service:AVTransport:1", "SetAVTransportURI", str4));
                        } catch (Throwable th2) {
                            objA2 = o56.a(th2);
                        }
                        if (objA2 instanceof dm3) {
                            objA2 = -1;
                        }
                        iIntValue = ((Number) objA2).intValue();
                        if (200 > iIntValue && iIntValue < 300) {
                            break;
                        }
                        i2++;
                        if (e(l(vw0Var))) {
                            j = 1500;
                        } else {
                            j = 600;
                        }
                        Thread.sleep(j * ((long) i2));
                        i3 = iIntValue;
                    }
                    try {
                        if (200 <= iIntValue || iIntValue >= 300) {
                            r6 = 0;
                            Log.e("CastManager", "DLNA SetAVTransportURI failed after 3 attempts (last=" + iIntValue + ") for " + str);
                        } else {
                            Thread.sleep(400L);
                            try {
                                objA = Integer.valueOf(g(str5, "urn:schemas-upnp-org:service:AVTransport:1", "Play", "<u:Play xmlns:u=\"urn:schemas-upnp-org:service:AVTransport:1\"><InstanceID>0</InstanceID><Speed>1</Speed></u:Play>"));
                            } catch (Throwable th3) {
                                objA = o56.a(th3);
                            }
                            int iIntValue2 = ((Number) (objA instanceof dm3 ? r6 : objA)).intValue();
                            String strL = null;
                            for (int i4 = 0; i4 < 40; i4++) {
                                Thread.sleep(500L);
                                strL = l(vw0Var);
                                if (strL != null && !e(strL)) {
                                    break;
                                }
                                if (i4 != 8) {
                                }
                            }
                            if (strL != null) {
                                String upperCase = strL.toUpperCase(Locale.ROOT);
                                xv1.e(upperCase, "toUpperCase(...)");
                                z = false;
                                if (!c24.w(upperCase, "PLAYING", false)) {
                                    if (c24.w(upperCase, "PAUSED", false)) {
                                    }
                                }
                                return true;
                            }
                            z = false;
                            Log.e("CastManager", "DLNA verify FAILED: renderer settled at " + strL + " (play code=" + iIntValue2 + ") — it accepted the URI but will not play this content");
                            r6 = z;
                        }
                    } catch (Exception e) {
                        e = e;
                        sc0.r("DLNA error: ", e.getMessage(), "CastManager");
                        r6 = r5;
                    }
                } catch (Exception e2) {
                    e = e2;
                    r5 = 0;
                    sc0.r("DLNA error: ", e.getMessage(), "CastManager");
                    r6 = r5;
                    return r6;
                }
            } else {
                str4 = "<u:SetAVTransportURI xmlns:u=\"urn:schemas-upnp-org:service:AVTransport:1\"><InstanceID>0</InstanceID><CurrentURI>" + d(str) + "</CurrentURI><CurrentURIMetaData>" + d("<DIDL-Lite xmlns=\"urn:schemas-upnp-org:metadata-1-0/DIDL-Lite/\" xmlns:upnp=\"urn:schemas-upnp-org:metadata-1-0/upnp/\" xmlns:dc=\"http://purl.org/dc/elements/1.1/\" xmlns:sec=\"http://www.sec.co.kr/\" xmlns:pv=\"http://www.pv.com/pvns/\"><item id=\"0\" parentID=\"-1\" restricted=\"0\"><dc:title>" + d(str2) + "</dc:title><upnp:class>object.item.videoItem</upnp:class><res protocolInfo=\"http-get:*:" + str6 + ":DLNA.ORG_OP=01;DLNA.ORG_CI=0;DLNA.ORG_FLAGS=01700000000000000000000000000000\">" + d(str) + "</res>" + str9 + "</item></DIDL-Lite>") + "</CurrentURIMetaData></u:SetAVTransportURI>";
                i = 0;
                while (true) {
                    r5 = 400;
                    if (i >= 12) {
                        break;
                    }
                    break;
                    break;
                    i++;
                }
                i2 = 0;
                i3 = -1;
                while (true) {
                    if (i2 < 3) {
                        iIntValue = i3;
                        break;
                    }
                    objA2 = Integer.valueOf(g(str5, "urn:schemas-upnp-org:service:AVTransport:1", "SetAVTransportURI", str4));
                    if (objA2 instanceof dm3) {
                        objA2 = -1;
                    }
                    iIntValue = ((Number) objA2).intValue();
                    if (200 > iIntValue) {
                    }
                    i2++;
                    if (e(l(vw0Var))) {
                        j = 1500;
                    } else {
                        j = 600;
                    }
                    Thread.sleep(j * ((long) i2));
                    i3 = iIntValue;
                }
                if (200 <= iIntValue) {
                    r6 = 0;
                    Log.e("CastManager", "DLNA SetAVTransportURI failed after 3 attempts (last=" + iIntValue + ") for " + str);
                } else {
                    r6 = 0;
                    Log.e("CastManager", "DLNA SetAVTransportURI failed after 3 attempts (last=" + iIntValue + ") for " + str);
                }
            }
        } catch (Exception e3) {
            e = e3;
            r5 = 0;
            sc0.r("DLNA error: ", e.getMessage(), "CastManager");
            r6 = r5;
            return r6;
        }
        return r6;
    }

    public static final long b(String str) {
        double dDoubleValue;
        if (str == null || c24.J(str) || str.equals("NOT_IMPLEMENTED")) {
            return -1L;
        }
        List listA0 = c24.a0(c24.p0(str).toString(), new String[]{":"}, 0, 6);
        ArrayList arrayList = new ArrayList(kc0.B(listA0, 10));
        Iterator it = listA0.iterator();
        while (it.hasNext()) {
            Double dG = i24.g(c24.p0((String) it.next()).toString());
            if (dG == null) {
                return -1L;
            }
            arrayList.add(dG);
        }
        int size = arrayList.size();
        if (size == 2) {
            dDoubleValue = ((Number) arrayList.get(1)).doubleValue() + (((Number) arrayList.get(0)).doubleValue() * ((double) 60));
        } else {
            if (size != 3) {
                return -1L;
            }
            dDoubleValue = ((Number) arrayList.get(2)).doubleValue() + (((Number) arrayList.get(1)).doubleValue() * ((double) 60)) + (((Number) arrayList.get(0)).doubleValue() * ((double) 3600));
        }
        return (long) (dDoubleValue * ((double) 1000));
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public static final Object c(Context context, vw0 vw0Var, sj0 sj0Var) {
        r50 r50Var;
        Object objA;
        Object next;
        vw0 vw0Var2;
        Object objA2;
        if (sj0Var instanceof r50) {
            r50Var = (r50) sj0Var;
            int i = r50Var.T;
            if ((i & Integer.MIN_VALUE) != 0) {
                r50Var.T = i - Integer.MIN_VALUE;
            } else {
                r50Var = new r50(sj0Var);
            }
        } else {
            r50Var = new r50(sj0Var);
        }
        r50 r50Var2 = r50Var;
        Object objG = r50Var2.S;
        tk0 tk0Var = tk0.R;
        int i2 = r50Var2.T;
        Object obj = null;
        try {
            if (i2 == 0) {
                o56.d(objG);
                try {
                    objA2 = f(vw0Var.b);
                } catch (Throwable th) {
                    objA2 = o56.a(th);
                }
                if (objA2 instanceof dm3) {
                    objA2 = null;
                }
                vw0 vw0Var3 = (vw0) objA2;
                if (vw0Var3 != null) {
                    if (vw0Var3.c.length() <= 0) {
                        vw0Var3 = null;
                    }
                    if (vw0Var3 != null) {
                        return vw0Var3;
                    }
                }
                r50Var2.R = vw0Var;
                r50Var2.T = 1;
                objG = l46.g(jw0.b, new m50(context, null, 4000L, null), r50Var2);
                if (objG == tk0Var) {
                    return tk0Var;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                vw0Var = r50Var2.R;
                o56.d(objG);
            }
            objA = (List) objG;
        } catch (Throwable th2) {
            objA = o56.a(th2);
        }
        if (objA instanceof dm3) {
            objA = j21.R;
        }
        List list = (List) objA;
        Iterator it = list.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!k24.n(((vw0) next).a, vw0Var.a));
        vw0 vw0Var4 = (vw0) next;
        if (vw0Var4 == null) {
            for (Object obj2 : list) {
                if (xv1.a(((vw0) obj2).f, vw0Var.f)) {
                    obj = obj2;
                    break;
                }
            }
            vw0Var2 = (vw0) obj;
        } else {
            vw0Var2 = vw0Var4;
        }
        if (vw0Var2 != null) {
            String str = vw0Var.a;
            return vw0Var2;
        }
        String str2 = vw0Var.a;
        return vw0Var2;
    }

    public static String d(String str) {
        return k24.q(k24.q(k24.q(k24.q(k24.q(str, "&", "&amp;", false), "<", "&lt;", false), ">", "&gt;", false), "\"", "&quot;", false), "'", "&apos;", false);
    }

    public static boolean e(String str) {
        if (str != null) {
            String upperCase = str.toUpperCase(Locale.ROOT);
            xv1.e(upperCase, "toUpperCase(...)");
            if (c24.w(upperCase, "TRANSITION", false)) {
                return true;
            }
        }
        return false;
    }

    public static vw0 f(String str) throws Throwable {
        Throwable th;
        HttpURLConnection httpURLConnection;
        String strGroup;
        String string;
        String strGroup2;
        try {
            URL url = new URL(str);
            URLConnection uRLConnectionOpenConnection = url.openConnection();
            xv1.d(uRLConnectionOpenConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
            httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
            try {
                httpURLConnection.setConnectTimeout(6000);
                httpURLConnection.setReadTimeout(6000);
                InputStream inputStream = httpURLConnection.getInputStream();
                xv1.e(inputStream, "getInputStream(...)");
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, u80.a), 8192);
                try {
                    String strC = x86.c(bufferedReader);
                    bufferedReader.close();
                    String strF0 = c24.f0(strC, "<friendlyName>", "TV");
                    String string2 = c24.p0(c24.i0(strF0, "</friendlyName>", strF0)).toString();
                    String strF1 = c24.f0(strC, "<manufacturer>", "");
                    String string3 = c24.p0(c24.i0(strF1, "</manufacturer>", strF1)).toString();
                    Matcher matcher = Pattern.compile("<service>[\\s\\S]*?</service>").matcher(strC);
                    String string4 = "";
                    String str2 = "urn:schemas-upnp-org:service:AVTransport:1";
                    String string5 = string4;
                    while (matcher.find()) {
                        String strGroup3 = matcher.group();
                        Matcher matcher2 = Pattern.compile("<controlURL>\\s*(.*?)\\s*</controlURL>").matcher(strGroup3);
                        String string6 = (!matcher2.find() || (strGroup2 = matcher2.group(1)) == null) ? null : c24.p0(strGroup2).toString();
                        xv1.c(strGroup3);
                        if (c24.w(strGroup3, "AVTransport", false)) {
                            Matcher matcher3 = Pattern.compile("<serviceType>\\s*(.*?)\\s*</serviceType>").matcher(strGroup3);
                            if (matcher3.find() && (strGroup = matcher3.group(1)) != null && (string = c24.p0(strGroup).toString()) != null) {
                                str2 = string;
                            }
                            if (string6 != null && string6.length() != 0 && string5.length() == 0) {
                                string5 = new URL(url, string6).toString();
                                xv1.e(string5, "toString(...)");
                            }
                        } else if (c24.w(strGroup3, "RenderingControl", false) && string6 != null && string6.length() != 0 && string4.length() == 0) {
                            string4 = new URL(url, string6).toString();
                            xv1.e(string4, "toString(...)");
                        }
                    }
                    boolean z = c24.w(string3, "LG", true) || c24.w(strC, "webOS", true);
                    String host = url.getHost();
                    xv1.e(host, "getHost(...)");
                    vw0 vw0Var = new vw0(string2, str, string5, string3, z, host, str2, string4);
                    try {
                        httpURLConnection.disconnect();
                    } catch (Throwable th2) {
                        o56.a(th2);
                    }
                    return vw0Var;
                } catch (Throwable th3) {
                    try {
                        throw th3;
                    } catch (Throwable th4) {
                        s66.a(bufferedReader, th3);
                        throw th4;
                    }
                }
            } catch (Exception unused) {
                if (httpURLConnection != null) {
                    try {
                        httpURLConnection.disconnect();
                    } catch (Throwable th5) {
                        o56.a(th5);
                    }
                }
                return null;
            } catch (Throwable th6) {
                th = th6;
                if (httpURLConnection == null) {
                    throw th;
                }
                try {
                    httpURLConnection.disconnect();
                    throw th;
                } catch (Throwable th7) {
                    o56.a(th7);
                    throw th;
                }
            }
        } catch (Exception unused2) {
            httpURLConnection = null;
        } catch (Throwable th8) {
            th = th8;
            httpURLConnection = null;
        }
    }

    public static int g(String str, String str2, String str3, String str4) throws IOException {
        InputStream errorStream;
        if (k24.u(str2, "urn:schemas-upnp-org:service:AVTransport", false)) {
            str2 = "urn:schemas-upnp-org:service:AVTransport:1";
        }
        String strE = d24.e("<?xml version=\"1.0\" encoding=\"utf-8\" standalone=\"no\"?>\n<s:Envelope xmlns:s=\"http://schemas.xmlsoap.org/soap/envelope/\" s:encodingStyle=\"http://schemas.xmlsoap.org/soap/encoding/\">\n    <s:Body>\n        " + str4 + "\n    </s:Body>\n</s:Envelope>");
        URLConnection uRLConnectionOpenConnection = new URL(str).openConnection();
        xv1.d(uRLConnectionOpenConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
        HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
        httpURLConnection.setRequestMethod("POST");
        httpURLConnection.setDoOutput(true);
        httpURLConnection.setConnectTimeout(5000);
        httpURLConnection.setReadTimeout(5000);
        httpURLConnection.setRequestProperty("SOAPAction", cd2.B("\"", str2, "#", str3, "\""));
        httpURLConnection.setRequestProperty("Content-Type", "text/xml; charset=utf-8");
        httpURLConnection.setRequestProperty("User-Agent", "ClipBox/1.0");
        httpURLConnection.setRequestProperty("Connection", "close");
        OutputStream outputStream = httpURLConnection.getOutputStream();
        Charset charset = StandardCharsets.UTF_8;
        xv1.e(charset, "UTF_8");
        byte[] bytes = strE.getBytes(charset);
        xv1.e(bytes, "getBytes(...)");
        outputStream.write(bytes);
        int responseCode = httpURLConnection.getResponseCode();
        if ((200 > responseCode || responseCode >= 300) && (errorStream = httpURLConnection.getErrorStream()) != null) {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(errorStream, u80.a), 8192);
            try {
                String strC = x86.c(bufferedReader);
                bufferedReader.close();
                Log.e("CastManager", "SOAP " + str3 + " failed -> HTTP " + responseCode + ". Response body: " + strC);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    s66.a(bufferedReader, th);
                    throw th2;
                }
            }
        }
        try {
            httpURLConnection.disconnect();
            return responseCode;
        } catch (Throwable th3) {
            o56.a(th3);
            return responseCode;
        }
    }

    public static String h(String str, String str2, String str3, String str4) throws IOException {
        Object objA;
        if (k24.u(str2, "urn:schemas-upnp-org:service:AVTransport", false)) {
            str2 = "urn:schemas-upnp-org:service:AVTransport:1";
        }
        String strE = d24.e("<?xml version=\"1.0\" encoding=\"utf-8\" standalone=\"no\"?>\n<s:Envelope xmlns:s=\"http://schemas.xmlsoap.org/soap/envelope/\" s:encodingStyle=\"http://schemas.xmlsoap.org/soap/encoding/\">\n    <s:Body>\n        " + str4 + "\n    </s:Body>\n</s:Envelope>");
        URLConnection uRLConnectionOpenConnection = new URL(str).openConnection();
        xv1.d(uRLConnectionOpenConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
        HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
        httpURLConnection.setRequestMethod("POST");
        httpURLConnection.setDoOutput(true);
        httpURLConnection.setConnectTimeout(5000);
        httpURLConnection.setReadTimeout(5000);
        httpURLConnection.setRequestProperty("SOAPAction", cd2.B("\"", str2, "#", str3, "\""));
        httpURLConnection.setRequestProperty("Content-Type", "text/xml; charset=utf-8");
        httpURLConnection.setRequestProperty("User-Agent", "ClipBox/1.0");
        httpURLConnection.setRequestProperty("Connection", "close");
        OutputStream outputStream = httpURLConnection.getOutputStream();
        Charset charset = StandardCharsets.UTF_8;
        xv1.e(charset, "UTF_8");
        byte[] bytes = strE.getBytes(charset);
        xv1.e(bytes, "getBytes(...)");
        outputStream.write(bytes);
        int responseCode = httpURLConnection.getResponseCode();
        try {
            InputStream errorStream = (200 > responseCode || responseCode >= 300) ? httpURLConnection.getErrorStream() : httpURLConnection.getInputStream();
            if (errorStream != null) {
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(errorStream, u80.a), 8192);
                try {
                    objA = x86.c(bufferedReader);
                    bufferedReader.close();
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        s66.a(bufferedReader, th);
                        throw th2;
                    }
                }
            } else {
                objA = null;
            }
        } catch (Throwable th3) {
            objA = o56.a(th3);
        }
        if (objA instanceof dm3) {
            objA = null;
        }
        String str5 = (String) objA;
        try {
            httpURLConnection.disconnect();
        } catch (Throwable th4) {
            o56.a(th4);
        }
        if (200 > responseCode || responseCode >= 300) {
            return null;
        }
        return str5;
    }

    public static final void i(ArrayList arrayList, MulticastSocket multicastSocket) {
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            DatagramPacket datagramPacket = (DatagramPacket) obj;
            for (int i2 = 0; i2 < 2; i2++) {
                try {
                    multicastSocket.send(datagramPacket);
                } catch (Throwable th) {
                    o56.a(th);
                }
            }
        }
    }

    public static String j(String str, String str2) {
        String str3;
        String strB = cd2.B("<", str2, ">(.*?)</", str2, ">");
        ni3 ni3Var = ni3.IGNORE_CASE;
        xv1.f(strB, "pattern");
        Pattern patternCompile = Pattern.compile(strB, hl0.y(32));
        xv1.e(patternCompile, "compile(...)");
        b92 b92VarD = t00.d(patternCompile, str, "matcher(...)", 0, str);
        if (b92VarD == null || (str3 = (String) ((z82) b92VarD.a()).get(1)) == null) {
            return null;
        }
        return c24.p0(str3).toString();
    }

    public static boolean k(int i, int i2, String str) {
        try {
            Socket socket = new Socket();
            try {
                socket.connect(new InetSocketAddress(str, i), i2);
                socket.close();
                return true;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    s66.a(socket, th);
                    throw th2;
                }
            }
        } catch (Exception unused) {
            return false;
        }
    }

    public static String l(vw0 vw0Var) {
        Object objA;
        try {
            objA = h(vw0Var.c, "urn:schemas-upnp-org:service:AVTransport:1", "GetTransportInfo", "<u:GetTransportInfo xmlns:u=\"urn:schemas-upnp-org:service:AVTransport:1\"><InstanceID>0</InstanceID></u:GetTransportInfo>");
        } catch (Throwable th) {
            objA = o56.a(th);
        }
        if (objA instanceof dm3) {
            objA = null;
        }
        String str = (String) objA;
        if (str != null) {
            return j(str, "CurrentTransportState");
        }
        return null;
    }
}
