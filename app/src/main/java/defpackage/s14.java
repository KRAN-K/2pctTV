package defpackage;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.media.MediaCodec;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.os.Trace;
import android.util.Log;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Field;
import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.KeyPairGenerator;
import java.security.Provider;
import javax.crypto.Cipher;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public class s14 implements im2, qa2, gy1, fx3, ey4, m05, xb0, jk0, m01, dg6, m56, ck6 {
    public static s14 S;
    public final /* synthetic */ int R;

    public /* synthetic */ s14(int i) {
        this.R = i;
    }

    public static MediaCodec j(pa2 pa2Var) throws IOException {
        String str = pa2Var.a.a;
        Trace.beginSection("createCodec:" + str);
        MediaCodec mediaCodecCreateByCodecName = MediaCodec.createByCodecName(str);
        Trace.endSection();
        return mediaCodecCreateByCodecName;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean l(int i, byte[] bArr) {
        int iA;
        int i2 = 0;
        while (i2 < i && bArr[i2] >= 0) {
            i2++;
        }
        if (i2 >= i) {
            iA = 0;
            break;
        }
        while (true) {
            if (i2 >= i) {
                iA = 0;
                break;
            }
            int i3 = i2 + 1;
            iA = bArr[i2];
            if (iA < 0) {
                if (iA >= -32) {
                    if (iA >= -16) {
                        if (i3 < i - 2) {
                            int i4 = i2 + 2;
                            int i5 = bArr[i3];
                            if (i5 <= -65) {
                                if ((((i5 + 112) + (iA << 28)) >> 30) == 0) {
                                    int i6 = i2 + 3;
                                    if (bArr[i4] <= -65) {
                                        i2 += 4;
                                        if (bArr[i6] > -65) {
                                        }
                                    }
                                }
                            }
                            iA = -1;
                            break;
                        }
                        iA = hj6.a(i3, bArr, i);
                        break;
                    }
                    if (i3 < i - 1) {
                        int i7 = i2 + 2;
                        char c = bArr[i3];
                        if (c <= -65 && ((iA != -32 || c >= -96) && (iA != -19 || c < -96))) {
                            i2 += 3;
                            if (bArr[i7] > -65) {
                            }
                        }
                        iA = -1;
                        break;
                    }
                    iA = hj6.a(i3, bArr, i);
                    break;
                }
                if (i3 < i) {
                    if (iA >= -62) {
                        i2 += 2;
                        if (bArr[i3] > -65) {
                        }
                    }
                    iA = -1;
                    break;
                }
                break;
            }
            i2 = i3;
        }
        return iA == 0;
    }

    @Override // defpackage.im2
    public hm2 S(r74 r74Var) {
        switch (this.R) {
            case 0:
                return new u14(r74Var.y(Uri.class, ParcelFileDescriptor.class), 0);
            default:
                return new sv4(r74Var.y(wh1.class, InputStream.class));
        }
    }

    public j05 a(Class cls) {
        return ph5.a(cls);
    }

    @Override // defpackage.ck6
    public /* bridge */ /* synthetic */ Object b(String str, Provider provider) {
        switch (this.R) {
            case 18:
                return provider == null ? Cipher.getInstance(str) : Cipher.getInstance(str, provider);
            default:
                return provider == null ? KeyPairGenerator.getInstance(str) : KeyPairGenerator.getInstance(str, provider);
        }
    }

    @Override // defpackage.m56
    public byte[] c(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4) throws GeneralSecurityException {
        if (bArr.length != 32) {
            throw new InvalidAlgorithmParameterException("Unexpected key length: 32");
        }
        d36 d36Var = new d36(bArr, 0);
        int length = bArr3.length;
        if (length > 2147483631) {
            throw new GeneralSecurityException("plaintext too long");
        }
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(length + 16);
        d36Var.k(byteBufferAllocate, bArr2, bArr3, bArr4);
        return byteBufferAllocate.array();
    }

    public j05 d(Class cls, ao2 ao2Var) {
        return a(cls);
    }

    @Override // defpackage.xb0
    public long e() {
        return System.currentTimeMillis();
    }

    @Override // defpackage.m05
    public j05 f(xa0 xa0Var, ao2 ao2Var) {
        return d(mh5.a(xa0Var), ao2Var);
    }

    @Override // defpackage.m01
    public int g(Context context, String str, boolean z) {
        return n01.c(context, str, z);
    }

    @Override // defpackage.ey4
    public void h(MediaMetadataRetriever mediaMetadataRetriever, Object obj) {
        switch (this.R) {
            case 7:
                AssetFileDescriptor assetFileDescriptor = (AssetFileDescriptor) obj;
                mediaMetadataRetriever.setDataSource(assetFileDescriptor.getFileDescriptor(), assetFileDescriptor.getStartOffset(), assetFileDescriptor.getLength());
                break;
            default:
                mediaMetadataRetriever.setDataSource(((ParcelFileDescriptor) obj).getFileDescriptor());
                break;
        }
    }

    @Override // defpackage.m01
    public int i(Context context, String str) {
        try {
            Class<?> clsLoadClass = context.getApplicationContext().getClassLoader().loadClass("com.google.android.gms.dynamite.descriptors." + str + ".ModuleDescriptor");
            Field declaredField = clsLoadClass.getDeclaredField("MODULE_ID");
            Field declaredField2 = clsLoadClass.getDeclaredField("MODULE_VERSION");
            if (ga5.a(declaredField.get(null), str)) {
                return declaredField2.getInt(null);
            }
            Log.e("DynamiteModule", "Module descriptor id '" + String.valueOf(declaredField.get(null)) + "' didn't match expected id '" + str + "'");
            return 0;
        } catch (ClassNotFoundException unused) {
            return 0;
        } catch (Exception e) {
            Log.e("DynamiteModule", "Failed to load module descriptor class: ".concat(String.valueOf(e.getMessage())));
            return 0;
        }
    }

    @Override // defpackage.qa2
    public ra2 k(pa2 pa2Var) {
        MediaCodec mediaCodecJ = null;
        try {
            mediaCodecJ = j(pa2Var);
            Trace.beginSection("configureCodec");
            mediaCodecJ.configure(pa2Var.b, pa2Var.d, pa2Var.e, 0);
            Trace.endSection();
            Trace.beginSection("startCodec");
            mediaCodecJ.start();
            Trace.endSection();
            ah2 ah2Var = new ah2();
            ah2Var.R = mediaCodecJ;
            if (lw4.a < 21) {
                ah2Var.S = mediaCodecJ.getInputBuffers();
                ah2Var.T = mediaCodecJ.getOutputBuffers();
            }
            return ah2Var;
        } catch (IOException | RuntimeException e) {
            if (mediaCodecJ != null) {
                mediaCodecJ.release();
            }
            throw e;
        }
    }

    @Override // defpackage.m56
    public int zza() {
        return 32;
    }

    @Override // defpackage.m56
    public byte[] zzb() {
        return q66.k;
    }
}
