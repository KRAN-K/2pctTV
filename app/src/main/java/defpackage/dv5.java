package defpackage;

import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class dv5 extends h85 implements bv5 {
    @Override // defpackage.h85
    public final boolean A0(int i, Parcel parcel, Parcel parcel2) {
        switch (i) {
            case 2:
                ft2.B0(parcel.readStrongBinder());
                parcel.readString();
                nq5.a(parcel);
                break;
            case 3:
                break;
            case 4:
                parcel.createIntArray();
                nq5.a(parcel);
                break;
            case 5:
                parcel.createByteArray();
                nq5.a(parcel);
                break;
            case 6:
                parcel.readInt();
                nq5.a(parcel);
                break;
            case 7:
                parcel.readInt();
                nq5.a(parcel);
                break;
            case 8:
                ft2.B0(parcel.readStrongBinder());
                parcel.readString();
                parcel.readString();
                nq5.a(parcel);
                break;
            default:
                return false;
        }
        parcel2.writeNoException();
        return true;
    }

    @Override // defpackage.bv5
    public final void zzf() {
    }

    @Override // defpackage.bv5
    public final void zzh() {
    }

    @Override // defpackage.bv5
    public final void j0(ft2 ft2Var) {
    }

    @Override // defpackage.bv5
    public final void zzg(int i) {
    }

    @Override // defpackage.bv5
    public final void zzi(int i) {
    }

    @Override // defpackage.bv5
    public final void zzj(byte[] bArr) {
    }
}
