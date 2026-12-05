package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Parcel;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.MenuItem;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicInteger;
import javax.crypto.Mac;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class yb4 implements gi4, pr, lj3, uu2, qu2, iu2, b66, x95, pt3, mu2 {
    public final /* synthetic */ int R;
    public Object S;

    public /* synthetic */ yb4(int i, boolean z) {
        this.R = i;
    }

    @Override // defpackage.pt3
    public /* bridge */ /* synthetic */ void B(at3 at3Var, boolean z) {
        nk6 nk6Var = new nk6(new ne1(4, 19));
        qc0 qc0Var = (qc0) this.S;
        qc0.z(qc0Var, nk6Var);
        pj6 pj6Var = (pj6) qc0Var.V;
        k26.h(pj6Var);
        pj6Var.a((y50) at3Var);
    }

    @Override // defpackage.pt3
    public void G(at3 at3Var, String str) {
        nk6 nk6Var = new nk6(new ne1(4, 19));
        qc0 qc0Var = (qc0) this.S;
        qc0.z(qc0Var, nk6Var);
        pj6 pj6Var = (pj6) qc0Var.V;
        k26.h(pj6Var);
        pj6Var.a((y50) at3Var);
        pj6 pj6Var2 = (pj6) qc0Var.V;
        k26.h(pj6Var2);
        String str2 = pj6Var2.k;
        if (str2 == null) {
            pj6Var2.k = str;
        } else {
            if (TextUtils.equals(str, str2)) {
                return;
            }
            pj6Var2.b(4);
        }
    }

    @Override // defpackage.pt3
    public void H(at3 at3Var) {
        y50 y50Var = (y50) at3Var;
        ne1 ne1Var = new ne1(2, 19);
        qc0 qc0Var = (qc0) this.S;
        ne1Var.U = Boolean.valueOf(((sc5) qc0Var.T).h == 2);
        qc0.z(qc0Var, new nk6(ne1Var));
        pj6 pj6Var = (pj6) qc0Var.V;
        k26.h(pj6Var);
        pj6Var.a(y50Var);
        y50Var.l = (f34) qc0Var.W;
    }

    @Override // defpackage.pt3
    public void L(at3 at3Var, String str) {
        nk6 nk6Var = new nk6(new ne1(7, 19));
        qc0 qc0Var = (qc0) this.S;
        qc0.z(qc0Var, nk6Var);
        pj6 pj6Var = (pj6) qc0Var.V;
        k26.h(pj6Var);
        pj6Var.a((y50) at3Var);
        pj6 pj6Var2 = (pj6) qc0Var.V;
        k26.h(pj6Var2);
        String str2 = pj6Var2.k;
        if (str2 == null) {
            pj6Var2.k = str;
        } else {
            if (TextUtils.equals(str, str2)) {
                return;
            }
            pj6Var2.b(4);
        }
    }

    @Override // defpackage.pt3
    public void Q(at3 at3Var, int i) {
        ne1 ne1Var = new ne1(6, 19);
        ne1Var.T = Integer.valueOf(i);
        nk6 nk6Var = new nk6(ne1Var);
        qc0 qc0Var = (qc0) this.S;
        qc0.z(qc0Var, nk6Var);
        pj6 pj6Var = (pj6) qc0Var.V;
        k26.h(pj6Var);
        pj6Var.a((y50) at3Var);
    }

    @Override // defpackage.b66
    public k65 a(byte[] bArr) throws InvalidKeyException {
        byte[] bArrC = b16.c();
        byte[] bArrB = b16.b(bArrC, bArr);
        byte[] bArrD = b16.d(bArrC);
        byte[] bArrD2 = s06.d(bArrD, bArr);
        byte[] bArrD3 = s06.d(q66.m, q66.b);
        yz5 yz5Var = (yz5) this.S;
        int macLength = Mac.getInstance(yz5Var.S).getMacLength();
        byte[] bArr2 = q66.o;
        Charset charset = StandardCharsets.UTF_8;
        return new k65(21, yz5Var.c(yz5Var.d(s06.d(bArr2, bArrD3, "eae_prk".getBytes(charset), bArrB), null), s06.d(q66.b(2, macLength), bArr2, bArrD3, "shared_secret".getBytes(charset), bArrD2), macLength), bArrD, false);
    }

    @Override // defpackage.lj3
    public void accept(Object obj, Object obj2) {
        i94 i94Var = (i94) obj2;
        k95 k95Var = (k95) ((p95) obj).getService();
        p94 p94Var = (p94) this.S;
        k95Var.getClass();
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken(k95Var.g);
        p85.c(parcelObtain, p94Var);
        try {
            k95Var.f.transact(1, parcelObtain, null, 1);
            parcelObtain.recycle();
            i94Var.b(null);
        } catch (Throwable th) {
            parcelObtain.recycle();
            throw th;
        }
    }

    @Override // defpackage.iu2
    public void b() {
        ((CountDownLatch) this.S).countDown();
    }

    public boolean c(q65 q65Var) {
        List list = (List) this.S;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            rh0 rh0Var = (rh0) obj;
            rh0Var.getClass();
            if (rh0Var.b(q65Var) && rh0Var.c(rh0Var.a.a())) {
                arrayList.add(obj);
            }
        }
        if (!arrayList.isEmpty()) {
            z62 z62VarD = z62.d();
            int i = w55.a;
            ic0.a0(arrayList, null, null, null, uc4.j0, 31);
            z62VarD.getClass();
        }
        return arrayList.isEmpty();
    }

    @Override // defpackage.x95
    public void d(Bitmap bitmap) {
        ((nh6) this.S).e(bitmap, 3);
    }

    @Override // defpackage.pt3
    public void g(at3 at3Var, int i) {
        ne1 ne1Var = new ne1(5, 19);
        ne1Var.T = Integer.valueOf(i);
        nk6 nk6Var = new nk6(ne1Var);
        qc0 qc0Var = (qc0) this.S;
        qc0.z(qc0Var, nk6Var);
        qc0Var.B();
    }

    @Override // defpackage.mu2
    public void onComplete(g94 g94Var) {
        y50.g((y50) ((gh5) this.S).g, "joinApplication", g94Var);
    }

    @Override // defpackage.pr
    public void onConnected(Bundle bundle) {
        ((sg0) this.S).m0();
    }

    @Override // defpackage.pr
    public void onConnectionSuspended(int i) {
        ((sg0) this.S).onConnectionSuspended(i);
    }

    @Override // defpackage.qu2
    public void onFailure(Exception exc) {
        ((CountDownLatch) this.S).countDown();
    }

    @Override // defpackage.gi4
    public boolean onMenuItemClick(MenuItem menuItem) {
        return ((ji4) this.S).b.onMenuItemSelected(0, menuItem);
    }

    @Override // defpackage.uu2
    public void onSuccess(Object obj) {
        u56 u56Var;
        t26 t26VarB;
        switch (this.R) {
            case 7:
                ((CountDownLatch) this.S).countDown();
                return;
            default:
                l50 l50Var = (l50) this.S;
                Bundle bundle = (Bundle) obj;
                if (gs5.j) {
                    Context context = l50Var.a;
                    n95 n95Var = l50Var.f;
                    gs5 gs5Var = new gs5(context, n95Var, l50Var.c, l50Var.j, l50Var.g);
                    int i = 0;
                    int i2 = bundle.containsKey("com.google.android.gms.cast.FLAG_CLIENT_SESSION_ANALYTICS_MODE") ? bundle.getInt("com.google.android.gms.cast.FLAG_CLIENT_SESSION_ANALYTICS_MODE", 0) : (bundle.containsKey("com.google.android.gms.cast.FLAG_CLIENT_SESSION_ANALYTICS_ENABLED") && bundle.getBoolean("com.google.android.gms.cast.FLAG_CLIENT_SESSION_ANALYTICS_ENABLED", false)) ? 1 : 0;
                    boolean z = bundle.getBoolean("com.google.android.gms.cast.FLAG_CLIENT_FEATURE_USAGE_ANALYTICS_ENABLED", false);
                    if (i2 == 0) {
                        if (!z) {
                            return;
                        }
                        i2 = 0;
                        z = true;
                    }
                    String packageName = context.getPackageName();
                    Locale locale = Locale.ROOT;
                    String strP = t00.p(packageName, ".client_cast_analytics_data");
                    gs5Var.h = bundle.getLong("com.google.android.gms.cast.FLAG_FIRELOG_UPLOAD_MODE") != 0 ? 2 : 1;
                    qk4.b(context);
                    gs5Var.g = qk4.a().c(xy.e).M("CAST_SENDER_SDK", new n31("proto"), oi1.j0);
                    if (bundle.containsKey("com.google.android.gms.cast.FLAG_ANALYTICS_LOGGING_BUCKET_SIZE")) {
                        gs5Var.e = Long.valueOf(bundle.getLong("com.google.android.gms.cast.FLAG_ANALYTICS_LOGGING_BUCKET_SIZE"));
                    }
                    SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences(strP, 0);
                    if (i2 != 0) {
                        cv cvVarA = h94.a();
                        cvVarA.d = new in5(n95Var, new String[]{"com.google.android.gms.cast.DICTIONARY_CAST_STATUS_CODES_TO_APP_SESSION_ERROR", "com.google.android.gms.cast.DICTIONARY_CAST_STATUS_CODES_TO_APP_SESSION_CHANGE_REASON"}, i);
                        cvVarA.e = new g91[]{u06.c};
                        cvVarA.c = false;
                        cvVarA.b = 8426;
                        g94 g94VarDoRead = n95Var.doRead(cvVarA.a());
                        pq2 pq2Var = new pq2(gs5Var, packageName, i2, sharedPreferences);
                        pi6 pi6Var = (pi6) g94VarDoRead;
                        pi6Var.getClass();
                        pi6Var.f(j94.a, pq2Var);
                    }
                    if (z) {
                        k26.h(sharedPreferences);
                        a72 a72Var = u56.i;
                        synchronized (u56.class) {
                            try {
                                if (u56.k == null) {
                                    u56.k = new u56(sharedPreferences, gs5Var, packageName);
                                }
                                u56Var = u56.k;
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        String str = u56Var.c;
                        SharedPreferences sharedPreferences2 = u56Var.b;
                        HashSet hashSet = u56Var.f;
                        String string = sharedPreferences2.getString("feature_usage_sdk_version", null);
                        String string2 = sharedPreferences2.getString("feature_usage_package_name", null);
                        hashSet.clear();
                        HashSet hashSet2 = u56Var.g;
                        hashSet2.clear();
                        u56Var.h = 0L;
                        String str2 = u56.j;
                        if (str2.equals(string) && str.equals(string2)) {
                            u56Var.h = sharedPreferences2.getLong("feature_usage_last_report_time", 0L);
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            HashSet hashSet3 = new HashSet();
                            for (String str3 : sharedPreferences2.getAll().keySet()) {
                                if (str3.startsWith("feature_usage_timestamp_")) {
                                    long j = sharedPreferences2.getLong(str3, 0L);
                                    if (j != 0 && jCurrentTimeMillis - j > 1209600000) {
                                        hashSet3.add(str3);
                                    } else if (str3.startsWith("feature_usage_timestamp_reported_feature_")) {
                                        t26 t26VarB2 = u56.b(str3.substring(41));
                                        if (t26VarB2 != null) {
                                            hashSet2.add(t26VarB2);
                                            hashSet.add(t26VarB2);
                                        }
                                    } else if (str3.startsWith("feature_usage_timestamp_detected_feature_") && (t26VarB = u56.b(str3.substring(41))) != null) {
                                        hashSet.add(t26VarB);
                                    }
                                }
                            }
                            u56Var.c(hashSet3);
                            k26.h(u56Var.e);
                            k26.h(u56Var.d);
                            u56Var.e.post(u56Var.d);
                        } else {
                            HashSet hashSet4 = new HashSet();
                            for (String str4 : sharedPreferences2.getAll().keySet()) {
                                if (str4.startsWith("feature_usage_timestamp_")) {
                                    hashSet4.add(str4);
                                }
                            }
                            hashSet4.add("feature_usage_last_report_time");
                            u56Var.c(hashSet4);
                            sharedPreferences2.edit().putString("feature_usage_sdk_version", str2).putString("feature_usage_package_name", str).apply();
                        }
                        u56.a(t26.CAST_CONTEXT);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override // defpackage.pt3
    public void t(at3 at3Var, int i) {
        ne1 ne1Var = new ne1(9, 19);
        ne1Var.T = Integer.valueOf(i);
        qc0 qc0Var = (qc0) this.S;
        ne1Var.U = Boolean.valueOf(((sc5) qc0Var.T).h == 2);
        qc0.z(qc0Var, new nk6(ne1Var));
        qc0Var.B();
    }

    @Override // defpackage.pt3
    public /* bridge */ /* synthetic */ void x(at3 at3Var) {
    }

    @Override // defpackage.pt3
    public void y(at3 at3Var, int i) {
        ne1 ne1Var = new ne1(8, 19);
        ne1Var.T = Integer.valueOf(i);
        nk6 nk6Var = new nk6(ne1Var);
        qc0 qc0Var = (qc0) this.S;
        qc0.z(qc0Var, nk6Var);
        qc0Var.B();
    }

    @Override // defpackage.b66
    public byte[] zzb() throws GeneralSecurityException {
        if (Arrays.equals(((yz5) this.S).b(), q66.f)) {
            return q66.b;
        }
        throw new GeneralSecurityException("Could not determine HPKE KEM ID");
    }

    public /* synthetic */ yb4(Object obj, int i) {
        this.R = i;
        this.S = obj;
    }

    public yb4(ds3 ds3Var) {
        this.R = 2;
        this.S = new AtomicInteger(0);
    }

    public yb4(int i) {
        this.R = i;
        switch (i) {
            case 7:
                this.S = new CountDownLatch(1);
                break;
            default:
                this.S = new SparseArray();
                break;
        }
    }

    public yb4(r74 r74Var) {
        this.R = 4;
        xv1.f(r74Var, "trackers");
        nt ntVar = new nt((fi0) r74Var.S, 0);
        nt ntVar2 = new nt((ot) r74Var.T);
        nt ntVar3 = new nt((fi0) r74Var.V, 4);
        fi0 fi0Var = (fi0) r74Var.U;
        this.S = jc0.v(ntVar, ntVar2, ntVar3, new nt(fi0Var, 2), new nt(fi0Var, 3), new jq2(fi0Var), new iq2(fi0Var));
    }
}
