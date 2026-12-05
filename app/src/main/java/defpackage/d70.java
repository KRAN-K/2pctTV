package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.telephony.TelephonyManager;
import android.util.SparseArray;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Locale;
import java.util.TimeZone;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class d70 implements nk4 {
    public final ze1 a;
    public final ConnectivityManager b;
    public final Context c;
    public final URL d;
    public final xb0 e;
    public final xb0 f;
    public final int g;

    public d70(Context context, xb0 xb0Var, xb0 xb0Var2) {
        dy1 dy1Var = new dy1();
        df6.T.configure(dy1Var);
        dy1Var.U = true;
        this.a = new ze1(dy1Var, 5);
        this.c = context;
        this.b = (ConnectivityManager) context.getSystemService("connectivity");
        this.d = b(xy.c);
        this.e = xb0Var2;
        this.f = xb0Var;
        this.g = 130000;
    }

    public static URL b(String str) {
        try {
            return new URL(str);
        } catch (MalformedURLException e) {
            throw new IllegalArgumentException(t00.z("Invalid url: ", str), e);
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x00af  */
    /* JADX WARN: Code duplicated, block: B:30:0x010a  */
    public final vl a(vl vlVar) {
        int type;
        int subtype;
        HashMap map;
        NetworkInfo activeNetworkInfo = this.b.getActiveNetworkInfo();
        jl2 jl2VarC = vlVar.c();
        int i = Build.VERSION.SDK_INT;
        HashMap map2 = (HashMap) jl2VarC.f;
        if (map2 == null) {
            throw new IllegalStateException("Property \"autoMetadata\" has not been set");
        }
        map2.put("sdk-version", String.valueOf(i));
        jl2VarC.a("model", Build.MODEL);
        jl2VarC.a("hardware", Build.HARDWARE);
        jl2VarC.a("device", Build.DEVICE);
        jl2VarC.a("product", Build.PRODUCT);
        jl2VarC.a("os-uild", Build.ID);
        jl2VarC.a("manufacturer", Build.MANUFACTURER);
        jl2VarC.a("fingerprint", Build.FINGERPRINT);
        Calendar.getInstance();
        long offset = TimeZone.getDefault().getOffset(Calendar.getInstance().getTimeInMillis()) / 1000;
        HashMap map3 = (HashMap) jl2VarC.f;
        if (map3 == null) {
            throw new IllegalStateException("Property \"autoMetadata\" has not been set");
        }
        map3.put("tz-offset", String.valueOf(offset));
        int i2 = -1;
        if (activeNetworkInfo == null) {
            SparseArray sparseArray = gq2.R;
            type = -1;
        } else {
            type = activeNetworkInfo.getType();
        }
        HashMap map4 = (HashMap) jl2VarC.f;
        if (map4 == null) {
            throw new IllegalStateException("Property \"autoMetadata\" has not been set");
        }
        map4.put("net-type", String.valueOf(type));
        if (activeNetworkInfo != null) {
            subtype = activeNetworkInfo.getSubtype();
            if (subtype == -1) {
                SparseArray sparseArray2 = fq2.R;
                subtype = 100;
            } else if (((fq2) fq2.R.get(subtype)) == null) {
            }
            map = (HashMap) jl2VarC.f;
            if (map != null) {
                throw new IllegalStateException("Property \"autoMetadata\" has not been set");
            }
            map.put("mobile-subtype", String.valueOf(subtype));
            jl2VarC.a("country", Locale.getDefault().getCountry());
            jl2VarC.a("locale", Locale.getDefault().getLanguage());
            Context context = this.c;
            jl2VarC.a("mcc_mnc", ((TelephonyManager) context.getSystemService("phone")).getSimOperator());
            try {
                i2 = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode;
            } catch (PackageManager.NameNotFoundException e) {
                gj5.b("CctTransportBackend", "Unable to find version code for package", e);
            }
            jl2VarC.a("application_build", Integer.toString(i2));
            return jl2VarC.e();
        }
        SparseArray sparseArray3 = fq2.R;
        subtype = 0;
        map = (HashMap) jl2VarC.f;
        if (map != null) {
            throw new IllegalStateException("Property \"autoMetadata\" has not been set");
        }
        map.put("mobile-subtype", String.valueOf(subtype));
        jl2VarC.a("country", Locale.getDefault().getCountry());
        jl2VarC.a("locale", Locale.getDefault().getLanguage());
        Context context2 = this.c;
        jl2VarC.a("mcc_mnc", ((TelephonyManager) context2.getSystemService("phone")).getSimOperator());
        i2 = context2.getPackageManager().getPackageInfo(context2.getPackageName(), 0).versionCode;
        jl2VarC.a("application_build", Integer.toString(i2));
        return jl2VarC.e();
    }
}
