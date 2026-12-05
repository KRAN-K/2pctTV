package androidx.work.impl.background.systemalarm;

import android.content.Intent;
import android.os.PowerManager;
import defpackage.a35;
import defpackage.g32;
import defpackage.h74;
import defpackage.z25;
import defpackage.z62;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public class SystemAlarmService extends g32 {
    public h74 S;
    public boolean T;

    static {
        z62.e("SystemAlarmService");
    }

    public final void a() {
        this.T = true;
        z62.d().getClass();
        int i = z25.a;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        synchronized (a35.a) {
            linkedHashMap.putAll(a35.b);
        }
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            PowerManager.WakeLock wakeLock = (PowerManager.WakeLock) entry.getKey();
            if (wakeLock != null && wakeLock.isHeld()) {
                z62.d().getClass();
            }
        }
        stopSelf();
    }

    @Override // defpackage.g32, android.app.Service
    public final void onCreate() {
        super.onCreate();
        h74 h74Var = new h74(this);
        this.S = h74Var;
        if (h74Var.Z != null) {
            z62.d().a(h74.b0, "A completion listener for SystemAlarmDispatcher already exists.");
        } else {
            h74Var.Z = this;
        }
        this.T = false;
    }

    @Override // defpackage.g32, android.app.Service
    public final void onDestroy() {
        super.onDestroy();
        this.T = true;
        h74 h74Var = this.S;
        h74Var.getClass();
        z62.d().getClass();
        h74Var.U.f(h74Var);
        h74Var.Z = null;
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        super.onStartCommand(intent, i, i2);
        if (this.T) {
            z62.d().getClass();
            h74 h74Var = this.S;
            h74Var.getClass();
            z62.d().getClass();
            h74Var.U.f(h74Var);
            h74Var.Z = null;
            h74 h74Var2 = new h74(this);
            this.S = h74Var2;
            if (h74Var2.Z != null) {
                z62.d().a(h74.b0, "A completion listener for SystemAlarmDispatcher already exists.");
            } else {
                h74Var2.Z = this;
            }
            this.T = false;
        }
        if (intent == null) {
            return 3;
        }
        this.S.a(intent, i2);
        return 3;
    }
}
