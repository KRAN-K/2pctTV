package defpackage;

import android.content.Context;
import android.os.Looper;
import java.util.HashMap;
import org.clipbox.player.ui.PlayerActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class s61 {
    public final PlayerActivity a;
    public final i74 b;
    public final or0 c;
    public m44 d;
    public m44 e;
    public m44 f;
    public m44 g;
    public final Looper h;
    public final int i;
    public ui j;
    public final int k;
    public final boolean l;
    public final wq3 m;
    public final long n;
    public final long o;
    public final long p;
    public final jr0 q;
    public final long r;
    public final long s;
    public final boolean t;
    public boolean u;
    public final String v;

    public s61(final PlayerActivity playerActivity, rh rhVar) {
        or0 or0Var = new or0(rhVar, 5);
        final int i = 0;
        m44 m44Var = new m44() { // from class: r61
            @Override // defpackage.m44
            public final Object get() {
                pp0 pp0Var;
                switch (i) {
                    case 0:
                        PlayerActivity playerActivity2 = playerActivity;
                        return new rr0(new sp5(playerActivity2), new nq0());
                    case 1:
                        return new ws0(playerActivity);
                    default:
                        PlayerActivity playerActivity3 = playerActivity;
                        dj3 dj3Var = pp0.n;
                        synchronized (pp0.class) {
                            try {
                                if (pp0.t == null) {
                                    rh rhVar2 = new rh(1, playerActivity3);
                                    pp0.t = new pp0((Context) rhVar2.T, (HashMap) rhVar2.U, rhVar2.R, (i74) rhVar2.V, rhVar2.S);
                                }
                                pp0Var = pp0.t;
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        return pp0Var;
                }
            }
        };
        final int i2 = 1;
        m44 m44Var2 = new m44() { // from class: r61
            @Override // defpackage.m44
            public final Object get() {
                pp0 pp0Var;
                switch (i2) {
                    case 0:
                        PlayerActivity playerActivity2 = playerActivity;
                        return new rr0(new sp5(playerActivity2), new nq0());
                    case 1:
                        return new ws0(playerActivity);
                    default:
                        PlayerActivity playerActivity3 = playerActivity;
                        dj3 dj3Var = pp0.n;
                        synchronized (pp0.class) {
                            try {
                                if (pp0.t == null) {
                                    rh rhVar2 = new rh(1, playerActivity3);
                                    pp0.t = new pp0((Context) rhVar2.T, (HashMap) rhVar2.U, rhVar2.R, (i74) rhVar2.V, rhVar2.S);
                                }
                                pp0Var = pp0.t;
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        return pp0Var;
                }
            }
        };
        qf0 qf0Var = new qf0(3);
        final int i3 = 2;
        m44 m44Var3 = new m44() { // from class: r61
            @Override // defpackage.m44
            public final Object get() {
                pp0 pp0Var;
                switch (i3) {
                    case 0:
                        PlayerActivity playerActivity2 = playerActivity;
                        return new rr0(new sp5(playerActivity2), new nq0());
                    case 1:
                        return new ws0(playerActivity);
                    default:
                        PlayerActivity playerActivity3 = playerActivity;
                        dj3 dj3Var = pp0.n;
                        synchronized (pp0.class) {
                            try {
                                if (pp0.t == null) {
                                    rh rhVar2 = new rh(1, playerActivity3);
                                    pp0.t = new pp0((Context) rhVar2.T, (HashMap) rhVar2.U, rhVar2.R, (i74) rhVar2.V, rhVar2.S);
                                }
                                pp0Var = pp0.t;
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        return pp0Var;
                }
            }
        };
        this.a = playerActivity;
        this.c = or0Var;
        this.d = m44Var;
        this.e = m44Var2;
        this.f = qf0Var;
        this.g = m44Var3;
        int i4 = lw4.a;
        Looper looperMyLooper = Looper.myLooper();
        this.h = looperMyLooper == null ? Looper.getMainLooper() : looperMyLooper;
        this.j = ui.g;
        this.k = 1;
        this.l = true;
        this.m = wq3.c;
        this.n = 5000L;
        this.o = 15000L;
        this.p = 3000L;
        this.q = new jr0(lw4.Q(20L), lw4.Q(500L));
        this.b = yb0.a;
        this.r = 500L;
        this.s = 2000L;
        this.t = true;
        this.v = "";
        this.i = -1000;
    }
}
