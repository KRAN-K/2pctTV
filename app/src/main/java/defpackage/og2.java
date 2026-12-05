package defpackage;

import android.content.Context;
import android.media.session.MediaSession;
import android.os.Bundle;
import android.os.Handler;
import android.os.RemoteCallbackList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public class og2 {
    public final MediaSession a;
    public final ng2 b;
    public final yg2 c;
    public final Bundle e;
    public nz2 g;
    public List h;
    public ed2 i;
    public int j;
    public int k;
    public mg2 l;
    public ai2 m;
    public final Object d = new Object();
    public final RemoteCallbackList f = new RemoteCallbackList();

    public og2(Context context, Bundle bundle, String str) {
        MediaSession mediaSessionA = a(context, bundle, str);
        this.a = mediaSessionA;
        ng2 ng2Var = new ng2(this);
        this.b = ng2Var;
        this.c = new yg2(mediaSessionA.getSessionToken(), ng2Var);
        this.e = bundle;
        mediaSessionA.setFlags(3);
    }

    public MediaSession a(Context context, Bundle bundle, String str) {
        return new MediaSession(context, str);
    }

    public final mg2 b() {
        mg2 mg2Var;
        synchronized (this.d) {
            mg2Var = this.l;
        }
        return mg2Var;
    }

    public ai2 c() {
        ai2 ai2Var;
        synchronized (this.d) {
            ai2Var = this.m;
        }
        return ai2Var;
    }

    public final nz2 d() {
        return this.g;
    }

    public final void e(mg2 mg2Var, Handler handler) {
        synchronized (this.d) {
            try {
                this.l = mg2Var;
                this.a.setCallback(mg2Var == null ? null : (lg2) mg2Var.e, handler);
                if (mg2Var != null) {
                    mg2Var.O(this, handler);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void f(ai2 ai2Var) {
        synchronized (this.d) {
            this.m = ai2Var;
        }
    }
}
