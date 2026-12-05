package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import com.google.ads.interactivemedia.pal.zzx;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class eh5 extends bh5 {
    public final n95 e;
    public final zzx f;

    public eh5(Handler handler, ExecutorService executorService, Context context, zzx zzxVar) {
        n95 n95Var = new n95(context, n95.c, null, di1.c);
        super(handler, executorService, od5.b(2L));
        this.e = n95Var;
        this.f = zzxVar;
    }

    @Override // defpackage.bh5
    public final ew5 a() {
        wv5 wv5Var = wv5.R;
        zzx zzxVar = this.f;
        Bundle bundle = new Bundle();
        try {
            n95 n95Var = this.e;
            cv cvVarA = h94.a();
            cvVarA.c = false;
            cvVarA.e = new g91[]{z06.a};
            cvVarA.d = new dd2(n95Var, bundle);
            String str = (String) q86.b(n95Var.doRead(cvVarA.a()), 5L, TimeUnit.SECONDS);
            str.getClass();
            return new lw5(str);
        } catch (InterruptedException | TimeoutException unused) {
            zzxVar.zza(2);
            return wv5Var;
        } catch (ExecutionException e) {
            if (e.getCause() instanceof wt5) {
                zzxVar.zza(3);
            }
            return wv5Var;
        }
    }
}
