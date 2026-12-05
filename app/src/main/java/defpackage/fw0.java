package defpackage;

import android.graphics.Bitmap;
import android.media.AudioAttributes;
import android.net.Uri;
import android.os.Handler;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class fw0 implements tv0, eg1, fg2 {
    public long R;
    public Object S;
    public Object T;
    public Object U;
    public Object V;

    @Override // defpackage.eg1
    public void b(Throwable th) {
        if (this != ((uh2) ((fw0) this.V).V).p) {
            return;
        }
        qi5.g("Failed to load bitmap: " + th.getMessage());
    }

    @Override // defpackage.fg2
    public void f(int i, oz2 oz2Var) {
        uh2 uh2Var = (uh2) this.V;
        l73 l73Var = uh2Var.h.s;
        uh2.R(uh2Var, l73Var);
        uh2Var.Z(l73Var);
    }

    @Override // defpackage.fg2
    public void h(int i, qt3 qt3Var, boolean z, boolean z2, int i2) {
        uh2 uh2Var = (uh2) this.V;
        uh2Var.Z(uh2Var.h.s);
    }

    @Override // defpackage.tv0
    public File i(h02 h02Var) {
        String strC = ((k65) this.S).C(h02Var);
        if (Log.isLoggable("DiskLruCacheWrapper", 2)) {
            Objects.toString(h02Var);
        }
        try {
            qk5 qk5VarQ = k().q(strC);
            if (qk5VarQ != null) {
                return ((File[]) qk5VarQ.S)[0];
            }
            return null;
        } catch (IOException unused) {
            Log.isLoggable("DiskLruCacheWrapper", 5);
            return null;
        }
    }

    public void j(a04 a04Var) {
        Runnable runnable;
        xv1.f(a04Var, "token");
        synchronized (this.U) {
            runnable = (Runnable) ((LinkedHashMap) this.V).remove(a04Var);
        }
        if (runnable != null) {
            ((Handler) ((qk5) this.S).S).removeCallbacks(runnable);
        }
    }

    public synchronized ew0 k() {
        try {
            if (((ew0) this.V) == null) {
                this.V = ew0.v((File) this.T, this.R);
            }
        } catch (Throwable th) {
            throw th;
        }
        return (ew0) this.V;
    }

    @Override // defpackage.tv0
    public void l(h02 h02Var, l65 l65Var) {
        vv0 vv0Var;
        String strC = ((k65) this.S).C(h02Var);
        k65 k65Var = (k65) this.U;
        synchronized (k65Var) {
            vv0Var = (vv0) ((HashMap) k65Var.S).get(strC);
            if (vv0Var == null) {
                m35 m35Var = (m35) k65Var.T;
                synchronized (((ArrayDeque) m35Var.S)) {
                    vv0Var = (vv0) ((ArrayDeque) m35Var.S).poll();
                }
                if (vv0Var == null) {
                    vv0Var = new vv0();
                }
                ((HashMap) k65Var.S).put(strC, vv0Var);
            }
            vv0Var.b++;
        }
        vv0Var.a.lock();
        try {
            if (Log.isLoggable("DiskLruCacheWrapper", 2)) {
                Objects.toString(h02Var);
            }
            try {
                ew0 ew0VarK = k();
                if (ew0VarK.q(strC) == null) {
                    qa1 qa1VarK = ew0VarK.k(strC);
                    if (qa1VarK == null) {
                        throw new IllegalStateException("Had two simultaneous puts for: ".concat(strC));
                    }
                    try {
                        if (((j31) l65Var.S).l(l65Var.T, qa1VarK.p(), (lv2) l65Var.U)) {
                            ew0.a((ew0) qa1VarK.e, qa1VarK, true);
                            qa1VarK.c = true;
                        }
                        if (!qa1VarK.c) {
                            try {
                                qa1VarK.a();
                            } catch (IOException unused) {
                            }
                        }
                    } catch (Throwable th) {
                        if (!qa1VarK.c) {
                            try {
                                qa1VarK.a();
                            } catch (IOException unused2) {
                            }
                        }
                        throw th;
                    }
                }
            } catch (IOException unused3) {
                Log.isLoggable("DiskLruCacheWrapper", 5);
            }
            ((k65) this.U).G(strC);
        } catch (Throwable th2) {
            ((k65) this.U).G(strC);
            throw th2;
        }
    }

    public void m(ui uiVar) {
        uh2 uh2Var = (uh2) this.V;
        uh2Var.h.s.I().getClass();
        int iE = h22.e(uiVar);
        og2 og2Var = uh2Var.l.a;
        og2Var.getClass();
        AudioAttributes.Builder builder = new AudioAttributes.Builder();
        builder.setLegacyStreamType(iE);
        og2Var.a.setPlaybackToLocal(builder.build());
    }

    public void n() {
        uh2 uh2Var = (uh2) this.V;
        l73 l73Var = uh2Var.h.s;
        l73Var.I().getClass();
        int iE = h22.e(l73Var.q0(21) ? l73Var.G() : ui.g);
        og2 og2Var = uh2Var.l.a;
        og2Var.getClass();
        AudioAttributes.Builder builder = new AudioAttributes.Builder();
        builder.setLegacyStreamType(iE);
        og2Var.a.setPlaybackToLocal(builder.build());
    }

    public void o(tc2 tc2Var) {
        uh2 uh2Var = (uh2) this.V;
        zg2 zg2Var = uh2Var.l;
        v();
        if (tc2Var == null) {
            zg2Var.a.a.setRatingType(0);
        } else {
            zg2Var.a.a.setRatingType(h22.f(tc2Var.d.i));
        }
        uh2Var.Z(uh2Var.h.s);
    }

    @Override // defpackage.eg1
    public void onSuccess(Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        uh2 uh2Var = (uh2) ((fw0) this.V).V;
        if (this != uh2Var.p) {
            return;
        }
        uh2.Q(uh2Var.l, h22.b((bd2) this.S, (String) this.T, (Uri) this.U, this.R, bitmap));
        ih2 ih2Var = uh2Var.h;
        lw4.U(ih2Var.o, new bh2(ih2Var, 1));
    }

    public void p(int i, l73 l73Var) {
        uh2 uh2Var = (uh2) this.V;
        t(l73Var.j1());
        q(l73Var.q0(18) ? l73Var.j0() : bd2.J);
        l73Var.k1();
        v();
        s(l73Var.F0());
        r(l73Var.i());
        l73Var.I();
        n();
        uh2.R(uh2Var, l73Var);
        o(l73Var.i1());
    }

    public void q(bd2 bd2Var) {
        uh2 uh2Var = (uh2) this.V;
        zg2 zg2Var = uh2Var.l;
        CharSequence queueTitle = ((sb2) zg2Var.b.S).a.getQueueTitle();
        CharSequence charSequence = bd2Var.a;
        if (TextUtils.equals(queueTitle, charSequence)) {
            return;
        }
        l73 l73Var = uh2Var.h.s;
        if (!l73Var.V.a(17) || !l73Var.q().a(17)) {
            charSequence = null;
        }
        zg2Var.a.a.setQueueTitle(charSequence);
    }

    public void r(int i) {
        zg2 zg2Var = ((uh2) this.V).l;
        int i2 = h22.a;
        int i3 = 0;
        if (i != 0) {
            if (i == 1) {
                i3 = 1;
            } else if (i != 2) {
                qi5.g("Unrecognized RepeatMode: " + i + " was converted to `PlaybackStateCompat.REPEAT_MODE_NONE`");
            } else {
                i3 = 2;
            }
        }
        og2 og2Var = zg2Var.a;
        if (og2Var.j != i3) {
            og2Var.j = i3;
            synchronized (og2Var.d) {
                for (int iBeginBroadcast = og2Var.f.beginBroadcast() - 1; iBeginBroadcast >= 0; iBeginBroadcast--) {
                    try {
                        ((nq1) og2Var.f.getBroadcastItem(iBeginBroadcast)).onRepeatModeChanged(i3);
                    } catch (RemoteException unused) {
                    }
                }
                og2Var.f.finishBroadcast();
            }
        }
    }

    public void s(boolean z) {
        zg2 zg2Var = ((uh2) this.V).l;
        int i = h22.a;
        og2 og2Var = zg2Var.a;
        if (og2Var.k != z) {
            og2Var.k = z ? 1 : 0;
            synchronized (og2Var.d) {
                for (int iBeginBroadcast = og2Var.f.beginBroadcast() - 1; iBeginBroadcast >= 0; iBeginBroadcast--) {
                    try {
                        ((nq1) og2Var.f.getBroadcastItem(iBeginBroadcast)).o0(z ? 1 : 0);
                    } catch (RemoteException unused) {
                    }
                }
                og2Var.f.finishBroadcast();
            }
        }
    }

    public void t(qb4 qb4Var) {
        w(qb4Var);
        v();
    }

    public void u(a04 a04Var) {
        my3 my3Var = new my3(this, a04Var, 5);
        synchronized (this.U) {
        }
        qk5 qk5Var = (qk5) this.S;
        ((Handler) qk5Var.S).postDelayed(my3Var, this.R);
    }

    public void v() {
        s42 s42VarC;
        Uri uri;
        Bitmap bitmap;
        oc2 oc2Var;
        uh2 uh2Var = (uh2) this.V;
        ih2 ih2Var = uh2Var.h;
        l73 l73Var = ih2Var.s;
        tc2 tc2VarI1 = l73Var.i1();
        bd2 bd2VarK1 = l73Var.k1();
        long duration = -9223372036854775807L;
        if ((!l73Var.q0(16) || !l73Var.R0()) && l73Var.q0(16)) {
            duration = l73Var.getDuration();
        }
        String str = tc2VarI1 != null ? tc2VarI1.a : "";
        Uri uri2 = (tc2VarI1 == null || (oc2Var = tc2VarI1.b) == null) ? null : oc2Var.a;
        if (Objects.equals((bd2) this.S, bd2VarK1) && Objects.equals((String) this.T, str) && Objects.equals((Uri) this.U, uri2) && this.R == duration) {
            return;
        }
        this.T = str;
        this.U = uri2;
        this.S = bd2VarK1;
        this.R = duration;
        h93 h93Var = ih2Var.m;
        h93Var.getClass();
        byte[] bArr = bd2VarK1.k;
        if (bArr != null) {
            s42VarC = h93Var.c(bArr);
        } else {
            final Uri uri3 = bd2VarK1.m;
            if (uri3 != null) {
                l65 l65Var = (l65) h93Var.T;
                if (l65Var == null || (uri = (Uri) l65Var.T) == null || !uri.equals(uri3)) {
                    final en0 en0Var = (en0) h93Var.S;
                    s42 s42VarA = ((qm2) en0Var.a).a(new Callable() { // from class: dn0
                        @Override // java.util.concurrent.Callable
                        public final Object call() {
                            Uri uri4 = uri3;
                            bn0 bn0VarI = en0Var.b.I();
                            try {
                                ((xp0) bn0VarI).e(new in0(uri4));
                                byte[] bArrF = q86.f(bn0VarI);
                                return c36.a(bArrF.length, bArrF);
                            } finally {
                                ((xp0) bn0VarI).close();
                            }
                        }
                    });
                    h93Var.T = new l65(uri3, s42VarA);
                    s42VarC = s42VarA;
                } else {
                    s42VarC = (s42) ((l65) h93Var.T).U;
                    r26.h(s42VarC);
                }
            } else {
                s42VarC = null;
            }
        }
        if (s42VarC != null) {
            uh2Var.p = null;
            if (s42VarC.isDone()) {
                try {
                    bitmap = (Bitmap) dc6.c(s42VarC);
                } catch (CancellationException | ExecutionException e) {
                    qi5.g("Failed to load bitmap: " + e.getMessage());
                    bitmap = null;
                }
            } else {
                fw0 fw0Var = new fw0();
                fw0Var.V = this;
                fw0Var.S = bd2VarK1;
                fw0Var.T = str;
                fw0Var.U = uri2;
                fw0Var.R = duration;
                uh2Var.p = fw0Var;
                Handler handler = ih2Var.l;
                Objects.requireNonNull(handler);
                s42VarC.a(new kg1(s42VarC, fw0Var, 0), new kp0(handler, 0));
            }
            bitmap = null;
        } else {
            bitmap = null;
        }
        uh2.Q(uh2Var.l, h22.b(bd2VarK1, str, uri2, duration, bitmap));
    }

    public void w(qb4 qb4Var) {
        uh2 uh2Var = (uh2) this.V;
        ih2 ih2Var = uh2Var.h;
        l73 l73Var = ih2Var.s;
        if (!l73Var.V.a(17) || !l73Var.q().a(17) || qb4Var.isEmpty()) {
            uh2.S(uh2Var.l, null);
            return;
        }
        int i = h22.a;
        ArrayList arrayList = new ArrayList();
        pb4 pb4Var = new pb4();
        for (int i2 = 0; i2 < qb4Var.getWindowCount(); i2++) {
            arrayList.add(qb4Var.getWindow(i2, pb4Var).c);
        }
        ArrayList arrayList2 = new ArrayList();
        pg0 pg0Var = new pg0(this, new AtomicInteger(0), arrayList, arrayList2, qb4Var, 2);
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            byte[] bArr = ((tc2) arrayList.get(i3)).d.k;
            if (bArr == null) {
                arrayList2.add(null);
                pg0Var.run();
            } else {
                s42 s42VarC = ih2Var.m.c(bArr);
                arrayList2.add(s42VarC);
                Handler handler = ih2Var.l;
                Objects.requireNonNull(handler);
                s42VarC.a(pg0Var, new kp0(handler, 0));
            }
        }
    }

    @Override // defpackage.fg2
    public void e() {
    }
}
