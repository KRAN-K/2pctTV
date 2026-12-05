package defpackage;

import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class r96 extends b85 {
    public final zq1 G0(ft2 ft2Var, String str, int i) {
        Parcel parcelA0 = A0();
        cj5.c(parcelA0, ft2Var);
        parcelA0.writeString(str);
        parcelA0.writeInt(i);
        Parcel parcelZ0 = z0(2, parcelA0);
        zq1 zq1VarB0 = ft2.B0(parcelZ0.readStrongBinder());
        parcelZ0.recycle();
        return zq1VarB0;
    }

    public final zq1 H0(ft2 ft2Var, String str, int i, ft2 ft2Var2) {
        Parcel parcelA0 = A0();
        cj5.c(parcelA0, ft2Var);
        parcelA0.writeString(str);
        parcelA0.writeInt(i);
        cj5.c(parcelA0, ft2Var2);
        Parcel parcelZ0 = z0(8, parcelA0);
        zq1 zq1VarB0 = ft2.B0(parcelZ0.readStrongBinder());
        parcelZ0.recycle();
        return zq1VarB0;
    }

    public final zq1 I0(ft2 ft2Var, String str, int i) {
        Parcel parcelA0 = A0();
        cj5.c(parcelA0, ft2Var);
        parcelA0.writeString(str);
        parcelA0.writeInt(i);
        Parcel parcelZ0 = z0(4, parcelA0);
        zq1 zq1VarB0 = ft2.B0(parcelZ0.readStrongBinder());
        parcelZ0.recycle();
        return zq1VarB0;
    }

    public final zq1 J0(ft2 ft2Var, String str, boolean z, long j) {
        Parcel parcelA0 = A0();
        cj5.c(parcelA0, ft2Var);
        parcelA0.writeString(str);
        parcelA0.writeInt(z ? 1 : 0);
        parcelA0.writeLong(j);
        Parcel parcelZ0 = z0(7, parcelA0);
        zq1 zq1VarB0 = ft2.B0(parcelZ0.readStrongBinder());
        parcelZ0.recycle();
        return zq1VarB0;
    }
}
