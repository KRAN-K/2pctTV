package defpackage;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.net.Uri;
import com.google.android.tv.ads.controls.FallbackImageActivity;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class n8 implements im2 {
    public Context R;

    public /* synthetic */ n8(Context context, boolean z) {
        this.R = context;
    }

    @Override // defpackage.im2
    public hm2 S(r74 r74Var) {
        return new rj2(this.R, 0);
    }

    public wl0 a() {
        Context context = this.R;
        if (context == null) {
            throw new IllegalStateException(Context.class.getCanonicalName() + " must be set");
        }
        wl0 wl0Var = new wl0();
        wl0Var.R = fx0.a(rh5.a);
        le0 le0Var = new le0(context);
        wl0Var.S = le0Var;
        boolean z = false;
        wl0Var.T = fx0.a(new k65(11, le0Var, new m35(le0Var, 21), z));
        le0 le0Var2 = wl0Var.S;
        wl0Var.U = new b11(le0Var2, 26);
        fd3 fd3VarA = fx0.a(new h93(14, wl0Var.U, fx0.a(new qk5(le0Var2, 27)), z));
        wl0Var.V = fd3VarA;
        im0 im0Var = new im0(27);
        le0 le0Var3 = wl0Var.S;
        l65 l65Var = new l65(le0Var3, fd3VarA, im0Var, 23);
        fd3 fd3Var = wl0Var.R;
        fd3 fd3Var2 = wl0Var.T;
        wl0Var.W = fx0.a(new l65(new qc0(fd3Var, fd3Var2, l65Var, fd3VarA, fd3VarA, 6), new qi4(le0Var3, fd3Var2, fd3VarA, l65Var, fd3Var, fd3VarA, fd3VarA), new r74(fd3Var, fd3VarA, l65Var, fd3VarA, 29), 28));
        return wl0Var;
    }

    public void b(op5 op5Var) {
        String str;
        String queryParameter;
        Context context = this.R;
        List list = op5Var.R;
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                str = null;
                break;
            }
            vk5 vk5Var = (vk5) it.next();
            String str2 = vk5Var.V;
            if (str2 != null && (queryParameter = Uri.parse(str2).getQueryParameter("atvatc")) != null && queryParameter.equals("1")) {
                str = vk5Var.V;
                break;
            }
        }
        if (str == null) {
            if (!list.isEmpty()) {
                context.startActivity(new Intent().setClassName(context.getPackageName(), FallbackImageActivity.class.getName()).setFlags(268435456).putExtra("icon_click_fallback_images", op5Var));
                return;
            }
            sp5 sp5VarQ = sp5.q(context);
            h26 h26VarL = n36.l();
            h26VarL.e();
            h26VarL.h(2);
            h26VarL.g(6);
            sp5VarQ.r((n36) h26VarL.a());
            d();
            return;
        }
        try {
            Intent intentPutExtra = new Intent().setAction("com.google.android.tv.ads.intent.action.LAUNCH_ATC_MENU").setFlags(268435456).putExtra("extra_atc_uri", str).putExtra("extra_publisher_package", context.getPackageName());
            int iB = t00.B(qw4.n(context));
            if (iB != 0) {
                if (iB == 1) {
                    sp5 sp5VarQ2 = sp5.q(context);
                    h26 h26VarL2 = n36.l();
                    h26VarL2.e();
                    h26VarL2.h(3);
                    sp5VarQ2.r((n36) h26VarL2.a());
                    context.startActivity(intentPutExtra.setPackage("com.google.android.apps.tv.launcherx"));
                    return;
                }
                if (iB != 2) {
                    if (iB == 3 || iB == 4 || iB == 5) {
                        sp5 sp5VarQ3 = sp5.q(context);
                        h26 h26VarL3 = n36.l();
                        h26VarL3.e();
                        h26VarL3.h(3);
                        h26VarL3.g(3);
                        sp5VarQ3.r((n36) h26VarL3.a());
                        d();
                        return;
                    }
                    return;
                }
            }
            sp5 sp5VarQ4 = sp5.q(context);
            h26 h26VarL4 = n36.l();
            h26VarL4.e();
            h26VarL4.h(3);
            sp5VarQ4.r((n36) h26VarL4.a());
            context.startActivity(intentPutExtra.setPackage("com.google.android.tvrecommendations"));
        } catch (ActivityNotFoundException unused) {
            sp5 sp5VarQ5 = sp5.q(context);
            h26 h26VarL5 = n36.l();
            h26VarL5.e();
            h26VarL5.h(3);
            h26VarL5.g(2);
            sp5VarQ5.r((n36) h26VarL5.a());
            d();
        }
    }

    public Object c() {
        Context applicationContext;
        Context context = this.R;
        sr5 sr5Var = at5.a;
        ws5 ws5Var = pr5.d.c;
        if (!ws5Var.c) {
            synchronized (ws5Var.a) {
                try {
                    if (!ws5Var.c) {
                        if (!ws5Var.d) {
                            ws5Var.d = true;
                        }
                        Context applicationContext2 = context.getApplicationContext() == null ? context : context.getApplicationContext();
                        ws5Var.g = applicationContext2;
                        try {
                            ws5Var.f = b75.a(applicationContext2).R.getPackageManager().getApplicationInfo(ws5Var.g.getPackageName(), 128).metaData;
                        } catch (PackageManager.NameNotFoundException | NullPointerException unused) {
                        }
                        try {
                            int i = ni1.c;
                            try {
                                applicationContext = context.createPackageContext("com.google.android.gms", 3);
                            } catch (PackageManager.NameNotFoundException unused2) {
                                applicationContext = null;
                            }
                            if (applicationContext != null || (applicationContext = context.getApplicationContext()) != null) {
                                context = applicationContext;
                            }
                            s14 s14Var = pr5.d.b;
                            SharedPreferences sharedPreferences = context.getSharedPreferences("google_ads_flags", 0);
                            ws5Var.e = sharedPreferences;
                            if (sharedPreferences != null) {
                                sharedPreferences.registerOnSharedPreferenceChangeListener(ws5Var);
                            }
                            lt5.a.set(new us5(ws5Var));
                            ws5Var.b();
                            ws5Var.c = true;
                            ws5Var.d = false;
                            ws5Var.b.open();
                        } catch (Throwable th) {
                            ws5Var.d = false;
                            ws5Var.b.open();
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return null;
    }

    public void d() {
        Context context = this.R;
        context.startActivity(new Intent().setClassName(context.getPackageName(), FallbackImageActivity.class.getName()).setFlags(268435456).putExtra("render_error_message", true));
    }
}
