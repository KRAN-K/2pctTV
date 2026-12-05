package defpackage;

import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class hh5 extends h85 {
    public final pt3 f;
    public final Class g;

    public hh5(pt3 pt3Var) {
        super("com.google.android.gms.cast.framework.ISessionManagerListener", 1);
        this.f = pt3Var;
        this.g = y50.class;
    }

    @Override // defpackage.h85
    public final boolean A0(int i, Parcel parcel, Parcel parcel2) {
        Class cls = this.g;
        pt3 pt3Var = this.f;
        switch (i) {
            case 1:
                ft2 ft2Var = new ft2(pt3Var);
                parcel2.writeNoException();
                bj5.d(parcel2, ft2Var);
                return true;
            case 2:
                zq1 zq1VarB0 = ft2.B0(parcel.readStrongBinder());
                bj5.b(parcel);
                at3 at3Var = (at3) ft2.C0(zq1VarB0);
                if (cls.isInstance(at3Var) && pt3Var != null) {
                    pt3Var.H((at3) cls.cast(at3Var));
                }
                parcel2.writeNoException();
                return true;
            case 3:
                zq1 zq1VarB1 = ft2.B0(parcel.readStrongBinder());
                String string = parcel.readString();
                bj5.b(parcel);
                at3 at3Var2 = (at3) ft2.C0(zq1VarB1);
                if (cls.isInstance(at3Var2) && pt3Var != null) {
                    pt3Var.G((at3) cls.cast(at3Var2), string);
                }
                parcel2.writeNoException();
                return true;
            case 4:
                zq1 zq1VarB2 = ft2.B0(parcel.readStrongBinder());
                int i2 = parcel.readInt();
                bj5.b(parcel);
                at3 at3Var3 = (at3) ft2.C0(zq1VarB2);
                if (cls.isInstance(at3Var3) && pt3Var != null) {
                    pt3Var.g((at3) cls.cast(at3Var3), i2);
                }
                parcel2.writeNoException();
                return true;
            case 5:
                zq1 zq1VarB3 = ft2.B0(parcel.readStrongBinder());
                bj5.b(parcel);
                at3 at3Var4 = (at3) ft2.C0(zq1VarB3);
                if (cls.isInstance(at3Var4) && pt3Var != null) {
                    pt3Var.x((at3) cls.cast(at3Var4));
                }
                parcel2.writeNoException();
                return true;
            case 6:
                zq1 zq1VarB4 = ft2.B0(parcel.readStrongBinder());
                int i3 = parcel.readInt();
                bj5.b(parcel);
                at3 at3Var5 = (at3) ft2.C0(zq1VarB4);
                if (cls.isInstance(at3Var5) && pt3Var != null) {
                    pt3Var.t((at3) cls.cast(at3Var5), i3);
                }
                parcel2.writeNoException();
                return true;
            case 7:
                zq1 zq1VarB5 = ft2.B0(parcel.readStrongBinder());
                String string2 = parcel.readString();
                bj5.b(parcel);
                at3 at3Var6 = (at3) ft2.C0(zq1VarB5);
                if (cls.isInstance(at3Var6) && pt3Var != null) {
                    pt3Var.L((at3) cls.cast(at3Var6), string2);
                }
                parcel2.writeNoException();
                return true;
            case 8:
                zq1 zq1VarB6 = ft2.B0(parcel.readStrongBinder());
                int i4 = bj5.a;
                boolean z = parcel.readInt() != 0;
                bj5.b(parcel);
                at3 at3Var7 = (at3) ft2.C0(zq1VarB6);
                if (cls.isInstance(at3Var7) && pt3Var != null) {
                    pt3Var.B((at3) cls.cast(at3Var7), z);
                }
                parcel2.writeNoException();
                return true;
            case 9:
                zq1 zq1VarB7 = ft2.B0(parcel.readStrongBinder());
                int i5 = parcel.readInt();
                bj5.b(parcel);
                at3 at3Var8 = (at3) ft2.C0(zq1VarB7);
                if (cls.isInstance(at3Var8) && pt3Var != null) {
                    pt3Var.y((at3) cls.cast(at3Var8), i5);
                }
                parcel2.writeNoException();
                return true;
            case 10:
                zq1 zq1VarB8 = ft2.B0(parcel.readStrongBinder());
                int i6 = parcel.readInt();
                bj5.b(parcel);
                at3 at3Var9 = (at3) ft2.C0(zq1VarB8);
                if (cls.isInstance(at3Var9) && pt3Var != null) {
                    pt3Var.Q((at3) cls.cast(at3Var9), i6);
                }
                parcel2.writeNoException();
                return true;
            case 11:
                parcel2.writeNoException();
                parcel2.writeInt(12451000);
                return true;
            default:
                return false;
        }
    }
}
