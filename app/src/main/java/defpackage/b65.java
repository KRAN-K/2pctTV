package defpackage;

import android.content.Context;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class b65 implements Runnable {
    public final /* synthetic */ eu3 R;
    public final /* synthetic */ UUID S;
    public final /* synthetic */ fc1 T;
    public final /* synthetic */ Context U;
    public final /* synthetic */ c65 V;

    public b65(c65 c65Var, eu3 eu3Var, UUID uuid, fc1 fc1Var, Context context) {
        this.V = c65Var;
        this.R = eu3Var;
        this.S = uuid;
        this.T = fc1Var;
        this.U = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            if (!(this.R.R instanceof e0)) {
                String string = this.S.toString();
                q65 q65VarI = this.V.c.i(string);
                if (q65VarI == null || cd2.d(q65VarI.b)) {
                    throw new IllegalStateException("Calls to setForegroundAsync() must complete before a ListenableWorker signals completion of work by returning an instance of Result.");
                }
                ((eb3) this.V.b).g(string, this.T);
                this.U.startService(j74.c(this.U, wv1.a(q65VarI), this.T));
            }
            this.R.i(null);
        } catch (Throwable th) {
            this.R.j(th);
        }
    }
}
