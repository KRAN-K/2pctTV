package defpackage;

import android.os.Parcel;
import androidx.media3.exoplayer.ima.ImaAdsLoader;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicLong;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class j45 implements x24, lj3, tc6 {
    public final /* synthetic */ int R;
    public Object S;
    public final Object T;
    public Object U;

    public /* synthetic */ j45(ConcurrentMap concurrentMap, n06 n06Var, xb6 xb6Var, Class cls) {
        this.R = 3;
        this.S = concurrentMap;
        this.T = n06Var;
        this.U = xb6Var;
    }

    @Override // defpackage.tc6
    public byte[] a(int i, byte[] bArr) throws GeneralSecurityException {
        byte[] bArrE;
        if (i > 16) {
            throw new InvalidAlgorithmParameterException("outputLength too large, max is 16 bytes");
        }
        if (!zj5.c(1)) {
            throw new GeneralSecurityException("Can not use AES-CMAC in FIPS-mode.");
        }
        Cipher cipher = (Cipher) zj6.e.a("AES/ECB/NoPadding");
        cipher.init(1, (SecretKeySpec) this.S);
        int length = bArr.length;
        int iMax = Math.max(1, (int) Math.ceil(((double) length) / 16.0d));
        if (iMax * 16 == length) {
            bArrE = s06.f(bArr, (iMax - 1) * 16, (byte[]) this.T, 0, 16);
        } else {
            byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, (iMax - 1) * 16, length);
            int length2 = bArrCopyOfRange.length;
            if (length2 >= 16) {
                throw new IllegalArgumentException("x must be smaller than a block.");
            }
            byte[] bArrCopyOf = Arrays.copyOf(bArrCopyOfRange, 16);
            bArrCopyOf[length2] = -128;
            bArrE = s06.e(bArrCopyOf, (byte[]) this.U);
        }
        byte[] bArrDoFinal = new byte[16];
        for (int i2 = 0; i2 < iMax - 1; i2++) {
            bArrDoFinal = cipher.doFinal(s06.f(bArrDoFinal, 0, bArr, i2 * 16, 16));
        }
        return Arrays.copyOf(cipher.doFinal(s06.e(bArrE, bArrDoFinal)), i);
    }

    @Override // defpackage.lj3
    public void accept(Object obj, Object obj2) {
        mi5 mi5Var = (mi5) this.S;
        String str = (String) this.T;
        u12 u12Var = (u12) this.U;
        i94 i94Var = (i94) obj2;
        mi5Var.d();
        md5 md5Var = (md5) ((nj6) obj).getService();
        Parcel parcelA0 = md5Var.A0();
        parcelA0.writeString(str);
        bj5.c(parcelA0, u12Var);
        md5Var.D0(13, parcelA0);
        synchronized (mi5Var.h) {
            try {
                if (mi5Var.e != null) {
                    mi5Var.f(2477);
                }
                mi5Var.e = i94Var;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void b(Object obj, String str) {
        z75 z75Var = new z75();
        ((z75) this.U).T = z75Var;
        this.U = z75Var;
        z75Var.S = obj;
        z75Var.R = str;
    }

    @Override // defpackage.x24
    public int j(long j) {
        long[] jArr = (long[]) this.U;
        int iB = lw4.b(jArr, j, false);
        if (iB < jArr.length) {
            return iB;
        }
        return -1;
    }

    @Override // defpackage.x24
    public long m(int i) {
        long[] jArr = (long[]) this.U;
        r26.c(i >= 0);
        r26.c(i < jArr.length);
        return jArr[i];
    }

    @Override // defpackage.x24
    public List q(long j) {
        List list = (List) this.S;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            long[] jArr = (long[]) this.T;
            int i2 = i * 2;
            if (jArr[i2] <= j && j < jArr[i2 + 1]) {
                b45 b45Var = (b45) list.get(i);
                fl0 fl0Var = b45Var.a;
                if (fl0Var.e == -3.4028235E38f) {
                    arrayList2.add(b45Var);
                } else {
                    arrayList.add(fl0Var);
                }
            }
        }
        Collections.sort(arrayList2, new ts(17));
        for (int i3 = 0; i3 < arrayList2.size(); i3++) {
            el0 el0VarA = ((b45) arrayList2.get(i3)).a.a();
            el0VarA.e = (-1) - i3;
            el0VarA.f = 1;
            arrayList.add(el0VarA.a());
        }
        return arrayList;
    }

    public String toString() {
        switch (this.R) {
            case 4:
                StringBuilder sb = new StringBuilder(32);
                sb.append((String) this.S);
                sb.append('{');
                z75 z75Var = (z75) ((z75) this.T).T;
                String str = "";
                while (z75Var != null) {
                    Object obj = z75Var.S;
                    sb.append(str);
                    String str2 = (String) z75Var.R;
                    if (str2 != null) {
                        sb.append(str2);
                        sb.append('=');
                    }
                    if (obj == null || !obj.getClass().isArray()) {
                        sb.append(obj);
                    } else {
                        String strDeepToString = Arrays.deepToString(new Object[]{obj});
                        sb.append((CharSequence) strDeepToString, 1, strDeepToString.length() - 1);
                    }
                    z75Var = (z75) z75Var.T;
                    str = ", ";
                }
                sb.append('}');
                return sb.toString();
            default:
                return super.toString();
        }
    }

    @Override // defpackage.x24
    public int u() {
        return ((long[]) this.U).length;
    }

    public /* synthetic */ j45(mi5 mi5Var, String str, u12 u12Var) {
        this.R = 1;
        this.S = mi5Var;
        this.T = str;
        this.U = u12Var;
    }

    public j45(sj3 sj3Var) {
        this.R = 2;
        this.U = sj3Var;
        this.T = new AtomicLong((z50.b.nextLong() & 65535) * ImaAdsLoader.Builder.DEFAULT_AD_PRELOAD_TIMEOUT_MS);
    }

    public j45(byte[] bArr) throws GeneralSecurityException {
        this.R = 5;
        hk6.a(bArr.length);
        SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, "AES");
        this.S = secretKeySpec;
        if (zj5.c(1)) {
            Cipher cipher = (Cipher) zj6.e.a("AES/ECB/NoPadding");
            cipher.init(1, secretKeySpec);
            byte[] bArrD = ik5.d(cipher.doFinal(new byte[16]));
            this.T = bArrD;
            this.U = ik5.d(bArrD);
            return;
        }
        throw new GeneralSecurityException("Can not use AES-CMAC in FIPS-mode.");
    }

    public j45(String str) {
        this.R = 4;
        z75 z75Var = new z75();
        this.T = z75Var;
        this.U = z75Var;
        this.S = str;
    }

    public j45(ArrayList arrayList) {
        this.R = 0;
        this.S = Collections.unmodifiableList(new ArrayList(arrayList));
        this.T = new long[arrayList.size() * 2];
        for (int i = 0; i < arrayList.size(); i++) {
            b45 b45Var = (b45) arrayList.get(i);
            int i2 = i * 2;
            long[] jArr = (long[]) this.T;
            jArr[i2] = b45Var.b;
            jArr[i2 + 1] = b45Var.c;
        }
        long[] jArr2 = (long[]) this.T;
        long[] jArrCopyOf = Arrays.copyOf(jArr2, jArr2.length);
        this.U = jArrCopyOf;
        Arrays.sort(jArrCopyOf);
    }
}
