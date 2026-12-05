package defpackage;

import android.content.Intent;
import android.content.IntentSender;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.leanback.widget.GridLayoutManager;
import androidx.media3.ui.DefaultTimeBar;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.util.ArrayList;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class i4 implements Parcelable.Creator {
    public final /* synthetic */ int a;

    public /* synthetic */ i4(int i) {
        this.a = i;
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.a) {
            case 0:
                j4 j4Var = new j4();
                j4Var.R = parcel.readInt();
                return j4Var;
            case 1:
                xv1.f(parcel, "parcel");
                return new h5(parcel.readInt() == 0 ? null : (Intent) Intent.CREATOR.createFromParcel(parcel), parcel.readInt());
            case 2:
                return new tc(parcel);
            case 3:
                ve veVar = new ve(parcel);
                veVar.R = parcel.readByte() != 0;
                return veVar;
            case 4:
                String string = parcel.readString();
                string.getClass();
                return new sf(parcel.readInt(), string);
            case 5:
                return new mn(parcel);
            case 6:
                return new nn(parcel);
            case 7:
                fr frVar = new fr();
                frVar.Z = 255;
                frVar.b0 = -2;
                frVar.c0 = -2;
                frVar.d0 = -2;
                frVar.k0 = Boolean.TRUE;
                frVar.R = parcel.readInt();
                frVar.S = (Integer) parcel.readSerializable();
                frVar.T = (Integer) parcel.readSerializable();
                frVar.U = (Integer) parcel.readSerializable();
                frVar.V = (Integer) parcel.readSerializable();
                frVar.W = (Integer) parcel.readSerializable();
                frVar.X = (Integer) parcel.readSerializable();
                frVar.Y = (Integer) parcel.readSerializable();
                frVar.Z = parcel.readInt();
                frVar.a0 = parcel.readString();
                frVar.b0 = parcel.readInt();
                frVar.c0 = parcel.readInt();
                frVar.d0 = parcel.readInt();
                frVar.f0 = parcel.readString();
                frVar.g0 = parcel.readString();
                frVar.h0 = parcel.readInt();
                frVar.j0 = (Integer) parcel.readSerializable();
                frVar.l0 = (Integer) parcel.readSerializable();
                frVar.m0 = (Integer) parcel.readSerializable();
                frVar.n0 = (Integer) parcel.readSerializable();
                frVar.o0 = (Integer) parcel.readSerializable();
                frVar.p0 = (Integer) parcel.readSerializable();
                frVar.q0 = (Integer) parcel.readSerializable();
                frVar.t0 = (Integer) parcel.readSerializable();
                frVar.r0 = (Integer) parcel.readSerializable();
                frVar.s0 = (Integer) parcel.readSerializable();
                frVar.k0 = (Boolean) parcel.readSerializable();
                frVar.e0 = (Locale) parcel.readSerializable();
                frVar.u0 = (Boolean) parcel.readSerializable();
                return frVar;
            case 8:
                rs rsVar = new rs(parcel);
                rsVar.R = parcel.readFloat();
                rsVar.S = parcel.readFloat();
                ArrayList arrayList = new ArrayList();
                rsVar.T = arrayList;
                parcel.readList(arrayList, Float.class.getClassLoader());
                rsVar.U = parcel.readFloat();
                rsVar.V = parcel.createBooleanArray()[0];
                return rsVar;
            case 9:
                return new wt(parcel);
            case 10:
                return new kz((om2) parcel.readParcelable(om2.class.getClassLoader()), (om2) parcel.readParcelable(om2.class.getClassLoader()), (nn0) parcel.readParcelable(nn0.class.getClassLoader()), (om2) parcel.readParcelable(om2.class.getClassLoader()), parcel.readInt());
            case 11:
                return new f80(parcel);
            case 12:
                return new g80(parcel);
            case 13:
                return new rd0(parcel);
            case 14:
                return new nn0(parcel.readLong());
            case 15:
                return new ly0(parcel);
            case 16:
                return new ky0(parcel);
            case 17:
                return new n51(parcel);
            case 18:
                rd1 rd1Var = new rd1();
                rd1Var.R = parcel.readString();
                rd1Var.S = parcel.readInt();
                return rd1Var;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                wd1 wd1Var = new wd1();
                wd1Var.V = null;
                wd1Var.W = new ArrayList();
                wd1Var.X = new ArrayList();
                wd1Var.R = parcel.createStringArrayList();
                wd1Var.S = parcel.createStringArrayList();
                wd1Var.T = (mn[]) parcel.createTypedArray(mn.CREATOR);
                wd1Var.U = parcel.readInt();
                wd1Var.V = parcel.readString();
                wd1Var.W = parcel.createStringArrayList();
                wd1Var.X = parcel.createTypedArrayList(nn.CREATOR);
                wd1Var.Y = parcel.createTypedArrayList(rd1.CREATOR);
                return wd1Var;
            case 20:
                return new be1(parcel);
            case 21:
                return new bh1(parcel);
            case 22:
                xi1 xi1Var = new xi1();
                xi1Var.S = Bundle.EMPTY;
                xi1Var.R = parcel.readInt();
                xi1Var.S = parcel.readBundle(GridLayoutManager.class.getClassLoader());
                return xi1Var;
            case 23:
                return new cn1(parcel);
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                return new bn1(parcel);
            case 25:
                return new jr1(parcel);
            case DefaultTimeBar.DEFAULT_TOUCH_TARGET_HEIGHT_DP /* 26 */:
                return new kr1(parcel);
            case 27:
                xv1.f(parcel, "inParcel");
                Parcelable parcelable = parcel.readParcelable(IntentSender.class.getClassLoader());
                xv1.c(parcelable);
                return new ov1((IntentSender) parcelable, (Intent) parcel.readParcelable(Intent.class.getClassLoader()), parcel.readInt(), parcel.readInt());
            case 28:
                return new tv1(parcel);
            default:
                n32 n32Var = new n32();
                n32Var.R = parcel.readInt();
                n32Var.S = parcel.readInt();
                n32Var.T = parcel.readInt() == 1;
                return n32Var;
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new j4[i];
            case 1:
                return new h5[i];
            case 2:
                return new tc[i];
            case 3:
                return new ve[i];
            case 4:
                return new sf[i];
            case 5:
                return new mn[i];
            case 6:
                return new nn[i];
            case 7:
                return new fr[i];
            case 8:
                return new rs[i];
            case 9:
                return new wt[i];
            case 10:
                return new kz[i];
            case 11:
                return new f80[i];
            case 12:
                return new g80[i];
            case 13:
                return new rd0[i];
            case 14:
                return new nn0[i];
            case 15:
                return new ly0[i];
            case 16:
                return new ky0[i];
            case 17:
                return new n51[i];
            case 18:
                return new rd1[i];
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                return new wd1[i];
            case 20:
                return new be1[i];
            case 21:
                return new bh1[i];
            case 22:
                return new xi1[i];
            case 23:
                return new cn1[i];
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                return new bn1[i];
            case 25:
                return new jr1[i];
            case DefaultTimeBar.DEFAULT_TOUCH_TARGET_HEIGHT_DP /* 26 */:
                return new kr1[i];
            case 27:
                return new ov1[i];
            case 28:
                return new tv1[i];
            default:
                return new n32[i];
        }
    }
}
