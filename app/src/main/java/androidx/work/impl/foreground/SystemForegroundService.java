package androidx.work.impl.foreground;

import android.app.NotificationManager;
import android.content.Intent;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import defpackage.b40;
import defpackage.g32;
import defpackage.g65;
import defpackage.j74;
import defpackage.lg1;
import defpackage.z62;
import java.util.Objects;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public class SystemForegroundService extends g32 {
    public static final /* synthetic */ int W = 0;
    public Handler S;
    public boolean T;
    public j74 U;
    public NotificationManager V;

    static {
        z62.e("SystemFgService");
    }

    public final void a() {
        this.S = new Handler(Looper.getMainLooper());
        this.V = (NotificationManager) getApplicationContext().getSystemService("notification");
        j74 j74Var = new j74(getApplicationContext());
        this.U = j74Var;
        if (j74Var.Z != null) {
            z62.d().a(j74.a0, "A callback already exists.");
        } else {
            j74Var.Z = this;
        }
    }

    @Override // defpackage.g32, android.app.Service
    public final void onCreate() {
        super.onCreate();
        a();
    }

    @Override // defpackage.g32, android.app.Service
    public final void onDestroy() {
        super.onDestroy();
        this.U.f();
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        super.onStartCommand(intent, i, i2);
        if (this.T) {
            z62.d().getClass();
            this.U.f();
            a();
            this.T = false;
        }
        if (intent == null) {
            return 3;
        }
        j74 j74Var = this.U;
        j74Var.getClass();
        String action = intent.getAction();
        if ("ACTION_START_FOREGROUND".equals(action)) {
            z62 z62VarD = z62.d();
            Objects.toString(intent);
            z62VarD.getClass();
            j74Var.S.a(new lg1(12, j74Var, intent.getStringExtra("KEY_WORKSPEC_ID"), false));
            j74Var.e(intent);
            return 3;
        }
        if ("ACTION_NOTIFY".equals(action)) {
            j74Var.e(intent);
            return 3;
        }
        if (!"ACTION_CANCEL_WORK".equals(action)) {
            if (!"ACTION_STOP_FOREGROUND".equals(action)) {
                return 3;
            }
            z62.d().getClass();
            SystemForegroundService systemForegroundService = j74Var.Z;
            if (systemForegroundService == null) {
                return 3;
            }
            systemForegroundService.T = true;
            z62.d().getClass();
            if (Build.VERSION.SDK_INT >= 26) {
                systemForegroundService.stopForeground(true);
            }
            systemForegroundService.stopSelf();
            return 3;
        }
        z62 z62VarD2 = z62.d();
        Objects.toString(intent);
        z62VarD2.getClass();
        String stringExtra = intent.getStringExtra("KEY_WORKSPEC_ID");
        if (stringExtra == null || TextUtils.isEmpty(stringExtra)) {
            return 3;
        }
        g65 g65Var = j74Var.R;
        UUID uuidFromString = UUID.fromString(stringExtra);
        g65Var.getClass();
        g65Var.f.a(new b40(g65Var, uuidFromString, 0));
        return 3;
    }
}
