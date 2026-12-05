package defpackage;

import android.os.Trace;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class w85 implements Runnable {
    public static final /* synthetic */ w85 S = new w85(0);
    public static final /* synthetic */ w85 T = new w85(1);
    public final /* synthetic */ int R;

    public /* synthetic */ w85(int i) {
        this.R = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        CountDownLatch countDownLatch;
        switch (this.R) {
            case 0:
            case 1:
                return;
            case 2:
                try {
                    int i = wi4.a;
                    Trace.beginSection("EmojiCompat.EmojiCompatInitializer.run");
                    if (n11.k != null) {
                        n11.a().c();
                        break;
                    }
                    return;
                } finally {
                    int i2 = wi4.a;
                    Trace.endSection();
                }
            case 3:
                return;
            case 4:
                try {
                    vh5.b = MessageDigest.getInstance("MD5");
                    countDownLatch = vh5.e;
                } catch (NoSuchAlgorithmException unused) {
                    countDownLatch = vh5.e;
                } catch (Throwable th) {
                    vh5.e.countDown();
                    throw th;
                }
                countDownLatch.countDown();
                return;
            default:
                return;
        }
    }

    private final void a() {
    }

    private final void b() {
    }

    private final void c() {
    }

    private final void d() {
    }
}
