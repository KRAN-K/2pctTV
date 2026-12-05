package defpackage;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.os.Looper;
import android.os.Parcel;
import android.view.View;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import com.google.crypto.tink.subtle.Base64;
import com.google.mlkit.nl.translate.TranslateLanguage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class ar5 extends h85 implements er5 {
    @Override // defpackage.h85
    public final boolean A0(int i, Parcel parcel, Parcel parcel2) {
        int i2 = 0;
        switch (i) {
            case 1:
                parcel2.writeNoException();
                parcel2.writeString(TranslateLanguage.MALAY);
                return true;
            case 2:
                String string = parcel.readString();
                String string2 = parcel.readString();
                nq5.a(parcel);
                i65 i65Var = ((rq5) this).h;
                i65Var.a = string;
                i65Var.b = string2;
                parcel2.writeNoException();
                return true;
            case 3:
                zq1 zq1VarB0 = ft2.B0(parcel.readStrongBinder());
                nq5.a(parcel);
                Uri uri = (Uri) ft2.C0(zq1VarB0);
                i65 i65Var2 = ((rq5) this).h;
                i65Var2.getClass();
                uri.getClass();
                try {
                    if (uri.getHost().equals((String) i65Var2.a) && uri.getPath().equals((String) i65Var2.b)) {
                        i2 = 1;
                    }
                } catch (NullPointerException unused) {
                }
                parcel2.writeNoException();
                parcel2.writeInt(i2);
                return true;
            case 4:
                zq1 zq1VarB1 = ft2.B0(parcel.readStrongBinder());
                nq5.a(parcel);
                Uri uri2 = (Uri) ft2.C0(zq1VarB1);
                i65 i65Var3 = ((rq5) this).h;
                i65Var3.getClass();
                uri2.getClass();
                try {
                    String host = uri2.getHost();
                    for (String str : (String[]) i65Var3.c) {
                        if (host.endsWith(str)) {
                            i2 = 1;
                            parcel2.writeNoException();
                            parcel2.writeInt(i2);
                            return true;
                        }
                    }
                } catch (NullPointerException unused2) {
                }
                parcel2.writeNoException();
                parcel2.writeInt(i2);
                return true;
            case 5:
                String string3 = parcel.readString();
                nq5.a(parcel);
                i65 i65Var4 = ((rq5) this).h;
                i65Var4.getClass();
                i65Var4.c = string3.split(",");
                parcel2.writeNoException();
                return true;
            case 6:
                zq1 zq1VarB2 = ft2.B0(parcel.readStrongBinder());
                zq1 zq1VarB3 = ft2.B0(parcel.readStrongBinder());
                nq5.a(parcel);
                ft2 ft2VarB0 = ((rq5) this).B0(zq1VarB2, zq1VarB3, true);
                parcel2.writeNoException();
                nq5.b(parcel2, ft2VarB0);
                return true;
            case 7:
                zq1 zq1VarB4 = ft2.B0(parcel.readStrongBinder());
                nq5.a(parcel);
                String strZzg = ((rq5) this).zzg(zq1VarB4, null);
                parcel2.writeNoException();
                parcel2.writeString(strZzg);
                return true;
            case 8:
                zq1 zq1VarB5 = ft2.B0(parcel.readStrongBinder());
                String string4 = parcel.readString();
                nq5.a(parcel);
                String strZze = ((rq5) this).zze(zq1VarB5, string4);
                parcel2.writeNoException();
                parcel2.writeString(strZze);
                return true;
            case 9:
                zq1 zq1VarB6 = ft2.B0(parcel.readStrongBinder());
                nq5.a(parcel);
                ((rq5) this).zzl(zq1VarB6);
                parcel2.writeNoException();
                return true;
            case 10:
                zq1 zq1VarB7 = ft2.B0(parcel.readStrongBinder());
                zq1 zq1VarB8 = ft2.B0(parcel.readStrongBinder());
                nq5.a(parcel);
                ft2 ft2VarB1 = ((rq5) this).B0(zq1VarB7, zq1VarB8, false);
                parcel2.writeNoException();
                nq5.b(parcel2, ft2VarB1);
                return true;
            case 11:
                String string5 = parcel.readString();
                int i3 = nq5.a;
                boolean z = parcel.readInt() != 0;
                nq5.a(parcel);
                rq5 rq5Var = (rq5) this;
                dk5 dk5Var = rq5Var.g;
                if (dk5Var != null) {
                    dk5Var.C = new AdvertisingIdClient.Info(string5, z);
                    rq5Var.i = true;
                    i2 = 1;
                }
                parcel2.writeNoException();
                parcel2.writeInt(i2);
                return true;
            case 12:
                zq1 zq1VarB9 = ft2.B0(parcel.readStrongBinder());
                byte[] bArrCreateByteArray = parcel.createByteArray();
                nq5.a(parcel);
                String strZzg2 = ((rq5) this).zzg(zq1VarB9, bArrCreateByteArray);
                parcel2.writeNoException();
                parcel2.writeString(strZzg2);
                return true;
            case 13:
                zq1 zq1VarB10 = ft2.B0(parcel.readStrongBinder());
                nq5.a(parcel);
                hk5 hk5Var = ((rq5) this).f;
                Context context = (Context) ft2.C0(zq1VarB10);
                hk5Var.getClass();
                char[] cArr = ym5.a;
                if (Looper.myLooper() == Looper.getMainLooper()) {
                    throw new IllegalStateException("The caller must not be called from the UI thread.");
                }
                String strF = hk5Var.f(context, null, 1, null, null, null);
                parcel2.writeNoException();
                parcel2.writeString(strF);
                return true;
            case 14:
                zq1 zq1VarB11 = ft2.B0(parcel.readStrongBinder());
                zq1 zq1VarB12 = ft2.B0(parcel.readStrongBinder());
                zq1 zq1VarB13 = ft2.B0(parcel.readStrongBinder());
                nq5.a(parcel);
                String strZzk = ((rq5) this).zzk(zq1VarB11, zq1VarB12, zq1VarB13);
                parcel2.writeNoException();
                parcel2.writeString(strZzk);
                return true;
            case 15:
                zq1 zq1VarB14 = ft2.B0(parcel.readStrongBinder());
                nq5.a(parcel);
                hk5 hk5Var2 = ((rq5) this).f;
                View view = (View) ft2.C0(zq1VarB14);
                hk5Var2.getClass();
                if (((Boolean) pr5.d.c.a(at5.j)).booleanValue()) {
                    if (hk5Var2.u == null) {
                        sm5 sm5Var = gk5.w;
                        hk5Var2.u = new nn5(sm5Var.a, sm5Var.q);
                    }
                    hk5Var2.u.a(view);
                }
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
                nq5.a(parcel);
                String strF2 = ((rq5) this).f.f((Context) ft2.C0(zq1VarB15), (String) ft2.C0(zq1VarB16), 3, (View) ft2.C0(zq1VarB17), (Activity) ft2.C0(zq1VarB18), null);
                parcel2.writeNoException();
                parcel2.writeString(strF2);
                return true;
            case 18:
                parcel2.writeNoException();
                int i4 = nq5.a;
                parcel2.writeInt(1);
                return true;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                parcel2.writeNoException();
                int i5 = nq5.a;
                parcel2.writeInt(1);
                return true;
            case 20:
                int i6 = ((rq5) this).f != null ? 1 : -1;
                parcel2.writeNoException();
                parcel2.writeInt(i6);
                return true;
        }
    }
}
