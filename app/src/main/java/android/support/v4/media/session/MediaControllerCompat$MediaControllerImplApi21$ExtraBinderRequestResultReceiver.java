package android.support.v4.media.session;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.ResultReceiver;
import defpackage.ex2;
import defpackage.ox4;
import defpackage.qq1;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
class MediaControllerCompat$MediaControllerImplApi21$ExtraBinderRequestResultReceiver extends ResultReceiver {
    public WeakReference R;

    @Override // android.os.ResultReceiver
    public final void onReceiveResult(int i, Bundle bundle) {
        a aVar;
        b bVar = (b) this.R.get();
        if (bVar == null || bundle == null) {
            return;
        }
        synchronized (bVar.b) {
            MediaSessionCompat$Token mediaSessionCompat$Token = bVar.e;
            IBinder binder = bundle.getBinder("android.support.v4.media.session.EXTRA_BINDER");
            int i2 = e.f;
            if (binder == null) {
                aVar = null;
            } else {
                IInterface iInterfaceQueryLocalInterface = binder.queryLocalInterface("android.support.v4.media.session.IMediaSession");
                if (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof a)) {
                    qq1 qq1Var = new qq1();
                    qq1Var.e = binder;
                    aVar = qq1Var;
                } else {
                    aVar = (a) iInterfaceQueryLocalInterface;
                }
            }
            synchronized (mediaSessionCompat$Token.R) {
                mediaSessionCompat$Token.T = aVar;
            }
            MediaSessionCompat$Token mediaSessionCompat$Token2 = bVar.e;
            ox4 ox4VarF = ex2.f(bundle);
            synchronized (mediaSessionCompat$Token2.R) {
                mediaSessionCompat$Token2.U = ox4VarF;
            }
            bVar.a();
        }
    }
}
