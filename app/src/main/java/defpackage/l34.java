package defpackage;

import java.nio.ByteBuffer;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.CodingErrorAction;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public abstract class l34 {
    public static final Object a = q82.e(new qw2((char) 8364, 128), new qw2((char) 8218, 130), new qw2((char) 402, 131), new qw2((char) 8222, 132), new qw2((char) 8230, 133), new qw2((char) 8224, 134), new qw2((char) 8225, 135), new qw2((char) 710, 136), new qw2((char) 8240, 137), new qw2((char) 352, 138), new qw2((char) 8249, 139), new qw2((char) 338, 140), new qw2((char) 381, 142), new qw2((char) 8216, 145), new qw2((char) 8217, 146), new qw2((char) 8220, 147), new qw2((char) 8221, 148), new qw2((char) 8226, 149), new qw2((char) 8211, 150), new qw2((char) 8212, 151), new qw2((char) 732, 152), new qw2((char) 8482, 153), new qw2((char) 353, 154), new qw2((char) 8250, 155), new qw2((char) 339, 156), new qw2((char) 382, 158), new qw2((char) 376, 159), new qw2((char) 129, 129), new qw2((char) 141, 141), new qw2((char) 143, 143), new qw2((char) 144, 144), new qw2((char) 157, 157));

    /* JADX WARN: Type inference failed for: r6v0, types: [java.lang.Object, java.util.Map] */
    public static String a(String str) {
        int i;
        Object objA;
        StringBuilder sb = new StringBuilder(str.length());
        int i2 = 0;
        int i3 = 0;
        while (i2 < str.length()) {
            char cCharAt = str.charAt(i2);
            Character chValueOf = Character.valueOf(cCharAt);
            ?? r6 = a;
            Integer num = (Integer) r6.get(chValueOf);
            int iIntValue = cCharAt;
            if (num != null) {
                iIntValue = num.intValue();
            } else if (160 > cCharAt || cCharAt >= 256) {
                iIntValue = -1;
            }
            boolean z = true;
            if (194 <= iIntValue && iIntValue < 224) {
                i = 1;
            } else if (224 > iIntValue || iIntValue >= 240) {
                i = (240 > iIntValue || iIntValue >= 245) ? 0 : 3;
            } else {
                i = 2;
            }
            if (i > 0 && i2 + i < str.length()) {
                int i4 = i + 1;
                byte[] bArr = new byte[i4];
                bArr[0] = (byte) iIntValue;
                for (int i5 = 1; z && i5 <= i; i5++) {
                    char cCharAt2 = str.charAt(i2 + i5);
                    Integer num2 = (Integer) r6.get(Character.valueOf(cCharAt2));
                    int iIntValue2 = cCharAt2;
                    if (num2 != null) {
                        iIntValue2 = num2.intValue();
                    } else if (160 > cCharAt2 || cCharAt2 >= 256) {
                        iIntValue2 = -1;
                    }
                    if (128 > iIntValue2 || iIntValue2 >= 192) {
                        z = false;
                    } else {
                        bArr[i5] = (byte) iIntValue2;
                    }
                }
                if (z) {
                    try {
                        CharsetDecoder charsetDecoderNewDecoder = u80.a.newDecoder();
                        CodingErrorAction codingErrorAction = CodingErrorAction.REPORT;
                        objA = charsetDecoderNewDecoder.onMalformedInput(codingErrorAction).onUnmappableCharacter(codingErrorAction).decode(ByteBuffer.wrap(bArr)).toString();
                    } catch (Throwable th) {
                        objA = o56.a(th);
                    }
                    if (objA instanceof dm3) {
                        objA = null;
                    }
                    String str2 = (String) objA;
                    if (str2 != null) {
                        sb.append(str2);
                        i2 += i4;
                        i3++;
                    }
                }
            }
            sb.append(str.charAt(i2));
            i2++;
        }
        if (i3 == 0) {
            return str;
        }
        String string = sb.toString();
        xv1.e(string, "toString(...)");
        return string;
    }
}
