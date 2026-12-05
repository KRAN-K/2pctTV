package defpackage;

import android.accounts.Account;
import android.app.PendingIntent;
import android.content.Intent;
import android.net.Uri;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.media3.ui.DefaultTimeBar;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.api.Scope;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class jm3 implements Parcelable.Creator {
    public final /* synthetic */ int a;

    public /* synthetic */ jm3(int i) {
        this.a = i;
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        br1 br1Var = null;
        Account account = null;
        yg0 yg0Var = null;
        r95 r95Var = null;
        ArrayList arrayListG = null;
        Uri uri = null;
        ArrayList arrayListI = null;
        Intent intent = null;
        PendingIntent pendingIntent = null;
        ArrayList arrayListI2 = null;
        boolean zL = false;
        int iP = 0;
        int iP2 = 0;
        int iP3 = 0;
        int iP4 = 0;
        int iP5 = 0;
        boolean zL2 = false;
        int iP6 = 0;
        int iP7 = 0;
        switch (this.a) {
            case 0:
                lm3 lm3Var = new lm3();
                IBinder strongBinder = parcel.readStrongBinder();
                int i = km3.f;
                if (strongBinder != null) {
                    IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface(br1.d);
                    if (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof br1)) {
                        ar1 ar1Var = new ar1();
                        ar1Var.e = strongBinder;
                        br1Var = ar1Var;
                    } else {
                        br1Var = (br1) iInterfaceQueryLocalInterface;
                    }
                }
                lm3Var.R = br1Var;
                return lm3Var;
            case 1:
                ArrayList arrayList = new ArrayList();
                parcel.readList(arrayList, zw3.class.getClassLoader());
                return new ax3(arrayList);
            case 2:
                return new zw3(parcel.readInt(), parcel.readLong(), parcel.readLong());
            case 3:
                return new bx3(parcel);
            case 4:
                return new sy3(parcel);
            case 5:
                return new ty3();
            case 6:
                return new wy3(parcel);
            case 7:
                pz3 pz3Var = new pz3();
                pz3Var.R = parcel.readInt();
                pz3Var.S = parcel.readInt();
                pz3Var.U = parcel.readInt() == 1;
                int i2 = parcel.readInt();
                if (i2 > 0) {
                    int[] iArr = new int[i2];
                    pz3Var.T = iArr;
                    parcel.readIntArray(iArr);
                }
                return pz3Var;
            case 8:
                qz3 qz3Var = new qz3();
                qz3Var.R = parcel.readInt();
                qz3Var.S = parcel.readInt();
                int i3 = parcel.readInt();
                qz3Var.T = i3;
                if (i3 > 0) {
                    int[] iArr2 = new int[i3];
                    qz3Var.U = iArr2;
                    parcel.readIntArray(iArr2);
                }
                int i4 = parcel.readInt();
                qz3Var.V = i4;
                if (i4 > 0) {
                    int[] iArr3 = new int[i4];
                    qz3Var.W = iArr3;
                    parcel.readIntArray(iArr3);
                }
                qz3Var.Y = parcel.readInt() == 1;
                qz3Var.Z = parcel.readInt() == 1;
                qz3Var.a0 = parcel.readInt() == 1;
                qz3Var.X = parcel.readArrayList(pz3.class.getClassLoader());
                return qz3Var;
            case 9:
                return new x04(parcel);
            case 10:
                return new c64(parcel);
            case 11:
                String string = parcel.readString();
                string.getClass();
                String string2 = parcel.readString();
                String[] strArrCreateStringArray = parcel.createStringArray();
                strArrCreateStringArray.getClass();
                return new ba4(string, string2, st1.n(strArrCreateStringArray));
            case 12:
                return new jb4(parcel.readLong(), parcel.readLong());
            case 13:
                return new rv4(parcel);
            case 14:
                return new i25(parcel);
            case 15:
                return new j25(parcel);
            case 16:
                int iT = y56.t(parcel);
                int iP8 = 0;
                while (parcel.dataPosition() < iT) {
                    int i5 = parcel.readInt();
                    char c = (char) i5;
                    if (c == 1) {
                        zL = y56.l(i5, parcel);
                    } else if (c != 2) {
                        y56.s(i5, parcel);
                    } else {
                        iP8 = y56.p(i5, parcel);
                    }
                }
                y56.k(iT, parcel);
                return new km2(iP8, zL);
            case 17:
                int iT2 = y56.t(parcel);
                while (parcel.dataPosition() < iT2) {
                    int i6 = parcel.readInt();
                    char c2 = (char) i6;
                    if (c2 == 1) {
                        iP7 = y56.p(i6, parcel);
                    } else if (c2 != 2) {
                        y56.s(i6, parcel);
                    } else {
                        arrayListI2 = y56.i(parcel, i6, kl2.CREATOR);
                    }
                }
                y56.k(iT2, parcel);
                return new p94(iP7, arrayListI2);
            case 18:
                int iT3 = y56.t(parcel);
                while (parcel.dataPosition() < iT3) {
                    int i7 = parcel.readInt();
                    if (((char) i7) != 1) {
                        y56.s(i7, parcel);
                    } else {
                        pendingIntent = (PendingIntent) y56.e(parcel, i7, PendingIntent.CREATOR);
                    }
                }
                y56.k(iT3, parcel);
                return new lm2(pendingIntent);
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                int iT4 = y56.t(parcel);
                int iP9 = 0;
                while (parcel.dataPosition() < iT4) {
                    int i8 = parcel.readInt();
                    char c3 = (char) i8;
                    if (c3 == 1) {
                        iP6 = y56.p(i8, parcel);
                    } else if (c3 == 2) {
                        iP9 = y56.p(i8, parcel);
                    } else if (c3 != 3) {
                        y56.s(i8, parcel);
                    } else {
                        intent = (Intent) y56.e(parcel, i8, Intent.CREATOR);
                    }
                }
                y56.k(iT4, parcel);
                return new d85(iP6, iP9, intent);
            case 20:
                int iT5 = y56.t(parcel);
                long jQ = 0;
                String strF = null;
                String strF2 = null;
                String strF3 = null;
                String strF4 = null;
                Uri uri2 = null;
                String strF5 = null;
                String strF6 = null;
                ArrayList arrayListI3 = null;
                String strF7 = null;
                String strF8 = null;
                int iP10 = 0;
                while (parcel.dataPosition() < iT5) {
                    int i9 = parcel.readInt();
                    switch ((char) i9) {
                        case 1:
                            iP10 = y56.p(i9, parcel);
                            break;
                        case 2:
                            strF = y56.f(i9, parcel);
                            break;
                        case 3:
                            strF2 = y56.f(i9, parcel);
                            break;
                        case 4:
                            strF3 = y56.f(i9, parcel);
                            break;
                        case 5:
                            strF4 = y56.f(i9, parcel);
                            break;
                        case 6:
                            uri2 = (Uri) y56.e(parcel, i9, Uri.CREATOR);
                            break;
                        case 7:
                            strF5 = y56.f(i9, parcel);
                            break;
                        case '\b':
                            jQ = y56.q(i9, parcel);
                            break;
                        case '\t':
                            strF6 = y56.f(i9, parcel);
                            break;
                        case '\n':
                            arrayListI3 = y56.i(parcel, i9, Scope.CREATOR);
                            break;
                        case 11:
                            strF7 = y56.f(i9, parcel);
                            break;
                        case '\f':
                            strF8 = y56.f(i9, parcel);
                            break;
                        default:
                            y56.s(i9, parcel);
                            break;
                    }
                }
                y56.k(iT5, parcel);
                return new GoogleSignInAccount(iP10, strF, strF2, strF3, strF4, uri2, strF5, jQ, strF6, arrayListI3, strF7, strF8);
            case 21:
                int iT6 = y56.t(parcel);
                String strF9 = null;
                String strF10 = null;
                while (parcel.dataPosition() < iT6) {
                    int i10 = parcel.readInt();
                    char c4 = (char) i10;
                    if (c4 == 1) {
                        arrayListI = y56.i(parcel, i10, g91.CREATOR);
                    } else if (c4 == 2) {
                        zL2 = y56.l(i10, parcel);
                    } else if (c4 == 3) {
                        strF9 = y56.f(i10, parcel);
                    } else if (c4 != 4) {
                        y56.s(i10, parcel);
                    } else {
                        strF10 = y56.f(i10, parcel);
                    }
                }
                y56.k(iT6, parcel);
                return new rc(arrayListI, zL2, strF9, strF10);
            case 22:
                int iT7 = y56.t(parcel);
                boolean zL3 = false;
                while (parcel.dataPosition() < iT7) {
                    int i11 = parcel.readInt();
                    char c5 = (char) i11;
                    if (c5 == 1) {
                        iP5 = y56.p(i11, parcel);
                    } else if (c5 != 2) {
                        y56.s(i11, parcel);
                    } else {
                        zL3 = y56.l(i11, parcel);
                    }
                }
                y56.k(iT7, parcel);
                return new mm2(iP5, zL3);
            case 23:
                int iT8 = y56.t(parcel);
                int iP11 = 0;
                int iP12 = 0;
                while (parcel.dataPosition() < iT8) {
                    int i12 = parcel.readInt();
                    char c6 = (char) i12;
                    if (c6 == 1) {
                        iP4 = y56.p(i12, parcel);
                    } else if (c6 == 2) {
                        uri = (Uri) y56.e(parcel, i12, Uri.CREATOR);
                    } else if (c6 == 3) {
                        iP11 = y56.p(i12, parcel);
                    } else if (c6 != 4) {
                        y56.s(i12, parcel);
                    } else {
                        iP12 = y56.p(i12, parcel);
                    }
                }
                y56.k(iT8, parcel);
                return new k35(iP4, uri, iP11, iP12);
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                int iT9 = y56.t(parcel);
                String strF11 = null;
                while (parcel.dataPosition() < iT9) {
                    int i13 = parcel.readInt();
                    char c7 = (char) i13;
                    if (c7 == 1) {
                        arrayListG = y56.g(i13, parcel);
                    } else if (c7 != 2) {
                        y56.s(i13, parcel);
                    } else {
                        strF11 = y56.f(i13, parcel);
                    }
                }
                y56.k(iT9, parcel);
                return new i95(strF11, arrayListG);
            case 25:
                int iT10 = y56.t(parcel);
                while (parcel.dataPosition() < iT10) {
                    int i14 = parcel.readInt();
                    char c8 = (char) i14;
                    if (c8 == 1) {
                        iP3 = y56.p(i14, parcel);
                    } else if (c8 != 2) {
                        y56.s(i14, parcel);
                    } else {
                        r95Var = (r95) y56.e(parcel, i14, r95.CREATOR);
                    }
                }
                y56.k(iT10, parcel);
                return new l95(iP3, r95Var);
            case DefaultTimeBar.DEFAULT_TOUCH_TARGET_HEIGHT_DP /* 26 */:
                int iT11 = y56.t(parcel);
                s95 s95Var = null;
                while (parcel.dataPosition() < iT11) {
                    int i15 = parcel.readInt();
                    char c9 = (char) i15;
                    if (c9 == 1) {
                        iP2 = y56.p(i15, parcel);
                    } else if (c9 == 2) {
                        yg0Var = (yg0) y56.e(parcel, i15, yg0.CREATOR);
                    } else if (c9 != 3) {
                        y56.s(i15, parcel);
                    } else {
                        s95Var = (s95) y56.e(parcel, i15, s95.CREATOR);
                    }
                }
                y56.k(iT11, parcel);
                return new m95(iP2, yg0Var, s95Var);
            case 27:
                int iT12 = y56.t(parcel);
                long jQ2 = 0;
                long jQ3 = 0;
                int iP13 = -1;
                String strF12 = null;
                String strF13 = null;
                int iP14 = 0;
                int iP15 = 0;
                int iP16 = 0;
                int iP17 = 0;
                while (parcel.dataPosition() < iT12) {
                    int i16 = parcel.readInt();
                    switch ((char) i16) {
                        case 1:
                            iP14 = y56.p(i16, parcel);
                            break;
                        case 2:
                            iP15 = y56.p(i16, parcel);
                            break;
                        case 3:
                            iP16 = y56.p(i16, parcel);
                            break;
                        case 4:
                            jQ2 = y56.q(i16, parcel);
                            break;
                        case 5:
                            jQ3 = y56.q(i16, parcel);
                            break;
                        case 6:
                            strF12 = y56.f(i16, parcel);
                            break;
                        case 7:
                            strF13 = y56.f(i16, parcel);
                            break;
                        case '\b':
                            iP17 = y56.p(i16, parcel);
                            break;
                        case '\t':
                            iP13 = y56.p(i16, parcel);
                            break;
                        default:
                            y56.s(i16, parcel);
                            break;
                    }
                }
                y56.k(iT12, parcel);
                return new kl2(iP14, iP15, iP16, jQ2, jQ3, strF12, strF13, iP17, iP13);
            case 28:
                int iT13 = y56.t(parcel);
                GoogleSignInAccount googleSignInAccount = null;
                int iP18 = 0;
                while (parcel.dataPosition() < iT13) {
                    int i17 = parcel.readInt();
                    char c10 = (char) i17;
                    if (c10 == 1) {
                        iP = y56.p(i17, parcel);
                    } else if (c10 == 2) {
                        account = (Account) y56.e(parcel, i17, Account.CREATOR);
                    } else if (c10 == 3) {
                        iP18 = y56.p(i17, parcel);
                    } else if (c10 != 4) {
                        y56.s(i17, parcel);
                    } else {
                        googleSignInAccount = (GoogleSignInAccount) y56.e(parcel, i17, GoogleSignInAccount.CREATOR);
                    }
                }
                y56.k(iT13, parcel);
                return new r95(iP, account, iP18, googleSignInAccount);
            default:
                int iT14 = y56.t(parcel);
                IBinder iBinderO = null;
                yg0 yg0Var2 = null;
                int iP19 = 0;
                boolean zL4 = false;
                boolean zL5 = false;
                while (parcel.dataPosition() < iT14) {
                    int i18 = parcel.readInt();
                    char c11 = (char) i18;
                    if (c11 == 1) {
                        iP19 = y56.p(i18, parcel);
                    } else if (c11 == 2) {
                        iBinderO = y56.o(i18, parcel);
                    } else if (c11 == 3) {
                        yg0Var2 = (yg0) y56.e(parcel, i18, yg0.CREATOR);
                    } else if (c11 == 4) {
                        zL4 = y56.l(i18, parcel);
                    } else if (c11 != 5) {
                        y56.s(i18, parcel);
                    } else {
                        zL5 = y56.l(i18, parcel);
                    }
                }
                y56.k(iT14, parcel);
                return new s95(iP19, iBinderO, yg0Var2, zL4, zL5);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new lm3[i];
            case 1:
                return new ax3[i];
            case 2:
                return new zw3[i];
            case 3:
                return new bx3[i];
            case 4:
                return new sy3[i];
            case 5:
                return new ty3[i];
            case 6:
                return new wy3[i];
            case 7:
                return new pz3[i];
            case 8:
                return new qz3[i];
            case 9:
                return new x04[i];
            case 10:
                return new c64[i];
            case 11:
                return new ba4[i];
            case 12:
                return new jb4[i];
            case 13:
                return new rv4[i];
            case 14:
                return new i25[i];
            case 15:
                return new j25[i];
            case 16:
                return new km2[i];
            case 17:
                return new p94[i];
            case 18:
                return new lm2[i];
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                return new d85[i];
            case 20:
                return new GoogleSignInAccount[i];
            case 21:
                return new rc[i];
            case 22:
                return new mm2[i];
            case 23:
                return new k35[i];
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                return new i95[i];
            case 25:
                return new l95[i];
            case DefaultTimeBar.DEFAULT_TOUCH_TARGET_HEIGHT_DP /* 26 */:
                return new m95[i];
            case 27:
                return new kl2[i];
            case 28:
                return new r95[i];
            default:
                return new s95[i];
        }
    }
}
