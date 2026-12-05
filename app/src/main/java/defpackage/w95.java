package defpackage;

import android.app.PendingIntent;
import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.media3.ui.DefaultTimeBar;
import com.google.android.gms.cast.MediaError;
import com.google.android.gms.cast.MediaInfo;
import com.google.android.gms.cast.MediaTrack;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.api.Status;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.util.ArrayList;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class w95 implements Parcelable.Creator {
    public final /* synthetic */ int a;

    public /* synthetic */ w95(int i) {
        this.a = i;
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        tw1 tw1Var;
        tw1 tw1Var2;
        tw1 tw1Var3;
        double dN = 0.0d;
        long jQ = 0;
        int iP = 0;
        int iP2 = 0;
        int iP3 = 0;
        int iP4 = 0;
        int iP5 = 0;
        int iP6 = 0;
        boolean zL = false;
        int iP7 = 0;
        int iP8 = 0;
        int iP9 = 0;
        boolean zL2 = false;
        int iP10 = 0;
        String strF = null;
        String strF2 = null;
        String strF3 = null;
        String strF4 = null;
        ArrayList arrayListI = null;
        String strF5 = null;
        String strF6 = null;
        String strF7 = null;
        PendingIntent pendingIntent = null;
        String strF8 = null;
        hf5 hf5Var = null;
        String strF9 = null;
        bg bgVar = null;
        switch (this.a) {
            case 0:
                int iT = y56.t(parcel);
                boolean zL3 = false;
                boolean zL4 = false;
                String strF10 = null;
                String strF11 = null;
                IBinder iBinderO = null;
                ss2 ss2Var = null;
                while (parcel.dataPosition() < iT) {
                    int i = parcel.readInt();
                    switch ((char) i) {
                        case 2:
                            strF10 = y56.f(i, parcel);
                            break;
                        case 3:
                            strF11 = y56.f(i, parcel);
                            break;
                        case 4:
                            iBinderO = y56.o(i, parcel);
                            break;
                        case 5:
                            ss2Var = (ss2) y56.e(parcel, i, ss2.CREATOR);
                            break;
                        case 6:
                            zL3 = y56.l(i, parcel);
                            break;
                        case 7:
                            zL4 = y56.l(i, parcel);
                            break;
                        default:
                            y56.s(i, parcel);
                            break;
                    }
                }
                y56.k(iT, parcel);
                return new v50(strF10, strF11, iBinderO, ss2Var, zL3, zL4);
            case 1:
                int iT2 = y56.t(parcel);
                while (parcel.dataPosition() < iT2) {
                    int i2 = parcel.readInt();
                    char c = (char) i2;
                    if (c == 1) {
                        iP = y56.p(i2, parcel);
                    } else if (c != 2) {
                        y56.s(i2, parcel);
                    } else {
                        strF = y56.f(i2, parcel);
                    }
                }
                y56.k(iT2, parcel);
                return new Scope(iP, strF);
            case 2:
                int iT3 = y56.t(parcel);
                long jQ2 = 0;
                long jQ3 = 0;
                String strF12 = null;
                String strF13 = null;
                String strF14 = null;
                String strF15 = null;
                String strF16 = null;
                String strF17 = null;
                String strF18 = null;
                String strF19 = null;
                String strF20 = null;
                vw4 vw4Var = null;
                while (parcel.dataPosition() < iT3) {
                    int i3 = parcel.readInt();
                    switch ((char) i3) {
                        case 2:
                            strF12 = y56.f(i3, parcel);
                            break;
                        case 3:
                            strF13 = y56.f(i3, parcel);
                            break;
                        case 4:
                            jQ2 = y56.q(i3, parcel);
                            break;
                        case 5:
                            strF14 = y56.f(i3, parcel);
                            break;
                        case 6:
                            strF15 = y56.f(i3, parcel);
                            break;
                        case 7:
                            strF16 = y56.f(i3, parcel);
                            break;
                        case '\b':
                            strF17 = y56.f(i3, parcel);
                            break;
                        case '\t':
                            strF18 = y56.f(i3, parcel);
                            break;
                        case '\n':
                            strF19 = y56.f(i3, parcel);
                            break;
                        case 11:
                            jQ3 = y56.q(i3, parcel);
                            break;
                        case '\f':
                            strF20 = y56.f(i3, parcel);
                            break;
                        case '\r':
                            vw4Var = (vw4) y56.e(parcel, i3, vw4.CREATOR);
                            break;
                        default:
                            y56.s(i3, parcel);
                            break;
                    }
                }
                y56.k(iT3, parcel);
                return new s6(strF12, strF13, jQ2, strF14, strF15, strF16, strF17, strF18, strF19, jQ3, strF20, vw4Var);
            case 3:
                int iT4 = y56.t(parcel);
                long jQ4 = 0;
                int iP11 = 0;
                int iP12 = 0;
                int iP13 = 0;
                int iP14 = 0;
                int iP15 = 0;
                int iP16 = 0;
                int iP17 = 0;
                int iP18 = 0;
                int iP19 = 0;
                int iP20 = 0;
                int iP21 = 0;
                int iP22 = 0;
                int iP23 = 0;
                int iP24 = 0;
                int iP25 = 0;
                int iP26 = 0;
                int iP27 = 0;
                int iP28 = 0;
                int iP29 = 0;
                int iP30 = 0;
                int iP31 = 0;
                int iP32 = 0;
                int iP33 = 0;
                int iP34 = 0;
                int iP35 = 0;
                int iP36 = 0;
                int iP37 = 0;
                boolean zL5 = false;
                boolean zL6 = false;
                ArrayList arrayListG = null;
                int[] iArrC = null;
                String strF21 = null;
                IBinder iBinderO2 = null;
                while (parcel.dataPosition() < iT4) {
                    int i4 = parcel.readInt();
                    switch ((char) i4) {
                        case 2:
                            arrayListG = y56.g(i4, parcel);
                            break;
                        case 3:
                            iArrC = y56.c(i4, parcel);
                            break;
                        case 4:
                            jQ4 = y56.q(i4, parcel);
                            break;
                        case 5:
                            strF21 = y56.f(i4, parcel);
                            break;
                        case 6:
                            iP11 = y56.p(i4, parcel);
                            break;
                        case 7:
                            iP12 = y56.p(i4, parcel);
                            break;
                        case '\b':
                            iP13 = y56.p(i4, parcel);
                            break;
                        case '\t':
                            iP14 = y56.p(i4, parcel);
                            break;
                        case '\n':
                            iP15 = y56.p(i4, parcel);
                            break;
                        case 11:
                            iP16 = y56.p(i4, parcel);
                            break;
                        case '\f':
                            iP17 = y56.p(i4, parcel);
                            break;
                        case '\r':
                            iP18 = y56.p(i4, parcel);
                            break;
                        case 14:
                            iP19 = y56.p(i4, parcel);
                            break;
                        case 15:
                            iP20 = y56.p(i4, parcel);
                            break;
                        case 16:
                            iP21 = y56.p(i4, parcel);
                            break;
                        case 17:
                            iP22 = y56.p(i4, parcel);
                            break;
                        case 18:
                            iP23 = y56.p(i4, parcel);
                            break;
                        case Base64.Encoder.LINE_GROUPS /* 19 */:
                            iP24 = y56.p(i4, parcel);
                            break;
                        case 20:
                            iP25 = y56.p(i4, parcel);
                            break;
                        case 21:
                            iP26 = y56.p(i4, parcel);
                            break;
                        case 22:
                            iP27 = y56.p(i4, parcel);
                            break;
                        case 23:
                            iP28 = y56.p(i4, parcel);
                            break;
                        case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                            iP29 = y56.p(i4, parcel);
                            break;
                        case 25:
                            iP30 = y56.p(i4, parcel);
                            break;
                        case DefaultTimeBar.DEFAULT_TOUCH_TARGET_HEIGHT_DP /* 26 */:
                            iP31 = y56.p(i4, parcel);
                            break;
                        case 27:
                            iP32 = y56.p(i4, parcel);
                            break;
                        case 28:
                            iP33 = y56.p(i4, parcel);
                            break;
                        case 29:
                            iP34 = y56.p(i4, parcel);
                            break;
                        case 30:
                            iP35 = y56.p(i4, parcel);
                            break;
                        case 31:
                            iP36 = y56.p(i4, parcel);
                            break;
                        case ' ':
                            iP37 = y56.p(i4, parcel);
                            break;
                        case '!':
                            iBinderO2 = y56.o(i4, parcel);
                            break;
                        case '\"':
                            zL5 = y56.l(i4, parcel);
                            break;
                        case '#':
                            zL6 = y56.l(i4, parcel);
                            break;
                        default:
                            y56.s(i4, parcel);
                            break;
                    }
                }
                y56.k(iT4, parcel);
                return new ss2(arrayListG, iArrC, jQ4, strF21, iP11, iP12, iP13, iP14, iP15, iP16, iP17, iP18, iP19, iP20, iP21, iP22, iP23, iP24, iP25, iP26, iP27, iP28, iP29, iP30, iP31, iP32, iP33, iP34, iP35, iP36, iP37, iBinderO2, zL5, zL6);
            case 4:
                int iT5 = y56.t(parcel);
                boolean zL7 = false;
                boolean zL8 = false;
                while (parcel.dataPosition() < iT5) {
                    int i5 = parcel.readInt();
                    char c2 = (char) i5;
                    if (c2 == 2) {
                        iP10 = y56.p(i5, parcel);
                    } else if (c2 == 3) {
                        zL7 = y56.l(i5, parcel);
                    } else if (c2 != 4) {
                        y56.s(i5, parcel);
                    } else {
                        zL8 = y56.l(i5, parcel);
                    }
                }
                y56.k(iT5, parcel);
                return new ok6(iP10, zL7, zL8);
            case 5:
                int iT6 = y56.t(parcel);
                double dN2 = 0.0d;
                int iP38 = 0;
                int iP39 = 0;
                qf5 qf5Var = null;
                while (parcel.dataPosition() < iT6) {
                    int i6 = parcel.readInt();
                    switch ((char) i6) {
                        case 2:
                            dN = y56.n(i6, parcel);
                            break;
                        case 3:
                            zL2 = y56.l(i6, parcel);
                            break;
                        case 4:
                            iP38 = y56.p(i6, parcel);
                            break;
                        case 5:
                            bgVar = (bg) y56.e(parcel, i6, bg.CREATOR);
                            break;
                        case 6:
                            iP39 = y56.p(i6, parcel);
                            break;
                        case 7:
                            qf5Var = (qf5) y56.e(parcel, i6, qf5.CREATOR);
                            break;
                        case '\b':
                            dN2 = y56.n(i6, parcel);
                            break;
                        default:
                            y56.s(i6, parcel);
                            break;
                    }
                }
                y56.k(iT6, parcel);
                la5 la5Var = new la5();
                la5Var.R = dN;
                la5Var.S = zL2;
                la5Var.T = iP38;
                la5Var.U = bgVar;
                la5Var.V = iP39;
                la5Var.W = qf5Var;
                la5Var.X = dN2;
                return la5Var;
            case 6:
                int iT7 = y56.t(parcel);
                int iP40 = 0;
                int iP41 = 0;
                boolean zL9 = false;
                boolean zL10 = false;
                while (parcel.dataPosition() < iT7) {
                    int i7 = parcel.readInt();
                    char c3 = (char) i7;
                    if (c3 == 1) {
                        iP9 = y56.p(i7, parcel);
                    } else if (c3 == 2) {
                        zL9 = y56.l(i7, parcel);
                    } else if (c3 == 3) {
                        zL10 = y56.l(i7, parcel);
                    } else if (c3 == 4) {
                        iP40 = y56.p(i7, parcel);
                    } else if (c3 != 5) {
                        y56.s(i7, parcel);
                    } else {
                        iP41 = y56.p(i7, parcel);
                    }
                }
                y56.k(iT7, parcel);
                return new in3(iP9, iP40, iP41, zL9, zL10);
            case 7:
                int iT8 = y56.t(parcel);
                String strF22 = null;
                while (parcel.dataPosition() < iT8) {
                    int i8 = parcel.readInt();
                    char c4 = (char) i8;
                    if (c4 == 1) {
                        strF9 = y56.f(i8, parcel);
                    } else if (c4 != 2) {
                        y56.s(i8, parcel);
                    } else {
                        strF22 = y56.f(i8, parcel);
                    }
                }
                y56.k(iT8, parcel);
                return new cl0(strF9, strF22);
            case 8:
                int iT9 = y56.t(parcel);
                float f = 0.0f;
                float f2 = 0.0f;
                float f3 = 0.0f;
                while (parcel.dataPosition() < iT9) {
                    int i9 = parcel.readInt();
                    char c5 = (char) i9;
                    if (c5 == 2) {
                        y56.v(parcel, i9, 4);
                        f = parcel.readFloat();
                    } else if (c5 == 3) {
                        y56.v(parcel, i9, 4);
                        f2 = parcel.readFloat();
                    } else if (c5 != 4) {
                        y56.s(i9, parcel);
                    } else {
                        y56.v(parcel, i9, 4);
                        f3 = parcel.readFloat();
                    }
                }
                y56.k(iT9, parcel);
                return new hf5(f, f2, f3);
            case 9:
                int iT10 = y56.t(parcel);
                hf5 hf5Var2 = null;
                while (parcel.dataPosition() < iT10) {
                    int i10 = parcel.readInt();
                    char c6 = (char) i10;
                    if (c6 == 2) {
                        hf5Var = (hf5) y56.e(parcel, i10, hf5.CREATOR);
                    } else if (c6 != 3) {
                        y56.s(i10, parcel);
                    } else {
                        hf5Var2 = (hf5) y56.e(parcel, i10, hf5.CREATOR);
                    }
                }
                y56.k(iT10, parcel);
                return new qf5(hf5Var, hf5Var2);
            case 10:
                int iT11 = y56.t(parcel);
                while (parcel.dataPosition() < iT11) {
                    int i11 = parcel.readInt();
                    if (((char) i11) != 2) {
                        y56.s(i11, parcel);
                    } else {
                        strF8 = y56.f(i11, parcel);
                    }
                }
                y56.k(iT11, parcel);
                return new y95(strF8);
            case 11:
                int iT12 = y56.t(parcel);
                int iP42 = 0;
                String strF23 = null;
                while (parcel.dataPosition() < iT12) {
                    int i12 = parcel.readInt();
                    char c7 = (char) i12;
                    if (c7 == 1) {
                        iP8 = y56.p(i12, parcel);
                    } else if (c7 == 2) {
                        iP42 = y56.p(i12, parcel);
                    } else if (c7 == 3) {
                        pendingIntent = (PendingIntent) y56.e(parcel, i12, PendingIntent.CREATOR);
                    } else if (c7 != 4) {
                        y56.s(i12, parcel);
                    } else {
                        strF23 = y56.f(i12, parcel);
                    }
                }
                y56.k(iT12, parcel);
                return new yg0(iP8, iP42, pendingIntent, strF23);
            case 12:
                int iT13 = y56.t(parcel);
                PendingIntent pendingIntent2 = null;
                yg0 yg0Var = null;
                while (parcel.dataPosition() < iT13) {
                    int i13 = parcel.readInt();
                    char c8 = (char) i13;
                    if (c8 == 1) {
                        iP7 = y56.p(i13, parcel);
                    } else if (c8 == 2) {
                        strF7 = y56.f(i13, parcel);
                    } else if (c8 == 3) {
                        pendingIntent2 = (PendingIntent) y56.e(parcel, i13, PendingIntent.CREATOR);
                    } else if (c8 != 4) {
                        y56.s(i13, parcel);
                    } else {
                        yg0Var = (yg0) y56.e(parcel, i13, yg0.CREATOR);
                    }
                }
                y56.k(iT13, parcel);
                return new Status(iP7, strF7, pendingIntent2, yg0Var);
            case 13:
                int iT14 = y56.t(parcel);
                long jQ5 = 0;
                long jQ6 = 0;
                boolean zL11 = false;
                boolean zL12 = false;
                boolean zL13 = false;
                String strF24 = null;
                String[] strArr = null;
                while (parcel.dataPosition() < iT14) {
                    int i14 = parcel.readInt();
                    switch ((char) i14) {
                        case 2:
                            jQ5 = y56.q(i14, parcel);
                            break;
                        case 3:
                            strF24 = y56.f(i14, parcel);
                            break;
                        case 4:
                            jQ6 = y56.q(i14, parcel);
                            break;
                        case 5:
                            zL11 = y56.l(i14, parcel);
                            break;
                        case 6:
                            int iR = y56.r(i14, parcel);
                            int iDataPosition = parcel.dataPosition();
                            if (iR != 0) {
                                String[] strArrCreateStringArray = parcel.createStringArray();
                                parcel.setDataPosition(iDataPosition + iR);
                                strArr = strArrCreateStringArray;
                            } else {
                                strArr = null;
                            }
                            break;
                        case 7:
                            zL12 = y56.l(i14, parcel);
                            break;
                        case '\b':
                            zL13 = y56.l(i14, parcel);
                            break;
                        default:
                            y56.s(i14, parcel);
                            break;
                    }
                }
                y56.k(iT14, parcel);
                return new t6(jQ5, strF24, jQ6, zL11, strArr, zL12, zL13);
            case 14:
                int iT15 = y56.t(parcel);
                boolean zL14 = false;
                cl0 cl0Var = null;
                while (parcel.dataPosition() < iT15) {
                    int i15 = parcel.readInt();
                    char c9 = (char) i15;
                    if (c9 == 2) {
                        zL = y56.l(i15, parcel);
                    } else if (c9 == 3) {
                        strF6 = y56.f(i15, parcel);
                    } else if (c9 == 4) {
                        zL14 = y56.l(i15, parcel);
                    } else if (c9 != 5) {
                        y56.s(i15, parcel);
                    } else {
                        cl0Var = (cl0) y56.e(parcel, i15, cl0.CREATOR);
                    }
                }
                y56.k(iT15, parcel);
                return new u12(zL, strF6, zL14, cl0Var);
            case 15:
                int iT16 = y56.t(parcel);
                long jQ7 = 0;
                String strF25 = null;
                String strF26 = null;
                Integer numValueOf = null;
                String strF27 = null;
                while (parcel.dataPosition() < iT16) {
                    int i16 = parcel.readInt();
                    char c10 = (char) i16;
                    if (c10 == 2) {
                        strF26 = y56.f(i16, parcel);
                    } else if (c10 == 3) {
                        jQ7 = y56.q(i16, parcel);
                    } else if (c10 == 4) {
                        int iR2 = y56.r(i16, parcel);
                        if (iR2 == 0) {
                            numValueOf = null;
                        } else {
                            y56.u(parcel, iR2, 4);
                            numValueOf = Integer.valueOf(parcel.readInt());
                        }
                    } else if (c10 == 5) {
                        strF27 = y56.f(i16, parcel);
                    } else if (c10 != 6) {
                        y56.s(i16, parcel);
                    } else {
                        strF25 = y56.f(i16, parcel);
                    }
                }
                y56.k(iT16, parcel);
                Pattern pattern = z50.a;
                if (strF25 == null) {
                    tw1Var = null;
                } else {
                    try {
                        tw1Var = new tw1(strF25);
                    } catch (sw1 unused) {
                        tw1Var = null;
                    }
                }
                return new MediaError(strF26, jQ7, numValueOf, strF27, tw1Var);
            case 16:
                int iT17 = y56.t(parcel);
                long jQ8 = 0;
                long jQ9 = 0;
                int iP43 = 0;
                String strF28 = null;
                String strF29 = null;
                ad2 ad2Var = null;
                ArrayList arrayListI2 = null;
                ja4 ja4Var = null;
                String strF30 = null;
                ArrayList arrayListI3 = null;
                ArrayList arrayListI4 = null;
                String strF31 = null;
                vw4 vw4Var2 = null;
                String strF32 = null;
                String strF33 = null;
                String strF34 = null;
                String strF35 = null;
                while (parcel.dataPosition() < iT17) {
                    int i17 = parcel.readInt();
                    switch ((char) i17) {
                        case 2:
                            strF28 = y56.f(i17, parcel);
                            break;
                        case 3:
                            iP43 = y56.p(i17, parcel);
                            break;
                        case 4:
                            strF29 = y56.f(i17, parcel);
                            break;
                        case 5:
                            ad2Var = (ad2) y56.e(parcel, i17, ad2.CREATOR);
                            break;
                        case 6:
                            jQ8 = y56.q(i17, parcel);
                            break;
                        case 7:
                            arrayListI2 = y56.i(parcel, i17, MediaTrack.CREATOR);
                            break;
                        case '\b':
                            ja4Var = (ja4) y56.e(parcel, i17, ja4.CREATOR);
                            break;
                        case '\t':
                            strF30 = y56.f(i17, parcel);
                            break;
                        case '\n':
                            arrayListI3 = y56.i(parcel, i17, t6.CREATOR);
                            break;
                        case 11:
                            arrayListI4 = y56.i(parcel, i17, s6.CREATOR);
                            break;
                        case '\f':
                            strF31 = y56.f(i17, parcel);
                            break;
                        case '\r':
                            vw4Var2 = (vw4) y56.e(parcel, i17, vw4.CREATOR);
                            break;
                        case 14:
                            jQ9 = y56.q(i17, parcel);
                            break;
                        case 15:
                            strF32 = y56.f(i17, parcel);
                            break;
                        case 16:
                            strF33 = y56.f(i17, parcel);
                            break;
                        case 17:
                            strF34 = y56.f(i17, parcel);
                            break;
                        case 18:
                            strF35 = y56.f(i17, parcel);
                            break;
                        default:
                            y56.s(i17, parcel);
                            break;
                    }
                }
                y56.k(iT17, parcel);
                return new MediaInfo(strF28, iP43, strF29, ad2Var, jQ8, arrayListI2, ja4Var, strF30, arrayListI3, arrayListI4, strF31, vw4Var2, jQ9, strF32, strF33, strF34, strF35);
            case 17:
                int iT18 = y56.t(parcel);
                long jQ10 = 0;
                boolean zL15 = false;
                boolean zL16 = false;
                while (parcel.dataPosition() < iT18) {
                    int i18 = parcel.readInt();
                    char c11 = (char) i18;
                    if (c11 == 2) {
                        jQ = y56.q(i18, parcel);
                    } else if (c11 == 3) {
                        jQ10 = y56.q(i18, parcel);
                    } else if (c11 == 4) {
                        zL15 = y56.l(i18, parcel);
                    } else if (c11 != 5) {
                        y56.s(i18, parcel);
                    } else {
                        zL16 = y56.l(i18, parcel);
                    }
                }
                y56.k(iT18, parcel);
                return new wc2(jQ, jQ10, zL15, zL16);
            case 18:
                return new vk5(parcel.readInt(), parcel.readInt(), parcel.readInt() == 0 ? parcel.readString() : null, parcel.readInt() == 0 ? parcel.readString() : null, parcel.readInt() == 0 ? parcel.readString() : null);
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                int iT19 = y56.t(parcel);
                long jQ11 = 0;
                long jQ12 = 0;
                long jQ13 = 0;
                String strF36 = null;
                String strF37 = null;
                while (parcel.dataPosition() < iT19) {
                    int i19 = parcel.readInt();
                    char c12 = (char) i19;
                    if (c12 == 2) {
                        jQ11 = y56.q(i19, parcel);
                    } else if (c12 == 3) {
                        jQ12 = y56.q(i19, parcel);
                    } else if (c12 == 4) {
                        strF36 = y56.f(i19, parcel);
                    } else if (c12 == 5) {
                        strF37 = y56.f(i19, parcel);
                    } else if (c12 != 6) {
                        y56.s(i19, parcel);
                    } else {
                        jQ13 = y56.q(i19, parcel);
                    }
                }
                y56.k(iT19, parcel);
                return new u6(jQ11, jQ12, strF36, strF37, jQ13);
            case 20:
                int iT20 = y56.t(parcel);
                long jQ14 = -1;
                while (parcel.dataPosition() < iT20) {
                    int i20 = parcel.readInt();
                    char c13 = (char) i20;
                    if (c13 == 1) {
                        strF5 = y56.f(i20, parcel);
                    } else if (c13 == 2) {
                        iP6 = y56.p(i20, parcel);
                    } else if (c13 != 3) {
                        y56.s(i20, parcel);
                    } else {
                        jQ14 = y56.q(i20, parcel);
                    }
                }
                y56.k(iT20, parcel);
                return new g91(iP6, jQ14, strF5);
            case 21:
                int iT21 = y56.t(parcel);
                double dN3 = 0.0d;
                long jQ15 = 0;
                long jQ16 = 0;
                String strF38 = null;
                MediaInfo mediaInfo = null;
                od2 od2Var = null;
                Boolean boolM = null;
                long[] jArrD = null;
                String strF39 = null;
                String strF40 = null;
                String strF41 = null;
                String strF42 = null;
                while (parcel.dataPosition() < iT21) {
                    int i21 = parcel.readInt();
                    switch ((char) i21) {
                        case 2:
                            mediaInfo = (MediaInfo) y56.e(parcel, i21, MediaInfo.CREATOR);
                            break;
                        case 3:
                            od2Var = (od2) y56.e(parcel, i21, od2.CREATOR);
                            break;
                        case 4:
                            boolM = y56.m(i21, parcel);
                            break;
                        case 5:
                            jQ15 = y56.q(i21, parcel);
                            break;
                        case 6:
                            dN3 = y56.n(i21, parcel);
                            break;
                        case 7:
                            jArrD = y56.d(i21, parcel);
                            break;
                        case '\b':
                            strF38 = y56.f(i21, parcel);
                            break;
                        case '\t':
                            strF39 = y56.f(i21, parcel);
                            break;
                        case '\n':
                            strF40 = y56.f(i21, parcel);
                            break;
                        case 11:
                            strF41 = y56.f(i21, parcel);
                            break;
                        case '\f':
                            strF42 = y56.f(i21, parcel);
                            break;
                        case '\r':
                            jQ16 = y56.q(i21, parcel);
                            break;
                        default:
                            y56.s(i21, parcel);
                            break;
                    }
                }
                y56.k(iT21, parcel);
                Pattern pattern2 = z50.a;
                if (strF38 == null) {
                    tw1Var2 = null;
                } else {
                    try {
                        tw1Var2 = new tw1(strF38);
                    } catch (sw1 unused2) {
                        tw1Var2 = null;
                    }
                }
                return new yc2(mediaInfo, od2Var, boolM, jQ15, dN3, jArrD, tw1Var2, strF39, strF40, strF41, strF42, jQ16);
            case 22:
                int iT22 = y56.t(parcel);
                Bundle bundleA = null;
                while (parcel.dataPosition() < iT22) {
                    int i22 = parcel.readInt();
                    char c14 = (char) i22;
                    if (c14 == 2) {
                        arrayListI = y56.i(parcel, i22, k35.CREATOR);
                    } else if (c14 == 3) {
                        bundleA = y56.a(i22, parcel);
                    } else if (c14 != 4) {
                        y56.s(i22, parcel);
                    } else {
                        iP5 = y56.p(i22, parcel);
                    }
                }
                y56.k(iT22, parcel);
                return new ad2(arrayListI, bundleA, iP5);
            case 23:
                int iT23 = y56.t(parcel);
                ArrayList arrayListI5 = null;
                ArrayList arrayListI6 = null;
                while (parcel.dataPosition() < iT23) {
                    int i23 = parcel.readInt();
                    char c15 = (char) i23;
                    if (c15 == 2) {
                        iP4 = y56.p(i23, parcel);
                    } else if (c15 == 3) {
                        strF4 = y56.f(i23, parcel);
                    } else if (c15 == 4) {
                        arrayListI5 = y56.i(parcel, i23, ad2.CREATOR);
                    } else if (c15 == 5) {
                        arrayListI6 = y56.i(parcel, i23, k35.CREATOR);
                    } else if (c15 != 6) {
                        y56.s(i23, parcel);
                    } else {
                        dN = y56.n(i23, parcel);
                    }
                }
                y56.k(iT23, parcel);
                nd2 nd2Var = new nd2();
                nd2Var.R = iP4;
                nd2Var.S = strF4;
                nd2Var.T = arrayListI5;
                nd2Var.U = arrayListI6;
                nd2Var.V = dN;
                return nd2Var;
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                int iT24 = y56.t(parcel);
                int iP44 = 0;
                int iP45 = 0;
                boolean zL17 = false;
                String strF43 = null;
                String strF44 = null;
                nd2 nd2Var2 = null;
                ArrayList arrayListI7 = null;
                while (parcel.dataPosition() < iT24) {
                    int i24 = parcel.readInt();
                    switch ((char) i24) {
                        case 2:
                            strF3 = y56.f(i24, parcel);
                            break;
                        case 3:
                            strF43 = y56.f(i24, parcel);
                            break;
                        case 4:
                            iP3 = y56.p(i24, parcel);
                            break;
                        case 5:
                            strF44 = y56.f(i24, parcel);
                            break;
                        case 6:
                            nd2Var2 = (nd2) y56.e(parcel, i24, nd2.CREATOR);
                            break;
                        case 7:
                            iP44 = y56.p(i24, parcel);
                            break;
                        case '\b':
                            arrayListI7 = y56.i(parcel, i24, pd2.CREATOR);
                            break;
                        case '\t':
                            iP45 = y56.p(i24, parcel);
                            break;
                        case '\n':
                            jQ = y56.q(i24, parcel);
                            break;
                        case 11:
                            zL17 = y56.l(i24, parcel);
                            break;
                        default:
                            y56.s(i24, parcel);
                            break;
                    }
                }
                y56.k(iT24, parcel);
                od2 od2Var2 = new od2();
                od2Var2.R = strF3;
                od2Var2.S = strF43;
                od2Var2.T = iP3;
                od2Var2.U = strF44;
                od2Var2.V = nd2Var2;
                od2Var2.W = iP44;
                od2Var2.X = arrayListI7;
                od2Var2.Y = iP45;
                od2Var2.Z = jQ;
                od2Var2.a0 = zL17;
                return od2Var2;
            case 25:
                int iT25 = y56.t(parcel);
                double dN4 = 0.0d;
                double dN5 = 0.0d;
                double dN6 = 0.0d;
                int iP46 = 0;
                boolean zL18 = false;
                MediaInfo mediaInfo2 = null;
                long[] jArrD2 = null;
                String strF45 = null;
                while (parcel.dataPosition() < iT25) {
                    int i25 = parcel.readInt();
                    switch ((char) i25) {
                        case 2:
                            mediaInfo2 = (MediaInfo) y56.e(parcel, i25, MediaInfo.CREATOR);
                            break;
                        case 3:
                            iP46 = y56.p(i25, parcel);
                            break;
                        case 4:
                            zL18 = y56.l(i25, parcel);
                            break;
                        case 5:
                            dN4 = y56.n(i25, parcel);
                            break;
                        case 6:
                            dN5 = y56.n(i25, parcel);
                            break;
                        case 7:
                            dN6 = y56.n(i25, parcel);
                            break;
                        case '\b':
                            jArrD2 = y56.d(i25, parcel);
                            break;
                        case '\t':
                            strF45 = y56.f(i25, parcel);
                            break;
                        default:
                            y56.s(i25, parcel);
                            break;
                    }
                }
                y56.k(iT25, parcel);
                return new pd2(mediaInfo2, iP46, zL18, dN4, dN5, dN6, jArrD2, strF45);
            case DefaultTimeBar.DEFAULT_TOUCH_TARGET_HEIGHT_DP /* 26 */:
                int iT26 = y56.t(parcel);
                double dN7 = 0.0d;
                double dN8 = 0.0d;
                long jQ17 = 0;
                long jQ18 = 0;
                long jQ19 = 0;
                int iP47 = 0;
                int iP48 = 0;
                int iP49 = 0;
                boolean zL19 = false;
                int iP50 = 0;
                int iP51 = 0;
                int iP52 = 0;
                boolean zL20 = false;
                MediaInfo mediaInfo3 = null;
                long[] jArrD3 = null;
                String strF46 = null;
                ArrayList arrayListI8 = null;
                u6 u6Var = null;
                vy4 vy4Var = null;
                wc2 wc2Var = null;
                od2 od2Var3 = null;
                while (parcel.dataPosition() < iT26) {
                    int i26 = parcel.readInt();
                    switch ((char) i26) {
                        case 2:
                            mediaInfo3 = (MediaInfo) y56.e(parcel, i26, MediaInfo.CREATOR);
                            break;
                        case 3:
                            jQ17 = y56.q(i26, parcel);
                            break;
                        case 4:
                            iP47 = y56.p(i26, parcel);
                            break;
                        case 5:
                            dN7 = y56.n(i26, parcel);
                            break;
                        case 6:
                            iP48 = y56.p(i26, parcel);
                            break;
                        case 7:
                            iP49 = y56.p(i26, parcel);
                            break;
                        case '\b':
                            jQ18 = y56.q(i26, parcel);
                            break;
                        case '\t':
                            jQ19 = y56.q(i26, parcel);
                            break;
                        case '\n':
                            dN8 = y56.n(i26, parcel);
                            break;
                        case 11:
                            zL19 = y56.l(i26, parcel);
                            break;
                        case '\f':
                            jArrD3 = y56.d(i26, parcel);
                            break;
                        case '\r':
                            iP50 = y56.p(i26, parcel);
                            break;
                        case 14:
                            iP51 = y56.p(i26, parcel);
                            break;
                        case 15:
                            strF46 = y56.f(i26, parcel);
                            break;
                        case 16:
                            iP52 = y56.p(i26, parcel);
                            break;
                        case 17:
                            arrayListI8 = y56.i(parcel, i26, pd2.CREATOR);
                            break;
                        case 18:
                            zL20 = y56.l(i26, parcel);
                            break;
                        case Base64.Encoder.LINE_GROUPS /* 19 */:
                            u6Var = (u6) y56.e(parcel, i26, u6.CREATOR);
                            break;
                        case 20:
                            vy4Var = (vy4) y56.e(parcel, i26, vy4.CREATOR);
                            break;
                        case 21:
                            wc2Var = (wc2) y56.e(parcel, i26, wc2.CREATOR);
                            break;
                        case 22:
                            od2Var3 = (od2) y56.e(parcel, i26, od2.CREATOR);
                            break;
                        default:
                            y56.s(i26, parcel);
                            break;
                    }
                }
                y56.k(iT26, parcel);
                return new pj2(mediaInfo3, jQ17, iP47, dN7, iP48, iP49, jQ18, jQ19, dN8, zL19, jArrD3, iP50, iP51, strF46, iP52, arrayListI8, zL20, u6Var, vy4Var, wc2Var, od2Var3);
            case 27:
                int iT27 = y56.t(parcel);
                long jQ20 = 0;
                int iP53 = 0;
                int iP54 = 0;
                String strF47 = null;
                String strF48 = null;
                String strF49 = null;
                String strF50 = null;
                String strF51 = null;
                ArrayList arrayListG2 = null;
                while (parcel.dataPosition() < iT27) {
                    int i27 = parcel.readInt();
                    switch ((char) i27) {
                        case 2:
                            jQ20 = y56.q(i27, parcel);
                            break;
                        case 3:
                            iP53 = y56.p(i27, parcel);
                            break;
                        case 4:
                            strF48 = y56.f(i27, parcel);
                            break;
                        case 5:
                            strF49 = y56.f(i27, parcel);
                            break;
                        case 6:
                            strF50 = y56.f(i27, parcel);
                            break;
                        case 7:
                            strF51 = y56.f(i27, parcel);
                            break;
                        case '\b':
                            iP54 = y56.p(i27, parcel);
                            break;
                        case '\t':
                            arrayListG2 = y56.g(i27, parcel);
                            break;
                        case '\n':
                            strF47 = y56.f(i27, parcel);
                            break;
                        default:
                            y56.s(i27, parcel);
                            break;
                    }
                }
                y56.k(iT27, parcel);
                Pattern pattern3 = z50.a;
                if (strF47 == null) {
                    tw1Var3 = null;
                } else {
                    try {
                        tw1Var3 = new tw1(strF47);
                    } catch (sw1 unused3) {
                        tw1Var3 = null;
                    }
                }
                return new MediaTrack(jQ20, iP53, strF48, strF49, strF50, strF51, iP54, arrayListG2, tw1Var3);
            case 28:
                int iT28 = y56.t(parcel);
                String strF52 = null;
                String strF53 = null;
                ArrayList arrayListG3 = null;
                String strF54 = null;
                Uri uri = null;
                String strF55 = null;
                String strF56 = null;
                Boolean boolM2 = null;
                Boolean boolM3 = null;
                while (parcel.dataPosition() < iT28) {
                    int i28 = parcel.readInt();
                    switch ((char) i28) {
                        case 2:
                            strF52 = y56.f(i28, parcel);
                            break;
                        case 3:
                            strF53 = y56.f(i28, parcel);
                            break;
                        case 4:
                            y56.i(parcel, i28, k35.CREATOR);
                            break;
                        case 5:
                            arrayListG3 = y56.g(i28, parcel);
                            break;
                        case 6:
                            strF54 = y56.f(i28, parcel);
                            break;
                        case 7:
                            uri = (Uri) y56.e(parcel, i28, Uri.CREATOR);
                            break;
                        case '\b':
                            strF55 = y56.f(i28, parcel);
                            break;
                        case '\t':
                            strF56 = y56.f(i28, parcel);
                            break;
                        case '\n':
                            boolM2 = y56.m(i28, parcel);
                            break;
                        case 11:
                            boolM3 = y56.m(i28, parcel);
                            break;
                        default:
                            y56.s(i28, parcel);
                            break;
                    }
                }
                y56.k(iT28, parcel);
                return new bg(strF52, strF53, arrayListG3, strF54, uri, strF55, strF56, boolM2, boolM3);
            default:
                int iT29 = y56.t(parcel);
                while (parcel.dataPosition() < iT29) {
                    int i29 = parcel.readInt();
                    char c16 = (char) i29;
                    if (c16 == 1) {
                        strF2 = y56.f(i29, parcel);
                    } else if (c16 != 2) {
                        y56.s(i29, parcel);
                    } else {
                        iP2 = y56.p(i29, parcel);
                    }
                }
                y56.k(iT29, parcel);
                return new dj5(strF2, iP2);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new v50[i];
            case 1:
                return new Scope[i];
            case 2:
                return new s6[i];
            case 3:
                return new ss2[i];
            case 4:
                return new ok6[i];
            case 5:
                return new la5[i];
            case 6:
                return new in3[i];
            case 7:
                return new cl0[i];
            case 8:
                return new hf5[i];
            case 9:
                return new qf5[i];
            case 10:
                return new y95[i];
            case 11:
                return new yg0[i];
            case 12:
                return new Status[i];
            case 13:
                return new t6[i];
            case 14:
                return new u12[i];
            case 15:
                return new MediaError[i];
            case 16:
                return new MediaInfo[i];
            case 17:
                return new wc2[i];
            case 18:
                return new vk5[i];
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                return new u6[i];
            case 20:
                return new g91[i];
            case 21:
                return new yc2[i];
            case 22:
                return new ad2[i];
            case 23:
                return new nd2[i];
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                return new od2[i];
            case 25:
                return new pd2[i];
            case DefaultTimeBar.DEFAULT_TOUCH_TARGET_HEIGHT_DP /* 26 */:
                return new pj2[i];
            case 27:
                return new MediaTrack[i];
            case 28:
                return new bg[i];
            default:
                return new dj5[i];
        }
    }
}
