package defpackage;

import android.content.Context;
import android.util.Log;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public class z62 implements m56, m01 {
    public static final Object S = new Object();
    public static volatile z62 T;
    public final int R;

    public /* synthetic */ z62(int i, boolean z) {
        this.R = i;
    }

    public static z62 d() {
        z62 z62Var;
        synchronized (S) {
            try {
                if (T == null) {
                    T = new z62(3, false);
                }
                z62Var = T;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z62Var;
    }

    public static String e(String str) {
        int length = str.length();
        StringBuilder sb = new StringBuilder(23);
        sb.append("WM-");
        if (length >= 20) {
            sb.append(str.substring(0, 20));
        } else {
            sb.append(str);
        }
        return sb.toString();
    }

    public void a(String str, String str2) {
        if (this.R <= 6) {
            Log.e(str, str2);
        }
    }

    public void b(String str, String str2, Throwable th) {
        if (this.R <= 6) {
            Log.e(str, str2, th);
        }
    }

    @Override // defpackage.m56
    public byte[] c(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4) throws InvalidAlgorithmParameterException {
        int length = bArr.length;
        if (length == this.R) {
            return new y26(bArr, false).a(bArr2, bArr3);
        }
        throw new InvalidAlgorithmParameterException(cd2.l(length, "Unexpected key length: "));
    }

    @Override // defpackage.m01
    public int g(Context context, String str, boolean z) {
        return 0;
    }

    @Override // defpackage.m01
    public int i(Context context, String str) {
        return this.R;
    }

    @Override // defpackage.m56
    public int zza() {
        return this.R;
    }

    @Override // defpackage.m56
    public byte[] zzb() throws GeneralSecurityException {
        int i = this.R;
        if (i == 16) {
            return q66.i;
        }
        if (i == 32) {
            return q66.j;
        }
        throw new GeneralSecurityException("Could not determine HPKE AEAD ID");
    }

    public z62(int i) throws InvalidAlgorithmParameterException {
        if (i != 16 && i != 32) {
            throw new InvalidAlgorithmParameterException(cd2.l(i, "Unsupported key length: "));
        }
        this.R = i;
    }
}
