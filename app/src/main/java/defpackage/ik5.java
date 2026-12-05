package defpackage;

import android.content.Context;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.clipbox.player.R;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class ik5 {
    public static final double[] a = {1.0d, 1.0427093760427095d, 0.95904d, 1.0416666666666667d, 0.96d, 1.001001001001001d, 0.999d, 1.001001001001001d, 0.999d};

    public static int a(Context context) {
        float fraction;
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        boolean z = displayMetrics.widthPixels < displayMetrics.heightPixels;
        TypedValue typedValue = new TypedValue();
        context.getResources().getValue(z ? R.dimen.mr_dialog_fixed_width_minor : R.dimen.mr_dialog_fixed_width_major, typedValue, true);
        int i = typedValue.type;
        if (i == 5) {
            fraction = typedValue.getDimension(displayMetrics);
        } else {
            if (i != 6) {
                return -2;
            }
            int i2 = displayMetrics.widthPixels;
            fraction = typedValue.getFraction(i2, i2);
        }
        return (int) fraction;
    }

    public static int b(long j, List list) {
        int size = list.size();
        int i = 0;
        while (i < size) {
            int i2 = (i + size) >>> 1;
            if (((Number) list.get(i2)).longValue() < j) {
                i = i2 + 1;
            } else {
                size = i2;
            }
        }
        return i;
    }

    public static List c(List list) {
        if (list.size() <= 1200) {
            return list;
        }
        double size = ((double) list.size()) / ((double) 1200);
        mv1 mv1VarH = q46.h(0, 1200);
        ArrayList arrayList = new ArrayList(kc0.B(mv1VarH, 10));
        Iterator it = mv1VarH.iterator();
        while (true) {
            lv1 lv1Var = (lv1) it;
            if (!lv1Var.T) {
                return arrayList;
            }
            arrayList.add(Long.valueOf(((Number) list.get((int) (((double) lv1Var.nextInt()) * size))).longValue()));
        }
    }

    public static byte[] d(byte[] bArr) {
        if (bArr.length != 16) {
            throw new IllegalArgumentException("value must be a block.");
        }
        byte[] bArr2 = new byte[16];
        for (int i = 0; i < 16; i++) {
            byte b = bArr[i];
            byte b2 = (byte) ((b + b) & 254);
            bArr2[i] = b2;
            if (i < 15) {
                bArr2[i] = (byte) (((bArr[i + 1] >> 7) & 1) | b2);
            }
        }
        bArr2[15] = (byte) (((byte) ((bArr[0] >> 7) & 135)) ^ bArr2[15]);
        return bArr2;
    }
}
