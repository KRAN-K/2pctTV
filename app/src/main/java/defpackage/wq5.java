package defpackage;

import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class wq5 extends b85 implements er5 {
    @Override // defpackage.er5
    public final String zze(zq1 zq1Var, String str) {
        Parcel parcelA0 = A0();
        nq5.b(parcelA0, zq1Var);
        parcelA0.writeString("");
        Parcel parcelE0 = E0(8, parcelA0);
        String string = parcelE0.readString();
        parcelE0.recycle();
        return string;
    }

    @Override // defpackage.er5
    public final String zzg(zq1 zq1Var, byte[] bArr) {
        Parcel parcelA0 = A0();
        nq5.b(parcelA0, zq1Var);
        parcelA0.writeByteArray(null);
        Parcel parcelE0 = E0(12, parcelA0);
        String string = parcelE0.readString();
        parcelE0.recycle();
        return string;
    }

    @Override // defpackage.er5
    public final String zzk(zq1 zq1Var, zq1 zq1Var2, zq1 zq1Var3) {
        Parcel parcelA0 = A0();
        nq5.b(parcelA0, zq1Var);
        nq5.b(parcelA0, zq1Var2);
        nq5.b(parcelA0, zq1Var3);
        Parcel parcelE0 = E0(14, parcelA0);
        String string = parcelE0.readString();
        parcelE0.recycle();
        return string;
    }

    @Override // defpackage.er5
    public final void zzl(zq1 zq1Var) {
        Parcel parcelA0 = A0();
        nq5.b(parcelA0, zq1Var);
        F0(9, parcelA0);
    }
}
