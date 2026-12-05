package org.clipbox.player;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.Application;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Process;
import android.os.SystemClock;
import android.provider.Settings;
import androidx.media3.exoplayer.ima.ImaAdsLoader;
import com.google.ads.interactivemedia.v3.impl.data.zzck;
import com.google.mlkit.common.sdkinternal.MlKitContext;
import defpackage.ap;
import defpackage.bc3;
import defpackage.by2;
import defpackage.c96;
import defpackage.cr;
import defpackage.d35;
import defpackage.dm3;
import defpackage.e86;
import defpackage.f91;
import defpackage.fq;
import defpackage.g62;
import defpackage.g65;
import defpackage.hi;
import defpackage.i44;
import defpackage.ic0;
import defpackage.ic3;
import defpackage.j21;
import defpackage.j93;
import defpackage.jd;
import defpackage.jw0;
import defpackage.k21;
import defpackage.l44;
import defpackage.l46;
import defpackage.li0;
import defpackage.mj3;
import defpackage.n21;
import defpackage.nb0;
import defpackage.ni;
import defpackage.nj0;
import defpackage.o40;
import defpackage.o56;
import defpackage.o86;
import defpackage.ob0;
import defpackage.oo2;
import defpackage.pa;
import defpackage.pb0;
import defpackage.pg;
import defpackage.q40;
import defpackage.q46;
import defpackage.q65;
import defpackage.qj0;
import defpackage.rq;
import defpackage.td;
import defpackage.tw1;
import defpackage.tz3;
import defpackage.ub3;
import defpackage.uf;
import defpackage.uz1;
import defpackage.v83;
import defpackage.vg;
import defpackage.vi5;
import defpackage.wf;
import defpackage.x55;
import defpackage.x64;
import defpackage.x83;
import defpackage.xd;
import defpackage.xu2;
import defpackage.xv1;
import defpackage.y76;
import defpackage.y86;
import defpackage.ym0;
import defpackage.z62;
import defpackage.z8;
import defpackage.zm;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import org.clipbox.player.ClipBoxApplication;
import org.clipbox.player.push.PushSyncWorker;
import org.clipbox.player.ui.CaptureBlockedActivity;
import org.clipbox.player.ui.ForceUpdateActivity;
import org.clipbox.player.ui.LockActivity;
import org.clipbox.player.ui.ServerGateActivity;
import org.clipbox.player.ui.TermsActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class ClipBoxApplication extends Application {
    public static ClipBoxApplication Z;
    public int T;
    public tz3 U;
    public Set X;
    public WeakReference Y;
    public final Handler R = new Handler(Looper.getMainLooper());
    public final nj0 S = e86.a(y76.c(new l44(), jw0.b));
    public final long V = 120000;
    public final Object W = new Object();

    public final void a(Activity activity) {
        SystemClock.elapsedRealtime();
        try {
            b(activity);
        } finally {
            SystemClock.elapsedRealtime();
        }
    }

    @Override // android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        xv1.f(context, "base");
        super.attachBaseContext(g62.h(context));
    }

    public final void b(Activity activity) {
        Set set;
        Object objA;
        synchronized (this.W) {
            try {
                set = this.X;
                if (set == null) {
                    try {
                        objA = wf.d(this);
                    } catch (Throwable th) {
                        objA = o56.a(th);
                    }
                    Object obj = n21.R;
                    if (objA instanceof dm3) {
                        objA = obj;
                    }
                    Set set2 = (Set) objA;
                    this.X = set2;
                    if (!set2.isEmpty()) {
                        set2.toString();
                    }
                    set = (Set) objA;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (!set.isEmpty() && !activity.getClass().equals(ServerGateActivity.class)) {
            activity.startActivity(new Intent(activity, (Class<?>) ServerGateActivity.class).addFlags(268468224));
            activity.finish();
            return;
        }
        if (activity instanceof CaptureBlockedActivity) {
            return;
        }
        Set set3 = q40.a;
        Iterable iterable = q40.e;
        if (iterable == null) {
            iterable = j21.R;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : iterable) {
            if (((o40) obj2).c.R) {
                arrayList.add(obj2);
            }
        }
        if (!arrayList.isEmpty()) {
            activity.startActivity(new Intent(activity, (Class<?>) CaptureBlockedActivity.class).putExtra("names", ic0.a0(arrayList, "\n", null, null, fq.j0, 30)).addFlags(268468224));
            activity.finish();
            return;
        }
        if (activity.getClass().equals(ForceUpdateActivity.class) || activity.getClass().equals(ServerGateActivity.class) || activity.getClass().equals(TermsActivity.class)) {
            return;
        }
        int i = ForceUpdateActivity.q0;
        int i2 = mj3.d(activity).d;
        if (i2 > 0 && 1632 < i2) {
            if (activity.getClass().equals(ForceUpdateActivity.class)) {
                return;
            }
            activity.startActivity(new Intent(activity, (Class<?>) ForceUpdateActivity.class));
            activity.finish();
            return;
        }
        int i3 = TermsActivity.q0;
        j93 j93Var = j93.a;
        if (!j93.v(activity).getBoolean("terms_accepted_local", false)) {
            activity.startActivity(new Intent(activity, (Class<?>) TermsActivity.class));
            activity.finish();
            return;
        }
        int i4 = LockActivity.s0;
        if (!vi5.b(activity) || activity.getClass().equals(LockActivity.class)) {
            return;
        }
        activity.startActivity(new Intent(activity, (Class<?>) LockActivity.class));
        activity.finish();
    }

    @Override // android.app.Application, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        xv1.f(configuration, "newConfig");
        super.onConfigurationChanged(configuration);
        g62.h(this);
    }

    @Override // android.app.Application
    public final void onCreate() {
        Object objA;
        Object objA2;
        super.onCreate();
        Z = this;
        final Context applicationContext = getApplicationContext();
        int i = 0;
        try {
            objA = Boolean.valueOf(applicationContext.getSharedPreferences("clipbox_crash", 0).getBoolean("mlkit_download_denied", false));
        } catch (Throwable th) {
            objA = o56.a(th);
        }
        Object obj = Boolean.FALSE;
        if (objA instanceof dm3) {
            objA = obj;
        }
        int i2 = 1;
        if (((Boolean) objA).booleanValue()) {
            i44 i44Var = i44.a;
            i44.g = true;
        }
        final Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
        Thread.setDefaultUncaughtExceptionHandler(new Thread.UncaughtExceptionHandler() { // from class: xk0
            @Override // java.lang.Thread.UncaughtExceptionHandler
            public final void uncaughtException(Thread thread, Throwable th2) {
                pu4 pu4Var;
                String strA0;
                Thread.UncaughtExceptionHandler uncaughtExceptionHandler = defaultUncaughtExceptionHandler;
                Context context = applicationContext;
                xv1.c(thread);
                xv1.c(th2);
                if (thread != Looper.getMainLooper().getThread() && (th2 instanceof SecurityException)) {
                    StackTraceElement[] stackTrace = ((SecurityException) th2).getStackTrace();
                    xv1.c(stackTrace);
                    for (StackTraceElement stackTraceElement : stackTrace) {
                        String className = stackTraceElement.getClassName();
                        xv1.e(className, "getClassName(...)");
                        if (k24.u(className, "com.google.mlkit.nl.translate", false)) {
                            for (StackTraceElement stackTraceElement2 : stackTrace) {
                                if (xv1.a(stackTraceElement2.getClassName(), "android.app.DownloadManager")) {
                                    try {
                                        context.getSharedPreferences("clipbox_crash", 0).edit().putBoolean("mlkit_download_denied", true).apply();
                                    } catch (Throwable th3) {
                                        o56.a(th3);
                                    }
                                    i44 i44Var2 = i44.a;
                                    i44.g = true;
                                    return;
                                }
                            }
                            break;
                        }
                    }
                }
                if (thread != Looper.getMainLooper().getThread() && (th2 instanceof NullPointerException)) {
                    StackTraceElement[] stackTrace2 = ((NullPointerException) th2).getStackTrace();
                    xv1.c(stackTrace2);
                    if (stackTrace2.length != 0) {
                        String className2 = stackTrace2[0].getClassName();
                        xv1.e(className2, "getClassName(...)");
                        if (k24.u(className2, "tcl.resource.", false)) {
                            for (StackTraceElement stackTraceElement3 : stackTrace2) {
                                String className3 = stackTraceElement3.getClassName();
                                xv1.e(className3, "getClassName(...)");
                                if (!k24.u(className3, "tcl.resource.", false)) {
                                    String className4 = stackTraceElement3.getClassName();
                                    xv1.e(className4, "getClassName(...)");
                                    if (k24.u(className4, "android.os.", false)) {
                                    }
                                }
                            }
                            return;
                        }
                    }
                }
                try {
                    StringWriter stringWriter = new StringWriter();
                    th2.printStackTrace(new PrintWriter(stringWriter));
                    StringBuilder sb = new StringBuilder();
                    sb.append("thread: ");
                    sb.append(thread.getName());
                    sb.append('\n');
                    sb.append("screen: ");
                    String str = v01.X;
                    if (c24.J(str)) {
                        str = zzck.UNKNOWN_CONTENT_TYPE;
                    }
                    sb.append(str);
                    sb.append('\n');
                    sb.append("device: ");
                    sb.append(Build.MANUFACTURER);
                    sb.append(' ');
                    sb.append(Build.MODEL);
                    sb.append(" (Android ");
                    sb.append(Build.VERSION.RELEASE);
                    sb.append(", sdk ");
                    sb.append(Build.VERSION.SDK_INT);
                    sb.append(")\n");
                    sb.append("build: ");
                    sb.append("1.6.3.2");
                    sb.append(" (");
                    sb.append(1632);
                    sb.append(")\n");
                    try {
                        Runtime runtime = Runtime.getRuntime();
                        Object systemService = context.getSystemService("activity");
                        xv1.d(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
                        ActivityManager activityManager = (ActivityManager) systemService;
                        sb.append("memory: heap ");
                        sb.append(activityManager.getMemoryClass());
                        sb.append(" MB, max ");
                        sb.append(runtime.maxMemory() >> 20);
                        sb.append(" MB, used ");
                        sb.append((runtime.totalMemory() - runtime.freeMemory()) >> 20);
                        sb.append(" MB, low-ram ");
                        sb.append(activityManager.isLowRamDevice());
                        sb.append('\n');
                    } catch (Throwable th4) {
                        o56.a(th4);
                    }
                    try {
                        synchronized (bz2.a) {
                            strA0 = ic0.a0(ic0.q0(6, ic0.w0(bz2.b)), "\n", null, null, null, 62);
                        }
                        if (strA0.length() > 0) {
                            sb.append("last playback:\n");
                            sb.append(strA0);
                            sb.append('\n');
                        }
                    } catch (Throwable th5) {
                        o56.a(th5);
                    }
                    sb.append('\n');
                    String string = stringWriter.toString();
                    xv1.e(string, "toString(...)");
                    sb.append(c24.m0(8000, string));
                    String string2 = sb.toString();
                    xv1.e(string2, "toString(...)");
                    context.getSharedPreferences("clipbox_crash", 0).edit().putString("pending_trace", string2).putLong("pending_at", System.currentTimeMillis()).commit();
                } catch (Throwable th6) {
                    o56.a(th6);
                }
                if (uncaughtExceptionHandler != null) {
                    uncaughtExceptionHandler.uncaughtException(thread, th2);
                    pu4Var = pu4.a;
                } else {
                    pu4Var = null;
                }
                if (pu4Var == null) {
                    Process.killProcess(Process.myPid());
                }
            }
        });
        int i3 = 3;
        new Handler(Looper.getMainLooper()).post(new z8(i3));
        j93 j93Var = j93.a;
        SharedPreferences sharedPreferencesV = j93.v(this);
        o86.a = sharedPreferencesV.getBoolean("data_saver", false);
        if (o86.b == null) {
            ym0 ym0Var = new ym0();
            o86.b = ym0Var;
            sharedPreferencesV.registerOnSharedPreferenceChangeListener(ym0Var);
        }
        Thread thread = new Thread(new z8(this), "cb-engines");
        thread.setDaemon(true);
        thread.start();
        try {
            MlKitContext.initializeIfNeeded(this);
        } catch (Throwable th2) {
            o56.a(th2);
        }
        try {
            j93 j93Var2 = j93.a;
            SharedPreferences sharedPreferencesV2 = j93.v(this);
            if (!sharedPreferencesV2.getBoolean("tv_nav_side_migrated_162", false)) {
                sharedPreferencesV2.edit().putBoolean("tv_nav_side", true).putBoolean("tv_nav_side_migrated_162", true).apply();
            }
        } catch (Throwable th3) {
            o56.a(th3);
        }
        new Handler(Looper.getMainLooper()).postDelayed(new uf(this, i2), 4000L);
        int i4 = 2;
        qj0 qj0Var = null;
        try {
            x83 x83Var = x83.a;
            Object systemService = getSystemService("activity");
            ActivityManager activityManager = systemService instanceof ActivityManager ? (ActivityManager) systemService : null;
            if (activityManager != null) {
                int memoryClass = activityManager.getMemoryClass() * 1024;
                int iMin = Build.VERSION.SDK_INT < 26 ? memoryClass / 8 : Math.min(memoryClass / 2, 163840);
                v83 v83Var = x83.b;
                if (iMin < 8192) {
                    iMin = 8192;
                }
                v83Var.resize(iMin);
                v83Var.maxSize();
                activityManager.getMemoryClass();
            }
        } catch (Throwable th4) {
            o56.a(th4);
        }
        l46.c(this.S, null, new rq(this, qj0Var, 6), 3);
        l46.c(this.S, jw0.b, new ap(i4, i2, qj0Var), 2);
        l46.c(this.S, null, new zm(this, qj0Var, 4), 3);
        Thread thread2 = new Thread(new uf(this, i4));
        thread2.setDaemon(true);
        thread2.start();
        try {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.PACKAGE_ADDED");
            intentFilter.addAction("android.intent.action.PACKAGE_REPLACED");
            intentFilter.addAction("android.intent.action.PACKAGE_FULLY_REMOVED");
            intentFilter.addDataScheme("package");
            td tdVar = new td(this, i3);
            if (Build.VERSION.SDK_INT >= 33) {
                registerReceiver(tdVar, intentFilter, 4);
            } else {
                registerReceiver(tdVar, intentFilter);
            }
        } catch (Throwable th5) {
            o56.a(th5);
        }
        l46.c(this.S, null, new hi(i4, i4, qj0Var), 3);
        String str = wf.a;
        wf.b = getApplicationContext();
        try {
            SharedPreferences sharedPreferences = getSharedPreferences("clipbox_clock", 0);
            long j = sharedPreferences.getLong("server", 0L);
            long j2 = sharedPreferences.getLong("elapsed", 0L);
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            wf.c = (j <= 0 || 1 > j2 || j2 > jElapsedRealtime) ? sharedPreferences.getLong("offset", 0L) : ((jElapsedRealtime - j2) + j) - System.currentTimeMillis();
        } catch (Throwable th6) {
            o56.a(th6);
        }
        Thread thread3 = new Thread(new uf(this, i));
        thread3.setDaemon(true);
        thread3.start();
        ni niVar = ni.a;
        ni.d = getApplicationContext();
        try {
            SharedPreferences sharedPreferences2 = getSharedPreferences("clipbox_attest", 0);
            if (sharedPreferences2.getInt("v", 0) == 1632) {
                ni.b = sharedPreferences2.getString("t", null);
                ni.c = sharedPreferences2.getLong("e", 0L);
            }
        } catch (Throwable th7) {
            o56.a(th7);
        }
        if (ni.l) {
            ni.l = false;
            ni.a();
        }
        try {
            cr crVar = cr.a;
            j93 j93Var3 = j93.a;
            cr.h = j93.r(this);
            cr.i = y86.a(this);
            cr.j = c96.c(this) ? "tv" : "phone";
        } catch (Throwable th8) {
            o56.a(th8);
        }
        cr crVar2 = cr.a;
        cr.k = new nb0(this, i);
        mj3.b(this, null);
        ic3 ic3Var = ic3.a;
        Context applicationContext2 = getApplicationContext();
        xv1.c(applicationContext2);
        j93 j93Var4 = j93.a;
        SharedPreferences sharedPreferencesV3 = j93.v(applicationContext2);
        String string = sharedPreferencesV3.getString("profile_switch_journal", null);
        if (string != null) {
            try {
                objA2 = new tw1(string);
            } catch (Throwable th9) {
                objA2 = o56.a(th9);
            }
            if (objA2 instanceof dm3) {
                objA2 = null;
            }
            tw1 tw1Var = (tw1) objA2;
            if (tw1Var != null) {
                if (xv1.a(tw1Var.w("phase", ""), "restore")) {
                    int iR = tw1Var.r(0, "to");
                    List list = ub3.a;
                    ub3.e(applicationContext2, iR, k21.R);
                    int iR2 = -1;
                    if (tw1Var.a.containsKey("limit")) {
                        iR2 = tw1Var.r(-1, "limit");
                    } else if (tw1Var.p("kids", false)) {
                        iR2 = 9;
                    }
                    SharedPreferences.Editor editorPutInt = sharedPreferencesV3.edit().putInt("profile_active_id", iR);
                    xv1.e(editorPutInt, "putInt(...)");
                    editorPutInt.putInt("profile_active_limit", iR2).remove("profile_active_kids").remove("profile_switch_journal").commit();
                } else {
                    sharedPreferencesV3.edit().remove("profile_switch_journal").commit();
                }
            }
        }
        cr crVar3 = cr.a;
        cr.m = j93.a.d(applicationContext2) != null ? ic3.c(applicationContext2) : 0;
        cr.n = new bc3(applicationContext2, i);
        x64 x64Var = x64.a;
        final Context applicationContext3 = getApplicationContext();
        oo2 oo2Var = oo2.a;
        oo2.b.add(new bc3(applicationContext3, i2));
        d35 d35Var = d35.a;
        d35.b.add(new bc3(applicationContext3, i4));
        f91 f91Var = f91.a;
        f91.b.add(new bc3(applicationContext3, i3));
        xv1.c(applicationContext3);
        Set<String> stringSet = j93.v(applicationContext3).getStringSet("sync_dirty_keys", null);
        if (stringSet != null) {
            x64.d.addAll(stringSet);
        }
        j93.v(applicationContext3).registerOnSharedPreferenceChangeListener(new SharedPreferences.OnSharedPreferenceChangeListener() { // from class: d64
            @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
            public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences3, String str2) {
                Context context = applicationContext3;
                x64 x64Var2 = x64.a;
                if (str2 == null || !x64.n(str2) || k24.u(str2, "wprog_", false) || x64.e || x64.j) {
                    return;
                }
                x64.d.add(str2);
                try {
                    ClipBoxApplication clipBoxApplication = ClipBoxApplication.Z;
                    x64.y(r66.c());
                } catch (Throwable th10) {
                    o56.a(th10);
                }
                String strD = j93.a.d(context);
                if (strD == null) {
                    return;
                }
                l46.c(x64.b, null, new n3(context, strD, (qj0) null), 3);
            }
        });
        SharedPreferences sharedPreferencesV4 = j93.v(this);
        sharedPreferencesV4.edit().putInt("analytics_sessions", sharedPreferencesV4.getInt("analytics_sessions", 0) + 1).apply();
        if (Build.VERSION.SDK_INT >= 26) {
            Object systemService2 = getSystemService("notification");
            xv1.d(systemService2, "null cannot be cast to non-null type android.app.NotificationManager");
            uz1.p();
            NotificationChannel notificationChannelB = uz1.b();
            notificationChannelB.setDescription("Updates and announcements from ClipBox");
            ((NotificationManager) systemService2).createNotificationChannel(notificationChannelB);
        }
        li0 li0Var = new li0(2, false, false, false, false, -1L, -1L, ic0.B0(new LinkedHashSet()));
        g65 g65VarE = g65.e(this);
        TimeUnit timeUnit = TimeUnit.MINUTES;
        xv1.f(timeUnit, "repeatIntervalTimeUnit");
        xu2 xu2Var = new xu2(i2, PushSyncWorker.class);
        q65 q65Var = (q65) xu2Var.c;
        long millis = timeUnit.toMillis(15L);
        q65Var.getClass();
        if (millis < 900000) {
            z62.d().getClass();
        }
        long j3 = millis < 900000 ? 900000L : millis;
        long j4 = millis < 900000 ? 900000L : millis;
        if (j3 < 900000) {
            z62.d().getClass();
        }
        q65Var.h = j3 >= 900000 ? j3 : 900000L;
        if (j4 < 300000) {
            z62.d().getClass();
        }
        if (j4 > q65Var.h) {
            z62.d().getClass();
        }
        q65Var.i = q46.e(j4, 300000L, q65Var.h);
        ((q65) xu2Var.c).j = li0Var;
        xu2Var.a = true;
        q65 q65Var2 = (q65) xu2Var.c;
        q65Var2.l = 2;
        long millis2 = timeUnit.toMillis(5L);
        if (millis2 > 18000000) {
            z62.d().getClass();
        }
        if (millis2 < ImaAdsLoader.Builder.DEFAULT_AD_PRELOAD_TIMEOUT_MS) {
            z62.d().getClass();
        }
        q65Var2.m = q46.e(millis2, ImaAdsLoader.Builder.DEFAULT_AD_PRELOAD_TIMEOUT_MS, 18000000L);
        new x55(g65VarE, "clipbox_push_sync", 2, Collections.singletonList((by2) xu2Var.a()), 0).g();
        if (jd.S != 2) {
            jd.S = 2;
            synchronized (jd.Y) {
                try {
                    vg vgVar = jd.X;
                    vgVar.getClass();
                    pg pgVar = new pg(vgVar);
                    while (pgVar.hasNext()) {
                        jd jdVar = (jd) ((WeakReference) pgVar.next()).get();
                        if (jdVar != null) {
                            ((xd) jdVar).p(true, true);
                        }
                    }
                } catch (Throwable th10) {
                    throw th10;
                }
            }
        }
        pa.e();
        registerActivityLifecycleCallbacks(new ob0(this));
        getContentResolver().registerContentObserver(Settings.Global.getUriFor("animator_duration_scale"), false, new pb0(new Handler(Looper.getMainLooper())));
    }
}
