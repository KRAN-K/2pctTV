package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.os.Build;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import org.clipbox.player.R;
import org.clipbox.player.ui.VpnActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class zc6 {
    public static void a(String str) {
        if (str.length() <= 0) {
            throw new IllegalArgumentException("name is empty");
        }
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if ('!' > cCharAt || cCharAt >= 127) {
                throw new IllegalArgumentException(kw4.h("Unexpected char %#04x at %d in header name: %s", Integer.valueOf(cCharAt), Integer.valueOf(i), str).toString());
            }
        }
    }

    public static void b(String str, String str2) {
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (cCharAt != '\t' && (' ' > cCharAt || cCharAt >= 127)) {
                StringBuilder sb = new StringBuilder();
                sb.append(kw4.h("Unexpected char %#04x at %d in %s value", Integer.valueOf(cCharAt), Integer.valueOf(i), str2));
                sb.append(kw4.p(str2) ? "" : ": ".concat(str));
                throw new IllegalArgumentException(sb.toString().toString());
            }
        }
    }

    public static void c(boolean z) {
        new Thread(new y7(cd2.B("ClipBox/1.6.3.2 (Linux; Android ", Build.VERSION.RELEASE, "; ", z ? "TV" : "Mobile", ")"), 4)).start();
    }

    public static String d(Context context, String str) {
        String displayCountry = new Locale("", str).getDisplayCountry(context.getResources().getConfiguration().getLocales().get(0));
        return c24.J(displayCountry) ? str : displayCountry;
    }

    public static String e(zc zcVar, p25 p25Var) {
        String string;
        int iOrdinal = p25Var.a.ordinal();
        if (iOrdinal == 0) {
            String string2 = zcVar.getString(R.string.vpn_detail_off);
            xv1.e(string2, "getString(...)");
            return string2;
        }
        if (iOrdinal == 1) {
            String string3 = zcVar.getString(R.string.vpn_detail_zoog);
            xv1.e(string3, "getString(...)");
            return string3;
        }
        if (iOrdinal != 2) {
            if (iOrdinal != 3) {
                throw new ke0();
            }
            String string4 = zcVar.getString(R.string.vpn_detail_on);
            xv1.e(string4, "getString(...)");
            return string4;
        }
        String str = p25Var.b;
        if (str == null || (string = zcVar.getString(R.string.vpn_detail_other_fmt, str)) == null) {
            string = zcVar.getString(R.string.vpn_detail_other);
        }
        xv1.c(string);
        return string;
    }

    public static String f(String str) {
        ArrayList arrayList = new ArrayList(str.length());
        for (int i = 0; i < str.length(); i++) {
            char[] chars = Character.toChars(str.charAt(i) - 3675);
            xv1.e(chars, "toChars(...)");
            arrayList.add(new String(chars));
        }
        return ic0.a0(arrayList, "", null, null, null, 62);
    }

    public static sk1 g(String... strArr) {
        if (strArr.length % 2 != 0) {
            throw new IllegalArgumentException("Expected alternating header names and values");
        }
        String[] strArr2 = (String[]) strArr.clone();
        int length = strArr2.length;
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            String str = strArr2[i2];
            if (str == null) {
                throw new IllegalArgumentException("Headers cannot be null");
            }
            strArr2[i2] = c24.p0(str).toString();
        }
        int iB = a36.b(0, strArr2.length - 1, 2);
        if (iB >= 0) {
            while (true) {
                String str2 = strArr2[i];
                String str3 = strArr2[i + 1];
                a(str2);
                b(str3, str2);
                if (i == iB) {
                    break;
                }
                i += 2;
            }
        }
        return new sk1(strArr2);
    }

    public static String h(zc zcVar, p25 p25Var) {
        int i;
        int iOrdinal = p25Var.a.ordinal();
        if (iOrdinal == 0) {
            i = R.string.vpn_row_off;
        } else if (iOrdinal == 1) {
            i = R.string.vpn_row_zoog;
        } else if (iOrdinal == 2) {
            i = R.string.vpn_row_other;
        } else {
            if (iOrdinal != 3) {
                throw new ke0();
            }
            i = R.string.vpn_row_on;
        }
        String string = zcVar.getString(i);
        xv1.e(string, "getString(...)");
        return string;
    }

    /* JADX WARN: Code duplicated, block: B:112:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:39:0x0080  */
    /* JADX WARN: Code duplicated, block: B:67:0x00ce  */
    public static p25 i(Context context) {
        Object objA;
        boolean zBooleanValue;
        Object objA2;
        Object objA3;
        Object obj;
        NetworkInfo networkInfo;
        String extraInfo;
        Network activeNetwork;
        xv1.f(context, "ctx");
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService(ConnectivityManager.class);
            if (connectivityManager == null || (activeNetwork = connectivityManager.getActiveNetwork()) == null) {
                zBooleanValue = false;
            } else {
                NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork);
                objA = Boolean.valueOf(networkCapabilities != null && networkCapabilities.hasTransport(4));
                Object obj2 = Boolean.FALSE;
                if (objA instanceof dm3) {
                    objA = obj2;
                }
                zBooleanValue = ((Boolean) objA).booleanValue();
            }
        } catch (Throwable th) {
            objA = o56.a(th);
        }
        if (!zBooleanValue) {
            return new p25(o25.R);
        }
        PackageManager packageManager = context.getPackageManager();
        try {
            Object systemService = context.getSystemService((Class<Object>) ConnectivityManager.class);
            xv1.c(systemService);
            ConnectivityManager connectivityManager2 = (ConnectivityManager) systemService;
            Network[] allNetworks = connectivityManager2.getAllNetworks();
            xv1.e(allNetworks, "getAllNetworks(...)");
            int length = allNetworks.length;
            int i = 0;
            while (true) {
                if (i < length) {
                    Network network = allNetworks[i];
                    NetworkCapabilities networkCapabilities2 = connectivityManager2.getNetworkCapabilities(network);
                    if (!(networkCapabilities2 != null && networkCapabilities2.hasTransport(4)) || (networkInfo = connectivityManager2.getNetworkInfo(network)) == null || (extraInfo = networkInfo.getExtraInfo()) == null) {
                        objA2 = null;
                    } else {
                        if (!k24.u(extraInfo, "VPN:", false)) {
                            extraInfo = null;
                        }
                        if (extraInfo != null) {
                            objA2 = c24.p0(c24.f0(extraInfo, "VPN:", extraInfo)).toString();
                        } else {
                            objA2 = null;
                        }
                    }
                    if (objA2 != null) {
                        break;
                    }
                    i++;
                } else {
                    objA2 = null;
                    break;
                }
            }
        } catch (Throwable th2) {
            objA2 = o56.a(th2);
        }
        if (objA2 instanceof dm3) {
            objA2 = null;
        }
        String str = (String) objA2;
        if (str == null) {
            str = null;
        } else {
            if (!((c24.J(str) || str.equals(context.getPackageName())) ? false : true)) {
                str = null;
            }
        }
        if (str != null) {
            return str.equals("com.zoogvpn.android") ? new p25(o25.S) : new p25(o25.T, j(packageManager, str));
        }
        try {
            List<ResolveInfo> listQueryIntentServices = packageManager.queryIntentServices(new Intent("android.net.VpnService"), 0);
            xv1.e(listQueryIntentServices, "queryIntentServices(...)");
            ArrayList arrayList = new ArrayList(kc0.B(listQueryIntentServices, 10));
            Iterator<T> it = listQueryIntentServices.iterator();
            while (it.hasNext()) {
                arrayList.add(((ResolveInfo) it.next()).serviceInfo.applicationInfo);
            }
            ArrayList arrayList2 = new ArrayList();
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj3 = arrayList.get(i2);
                i2++;
                if ((((ApplicationInfo) obj3).flags & 129) == 0) {
                    arrayList2.add(obj3);
                }
            }
            ArrayList arrayList3 = new ArrayList(kc0.B(arrayList2, 10));
            int size2 = arrayList2.size();
            int i3 = 0;
            while (i3 < size2) {
                Object obj4 = arrayList2.get(i3);
                i3++;
                arrayList3.add(((ApplicationInfo) obj4).packageName);
            }
            ArrayList arrayList4 = new ArrayList();
            int size3 = arrayList3.size();
            int i4 = 0;
            while (i4 < size3) {
                Object obj5 = arrayList3.get(i4);
                i4++;
                if (!xv1.a((String) obj5, context.getPackageName())) {
                    arrayList4.add(obj5);
                }
            }
            objA3 = ic0.B0(arrayList4);
        } catch (Throwable th3) {
            objA3 = o56.a(th3);
        }
        if (objA3 instanceof dm3) {
            objA3 = n21.R;
        }
        Set set = (Set) objA3;
        if (set.contains("com.zoogvpn.android") || k(context) != null) {
            return set.equals(cu3.h("com.zoogvpn.android")) ? new p25(o25.S) : new p25(o25.U);
        }
        o25 o25Var = o25.T;
        if (set instanceof List) {
            List list = (List) set;
            if (list.size() == 1) {
                obj = list.get(0);
            } else {
                obj = null;
            }
        } else {
            Iterator it2 = set.iterator();
            if (it2.hasNext()) {
                Object next = it2.next();
                if (it2.hasNext()) {
                    obj = null;
                } else {
                    obj = next;
                }
            } else {
                obj = null;
            }
        }
        String str2 = (String) obj;
        return new p25(o25Var, str2 != null ? j(packageManager, str2) : null);
    }

    public static final String j(PackageManager packageManager, String str) {
        Object objA;
        f74 f74Var = VpnActivity.u0;
        try {
            objA = packageManager.getApplicationLabel(packageManager.getApplicationInfo(str, 0)).toString();
        } catch (Throwable th) {
            objA = o56.a(th);
        }
        if (objA instanceof dm3) {
            objA = null;
        }
        String str2 = (String) objA;
        if (str2 == null || c24.J(str2)) {
            return null;
        }
        return str2;
    }

    public static Intent k(Context context) {
        Object objA;
        xv1.f(context, "ctx");
        try {
            objA = context.getPackageManager().getLaunchIntentForPackage("com.zoogvpn.android");
            if (objA == null) {
                objA = context.getPackageManager().getLeanbackLaunchIntentForPackage("com.zoogvpn.android");
            }
        } catch (Throwable th) {
            objA = o56.a(th);
        }
        if (objA instanceof dm3) {
            objA = null;
        }
        return (Intent) objA;
    }
}
