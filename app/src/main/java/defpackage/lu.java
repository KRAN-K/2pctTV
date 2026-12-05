package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.util.Log;
import com.bumptech.glide.a;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class lu implements rj4 {
    /* JADX WARN: Code duplicated, block: B:30:0x00b6 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:31:0x00b7  */
    @Override // defpackage.rj4
    public final al3 a(Context context, al3 al3Var, int i, int i2) {
        Bitmap bitmap;
        if (!jw4.g(i, i2)) {
            throw new IllegalArgumentException("Cannot apply transformation on width: " + i + " or height: " + i2 + " less than or equal to zero and not Target.SIZE_ORIGINAL");
        }
        ju juVar = a.b(context).R;
        Bitmap bitmap2 = (Bitmap) al3Var.get();
        if (i == Integer.MIN_VALUE) {
            i = bitmap2.getWidth();
        }
        if (i2 == Integer.MIN_VALUE) {
            i2 = bitmap2.getHeight();
        }
        Paint paint = tj4.a;
        if (bitmap2.getWidth() != i || bitmap2.getHeight() != i2) {
            float fMin = Math.min(i / bitmap2.getWidth(), i2 / bitmap2.getHeight());
            int iRound = Math.round(bitmap2.getWidth() * fMin);
            int iRound2 = Math.round(bitmap2.getHeight() * fMin);
            if (bitmap2.getWidth() == iRound && bitmap2.getHeight() == iRound2) {
                Log.isLoggable("TransformationUtils", 2);
            } else {
                Bitmap bitmapG = juVar.g((int) (bitmap2.getWidth() * fMin), (int) (bitmap2.getHeight() * fMin), bitmap2.getConfig() != null ? bitmap2.getConfig() : Bitmap.Config.ARGB_8888);
                bitmapG.setHasAlpha(bitmap2.hasAlpha());
                if (Log.isLoggable("TransformationUtils", 2)) {
                    bitmap2.getWidth();
                    bitmap2.getHeight();
                    bitmapG.getWidth();
                    bitmapG.getHeight();
                }
                Matrix matrix = new Matrix();
                matrix.setScale(fMin, fMin);
                tj4.a(bitmap2, bitmapG, matrix);
                bitmap = bitmapG;
            }
            if (bitmap2.equals(bitmap)) {
                return al3Var;
            }
            return ku.e(juVar, bitmap);
        }
        Log.isLoggable("TransformationUtils", 2);
        bitmap = bitmap2;
        if (bitmap2.equals(bitmap)) {
            return al3Var;
        }
        return ku.e(juVar, bitmap);
    }
}
