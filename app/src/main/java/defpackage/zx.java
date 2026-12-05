package defpackage;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class zx extends Binder {
    public static final int f;
    public final st1 e;

    static {
        f = lw4.a >= 30 ? IBinder.getSuggestedMaxIpcSizeBytes() : 65536;
    }

    public zx(ArrayList arrayList) {
        this.e = st1.m(arrayList);
    }

    public static st1 a(IBinder iBinder) {
        int i;
        if (iBinder instanceof zx) {
            return ((zx) iBinder).e;
        }
        pt1 pt1VarL = st1.l();
        int i2 = 0;
        int i3 = 1;
        while (i3 != 0) {
            Parcel parcelObtain = Parcel.obtain();
            Parcel parcelObtain2 = Parcel.obtain();
            try {
                parcelObtain.writeInt(i2);
                try {
                    iBinder.transact(1, parcelObtain, parcelObtain2, 0);
                    while (true) {
                        i = parcelObtain2.readInt();
                        if (i == 1) {
                            Bundle bundle = parcelObtain2.readBundle();
                            bundle.getClass();
                            pt1VarL.a(bundle);
                            i2++;
                        }
                    }
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    i3 = i;
                } catch (RemoteException e) {
                    throw new RuntimeException(e);
                }
            } catch (Throwable th) {
                parcelObtain2.recycle();
                parcelObtain.recycle();
                throw th;
            }
        }
        return pt1VarL.f();
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        if (i != 1) {
            return super.onTransact(i, parcel, parcel2, i2);
        }
        if (parcel2 == null) {
            return false;
        }
        st1 st1Var = this.e;
        int size = st1Var.size();
        int i3 = parcel.readInt();
        while (i3 < size && parcel2.dataSize() < f) {
            parcel2.writeInt(1);
            parcel2.writeBundle((Bundle) st1Var.get(i3));
            i3++;
        }
        parcel2.writeInt(i3 < size ? 2 : 0);
        return true;
    }
}
