package defpackage;

import android.content.Context;
import com.google.mlkit.common.sdkinternal.SharedPrefManager;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class wv0 implements Callable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ wv0(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.a) {
            case 0:
                synchronized (((ew0) this.b)) {
                    try {
                        ew0 ew0Var = (ew0) this.b;
                        if (ew0Var.Z == null) {
                            return null;
                        }
                        ew0Var.L();
                        if (((ew0) this.b).r()) {
                            ((ew0) this.b).J();
                            ((ew0) this.b).b0 = 0;
                        }
                        return null;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            case 1:
                ((Runnable) this.b).run();
                return null;
            case 2:
                return ((bh5) this.b).a();
            case 3:
                return ((Context) this.b).getSharedPreferences("google_sdk_flags", 0);
            case 4:
                he6 he6Var = (he6) this.b;
                he6Var.getClass();
                return n22.c.a(he6Var.g);
            default:
                return ((SharedPrefManager) this.b).getMlSdkInstanceId();
        }
    }
}
