package defpackage;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.PowerManager;
import androidx.work.impl.background.systemalarm.SystemAlarmService;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class gt0 implements ou2, u65 {
    public final Context R;
    public final int S;
    public final d65 T;
    public final h74 U;
    public final yb4 V;
    public final Object W;
    public int X;
    public final id Y;
    public final jw1 Z;
    public PowerManager.WakeLock a0;
    public boolean b0;
    public final a04 c0;
    public final a61 d0;
    public volatile gx1 e0;

    static {
        z62.e("DelayMetCommandHandler");
    }

    public gt0(Context context, int i, h74 h74Var, a04 a04Var) {
        this.R = context;
        this.S = i;
        this.U = h74Var;
        this.T = a04Var.a;
        this.c0 = a04Var;
        r74 r74Var = h74Var.V.l;
        i65 i65Var = h74Var.S;
        this.Y = (id) i65Var.a;
        this.Z = (jw1) i65Var.d;
        this.d0 = (a61) i65Var.b;
        this.V = new yb4(r74Var);
        this.b0 = false;
        this.X = 0;
        this.W = new Object();
    }

    public static void b(gt0 gt0Var) {
        int i = gt0Var.S;
        jw1 jw1Var = gt0Var.Z;
        Context context = gt0Var.R;
        h74 h74Var = gt0Var.U;
        d65 d65Var = gt0Var.T;
        if (gt0Var.X >= 2) {
            z62.d().getClass();
            return;
        }
        gt0Var.X = 2;
        z62.d().getClass();
        Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
        intent.setAction("ACTION_STOP_WORK");
        pd0.d(intent, d65Var);
        jw1Var.execute(new af(h74Var, intent, i, 3));
        if (!h74Var.U.e(d65Var.a)) {
            z62.d().getClass();
            return;
        }
        z62.d().getClass();
        Intent intent2 = new Intent(context, (Class<?>) SystemAlarmService.class);
        intent2.setAction("ACTION_SCHEDULE_WORK");
        pd0.d(intent2, d65Var);
        jw1Var.execute(new af(h74Var, intent2, i, 3));
    }

    public static void c(gt0 gt0Var) {
        if (gt0Var.X != 0) {
            z62 z62VarD = z62.d();
            Objects.toString(gt0Var.T);
            z62VarD.getClass();
            return;
        }
        gt0Var.X = 1;
        z62 z62VarD2 = z62.d();
        Objects.toString(gt0Var.T);
        z62VarD2.getClass();
        if (!gt0Var.U.U.h(gt0Var.c0, null)) {
            gt0Var.d();
            return;
        }
        w65 w65Var = gt0Var.U.T;
        d65 d65Var = gt0Var.T;
        synchronized (w65Var.d) {
            z62 z62VarD3 = z62.d();
            Objects.toString(d65Var);
            z62VarD3.getClass();
            w65Var.a(d65Var);
            v65 v65Var = new v65(w65Var, d65Var);
            w65Var.b.put(d65Var, v65Var);
            w65Var.c.put(d65Var, gt0Var);
            ((Handler) w65Var.a.S).postDelayed(v65Var, 600000L);
        }
    }

    @Override // defpackage.ou2
    public final void a(q65 q65Var, qi0 qi0Var) {
        boolean z = qi0Var instanceof oi0;
        id idVar = this.Y;
        if (z) {
            idVar.execute(new ft0(this, 1));
        } else {
            idVar.execute(new ft0(this, 0));
        }
    }

    public final void d() {
        synchronized (this.W) {
            try {
                if (this.e0 != null) {
                    this.e0.d(null);
                }
                this.U.T.a(this.T);
                PowerManager.WakeLock wakeLock = this.a0;
                if (wakeLock != null && wakeLock.isHeld()) {
                    z62 z62VarD = z62.d();
                    Objects.toString(this.a0);
                    Objects.toString(this.T);
                    z62VarD.getClass();
                    this.a0.release();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void e() {
        String str = this.T.a;
        this.a0 = z25.a(this.R, str + " (" + this.S + ")");
        z62 z62VarD = z62.d();
        Objects.toString(this.a0);
        z62VarD.getClass();
        this.a0.acquire();
        q65 q65VarI = this.U.V.e.t().i(str);
        if (q65VarI == null) {
            this.Y.execute(new ft0(this, 0));
            return;
        }
        boolean zB = q65VarI.b();
        this.b0 = zB;
        if (zB) {
            this.e0 = w55.a(this.V, q65VarI, this.d0, this);
        } else {
            z62.d().getClass();
            this.Y.execute(new ft0(this, 1));
        }
    }

    public final void f(boolean z) {
        z62 z62VarD = z62.d();
        d65 d65Var = this.T;
        Objects.toString(d65Var);
        z62VarD.getClass();
        d();
        int i = this.S;
        h74 h74Var = this.U;
        jw1 jw1Var = this.Z;
        Context context = this.R;
        if (z) {
            Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
            intent.setAction("ACTION_SCHEDULE_WORK");
            pd0.d(intent, d65Var);
            jw1Var.execute(new af(h74Var, intent, i, 3));
        }
        if (this.b0) {
            Intent intent2 = new Intent(context, (Class<?>) SystemAlarmService.class);
            intent2.setAction("ACTION_CONSTRAINTS_CHANGED");
            jw1Var.execute(new af(h74Var, intent2, i, 3));
        }
    }
}
