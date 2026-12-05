package defpackage;

import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class lq1 implements nq1 {
    public IBinder e;

    @Override // defpackage.nq1
    public final void K(nz2 nz2Var) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("android.support.v4.media.session.IMediaControllerCallback");
            if (nz2Var != null) {
                parcelObtain.writeInt(1);
                nz2Var.writeToParcel(parcelObtain, 0);
            } else {
                parcelObtain.writeInt(0);
            }
            if (!this.e.transact(3, parcelObtain, null, 1)) {
                int i = qb2.f;
            }
        } finally {
            parcelObtain.recycle();
        }
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.e;
    }

    @Override // defpackage.nq1
    public final void o0(int i) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("android.support.v4.media.session.IMediaControllerCallback");
            parcelObtain.writeInt(i);
            if (!this.e.transact(12, parcelObtain, null, 1)) {
                int i2 = qb2.f;
            }
        } finally {
            parcelObtain.recycle();
        }
    }

    @Override // defpackage.nq1
    public final void onRepeatModeChanged(int i) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("android.support.v4.media.session.IMediaControllerCallback");
            parcelObtain.writeInt(i);
            if (!this.e.transact(9, parcelObtain, null, 1)) {
                int i2 = qb2.f;
            }
        } finally {
            parcelObtain.recycle();
        }
    }
}
