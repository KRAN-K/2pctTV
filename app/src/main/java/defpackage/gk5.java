package defpackage;

import android.app.Activity;
import android.app.AppOpsManager;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import android.os.Build;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.View;
import com.google.mlkit.nl.translate.TranslateLanguage;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class gk5 {
    public static qk5 A = null;
    public static tn5 B = null;
    public static volatile sm5 w = null;
    public static final Object x = new Object();
    public static boolean y = false;
    public static long z;
    public MotionEvent a;
    public final LinkedList b;
    public long c;
    public long d;
    public long e;
    public long f;
    public long g;
    public long h;
    public long i;
    public double j;
    public double k;
    public double l;
    public float m;
    public float n;
    public float o;
    public float p;
    public boolean q;
    public boolean r;
    public final DisplayMetrics s;
    public final String t;
    public nn5 u;
    public final HashMap v;

    public gk5(Context context) {
        this(context, false);
        this.v = new HashMap();
        this.t = "";
    }

    public static sm5 j(Context context, boolean z2) {
        if (w == null) {
            synchronized (x) {
                try {
                    if (w == null) {
                        sm5 sm5VarB = sm5.b(context, z2);
                        if (sm5VarB.p) {
                            try {
                                if (((Boolean) pr5.d.c.a(at5.n)).booleanValue()) {
                                    sm5VarB.d("hwvIMOeohSBrCWT4pVkQok22g/l0cZbbqOTmNbjObWwcwhLlaFMNibQmd2cIB1Vb", "24f7+wNdQe8HQwz0gPH2QIzxUp8iQNA20yBU7Dg74Sc=", new Class[0]);
                                }
                            } catch (IllegalStateException unused) {
                            }
                            sm5VarB.d("ysEnh8zkgcN8WwINs5FP7vGybZW2TtVSX36HO6emvdUrcCkVbC9hrF5Pe5ZSZx3i", "3LpdW89cIASEFv5WvS5ZDEWsiVGQitP33SL3WZgJ6zE=", Context.class);
                            sm5VarB.d("joxZSCFIfSio2J1Z0g3HMtlcDGNvogfMyrj1e2b+qPNv6DXnDVXfwkgCXW9zFWFC", "iJiFXDBrMwFOGpG8WmWNKc3sGwXbWv8N6fPQac0mMm0=", Context.class);
                            sm5VarB.d("tPxcLkiesd8JzrYIyuRbLGxWAQfsX+C1jrJaS2rsRu6lU/ve1b9hEzSSzo6VwqXx", "0RWQk7vrKrAXtxwBYq7T9nI/JnUnK0yiZtx30+mk7/g=", Context.class);
                            sm5VarB.d("C6OPKdOx6rUdfDdOmaUimt8yM1FrOv7bKCITdJ0Uo74WwXDfvXouJ4oz4kHBjTSk", "dTWRHHPyYq/fNXOTAS/wjayGzv2SlrSwyDcB+vX+h5Q=", Context.class);
                            sm5VarB.d("Ls+ZUCEdSGy+47NpfWc5WNy2WCTB2lhysvWY8PCvkdyqiw8HkO3XVSxwPIsY4tvv", "1yJaDnXEM3em29nHb3kYjIOvpW6Mkce5Fji3syGd7T0=", Context.class);
                            Class cls = Boolean.TYPE;
                            sm5VarB.d("vkfQoQl1Rxr7/uvSSRcOrQI31A6S/KAPW33nf5P0hYbuVy6BLjHzjUB4OEnneXoS", "SfaCE2ReDSQ3+KDKcvA6SSrX7nuWYsM/FN3ZFmlH0dA=", Context.class, cls);
                            sm5VarB.d("6CWPidOWJZFxRWI8V7yi3OiMbOhIWZX/jTayTGRwqCM0W8dtKHQOPe60TuQicfhG", "gYPijpNio6OwLgbzbH6IuWSNtvp7bCV5UMbKZJCVNdg=", Context.class);
                            sm5VarB.d("6vt+8E5GP5AwoxquDM0Y7lVJzS23/VCjNo5D8xB8rgAaaF6IhToGZhlIAUkgigHl", "jx9F7EAIAhvEI8G+/hWsHBitt0z+K8moFRn7/w45eYc=", Context.class);
                            sm5VarB.d("tVSI3GZQAGRITfe/VNiB0JAqJe5Pfq0lPruET3IJQ2F3N6dl8hPg+ZOAK3nXD45u", "1VeJuVnEfsh9S8+TnOEDCfIzscTATtniwvJaQ7/W6I8=", MotionEvent.class, DisplayMetrics.class);
                            sm5VarB.d("CkzLLxV5zSb+jeaEDnt9Q3eBrpVMtqnw6wBKNocN2YzoApdHEqHkRi4x0VOMDtd4", "nVNp1WYfnkUt4CgZM9ftj8WNocg8ldySiFlqCJaJia4=", MotionEvent.class, DisplayMetrics.class);
                            sm5VarB.d("zwwnNjW/9dn+p0q/2u+mmA6XQB8+gtknmtJMKP3tBmoncBehPCILsKxRnck9yFjA", "vpqgk7W2OO4+emKKnTSxckIsP1c64LGVSWcdsnDvr3w=", new Class[0]);
                            sm5VarB.d("5BhEc19mhLCb3gixLpO/usqpdcrz8iDHUvKRNr8tUAX9rUzF0wog6vEOJrftvcpW", "yZHUQ89G8fTgEsMNs0hBrXwZIrb4VL1iE12C/t/Y3UE=", new Class[0]);
                            sm5VarB.d("Cv0JAL9ptzpRvgIi9AFTFGn0l5MhpPgpRN4VfZybymKMuiqBn9AG0bgJaX/QotAk", "/xONYRXeBwNZknPQ1yARx5KZSPQPbfL2mKAb1nbkf2s=", new Class[0]);
                            sm5VarB.d("XFxH1z0dBuMDP7aWA+P/3WKwW9qr8sC2ASjEfciaKHfSLryjCNl4cmJgfsh2Tylb", "r0MNv9zqwvoUwASL1pBJjOA1OkDa8Kcs5NaA6VOkJEI=", new Class[0]);
                            sm5VarB.d("N0mA2OgFUnHXhnZTWHrO10/LZw/fChWm76LMkbZzvR9G3lxQkMoE65IWMn9zBWSu", "uxIInGM9FQ+1gujg5A7z9IJxIqStl6tvqqzSbuEi494=", new Class[0]);
                            sm5VarB.d("sdX902x/AS9226TxUXaqji9wP1uHqRQA8nkg2YMN1TcruTTaw008l9z5V3jZGjLO", "z3i9M2k4RJ/f7GArNBcGbUcpUFpuRmLev6S20UO7Vqs=", new Class[0]);
                            sm5VarB.d("hhtrMjcGMTQSGdrv1+l2gakNTe0Pfchc8VT5kRHtsehlafuJ8JEE4iewNV4y5I/U", "o5W1eROpLyVNcsDGW3Y0lGc2x/V+mDPvMXouv3gbW6M=", Context.class, cls, String.class);
                            sm5VarB.d("d2tnKFzXPwiZyQGi+81r0jKuUmc/wF2bs8mf3rZLUgisIeswnimQDm/skPYjpEo4", "e/DvqiTz4SkFtBEBn/3V8Pr2h2slHO4xuLOBAItCJ4w=", StackTraceElement[].class);
                            sm5VarB.d("xcWDoPM3ZfO4P10VSUmZKRTMvsXPXnglJL31bwAJBgJGdSUy2IQG17s4MILOncV2", "9rXsTdb/WXYONX554dN5CJ2eqpcy9gFPMPi8uAjaHTA=", View.class, DisplayMetrics.class, cls, cls);
                            sm5VarB.d("RjfRn/7K/Mx2/M8Fl6a7u1D5niklht4X0VG1cOixOa4SuaPG6Qd7la4v6f0IM/MO", "cZ2qwY2ZIJRch325gepGJtH7dQ9IcqmfWvaHdfiFi6Y=", Context.class, cls);
                            sm5VarB.d("uJ6tafbdnitpIiJcEDt3zh4lzBZEYeFsW45S60suhbKyZNy2K2MuNEbuksualim4", "Cv/m6MvBjdOit7tT7cC+xPCpFEqovwYj4XIOcXUxCMs=", View.class, Activity.class, cls);
                            sm5VarB.d("mkunJHFc5vhTAVOcsaNSYx7OvFB6slgbORGrA/joIDO0IYq5rQvDcAbp2AI6CPUh", "k8GEQUoJxJPI/0jAlfeUix8QD7WaaXAfMcSQAzrpgrU=", Long.TYPE);
                            sm5VarB.d("w1mRpvC09hSNbQ10UvFXagm2P4TWR/T2KztJ+buPFQZnRnjxpdFVScAm9trUP6jM", "1tXSieficgPhud4YihA+CzunTIb+yA05iyb1BkAzMoc=", new Class[0]);
                            try {
                                if (((Boolean) pr5.d.c.a(at5.r)).booleanValue()) {
                                    sm5VarB.d("WepZYnT/MXyJE28LKN26NT6D3mAA2J2spDFApE1ixrQxTNXRg7wshW7BC/EU90LT", "sjYkfzJTuYKxh1jvZaP9n5dx9JGmzJotOUC/vdvgi4M=", Context.class);
                                }
                            } catch (IllegalStateException unused2) {
                            }
                            sm5VarB.d("AZwRbSS9Tjg/vY6NNyDfd3mU35mZBbQduzRpliDRt3qUNjlKylmreq0JkiCiO6dF", "lsjUo68NMWNsPUz4dBIEYtWAZHRXaEljQLBgt48XQs4=", Context.class);
                            try {
                                if (Build.VERSION.SDK_INT >= 26) {
                                    if (((Boolean) pr5.d.c.a(at5.s)).booleanValue()) {
                                        Class cls2 = Long.TYPE;
                                        sm5VarB.d("X9PgbTHLX0FFxbl3gdPDuVwcglfXy5CDrzo8siaVNaH+OIJ6JI34Wu3QK5rLega4", "JLulXGPEHVwHK+0FG96HP9my+NvwpTQbwIaIZrjn9OU=", NetworkCapabilities.class, cls2, cls2);
                                    }
                                }
                            } catch (IllegalStateException unused3) {
                            }
                            try {
                                if (((Boolean) pr5.d.c.a(at5.k)).booleanValue()) {
                                    sm5VarB.d("RKC3mFMqGi7xOgQ7s39JMoZe9bnzGCFipcdUUf0vlgHDkBg7SvMkVmBGpwLs06ia", "8Xr1ilYJHo+oWZQAYAG91DIHBuqEmXK8yHtxL6KkyfU=", long[].class, Context.class, View.class);
                                }
                            } catch (IllegalStateException unused4) {
                            }
                        }
                        w = sm5VarB;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return w;
    }

    public static wm5 k(sm5 sm5Var, MotionEvent motionEvent, DisplayMetrics displayMetrics) throws zl5 {
        Method methodC = sm5Var.c("tVSI3GZQAGRITfe/VNiB0JAqJe5Pfq0lPruET3IJQ2F3N6dl8hPg+ZOAK3nXD45u", "1VeJuVnEfsh9S8+TnOEDCfIzscTATtniwvJaQ7/W6I8=");
        if (methodC == null || motionEvent == null) {
            throw new zl5();
        }
        try {
            return new wm5((String) methodC.invoke(null, motionEvent, displayMetrics));
        } catch (IllegalAccessException | InvocationTargetException e) {
            throw new zl5(e);
        }
    }

    public static synchronized void m(Context context, boolean z2) {
        try {
            if (y) {
                return;
            }
            z = System.currentTimeMillis() / 1000;
            w = j(context, z2);
            if (((Boolean) pr5.d.c.a(at5.s)).booleanValue()) {
                ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
                qk5 qk5Var = new qk5(0, (byte) 0);
                if (connectivityManager != null) {
                    try {
                        connectivityManager.registerDefaultNetworkCallback(new lq2(qk5Var, 3));
                    } catch (RuntimeException unused) {
                        synchronized (qk5.class) {
                            qk5Var.S = null;
                        }
                    }
                }
                A = qk5Var;
            }
            ExecutorService executorService = w.b;
            if (((Boolean) pr5.d.c.a(at5.t)).booleanValue() && executorService != null) {
                String[] strArr = tn5.e;
                tn5 tn5Var = new tn5();
                tn5Var.a = 0L;
                tn5Var.b = 0L;
                tn5Var.c = -1L;
                tn5Var.d = false;
                if (Build.VERSION.SDK_INT >= 30) {
                    try {
                        ((AppOpsManager) context.getSystemService("appops")).startWatchingActive(strArr, executorService, new qn5(tn5Var));
                    } catch (IllegalArgumentException | NoSuchMethodError unused2) {
                    }
                }
                B = tn5Var;
            }
            y = true;
        } catch (Throwable th) {
            throw th;
        }
    }

    public static final void n(List list) {
        ExecutorService executorService;
        if (w == null || (executorService = w.b) == null || list.isEmpty()) {
            return;
        }
        try {
            executorService.invokeAll(list, ((Long) pr5.d.c.a(at5.g)).longValue(), TimeUnit.MILLISECONDS);
        } catch (InterruptedException e) {
            char[] cArr = ym5.a;
            StringWriter stringWriter = new StringWriter();
            e.printStackTrace(new PrintWriter(stringWriter));
            stringWriter.toString();
        }
    }

    public final long a(StackTraceElement[] stackTraceElementArr) throws zl5 {
        Method methodC = w.c("d2tnKFzXPwiZyQGi+81r0jKuUmc/wF2bs8mf3rZLUgisIeswnimQDm/skPYjpEo4", "e/DvqiTz4SkFtBEBn/3V8Pr2h2slHO4xuLOBAItCJ4w=");
        if (methodC == null || stackTraceElementArr == null) {
            throw new zl5();
        }
        try {
            return new mk5((String) methodC.invoke(null, stackTraceElementArr)).c.longValue();
        } catch (IllegalAccessException | InvocationTargetException e) {
            throw new zl5(e);
        }
    }

    public sb6 b(Context context, View view, Activity activity) {
        tn5 tn5Var = B;
        if (tn5Var != null && tn5Var.d) {
            tn5Var.b = System.currentTimeMillis();
        }
        sb6 sb6VarM = uc5.M();
        String str = this.t;
        if (!TextUtils.isEmpty(str)) {
            sb6VarM.l(str);
        }
        l(j(context, false), sb6VarM, view, activity, true);
        return sb6VarM;
    }

    public final sb6 c(Context context, ov5 ov5Var) {
        tn5 tn5Var = B;
        if (tn5Var != null && tn5Var.d) {
            tn5Var.b = System.currentTimeMillis();
        }
        sb6 sb6VarM = uc5.M();
        String str = this.t;
        if (!TextUtils.isEmpty(str)) {
            sb6VarM.l(str);
        }
        i(j(context, false), context, sb6VarM, ov5Var);
        if (ov5Var != null && ov5Var.q()) {
            if (((Boolean) pr5.d.c.a(at5.l)).booleanValue() && !ym5.c(ov5Var.o().o())) {
                ze5 ze5VarM = df5.m();
                String strO = ov5Var.o().o();
                if (ze5VarM.T) {
                    ze5VarM.h();
                    ze5VarM.T = false;
                }
                df5.n((df5) ze5VarM.S, strO);
                df5 df5Var = (df5) ze5VarM.e();
                if (sb6VarM.T) {
                    sb6VarM.h();
                    sb6VarM.T = false;
                }
                uc5.K((uc5) sb6VarM.S, df5Var);
            }
        }
        return sb6VarM;
    }

    public sb6 d(Context context, View view, Activity activity) {
        tn5 tn5Var = B;
        if (tn5Var != null && tn5Var.d) {
            tn5Var.b = System.currentTimeMillis();
        }
        sb6 sb6VarM = uc5.M();
        sb6VarM.l(this.t);
        l(j(context, false), sb6VarM, view, activity, false);
        return sb6VarM;
    }

    public final wm5 e(MotionEvent motionEvent) throws zl5 {
        Method methodC = w.c("CkzLLxV5zSb+jeaEDnt9Q3eBrpVMtqnw6wBKNocN2YzoApdHEqHkRi4x0VOMDtd4", "nVNp1WYfnkUt4CgZM9ftj8WNocg8ldySiFlqCJaJia4=");
        if (methodC == null || motionEvent == null) {
            throw new zl5();
        }
        try {
            return new wm5((String) methodC.invoke(null, motionEvent, this.s));
        } catch (IllegalAccessException | InvocationTargetException e) {
            throw new zl5(e);
        }
    }

    public final String f(Context context, String str, int i, View view, Activity activity, byte[] bArr) {
        ov5 ov5VarM;
        yj5 yj5Var;
        String str2;
        int i2;
        int i3;
        String strA;
        int i4;
        int i5;
        sb6 sb6VarC;
        int i6;
        int i7;
        int i8 = i;
        sb6 sb6VarB = null;
        if (bArr == null || bArr.length <= 0) {
            ov5VarM = null;
        } else {
            try {
                ov5VarM = ov5.m(bArr, bb5.a());
            } catch (NullPointerException unused) {
                return Integer.toString(3);
            } catch (tb5 unused2) {
                ov5VarM = null;
            }
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        sr5 sr5Var = at5.f;
        pr5 pr5Var = pr5.d;
        boolean zBooleanValue = ((Boolean) pr5Var.c.a(sr5Var)).booleanValue();
        if (zBooleanValue) {
            yj5 yj5Var2 = w != null ? w.l : null;
            str2 = true != ((Boolean) pr5Var.c.a(at5.p)).booleanValue() ? TranslateLanguage.TELUGU : TranslateLanguage.BELARUSIAN;
            yj5Var = yj5Var2;
        } else {
            yj5Var = null;
            str2 = null;
        }
        try {
            if (i8 == 3) {
                sb6VarB = b(context, view, activity);
                this.q = true;
                i7 = 1002;
            } else {
                if (i8 == 2) {
                    sb6VarC = d(context, view, activity);
                    i6 = 1008;
                } else {
                    sb6VarC = c(context, ov5VarM);
                    i6 = 1000;
                }
                sb6VarB = sb6VarC;
                i7 = i6;
            }
            if (zBooleanValue && yj5Var != null) {
                yj5Var.a(i7, -1, System.currentTimeMillis() - jCurrentTimeMillis, str2, null);
            }
        } catch (Exception e) {
            if (zBooleanValue && yj5Var != null) {
                if (i8 == 3) {
                    i3 = 1003;
                } else {
                    if (i8 == 2) {
                        i3 = 1009;
                    } else {
                        i2 = 1001;
                        i8 = 1;
                    }
                    yj5Var.a(i2, -1, System.currentTimeMillis() - jCurrentTimeMillis, str2, e);
                }
                i2 = i3;
                yj5Var.a(i2, -1, System.currentTimeMillis() - jCurrentTimeMillis, str2, e);
            }
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        if (sb6VarB != null) {
            try {
                if (((uc5) sb6VarB.e()).c() == 0) {
                    strA = Integer.toString(5);
                } else {
                    strA = vh5.a((uc5) sb6VarB.e(), str);
                    if (zBooleanValue && yj5Var != null) {
                        if (i8 == 3) {
                            i4 = 1006;
                        } else {
                            i4 = i8 == 2 ? 1010 : 1004;
                        }
                        yj5Var.a(i4, -1, System.currentTimeMillis() - jCurrentTimeMillis2, str2, null);
                    }
                }
            } catch (Exception e2) {
                strA = Integer.toString(7);
                if (zBooleanValue && yj5Var != null) {
                    if (i8 == 3) {
                        i5 = 1007;
                    } else {
                        i5 = i8 == 2 ? 1011 : 1005;
                    }
                    yj5Var.a(i5, -1, System.currentTimeMillis() - jCurrentTimeMillis2, str2, e2);
                }
            }
        } else {
            strA = Integer.toString(5);
        }
        return strA;
    }

    public final synchronized void g(sm5 sm5Var, sb6 sb6Var) {
        MotionEvent motionEvent;
        try {
            try {
                wm5 wm5VarK = k(sm5Var, this.a, this.s);
                Long l = wm5VarK.b;
                if (l != null) {
                    long jLongValue = l.longValue();
                    if (sb6Var.T) {
                        sb6Var.h();
                        sb6Var.T = false;
                    }
                    uc5.m0((uc5) sb6Var.S, jLongValue);
                }
                Long l2 = wm5VarK.c;
                if (l2 != null) {
                    long jLongValue2 = l2.longValue();
                    if (sb6Var.T) {
                        sb6Var.h();
                        sb6Var.T = false;
                    }
                    uc5.n0((uc5) sb6Var.S, jLongValue2);
                }
                Long l3 = wm5VarK.d;
                if (l3 != null) {
                    long jLongValue3 = l3.longValue();
                    if (sb6Var.T) {
                        sb6Var.h();
                        sb6Var.T = false;
                    }
                    uc5.o0((uc5) sb6Var.S, jLongValue3);
                }
                if (this.r) {
                    Long l4 = wm5VarK.e;
                    if (l4 != null) {
                        long jLongValue4 = l4.longValue();
                        if (sb6Var.T) {
                            sb6Var.h();
                            sb6Var.T = false;
                        }
                        uc5.n((uc5) sb6Var.S, jLongValue4);
                    }
                    Long l5 = wm5VarK.f;
                    if (l5 != null) {
                        long jLongValue5 = l5.longValue();
                        if (sb6Var.T) {
                            sb6Var.h();
                            sb6Var.T = false;
                        }
                        uc5.o((uc5) sb6Var.S, jLongValue5);
                    }
                }
            } catch (zl5 unused) {
            }
            ka5 ka5VarM = ya5.m();
            if (this.c > 0) {
                DisplayMetrics displayMetrics = this.s;
                char[] cArr = ym5.a;
                if ((displayMetrics == null || displayMetrics.density == 0.0f) ? false : true) {
                    long jA = ym5.a(this.j, displayMetrics);
                    if (ka5VarM.T) {
                        ka5VarM.h();
                        ka5VarM.T = false;
                    }
                    ya5.y((ya5) ka5VarM.S, jA);
                    long jA2 = ym5.a(this.o - this.m, this.s);
                    if (ka5VarM.T) {
                        ka5VarM.h();
                        ka5VarM.T = false;
                    }
                    ya5.z((ya5) ka5VarM.S, jA2);
                    long jA3 = ym5.a(this.p - this.n, this.s);
                    if (ka5VarM.T) {
                        ka5VarM.h();
                        ka5VarM.T = false;
                    }
                    ya5.A((ya5) ka5VarM.S, jA3);
                    long jA4 = ym5.a(this.m, this.s);
                    if (ka5VarM.T) {
                        ka5VarM.h();
                        ka5VarM.T = false;
                    }
                    ya5.D((ya5) ka5VarM.S, jA4);
                    long jA5 = ym5.a(this.n, this.s);
                    if (ka5VarM.T) {
                        ka5VarM.h();
                        ka5VarM.T = false;
                    }
                    ya5.E((ya5) ka5VarM.S, jA5);
                    if (this.r && (motionEvent = this.a) != null) {
                        long jA6 = ym5.a(((this.m - this.o) + motionEvent.getRawX()) - this.a.getX(), this.s);
                        if (jA6 != 0) {
                            if (ka5VarM.T) {
                                ka5VarM.h();
                                ka5VarM.T = false;
                            }
                            ya5.B((ya5) ka5VarM.S, jA6);
                        }
                        long jA7 = ym5.a(((this.n - this.p) + this.a.getRawY()) - this.a.getY(), this.s);
                        if (jA7 != 0) {
                            if (ka5VarM.T) {
                                ka5VarM.h();
                                ka5VarM.T = false;
                            }
                            ya5.C((ya5) ka5VarM.S, jA7);
                        }
                    }
                }
            }
            try {
                wm5 wm5VarE = e(this.a);
                Long l6 = wm5VarE.b;
                if (l6 != null) {
                    long jLongValue6 = l6.longValue();
                    if (ka5VarM.T) {
                        ka5VarM.h();
                        ka5VarM.T = false;
                    }
                    ya5.n((ya5) ka5VarM.S, jLongValue6);
                }
                Long l7 = wm5VarE.c;
                if (l7 != null) {
                    long jLongValue7 = l7.longValue();
                    if (ka5VarM.T) {
                        ka5VarM.h();
                        ka5VarM.T = false;
                    }
                    ya5.o((ya5) ka5VarM.S, jLongValue7);
                }
                long jLongValue8 = wm5VarE.d.longValue();
                if (ka5VarM.T) {
                    ka5VarM.h();
                    ka5VarM.T = false;
                }
                ya5.u((ya5) ka5VarM.S, jLongValue8);
                if (this.r) {
                    Long l8 = wm5VarE.f;
                    if (l8 != null) {
                        long jLongValue9 = l8.longValue();
                        if (ka5VarM.T) {
                            ka5VarM.h();
                            ka5VarM.T = false;
                        }
                        ya5.p((ya5) ka5VarM.S, jLongValue9);
                    }
                    Long l9 = wm5VarE.e;
                    if (l9 != null) {
                        long jLongValue10 = l9.longValue();
                        if (ka5VarM.T) {
                            ka5VarM.h();
                            ka5VarM.T = false;
                        }
                        ya5.s((ya5) ka5VarM.S, jLongValue10);
                    }
                    Long l10 = wm5VarE.g;
                    if (l10 != null) {
                        int i = l10.longValue() != 0 ? 2 : 1;
                        if (ka5VarM.T) {
                            ka5VarM.h();
                            ka5VarM.T = false;
                        }
                        ya5.F((ya5) ka5VarM.S, i);
                    }
                    long j = this.d;
                    if (j > 0) {
                        DisplayMetrics displayMetrics2 = this.s;
                        char[] cArr2 = ym5.a;
                        Long lValueOf = displayMetrics2 != null && (displayMetrics2.density > 0.0f ? 1 : (displayMetrics2.density == 0.0f ? 0 : -1)) != 0 ? Long.valueOf(Math.round(this.i / j)) : null;
                        if (lValueOf != null) {
                            long jLongValue11 = lValueOf.longValue();
                            if (ka5VarM.T) {
                                ka5VarM.h();
                                ka5VarM.T = false;
                            }
                            ya5.q((ya5) ka5VarM.S, jLongValue11);
                        } else {
                            if (ka5VarM.T) {
                                ka5VarM.h();
                                ka5VarM.T = false;
                            }
                            ya5.r((ya5) ka5VarM.S);
                        }
                        long jRound = Math.round(this.h / this.d);
                        if (ka5VarM.T) {
                            ka5VarM.h();
                            ka5VarM.T = false;
                        }
                        ya5.t((ya5) ka5VarM.S, jRound);
                    }
                    Long l11 = wm5VarE.j;
                    if (l11 != null) {
                        long jLongValue12 = l11.longValue();
                        if (ka5VarM.T) {
                            ka5VarM.h();
                            ka5VarM.T = false;
                        }
                        ya5.w((ya5) ka5VarM.S, jLongValue12);
                    }
                    Long l12 = wm5VarE.k;
                    if (l12 != null) {
                        long jLongValue13 = l12.longValue();
                        if (ka5VarM.T) {
                            ka5VarM.h();
                            ka5VarM.T = false;
                        }
                        ya5.v((ya5) ka5VarM.S, jLongValue13);
                    }
                    Long l13 = wm5VarE.l;
                    if (l13 != null) {
                        int i2 = l13.longValue() != 0 ? 2 : 1;
                        if (ka5VarM.T) {
                            ka5VarM.h();
                            ka5VarM.T = false;
                        }
                        ya5.G((ya5) ka5VarM.S, i2);
                    }
                }
            } catch (zl5 unused2) {
            }
            long j2 = this.g;
            if (j2 > 0) {
                if (ka5VarM.T) {
                    ka5VarM.h();
                    ka5VarM.T = false;
                }
                ya5.x((ya5) ka5VarM.S, j2);
            }
            ya5 ya5Var = (ya5) ka5VarM.e();
            if (sb6Var.T) {
                sb6Var.h();
                sb6Var.T = false;
            }
            uc5.A((uc5) sb6Var.S, ya5Var);
            long j3 = this.c;
            if (j3 > 0) {
                if (sb6Var.T) {
                    sb6Var.h();
                    sb6Var.T = false;
                }
                uc5.r((uc5) sb6Var.S, j3);
            }
            long j4 = this.d;
            if (j4 > 0) {
                if (sb6Var.T) {
                    sb6Var.h();
                    sb6Var.T = false;
                }
                uc5.q((uc5) sb6Var.S, j4);
            }
            long j5 = this.e;
            if (j5 > 0) {
                if (sb6Var.T) {
                    sb6Var.h();
                    sb6Var.T = false;
                }
                uc5.p((uc5) sb6Var.S, j5);
            }
            long j6 = this.f;
            if (j6 > 0) {
                if (sb6Var.T) {
                    sb6Var.h();
                    sb6Var.T = false;
                }
                uc5.s((uc5) sb6Var.S, j6);
            }
            try {
                int size = this.b.size() - 1;
                if (size > 0) {
                    if (sb6Var.T) {
                        sb6Var.h();
                        sb6Var.T = false;
                    }
                    uc5.C((uc5) sb6Var.S);
                    for (int i3 = 0; i3 < size; i3++) {
                        wm5 wm5VarK2 = k(w, (MotionEvent) this.b.get(i3), this.s);
                        ka5 ka5VarM2 = ya5.m();
                        long jLongValue14 = wm5VarK2.b.longValue();
                        if (ka5VarM2.T) {
                            ka5VarM2.h();
                            ka5VarM2.T = false;
                        }
                        ya5.n((ya5) ka5VarM2.S, jLongValue14);
                        long jLongValue15 = wm5VarK2.c.longValue();
                        if (ka5VarM2.T) {
                            ka5VarM2.h();
                            ka5VarM2.T = false;
                        }
                        ya5.o((ya5) ka5VarM2.S, jLongValue15);
                        ya5 ya5Var2 = (ya5) ka5VarM2.e();
                        if (sb6Var.T) {
                            sb6Var.h();
                            sb6Var.T = false;
                        }
                        uc5.B((uc5) sb6Var.S, ya5Var2);
                    }
                }
            } catch (zl5 unused3) {
                if (sb6Var.T) {
                    sb6Var.h();
                    sb6Var.T = false;
                }
                uc5.C((uc5) sb6Var.S);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public abstract ArrayList h(sm5 sm5Var, Context context, sb6 sb6Var, ov5 ov5Var);

    public void i(sm5 sm5Var, Context context, sb6 sb6Var, ov5 ov5Var) {
        if (sm5Var.b == null) {
            return;
        }
        n(h(sm5Var, context, sb6Var, ov5Var));
    }

    public final void l(sm5 sm5Var, sb6 sb6Var, View view, Activity activity, boolean z2) {
        List listAsList;
        View view2;
        if (sm5Var.p) {
            g(sm5Var, sb6Var);
            ArrayList arrayList = new ArrayList();
            if (sm5Var.b != null) {
                int iA = sm5Var.a();
                arrayList.add(new no5(sm5Var, sb6Var));
                arrayList.add(new go5(sm5Var, sb6Var, iA, 2));
                arrayList.add(new jo5(sm5Var, sb6Var, z, iA));
                arrayList.add(new go5(sm5Var, sb6Var, iA, 0));
                arrayList.add(new go5(sm5Var, sb6Var, iA, 8));
                arrayList.add(new go5(sm5Var, sb6Var, iA, 9));
                arrayList.add(new go5(sm5Var, sb6Var, iA, 1));
                arrayList.add(new go5(sm5Var, sb6Var, iA, 6));
                arrayList.add(new go5(sm5Var, sb6Var, iA, 12));
                arrayList.add(new go5(sm5Var, sb6Var, iA, 5));
                arrayList.add(new go5(sm5Var, sb6Var, iA, 11));
                arrayList.add(new fp5(sm5Var, sb6Var, iA, new Throwable().getStackTrace()));
                arrayList.add(new fp5(sm5Var, sb6Var, iA, view));
                arrayList.add(new ip5(sm5Var, sb6Var, iA));
                sr5 sr5Var = at5.h;
                pr5 pr5Var = pr5.d;
                ws5 ws5Var = pr5Var.c;
                ws5 ws5Var2 = pr5Var.c;
                if (((Boolean) ws5Var.a(sr5Var)).booleanValue()) {
                    view2 = view;
                    arrayList.add(new vn5(sm5Var, sb6Var, iA, view2, activity));
                } else {
                    view2 = view;
                }
                if (((Boolean) ws5Var2.a(at5.v)).booleanValue()) {
                    arrayList.add(new go5(sm5Var, sb6Var, iA, 4));
                }
                if (!z2) {
                    try {
                        if (((Boolean) ws5Var2.a(at5.k)).booleanValue()) {
                            arrayList.add(new vn5(sm5Var, sb6Var, iA, this.v, view2));
                        }
                    } catch (IllegalStateException unused) {
                    }
                } else if (((Boolean) ws5Var2.a(at5.j)).booleanValue()) {
                    arrayList.add(new wp5(sm5Var, sb6Var, iA, this.u));
                }
            }
            listAsList = arrayList;
        } else {
            sb6Var.i(16384L);
            listAsList = Arrays.asList(new no5(sm5Var, sb6Var));
        }
        n(listAsList);
    }

    public gk5(Context context, boolean z2) {
        this.b = new LinkedList();
        this.c = 0L;
        this.d = 0L;
        this.e = 0L;
        this.f = 0L;
        this.g = 0L;
        this.h = 0L;
        this.i = 0L;
        this.q = false;
        this.r = false;
        try {
            if (((Boolean) pr5.d.c.a(at5.p)).booleanValue()) {
                vh5.b();
            } else {
                ni5.d(w);
            }
            this.s = context.getResources().getDisplayMetrics();
        } catch (Throwable unused) {
        }
    }

    public gk5(Context context, int i) {
        this(context, false);
        this.v = new HashMap();
        this.t = "h.3.2.2/n.android.3.2.2";
    }
}
