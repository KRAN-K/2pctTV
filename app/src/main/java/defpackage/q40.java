package defpackage;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import java.io.File;
import java.security.KeyStore;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public abstract class q40 {
    public static final Set a = cu3.i("com.emanuelef.remote_capture", "com.egorovandreyrm.pcapremote", "jp.co.taosoftware.android.packetcapture", "app.greyshirts.sslcapture", "com.minhui.networkcapture", "com.minhui.networkcapture.pro", "com.guoshi.httpcanary", "com.guoshi.httpcanary.premium", "com.httpcanary.pro", "com.reqable.android", "tech.httptoolkit.android.v1", "com.evbadroid.proxymon", "com.evbadroid.wicap", "com.evbadroid.nsniff", "org.proxydroid", "com.packetcapture.sniffer", "com.bitsmedia.android.packetcapture");
    public static final List b = jc0.v("pcap", "packet capture", "packet sniffer", "network sniffer", "http canary", "httpcanary", "http toolkit", "httptoolkit", "reqable", "mitmproxy", "mitm proxy", "proxyman", "proxymon", "ssl capture", "tls capture", "traffic capture", "packet monitor");
    public static final Set c = cu3.i("com.topjohnwu.magisk", "io.github.huskydg.magisk", "de.robv.android.xposed.installer", "org.lsposed.manager", "io.github.lsposed.manager", "org.meowcat.edxposed.manager", "com.saurik.substrate", "eu.chainfire.supersu", "com.koushikdutta.superuser", "com.noshufou.android.su", "me.weishu.kernelsu");
    public static final List d = jc0.v("/system/bin/su", "/system/xbin/su", "/sbin/su", "/su/bin/su", "/system/bin/magisk", "/data/adb/magisk", "/data/adb/ksu", "/system/app/Superuser.apk");
    public static volatile List e;

    public static List a(Context context) {
        boolean z;
        Object objA;
        Object objA2;
        PackageManager packageManager = context.getPackageManager();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = a.iterator();
        while (true) {
            z = false;
            if (!it.hasNext()) {
                break;
            }
            String str = (String) it.next();
            try {
                ApplicationInfo applicationInfo = packageManager.getApplicationInfo(str, 0);
                xv1.e(applicationInfo, "getApplicationInfo(...)");
                linkedHashMap.put(str, new o40(b(packageManager, applicationInfo, str), str));
            } catch (Throwable th) {
                o56.a(th);
            }
        }
        try {
            for (ApplicationInfo applicationInfo2 : packageManager.getInstalledApplications(0)) {
                if (!linkedHashMap.containsKey(applicationInfo2.packageName) && !xv1.a(applicationInfo2.packageName, context.getPackageName()) && (applicationInfo2.flags & 1) == 0) {
                    String str2 = applicationInfo2.packageName;
                    xv1.e(str2, "packageName");
                    String lowerCase = b(packageManager, applicationInfo2, str2).toLowerCase(Locale.ROOT);
                    xv1.e(lowerCase, "toLowerCase(...)");
                    List list = b;
                    if (list == null || !list.isEmpty()) {
                        Iterator it2 = list.iterator();
                        while (it2.hasNext()) {
                            if (c24.w(lowerCase, (String) it2.next(), false)) {
                                String str3 = applicationInfo2.packageName;
                                xv1.e(str3, "packageName");
                                String str4 = applicationInfo2.packageName;
                                xv1.e(str4, "packageName");
                                String strB = b(packageManager, applicationInfo2, str4);
                                String str5 = applicationInfo2.packageName;
                                xv1.e(str5, "packageName");
                                linkedHashMap.put(str3, new o40(strB, str5));
                                break;
                            }
                        }
                    }
                }
            }
        } catch (Throwable th2) {
            o56.a(th2);
        }
        for (String str6 : c) {
            if (!linkedHashMap.containsKey(str6)) {
                try {
                    ApplicationInfo applicationInfo3 = packageManager.getApplicationInfo(str6, 0);
                    xv1.e(applicationInfo3, "getApplicationInfo(...)");
                    linkedHashMap.put(str6, new o40(b(packageManager, applicationInfo3, str6), str6, p40.ROOT));
                } catch (Throwable th3) {
                    o56.a(th3);
                }
            }
        }
        for (String str7 : d) {
            try {
                objA2 = Boolean.valueOf(new File(str7).exists());
            } catch (Throwable th4) {
                objA2 = o56.a(th4);
            }
            Object obj = Boolean.FALSE;
            if (objA2 instanceof dm3) {
                objA2 = obj;
            }
            if (((Boolean) objA2).booleanValue()) {
                linkedHashMap.put(str7, new o40("Root access", str7, p40.ROOT));
                break;
            }
        }
        try {
            KeyStore keyStore = KeyStore.getInstance("AndroidCAStore");
            keyStore.load(null, null);
            Enumeration<String> enumerationAliases = keyStore.aliases();
            while (enumerationAliases.hasMoreElements()) {
                String strNextElement = enumerationAliases.nextElement();
                xv1.e(strNextElement, "nextElement(...)");
                if (k24.u(strNextElement, "user:", false)) {
                    z = true;
                    break;
                }
            }
            objA = Boolean.valueOf(z);
        } catch (Throwable th5) {
            objA = o56.a(th5);
        }
        Object obj2 = Boolean.FALSE;
        if (objA instanceof dm3) {
            objA = obj2;
        }
        if (((Boolean) objA).booleanValue()) {
            linkedHashMap.put("user-ca", new o40("A user-installed certificate", "user-ca", p40.USER_CA));
        }
        if (!linkedHashMap.isEmpty()) {
            Collection collectionValues = linkedHashMap.values();
            xv1.e(collectionValues, "<get-values>(...)");
            Collection<o40> collection = collectionValues;
            ArrayList arrayList = new ArrayList(kc0.B(collection, 10));
            for (o40 o40Var : collection) {
                arrayList.add(new qw2(o40Var.c, o40Var.b));
            }
            arrayList.toString();
        }
        Collection collectionValues2 = linkedHashMap.values();
        xv1.e(collectionValues2, "<get-values>(...)");
        return ic0.w0(collectionValues2);
    }

    public static String b(PackageManager packageManager, ApplicationInfo applicationInfo, String str) {
        Object objA;
        try {
            objA = packageManager.getApplicationLabel(applicationInfo).toString();
        } catch (Throwable th) {
            objA = o56.a(th);
        }
        if (objA instanceof dm3) {
            objA = null;
        }
        String str2 = (String) objA;
        if (str2 == null) {
            return str;
        }
        String str3 = c24.J(str2) ? null : str2;
        return str3 == null ? str : str3;
    }
}
