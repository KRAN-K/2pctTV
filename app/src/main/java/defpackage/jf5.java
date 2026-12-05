package defpackage;

import android.os.Looper;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class jf5 {
    public static final Object i = new Object();
    public final a72 a;
    public final long b;
    public final String c;
    public cf5 g;
    public ii4 h;
    public long e = -1;
    public long f = 0;
    public final ui3 d = new ui3(Looper.getMainLooper(), 4);

    public jf5(long j, String str) {
        this.b = j;
        this.c = str;
        this.a = new a72("RequestTracker", str);
    }

    public final void a(long j, cf5 cf5Var) {
        cf5 cf5Var2;
        long j2;
        long j3;
        long jCurrentTimeMillis = System.currentTimeMillis();
        Object obj = i;
        synchronized (obj) {
            cf5Var2 = this.g;
            j2 = this.e;
            j3 = this.f;
            this.e = j;
            this.g = cf5Var;
            this.f = jCurrentTimeMillis;
        }
        if (cf5Var2 != null) {
            cf5Var2.a(this.c, j2, j3, jCurrentTimeMillis);
        }
        synchronized (obj) {
            try {
                ii4 ii4Var = this.h;
                if (ii4Var != null) {
                    this.d.removeCallbacks(ii4Var);
                }
                ii4 ii4Var2 = new ii4(this, 8);
                this.h = ii4Var2;
                this.d.postDelayed(ii4Var2, this.b);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b(long j, int i2, re5 re5Var) {
        synchronized (i) {
            try {
                if (c(j)) {
                    Locale locale = Locale.ROOT;
                    e(re5Var, "request " + j + " completed", i2);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean c(long j) {
        boolean z;
        synchronized (i) {
            long j2 = this.e;
            z = false;
            if (j2 != -1 && j2 == j) {
                z = true;
            }
        }
        return z;
    }

    public final boolean d() {
        boolean z;
        synchronized (i) {
            z = this.e != -1;
        }
        return z;
    }

    public final void e(Object obj, String str, int i2) {
        this.a.a(str, new Object[0]);
        Object obj2 = i;
        synchronized (obj2) {
            try {
                if (this.g != null) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    cf5 cf5Var = this.g;
                    k26.h(cf5Var);
                    cf5Var.h(this.c, this.e, i2, obj, this.f, jCurrentTimeMillis);
                }
                this.e = -1L;
                this.g = null;
                synchronized (obj2) {
                    try {
                        ii4 ii4Var = this.h;
                        if (ii4Var != null) {
                            this.d.removeCallbacks(ii4Var);
                            this.h = null;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final boolean f(int i2) {
        synchronized (i) {
            try {
                if (!d()) {
                    return false;
                }
                Locale locale = Locale.ROOT;
                e(null, "clearing request " + this.e, i2);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
