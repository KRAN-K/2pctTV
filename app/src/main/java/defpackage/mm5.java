package defpackage;

import android.content.Context;
import android.os.StrictMode;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class mm5 implements Runnable {
    public final /* synthetic */ int R;
    public final /* synthetic */ sm5 S;

    public /* synthetic */ mm5(sm5 sm5Var, int i) {
        this.R = i;
        this.S = sm5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.R) {
            case 0:
                sm5 sm5Var = this.S;
                sm5Var.getClass();
                try {
                    if (sm5Var.f == null && sm5Var.i) {
                        AdvertisingIdClient advertisingIdClient = new AdvertisingIdClient(sm5Var.a);
                        advertisingIdClient.start();
                        sm5Var.f = advertisingIdClient;
                        return;
                    }
                    return;
                } catch (IOException | li1 unused) {
                    sm5Var.f = null;
                    return;
                }
            default:
                Context context = this.S.a;
                sr5 sr5Var = at5.a;
                n8 n8Var = new n8(context, false);
                StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
                try {
                    StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitDiskReads().permitDiskWrites().build());
                    n8Var.c();
                    return;
                } finally {
                    StrictMode.setThreadPolicy(threadPolicy);
                }
        }
    }
}
