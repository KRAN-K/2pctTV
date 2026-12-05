package defpackage;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class jn5 implements ServiceConnection {
    public final int R;
    public final /* synthetic */ tr S;

    public jn5(tr trVar, int i) {
        this.S = trVar;
        this.R = i;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        tr trVar = this.S;
        if (iBinder == null) {
            tr.zzk(trVar, 16);
            return;
        }
        synchronized (trVar.zzq) {
            try {
                tr trVar2 = this.S;
                IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IGmsServiceBroker");
                trVar2.zzr = (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof iq1)) ? new ib5(iBinder) : (iq1) iInterfaceQueryLocalInterface;
            } catch (Throwable th) {
                throw th;
            }
        }
        this.S.zzl(0, null, this.R);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        synchronized (this.S.zzq) {
            this.S.zzr = null;
        }
        tr trVar = this.S;
        int i = this.R;
        Handler handler = trVar.zzb;
        handler.sendMessage(handler.obtainMessage(6, i, 1));
    }
}
