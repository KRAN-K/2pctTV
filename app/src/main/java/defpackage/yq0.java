package defpackage;

import android.util.Log;
import com.bumptech.glide.load.ImageHeaderParser$ImageType;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class yq0 implements ps1 {
    public static final byte[] a = "Exif\u0000\u0000".getBytes(Charset.forName("UTF-8"));
    public static final int[] b = {0, 1, 1, 2, 4, 8, 1, 1, 2, 4, 8, 4, 8};

    public static ImageHeaderParser$ImageType d(xq0 xq0Var) {
        try {
            int iD = xq0Var.d();
            if (iD == 65496) {
                return ImageHeaderParser$ImageType.JPEG;
            }
            int iK = (iD << 8) | xq0Var.k();
            if (iK == 4671814) {
                return ImageHeaderParser$ImageType.GIF;
            }
            int iK2 = (iK << 8) | xq0Var.k();
            if (iK2 == -1991225785) {
                xq0Var.skip(21L);
                try {
                    return xq0Var.k() >= 3 ? ImageHeaderParser$ImageType.PNG_A : ImageHeaderParser$ImageType.PNG;
                } catch (wq0 unused) {
                    return ImageHeaderParser$ImageType.PNG;
                }
            }
            if (iK2 != 1380533830) {
                return ImageHeaderParser$ImageType.UNKNOWN;
            }
            xq0Var.skip(4L);
            if (((xq0Var.d() << 16) | xq0Var.d()) != 1464156752) {
                return ImageHeaderParser$ImageType.UNKNOWN;
            }
            int iD2 = (xq0Var.d() << 16) | xq0Var.d();
            if ((iD2 & (-256)) != 1448097792) {
                return ImageHeaderParser$ImageType.UNKNOWN;
            }
            int i = iD2 & 255;
            if (i == 88) {
                xq0Var.skip(4L);
                return (xq0Var.k() & 16) != 0 ? ImageHeaderParser$ImageType.WEBP_A : ImageHeaderParser$ImageType.WEBP;
            }
            if (i != 76) {
                return ImageHeaderParser$ImageType.WEBP;
            }
            xq0Var.skip(4L);
            return (xq0Var.k() & 8) != 0 ? ImageHeaderParser$ImageType.WEBP_A : ImageHeaderParser$ImageType.WEBP;
        } catch (wq0 unused2) {
            return ImageHeaderParser$ImageType.UNKNOWN;
        }
    }

    public static int e(hn3 hn3Var, byte[] bArr, int i) throws wq0 {
        ByteOrder byteOrder;
        int i2 = 0;
        int i3 = 0;
        while (i2 < i && (i3 = ((InputStream) hn3Var.S).read(bArr, i2, i - i2)) != -1) {
            i2 += i3;
        }
        if (i2 == 0 && i3 == -1) {
            throw new wq0();
        }
        if (i2 != i) {
            Log.isLoggable("DfltImageHeaderParser", 3);
            return -1;
        }
        byte[] bArr2 = a;
        boolean z = bArr != null && i > bArr2.length;
        if (z) {
            for (int i4 = 0; i4 < bArr2.length; i4++) {
                if (bArr[i4] != bArr2[i4]) {
                    z = false;
                    break;
                }
            }
        }
        if (!z) {
            Log.isLoggable("DfltImageHeaderParser", 3);
            return -1;
        }
        ByteBuffer byteBuffer = (ByteBuffer) ByteBuffer.wrap(bArr).order(ByteOrder.BIG_ENDIAN).limit(i);
        short s = byteBuffer.remaining() - 6 >= 2 ? byteBuffer.getShort(6) : (short) -1;
        if (s == 18761) {
            byteOrder = ByteOrder.LITTLE_ENDIAN;
        } else if (s != 19789) {
            Log.isLoggable("DfltImageHeaderParser", 3);
            byteOrder = ByteOrder.BIG_ENDIAN;
        } else {
            byteOrder = ByteOrder.BIG_ENDIAN;
        }
        byteBuffer.order(byteOrder);
        int i5 = byteBuffer.remaining() - 10 >= 4 ? byteBuffer.getInt(10) : -1;
        int i6 = i5 + 6;
        short s2 = byteBuffer.remaining() - i6 >= 2 ? byteBuffer.getShort(i6) : (short) -1;
        for (int i7 = 0; i7 < s2; i7++) {
            int i8 = (i7 * 12) + i5 + 8;
            if ((byteBuffer.remaining() - i8 >= 2 ? byteBuffer.getShort(i8) : (short) -1) == 274) {
                int i9 = i8 + 2;
                short s3 = byteBuffer.remaining() - i9 >= 2 ? byteBuffer.getShort(i9) : (short) -1;
                if (s3 < 1 || s3 > 12) {
                    Log.isLoggable("DfltImageHeaderParser", 3);
                } else {
                    int i10 = i8 + 4;
                    int i11 = byteBuffer.remaining() - i10 >= 4 ? byteBuffer.getInt(i10) : -1;
                    if (i11 < 0) {
                        Log.isLoggable("DfltImageHeaderParser", 3);
                    } else {
                        Log.isLoggable("DfltImageHeaderParser", 3);
                        int i12 = i11 + b[s3];
                        if (i12 > 4) {
                            Log.isLoggable("DfltImageHeaderParser", 3);
                        } else {
                            int i13 = i8 + 8;
                            if (i13 < 0 || i13 > byteBuffer.remaining()) {
                                Log.isLoggable("DfltImageHeaderParser", 3);
                            } else {
                                if (i12 >= 0 && i12 + i13 <= byteBuffer.remaining()) {
                                    if (byteBuffer.remaining() - i13 >= 2) {
                                        return byteBuffer.getShort(i13);
                                    }
                                    return -1;
                                }
                                Log.isLoggable("DfltImageHeaderParser", 3);
                            }
                        }
                    }
                }
            }
        }
        return -1;
    }

    @Override // defpackage.ps1
    public final ImageHeaderParser$ImageType a(ByteBuffer byteBuffer) {
        j26.c(byteBuffer, "Argument must not be null");
        return d(new qk5(byteBuffer));
    }

    @Override // defpackage.ps1
    public final int b(InputStream inputStream, b96 b96Var) throws IOException {
        int iD;
        hn3 hn3Var = new hn3(inputStream, 26);
        j26.c(b96Var, "Argument must not be null");
        try {
            int iD2 = hn3Var.d();
            if ((iD2 & 65496) != 65496 && iD2 != 19789 && iD2 != 18761) {
                Log.isLoggable("DfltImageHeaderParser", 3);
                return -1;
            }
            while (true) {
                if (hn3Var.k() != 255) {
                    Log.isLoggable("DfltImageHeaderParser", 3);
                } else {
                    short sK = hn3Var.k();
                    if (sK != 218) {
                        if (sK != 217) {
                            iD = hn3Var.d() - 2;
                            if (sK == 225) {
                                break;
                            }
                            long j = iD;
                            if (hn3Var.skip(j) != j) {
                                Log.isLoggable("DfltImageHeaderParser", 3);
                            }
                        } else {
                            Log.isLoggable("DfltImageHeaderParser", 3);
                        }
                    }
                }
                iD = -1;
                break;
            }
            if (iD == -1) {
                Log.isLoggable("DfltImageHeaderParser", 3);
                return -1;
            }
            byte[] bArr = (byte[]) b96Var.e(iD, byte[].class);
            try {
                return e(hn3Var, bArr, iD);
            } finally {
                b96Var.i(bArr);
            }
        } catch (wq0 unused) {
            return -1;
        }
    }

    @Override // defpackage.ps1
    public final ImageHeaderParser$ImageType c(InputStream inputStream) {
        return d(new hn3(inputStream, 26));
    }
}
