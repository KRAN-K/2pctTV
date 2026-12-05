package defpackage;

import android.graphics.Bitmap;
import android.util.LruCache;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class v83 extends LruCache {
    public final /* synthetic */ int a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ v83(int i, int i2) {
        super(i);
        this.a = i2;
    }

    @Override // android.util.LruCache
    public final int sizeOf(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                Bitmap bitmap = (Bitmap) obj2;
                xv1.f((String) obj, "key");
                xv1.f(bitmap, "value");
                int allocationByteCount = bitmap.getAllocationByteCount() / 1024;
                if (allocationByteCount < 1) {
                    return 1;
                }
                return allocationByteCount;
            default:
                Bitmap bitmap2 = (Bitmap) obj2;
                xv1.f((String) obj, "key");
                xv1.f(bitmap2, "value");
                int allocationByteCount2 = bitmap2.getAllocationByteCount() / 1024;
                if (allocationByteCount2 < 1) {
                    return 1;
                }
                return allocationByteCount2;
        }
    }
}
