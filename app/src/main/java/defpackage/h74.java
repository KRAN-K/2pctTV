package defpackage;

import android.content.Context;
import android.content.Intent;
import android.os.Looper;
import android.os.PowerManager;
import android.text.TextUtils;
import androidx.work.impl.background.systemalarm.SystemAlarmService;
import java.util.ArrayList;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class h74 implements y51 {
    public static final String b0 = z62.e("SystemAlarmDispatcher");
    public final Context R;
    public final i65 S;
    public final w65 T;
    public final eb3 U;
    public final g65 V;
    public final pd0 W;
    public final ArrayList X;
    public Intent Y;
    public SystemAlarmService Z;
    public final h93 a0;

    public h74(SystemAlarmService systemAlarmService) {
        Context applicationContext = systemAlarmService.getApplicationContext();
        this.R = applicationContext;
        t65 t65Var = new t65(15);
        g65 g65VarE = g65.e(systemAlarmService);
        hg0 hg0Var = g65VarE.d;
        this.V = g65VarE;
        this.W = new pd0(applicationContext, (t14) hg0Var.g, t65Var);
        this.T = new w65((qk5) hg0Var.j);
        eb3 eb3Var = g65VarE.h;
        this.U = eb3Var;
        i65 i65Var = g65VarE.f;
        this.S = i65Var;
        this.a0 = new h93(eb3Var, i65Var);
        eb3Var.a(this);
        this.X = new ArrayList();
        this.Y = null;
    }

    public static void c() {
        if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
            throw new IllegalStateException("Needs to be invoked on the main thread.");
        }
    }

    public final void a(Intent intent, int i) {
        z62 z62VarD = z62.d();
        Objects.toString(intent);
        z62VarD.getClass();
        c();
        String action = intent.getAction();
        if (TextUtils.isEmpty(action)) {
            z62.d().getClass();
            return;
        }
        if ("ACTION_CONSTRAINTS_CHANGED".equals(action)) {
            c();
            synchronized (this.X) {
                try {
                    ArrayList arrayList = this.X;
                    int size = arrayList.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        if ("ACTION_CONSTRAINTS_CHANGED".equals(((Intent) obj).getAction())) {
                            return;
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        intent.putExtra("KEY_START_ID", i);
        synchronized (this.X) {
            try {
                boolean zIsEmpty = this.X.isEmpty();
                this.X.add(intent);
                if (zIsEmpty) {
                    d();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // defpackage.y51
    public final void b(d65 d65Var, boolean z) {
        jw1 jw1Var = (jw1) this.S.d;
        String str = pd0.W;
        Intent intent = new Intent(this.R, (Class<?>) SystemAlarmService.class);
        intent.setAction("ACTION_EXECUTION_COMPLETED");
        intent.putExtra("KEY_NEEDS_RESCHEDULE", z);
        pd0.d(intent, d65Var);
        jw1Var.execute(new af(this, intent, 0, 3));
    }

    public final void d() {
        c();
        PowerManager.WakeLock wakeLockA = z25.a(this.R, "ProcessCommand");
        try {
            wakeLockA.acquire();
            this.V.f.a(new g74(this, 0));
        } finally {
            wakeLockA.release();
        }
    }
}
