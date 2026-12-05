package defpackage;

import android.accounts.Account;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.cast.CastDevice;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.BinderWrapper;
import com.google.crypto.tink.subtle.Base64;
import java.util.ArrayList;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class nm5 implements Parcelable.Creator {
    public final /* synthetic */ int a;

    public /* synthetic */ nm5(int i) {
        this.a = i;
    }

    public static void a(ch1 ch1Var, Parcel parcel, int i) {
        int iP = a66.p(20293, parcel);
        int i2 = ch1Var.R;
        a66.r(parcel, 1, 4);
        parcel.writeInt(i2);
        int i3 = ch1Var.S;
        a66.r(parcel, 2, 4);
        parcel.writeInt(i3);
        int i4 = ch1Var.T;
        a66.r(parcel, 3, 4);
        parcel.writeInt(i4);
        a66.l(parcel, 4, ch1Var.U);
        a66.h(parcel, 5, ch1Var.V);
        a66.n(parcel, 6, ch1Var.W, i);
        a66.f(parcel, 7, ch1Var.X);
        a66.k(parcel, 8, ch1Var.Y, i);
        a66.n(parcel, 10, ch1Var.Z, i);
        a66.n(parcel, 11, ch1Var.a0, i);
        boolean z = ch1Var.b0;
        a66.r(parcel, 12, 4);
        parcel.writeInt(z ? 1 : 0);
        int i5 = ch1Var.c0;
        a66.r(parcel, 13, 4);
        parcel.writeInt(i5);
        boolean z2 = ch1Var.d0;
        a66.r(parcel, 14, 4);
        parcel.writeInt(z2 ? 1 : 0);
        a66.l(parcel, 15, ch1Var.e0);
        a66.q(iP, parcel);
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        tw1 tw1Var = null;
        String strF = null;
        Bundle bundleA = null;
        byte[] bArrB = null;
        String strF2 = null;
        tw1Var = null;
        int iP = 0;
        int iP2 = 0;
        int iP3 = 0;
        boolean zL = false;
        int iP4 = 0;
        int iP5 = 0;
        switch (this.a) {
            case 0:
                int iT = y56.t(parcel);
                yc2 yc2Var = null;
                String strF3 = null;
                while (parcel.dataPosition() < iT) {
                    int i = parcel.readInt();
                    char c = (char) i;
                    if (c == 2) {
                        yc2Var = (yc2) y56.e(parcel, i, yc2.CREATOR);
                    } else if (c != 3) {
                        y56.s(i, parcel);
                    } else {
                        strF3 = y56.f(i, parcel);
                    }
                }
                y56.k(iT, parcel);
                Pattern pattern = z50.a;
                if (strF3 != null) {
                    try {
                        tw1Var = new tw1(strF3);
                    } catch (sw1 unused) {
                    }
                }
                return new ut3(yc2Var, tw1Var);
            case 1:
                int iT2 = y56.t(parcel);
                float f = 0.0f;
                String strF4 = null;
                String strF5 = null;
                int iP6 = 0;
                int iP7 = 0;
                int iP8 = 0;
                int iP9 = 0;
                int iP10 = 0;
                int iP11 = 0;
                int iP12 = 0;
                int iP13 = 0;
                int iP14 = 0;
                while (parcel.dataPosition() < iT2) {
                    int i2 = parcel.readInt();
                    switch ((char) i2) {
                        case 2:
                            y56.v(parcel, i2, 4);
                            f = parcel.readFloat();
                            break;
                        case 3:
                            iP6 = y56.p(i2, parcel);
                            break;
                        case 4:
                            iP7 = y56.p(i2, parcel);
                            break;
                        case 5:
                            iP8 = y56.p(i2, parcel);
                            break;
                        case 6:
                            iP9 = y56.p(i2, parcel);
                            break;
                        case 7:
                            iP10 = y56.p(i2, parcel);
                            break;
                        case '\b':
                            iP11 = y56.p(i2, parcel);
                            break;
                        case '\t':
                            iP12 = y56.p(i2, parcel);
                            break;
                        case '\n':
                            strF4 = y56.f(i2, parcel);
                            break;
                        case 11:
                            iP13 = y56.p(i2, parcel);
                            break;
                        case '\f':
                            iP14 = y56.p(i2, parcel);
                            break;
                        case '\r':
                            strF5 = y56.f(i2, parcel);
                            break;
                        default:
                            y56.s(i2, parcel);
                            break;
                    }
                }
                y56.k(iT2, parcel);
                return new ja4(f, iP6, iP7, iP8, iP9, iP10, iP11, iP12, strF4, iP13, iP14, strF5);
            case 2:
                int iT3 = y56.t(parcel);
                String strF6 = null;
                while (parcel.dataPosition() < iT3) {
                    int i3 = parcel.readInt();
                    char c2 = (char) i3;
                    if (c2 == 2) {
                        strF2 = y56.f(i3, parcel);
                    } else if (c2 != 3) {
                        y56.s(i3, parcel);
                    } else {
                        strF6 = y56.f(i3, parcel);
                    }
                }
                y56.k(iT3, parcel);
                return new vw4(strF2, strF6);
            case 3:
                int iT4 = y56.t(parcel);
                int iP15 = 0;
                int iP16 = 0;
                while (parcel.dataPosition() < iT4) {
                    int i4 = parcel.readInt();
                    char c3 = (char) i4;
                    if (c3 == 2) {
                        iP = y56.p(i4, parcel);
                    } else if (c3 == 3) {
                        iP15 = y56.p(i4, parcel);
                    } else if (c3 != 4) {
                        y56.s(i4, parcel);
                    } else {
                        iP16 = y56.p(i4, parcel);
                    }
                }
                y56.k(iT4, parcel);
                return new vy4(iP, iP15, iP16);
            case 4:
                return new op5(parcel.readArrayList(op5.class.getClassLoader()));
            case 5:
                int iT5 = y56.t(parcel);
                int iP17 = 0;
                int iP18 = 0;
                while (parcel.dataPosition() < iT5) {
                    int i5 = parcel.readInt();
                    char c4 = (char) i5;
                    if (c4 == 2) {
                        iP5 = y56.p(i5, parcel);
                    } else if (c4 == 3) {
                        iP17 = y56.p(i5, parcel);
                    } else if (c4 != 4) {
                        y56.s(i5, parcel);
                    } else {
                        iP18 = y56.p(i5, parcel);
                    }
                }
                y56.k(iT5, parcel);
                return new qs1(iP5, iP17, iP18);
            case 6:
                return new BinderWrapper(parcel);
            case 7:
                int iT6 = y56.t(parcel);
                while (parcel.dataPosition() < iT6) {
                    int i6 = parcel.readInt();
                    char c5 = (char) i6;
                    if (c5 == 1) {
                        iP4 = y56.p(i6, parcel);
                    } else if (c5 != 2) {
                        y56.s(i6, parcel);
                    } else {
                        bArrB = y56.b(i6, parcel);
                    }
                }
                y56.k(iT6, parcel);
                return new qu5(iP4, bArrB);
            case 8:
                int iT7 = y56.t(parcel);
                while (parcel.dataPosition() < iT7) {
                    int i7 = parcel.readInt();
                    if (((char) i7) != 2) {
                        y56.s(i7, parcel);
                    } else {
                        zL = y56.l(i7, parcel);
                    }
                }
                y56.k(iT7, parcel);
                return new dx5(zL);
            case 9:
                int iT8 = y56.t(parcel);
                eh0 eh0Var = null;
                int iP19 = 0;
                g91[] g91VarArr = null;
                while (parcel.dataPosition() < iT8) {
                    int i8 = parcel.readInt();
                    char c6 = (char) i8;
                    if (c6 == 1) {
                        bundleA = y56.a(i8, parcel);
                    } else if (c6 == 2) {
                        g91VarArr = (g91[]) y56.h(parcel, i8, g91.CREATOR);
                    } else if (c6 == 3) {
                        iP19 = y56.p(i8, parcel);
                    } else if (c6 != 4) {
                        y56.s(i8, parcel);
                    } else {
                        eh0Var = (eh0) y56.e(parcel, i8, eh0.CREATOR);
                    }
                }
                y56.k(iT8, parcel);
                gz5 gz5Var = new gz5();
                gz5Var.R = bundleA;
                gz5Var.S = g91VarArr;
                gz5Var.T = iP19;
                gz5Var.U = eh0Var;
                return gz5Var;
            case 10:
                int iT9 = y56.t(parcel);
                in3 in3Var = null;
                int[] iArrC = null;
                int[] iArrC2 = null;
                boolean zL2 = false;
                boolean zL3 = false;
                int iP20 = 0;
                while (parcel.dataPosition() < iT9) {
                    int i9 = parcel.readInt();
                    switch ((char) i9) {
                        case 1:
                            in3Var = (in3) y56.e(parcel, i9, in3.CREATOR);
                            break;
                        case 2:
                            zL2 = y56.l(i9, parcel);
                            break;
                        case 3:
                            zL3 = y56.l(i9, parcel);
                            break;
                        case 4:
                            iArrC = y56.c(i9, parcel);
                            break;
                        case 5:
                            iP20 = y56.p(i9, parcel);
                            break;
                        case 6:
                            iArrC2 = y56.c(i9, parcel);
                            break;
                        default:
                            y56.s(i9, parcel);
                            break;
                    }
                }
                y56.k(iT9, parcel);
                return new eh0(in3Var, zL2, zL3, iArrC, iP20, iArrC2);
            case 11:
                int iT10 = y56.t(parcel);
                while (parcel.dataPosition() < iT10) {
                    int i10 = parcel.readInt();
                    if (((char) i10) != 2) {
                        y56.s(i10, parcel);
                    } else {
                        iP3 = y56.p(i10, parcel);
                    }
                }
                y56.k(iT10, parcel);
                return new x06(iP3);
            case 12:
                int iT11 = y56.t(parcel);
                Bundle bundle = new Bundle();
                Scope[] scopeArr = ch1.f0;
                g91[] g91VarArr2 = ch1.g0;
                g91[] g91VarArr3 = g91VarArr2;
                String strF7 = null;
                IBinder iBinderO = null;
                Account account = null;
                String strF8 = null;
                int iP21 = 0;
                int iP22 = 0;
                int iP23 = 0;
                boolean zL4 = false;
                int iP24 = 0;
                boolean zL5 = false;
                while (parcel.dataPosition() < iT11) {
                    int i11 = parcel.readInt();
                    switch ((char) i11) {
                        case 1:
                            iP21 = y56.p(i11, parcel);
                            break;
                        case 2:
                            iP22 = y56.p(i11, parcel);
                            break;
                        case 3:
                            iP23 = y56.p(i11, parcel);
                            break;
                        case 4:
                            strF7 = y56.f(i11, parcel);
                            break;
                        case 5:
                            iBinderO = y56.o(i11, parcel);
                            break;
                        case 6:
                            scopeArr = (Scope[]) y56.h(parcel, i11, Scope.CREATOR);
                            break;
                        case 7:
                            bundle = y56.a(i11, parcel);
                            break;
                        case '\b':
                            account = (Account) y56.e(parcel, i11, Account.CREATOR);
                            break;
                        case '\t':
                        default:
                            y56.s(i11, parcel);
                            break;
                        case '\n':
                            g91VarArr2 = (g91[]) y56.h(parcel, i11, g91.CREATOR);
                            break;
                        case 11:
                            g91VarArr3 = (g91[]) y56.h(parcel, i11, g91.CREATOR);
                            break;
                        case '\f':
                            zL4 = y56.l(i11, parcel);
                            break;
                        case '\r':
                            iP24 = y56.p(i11, parcel);
                            break;
                        case 14:
                            zL5 = y56.l(i11, parcel);
                            break;
                        case 15:
                            strF8 = y56.f(i11, parcel);
                            break;
                    }
                }
                y56.k(iT11, parcel);
                return new ch1(iP21, iP22, iP23, strF7, iBinderO, scopeArr, bundle, account, g91VarArr2, g91VarArr3, zL4, iP24, zL5, strF8);
            case 13:
                int iT12 = y56.t(parcel);
                double dN = 0.0d;
                String strF9 = null;
                ArrayList arrayListG = null;
                u12 u12Var = null;
                v50 v50Var = null;
                ArrayList arrayListG2 = null;
                dx5 dx5Var = null;
                x06 x06Var = null;
                boolean zL6 = false;
                boolean zL7 = false;
                boolean zL8 = false;
                boolean zL9 = false;
                boolean zL10 = false;
                boolean zL11 = false;
                boolean zL12 = false;
                boolean zL13 = false;
                while (parcel.dataPosition() < iT12) {
                    int i12 = parcel.readInt();
                    switch ((char) i12) {
                        case 2:
                            strF9 = y56.f(i12, parcel);
                            break;
                        case 3:
                            arrayListG = y56.g(i12, parcel);
                            break;
                        case 4:
                            zL6 = y56.l(i12, parcel);
                            break;
                        case 5:
                            u12Var = (u12) y56.e(parcel, i12, u12.CREATOR);
                            break;
                        case 6:
                            zL7 = y56.l(i12, parcel);
                            break;
                        case 7:
                            v50Var = (v50) y56.e(parcel, i12, v50.CREATOR);
                            break;
                        case '\b':
                            zL8 = y56.l(i12, parcel);
                            break;
                        case '\t':
                            dN = y56.n(i12, parcel);
                            break;
                        case '\n':
                            zL9 = y56.l(i12, parcel);
                            break;
                        case 11:
                            zL10 = y56.l(i12, parcel);
                            break;
                        case '\f':
                            zL11 = y56.l(i12, parcel);
                            break;
                        case '\r':
                            arrayListG2 = y56.g(i12, parcel);
                            break;
                        case 14:
                            zL12 = y56.l(i12, parcel);
                            break;
                        case 15:
                            y56.p(i12, parcel);
                            break;
                        case 16:
                            zL13 = y56.l(i12, parcel);
                            break;
                        case 17:
                            dx5Var = (dx5) y56.e(parcel, i12, dx5.CREATOR);
                            break;
                        case 18:
                            x06Var = (x06) y56.e(parcel, i12, x06.CREATOR);
                            break;
                        default:
                            y56.s(i12, parcel);
                            break;
                    }
                }
                y56.k(iT12, parcel);
                return new w50(strF9, arrayListG, zL6, u12Var, zL7, v50Var, zL8, dN, zL9, zL10, zL11, arrayListG2, zL12, zL13, dx5Var, x06Var);
            case 14:
                int iT13 = y56.t(parcel);
                int iP25 = -1;
                String strF10 = null;
                String strF11 = null;
                String strF12 = null;
                String strF13 = null;
                String strF14 = null;
                ArrayList arrayListI = null;
                String strF15 = null;
                String strF16 = null;
                String strF17 = null;
                byte[] bArrB2 = null;
                String strF18 = null;
                ok6 ok6Var = null;
                Integer numValueOf = null;
                int iP26 = 0;
                int iP27 = 0;
                int iP28 = 0;
                boolean zL14 = false;
                while (parcel.dataPosition() < iT13) {
                    int i13 = parcel.readInt();
                    switch ((char) i13) {
                        case 2:
                            strF10 = y56.f(i13, parcel);
                            break;
                        case 3:
                            strF11 = y56.f(i13, parcel);
                            break;
                        case 4:
                            strF12 = y56.f(i13, parcel);
                            break;
                        case 5:
                            strF13 = y56.f(i13, parcel);
                            break;
                        case 6:
                            strF14 = y56.f(i13, parcel);
                            break;
                        case 7:
                            iP26 = y56.p(i13, parcel);
                            break;
                        case '\b':
                            arrayListI = y56.i(parcel, i13, k35.CREATOR);
                            break;
                        case '\t':
                            iP27 = y56.p(i13, parcel);
                            break;
                        case '\n':
                            iP25 = y56.p(i13, parcel);
                            break;
                        case 11:
                            strF15 = y56.f(i13, parcel);
                            break;
                        case '\f':
                            strF16 = y56.f(i13, parcel);
                            break;
                        case '\r':
                            iP28 = y56.p(i13, parcel);
                            break;
                        case 14:
                            strF17 = y56.f(i13, parcel);
                            break;
                        case 15:
                            bArrB2 = y56.b(i13, parcel);
                            break;
                        case 16:
                            strF18 = y56.f(i13, parcel);
                            break;
                        case 17:
                            zL14 = y56.l(i13, parcel);
                            break;
                        case 18:
                            ok6Var = (ok6) y56.e(parcel, i13, ok6.CREATOR);
                            break;
                        case Base64.Encoder.LINE_GROUPS /* 19 */:
                            int iR = y56.r(i13, parcel);
                            if (iR != 0) {
                                y56.u(parcel, iR, 4);
                                numValueOf = Integer.valueOf(parcel.readInt());
                            } else {
                                numValueOf = null;
                            }
                            break;
                        default:
                            y56.s(i13, parcel);
                            break;
                    }
                }
                y56.k(iT13, parcel);
                return new CastDevice(strF10, strF11, strF12, strF13, strF14, iP26, arrayListI, iP27, iP25, strF15, strF16, iP28, strF17, bArrB2, strF18, zL14, ok6Var, numValueOf);
            default:
                int iT14 = y56.t(parcel);
                String strF19 = null;
                while (parcel.dataPosition() < iT14) {
                    int i14 = parcel.readInt();
                    char c7 = (char) i14;
                    if (c7 == 2) {
                        strF = y56.f(i14, parcel);
                    } else if (c7 == 3) {
                        iP2 = y56.p(i14, parcel);
                    } else if (c7 != 4) {
                        y56.s(i14, parcel);
                    } else {
                        strF19 = y56.f(i14, parcel);
                    }
                }
                y56.k(iT14, parcel);
                return new cr2(strF, iP2, strF19);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new ut3[i];
            case 1:
                return new ja4[i];
            case 2:
                return new vw4[i];
            case 3:
                return new vy4[i];
            case 4:
                return new op5[i];
            case 5:
                return new qs1[i];
            case 6:
                return new BinderWrapper[i];
            case 7:
                return new qu5[i];
            case 8:
                return new dx5[i];
            case 9:
                return new gz5[i];
            case 10:
                return new eh0[i];
            case 11:
                return new x06[i];
            case 12:
                return new ch1[i];
            case 13:
                return new w50[i];
            case 14:
                return new CastDevice[i];
            default:
                return new cr2[i];
        }
    }
}
