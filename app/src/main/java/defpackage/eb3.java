package defpackage;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.PowerManager;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.foreground.SystemForegroundService;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class eb3 implements hc1 {
    public static final String l = z62.e("Processor");
    public final Context b;
    public final hg0 c;
    public final i65 d;
    public final WorkDatabase e;
    public final HashMap g = new HashMap();
    public final HashMap f = new HashMap();
    public final HashSet i = new HashSet();
    public final ArrayList j = new ArrayList();
    public PowerManager.WakeLock a = null;
    public final Object k = new Object();
    public final HashMap h = new HashMap();

    public eb3(Context context, hg0 hg0Var, i65 i65Var, WorkDatabase workDatabase) {
        this.b = context;
        this.c = hg0Var;
        this.d = i65Var;
        this.e = workDatabase;
    }

    public static boolean d(y65 y65Var, int i) {
        if (y65Var == null) {
            z62.d().getClass();
            return false;
        }
        y65Var.h0 = i;
        y65Var.h();
        y65Var.g0.cancel(true);
        if (y65Var.U == null || !(y65Var.g0.R instanceof e0)) {
            Objects.toString(y65Var.T);
            z62.d().getClass();
        } else {
            y65Var.U.e(i);
        }
        z62.d().getClass();
        return true;
    }

    public final void a(y51 y51Var) {
        synchronized (this.k) {
            this.j.add(y51Var);
        }
    }

    public final y65 b(String str) {
        y65 y65Var = (y65) this.f.remove(str);
        boolean z = y65Var != null;
        if (!z) {
            y65Var = (y65) this.g.remove(str);
        }
        this.h.remove(str);
        if (z) {
            synchronized (this.k) {
                try {
                    if (this.f.isEmpty()) {
                        Context context = this.b;
                        String str2 = j74.a0;
                        Intent intent = new Intent(context, (Class<?>) SystemForegroundService.class);
                        intent.setAction("ACTION_STOP_FOREGROUND");
                        try {
                            this.b.startService(intent);
                        } catch (Throwable th) {
                            z62.d().b(l, "Unable to stop foreground service", th);
                        }
                        PowerManager.WakeLock wakeLock = this.a;
                        if (wakeLock != null) {
                            wakeLock.release();
                            this.a = null;
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return y65Var;
    }

    public final y65 c(String str) {
        y65 y65Var = (y65) this.f.get(str);
        return y65Var == null ? (y65) this.g.get(str) : y65Var;
    }

    public final boolean e(String str) {
        boolean z;
        synchronized (this.k) {
            z = c(str) != null;
        }
        return z;
    }

    public final void f(y51 y51Var) {
        synchronized (this.k) {
            this.j.remove(y51Var);
        }
    }

    public final void g(String str, fc1 fc1Var) {
        synchronized (this.k) {
            try {
                z62.d().getClass();
                y65 y65Var = (y65) this.g.remove(str);
                if (y65Var != null) {
                    if (this.a == null) {
                        PowerManager.WakeLock wakeLockA = z25.a(this.b, "ProcessorForegroundLck");
                        this.a = wakeLockA;
                        wakeLockA.acquire();
                    }
                    this.f.put(str, y65Var);
                    Intent intentD = j74.d(this.b, wv1.a(y65Var.T), fc1Var);
                    Context context = this.b;
                    if (Build.VERSION.SDK_INT >= 26) {
                        jj0.b(context, intentD);
                    } else {
                        context.startService(intentD);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean h(a04 a04Var, k65 k65Var) {
        d65 d65Var = a04Var.a;
        final String str = d65Var.a;
        final ArrayList arrayList = new ArrayList();
        q65 q65Var = (q65) this.e.n(new Callable() { // from class: db3
            @Override // java.util.concurrent.Callable
            public final Object call() {
                WorkDatabase workDatabase = this.a.e;
                t65 t65VarU = workDatabase.u();
                String str2 = str;
                arrayList.addAll(t65VarU.m(str2));
                return workDatabase.t().i(str2);
            }
        });
        if (q65Var == null) {
            z62 z62VarD = z62.d();
            d65Var.toString();
            z62VarD.getClass();
            ((jw1) this.d.d).execute(new mz0(this, d65Var, 24));
            return false;
        }
        synchronized (this.k) {
            try {
                if (e(str)) {
                    Set set = (Set) this.h.get(str);
                    if (((a04) set.iterator().next()).a.b == d65Var.b) {
                        set.add(a04Var);
                        z62 z62VarD2 = z62.d();
                        d65Var.toString();
                        z62VarD2.getClass();
                    } else {
                        ((jw1) this.d.d).execute(new mz0(this, d65Var, 24));
                    }
                    return false;
                }
                if (q65Var.t != d65Var.b) {
                    ((jw1) this.d.d).execute(new mz0(this, d65Var, 24));
                    return false;
                }
                Context context = this.b;
                hg0 hg0Var = this.c;
                i65 i65Var = this.d;
                WorkDatabase workDatabase = this.e;
                qi4 qi4Var = new qi4();
                new k65(18, (byte) 0);
                qi4Var.R = context.getApplicationContext();
                qi4Var.T = i65Var;
                qi4Var.S = this;
                qi4Var.U = hg0Var;
                qi4Var.V = workDatabase;
                qi4Var.W = q65Var;
                qi4Var.X = arrayList;
                y65 y65Var = new y65(qi4Var);
                eu3 eu3Var = y65Var.f0;
                eu3Var.a(new q7(this, eu3Var, y65Var, 29), (jw1) this.d.d);
                this.g.put(str, y65Var);
                HashSet hashSet = new HashSet();
                hashSet.add(a04Var);
                this.h.put(str, hashSet);
                ((id) this.d.a).execute(y65Var);
                z62 z62VarD3 = z62.d();
                d65Var.toString();
                z62VarD3.getClass();
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
