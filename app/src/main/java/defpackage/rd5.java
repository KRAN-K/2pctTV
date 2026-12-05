package defpackage;

import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class rd5 extends h85 implements ud5 {
    public rd5() {
        super("com.google.android.gms.cast.internal.ICastDeviceControllerListener", 1);
    }

    @Override // defpackage.h85
    public final boolean A0(int i, Parcel parcel, Parcel parcel2) {
        switch (i) {
            case 1:
                int i2 = parcel.readInt();
                bj5.b(parcel);
                V(i2);
                return true;
            case 2:
                bg bgVar = (bg) bj5.a(parcel, bg.CREATOR);
                String string = parcel.readString();
                String string2 = parcel.readString();
                boolean z = parcel.readInt() != 0;
                bj5.b(parcel);
                Y(bgVar, string, string2, z);
                return true;
            case 3:
                int i3 = parcel.readInt();
                bj5.b(parcel);
                Z(i3);
                return true;
            case 4:
                parcel.readString();
                parcel.readDouble();
                int i4 = bj5.a;
                parcel.readInt();
                bj5.b(parcel);
                X();
                return true;
            case 5:
                String string3 = parcel.readString();
                String string4 = parcel.readString();
                bj5.b(parcel);
                W(string3, string4);
                return true;
            case 6:
                String string5 = parcel.readString();
                byte[] bArrCreateByteArray = parcel.createByteArray();
                bj5.b(parcel);
                u0(string5, bArrCreateByteArray);
                return true;
            case 7:
                int i5 = parcel.readInt();
                bj5.b(parcel);
                b(i5);
                return true;
            case 8:
                int i6 = parcel.readInt();
                bj5.b(parcel);
                zzg(i6);
                return true;
            case 9:
                int i7 = parcel.readInt();
                bj5.b(parcel);
                zzd(i7);
                return true;
            case 10:
                parcel.readString();
                long j = parcel.readLong();
                int i8 = parcel.readInt();
                bj5.b(parcel);
                zzm(i8, j);
                return true;
            case 11:
                parcel.readString();
                long j2 = parcel.readLong();
                bj5.b(parcel);
                a0(j2);
                return true;
            case 12:
                y95 y95Var = (y95) bj5.a(parcel, y95.CREATOR);
                bj5.b(parcel);
                b0(y95Var);
                return true;
            case 13:
                la5 la5Var = (la5) bj5.a(parcel, la5.CREATOR);
                bj5.b(parcel);
                c0(la5Var);
                return true;
            case 14:
                int i9 = parcel.readInt();
                bj5.b(parcel);
                zzi(i9);
                return true;
            case 15:
                int i10 = parcel.readInt();
                bj5.b(parcel);
                s0(i10);
                return true;
            default:
                return false;
        }
    }
}
