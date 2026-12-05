package defpackage;

import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import java.io.UnsupportedEncodingException;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class ax5 extends h85 implements ca5 {
    public final int f;

    public ax5(byte[] bArr) {
        super("com.google.android.gms.common.internal.ICertData", 2);
        if (bArr.length != 25) {
            throw new IllegalArgumentException();
        }
        this.f = Arrays.hashCode(bArr);
    }

    public static byte[] B0(String str) {
        try {
            return str.getBytes("ISO-8859-1");
        } catch (UnsupportedEncodingException e) {
            throw new AssertionError(e);
        }
    }

    @Override // defpackage.h85
    public final boolean A0(int i, Parcel parcel, Parcel parcel2) {
        if (i == 1) {
            ft2 ft2Var = new ft2(C0());
            parcel2.writeNoException();
            cj5.c(parcel2, ft2Var);
            return true;
        }
        if (i != 2) {
            return false;
        }
        parcel2.writeNoException();
        parcel2.writeInt(this.f);
        return true;
    }

    public abstract byte[] C0();

    public final boolean equals(Object obj) {
        if (obj != null && (obj instanceof ca5)) {
            try {
                ca5 ca5Var = (ca5) obj;
                if (((ax5) ca5Var).f == this.f) {
                    return Arrays.equals(C0(), (byte[]) ft2.C0(new ft2(((ax5) ca5Var).C0())));
                }
            } catch (RemoteException e) {
                Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e);
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f;
    }
}
