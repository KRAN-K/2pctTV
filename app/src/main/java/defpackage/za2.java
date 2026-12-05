package defpackage;

import android.media.metrics.LogSessionId;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class za2 {
    public static void a(pa2 pa2Var, c73 c73Var) {
        b73 b73Var = c73Var.b;
        b73Var.getClass();
        LogSessionId logSessionId = b73Var.a;
        LogSessionId unused = LogSessionId.LOG_SESSION_ID_NONE;
        if (logSessionId.equals(LogSessionId.LOG_SESSION_ID_NONE)) {
            return;
        }
        pa2Var.b.setString("log-session-id", logSessionId.getStringId());
    }
}
