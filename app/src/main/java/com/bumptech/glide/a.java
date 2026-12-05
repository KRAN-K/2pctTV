package com.bumptech.glide;

import android.app.ActivityManager;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.os.Looper;
import android.text.TextUtils;
import android.text.format.Formatter;
import android.util.DisplayMetrics;
import android.util.Log;
import androidx.core.view.accessibility.AccessibilityEventCompat;
import defpackage.b96;
import defpackage.cd2;
import defpackage.gl0;
import defpackage.im0;
import defpackage.ju;
import defpackage.jw4;
import defpackage.lj5;
import defpackage.m2;
import defpackage.m41;
import defpackage.nk3;
import defpackage.p72;
import defpackage.pk3;
import defpackage.q72;
import defpackage.qh1;
import defpackage.rv5;
import defpackage.t31;
import defpackage.tg;
import defpackage.uh1;
import defpackage.vh1;
import defpackage.vj2;
import defpackage.ze1;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class a implements ComponentCallbacks2 {
    public static volatile a Z;
    public static volatile boolean a0;
    public final ju R;
    public final q72 S;
    public final qh1 T;
    public final m41 U;
    public final b96 V;
    public final pk3 W;
    public final im0 X;
    public final ArrayList Y = new ArrayList();

    /* JADX WARN: Bottom block not found for handler: all -> 0x0376 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public a(android.content.Context r38, defpackage.t31 r39, defpackage.q72 r40, defpackage.ju r41, defpackage.b96 r42, defpackage.pk3 r43, defpackage.im0 r44, defpackage.gl0 r45, defpackage.tg r46, java.util.List r47) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 888
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.a.<init>(android.content.Context, t31, q72, ju, b96, pk3, im0, gl0, tg, java.util.List):void");
    }

    public static void a(Context context, GeneratedAppGlideModule generatedAppGlideModule) {
        if (a0) {
            throw new IllegalStateException("You cannot call Glide.get() in registerComponents(), use the provided Glide instance instead");
        }
        a0 = true;
        tg tgVar = new tg();
        gl0 gl0Var = new gl0(13);
        Context applicationContext = context.getApplicationContext();
        List list = Collections.EMPTY_LIST;
        Log.isLoggable("ManifestParser", 3);
        ArrayList arrayList = new ArrayList();
        try {
            ApplicationInfo applicationInfo = applicationContext.getPackageManager().getApplicationInfo(applicationContext.getPackageName(), 128);
            if (applicationInfo.metaData == null) {
                Log.isLoggable("ManifestParser", 3);
            } else {
                if (Log.isLoggable("ManifestParser", 2)) {
                    Objects.toString(applicationInfo.metaData);
                }
                for (String str : applicationInfo.metaData.keySet()) {
                    if ("GlideModule".equals(applicationInfo.metaData.get(str))) {
                        lj5.c(str);
                        throw null;
                    }
                }
                Log.isLoggable("ManifestParser", 3);
            }
            if (generatedAppGlideModule != null && !generatedAppGlideModule.b().isEmpty()) {
                generatedAppGlideModule.b();
                Iterator it = arrayList.iterator();
                if (it.hasNext()) {
                    throw cd2.k(it);
                }
            }
            if (Log.isLoggable("Glide", 3)) {
                Iterator it2 = arrayList.iterator();
                if (it2.hasNext()) {
                    throw cd2.k(it2);
                }
            }
            Iterator it3 = arrayList.iterator();
            if (it3.hasNext()) {
                throw cd2.k(it3);
            }
            if (vh1.T == 0) {
                vh1.T = Math.min(4, Runtime.getRuntime().availableProcessors());
            }
            int i = vh1.T;
            if (TextUtils.isEmpty("source")) {
                throw new IllegalArgumentException("Name must be non-null and non-empty, but given: source");
            }
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            vh1 vh1Var = new vh1(new ThreadPoolExecutor(i, i, 0L, timeUnit, new PriorityBlockingQueue(), new uh1("source", false)));
            if (TextUtils.isEmpty("disk-cache")) {
                throw new IllegalArgumentException("Name must be non-null and non-empty, but given: disk-cache");
            }
            vh1 vh1Var2 = new vh1(new ThreadPoolExecutor(1, 1, 0L, timeUnit, new PriorityBlockingQueue(), new uh1("disk-cache", true)));
            if (vh1.T == 0) {
                vh1.T = Math.min(4, Runtime.getRuntime().availableProcessors());
            }
            int i2 = vh1.T >= 4 ? 2 : 1;
            if (TextUtils.isEmpty("animation")) {
                throw new IllegalArgumentException("Name must be non-null and non-empty, but given: animation");
            }
            vh1 vh1Var3 = new vh1(new ThreadPoolExecutor(i2, i2, 0L, timeUnit, new PriorityBlockingQueue(), new uh1("animation", true)));
            vj2 vj2Var = new vj2(applicationContext);
            m2 m2Var = new m2();
            Context context2 = vj2Var.a;
            float f = vj2Var.d;
            ActivityManager activityManager = vj2Var.b;
            int i3 = activityManager.isLowRamDevice() ? 2097152 : AccessibilityEventCompat.TYPE_WINDOWS_CHANGED;
            m2Var.c = i3;
            int iRound = Math.round(activityManager.getMemoryClass() * 1048576 * (activityManager.isLowRamDevice() ? 0.33f : 0.4f));
            DisplayMetrics displayMetrics = (DisplayMetrics) vj2Var.c.S;
            float f2 = displayMetrics.widthPixels * displayMetrics.heightPixels * 4;
            int iRound2 = Math.round(f2 * f);
            int iRound3 = Math.round(f2 * 2.0f);
            int i4 = iRound - i3;
            if (iRound3 + iRound2 <= i4) {
                m2Var.b = iRound3;
                m2Var.a = iRound2;
            } else {
                float f3 = i4 / (f + 2.0f);
                m2Var.b = Math.round(2.0f * f3);
                m2Var.a = Math.round(f3 * f);
            }
            if (Log.isLoggable("MemorySizeCalculator", 3)) {
                Formatter.formatFileSize(context2, m2Var.b);
                Formatter.formatFileSize(context2, m2Var.a);
                Formatter.formatFileSize(context2, i3);
                Formatter.formatFileSize(context2, iRound);
                activityManager.getMemoryClass();
                activityManager.isLowRamDevice();
            }
            im0 im0Var = new im0(1);
            int i5 = m2Var.a;
            ju p72Var = i5 > 0 ? new p72(i5) : new rv5(19);
            b96 b96Var = new b96(m2Var.c);
            q72 q72Var = new q72(m2Var.b);
            a aVar = new a(applicationContext, new t31(q72Var, new ze1(applicationContext), vh1Var2, vh1Var, new vh1(new ThreadPoolExecutor(0, Integer.MAX_VALUE, vh1.S, timeUnit, new SynchronousQueue(), new uh1("source-unlimited", false))), vh1Var3), q72Var, p72Var, b96Var, new pk3(), im0Var, gl0Var, tgVar, Collections.EMPTY_LIST);
            Iterator it4 = arrayList.iterator();
            if (it4.hasNext()) {
                throw cd2.k(it4);
            }
            applicationContext.registerComponentCallbacks(aVar);
            Z = aVar;
            a0 = false;
        } catch (PackageManager.NameNotFoundException e) {
            throw new RuntimeException("Unable to find metadata to parse GlideModules", e);
        }
    }

    public static a b(Context context) {
        GeneratedAppGlideModule generatedAppGlideModule;
        if (Z == null) {
            try {
                generatedAppGlideModule = (GeneratedAppGlideModule) Class.forName("com.bumptech.glide.GeneratedAppGlideModuleImpl").getDeclaredConstructor(Context.class).newInstance(context.getApplicationContext().getApplicationContext());
            } catch (ClassNotFoundException unused) {
                Log.isLoggable("Glide", 5);
                generatedAppGlideModule = null;
            } catch (IllegalAccessException e) {
                throw new IllegalStateException("GeneratedAppGlideModuleImpl is implemented incorrectly. If you've manually implemented this class, remove your implementation. The Annotation processor will generate a correct implementation.", e);
            } catch (InstantiationException e2) {
                throw new IllegalStateException("GeneratedAppGlideModuleImpl is implemented incorrectly. If you've manually implemented this class, remove your implementation. The Annotation processor will generate a correct implementation.", e2);
            } catch (NoSuchMethodException e3) {
                throw new IllegalStateException("GeneratedAppGlideModuleImpl is implemented incorrectly. If you've manually implemented this class, remove your implementation. The Annotation processor will generate a correct implementation.", e3);
            } catch (InvocationTargetException e4) {
                throw new IllegalStateException("GeneratedAppGlideModuleImpl is implemented incorrectly. If you've manually implemented this class, remove your implementation. The Annotation processor will generate a correct implementation.", e4);
            }
            synchronized (a.class) {
                try {
                    if (Z == null) {
                        a(context, generatedAppGlideModule);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return Z;
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
        char[] cArr = jw4.a;
        if (Looper.myLooper() != Looper.getMainLooper()) {
            throw new IllegalArgumentException("You must call this method on the main thread");
        }
        this.S.g(0L);
        this.R.j();
        b96 b96Var = this.V;
        synchronized (b96Var) {
            b96Var.d(0);
        }
    }

    @Override // android.content.ComponentCallbacks2
    public final void onTrimMemory(int i) {
        long j;
        char[] cArr = jw4.a;
        if (Looper.myLooper() != Looper.getMainLooper()) {
            throw new IllegalArgumentException("You must call this method on the main thread");
        }
        ArrayList arrayList = this.Y;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            ((nk3) obj).getClass();
        }
        q72 q72Var = this.S;
        q72Var.getClass();
        if (i >= 40) {
            q72Var.g(0L);
        } else if (i >= 20 || i == 15) {
            synchronized (q72Var) {
                j = q72Var.a;
            }
            q72Var.g(j / 2);
        }
        this.R.h(i);
        b96 b96Var = this.V;
        synchronized (b96Var) {
            try {
                if (i >= 40) {
                    synchronized (b96Var) {
                        b96Var.d(0);
                    }
                } else if (i >= 20 || i == 15) {
                    b96Var.d(b96Var.a / 2);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
    }
}
