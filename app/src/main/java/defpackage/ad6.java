package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.widget.ImageView;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class ad6 {
    public static void a(ImageView imageView, Bitmap bitmap) {
        float width = imageView.getWidth();
        float height = imageView.getHeight();
        if (width <= 0.0f || height <= 0.0f || bitmap.getWidth() <= 0 || bitmap.getHeight() <= 0) {
            return;
        }
        float fMax = Math.max(width / bitmap.getWidth(), height / bitmap.getHeight());
        float width2 = (width - (bitmap.getWidth() * fMax)) / 2.0f;
        float height2 = height - (bitmap.getHeight() * fMax);
        Context context = imageView.getContext();
        xv1.e(context, "getContext(...)");
        float fC = q46.c(c96.c(context) ? 0.38f : 0.5f, 0.0f, 1.0f) * height2;
        Matrix matrix = new Matrix();
        matrix.setScale(fMax, fMax);
        matrix.postTranslate(width2, fC);
        imageView.setImageMatrix(matrix);
    }

    public static boolean b(v71 v71Var) {
        jx2 jx2Var = new jx2(8);
        int i = p52.a(v71Var, jx2Var).a;
        if (i != 1380533830 && i != 1380333108) {
            return false;
        }
        v71Var.d(0, jx2Var.a, 4);
        jx2Var.G(0);
        int iG = jx2Var.g();
        if (iG == 1463899717) {
            return true;
        }
        qi5.d("WavHeaderReader", "Unsupported form type: " + iG);
        return false;
    }

    public static p52 c(int i, v71 v71Var, jx2 jx2Var) throws nx2 {
        p52 p52VarA = p52.a(v71Var, jx2Var);
        while (true) {
            int i2 = p52VarA.a;
            if (i2 == i) {
                return p52VarA;
            }
            cd2.w(i2, "Ignoring unknown WAV chunk: ");
            long j = p52VarA.b;
            long j2 = 8 + j;
            if (j % 2 != 0) {
                j2 = 9 + j;
            }
            if (j2 > 2147483647L) {
                throw nx2.c("Chunk is too large (~2GB+) to skip; id: " + i2);
            }
            v71Var.s((int) j2);
            p52VarA = p52.a(v71Var, jx2Var);
        }
    }
}
