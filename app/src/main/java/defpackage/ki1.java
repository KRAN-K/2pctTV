package defpackage;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.SystemClock;
import android.util.SparseIntArray;
import androidx.media3.exoplayer.ima.ImaAdsLoader;
import com.google.android.gms.common.api.GoogleApiActivity;
import com.google.android.gms.common.api.Status;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ki1 implements Handler.Callback {
    public static final Status f0 = new Status(4, "Sign-out occurred while this API call was in progress.", null, null);
    public static final Status g0 = new Status(4, "The user must be signed in to make this API call.", null, null);
    public static final Object h0 = new Object();
    public static ki1 i0;
    public long R;
    public boolean S;
    public p94 T;
    public n95 U;
    public final Context V;
    public final fi1 W;
    public final v06 X;
    public final AtomicInteger Y;
    public final AtomicInteger Z;
    public final ConcurrentHashMap a0;
    public final vg b0;
    public final vg c0;
    public final ui3 d0;
    public volatile boolean e0;

    public ki1(Context context, Looper looper) {
        fi1 fi1Var = fi1.d;
        this.R = ImaAdsLoader.Builder.DEFAULT_AD_PRELOAD_TIMEOUT_MS;
        this.S = false;
        this.Y = new AtomicInteger(1);
        this.Z = new AtomicInteger(0);
        this.a0 = new ConcurrentHashMap(5, 0.75f, 1);
        this.b0 = new vg(0);
        this.c0 = new vg(0);
        this.e0 = true;
        this.V = context;
        ui3 ui3Var = new ui3(looper, this);
        Looper.getMainLooper();
        this.d0 = ui3Var;
        this.W = fi1Var;
        this.X = new v06(16);
        PackageManager packageManager = context.getPackageManager();
        if (a96.d == null) {
            a96.d = Boolean.valueOf(y16.d() && packageManager.hasSystemFeature("android.hardware.type.automotive"));
        }
        if (a96.d.booleanValue()) {
            this.e0 = false;
        }
        ui3Var.sendMessage(ui3Var.obtainMessage(6));
    }

    public static Status c(sc scVar, yg0 yg0Var) {
        return new Status(17, sc0.g("API: ", scVar.b.b, " is not available on this device. Connection failed with: ", String.valueOf(yg0Var)), yg0Var.T, yg0Var);
    }

    public static ki1 f(Context context) {
        ki1 ki1Var;
        HandlerThread handlerThread;
        synchronized (h0) {
            if (i0 == null) {
                synchronized (bi1.a) {
                    try {
                        handlerThread = bi1.c;
                        if (handlerThread == null) {
                            HandlerThread handlerThread2 = new HandlerThread("GoogleApiHandler", 9);
                            bi1.c = handlerThread2;
                            handlerThread2.start();
                            handlerThread = bi1.c;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                Looper looper = handlerThread.getLooper();
                Context applicationContext = context.getApplicationContext();
                Object obj = fi1.c;
                i0 = new ki1(applicationContext, looper);
            }
            ki1Var = i0;
        }
        return ki1Var;
    }

    public final boolean a() {
        if (this.S) {
            return false;
        }
        in3 in3Var = (in3) hn3.u().S;
        if (in3Var != null && !in3Var.S) {
            return false;
        }
        int i = ((SparseIntArray) this.X.S).get(203400000, -1);
        return i == -1 || i == 0;
    }

    public final boolean b(yg0 yg0Var, int i) {
        boolean zBooleanValue;
        PendingIntent activity;
        Boolean bool;
        fi1 fi1Var = this.W;
        Context context = this.V;
        fi1Var.getClass();
        synchronized (gv1.class) {
            try {
                Context applicationContext = context.getApplicationContext();
                Context context2 = gv1.a;
                if (context2 == null || (bool = gv1.b) == null || context2 != applicationContext) {
                    gv1.b = null;
                    if (y16.d()) {
                        gv1.b = Boolean.valueOf(applicationContext.getPackageManager().isInstantApp());
                    } else {
                        try {
                            context.getClassLoader().loadClass("com.google.android.instantapps.supervisor.InstantAppsRuntime");
                            gv1.b = Boolean.TRUE;
                        } catch (ClassNotFoundException unused) {
                            gv1.b = Boolean.FALSE;
                        }
                    }
                    gv1.a = applicationContext;
                    zBooleanValue = gv1.b.booleanValue();
                } else {
                    zBooleanValue = bool.booleanValue();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (zBooleanValue) {
            return false;
        }
        int i2 = yg0Var.S;
        if ((i2 == 0 || yg0Var.T == null) ? false : true) {
            activity = yg0Var.T;
        } else {
            Intent intentB = fi1Var.b(context, i2, null);
            activity = intentB != null ? PendingIntent.getActivity(context, 0, intentB, 201326592) : null;
        }
        if (activity == null) {
            return false;
        }
        int i3 = yg0Var.S;
        int i4 = GoogleApiActivity.S;
        Intent intent = new Intent(context, (Class<?>) GoogleApiActivity.class);
        intent.putExtra("pending_intent", activity);
        intent.putExtra("failing_client_id", i);
        intent.putExtra("notify_manager", true);
        fi1Var.g(context, i3, PendingIntent.getActivity(context, 0, intent, o95.a | 134217728));
        return true;
    }

    public final k85 d(ei1 ei1Var) {
        sc apiKey = ei1Var.getApiKey();
        ConcurrentHashMap concurrentHashMap = this.a0;
        k85 k85Var = (k85) concurrentHashMap.get(apiKey);
        if (k85Var == null) {
            k85Var = new k85(this, ei1Var);
            concurrentHashMap.put(apiKey, k85Var);
        }
        if (k85Var.f.requiresSignIn()) {
            this.c0.add(apiKey);
        }
        k85Var.l();
        return k85Var;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x004a  */
    public final void e(i94 i94Var, int i, ei1 ei1Var) {
        s85 s85Var;
        ki1 ki1Var;
        if (i != 0) {
            sc apiKey = ei1Var.getApiKey();
            if (a()) {
                in3 in3Var = (in3) hn3.u().S;
                boolean z = true;
                if (in3Var != null) {
                    if (in3Var.S) {
                        boolean z2 = in3Var.T;
                        k85 k85Var = (k85) this.a0.get(apiKey);
                        if (k85Var != null) {
                            Object obj = k85Var.f;
                            if (obj instanceof tr) {
                                tr trVar = (tr) obj;
                                if (!trVar.hasConnectionInfo() || trVar.isConnecting()) {
                                    z = z2;
                                } else {
                                    eh0 eh0VarA = s85.a(k85Var, trVar, i);
                                    if (eh0VarA != null) {
                                        k85Var.p++;
                                        z = eh0VarA.T;
                                    }
                                }
                            }
                        } else {
                            z = z2;
                        }
                    }
                    s85Var = null;
                    ki1Var = this;
                }
                ki1Var = this;
                s85Var = new s85(ki1Var, i, apiKey, z ? System.currentTimeMillis() : 0L, z ? SystemClock.elapsedRealtime() : 0L);
            } else {
                s85Var = null;
                ki1Var = this;
            }
            if (s85Var != null) {
                pi6 pi6Var = i94Var.a;
                ui3 ui3Var = ki1Var.d0;
                ui3Var.getClass();
                pi6Var.c(new ha(ui3Var), s85Var);
            }
        }
    }

    public final pi6 g(ei1 ei1Var, qi3 qi3Var, xu4 xu4Var, Runnable runnable) {
        i94 i94Var = new i94();
        e(i94Var, qi3Var.d, ei1Var);
        u85 u85Var = new u85(new h95(new v85(qi3Var, xu4Var, runnable), i94Var), this.Z.get(), ei1Var);
        ui3 ui3Var = this.d0;
        ui3Var.sendMessage(ui3Var.obtainMessage(8, u85Var));
        return i94Var.a;
    }

    public final void h(yg0 yg0Var, int i) {
        if (b(yg0Var, i)) {
            return;
        }
        ui3 ui3Var = this.d0;
        ui3Var.sendMessage(ui3Var.obtainMessage(5, i, 0, yg0Var));
    }

    /* JADX WARN: Code duplicated, block: B:164:0x0324  */
    /* JADX WARN: Code duplicated, block: B:166:0x032a  */
    /* JADX WARN: Code duplicated, block: B:168:0x0348  */
    /* JADX WARN: Code duplicated, block: B:170:0x0352  */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r2v6 k85, still in use, count: 2, list:
          (r2v6 k85) from 0x031c: IGET (r2v6 k85) A[WRAPPED] (LINE:797) k85.k int
          (r2v6 k85) from 0x0322: PHI (r2 I:??) = (r2v3 k85), (r2v6 k85) binds: [B:162:0x0321, B:219:0x0322] A[DONT_GENERATE, DONT_INLINE]
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
        	at jadx.core.dex.visitors.regions.TernaryMod.makeTernaryInsn(TernaryMod.java:132)
        	at jadx.core.dex.visitors.regions.TernaryMod.processRegion(TernaryMod.java:67)
        	at jadx.core.dex.visitors.regions.TernaryMod.enterRegion(TernaryMod.java:50)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:96)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.TernaryMod.process(TernaryMod.java:36)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.process(IfRegionVisitor.java:44)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.visit(IfRegionVisitor.java:30)
        */
    @Override // android.os.Handler.Callback
    public final boolean handleMessage(android.os.Message r12) {
        /*
            Method dump skipped, instruction units count: 1072
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ki1.handleMessage(android.os.Message):boolean");
    }
}
