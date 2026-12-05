package defpackage;

import android.app.Notification;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import androidx.work.impl.foreground.SystemForegroundService;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class j74 implements ou2, y51 {
    public static final String a0 = z62.e("SystemFgDispatcher");
    public final g65 R;
    public final i65 S;
    public final Object T = new Object();
    public d65 U;
    public final LinkedHashMap V;
    public final HashMap W;
    public final HashMap X;
    public final yb4 Y;
    public SystemForegroundService Z;

    public j74(Context context) {
        g65 g65VarE = g65.e(context);
        this.R = g65VarE;
        this.S = g65VarE.f;
        this.U = null;
        this.V = new LinkedHashMap();
        this.X = new HashMap();
        this.W = new HashMap();
        this.Y = new yb4(g65VarE.l);
        g65VarE.h.a(this);
    }

    public static Intent c(Context context, d65 d65Var, fc1 fc1Var) {
        Intent intent = new Intent(context, (Class<?>) SystemForegroundService.class);
        intent.setAction("ACTION_NOTIFY");
        intent.putExtra("KEY_NOTIFICATION_ID", fc1Var.a);
        intent.putExtra("KEY_FOREGROUND_SERVICE_TYPE", fc1Var.b);
        intent.putExtra("KEY_NOTIFICATION", fc1Var.c);
        intent.putExtra("KEY_WORKSPEC_ID", d65Var.a);
        intent.putExtra("KEY_GENERATION", d65Var.b);
        return intent;
    }

    public static Intent d(Context context, d65 d65Var, fc1 fc1Var) {
        Intent intent = new Intent(context, (Class<?>) SystemForegroundService.class);
        intent.setAction("ACTION_START_FOREGROUND");
        intent.putExtra("KEY_WORKSPEC_ID", d65Var.a);
        intent.putExtra("KEY_GENERATION", d65Var.b);
        intent.putExtra("KEY_NOTIFICATION_ID", fc1Var.a);
        intent.putExtra("KEY_FOREGROUND_SERVICE_TYPE", fc1Var.b);
        intent.putExtra("KEY_NOTIFICATION", fc1Var.c);
        return intent;
    }

    @Override // defpackage.ou2
    public final void a(q65 q65Var, qi0 qi0Var) {
        if (qi0Var instanceof pi0) {
            z62.d().getClass();
            d65 d65VarA = wv1.a(q65Var);
            g65 g65Var = this.R;
            i65 i65Var = g65Var.f;
            eb3 eb3Var = g65Var.h;
            a04 a04Var = new a04(d65VarA);
            xv1.f(eb3Var, "processor");
            i65Var.a(new m04(eb3Var, a04Var, true, -512));
        }
    }

    @Override // defpackage.y51
    public final void b(d65 d65Var, boolean z) {
        Map.Entry entry;
        synchronized (this.T) {
            try {
                dx1 dx1Var = ((q65) this.W.remove(d65Var)) != null ? (dx1) this.X.remove(d65Var) : null;
                if (dx1Var != null) {
                    dx1Var.d(null);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        fc1 fc1Var = (fc1) this.V.remove(d65Var);
        if (d65Var.equals(this.U)) {
            if (this.V.size() > 0) {
                Iterator it = this.V.entrySet().iterator();
                Object next = it.next();
                while (true) {
                    entry = (Map.Entry) next;
                    if (!it.hasNext()) {
                        break;
                    } else {
                        next = it.next();
                    }
                }
                this.U = (d65) entry.getKey();
                if (this.Z != null) {
                    fc1 fc1Var2 = (fc1) entry.getValue();
                    SystemForegroundService systemForegroundService = this.Z;
                    systemForegroundService.S.post(new k74(systemForegroundService, fc1Var2.a, fc1Var2.c, fc1Var2.b));
                    SystemForegroundService systemForegroundService2 = this.Z;
                    systemForegroundService2.S.post(new ps(systemForegroundService2, fc1Var2.a, 5));
                }
            } else {
                this.U = null;
            }
        }
        SystemForegroundService systemForegroundService3 = this.Z;
        if (fc1Var == null || systemForegroundService3 == null) {
            return;
        }
        z62 z62VarD = z62.d();
        d65Var.toString();
        z62VarD.getClass();
        systemForegroundService3.S.post(new ps(systemForegroundService3, fc1Var.a, 5));
    }

    public final void e(Intent intent) {
        int i = 0;
        int intExtra = intent.getIntExtra("KEY_NOTIFICATION_ID", 0);
        int intExtra2 = intent.getIntExtra("KEY_FOREGROUND_SERVICE_TYPE", 0);
        d65 d65Var = new d65(intent.getStringExtra("KEY_WORKSPEC_ID"), intent.getIntExtra("KEY_GENERATION", 0));
        Notification notification = (Notification) intent.getParcelableExtra("KEY_NOTIFICATION");
        z62.d().getClass();
        if (notification == null || this.Z == null) {
            return;
        }
        fc1 fc1Var = new fc1(intExtra, notification, intExtra2);
        LinkedHashMap linkedHashMap = this.V;
        linkedHashMap.put(d65Var, fc1Var);
        if (this.U == null) {
            this.U = d65Var;
            SystemForegroundService systemForegroundService = this.Z;
            systemForegroundService.S.post(new k74(systemForegroundService, intExtra, notification, intExtra2));
            return;
        }
        SystemForegroundService systemForegroundService2 = this.Z;
        systemForegroundService2.S.post(new af(systemForegroundService2, intExtra, notification, 4));
        if (intExtra2 == 0 || Build.VERSION.SDK_INT < 29) {
            return;
        }
        Iterator it = linkedHashMap.entrySet().iterator();
        while (it.hasNext()) {
            i |= ((fc1) ((Map.Entry) it.next()).getValue()).b;
        }
        fc1 fc1Var2 = (fc1) linkedHashMap.get(this.U);
        if (fc1Var2 != null) {
            SystemForegroundService systemForegroundService3 = this.Z;
            systemForegroundService3.S.post(new k74(systemForegroundService3, fc1Var2.a, fc1Var2.c, i));
        }
    }

    public final void f() {
        this.Z = null;
        synchronized (this.T) {
            try {
                Iterator it = this.X.values().iterator();
                while (it.hasNext()) {
                    ((dx1) it.next()).d(null);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.R.h.f(this);
    }
}
