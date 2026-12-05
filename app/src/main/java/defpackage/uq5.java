package defpackage;

import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class uq5 extends pj3 {
    public static final uq5 a = new uq5();

    @Override // defpackage.pj3
    public final Object getRemoteCreator(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.adshield.internal.IAdShieldCreator");
        return iInterfaceQueryLocalInterface instanceof hr5 ? (hr5) iInterfaceQueryLocalInterface : new hr5(iBinder, "com.google.android.gms.ads.adshield.internal.IAdShieldCreator", 3);
    }
}
