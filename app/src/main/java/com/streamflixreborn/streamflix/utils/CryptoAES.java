package com.streamflixreborn.streamflix.utils;

import android.util.Base64;
import defpackage.u80;
import defpackage.xv1;
import defpackage.yg;
import java.nio.charset.Charset;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class CryptoAES {
    public static final CryptoAES INSTANCE = new CryptoAES();

    private CryptoAES() {
    }

    public final String decrypt(String str, String str2) {
        xv1.f(str, "encryptedData");
        xv1.f(str2, "key");
        try {
            byte[] bArrDecode = Base64.decode(str, 0);
            xv1.c(bArrDecode);
            byte[] bArrS = yg.s(0, bArrDecode, 16);
            byte[] bArrS2 = yg.s(16, bArrDecode, bArrDecode.length);
            Charset charset = u80.a;
            byte[] bytes = str2.getBytes(charset);
            xv1.e(bytes, "getBytes(...)");
            SecretKeySpec secretKeySpec = new SecretKeySpec(bytes, "AES");
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
            cipher.init(2, secretKeySpec, new IvParameterSpec(bArrS));
            byte[] bArrDoFinal = cipher.doFinal(bArrS2);
            xv1.c(bArrDoFinal);
            return new String(bArrDoFinal, charset);
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }
}
