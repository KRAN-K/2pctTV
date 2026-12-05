package androidx.media3.exoplayer.image;

import android.graphics.Bitmap;
import defpackage.ts1;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public interface ImageOutput {
    public static final ts1 a = new ts1();

    void a();

    void onImageAvailable(long j, Bitmap bitmap);
}
