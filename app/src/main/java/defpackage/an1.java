package defpackage;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public abstract class an1 {
    public static final mi3 a = new mi3("([\\d:.,]+)\\s*-->\\s*([\\d:.,]+)");
    public static final mi3 b = new mi3("X-TIMESTAMP-MAP=.*?MPEGTS:(\\d+).*?LOCAL:([\\d:.]+)");
    public static final ye1 c = new ye1(8, 0.75f, true, 1);

    public static String a(String str, String str2) {
        String str3;
        String strConcat = str2.concat("=\"([^\"]*)\"");
        xv1.f(strConcat, "pattern");
        Pattern patternCompile = Pattern.compile(strConcat);
        xv1.e(patternCompile, "compile(...)");
        Matcher matcher = patternCompile.matcher(str);
        xv1.e(matcher, "matcher(...)");
        b92 b92VarA = b56.a(matcher, 0, str);
        if (b92VarA != null && (str3 = (String) ((z82) b92VarA.a()).get(1)) != null) {
            return str3;
        }
        String strConcat2 = str2.concat("=([^,\"]+)");
        xv1.f(strConcat2, "pattern");
        Pattern patternCompile2 = Pattern.compile(strConcat2);
        xv1.e(patternCompile2, "compile(...)");
        Matcher matcher2 = patternCompile2.matcher(str);
        xv1.e(matcher2, "matcher(...)");
        b92 b92VarA2 = b56.a(matcher2, 0, str);
        if (b92VarA2 != null) {
            return (String) ((z82) b92VarA2.a()).get(1);
        }
        return null;
    }

    public static String b(String str, Map map) {
        HttpURLConnection httpURLConnection;
        String strA = null;
        try {
            try {
                URLConnection uRLConnectionOpenConnection = new URL(str).openConnection();
                xv1.d(uRLConnectionOpenConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
                httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
                try {
                    for (Map.Entry entry : map.entrySet()) {
                        httpURLConnection.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
                    }
                    httpURLConnection.setConnectTimeout(8000);
                    httpURLConnection.setReadTimeout(8000);
                    int responseCode = httpURLConnection.getResponseCode();
                    if (200 <= responseCode && responseCode < 300) {
                        Object obj = l34.a;
                        InputStream inputStream = httpURLConnection.getInputStream();
                        xv1.e(inputStream, "getInputStream(...)");
                        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, u80.a), 8192);
                        try {
                            String strC = x86.c(bufferedReader);
                            bufferedReader.close();
                            strA = l34.a(strC);
                        } catch (Throwable th) {
                            try {
                                throw th;
                            } catch (Throwable th2) {
                                s66.a(bufferedReader, th);
                                throw th2;
                            }
                        }
                    }
                } catch (Throwable unused) {
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                    }
                    return strA;
                }
            } catch (Throwable unused2) {
                httpURLConnection = null;
            }
            httpURLConnection.disconnect();
        } catch (Throwable th3) {
            o56.a(th3);
        }
        return strA;
    }

    public static List c(String str, Map map) {
        List list;
        xv1.f(str, "playlistUrl");
        xv1.f(map, "headers");
        ye1 ye1Var = c;
        synchronized (ye1Var) {
            list = (List) ye1Var.get(str);
        }
        if (list != null) {
            return list;
        }
        List list2 = j21.R;
        String strB = b(str, map);
        if (strB != null) {
            ArrayList arrayListE = e(strB, str);
            if (arrayListE.isEmpty()) {
                arrayListE = null;
            }
            if (arrayListE != null) {
                list2 = arrayListE;
            } else if (c24.w(strB, "#EXTINF", false)) {
                String strE0 = c24.e0(str, '?', "");
                String strJ0 = c24.j0(str, '?');
                String strK0 = c24.k0(strJ0, '/', strJ0);
                String strK1 = c24.k0(strK0, '/', strK0);
                List listV = jc0.v(d(strE0, strK1.concat("/playlist.m3u8")), d(strE0, strK1.concat("/master.m3u8")), d(strE0, strK1.concat("/index.m3u8")), d(strE0, strK0.concat("/playlist.m3u8")), d(strE0, strK0.concat("/master.m3u8")));
                ArrayList arrayList = new ArrayList();
                for (Object obj : listV) {
                    if (!xv1.a((String) obj, str)) {
                        arrayList.add(obj);
                    }
                }
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj2 = arrayList.get(i);
                    i++;
                    String str2 = (String) obj2;
                    String strB2 = b(str2, map);
                    if (strB2 != null && c24.w(strB2, "#EXT-X-STREAM-INF", false)) {
                        ArrayList arrayListE2 = e(strB2, str2);
                        if (arrayListE2.isEmpty()) {
                            arrayListE2 = null;
                        }
                        if (arrayListE2 != null) {
                            list2 = arrayListE2;
                            break;
                        }
                    }
                }
            }
        }
        ye1 ye1Var2 = c;
        synchronized (ye1Var2) {
            ye1Var2.put(str, list2);
        }
        return list2;
    }

    public static final String d(String str, String str2) {
        return str.length() == 0 ? str2 : sc0.f(str2, "?", str);
    }

    public static ArrayList e(String str, String str2) {
        int i;
        String strA;
        ArrayList arrayList = new ArrayList();
        xj4 xj4VarM = c24.M(str);
        Iterator it = xj4VarM.a.iterator();
        while (true) {
            i = 0;
            if (!it.hasNext()) {
                break;
            }
            String str3 = (String) xj4VarM.b.invoke(it.next());
            if (k24.u(str3, "#EXT-X-MEDIA:", false) && c24.w(str3, "TYPE=SUBTITLES", false) && (strA = a(str3, "URI")) != null) {
                String strA2 = a(str3, "LANGUAGE");
                if (strA2 == null) {
                    strA2 = "";
                }
                String strA3 = a(str3, "NAME");
                if (strA3 == null) {
                    strA3 = strA2;
                }
                String lowerCase = strA2.toLowerCase(Locale.ROOT);
                xv1.e(lowerCase, "toLowerCase(...)");
                arrayList.add(new xm1(lowerCase, strA3, f(str2, strA)));
            }
        }
        if (!arrayList.isEmpty()) {
            ArrayList arrayList2 = new ArrayList(kc0.B(arrayList, 10));
            int size = arrayList.size();
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                arrayList2.add(((xm1) obj).a);
            }
            arrayList2.toString();
        }
        return arrayList;
    }

    public static String f(String str, String str2) {
        Object objA;
        try {
            objA = new URL(new URL(str), str2).toString();
        } catch (Throwable th) {
            objA = o56.a(th);
        }
        Object obj = str2;
        if (!(objA instanceof dm3)) {
            obj = objA;
        }
        return (String) obj;
    }
}
