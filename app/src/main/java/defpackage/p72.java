package defpackage;

import android.graphics.Bitmap;
import android.os.Build;
import android.util.Log;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class p72 implements ju {
    public static final Bitmap.Config W = Bitmap.Config.ARGB_8888;
    public final ow3 R;
    public final Set S;
    public final gl0 T;
    public final long U;
    public long V;

    public p72(long j) {
        ow3 ow3Var = new ow3();
        HashSet hashSet = new HashSet(Arrays.asList(Bitmap.Config.values()));
        int i = Build.VERSION.SDK_INT;
        hashSet.add(null);
        if (i >= 26) {
            hashSet.remove(Bitmap.Config.HARDWARE);
        }
        Set setUnmodifiableSet = Collections.unmodifiableSet(hashSet);
        this.U = j;
        this.R = ow3Var;
        this.S = setUnmodifiableSet;
        this.T = new gl0(19);
    }

    public final synchronized Bitmap a(int i, int i2, Bitmap.Config config) {
        Bitmap bitmapB;
        try {
            if (Build.VERSION.SDK_INT >= 26 && config == Bitmap.Config.HARDWARE) {
                throw new IllegalArgumentException("Cannot create a mutable Bitmap with config: " + config + ". Consider setting Downsampler#ALLOW_HARDWARE_CONFIG to false in your RequestOptions and/or in GlideBuilder.setDefaultRequestOptions");
            }
            bitmapB = this.R.b(i, i2, config != null ? config : W);
            if (bitmapB != null) {
                long j = this.V;
                this.R.getClass();
                this.V = j - ((long) jw4.c(bitmapB));
                this.T.getClass();
                bitmapB.setHasAlpha(true);
                bitmapB.setPremultiplied(true);
            } else if (Log.isLoggable("LruBitmapPool", 3)) {
                this.R.getClass();
                ow3.c(jw4.b(i, i2, config), config);
            }
            if (Log.isLoggable("LruBitmapPool", 2)) {
                this.R.getClass();
                ow3.c(jw4.b(i, i2, config), config);
            }
            if (Log.isLoggable("LruBitmapPool", 2)) {
                Objects.toString(this.R);
            }
        } catch (Throwable th) {
            throw th;
        }
        return bitmapB;
    }

    public final synchronized void b(long j) {
        while (this.V > j) {
            ow3 ow3Var = this.R;
            Bitmap bitmap = (Bitmap) ow3Var.b.E();
            if (bitmap != null) {
                ow3Var.a(Integer.valueOf(jw4.c(bitmap)), bitmap);
            }
            if (bitmap == null) {
                if (Log.isLoggable("LruBitmapPool", 5)) {
                    Objects.toString(this.R);
                }
                this.V = 0L;
                return;
            }
            this.T.getClass();
            long j2 = this.V;
            this.R.getClass();
            this.V = j2 - ((long) jw4.c(bitmap));
            if (Log.isLoggable("LruBitmapPool", 3)) {
                this.R.getClass();
                ow3.c(jw4.c(bitmap), bitmap.getConfig());
            }
            if (Log.isLoggable("LruBitmapPool", 2)) {
                Objects.toString(this.R);
            }
            bitmap.recycle();
        }
    }

    @Override // defpackage.ju
    public final Bitmap c(int i, int i2, Bitmap.Config config) {
        Bitmap bitmapA = a(i, i2, config);
        if (bitmapA != null) {
            return bitmapA;
        }
        if (config == null) {
            config = W;
        }
        return Bitmap.createBitmap(i, i2, config);
    }

    @Override // defpackage.ju
    public final synchronized void d(Bitmap bitmap) {
        try {
            if (bitmap == null) {
                throw new NullPointerException("Bitmap must not be null");
            }
            if (bitmap.isRecycled()) {
                throw new IllegalStateException("Cannot pool recycled bitmap");
            }
            if (bitmap.isMutable()) {
                this.R.getClass();
                if (jw4.c(bitmap) <= this.U && this.S.contains(bitmap.getConfig())) {
                    this.R.getClass();
                    int iC = jw4.c(bitmap);
                    this.R.e(bitmap);
                    this.T.getClass();
                    this.V += (long) iC;
                    if (Log.isLoggable("LruBitmapPool", 2)) {
                        this.R.getClass();
                        ow3.c(jw4.c(bitmap), bitmap.getConfig());
                    }
                    if (Log.isLoggable("LruBitmapPool", 2)) {
                        Objects.toString(this.R);
                    }
                    b(this.U);
                    return;
                }
            }
            if (Log.isLoggable("LruBitmapPool", 2)) {
                this.R.getClass();
                ow3.c(jw4.c(bitmap), bitmap.getConfig());
                bitmap.isMutable();
                this.S.contains(bitmap.getConfig());
            }
            bitmap.recycle();
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // defpackage.ju
    public final Bitmap g(int i, int i2, Bitmap.Config config) {
        Bitmap bitmapA = a(i, i2, config);
        if (bitmapA != null) {
            bitmapA.eraseColor(0);
            return bitmapA;
        }
        if (config == null) {
            config = W;
        }
        return Bitmap.createBitmap(i, i2, config);
    }

    @Override // defpackage.ju
    public final void h(int i) {
        Log.isLoggable("LruBitmapPool", 3);
        if (i >= 40 || i >= 20) {
            j();
        } else if (i >= 20 || i == 15) {
            b(this.U / 2);
        }
    }

    @Override // defpackage.ju
    public final void j() {
        Log.isLoggable("LruBitmapPool", 3);
        b(0L);
    }
}
