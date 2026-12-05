package defpackage;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import com.bumptech.glide.a;
import java.util.ArrayList;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class nk3 implements ComponentCallbacks2, b32 {
    public static final sk3 c0;
    public final a R;
    public final Context S;
    public final s22 T;
    public final ea U;
    public final qk3 V;
    public final d94 W;
    public final s4 X;
    public final Handler Y;
    public final gh0 Z;
    public final CopyOnWriteArrayList a0;
    public final sk3 b0;

    static {
        sk3 sk3Var = (sk3) new sk3().c(Bitmap.class);
        sk3Var.d0 = true;
        c0 = sk3Var;
        ((sk3) new sk3().c(dh1.class)).d0 = true;
    }

    public nk3(a aVar, s22 s22Var, qk3 qk3Var, Context context) {
        sk3 sk3Var;
        ea eaVar = new ea(9);
        im0 im0Var = aVar.X;
        this.W = new d94();
        s4 s4Var = new s4(this, 22);
        this.X = s4Var;
        Handler handler = new Handler(Looper.getMainLooper());
        this.Y = handler;
        this.R = aVar;
        this.T = s22Var;
        this.V = qk3Var;
        this.U = eaVar;
        this.S = context;
        Context applicationContext = context.getApplicationContext();
        sp5 sp5Var = new sp5((Object) this, (Object) eaVar, false);
        im0Var.getClass();
        boolean z = yf3.a(applicationContext, "android.permission.ACCESS_NETWORK_STATE") == 0;
        Log.isLoggable("ConnectivityMonitor", 3);
        gh0 sp0Var = z ? new sp0(applicationContext, sp5Var) : new ts2();
        this.Z = sp0Var;
        char[] cArr = jw4.a;
        if (Looper.myLooper() == Looper.getMainLooper()) {
            s22Var.d(this);
        } else {
            handler.post(s4Var);
        }
        s22Var.d(sp0Var);
        this.a0 = new CopyOnWriteArrayList(aVar.T.d);
        qh1 qh1Var = aVar.T;
        synchronized (qh1Var) {
            try {
                if (qh1Var.h == null) {
                    qh1Var.c.getClass();
                    sk3 sk3Var2 = new sk3();
                    sk3Var2.d0 = true;
                    qh1Var.h = sk3Var2;
                }
                sk3Var = qh1Var.h;
            } catch (Throwable th) {
                throw th;
            }
        }
        synchronized (this) {
            sk3 sk3Var3 = (sk3) sk3Var.clone();
            if (sk3Var3.d0 && !sk3Var3.e0) {
                throw new IllegalStateException("You cannot auto lock an already locked options object, try clone() first");
            }
            sk3Var3.e0 = true;
            sk3Var3.d0 = true;
            this.b0 = sk3Var3;
        }
        synchronized (aVar.Y) {
            try {
                if (aVar.Y.contains(this)) {
                    throw new IllegalStateException("Cannot register already registered manager");
                }
                aVar.Y.add(this);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // defpackage.b32
    public final synchronized void d() {
        try {
            this.W.d();
            ArrayList arrayListD = jw4.d(this.W.R);
            int size = arrayListD.size();
            int i = 0;
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayListD.get(i2);
                i2++;
                k((a94) obj);
            }
            this.W.R.clear();
            ea eaVar = this.U;
            ArrayList arrayListD2 = jw4.d((Set) eaVar.T);
            int size2 = arrayListD2.size();
            while (i < size2) {
                Object obj2 = arrayListD2.get(i);
                i++;
                eaVar.k((ek3) obj2);
            }
            ((ArrayList) eaVar.U).clear();
            this.T.c(this);
            this.T.c(this.Z);
            this.Y.removeCallbacks(this.X);
            a aVar = this.R;
            synchronized (aVar.Y) {
                if (!aVar.Y.contains(this)) {
                    throw new IllegalStateException("Cannot unregister not yet registered manager");
                }
                aVar.Y.remove(this);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // defpackage.b32
    public final synchronized void e() {
        l();
        this.W.e();
    }

    @Override // defpackage.b32
    public final synchronized void j() {
        m();
        this.W.j();
    }

    public final void k(a94 a94Var) {
        if (a94Var == null) {
            return;
        }
        boolean zN = n(a94Var);
        ek3 ek3VarH = a94Var.h();
        if (zN) {
            return;
        }
        a aVar = this.R;
        synchronized (aVar.Y) {
            try {
                ArrayList arrayList = aVar.Y;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    if (((nk3) obj).n(a94Var)) {
                        return;
                    }
                }
                if (ek3VarH != null) {
                    a94Var.f(null);
                    ((aw3) ek3VarH).c();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final synchronized void l() {
        ea eaVar = this.U;
        eaVar.S = true;
        ArrayList arrayListD = jw4.d((Set) eaVar.T);
        int size = arrayListD.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayListD.get(i);
            i++;
            aw3 aw3Var = (aw3) ((ek3) obj);
            if (aw3Var.f()) {
                synchronized (aw3Var.b) {
                    try {
                        if (aw3Var.f()) {
                            aw3Var.c();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                ((ArrayList) eaVar.U).add(aw3Var);
            }
        }
    }

    public final synchronized void m() {
        ea eaVar = this.U;
        int i = 0;
        eaVar.S = false;
        ArrayList arrayListD = jw4.d((Set) eaVar.T);
        int size = arrayListD.size();
        while (i < size) {
            Object obj = arrayListD.get(i);
            i++;
            aw3 aw3Var = (aw3) ((ek3) obj);
            if (!aw3Var.e() && !aw3Var.f()) {
                aw3Var.a();
            }
        }
        ((ArrayList) eaVar.U).clear();
    }

    public final synchronized boolean n(a94 a94Var) {
        ek3 ek3VarH = a94Var.h();
        if (ek3VarH == null) {
            return true;
        }
        if (!this.U.k(ek3VarH)) {
            return false;
        }
        this.W.R.remove(a94Var);
        a94Var.f(null);
        return true;
    }

    public final synchronized String toString() {
        return super.toString() + "{tracker=" + this.U + ", treeNode=" + this.V + "}";
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
    }

    @Override // android.content.ComponentCallbacks2
    public final void onTrimMemory(int i) {
    }
}
