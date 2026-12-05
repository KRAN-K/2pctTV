package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import java.io.ByteArrayOutputStream;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.zip.DataFormatException;
import java.util.zip.Deflater;
import java.util.zip.DeflaterOutputStream;
import java.util.zip.Inflater;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class ja6 {
    public static final void a(th3 th3Var, yh3 yh3Var, yh3 yh3Var2, View view, View view2, ViewGroup viewGroup) {
        if (th3Var.R) {
            return;
        }
        th3Var.R = true;
        dx1 dx1Var = (dx1) yh3Var.R;
        if (dx1Var != null) {
            dx1Var.d(null);
        }
        Object obj = yh3Var2.R;
        if (obj == null) {
            xv1.q("back");
            throw null;
        }
        ((yt2) obj).b();
        ha6.e(view);
        oa6.a(view, new tm4(2, view, viewGroup));
        if (view2 != null) {
            view2.requestFocus();
        }
    }

    public static byte[] b(byte[] bArr) {
        Deflater deflater = new Deflater(1);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            DeflaterOutputStream deflaterOutputStream = new DeflaterOutputStream(byteArrayOutputStream, deflater);
            try {
                deflaterOutputStream.write(bArr);
                deflaterOutputStream.close();
                deflater.end();
                return byteArrayOutputStream.toByteArray();
            } catch (Throwable th) {
                try {
                    deflaterOutputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (Throwable th3) {
            deflater.end();
            throw th3;
        }
    }

    public static byte[] c(InputStream inputStream, int i) throws IOException {
        byte[] bArr = new byte[i];
        int i2 = 0;
        while (i2 < i) {
            int i3 = inputStream.read(bArr, i2, i - i2);
            if (i3 < 0) {
                throw new IllegalStateException(cd2.l(i, "Not enough bytes to read: "));
            }
            i2 += i3;
        }
        return bArr;
    }

    public static byte[] d(FileInputStream fileInputStream, int i, int i2) {
        Inflater inflater = new Inflater();
        try {
            byte[] bArr = new byte[i2];
            byte[] bArr2 = new byte[2048];
            int i3 = 0;
            int iInflate = 0;
            while (!inflater.finished() && !inflater.needsDictionary() && i3 < i) {
                int i4 = fileInputStream.read(bArr2);
                if (i4 < 0) {
                    throw new IllegalStateException("Invalid zip data. Stream ended after $totalBytesRead bytes. Expected " + i + " bytes");
                }
                inflater.setInput(bArr2, 0, i4);
                try {
                    iInflate += inflater.inflate(bArr, iInflate, i2 - iInflate);
                    i3 += i4;
                } catch (DataFormatException e) {
                    throw new IllegalStateException(e.getMessage());
                }
            }
            if (i3 == i) {
                if (!inflater.finished()) {
                    throw new IllegalStateException("Inflater did not finish");
                }
                inflater.end();
                return bArr;
            }
            throw new IllegalStateException("Didn't read enough bytes during decompression. expected=" + i + " actual=" + i3);
        } catch (Throwable th) {
            inflater.end();
            throw th;
        }
    }

    public static long e(InputStream inputStream, int i) {
        byte[] bArrC = c(inputStream, i);
        long j = 0;
        for (int i2 = 0; i2 < i; i2++) {
            j += ((long) (bArrC[i2] & 255)) << (i2 * 8);
        }
        return j;
    }

    public static final void f(yh3 yh3Var, ye0 ye0Var, ImageView imageView, ProgressBar progressBar, TextView textView, TextView textView2, ProgressBar progressBar2, TextView textView3, int i, am4 am4Var, th3 th3Var, yh3 yh3Var2, View view, View view2, ViewGroup viewGroup) {
        dx1 dx1Var = (dx1) yh3Var.R;
        if (dx1Var != null) {
            dx1Var.d(null);
        }
        yh3Var.R = l46.c(pi5.a(ye0Var), null, new zp4(imageView, progressBar, textView, textView2, progressBar2, textView3, i, ye0Var, am4Var, yh3Var, th3Var, yh3Var2, view, view2, viewGroup, null), 3);
    }

    public static void g(ByteArrayOutputStream byteArrayOutputStream, long j, int i) {
        byte[] bArr = new byte[i];
        for (int i2 = 0; i2 < i; i2++) {
            bArr[i2] = (byte) ((j >> (i2 * 8)) & 255);
        }
        byteArrayOutputStream.write(bArr);
    }

    public static void h(ByteArrayOutputStream byteArrayOutputStream, int i) {
        g(byteArrayOutputStream, i, 2);
    }
}
