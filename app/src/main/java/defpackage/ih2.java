package defpackage;

import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Intent;
import android.media.session.MediaSession;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.Looper;
import android.os.Process;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.SparseBooleanArray;
import android.view.KeyEvent;
import java.lang.reflect.Field;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.ExecutionException;
import org.clipbox.player.ui.PlayerActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public class ih2 {
    public final Object a;
    public final Uri b;
    public final fh2 c;
    public final eh2 d;
    public final hl0 e;
    public final PlayerActivity f;
    public final yi2 g;
    public final uh2 h;
    public final String i;
    public final vt3 j;
    public final ig2 k;
    public final Handler l;
    public final h93 m;
    public final bh2 n;
    public final Handler o;
    public final boolean p;
    public final boolean q;
    public e73 r;
    public l73 s;
    public gh2 t;
    public boolean u;
    public final long v;
    public boolean w;
    public final st1 x;
    public final Bundle y;

    static {
        new tt3(1);
    }

    public ih2(ig2 ig2Var, PlayerActivity playerActivity, String str, x13 x13Var, st1 st1Var, hl0 hl0Var, h93 h93Var) {
        Bundle bundle = Bundle.EMPTY;
        this.a = new Object();
        qi5.f("Init " + Integer.toHexString(System.identityHashCode(this)) + " [AndroidXMedia3/1.4.0] [" + lw4.e + "]");
        this.k = ig2Var;
        this.f = playerActivity;
        this.i = str;
        this.x = st1Var;
        this.e = hl0Var;
        this.y = bundle;
        this.m = h93Var;
        this.p = true;
        this.q = true;
        yi2 yi2Var = new yi2(this);
        this.g = yi2Var;
        this.o = new Handler(Looper.getMainLooper());
        Looper looperD0 = ((sz2) x13Var.S).D0();
        Handler handler = new Handler(looperD0);
        this.l = handler;
        this.r = e73.F;
        this.c = new fh2(this, looperD0);
        this.d = new eh2(this, looperD0);
        Uri uriBuild = new Uri.Builder().scheme(ih2.class.getName()).appendPath(str).appendPath(String.valueOf(SystemClock.elapsedRealtime())).build();
        this.b = uriBuild;
        this.j = new vt3(Process.myUid(), playerActivity.getPackageName(), yi2Var);
        this.h = new uh2(this, uriBuild, handler);
        oz2 oz2Var = eg2.e;
        ct3 ct3Var = eg2.d;
        l73 l73Var = new l73(x13Var, 3);
        l73Var.T = st1Var;
        l73Var.U = ct3Var;
        l73Var.V = oz2Var;
        this.s = l73Var;
        lw4.U(handler, new mz0(this, l73Var, 12));
        this.v = 3000L;
        this.n = new bh2(this, 2);
        lw4.U(handler, new bh2(this, 3));
    }

    public static boolean i(gg2 gg2Var) {
        return gg2Var != null && gg2Var.b == 0 && Objects.equals(gg2Var.a.a.a, "com.android.systemui");
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0059  */
    /* JADX WARN: Code duplicated, block: B:25:0x0060  */
    public final boolean a(KeyEvent keyEvent, boolean z) {
        ng0 ng0Var;
        gg2 gg2VarD = this.k.a.d();
        gg2VarD.getClass();
        int keyCode = keyEvent.getKeyCode();
        if ((keyCode == 85 || keyCode == 126) && z) {
            keyCode = 87;
        }
        if (keyCode == 126) {
            ng0Var = new ng0(this, gg2VarD, 7);
        } else if (keyCode == 127) {
            ng0Var = new ng0(this, gg2VarD, 8);
        } else if (keyCode == 272) {
            ng0Var = new ng0(this, gg2VarD, 9);
        } else if (keyCode != 273) {
            switch (keyCode) {
                case 85:
                    ng0Var = !this.s.s() ? new ng0(this, gg2VarD, 6) : new ng0(this, gg2VarD, 5);
                    break;
                case 86:
                    ng0Var = new ng0(this, gg2VarD, 4);
                    break;
                case 87:
                    ng0Var = new ng0(this, gg2VarD, 9);
                    break;
                case 88:
                    ng0Var = new ng0(this, gg2VarD, 1);
                    break;
                case 89:
                    ng0Var = new ng0(this, gg2VarD, 3);
                    break;
                case 90:
                    ng0Var = new ng0(this, gg2VarD, 2);
                    break;
                default:
                    return false;
            }
        } else {
            ng0Var = new ng0(this, gg2VarD, 1);
        }
        lw4.U(this.l, new q7(this, ng0Var, gg2VarD, 18));
        return true;
    }

    public final void b(gg2 gg2Var, hh2 hh2Var) {
        int iY;
        yi2 yi2Var = this.g;
        try {
            ne1 ne1VarV = yi2Var.g.V(gg2Var);
            if (ne1VarV != null) {
                iY = ne1VarV.y();
            } else {
                if (!(yi2Var.g.Z(gg2Var) || this.h.g.Z(gg2Var))) {
                    return;
                } else {
                    iY = 0;
                }
            }
            fg2 fg2Var = gg2Var.d;
            if (fg2Var != null) {
                hh2Var.f(fg2Var, iY);
            }
        } catch (DeadObjectException unused) {
            yi2Var.g.m0(gg2Var);
        } catch (RemoteException e) {
            qi5.h("Exception in " + gg2Var.toString(), e);
        }
    }

    public final void c(hh2 hh2Var) {
        st1 st1VarQ = this.g.g.Q();
        for (int i = 0; i < st1VarQ.size(); i++) {
            b((gg2) st1VarQ.get(i), hh2Var);
        }
        try {
            hh2Var.f(this.h.j, 0);
        } catch (RemoteException e) {
            qi5.e("MediaSessionImpl", "Exception in using media1 API", e);
        }
    }

    public final gg2 d() {
        st1 st1VarQ = this.g.g.Q();
        for (int i = 0; i < st1VarQ.size(); i++) {
            gg2 gg2Var = (gg2) st1VarQ.get(i);
            if (g(gg2Var)) {
                return gg2Var;
            }
        }
        return null;
    }

    public final void e(oz2 oz2Var) {
        this.c.a(false, false);
        c(new l7(oz2Var, 27));
        try {
            fw0 fw0Var = this.h.j;
            su0 su0Var = this.r.q;
            fw0Var.n();
        } catch (RemoteException e) {
            qi5.e("MediaSessionImpl", "Exception in using media1 API", e);
        }
    }

    public final void f(gg2 gg2Var, boolean z) {
        if (m()) {
            boolean z2 = this.s.q0(16) && this.s.u() != null;
            boolean z3 = this.s.q0(31) || this.s.q0(20);
            gg2 gg2VarQ = q(gg2Var);
            SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
            r26.g(!false);
            sparseBooleanArray.append(1, true);
            r26.g(!false);
            oz2 oz2Var = new oz2(new db1(sparseBooleanArray));
            if (z2 || !z3) {
                if (!z2) {
                    qi5.g("Play requested without current MediaItem, but playback resumption prevented by missing available commands");
                }
                lw4.H(this.s);
                if (z) {
                    n(gg2VarQ);
                    return;
                }
                return;
            }
            this.e.getClass();
            UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException();
            et1 et1Var = new et1();
            et1Var.k(unsupportedOperationException);
            et1Var.a(new kg1(et1Var, new ea(this, gg2VarQ, z, oz2Var), 0), new kp0(this, 2));
        }
    }

    public final boolean g(gg2 gg2Var) {
        return Objects.equals(gg2Var.a.a.a, this.f.getPackageName()) && gg2Var.b != 0 && new Bundle(gg2Var.e).getBoolean("androidx.media3.session.MediaNotificationManager", false);
    }

    public final boolean h() {
        boolean z;
        synchronized (this.a) {
            z = this.u;
        }
        return z;
    }

    public final s42 j(gg2 gg2Var, List list) {
        q(gg2Var);
        this.e.getClass();
        return hl0.D(list);
    }

    public final eg2 k(gg2 gg2Var) {
        if (this.w && i(gg2Var)) {
            ct3 ct3Var = eg2.d;
            ct3 ct3Var2 = this.s.U;
            ct3Var2.getClass();
            oz2 oz2Var = this.s.V;
            oz2Var.getClass();
            st1 st1Var = this.s.T;
            return new eg2(ct3Var2, oz2Var, st1Var != null ? st1.m(st1Var) : null);
        }
        this.e.getClass();
        oz2 oz2Var2 = eg2.e;
        ct3 ct3Var3 = eg2.d;
        eg2 eg2Var = new eg2(ct3Var3, oz2Var2, null);
        if (g(gg2Var)) {
            this.w = true;
            l73 l73Var = this.s;
            l73Var.T = this.k.a.x;
            int i = 0;
            boolean z = l73Var.V.a(17) != oz2Var2.a(17);
            l73 l73Var2 = this.s;
            l73Var2.U = ct3Var3;
            l73Var2.V = oz2Var2;
            uh2 uh2Var = this.h;
            if (z) {
                lw4.U(uh2Var.h.l, new lh2(uh2Var, l73Var2, i));
                return eg2Var;
            }
            uh2Var.Z(l73Var2);
        }
        return eg2Var;
    }

    public final ht1 l(gg2 gg2Var) {
        q(gg2Var);
        this.e.getClass();
        return dc6.f(new tt3(-6));
    }

    public final boolean m() {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            return true;
        }
        du3 du3Var = new du3();
        this.o.post(new mz0(this, du3Var, 11));
        try {
            return ((Boolean) du3Var.get()).booleanValue();
        } catch (InterruptedException | ExecutionException e) {
            throw new IllegalStateException(e);
        }
    }

    public final void n(gg2 gg2Var) {
        q(gg2Var);
        this.e.getClass();
    }

    public final du3 o(gg2 gg2Var, List list, final int i, final long j) {
        q(gg2Var);
        this.e.getClass();
        return lw4.d0(hl0.D(list), new jh() { // from class: dg2
            @Override // defpackage.jh
            public final s42 apply(Object obj) {
                return dc6.f(new hg2((List) obj, i, j));
            }
        });
    }

    public final void p() {
        String str;
        StringBuilder sb = new StringBuilder("Release ");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" [AndroidXMedia3/1.4.0] [");
        sb.append(lw4.e);
        sb.append("] [");
        HashSet hashSet = uc2.a;
        synchronized (uc2.class) {
            str = uc2.b;
        }
        sb.append(str);
        sb.append("]");
        qi5.f(sb.toString());
        synchronized (this.a) {
            try {
                if (this.u) {
                    return;
                }
                this.u = true;
                eh2 eh2Var = this.d;
                q7 q7Var = eh2Var.a;
                if (q7Var != null) {
                    eh2Var.removeCallbacks(q7Var);
                    eh2Var.a = null;
                }
                this.l.removeCallbacksAndMessages(null);
                int i = 0;
                try {
                    lw4.U(this.l, new bh2(this, i));
                } catch (Exception e) {
                    qi5.h("Exception thrown while closing", e);
                }
                uh2 uh2Var = this.h;
                ComponentName componentName = uh2Var.n;
                ih2 ih2Var = uh2Var.h;
                zg2 zg2Var = uh2Var.l;
                if (lw4.a < 31) {
                    if (componentName == null) {
                        zg2Var.a.a.setMediaButtonReceiver(null);
                    } else {
                        Intent intent = new Intent("android.intent.action.MEDIA_BUTTON", ih2Var.b);
                        intent.setComponent(componentName);
                        zg2Var.a.a.setMediaButtonReceiver(PendingIntent.getBroadcast(ih2Var.f, 0, intent, uh2.r));
                    }
                }
                td tdVar = uh2Var.m;
                if (tdVar != null) {
                    ih2Var.f.unregisterReceiver(tdVar);
                }
                og2 og2Var = zg2Var.a;
                MediaSession mediaSession = og2Var.a;
                og2Var.f.kill();
                if (Build.VERSION.SDK_INT == 27) {
                    try {
                        Field declaredField = mediaSession.getClass().getDeclaredField("mCallback");
                        declaredField.setAccessible(true);
                        Handler handler = (Handler) declaredField.get(mediaSession);
                        if (handler != null) {
                            handler.removeCallbacksAndMessages(null);
                        }
                    } catch (Exception unused) {
                    }
                }
                mediaSession.setCallback(null);
                og2Var.b.e.set(null);
                mediaSession.release();
                yi2 yi2Var = this.g;
                st1 st1VarQ = yi2Var.g.Q();
                int size = st1VarQ.size();
                while (i < size) {
                    Object obj = st1VarQ.get(i);
                    i++;
                    fg2 fg2Var = ((gg2) obj).d;
                    if (fg2Var != null) {
                        try {
                            fg2Var.e();
                        } catch (RemoteException unused2) {
                        }
                    }
                }
                Iterator it = yi2Var.h.iterator();
                while (it.hasNext()) {
                    fg2 fg2Var2 = ((gg2) it.next()).d;
                    if (fg2Var2 != null) {
                        try {
                            fg2Var2.e();
                        } catch (RemoteException unused3) {
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final gg2 q(gg2 gg2Var) {
        if (!this.w || !i(gg2Var)) {
            return gg2Var;
        }
        gg2 gg2VarD = d();
        gg2VarD.getClass();
        return gg2VarD;
    }

    public final void r() {
        Handler handler = this.l;
        bh2 bh2Var = this.n;
        handler.removeCallbacks(bh2Var);
        if (this.q) {
            long j = this.v;
            if (j > 0) {
                if (this.s.k0() || this.s.h()) {
                    handler.postDelayed(bh2Var, j);
                }
            }
        }
    }

    public final void s() {
        if (Looper.myLooper() != this.l.getLooper()) {
            throw new IllegalStateException("Player callback method is called from a wrong thread. See javadoc of MediaSession for details.");
        }
    }
}
