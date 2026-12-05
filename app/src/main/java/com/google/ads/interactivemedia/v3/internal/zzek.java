package com.google.ads.interactivemedia.v3.internal;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import defpackage.g94;
import defpackage.i94;
import java.net.URL;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class zzek {
    private final zztb zza;
    private final float zzb;

    public zzek(ExecutorService executorService, float f) {
        this.zzb = f;
        this.zza = zztg.zza(executorService);
    }

    public final /* synthetic */ Bitmap zza(String str, com.google.ads.interactivemedia.v3.impl.data.zzbw zzbwVar) throws Exception {
        Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(new URL(str).openConnection().getInputStream());
        if (bitmapDecodeStream == null) {
            return null;
        }
        if (zzbwVar.width != bitmapDecodeStream.getWidth() || zzbwVar.height != bitmapDecodeStream.getHeight()) {
            return bitmapDecodeStream;
        }
        double d = this.zzb;
        if (Math.copySign(1.0d - d, 1.0d) <= 0.1d || d == 1.0d) {
            return bitmapDecodeStream;
        }
        if (Double.isNaN(1.0d) && Double.isNaN(d)) {
            return bitmapDecodeStream;
        }
        return Bitmap.createScaledBitmap(bitmapDecodeStream, (int) (this.zzb * bitmapDecodeStream.getWidth()), (int) (this.zzb * bitmapDecodeStream.getHeight()), true);
    }

    public final g94 zzb(final String str, final com.google.ads.interactivemedia.v3.impl.data.zzbw zzbwVar) {
        i94 i94Var = new i94();
        zzsr.zzc(this.zza.zza(new Callable() { // from class: com.google.ads.interactivemedia.v3.internal.zzei
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.zza.zza(str, zzbwVar);
            }
        }), new zzej(this, i94Var, str), this.zza);
        return i94Var.a;
    }
}
