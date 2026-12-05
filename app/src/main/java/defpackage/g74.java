package defpackage;

import android.content.Intent;
import android.os.PowerManager;
import androidx.work.impl.background.systemalarm.SystemAlarmService;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class g74 implements Runnable {
    public final /* synthetic */ int R;
    public final h74 S;

    public /* synthetic */ g74(h74 h74Var, int i) {
        this.R = i;
        this.S = h74Var;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x007d A[Catch: all -> 0x0039, TryCatch #2 {all -> 0x0039, blocks: (B:6:0x0015, B:8:0x0019, B:10:0x0035, B:13:0x003b, B:14:0x0042, B:15:0x0043, B:16:0x004d, B:20:0x0057, B:22:0x005f, B:23:0x0061, B:27:0x006b, B:29:0x0076, B:37:0x0088, B:33:0x007c, B:34:0x007d, B:36:0x0085, B:41:0x008c, B:24:0x0062, B:25:0x0068, B:17:0x004e, B:18:0x0054), top: B:68:0x0015, inners: #3, #4 }] */
    /* JADX WARN: Code duplicated, block: B:36:0x0085 A[Catch: all -> 0x0039, TryCatch #2 {all -> 0x0039, blocks: (B:6:0x0015, B:8:0x0019, B:10:0x0035, B:13:0x003b, B:14:0x0042, B:15:0x0043, B:16:0x004d, B:20:0x0057, B:22:0x005f, B:23:0x0061, B:27:0x006b, B:29:0x0076, B:37:0x0088, B:33:0x007c, B:34:0x007d, B:36:0x0085, B:41:0x008c, B:24:0x0062, B:25:0x0068, B:17:0x004e, B:18:0x0054), top: B:68:0x0015, inners: #3, #4 }] */
    @Override // java.lang.Runnable
    public final void run() {
        jw1 jw1Var;
        g74 g74Var;
        boolean zIsEmpty;
        boolean zIsEmpty2;
        switch (this.R) {
            case 0:
                synchronized (this.S.X) {
                    h74 h74Var = this.S;
                    h74Var.Y = (Intent) h74Var.X.get(0);
                    break;
                }
                Intent intent = this.S.Y;
                if (intent != null) {
                    String action = intent.getAction();
                    int intExtra = this.S.Y.getIntExtra("KEY_START_ID", 0);
                    z62 z62VarD = z62.d();
                    String str = h74.b0;
                    Objects.toString(this.S.Y);
                    z62VarD.getClass();
                    PowerManager.WakeLock wakeLockA = z25.a(this.S.R, action + " (" + intExtra + ")");
                    int i = 1;
                    try {
                        z62 z62VarD2 = z62.d();
                        wakeLockA.toString();
                        z62VarD2.getClass();
                        wakeLockA.acquire();
                        h74 h74Var2 = this.S;
                        h74Var2.W.a(h74Var2.Y, intExtra, h74Var2);
                        z62 z62VarD3 = z62.d();
                        wakeLockA.toString();
                        z62VarD3.getClass();
                        wakeLockA.release();
                        h74 h74Var3 = this.S;
                        jw1Var = (jw1) h74Var3.S.d;
                        g74Var = new g74(h74Var3, i);
                    } catch (Throwable th) {
                        try {
                            z62.d().b(h74.b0, "Unexpected error in onHandleIntent", th);
                            z62 z62VarD4 = z62.d();
                            wakeLockA.toString();
                            z62VarD4.getClass();
                            wakeLockA.release();
                            h74 h74Var4 = this.S;
                            jw1Var = (jw1) h74Var4.S.d;
                            g74Var = new g74(h74Var4, i);
                        } catch (Throwable th2) {
                            z62 z62VarD5 = z62.d();
                            String str2 = h74.b0;
                            wakeLockA.toString();
                            z62VarD5.getClass();
                            wakeLockA.release();
                            h74 h74Var5 = this.S;
                            ((jw1) h74Var5.S.d).execute(new g74(h74Var5, i));
                            throw th2;
                        }
                    }
                    jw1Var.execute(g74Var);
                    return;
                }
                return;
            default:
                h74 h74Var6 = this.S;
                z62.d().getClass();
                h74.c();
                synchronized (h74Var6.X) {
                    try {
                        if (h74Var6.Y != null) {
                            z62 z62VarD6 = z62.d();
                            Objects.toString(h74Var6.Y);
                            z62VarD6.getClass();
                            if (!((Intent) h74Var6.X.remove(0)).equals(h74Var6.Y)) {
                                throw new IllegalStateException("Dequeue-d command is not the first.");
                            }
                            h74Var6.Y = null;
                        }
                        id idVar = (id) h74Var6.S.a;
                        pd0 pd0Var = h74Var6.W;
                        synchronized (pd0Var.T) {
                            zIsEmpty = pd0Var.S.isEmpty();
                            break;
                        }
                        if (zIsEmpty && h74Var6.X.isEmpty()) {
                            synchronized (idVar.U) {
                                zIsEmpty2 = idVar.S.isEmpty();
                                break;
                            }
                            if (zIsEmpty2) {
                                z62.d().getClass();
                                SystemAlarmService systemAlarmService = h74Var6.Z;
                                if (systemAlarmService != null) {
                                    systemAlarmService.a();
                                }
                            } else if (!h74Var6.X.isEmpty()) {
                                h74Var6.d();
                            }
                        } else if (!h74Var6.X.isEmpty()) {
                            h74Var6.d();
                        }
                    } catch (Throwable th3) {
                        throw th3;
                    }
                }
                return;
        }
    }
}
