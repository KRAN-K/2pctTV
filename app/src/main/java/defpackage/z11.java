package defpackage;

import android.graphics.Bitmap;
import android.media.VolumeProvider;
import android.os.Build;
import android.util.SparseBooleanArray;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class z11 {
    public int a;
    public int b;
    public int c;
    public final Object d;
    public Object e;
    public Object f;

    public z11(l65 l65Var, int i, int i2, int i3, String str) {
        this.f = l65Var;
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = str;
    }

    /* JADX WARN: Code duplicated, block: B:75:0x0184  */
    public qc0 a() {
        int iMax;
        qc0 qc0Var;
        ArrayList arrayList = (ArrayList) this.f;
        Bitmap bitmap = (Bitmap) this.d;
        if (bitmap == null) {
            throw new AssertionError();
        }
        int i = this.c;
        int i2 = this.b;
        double dSqrt = -1.0d;
        if (i2 > 0) {
            int height = bitmap.getHeight() * bitmap.getWidth();
            if (height > i2) {
                dSqrt = Math.sqrt(((double) i2) / ((double) height));
            }
        } else if (i > 0 && (iMax = Math.max(bitmap.getWidth(), bitmap.getHeight())) > i) {
            dSqrt = ((double) i) / ((double) iMax);
        }
        int i3 = 0;
        Bitmap bitmapCreateScaledBitmap = dSqrt <= 0.0d ? bitmap : Bitmap.createScaledBitmap(bitmap, (int) Math.ceil(((double) bitmap.getWidth()) * dSqrt), (int) Math.ceil(((double) bitmap.getHeight()) * dSqrt), false);
        int width = bitmapCreateScaledBitmap.getWidth();
        int height2 = bitmapCreateScaledBitmap.getHeight();
        int[] iArr = new int[width * height2];
        bitmapCreateScaledBitmap.getPixels(iArr, 0, width, 0, 0, width, height2);
        qc0 qc0Var2 = new qc0(iArr, this.a, arrayList.isEmpty() ? null : (sw2[]) arrayList.toArray(new sw2[arrayList.size()]));
        if (bitmapCreateScaledBitmap != bitmap) {
            bitmapCreateScaledBitmap.recycle();
        }
        ArrayList arrayList2 = (ArrayList) qc0Var2.U;
        ArrayList arrayList3 = (ArrayList) this.e;
        qc0 qc0Var3 = new qc0(arrayList3, arrayList2);
        SparseBooleanArray sparseBooleanArray = (SparseBooleanArray) qc0Var3.V;
        int size = arrayList3.size();
        int i4 = 0;
        while (i4 < size) {
            b94 b94Var = (b94) arrayList3.get(i4);
            float[] fArr = b94Var.c;
            float[] fArr2 = b94Var.a;
            int length = fArr.length;
            float f = 0.0f;
            float f2 = 0.0f;
            for (int i5 = i3; i5 < length; i5++) {
                float f3 = fArr[i5];
                if (f3 > 0.0f) {
                    f2 += f3;
                }
            }
            if (f2 != 0.0f) {
                int length2 = fArr.length;
                for (int i6 = i3; i6 < length2; i6++) {
                    float f4 = fArr[i6];
                    if (f4 > 0.0f) {
                        fArr[i6] = f4 / f2;
                    }
                }
            }
            tg tgVar = (tg) qc0Var3.U;
            List list = (List) qc0Var3.S;
            int size2 = list.size();
            int i7 = i3;
            float f5 = 0.0f;
            tw2 tw2Var = null;
            while (i7 < size2) {
                tw2 tw2Var2 = (tw2) list.get(i7);
                float[] fArrB = tw2Var2.b();
                float f6 = fArrB[1];
                float f7 = f;
                float[] fArr3 = b94Var.b;
                if (f6 < fArr2[i7] || f6 > fArr2[2]) {
                    qc0Var = qc0Var3;
                } else {
                    float f8 = fArrB[2];
                    if (f8 < fArr3[i7] || f8 > fArr3[2] || sparseBooleanArray.get(tw2Var2.d)) {
                        qc0Var = qc0Var3;
                    } else {
                        float[] fArrB2 = tw2Var2.b();
                        tw2 tw2Var3 = (tw2) qc0Var3.W;
                        int i8 = tw2Var3 != null ? tw2Var3.e : 1;
                        qc0Var = qc0Var3;
                        float[] fArr4 = b94Var.c;
                        float f9 = fArr4[i7];
                        float fAbs = f9 > f7 ? (1.0f - Math.abs(fArrB2[1] - fArr2[1])) * f9 : f7;
                        float f10 = fArr4[1];
                        float fAbs2 = f10 > f7 ? (1.0f - Math.abs(fArrB2[2] - fArr3[1])) * f10 : f7;
                        float f11 = fArr4[2];
                        float f12 = fAbs + fAbs2 + (f11 > f7 ? (tw2Var2.e / i8) * f11 : f7);
                        if (tw2Var == null || f12 > f5) {
                            tw2Var = tw2Var2;
                            f5 = f12;
                        }
                    }
                }
                i7++;
                qc0Var3 = qc0Var;
                f = f7;
            }
            qc0 qc0Var4 = qc0Var3;
            if (tw2Var != null) {
                sparseBooleanArray.append(tw2Var.d, true);
            }
            tgVar.put(b94Var, tw2Var);
            i4++;
            i3 = i7;
            qc0Var3 = qc0Var4;
        }
        qc0 qc0Var5 = qc0Var3;
        sparseBooleanArray.clear();
        return qc0Var5;
    }

    public VolumeProvider b() {
        z11 z11Var;
        if (((VolumeProvider) this.e) != null) {
            z11Var = this;
        } else if (Build.VERSION.SDK_INT >= 30) {
            z11Var = this;
            z11Var.e = new f25(z11Var, this.a, this.b, this.c, (String) this.d);
        } else {
            z11Var = this;
            z11Var.e = new g25(this, z11Var.a, z11Var.b, z11Var.c);
        }
        return (VolumeProvider) z11Var.e;
    }

    public void c() {
        this.a = 1;
        this.e = (gl2) this.d;
        this.c = 0;
    }

    public boolean d() {
        dl2 dl2VarB = ((gl2) this.e).b.b();
        int iA = dl2VarB.a(6);
        return !(iA == 0 || ((ByteBuffer) dl2VarB.U).get(iA + dl2VarB.R) == 0) || this.b == 65039;
    }

    public z11(Bitmap bitmap) {
        ArrayList arrayList = new ArrayList();
        this.e = arrayList;
        this.a = 16;
        this.b = 12544;
        this.c = -1;
        ArrayList arrayList2 = new ArrayList();
        this.f = arrayList2;
        if (!bitmap.isRecycled()) {
            arrayList2.add(qc0.Y);
            this.d = bitmap;
            arrayList.add(b94.d);
            arrayList.add(b94.e);
            arrayList.add(b94.f);
            arrayList.add(b94.g);
            arrayList.add(b94.h);
            arrayList.add(b94.i);
            return;
        }
        throw new IllegalArgumentException("Bitmap is not valid");
    }

    public z11(gl2 gl2Var) {
        this.a = 1;
        this.d = gl2Var;
        this.e = gl2Var;
    }
}
