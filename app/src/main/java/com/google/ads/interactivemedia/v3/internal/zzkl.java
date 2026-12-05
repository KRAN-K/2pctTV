package com.google.ads.interactivemedia.v3.internal;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.crypto.tink.subtle.Base64;
import defpackage.ft2;
import defpackage.zq1;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class zzkl extends zzkf implements zzkm {
    public zzkl() {
        super("com.google.android.gms.ads.adshield.internal.IAdShieldClient");
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzkf
    public final boolean zza(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        switch (i) {
            case 1:
                String strZzj = zzj();
                parcel2.writeNoException();
                parcel2.writeString(strZzj);
                return true;
            case 2:
                String string = parcel.readString();
                String string2 = parcel.readString();
                zzkg.zzb(parcel);
                zzn(string, string2);
                parcel2.writeNoException();
                return true;
            case 3:
                zq1 zq1VarB0 = ft2.B0(parcel.readStrongBinder());
                zzkg.zzb(parcel);
                boolean zZzp = zzp(zq1VarB0);
                parcel2.writeNoException();
                parcel2.writeInt(zZzp ? 1 : 0);
                return true;
            case 4:
                zq1 zq1VarB1 = ft2.B0(parcel.readStrongBinder());
                zzkg.zzb(parcel);
                boolean zZzq = zzq(zq1VarB1);
                parcel2.writeNoException();
                parcel2.writeInt(zZzq ? 1 : 0);
                return true;
            case 5:
                String string3 = parcel.readString();
                zzkg.zzb(parcel);
                zzo(string3);
                parcel2.writeNoException();
                return true;
            case 6:
                zq1 zq1VarB2 = ft2.B0(parcel.readStrongBinder());
                zq1 zq1VarB3 = ft2.B0(parcel.readStrongBinder());
                zzkg.zzb(parcel);
                zq1 zq1VarZzd = zzd(zq1VarB2, zq1VarB3);
                parcel2.writeNoException();
                zzkg.zzd(parcel2, zq1VarZzd);
                return true;
            case 7:
                zq1 zq1VarB4 = ft2.B0(parcel.readStrongBinder());
                zzkg.zzb(parcel);
                String strZzf = zzf(zq1VarB4);
                parcel2.writeNoException();
                parcel2.writeString(strZzf);
                return true;
            case 8:
                zq1 zq1VarB5 = ft2.B0(parcel.readStrongBinder());
                String string4 = parcel.readString();
                zzkg.zzb(parcel);
                String strZze = zze(zq1VarB5, string4);
                parcel2.writeNoException();
                parcel2.writeString(strZze);
                return true;
            case 9:
                zq1 zq1VarB6 = ft2.B0(parcel.readStrongBinder());
                zzkg.zzb(parcel);
                zzl(zq1VarB6);
                parcel2.writeNoException();
                return true;
            case 10:
                zq1 zq1VarB7 = ft2.B0(parcel.readStrongBinder());
                zq1 zq1VarB8 = ft2.B0(parcel.readStrongBinder());
                zzkg.zzb(parcel);
                zq1 zq1VarZzc = zzc(zq1VarB7, zq1VarB8);
                parcel2.writeNoException();
                zzkg.zzd(parcel2, zq1VarZzc);
                return true;
            case 11:
                parcel.readString();
                int i3 = zzkg.zza;
                parcel.readInt();
                zzkg.zzb(parcel);
                parcel2.writeNoException();
                parcel2.writeInt(0);
                return true;
            case 12:
                zq1 zq1VarB9 = ft2.B0(parcel.readStrongBinder());
                byte[] bArrCreateByteArray = parcel.createByteArray();
                zzkg.zzb(parcel);
                String strZzg = zzg(zq1VarB9, bArrCreateByteArray);
                parcel2.writeNoException();
                parcel2.writeString(strZzg);
                return true;
            case 13:
                zq1 zq1VarB10 = ft2.B0(parcel.readStrongBinder());
                zzkg.zzb(parcel);
                String strZzi = zzi(zq1VarB10);
                parcel2.writeNoException();
                parcel2.writeString(strZzi);
                return true;
            case 14:
                zq1 zq1VarB11 = ft2.B0(parcel.readStrongBinder());
                zq1 zq1VarB12 = ft2.B0(parcel.readStrongBinder());
                zq1 zq1VarB13 = ft2.B0(parcel.readStrongBinder());
                zzkg.zzb(parcel);
                String strZzk = zzk(zq1VarB11, zq1VarB12, zq1VarB13);
                parcel2.writeNoException();
                parcel2.writeString(strZzk);
                return true;
            case 15:
                zq1 zq1VarB14 = ft2.B0(parcel.readStrongBinder());
                zzkg.zzb(parcel);
                zzm(zq1VarB14);
                parcel2.writeNoException();
                return true;
            case 16:
            default:
                return false;
            case 17:
                zq1 zq1VarB15 = ft2.B0(parcel.readStrongBinder());
                zq1 zq1VarB16 = ft2.B0(parcel.readStrongBinder());
                zq1 zq1VarB17 = ft2.B0(parcel.readStrongBinder());
                zq1 zq1VarB18 = ft2.B0(parcel.readStrongBinder());
                zzkg.zzb(parcel);
                String strZzh = zzh(zq1VarB15, zq1VarB16, zq1VarB17, zq1VarB18);
                parcel2.writeNoException();
                parcel2.writeString(strZzh);
                return true;
            case 18:
                boolean zZzr = zzr();
                parcel2.writeNoException();
                int i4 = zzkg.zza;
                parcel2.writeInt(zZzr ? 1 : 0);
                return true;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                boolean zZzs = zzs();
                parcel2.writeNoException();
                int i5 = zzkg.zza;
                parcel2.writeInt(zZzs ? 1 : 0);
                return true;
            case 20:
                int iZzb = zzb();
                parcel2.writeNoException();
                parcel2.writeInt(iZzb);
                return true;
        }
    }
}
