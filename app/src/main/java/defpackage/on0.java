package defpackage;

import android.os.Handler;
import android.os.Looper;
import java.security.GeneralSecurityException;
import java.security.SecureRandom;
import java.text.SimpleDateFormat;
import java.util.Locale;
import java.util.Random;
import javax.crypto.Cipher;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class on0 extends ThreadLocal {
    public final /* synthetic */ int a;

    @Override // java.lang.ThreadLocal
    public final Object initialValue() {
        switch (this.a) {
            case 0:
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat("EEE, dd MMM yyyy HH:mm:ss 'GMT'", Locale.US);
                simpleDateFormat.setLenient(false);
                simpleDateFormat.setTimeZone(kw4.e);
                return simpleDateFormat;
            case 1:
                return new Random();
            case 2:
                if (Looper.myLooper() == Looper.getMainLooper()) {
                    return a66.d();
                }
                if (Looper.myLooper() != null) {
                    return new zj1(new Handler(Looper.myLooper()));
                }
                return null;
            case 3:
                return Boolean.FALSE;
            case 4:
                return 0L;
            case 5:
                try {
                    return (Cipher) zj6.e.a("AES/GCM/NoPadding");
                } catch (GeneralSecurityException e) {
                    throw new IllegalStateException(e);
                }
            case 6:
                try {
                    return (Cipher) zj6.e.a("AES/GCM-SIV/NoPadding");
                } catch (GeneralSecurityException e2) {
                    throw new IllegalStateException(e2);
                }
            case 7:
                try {
                    return (Cipher) zj6.e.a("AES/CTR/NoPadding");
                } catch (GeneralSecurityException e3) {
                    throw new IllegalStateException(e3);
                }
            case 8:
                try {
                    return (Cipher) zj6.e.a("AES/ECB/NOPADDING");
                } catch (GeneralSecurityException e4) {
                    throw new IllegalStateException(e4);
                }
            case 9:
                try {
                    return (Cipher) zj6.e.a("AES/CTR/NOPADDING");
                } catch (GeneralSecurityException e5) {
                    throw new IllegalStateException(e5);
                }
            default:
                SecureRandom secureRandom = new SecureRandom();
                secureRandom.nextLong();
                return secureRandom;
        }
    }
}
