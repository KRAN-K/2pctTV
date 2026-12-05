package defpackage;

import android.app.PendingIntent;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class gg5 extends ui3 {
    public final /* synthetic */ tr a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gg5(tr trVar, Looper looper) {
        super(looper, 5);
        this.a = trVar;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        Boolean bool;
        if (this.a.zzd.get() != message.arg1) {
            int i = message.what;
            if (i == 2 || i == 1 || i == 7) {
                aa5 aa5Var = (aa5) message.obj;
                aa5Var.getClass();
                aa5Var.c();
                return;
            }
            return;
        }
        int i2 = message.what;
        if ((i2 == 1 || i2 == 7 || ((i2 == 4 && !this.a.enableLocalFallback()) || message.what == 5)) && !this.a.isConnecting()) {
            aa5 aa5Var2 = (aa5) message.obj;
            aa5Var2.getClass();
            aa5Var2.c();
            return;
        }
        int i3 = message.what;
        if (i3 == 4) {
            this.a.zzB = new yg0(message.arg2);
            if (tr.zzo(this.a)) {
                tr trVar = this.a;
                if (!trVar.zzC) {
                    trVar.a(3, null);
                    return;
                }
            }
            tr trVar2 = this.a;
            yg0 yg0Var = trVar2.zzB != null ? trVar2.zzB : new yg0(8);
            this.a.zzc.A(yg0Var);
            this.a.onConnectionFailed(yg0Var);
            return;
        }
        if (i3 == 5) {
            tr trVar3 = this.a;
            yg0 yg0Var2 = trVar3.zzB != null ? trVar3.zzB : new yg0(8);
            this.a.zzc.A(yg0Var2);
            this.a.onConnectionFailed(yg0Var2);
            return;
        }
        if (i3 == 3) {
            Object obj = message.obj;
            yg0 yg0Var3 = new yg0(message.arg2, obj instanceof PendingIntent ? (PendingIntent) obj : null);
            this.a.zzc.A(yg0Var3);
            this.a.onConnectionFailed(yg0Var3);
            return;
        }
        if (i3 == 6) {
            this.a.a(5, null);
            tr trVar4 = this.a;
            if (trVar4.zzw != null) {
                trVar4.zzw.onConnectionSuspended(message.arg2);
            }
            this.a.onConnectionSuspended(message.arg2);
            tr.zzn(this.a, 5, 1, null);
            return;
        }
        if (i3 == 2 && !this.a.isConnected()) {
            aa5 aa5Var3 = (aa5) message.obj;
            aa5Var3.getClass();
            aa5Var3.c();
            return;
        }
        int i4 = message.what;
        if (i4 != 2 && i4 != 1 && i4 != 7) {
            Log.wtf("GmsClient", cd2.l(i4, "Don't know how to handle message: "), new Exception());
            return;
        }
        aa5 aa5Var4 = (aa5) message.obj;
        synchronized (aa5Var4) {
            try {
                bool = aa5Var4.a;
                if (aa5Var4.b) {
                    aa5Var4.toString();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (bool != null) {
            tr trVar5 = aa5Var4.f;
            int i5 = aa5Var4.d;
            if (i5 != 0) {
                trVar5.a(1, null);
                Bundle bundle = aa5Var4.e;
                aa5Var4.a(new yg0(i5, bundle != null ? (PendingIntent) bundle.getParcelable(tr.KEY_PENDING_INTENT) : null));
            } else if (!aa5Var4.b()) {
                trVar5.a(1, null);
                aa5Var4.a(new yg0(8, null));
            }
        }
        synchronized (aa5Var4) {
            aa5Var4.b = true;
        }
        aa5Var4.c();
    }
}
