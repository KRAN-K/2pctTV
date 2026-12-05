package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.SystemClock;
import android.util.Log;
import com.bumptech.glide.a;
import com.bumptech.glide.load.ImageHeaderParser$ImageType;
import java.nio.ByteBuffer;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class my implements dl3 {
    public static final mv5 f = new mv5(22);
    public static final qk5 g = new qk5(9, (byte) 0);
    public final Context a;
    public final ArrayList b;
    public final t65 e;
    public final mv5 d = f;
    public final qk5 c = g;

    public my(Context context, ArrayList arrayList, ju juVar, b96 b96Var) {
        this.a = context.getApplicationContext();
        this.b = arrayList;
        this.e = new t65(9, juVar, b96Var, false);
    }

    @Override // defpackage.dl3
    public final boolean a(Object obj, lv2 lv2Var) {
        ImageHeaderParser$ImageType imageHeaderParser$ImageType;
        ByteBuffer byteBuffer = (ByteBuffer) obj;
        if (!((Boolean) lv2Var.c(oh1.b)).booleanValue()) {
            if (byteBuffer == null) {
                imageHeaderParser$ImageType = ImageHeaderParser$ImageType.UNKNOWN;
            } else {
                ArrayList arrayList = this.b;
                int size = arrayList.size();
                int i = 0;
                while (true) {
                    if (i >= size) {
                        imageHeaderParser$ImageType = ImageHeaderParser$ImageType.UNKNOWN;
                        break;
                    }
                    ImageHeaderParser$ImageType imageHeaderParser$ImageTypeA = ((ps1) arrayList.get(i)).a(byteBuffer);
                    if (imageHeaderParser$ImageTypeA != ImageHeaderParser$ImageType.UNKNOWN) {
                        imageHeaderParser$ImageType = imageHeaderParser$ImageTypeA;
                        break;
                    }
                    i++;
                }
            }
            if (imageHeaderParser$ImageType == ImageHeaderParser$ImageType.GIF) {
                return true;
            }
        }
        return false;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:25:0x005b
        	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1478)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.collectHandlerRegions(ExcHandlersRegionMaker.java:53)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.process(ExcHandlersRegionMaker.java:38)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:27)
        */
    @Override // defpackage.dl3
    public final defpackage.al3 b(java.lang.Object r8, int r9, int r10, defpackage.lv2 r11) {
        /*
            r7 = this;
            r2 = r8
            java.nio.ByteBuffer r2 = (java.nio.ByteBuffer) r2
            qk5 r8 = r7.c
            monitor-enter(r8)
            java.lang.Object r0 = r8.S     // Catch: java.lang.Throwable -> L56
            java.util.ArrayDeque r0 = (java.util.ArrayDeque) r0     // Catch: java.lang.Throwable -> L56
            java.lang.Object r0 = r0.poll()     // Catch: java.lang.Throwable -> L56
            nh1 r0 = (defpackage.nh1) r0     // Catch: java.lang.Throwable -> L56
            if (r0 != 0) goto L17
            nh1 r0 = new nh1     // Catch: java.lang.Throwable -> L19
            r0.<init>()     // Catch: java.lang.Throwable -> L19
        L17:
            r5 = r0
            goto L1d
        L19:
            r0 = move-exception
            r9 = r0
            r1 = r7
            goto L59
        L1d:
            r0 = 0
            r5.b = r0     // Catch: java.lang.Throwable -> L56
            byte[] r0 = r5.a     // Catch: java.lang.Throwable -> L56
            r1 = 0
            java.util.Arrays.fill(r0, r1)     // Catch: java.lang.Throwable -> L56
            mh1 r0 = new mh1     // Catch: java.lang.Throwable -> L56
            r0.<init>()     // Catch: java.lang.Throwable -> L56
            r5.c = r0     // Catch: java.lang.Throwable -> L56
            r5.d = r1     // Catch: java.lang.Throwable -> L56
            java.nio.ByteBuffer r0 = r2.asReadOnlyBuffer()     // Catch: java.lang.Throwable -> L56
            r5.b = r0     // Catch: java.lang.Throwable -> L56
            r0.position(r1)     // Catch: java.lang.Throwable -> L56
            java.nio.ByteBuffer r0 = r5.b     // Catch: java.lang.Throwable -> L56
            java.nio.ByteOrder r1 = java.nio.ByteOrder.LITTLE_ENDIAN     // Catch: java.lang.Throwable -> L56
            r0.order(r1)     // Catch: java.lang.Throwable -> L56
            monitor-exit(r8)
            r1 = r7
            r3 = r9
            r4 = r10
            r6 = r11
            eh1 r8 = r1.c(r2, r3, r4, r5, r6)     // Catch: java.lang.Throwable -> L4e
            qk5 r9 = r1.c
            r9.A(r5)
            return r8
        L4e:
            r0 = move-exception
            r8 = r0
            qk5 r9 = r1.c
            r9.A(r5)
            throw r8
        L56:
            r0 = move-exception
            r1 = r7
        L58:
            r9 = r0
        L59:
            monitor-exit(r8)     // Catch: java.lang.Throwable -> L5b
            throw r9
        L5b:
            r0 = move-exception
            goto L58
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.my.b(java.lang.Object, int, int, lv2):al3");
    }

    public final eh1 c(ByteBuffer byteBuffer, int i, int i2, nh1 nh1Var, lv2 lv2Var) {
        boolean zIsLoggable;
        int i3 = x62.a;
        SystemClock.elapsedRealtimeNanos();
        try {
            mh1 mh1VarB = nh1Var.b();
            if (mh1VarB.c > 0 && mh1VarB.b == 0) {
                Bitmap.Config config = lv2Var.c(oh1.a) == tn0.S ? Bitmap.Config.RGB_565 : Bitmap.Config.ARGB_8888;
                int iMin = Math.min(mh1VarB.g / i2, mh1VarB.f / i);
                int iMax = Math.max(1, iMin == 0 ? 0 : Integer.highestOneBit(iMin));
                Log.isLoggable("BufferGifDecoder", 2);
                mv5 mv5Var = this.d;
                t65 t65Var = this.e;
                mv5Var.getClass();
                vz3 vz3Var = new vz3(t65Var, mh1VarB, byteBuffer, iMax);
                vz3Var.c(config);
                vz3Var.k = (vz3Var.k + 1) % vz3Var.l.c;
                Bitmap bitmapB = vz3Var.b();
                if (bitmapB != null) {
                    return new eh1(new dh1(new wa(new kh1(a.b(this.a), vz3Var, i, i2, bitmapB), 1)), 0);
                }
                if (zIsLoggable) {
                    return null;
                }
            }
            return null;
        } finally {
            if (Log.isLoggable("BufferGifDecoder", 2)) {
                SystemClock.elapsedRealtimeNanos();
            }
        }
    }
}
