package defpackage;

import android.content.Context;
import android.os.Handler;
import android.os.RemoteException;
import android.util.Log;
import com.google.ads.interactivemedia.pal.zzx;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class pf5 extends bh5 {
    public final zzx e;
    public final g94 f;
    public final Context g;

    public pf5(Handler handler, ExecutorService executorService, Context context, pi6 pi6Var, zzx zzxVar) {
        super(handler, executorService, od5.b(2L));
        this.g = context;
        this.f = pi6Var;
        this.e = zzxVar;
    }

    @Override // defpackage.bh5
    public final ew5 a() {
        try {
            String strZzg = ((pq5) q86.a(this.f)).a.zzg(new ft2(this.g), null);
            strZzg.getClass();
            return new lw5(strZzg);
        } catch (RemoteException | InterruptedException | ExecutionException unused) {
            Log.e("NonceGenerator", "Unexpected exception while gathering request signals.");
            this.e.zza(1);
            return wv5.R;
        }
    }
}
