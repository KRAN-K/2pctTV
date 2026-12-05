package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import com.google.android.gms.cast.CastDevice;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class gh5 extends h85 {
    public final /* synthetic */ int f = 0;
    public final /* synthetic */ Object g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gh5(y50 y50Var) {
        super("com.google.android.gms.cast.framework.ICastConnectionController", 1);
        this.g = y50Var;
    }

    @Override // defpackage.h85
    public final boolean A0(int i, Parcel parcel, Parcel parcel2) {
        CastDevice castDevice;
        CastDevice castDevice2;
        int i2 = this.f;
        Object obj = this.g;
        boolean z = false;
        z = false;
        switch (i2) {
            case 0:
                at3 at3Var = (at3) obj;
                switch (i) {
                    case 1:
                        ft2 ft2Var = new ft2(at3Var);
                        parcel2.writeNoException();
                        bj5.d(parcel2, ft2Var);
                        return true;
                    case 2:
                        Bundle bundle = (Bundle) bj5.a(parcel, Bundle.CREATOR);
                        bj5.b(parcel);
                        ((y50) at3Var).h(bundle);
                        parcel2.writeNoException();
                        return true;
                    case 3:
                        Bundle bundle2 = (Bundle) bj5.a(parcel, Bundle.CREATOR);
                        bj5.b(parcel);
                        ((y50) at3Var).h(bundle2);
                        parcel2.writeNoException();
                        return true;
                    case 4:
                        int i3 = bj5.a;
                        int i4 = parcel.readInt() != 0 ? 1 : 0;
                        bj5.b(parcel);
                        y50 y50Var = (y50) at3Var;
                        me5 me5Var = y50Var.e;
                        if (me5Var != null) {
                            try {
                                ge5 ge5Var = (ge5) me5Var;
                                Parcel parcelA0 = ge5Var.A0();
                                parcelA0.writeInt(i4);
                                parcelA0.writeInt(0);
                                ge5Var.C0(6, parcelA0);
                            } catch (RemoteException unused) {
                                y50.m.b("Unable to call %s on %s.", "disconnectFromDevice", me5.class.getSimpleName());
                            }
                            y50Var.b(0);
                            break;
                        }
                        parcel2.writeNoException();
                        return true;
                    case 5:
                        y50 y50Var2 = (y50) at3Var;
                        k26.c();
                        sj3 sj3Var = y50Var2.j;
                        long jG = sj3Var == null ? 0L : sj3Var.g() - y50Var2.j.a();
                        parcel2.writeNoException();
                        parcel2.writeLong(jG);
                        return true;
                    case 6:
                        parcel2.writeNoException();
                        parcel2.writeInt(12451000);
                        return true;
                    case 7:
                        Bundle bundle3 = (Bundle) bj5.a(parcel, Bundle.CREATOR);
                        bj5.b(parcel);
                        ((y50) at3Var).k = CastDevice.d(bundle3);
                        parcel2.writeNoException();
                        return true;
                    case 8:
                        Bundle bundle4 = (Bundle) bj5.a(parcel, Bundle.CREATOR);
                        bj5.b(parcel);
                        ((y50) at3Var).k = CastDevice.d(bundle4);
                        parcel2.writeNoException();
                        return true;
                    case 9:
                        Bundle bundle5 = (Bundle) bj5.a(parcel, Bundle.CREATOR);
                        bj5.b(parcel);
                        y50 y50Var3 = (y50) at3Var;
                        CastDevice castDeviceD = CastDevice.d(bundle5);
                        if (castDeviceD != null) {
                            String str = castDeviceD.U;
                            if (!castDeviceD.equals(y50Var3.k)) {
                                if (!TextUtils.isEmpty(str) && ((castDevice2 = y50Var3.k) == null || !TextUtils.equals(castDevice2.U, str))) {
                                    z = true;
                                }
                                y50Var3.k = castDeviceD;
                                y50.m.a("update to device (%s) with name %s", castDeviceD, true != z ? "unchanged" : "changed");
                                if (z && (castDevice = y50Var3.k) != null) {
                                    nh6 nh6Var = y50Var3.h;
                                    if (nh6Var != null) {
                                        nh6.v.d("update Cast device to %s", castDevice);
                                        nh6Var.o = castDevice;
                                        nh6Var.b();
                                    }
                                    Iterator it = new HashSet(y50Var3.d).iterator();
                                    while (it.hasNext()) {
                                        ((bk6) it.next()).getClass();
                                    }
                                }
                            }
                        }
                        parcel2.writeNoException();
                        return true;
                    default:
                        return false;
                }
            case 1:
                vd5 vd5Var = (vd5) obj;
                w50 w50Var = vd5Var.d;
                if (i == 1) {
                    String string = parcel.readString();
                    bj5.b(parcel);
                    zq1 zq1VarD = new y50(vd5Var.a, vd5Var.b, string, vd5Var.d, vd5Var.e, new nh6(vd5Var.a, w50Var, vd5Var.e)).d();
                    parcel2.writeNoException();
                    bj5.d(parcel2, zq1VarD);
                    return true;
                }
                if (i == 2) {
                    boolean z2 = w50Var.V;
                    parcel2.writeNoException();
                    int i5 = bj5.a;
                    parcel2.writeInt(z2 ? 1 : 0);
                    return true;
                }
                if (i == 3) {
                    String str2 = vd5Var.b;
                    parcel2.writeNoException();
                    parcel2.writeString(str2);
                    return true;
                }
                if (i != 4) {
                    return false;
                }
                parcel2.writeNoException();
                parcel2.writeInt(12451000);
                return true;
            case 2:
                if (i != 1) {
                    if (i != 2) {
                        return false;
                    }
                    parcel2.writeNoException();
                    parcel2.writeInt(12451000);
                    return true;
                }
                long j = parcel.readLong();
                long j2 = parcel.readLong();
                bj5.b(parcel);
                ((up5) obj).publishProgress(Long.valueOf(j), Long.valueOf(j2));
                parcel2.writeNoException();
                return true;
            default:
                y50 y50Var4 = (y50) obj;
                if (i == 1) {
                    String string2 = parcel.readString();
                    String string3 = parcel.readString();
                    bj5.b(parcel);
                    mi5 mi5Var = y50Var4.i;
                    if (mi5Var != null && mi5Var.g()) {
                        mi5 mi5Var2 = y50Var4.i;
                        cv cvVarA = h94.a();
                        cvVarA.d = new vg5(mi5Var2, string2, string3, z ? 1 : 0);
                        cvVarA.b = 8407;
                        mi5Var2.doWrite(cvVarA.a()).b(new yb4(this, 13));
                    }
                    parcel2.writeNoException();
                    return true;
                }
                if (i == 2) {
                    String string4 = parcel.readString();
                    u12 u12Var = (u12) bj5.a(parcel, u12.CREATOR);
                    bj5.b(parcel);
                    mi5 mi5Var3 = y50Var4.i;
                    if (mi5Var3 != null && mi5Var3.g()) {
                        mi5 mi5Var4 = y50Var4.i;
                        cv cvVarA2 = h94.a();
                        cvVarA2.d = new j45(mi5Var4, string4, u12Var);
                        cvVarA2.b = 8406;
                        mi5Var4.doWrite(cvVarA2.a()).b(new f34(this, 19));
                    }
                    parcel2.writeNoException();
                    return true;
                }
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            return false;
                        }
                        parcel2.writeNoException();
                        parcel2.writeInt(12451000);
                        return true;
                    }
                    int i6 = parcel.readInt();
                    bj5.b(parcel);
                    y50.f(y50Var4, i6);
                    parcel2.writeNoException();
                    return true;
                }
                String string5 = parcel.readString();
                bj5.b(parcel);
                mi5 mi5Var5 = y50Var4.i;
                if (mi5Var5 != null && mi5Var5.g()) {
                    mi5 mi5Var6 = y50Var4.i;
                    cv cvVarA3 = h94.a();
                    cvVarA3.d = new v06(17, mi5Var6, string5, z);
                    cvVarA3.b = 8409;
                    mi5Var6.doWrite(cvVarA3.a());
                }
                parcel2.writeNoException();
                return true;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gh5(at3 at3Var) {
        super("com.google.android.gms.cast.framework.ISessionProxy", 1);
        this.g = at3Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gh5(vd5 vd5Var) {
        super("com.google.android.gms.cast.framework.ISessionProvider", 1);
        this.g = vd5Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gh5(up5 up5Var) {
        super("com.google.android.gms.cast.framework.media.internal.IFetchBitmapTaskProgressPublisher", 1);
        this.g = up5Var;
    }
}
