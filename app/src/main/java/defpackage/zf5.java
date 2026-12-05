package defpackage;

import android.content.Context;
import android.os.Handler;
import android.util.Log;
import com.google.ads.interactivemedia.pal.zzat;
import com.google.android.gms.common.api.Status;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class zf5 extends bh5 {
    public final sp5 e;

    public zf5(Handler handler, ExecutorService executorService, Context context) {
        sp5 sp5Var;
        try {
            sp5Var = new sp5(context, 21);
        } catch (NoClassDefFoundError | NoSuchMethodError e) {
            Log.e("NonceGenerator", "Failed to contact the App Set SDK.", e);
            sp5Var = null;
        }
        super(handler, executorService, od5.b(2L));
        this.e = sp5Var;
    }

    @Override // defpackage.bh5
    public final ew5 a() {
        g94 g94VarD;
        wv5 wv5Var = wv5.R;
        sp5 sp5Var = this.e;
        if (sp5Var != null) {
            try {
                p76 p76Var = (p76) sp5Var.R;
                if (p76Var.b.c(p76Var.a, 212800000) == 0) {
                    cv cvVarA = h94.a();
                    cvVarA.e = new g91[]{y06.a};
                    cvVarA.d = new n34(p76Var);
                    cvVarA.c = false;
                    cvVarA.b = 27601;
                    g94VarD = p76Var.doRead(cvVarA.a());
                } else {
                    g94VarD = q86.d(new nc(new Status(17, null, null, null)));
                }
                j85 j85Var = new j85(sp5Var, 8);
                pi6 pi6Var = (pi6) g94VarD;
                pi6Var.getClass();
                ag agVar = (ag) q86.b(pi6Var.h(j94.a, j85Var), zzat.zzd.R, TimeUnit.MILLISECONDS);
                agVar.getClass();
                return new lw5(agVar);
            } catch (InterruptedException | NoClassDefFoundError | NoSuchMethodError | ExecutionException | TimeoutException e) {
                Log.e("NonceGenerator", "Failed to get the App Set ID.", e);
            }
        }
        return wv5Var;
    }
}
