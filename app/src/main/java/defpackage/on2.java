package defpackage;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import androidx.room.MultiInstanceInvalidationService;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class on2 extends Binder implements vq1 {
    public final /* synthetic */ MultiInstanceInvalidationService e;

    public on2(MultiInstanceInvalidationService multiInstanceInvalidationService) {
        this.e = multiInstanceInvalidationService;
        attachInterface(this, vq1.b);
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        String str = vq1.b;
        if (i >= 1 && i <= 16777215) {
            parcel.enforceInterface(str);
        }
        if (i == 1598968902) {
            parcel2.writeString(str);
            return true;
        }
        uq1 uq1Var = null;
        uq1 uq1Var2 = null;
        if (i == 1) {
            IBinder strongBinder = parcel.readStrongBinder();
            if (strongBinder != null) {
                IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface(uq1.a);
                if (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof uq1)) {
                    tq1 tq1Var = new tq1();
                    tq1Var.e = strongBinder;
                    uq1Var = tq1Var;
                } else {
                    uq1Var = (uq1) iInterfaceQueryLocalInterface;
                }
            }
            String string = parcel.readString();
            xv1.f(uq1Var, "callback");
            int i3 = 0;
            if (string != null) {
                MultiInstanceInvalidationService multiInstanceInvalidationService = this.e;
                synchronized (multiInstanceInvalidationService.T) {
                    try {
                        int i4 = multiInstanceInvalidationService.R + 1;
                        multiInstanceInvalidationService.R = i4;
                        if (multiInstanceInvalidationService.T.register(uq1Var, Integer.valueOf(i4))) {
                            multiInstanceInvalidationService.S.put(Integer.valueOf(i4), string);
                            i3 = i4;
                        } else {
                            multiInstanceInvalidationService.R--;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            parcel2.writeNoException();
            parcel2.writeInt(i3);
            return true;
        }
        if (i == 2) {
            IBinder strongBinder2 = parcel.readStrongBinder();
            if (strongBinder2 != null) {
                IInterface iInterfaceQueryLocalInterface2 = strongBinder2.queryLocalInterface(uq1.a);
                if (iInterfaceQueryLocalInterface2 == null || !(iInterfaceQueryLocalInterface2 instanceof uq1)) {
                    tq1 tq1Var2 = new tq1();
                    tq1Var2.e = strongBinder2;
                    uq1Var2 = tq1Var2;
                } else {
                    uq1Var2 = (uq1) iInterfaceQueryLocalInterface2;
                }
            }
            int i5 = parcel.readInt();
            xv1.f(uq1Var2, "callback");
            MultiInstanceInvalidationService multiInstanceInvalidationService2 = this.e;
            synchronized (multiInstanceInvalidationService2.T) {
                multiInstanceInvalidationService2.T.unregister(uq1Var2);
            }
            parcel2.writeNoException();
            return true;
        }
        if (i != 3) {
            return super.onTransact(i, parcel, parcel2, i2);
        }
        int i6 = parcel.readInt();
        String[] strArrCreateStringArray = parcel.createStringArray();
        xv1.f(strArrCreateStringArray, "tables");
        MultiInstanceInvalidationService multiInstanceInvalidationService3 = this.e;
        synchronized (multiInstanceInvalidationService3.T) {
            try {
                String str2 = (String) multiInstanceInvalidationService3.S.get(Integer.valueOf(i6));
                if (str2 != null) {
                    int iBeginBroadcast = multiInstanceInvalidationService3.T.beginBroadcast();
                    for (int i7 = 0; i7 < iBeginBroadcast; i7++) {
                        try {
                            Object broadcastCookie = multiInstanceInvalidationService3.T.getBroadcastCookie(i7);
                            xv1.d(broadcastCookie, "null cannot be cast to non-null type kotlin.Int");
                            Integer num = (Integer) broadcastCookie;
                            int iIntValue = num.intValue();
                            String str3 = (String) multiInstanceInvalidationService3.S.get(num);
                            if (i6 != iIntValue && str2.equals(str3)) {
                                try {
                                    ((uq1) multiInstanceInvalidationService3.T.getBroadcastItem(i7)).P(strArrCreateStringArray);
                                } catch (RemoteException unused) {
                                }
                            }
                        } catch (Throwable th2) {
                            multiInstanceInvalidationService3.T.finishBroadcast();
                            throw th2;
                        }
                    }
                    multiInstanceInvalidationService3.T.finishBroadcast();
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
        return true;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }
}
