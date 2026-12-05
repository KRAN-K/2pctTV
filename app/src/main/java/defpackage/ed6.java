package defpackage;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.LinkAddress;
import android.net.LinkProperties;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.webkit.WebView;
import com.google.mlkit.nl.translate.TranslateLanguage;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.Inet4Address;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.net.URL;
import java.util.Arrays;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class ed6 {
    public static InvocationHandler a() {
        ClassLoader classLoader;
        if (Build.VERSION.SDK_INT >= 28) {
            classLoader = WebView.getWebViewClassLoader();
        } else {
            try {
                Method declaredMethod = WebView.class.getDeclaredMethod("getFactory", null);
                declaredMethod.setAccessible(true);
                classLoader = declaredMethod.invoke(null, null).getClass().getClassLoader();
            } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException e) {
                throw new RuntimeException(e);
            }
        }
        return (InvocationHandler) Class.forName("org.chromium.support_lib_glue.SupportLibReflectionUtil", false, classLoader).getDeclaredMethod("createWebViewProviderFactory", null).invoke(null, null);
    }

    public static String b(Context context) {
        WifiInfo connectionInfo;
        String hostAddress;
        String hostAddress2;
        xv1.f(context, "ctx");
        int ipAddress = 0;
        try {
            Object systemService = context.getSystemService("connectivity");
            xv1.d(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
            ConnectivityManager connectivityManager = (ConnectivityManager) systemService;
            LinkProperties linkProperties = connectivityManager.getLinkProperties(connectivityManager.getActiveNetwork());
            if (linkProperties != null) {
                Iterator<LinkAddress> it = linkProperties.getLinkAddresses().iterator();
                while (it.hasNext()) {
                    InetAddress address = it.next().getAddress();
                    if ((address instanceof Inet4Address) && !((Inet4Address) address).isLoopbackAddress() && (hostAddress2 = ((Inet4Address) address).getHostAddress()) != null && !hostAddress2.equals("127.0.0.1") && !k24.u(hostAddress2, "169.254", false) && !k24.m(hostAddress2, ".1", false)) {
                        return hostAddress2;
                    }
                }
            }
        } catch (Exception e) {
            e.getMessage();
        }
        try {
            Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
            while (networkInterfaces.hasMoreElements()) {
                NetworkInterface networkInterfaceNextElement = networkInterfaces.nextElement();
                if (!networkInterfaceNextElement.isLoopback() && networkInterfaceNextElement.isUp()) {
                    String name = networkInterfaceNextElement.getName();
                    xv1.e(name, "getName(...)");
                    String lowerCase = name.toLowerCase(Locale.ROOT);
                    xv1.e(lowerCase, "toLowerCase(...)");
                    if (k24.u(lowerCase, "wlan", false) || k24.u(lowerCase, "eth", false) || k24.u(lowerCase, "ap", false) || k24.u(lowerCase, "p2p", false) || k24.u(lowerCase, TranslateLanguage.ENGLISH, false) || k24.u(lowerCase, "wl", false)) {
                        Enumeration<InetAddress> inetAddresses = networkInterfaceNextElement.getInetAddresses();
                        while (inetAddresses.hasMoreElements()) {
                            InetAddress inetAddressNextElement = inetAddresses.nextElement();
                            if ((inetAddressNextElement instanceof Inet4Address) && (hostAddress = ((Inet4Address) inetAddressNextElement).getHostAddress()) != null && !hostAddress.equals("127.0.0.1") && !k24.u(hostAddress, "169.254", false)) {
                                networkInterfaceNextElement.getName();
                                return hostAddress;
                            }
                        }
                    }
                }
            }
        } catch (Exception e2) {
            sc0.r("Failed to get local IP via NetworkInterfaces: ", e2.getMessage(), "HlsProxyServer");
        }
        try {
            Object systemService2 = context.getApplicationContext().getSystemService("wifi");
            WifiManager wifiManager = systemService2 instanceof WifiManager ? (WifiManager) systemService2 : null;
            if (wifiManager != null && (connectionInfo = wifiManager.getConnectionInfo()) != null) {
                ipAddress = connectionInfo.getIpAddress();
            }
            if (ipAddress != 0) {
                return String.format(Locale.US, "%d.%d.%d.%d", Arrays.copyOf(new Object[]{Integer.valueOf(ipAddress & 255), Integer.valueOf((ipAddress >> 8) & 255), Integer.valueOf((ipAddress >> 16) & 255), Integer.valueOf((ipAddress >> 24) & 255)}, 4));
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:171:0x0335  */
    /* JADX WARN: Code duplicated, block: B:180:0x0351  */
    /* JADX WARN: Code duplicated, block: B:57:0x0121  */
    /* JADX WARN: Code duplicated, block: B:61:0x012b  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r11v11 */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v21 */
    /* JADX WARN: Type inference failed for: r11v22 */
    /* JADX WARN: Type inference failed for: r11v23 */
    /* JADX WARN: Type inference failed for: r11v24 */
    /* JADX WARN: Type inference failed for: r11v25 */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r11v5, types: [java.util.Iterator] */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r13v0 */
    /* JADX WARN: Type inference failed for: r13v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r13v15 */
    /* JADX WARN: Type inference failed for: r13v16 */
    /* JADX WARN: Type inference failed for: r13v17 */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v3 */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r13v6 */
    /* JADX WARN: Type inference failed for: r18v1, types: [byte[], java.lang.Long, java.lang.String] */
    /* JADX WARN: Type inference failed for: r18v11 */
    /* JADX WARN: Type inference failed for: r18v13 */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.lang.String] */
    public static String c(Context context, String str, Map map) {
        String strF;
        boolean z;
        ?? r18;
        ?? r13;
        ?? r11;
        String strB;
        String str2;
        Throwable th;
        boolean z2;
        String strF2;
        String strL;
        rx rxVarN;
        Integer numK;
        Object objA;
        Boolean bool;
        boolean z3;
        Object obj;
        boolean zBooleanValue;
        String strF3;
        xv1.f(str, "mediaUrl");
        xv1.f(map, "headers");
        rm1 rm1Var = rm1.h;
        if (rm1Var != null && rm1Var.isAlive() && xv1.a(rm1Var.a, str)) {
            rm1Var.b = map;
            rm1 rm1Var2 = rm1.h;
            return rm1.i;
        }
        d();
        rm1.w = j21.R;
        String strJ0 = c24.j0(c24.g0(str, '/'), '?');
        b92 b92VarA = b56.a(t00.x("(?i)s?(\\d{3,4})p", "compile(...)", strJ0, "matcher(...)"), 0, strJ0);
        ?? r14 = 200;
        String str3 = "";
        if (b92VarA == null || (numK = j24.k((String) ((z82) b92VarA.a()).get(1))) == null || numK.intValue() <= 1080) {
            strF = str;
        } else {
            String strK0 = c24.k0(str, '/', "");
            String strE0 = c24.e0(str, '?', "");
            String strConcat = strE0.length() == 0 ? "" : "?".concat(strE0);
            if (strK0.length() > 0) {
                strF = sc0.f(strK0, "/master.m3u8", strConcat);
                try {
                    ck3 ck3Var = new ck3();
                    ck3Var.h(strF);
                    for (Map.Entry entry : map.entrySet()) {
                        ck3Var.d((String) entry.getKey(), (String) entry.getValue());
                    }
                    ConcurrentHashMap concurrentHashMap = v04.a;
                    ul3 ul3VarG = v04.c().b(ck3Var.b()).g();
                    try {
                        int i = ul3VarG.U;
                        if (200 > i || i >= 300 || (strF3 = v04.f(ul3VarG.X)) == null) {
                            ul3VarG.close();
                            zBooleanValue = false;
                            if (!zBooleanValue) {
                                strF = str;
                            }
                        } else {
                            boolean z4 = c24.w(strF3, "#EXTM3U", false) && c24.w(strF3, "#EXT-X-STREAM-INF", false);
                            ul3VarG.close();
                            objA = Boolean.valueOf(z4);
                            bool = Boolean.FALSE;
                            z3 = objA instanceof dm3;
                            obj = objA;
                            if (z3) {
                                obj = bool;
                            }
                            zBooleanValue = ((Boolean) obj).booleanValue();
                            if (!zBooleanValue) {
                                strF = str;
                            }
                        }
                    } catch (Throwable th2) {
                        try {
                            throw th2;
                        } catch (Throwable th3) {
                            s66.a(ul3VarG, th2);
                            throw th3;
                        }
                    }
                } catch (Throwable th4) {
                    objA = o56.a(th4);
                }
                objA = o56.a(th4);
                bool = Boolean.FALSE;
                z3 = objA instanceof dm3;
                obj = objA;
                if (z3) {
                    obj = bool;
                }
                zBooleanValue = ((Boolean) obj).booleanValue();
                if (!zBooleanValue) {
                    strF = str;
                }
            } else {
                strF = str;
            }
        }
        try {
            ck3 ck3Var2 = new ck3();
            ck3Var2.h(strF);
            ?? it = map.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry2 = (Map.Entry) it.next();
                z = false;
                z = false;
                try {
                    ck3Var2.d((String) entry2.getKey(), (String) entry2.getValue());
                } catch (Throwable th5) {
                    th = th5;
                    it = 0;
                    r14 = 0;
                    o56.a(th);
                    r11 = it;
                    r13 = r14;
                    r18 = z;
                    rm1.s = r11;
                    rm1.m = r13;
                    rm1 rm1Var3 = rm1.h;
                    try {
                        rm1.n = r18;
                        rm1.j = r18;
                        rm1.k = r18;
                        rm1.l = r18;
                        rm1.o = r18;
                        rm1 rm1Var4 = new rm1();
                        rm1Var4.a = strF;
                        rm1Var4.b = map;
                        rm1Var4.start(5000, false);
                        rm1.h = rm1Var4;
                        strB = b(context);
                        if (strB == null) {
                            strB = "127.0.0.1";
                        }
                        int listeningPort = rm1Var4.getListeningPort();
                        if (c24.w(str, ".mp4", false)) {
                            str2 = "mp4";
                        } else {
                            str2 = "mp4";
                        }
                        String str4 = "http://" + strB + ":" + listeningPort + "/stream." + str2;
                        rm1.i = str4;
                        return str4;
                    } catch (Exception e) {
                        sc0.r("Failed to start proxy: ", e.getMessage(), "HlsProxyServer");
                        return r18;
                    }
                }
            }
            try {
                z = false;
                r18 = 0;
                z = false;
                z = false;
                ConcurrentHashMap concurrentHashMap2 = v04.a;
                tt2 tt2VarA = v04.c().a();
                TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                tt2VarA.b(1500L, timeUnit);
                tt2VarA.e(1500L, timeUnit);
                ul3 ul3VarG2 = new ut2(tt2VarA).b(ck3Var2.b()).g();
                try {
                    int i2 = ul3VarG2.U;
                    if (!(200 <= i2 && i2 < 300) || (strF2 = v04.f(ul3VarG2.X)) == null) {
                        strF2 = "";
                    }
                    boolean zW = c24.w(strF2, "TYPE=AUDIO", false);
                    try {
                        boolean z5 = c24.w(strF2, "#EXT-X-MAP", false) || c24.w(strF2, ".m4s", false) || c24.w(strF2, ".mp4", false);
                        if (!z5) {
                            try {
                                if (c24.w(strF2, "#EXT-X-STREAM-INF", false)) {
                                    Pattern patternCompile = Pattern.compile("(?m)^(?!#).+$");
                                    xv1.e(patternCompile, "compile(...)");
                                    Matcher matcher = patternCompile.matcher(strF2);
                                    xv1.e(matcher, "matcher(...)");
                                    b92 b92VarA2 = b56.a(matcher, 0, strF2);
                                    if (b92VarA2 != null) {
                                        String string = c24.p0(b92VarA2.c()).toString();
                                        if (string.length() > 0) {
                                            if (!k24.u(string, "http", false)) {
                                                if (k24.u(string, "/", false)) {
                                                    URL url = new URL(strF);
                                                    string = url.getProtocol() + "://" + url.getAuthority() + string;
                                                } else {
                                                    string = c24.l0(strF, "/") + "/" + string;
                                                }
                                            }
                                            ck3 ck3Var3 = new ck3();
                                            ck3Var3.h(string);
                                            for (Map.Entry entry3 : map.entrySet()) {
                                                ck3Var3.d((String) entry3.getKey(), (String) entry3.getValue());
                                            }
                                            ConcurrentHashMap concurrentHashMap3 = v04.a;
                                            tt2 tt2VarA2 = v04.c().a();
                                            TimeUnit timeUnit2 = TimeUnit.MILLISECONDS;
                                            tt2VarA2.b(1500L, timeUnit2);
                                            tt2VarA2.e(1500L, timeUnit2);
                                            ul3 ul3VarG3 = new ut2(tt2VarA2).b(ck3Var3.b()).g();
                                            try {
                                                int i3 = ul3VarG3.U;
                                                if (200 <= i3 && i3 < 300) {
                                                    wl3 wl3Var = ul3VarG3.X;
                                                    if (wl3Var == null || (rxVarN = wl3Var.n()) == null) {
                                                        strL = null;
                                                    } else {
                                                        rxVarN.F(8192L);
                                                        strL = rxVarN.b().clone().L();
                                                    }
                                                    if (strL != null) {
                                                        str3 = strL;
                                                    }
                                                }
                                                boolean z6 = c24.w(str3, "#EXT-X-MAP", false) || c24.w(str3, ".m4s", false) || c24.w(str3, ".mp4", false);
                                                try {
                                                    ul3VarG3.close();
                                                    z5 = z6;
                                                } catch (Throwable th6) {
                                                    th = th6;
                                                    r14 = z6;
                                                    it = zW;
                                                    try {
                                                        throw th;
                                                    } catch (Throwable th7) {
                                                        s66.a(ul3VarG2, th);
                                                        throw th7;
                                                    }
                                                }
                                            } catch (Throwable th8) {
                                                try {
                                                    throw th8;
                                                } catch (Throwable th9) {
                                                    s66.a(ul3VarG3, th8);
                                                    throw th9;
                                                }
                                            }
                                        }
                                    }
                                }
                            } catch (Throwable th10) {
                                th = th10;
                                it = zW;
                                r14 = z5;
                            }
                        }
                        ul3VarG2.close();
                        r11 = zW;
                        r13 = z5;
                        rm1.s = r11;
                        rm1.m = r13;
                        rm1 rm1Var5 = rm1.h;
                        rm1.n = r18;
                        rm1.j = r18;
                        rm1.k = r18;
                        rm1.l = r18;
                        rm1.o = r18;
                        rm1 rm1Var6 = new rm1();
                        rm1Var6.a = strF;
                        rm1Var6.b = map;
                        rm1Var6.start(5000, false);
                        rm1.h = rm1Var6;
                        strB = b(context);
                        if (strB == null) {
                            strB = "127.0.0.1";
                        }
                        int listeningPort2 = rm1Var6.getListeningPort();
                        if (c24.w(str, ".mp4", false) || c24.w(str, ".mkv", false)) {
                            str2 = "mp4";
                        } else {
                            str2 = "m3u8";
                        }
                        String str5 = "http://" + strB + ":" + listeningPort2 + "/stream." + str2;
                        rm1.i = str5;
                        return str5;
                    } catch (Throwable th11) {
                        th = th11;
                        z2 = zW;
                        r14 = 0;
                        it = z2;
                        throw th;
                    }
                } catch (Throwable th12) {
                    th = th12;
                    z2 = false;
                }
            } catch (Throwable th13) {
                th = th13;
                o56.a(th);
                r11 = it;
                r13 = r14;
                r18 = z;
            }
        } catch (Throwable th14) {
            th = th14;
            z = false;
        }
    }

    public static void d() {
        try {
            rm1 rm1Var = rm1.h;
            if (rm1Var != null) {
                rm1Var.stop();
            }
        } catch (Exception unused) {
        }
        rm1.h = null;
        rm1.i = null;
    }
}
