package defpackage;

import android.view.View;
import java.util.concurrent.Future;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class dc6 {
    public static Object c(Future future) {
        Object obj;
        if (!future.isDone()) {
            throw new IllegalStateException(m76.b("Future was expected to be done: %s", future));
        }
        boolean z = false;
        while (true) {
            try {
                obj = future.get();
                break;
            } catch (InterruptedException unused) {
                z = true;
            } catch (Throwable th) {
                if (z) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
        return obj;
    }

    public static ht1 f(Object obj) {
        return obj == null ? ht1.S : new ht1(obj);
    }

    public abstract int a(int i, View view);

    public abstract int b(int i, View view);

    public int d(View view) {
        return 0;
    }

    public int e() {
        return 0;
    }

    public abstract void j(int i);

    public abstract void k(View view, int i, int i2);

    public abstract void l(View view, float f, float f2);

    public abstract boolean m(int i, View view);

    public void h() {
    }

    public void g(int i, int i2) {
    }

    public void i(int i, View view) {
    }
}
