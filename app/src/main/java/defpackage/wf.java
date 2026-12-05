package defpackage;

import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.content.pm.SigningInfo;
import android.os.Build;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.LinkedHashSet;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import org.clipbox.player.ClipBoxApplication;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public abstract class wf {
    public static volatile String a;
    public static volatile Context b;
    public static volatile long c;
    public static final byte[] d;

    static {
        byte[] bytes = "APK Sig Block 42".getBytes(u80.d);
        xv1.e(bytes, "getBytes(...)");
        d = bytes;
    }

    public static String a(Context context) {
        Object objA;
        String str = a;
        if (str != null) {
            return str;
        }
        ApplicationInfo applicationInfo = context.getApplicationInfo();
        String str2 = applicationInfo != null ? applicationInfo.sourceDir : null;
        if (str2 != null) {
            try {
                objA = e(str2);
            } catch (Throwable th) {
                objA = o56.a(th);
            }
            if (objA instanceof dm3) {
                objA = null;
            }
            byte[] bArr = (byte[]) objA;
            if (bArr != null) {
                byte[] bArrDigest = MessageDigest.getInstance("SHA-256").digest(bArr);
                xv1.e(bArrDigest, "digest(...)");
                String strX = yg.x(bArrDigest, o.T);
                a = strX;
                return strX;
            }
        }
        return null;
    }

    public static String b() {
        String strA;
        Context context = b;
        if (context != null && (strA = a(context)) != null) {
            String str = c24.J("gxGzrUvydXW4ztgeq3EwrE8FgfwQH1o8LTTxtbXI") ? null : "gxGzrUvydXW4ztgeq3EwrE8FgfwQH1o8LTTxtbXI";
            if (str != null) {
                try {
                    long jCurrentTimeMillis = (System.currentTimeMillis() + c) / 60000;
                    Mac mac = Mac.getInstance("HmacSHA256");
                    Charset charset = u80.a;
                    byte[] bytes = str.getBytes(charset);
                    xv1.e(bytes, "getBytes(...)");
                    mac.init(new SecretKeySpec(bytes, "HmacSHA256"));
                    byte[] bytes2 = (strA + "|1632|" + jCurrentTimeMillis).getBytes(charset);
                    xv1.e(bytes2, "getBytes(...)");
                    byte[] bArrDoFinal = mac.doFinal(bytes2);
                    xv1.e(bArrDoFinal, "doFinal(...)");
                    return yg.x(bArrDoFinal, o.U);
                } catch (Throwable unused) {
                }
            }
        }
        return null;
    }

    public static final ByteBuffer c(ByteBuffer byteBuffer) {
        int i;
        if (byteBuffer.remaining() < 4 || (i = byteBuffer.getInt()) < 0 || i > byteBuffer.remaining()) {
            return null;
        }
        byte[] bArr = new byte[i];
        byteBuffer.get(bArr);
        return ByteBuffer.wrap(bArr).order(ByteOrder.LITTLE_ENDIAN);
    }

    public static LinkedHashSet d(ContextWrapper contextWrapper) {
        Signature[] apkContentsSigners;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        if (!xv1.a(contextWrapper.getPackageName(), "org.clipbox.player")) {
            linkedHashSet.add(vf.U);
        }
        try {
            ClipBoxApplication clipBoxApplication = ClipBoxApplication.Z;
            if (!xv1.a(ClipBoxApplication.class.getSuperclass(), Application.class)) {
                linkedHashSet.add(vf.T);
            }
        } catch (Throwable th) {
            o56.a(th);
        }
        String strA = a(contextWrapper);
        String strX = null;
        try {
            PackageManager packageManager = contextWrapper.getPackageManager();
            if (Build.VERSION.SDK_INT >= 28) {
                SigningInfo signingInfo = packageManager.getPackageInfo(contextWrapper.getPackageName(), 134217728).signingInfo;
                if (signingInfo != null) {
                    apkContentsSigners = signingInfo.hasMultipleSigners() ? signingInfo.getApkContentsSigners() : signingInfo.getSigningCertificateHistory();
                } else {
                    apkContentsSigners = null;
                }
            } else {
                apkContentsSigners = packageManager.getPackageInfo(contextWrapper.getPackageName(), 64).signatures;
            }
            if (apkContentsSigners != null) {
                Signature signature = apkContentsSigners.length == 0 ? null : apkContentsSigners[0];
                if (signature != null) {
                    byte[] bArrDigest = MessageDigest.getInstance("SHA-256").digest(signature.toByteArray());
                    xv1.e(bArrDigest, "digest(...)");
                    strX = yg.x(bArrDigest, o.V);
                }
            }
        } catch (Throwable unused) {
        }
        if (strA == null) {
            linkedHashSet.add(vf.V);
        } else if (!strA.equals("B317FD151F2560E0B825C8A7CAFA519076E4799C13EC219FD2777BE866FD21CB")) {
            linkedHashSet.add(vf.R);
        }
        if (strA != null && strX != null && !strA.equals(strX)) {
            linkedHashSet.add(vf.S);
        }
        return linkedHashSet;
    }

    public static byte[] e(String str) throws IOException {
        ByteBuffer byteBufferC;
        ByteBuffer byteBufferC2;
        ByteBuffer byteBufferC3;
        ByteBuffer byteBufferC4;
        RandomAccessFile randomAccessFile = new RandomAccessFile(str, "r");
        try {
            long length = randomAccessFile.length();
            byte[] bArr = null;
            if (length < 32) {
                randomAccessFile.close();
                return null;
            }
            int iMin = (int) Math.min(length, 65557L);
            byte[] bArr2 = new byte[iMin];
            randomAccessFile.seek(length - ((long) iMin));
            randomAccessFile.readFully(bArr2);
            int i = iMin - 22;
            while (true) {
                if (-1 >= i) {
                    i = -1;
                    break;
                }
                if (bArr2[i] == 80 && bArr2[i + 1] == 75 && bArr2[i + 2] == 5 && bArr2[i + 3] == 6) {
                    break;
                }
                i--;
            }
            if (i < 0) {
                randomAccessFile.close();
                return null;
            }
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr2, i + 16, 4);
            ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
            long j = byteBufferWrap.order(byteOrder).getInt();
            if (j <= 0 || j > length) {
                randomAccessFile.close();
                return null;
            }
            if (j < 24) {
                randomAccessFile.close();
                return null;
            }
            byte[] bArr3 = new byte[24];
            long j2 = 24;
            randomAccessFile.seek(j - j2);
            randomAccessFile.readFully(bArr3);
            if (!Arrays.equals(yg.s(8, bArr3, 24), d)) {
                randomAccessFile.close();
                return null;
            }
            long j3 = ByteBuffer.wrap(bArr3, 0, 8).order(byteOrder).getLong();
            if (j3 < 24 || j3 > j) {
                randomAccessFile.close();
                return null;
            }
            long j4 = 8;
            long j5 = (j - j3) - j4;
            if (j5 < 0) {
                randomAccessFile.close();
                return null;
            }
            int i2 = (int) ((j3 - j2) + j4);
            byte[] bArr4 = new byte[i2 >= 0 ? i2 : 0];
            randomAccessFile.seek(j5 + j4);
            randomAccessFile.readFully(bArr4);
            ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArr4).order(byteOrder);
            ByteBuffer byteBuffer = null;
            ByteBuffer byteBuffer2 = null;
            while (byteBufferOrder.remaining() >= 12) {
                long j6 = byteBufferOrder.getLong();
                if (j6 < 4 || j6 > byteBufferOrder.remaining()) {
                    break;
                    break;
                }
                int i3 = byteBufferOrder.getInt();
                byte[] bArr5 = new byte[(int) (j6 - ((long) 4))];
                byteBufferOrder.get(bArr5);
                ByteBuffer byteBufferOrder2 = ByteBuffer.wrap(bArr5).order(ByteOrder.LITTLE_ENDIAN);
                if (i3 == 1896449818) {
                    byteBuffer = byteBufferOrder2;
                }
                if (i3 == -262969152) {
                    byteBuffer2 = byteBufferOrder2;
                }
            }
            if (byteBuffer2 != null) {
                byteBuffer = byteBuffer2;
            } else if (byteBuffer == null) {
                randomAccessFile.close();
                return null;
            }
            ByteBuffer byteBufferC5 = c(byteBuffer);
            if (byteBufferC5 != null && (byteBufferC = c(byteBufferC5)) != null && (byteBufferC2 = c(byteBufferC)) != null && c(byteBufferC2) != null && (byteBufferC3 = c(byteBufferC2)) != null && (byteBufferC4 = c(byteBufferC3)) != null) {
                bArr = new byte[byteBufferC4.remaining()];
                byteBufferC4.get(bArr);
            }
            randomAccessFile.close();
            return bArr;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                s66.a(randomAccessFile, th);
                throw th2;
            }
        }
    }
}
