package com.streamflixreborn.streamflix.utils;

import android.util.Base64;
import defpackage.c24;
import defpackage.ic0;
import defpackage.jj;
import defpackage.kc0;
import defpackage.p66;
import defpackage.qw2;
import defpackage.sc0;
import defpackage.t00;
import defpackage.u80;
import defpackage.xv1;
import defpackage.yg;
import java.nio.charset.Charset;
import java.security.DigestException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class AesHelper {
    private static final String HASH = "AES/CBC/PKCS5PADDING";
    public static final AesHelper INSTANCE = new AesHelper();
    private static final String KDF = "MD5";

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class AesData {
        private final String ct;
        private final String iv;
        private final String s;

        public AesData(String str, String str2, String str3) {
            xv1.f(str, "ct");
            xv1.f(str2, "iv");
            xv1.f(str3, "s");
            this.ct = str;
            this.iv = str2;
            this.s = str3;
        }

        public static /* synthetic */ AesData copy$default(AesData aesData, String str, String str2, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                str = aesData.ct;
            }
            if ((i & 2) != 0) {
                str2 = aesData.iv;
            }
            if ((i & 4) != 0) {
                str3 = aesData.s;
            }
            return aesData.copy(str, str2, str3);
        }

        public final String component1() {
            return this.ct;
        }

        public final String component2() {
            return this.iv;
        }

        public final String component3() {
            return this.s;
        }

        public final AesData copy(String str, String str2, String str3) {
            xv1.f(str, "ct");
            xv1.f(str2, "iv");
            xv1.f(str3, "s");
            return new AesData(str, str2, str3);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof AesData)) {
                return false;
            }
            AesData aesData = (AesData) obj;
            return xv1.a(this.ct, aesData.ct) && xv1.a(this.iv, aesData.iv) && xv1.a(this.s, aesData.s);
        }

        public final String getCt() {
            return this.ct;
        }

        public final String getIv() {
            return this.iv;
        }

        public final String getS() {
            return this.s;
        }

        public int hashCode() {
            return this.s.hashCode() + sc0.c(this.ct.hashCode() * 31, 31, this.iv);
        }

        public String toString() {
            String str = this.ct;
            String str2 = this.iv;
            return sc0.i(t00.t("AesData(ct=", str, ", iv=", str2, ", s="), this.s, ")");
        }
    }

    private AesHelper() {
    }

    public static /* synthetic */ String cryptoAESHandler$default(AesHelper aesHelper, String str, byte[] bArr, boolean z, String str2, int i, Object obj) {
        if ((i & 4) != 0) {
            z = true;
        }
        if ((i & 8) != 0) {
            str2 = HASH;
        }
        return aesHelper.cryptoAESHandler(str, bArr, z, str2);
    }

    public static /* synthetic */ qw2 generateKeyAndIv$default(AesHelper aesHelper, byte[] bArr, byte[] bArr2, String str, int i, int i2, int i3, int i4, int i5, Object obj) {
        if ((i5 & 4) != 0) {
            str = KDF;
        }
        String str2 = str;
        if ((i5 & 8) != 0) {
            i = 32;
        }
        return aesHelper.generateKeyAndIv(bArr, bArr2, str2, i, i2, i3, (i5 & 64) != 0 ? 1 : i4);
    }

    public final String cryptoAESHandler(String str, byte[] bArr, boolean z, String str2) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        xv1.f(str, "data");
        xv1.f(bArr, "pass");
        xv1.f(str2, "padding");
        AesData aesData = (AesData) new jj().d(AesData.class, str);
        qw2 qw2VarGenerateKeyAndIv$default = generateKeyAndIv$default(this, bArr, hexToByteArray(aesData.getS()), null, 0, aesData.getIv().length() / 2, aesData.getS().length() / 2, 0, 76, null);
        if (qw2VarGenerateKeyAndIv$default == null) {
            return null;
        }
        byte[] bArr2 = (byte[]) qw2VarGenerateKeyAndIv$default.R;
        byte[] bArr3 = (byte[]) qw2VarGenerateKeyAndIv$default.S;
        Cipher cipher = Cipher.getInstance(str2);
        if (!z) {
            cipher.init(2, new SecretKeySpec(bArr2, "AES"), new IvParameterSpec(bArr3));
            byte[] bArrDoFinal = cipher.doFinal(Base64.decode(aesData.getCt(), 0));
            xv1.e(bArrDoFinal, "doFinal(...)");
            return new String(bArrDoFinal, u80.a);
        }
        cipher.init(1, new SecretKeySpec(bArr2, "AES"), new IvParameterSpec(bArr3));
        String ct = aesData.getCt();
        Charset charset = u80.a;
        byte[] bytes = ct.getBytes(charset);
        xv1.e(bytes, "getBytes(...)");
        byte[] bArrEncode = Base64.encode(cipher.doFinal(bytes), 0);
        xv1.e(bArrEncode, "encode(...)");
        return new String(bArrEncode, charset);
    }

    public final qw2 generateKeyAndIv(byte[] bArr, byte[] bArr2, String str, int i, int i2, int i3, int i4) throws NoSuchAlgorithmException {
        xv1.f(bArr, "password");
        xv1.f(bArr2, "salt");
        xv1.f(str, "hashAlgorithm");
        MessageDigest messageDigest = MessageDigest.getInstance(str);
        int digestLength = messageDigest.getDigestLength();
        int i5 = i2 + i;
        byte[] bArr3 = new byte[(((i5 + digestLength) - 1) / digestLength) * digestLength];
        try {
            messageDigest.reset();
            for (int i6 = 0; i6 < i5; i6 += digestLength) {
                if (i6 > 0) {
                    messageDigest.update(bArr3, i6 - digestLength, digestLength);
                }
                messageDigest.update(bArr);
                messageDigest.update(bArr2, 0, i3);
                messageDigest.digest(bArr3, i6, digestLength);
                for (int i7 = 1; i7 < i4; i7++) {
                    messageDigest.update(bArr3, i6, digestLength);
                    messageDigest.digest(bArr3, i6, digestLength);
                }
            }
            return new qw2(yg.s(0, bArr3, i), yg.s(i, bArr3, i5));
        } catch (DigestException unused) {
            return null;
        }
    }

    public final byte[] hexToByteArray(String str) {
        xv1.f(str, "<this>");
        if (str.length() % 2 != 0) {
            throw new IllegalStateException("Must have an even length");
        }
        ArrayList arrayListV = c24.v(2, str);
        ArrayList arrayList = new ArrayList(kc0.B(arrayListV, 10));
        int size = arrayListV.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayListV.get(i);
            i++;
            p66.a(16);
            arrayList.add(Byte.valueOf((byte) Integer.parseInt((String) obj, 16)));
        }
        return ic0.s0(arrayList);
    }
}
